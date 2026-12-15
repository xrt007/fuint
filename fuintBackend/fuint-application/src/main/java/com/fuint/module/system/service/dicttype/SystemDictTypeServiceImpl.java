package com.fuint.module.system.service.dicttype;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypePageReqVO;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypeRespVO;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypeSaveReqVO;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypeUpdateStatusReqVO;
import com.fuint.repository.system.mapper.dicttype.SystemDictTypeMapper;
import com.fuint.repository.system.model.dicttype.SystemDictTypeDO;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static com.fuint.module.system.enums.ErrorCodeConstants.DICT_TYPE_IMPORT_FAIL;
import static com.fuint.module.system.enums.ErrorCodeConstants.DICT_TYPE_NOT_EXISTS;


/**
 * 字典类型 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class SystemDictTypeServiceImpl extends ServiceImpl<SystemDictTypeMapper, SystemDictTypeDO> implements SystemDictTypeService {

    @Resource
    private SystemDictTypeMapper systemDictTypeMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDictType(SystemDictTypeSaveReqVO createReqVO) {
        // 插入
        SystemDictTypeDO dictType = BeanUtils.toBean(createReqVO, SystemDictTypeDO.class);
        systemDictTypeMapper.insert(dictType);


        // 返回
        return dictType.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDictType(SystemDictTypeSaveReqVO updateReqVO) {
        // 校验存在
        SystemDictTypeDO old = this.validateDictTypeExists(updateReqVO.getId());
        // 更新
        SystemDictTypeDO updateObj = BeanUtils.toBean(updateReqVO, SystemDictTypeDO.class);
        systemDictTypeMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDictTypeStatus(SystemDictTypeUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        systemDictTypeMapper.update(new LambdaUpdateWrapper<SystemDictTypeDO>()
                .eq(null != updateReqVO.getId(), SystemDictTypeDO::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), SystemDictTypeDO::getId, updateReqVO.getIds())
                .set(null != updateReqVO.getStatus(), SystemDictTypeDO::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDictType(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<SystemDictTypeDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                SystemDictTypeDO db = systemDictTypeMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            systemDictTypeMapper.deleteBatchIds(ids);
        }

    }

    private SystemDictTypeDO validateDictTypeExists(Long id) {
        SystemDictTypeDO vo = systemDictTypeMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(DICT_TYPE_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public SystemDictTypeDO getDictType(Long id) {
        SystemDictTypeDO res = systemDictTypeMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public SystemDictTypeDO getDictType(SystemDictTypePageReqVO reqVO) {
        QueryWrapper<SystemDictTypeDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, SystemDictTypeDO.class);
        query.last("limit 1");
        SystemDictTypeDO res = systemDictTypeMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<SystemDictTypeDO> getDictTypeList(SystemDictTypePageReqVO reqVO) {
        QueryWrapper<SystemDictTypeDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, SystemDictTypeDO.class);
        List<SystemDictTypeDO> res = systemDictTypeMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<SystemDictTypeDO> getDictTypePage(SystemDictTypePageReqVO pageReqVO) {
        return getDictTypePage(pageReqVO, true);
    }

    @Override
    public PageResult<SystemDictTypeDO> getDictTypePage(SystemDictTypePageReqVO pageReqVO, Boolean withBindRel) {
        IPage<SystemDictTypeDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<SystemDictTypeDO> query = (QueryWrapper<SystemDictTypeDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, SystemDictTypeDO.class);
        IPage<SystemDictTypeDO> mpPage = systemDictTypeMapper.selectPage(page, query);
        // 转换返回
        List<SystemDictTypeDO> res = mpPage.getRecords();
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
            throw ServiceExceptionUtil.exception(DICT_TYPE_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<SystemDictTypeRespVO> list = ei.getDataList(SystemDictTypeRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<SystemDictTypeDO> dos = BeanUtils.toBean(list, SystemDictTypeDO.class);
                String failMsg = "";
                for (SystemDictTypeDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        systemDictTypeMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(DICT_TYPE_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public SystemDictTypeDO getDictType(String type) {
        return systemDictTypeMapper.selectByType(type);
    }

    @Override
    public List<SystemDictTypeDO> getDictTypeList() {
        return systemDictTypeMapper.selectList();
    }
    
}
