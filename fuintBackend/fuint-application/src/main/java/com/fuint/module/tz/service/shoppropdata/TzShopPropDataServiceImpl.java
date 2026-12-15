package com.fuint.module.tz.service.shoppropdata;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataPageReqVO;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataRespVO;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataSaveReqVO;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataUpdateStatusReqVO;
import com.fuint.repository.tz.mapper.shoppropdata.TzShopPropDataMapper;
import com.fuint.repository.tz.model.shoppropdata.TzShopPropDataDO;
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

import static com.fuint.module.tz.enums.ErrorCodeConstants.SHOP_PROP_DATA_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.SHOP_PROP_DATA_NOT_EXISTS;


/**
 * 店铺属性内容 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzShopPropDataServiceImpl extends ServiceImpl<TzShopPropDataMapper, TzShopPropDataDO> implements TzShopPropDataService {

    @Resource
    private TzShopPropDataMapper tzShopPropDataMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createShopPropData(TzShopPropDataSaveReqVO createReqVO) {
        // 插入
        TzShopPropDataDO shopPropData = BeanUtils.toBean(createReqVO, TzShopPropDataDO.class);
        tzShopPropDataMapper.insert(shopPropData);


        // 返回
        return shopPropData.getPropId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateShopPropData(TzShopPropDataSaveReqVO updateReqVO) {
        // 校验存在
        TzShopPropDataDO old = this.validateShopPropDataExists(updateReqVO.getPropId());
        // 更新
        TzShopPropDataDO updateObj = BeanUtils.toBean(updateReqVO, TzShopPropDataDO.class);
        tzShopPropDataMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateShopPropDataStatus(TzShopPropDataUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getPropId() && CollUtil.isEmpty(updateReqVO.getPropIds())) {
            return;
        }
        // 更新
        tzShopPropDataMapper.update(new LambdaUpdateWrapper<TzShopPropDataDO>()
                .eq(null != updateReqVO.getPropId(), TzShopPropDataDO::getPropId, updateReqVO.getPropId())
                .in(CollUtil.isNotEmpty(updateReqVO.getPropIds()), TzShopPropDataDO::getPropId, updateReqVO.getPropIds())
                .set(StrUtil.isNotBlank(updateReqVO.getIsSys()), TzShopPropDataDO::getIsSys, updateReqVO.getIsSys())
                .set(null != updateReqVO.getAdFlag(), TzShopPropDataDO::getAdFlag, updateReqVO.getAdFlag())
                .set(null != updateReqVO.getIndexShow(), TzShopPropDataDO::getIndexShow, updateReqVO.getIndexShow())
                .set(StrUtil.isNotBlank(updateReqVO.getStatus()), TzShopPropDataDO::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteShopPropData(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzShopPropDataDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzShopPropDataDO db = tzShopPropDataMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzShopPropDataMapper.deleteBatchIds(ids);
        }

    }

    private TzShopPropDataDO validateShopPropDataExists(Long id) {
        TzShopPropDataDO vo = tzShopPropDataMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(SHOP_PROP_DATA_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzShopPropDataDO getShopPropData(Long id) {
        TzShopPropDataDO res = tzShopPropDataMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzShopPropDataDO getShopPropData(TzShopPropDataPageReqVO reqVO) {
        QueryWrapper<TzShopPropDataDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzShopPropDataDO.class);
        query.last("limit 1");
        TzShopPropDataDO res = tzShopPropDataMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzShopPropDataDO> getShopPropDataList(TzShopPropDataPageReqVO reqVO) {
        QueryWrapper<TzShopPropDataDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzShopPropDataDO.class);
        List<TzShopPropDataDO> res = tzShopPropDataMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzShopPropDataDO> getShopPropDataPage(TzShopPropDataPageReqVO pageReqVO) {
        return getShopPropDataPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzShopPropDataDO> getShopPropDataPage(TzShopPropDataPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzShopPropDataDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzShopPropDataDO> query = QueryHelperMybatisPlus.buildQuery(pageReqVO, TzShopPropDataDO.class);
        IPage<TzShopPropDataDO> mpPage = tzShopPropDataMapper.selectPage(page, query);
        // 转换返回
        List<TzShopPropDataDO> res = mpPage.getRecords();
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
            throw ServiceExceptionUtil.exception(SHOP_PROP_DATA_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzShopPropDataRespVO> list = ei.getDataList(TzShopPropDataRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzShopPropDataDO> dos = BeanUtils.toBean(list, TzShopPropDataDO.class);
                String failMsg = "";
                for (TzShopPropDataDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzShopPropDataMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(SHOP_PROP_DATA_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
