package com.fuint.module.system.service.dictdata;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataPageReqVO;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataRespVO;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataSaveReqVO;
import com.fuint.module.system.controller.admin.dictdata.vo.SystemDictDataUpdateStatusReqVO;
import com.fuint.module.system.service.dicttype.SystemDictTypeService;
import com.fuint.repository.system.mapper.dictdata.SystemDictDataMapper;
import com.fuint.repository.system.model.dictdata.SystemDictDataDO;
import com.fuint.repository.system.model.dicttype.SystemDictTypeDO;
import com.google.common.annotations.VisibleForTesting;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.*;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.fuint.module.system.enums.ErrorCodeConstants.*;


/**
 * 字典数据 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class SystemDictDataServiceImpl extends ServiceImpl<SystemDictDataMapper, SystemDictDataDO> implements SystemDictDataService {

    @Resource
    private SystemDictDataMapper systemDictDataMapper;

    @Resource
    private SystemDictTypeService dictTypeService;

    /**
     * 排序 dictType > sort
     */
    private static final Comparator<SystemDictDataDO> COMPARATOR_TYPE_AND_SORT = Comparator
        .comparing(SystemDictDataDO::getDictType)
        .thenComparingInt(SystemDictDataDO::getTreeSort);

    @Override
    public Long createDictData(SystemDictDataSaveReqVO createReqVO) {
        // 校验字典类型有效
        validateDictTypeExists(createReqVO.getDictType());
        // 校验字典数据的值的唯一性
        validateDictDataValueUnique(null, createReqVO.getDictType(), createReqVO.getValue());

        // 插入字典类型
        SystemDictDataDO dictData = BeanUtils.toBean(createReqVO, SystemDictDataDO.class);
        systemDictDataMapper.insert(dictData);
        return dictData.getId();
    }

    @Override
    public void updateDictData(SystemDictDataSaveReqVO updateReqVO) {
        // 校验自己存在
        validateDictDataExists(updateReqVO.getId());
        // 校验字典类型有效
        validateDictTypeExists(updateReqVO.getDictType());
        // 校验字典数据的值的唯一性
        validateDictDataValueUnique(updateReqVO.getId(), updateReqVO.getDictType(), updateReqVO.getValue());

        // 更新字典类型
        SystemDictDataDO updateObj = BeanUtils.toBean(updateReqVO, SystemDictDataDO.class);
        systemDictDataMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDictDataStatus(SystemDictDataUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        systemDictDataMapper.update(new LambdaUpdateWrapper<SystemDictDataDO>()
            .eq(null != updateReqVO.getId(), SystemDictDataDO::getId, updateReqVO.getId())
            .in(CollUtil.isNotEmpty(updateReqVO.getIds()), SystemDictDataDO::getId, updateReqVO.getIds())
            .set(null != updateReqVO.getTreeLeaf(), SystemDictDataDO::getTreeLeaf, updateReqVO.getTreeLeaf())
            .set(null != updateReqVO.getStatus(), SystemDictDataDO::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDictData(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<SystemDictDataDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                SystemDictDataDO db = systemDictDataMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            systemDictDataMapper.deleteBatchIds(ids);
        }

    }

    private SystemDictDataDO validateDictDataExists(Long id) {
        SystemDictDataDO vo = systemDictDataMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(DICT_DATA_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public SystemDictDataDO getDictData(Long id) {
        SystemDictDataDO res = systemDictDataMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public SystemDictDataDO getDictData(SystemDictDataPageReqVO reqVO) {
        QueryWrapper<SystemDictDataDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, SystemDictDataDO.class);
        query.last("limit 1");
        SystemDictDataDO res = systemDictDataMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<SystemDictDataDO> getDictDataList(SystemDictDataPageReqVO reqVO) {
        QueryWrapper<SystemDictDataDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, SystemDictDataDO.class);
        List<SystemDictDataDO> res = systemDictDataMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        res.sort(COMPARATOR_TYPE_AND_SORT);
        return res;
    }

    @Override
    public PageResult<SystemDictDataDO> getDictDataPage(SystemDictDataPageReqVO pageReqVO) {
        return getDictDataPage(pageReqVO, true);
    }

    @Override
    public PageResult<SystemDictDataDO> getDictDataPage(SystemDictDataPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<SystemDictDataDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<SystemDictDataDO> query = (QueryWrapper<SystemDictDataDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, SystemDictDataDO.class);
        IPage<SystemDictDataDO> mpPage = systemDictDataMapper.selectPage(page, query);
        // 转换返回
        List<SystemDictDataDO> res = mpPage.getRecords();
        if (null != withBindRel && withBindRel) {
            if (null != res) {
                Binder.bind(res);
            }
        }
        return new PageResult<>(res, mpPage.getTotal());
    }

    /**
     * 导入数据
     *
     * @param file            导入的数据文件
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     */
    @Transactional(readOnly = false)
    @Override
    public String importData(MultipartFile file, Boolean isUpdateSupport) {
        if (file == null) {
            throw ServiceExceptionUtil.exception(DICT_DATA_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<SystemDictDataRespVO> list = ei.getDataList(SystemDictDataRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<SystemDictDataDO> dos = BeanUtils.toBean(list, SystemDictDataDO.class);
                String failMsg = "";
                for (SystemDictDataDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        systemDictDataMapper.insert(data);
                        successNum++;
                        successMsg.append("<br/>" + successNum + "、导入成功");
                    } catch (Exception e) {
                        failureNum++;
                        String msg = "<br/>" + failureNum + "、导入失败：";
                        msg += e.getMessage();
                        failureMsg.append(msg);
                        log.error(msg, e);
                    }
                }
            } else {
                failureNum++;
                failureMsg.append("数据模板解析失败（请使用导入界面的下载模板填写数据导入）或者模板数据为空");
            }
        } catch (Exception e) {
            failureNum += 1;
            failureMsg.append(e.getMessage());
            log.error(e.getMessage(), e);
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw ServiceExceptionUtil.exception(DICT_DATA_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public List<SystemDictDataDO> getDictDataList(Integer status, String dictType) {
        List<SystemDictDataDO> list = systemDictDataMapper.selectListByStatusAndDictType(status, dictType);
        list.sort(COMPARATOR_TYPE_AND_SORT);
        return list;
    }

    @Override
    public long getDictDataCountByDictType(String dictType) {
        return systemDictDataMapper.selectCountByDictType(dictType);
    }

    @VisibleForTesting
    public void validateDictDataValueUnique(Long id, String dictType, String value) {
        SystemDictDataDO dictData = systemDictDataMapper.selectByDictTypeAndValue(dictType, value);
        if (dictData == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的字典数据
        if (id == null) {
            throw exception(DICT_DATA_VALUE_DUPLICATE);
        }
        if (!dictData.getId().equals(id)) {
            throw exception(DICT_DATA_VALUE_DUPLICATE);
        }
    }

    @VisibleForTesting
    public void validateDictTypeExists(String type) {
        SystemDictTypeDO dictType = dictTypeService.getDictType(type);
        if (dictType == null) {
            throw exception(DICT_TYPE_NOT_EXISTS);
        }
        if (!CommonStatusEnum.ENABLE.getStatus().equals(dictType.getStatus())) {
            throw exception(DICT_TYPE_NOT_ENABLE);
        }
    }

    @Override
    public void validateDictDataList(String dictType, Collection<String> values) {
        if (CollUtil.isEmpty(values)) {
            return;
        }
        Map<String, SystemDictDataDO> dictDataMap = CollectionUtils.convertMap(
            systemDictDataMapper.selectByDictTypeAndValues(dictType, values), SystemDictDataDO::getValue);
        // 校验
        values.forEach(value -> {
            SystemDictDataDO dictData = dictDataMap.get(value);
            if (dictData == null) {
                throw exception(DICT_DATA_NOT_EXISTS);
            }
            if (!CommonStatusEnum.ENABLE.getStatus().equals(dictData.getStatus())) {
                throw exception(DICT_DATA_NOT_ENABLE, dictData.getLabel());
            }
        });
    }

    @Override
    public SystemDictDataDO getDictData(String dictType, String value) {
        return systemDictDataMapper.selectByDictTypeAndValue(dictType, value);
    }

    @Override
    public SystemDictDataDO parseDictData(String dictType, String label) {
        return systemDictDataMapper.selectByDictTypeAndLabel(dictType, label);
    }

    @Override
    public List<SystemDictDataDO> getDictDataListByDictType(String dictType) {
        List<SystemDictDataDO> list = systemDictDataMapper.selectList(SystemDictDataDO::getDictType, dictType);
        list.sort(Comparator.comparing(SystemDictDataDO::getTreeSort));
        return list;
    }

    @Override
    public String getDictLabel(String dictType, String value, String defaultLabel) {
        SystemDictDataDO dictData = getDictData(dictType, value);
        return null != dictData && StrUtil.isNotBlank(dictData.getLabel()) ? dictData.getLabel() : defaultLabel;
    }

    @Override
    public List<SystemDictDataDO> getDictList(String dictType) {
        return systemDictDataMapper.selectList(new LambdaQueryWrapper<SystemDictDataDO>()
            .eq(SystemDictDataDO::getDictType, dictType)
        );
    }

}
