package com.fuint.module.tz.service.giftcardrecharge;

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
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargePageReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargeRespVO;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargeSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargeUpdateStatusReqVO;
import com.fuint.repository.tz.mapper.giftcardrecharge.TzGiftCardRechargeMapper;
import com.fuint.repository.tz.model.giftcardrecharge.TzGiftCardRechargeDO;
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

import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_RECHARGE_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_RECHARGE_NOT_EXISTS;



/**
 * 礼品卡充值记录 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzGiftCardRechargeServiceImpl extends ServiceImpl<TzGiftCardRechargeMapper, TzGiftCardRechargeDO> implements TzGiftCardRechargeService {

    @Resource
    private TzGiftCardRechargeMapper tzGiftCardRechargeMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGiftCardRecharge(TzGiftCardRechargeSaveReqVO createReqVO) {
        // 插入
        TzGiftCardRechargeDO giftCardRecharge = BeanUtils.toBean(createReqVO, TzGiftCardRechargeDO.class);
        tzGiftCardRechargeMapper.insert(giftCardRecharge);


        // 返回
        return giftCardRecharge.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardRecharge(TzGiftCardRechargeSaveReqVO updateReqVO) {
        // 校验存在
        TzGiftCardRechargeDO old = this.validateGiftCardRechargeExists(updateReqVO.getId());
        // 更新
        TzGiftCardRechargeDO updateObj = BeanUtils.toBean(updateReqVO, TzGiftCardRechargeDO.class);
        tzGiftCardRechargeMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardRechargeStatus(TzGiftCardRechargeUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        tzGiftCardRechargeMapper.update(new LambdaUpdateWrapper<TzGiftCardRechargeDO>()
                .eq(null != updateReqVO.getId(), TzGiftCardRechargeDO::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), TzGiftCardRechargeDO::getId, updateReqVO.getIds())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteGiftCardRecharge(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzGiftCardRechargeDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzGiftCardRechargeDO db = tzGiftCardRechargeMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzGiftCardRechargeMapper.deleteBatchIds(ids);
        }

    }

    private TzGiftCardRechargeDO validateGiftCardRechargeExists(Long id) {
        TzGiftCardRechargeDO vo = tzGiftCardRechargeMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_RECHARGE_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzGiftCardRechargeDO getGiftCardRecharge(Long id) {
        TzGiftCardRechargeDO res = tzGiftCardRechargeMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzGiftCardRechargeDO getGiftCardRecharge(TzGiftCardRechargePageReqVO reqVO) {
        QueryWrapper<TzGiftCardRechargeDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardRechargeDO.class);
        query.last("limit 1");
        TzGiftCardRechargeDO res = tzGiftCardRechargeMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzGiftCardRechargeDO> getGiftCardRechargeList(TzGiftCardRechargePageReqVO reqVO) {
        QueryWrapper<TzGiftCardRechargeDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardRechargeDO.class);
        List<TzGiftCardRechargeDO> res = tzGiftCardRechargeMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzGiftCardRechargeDO> getGiftCardRechargePage(TzGiftCardRechargePageReqVO pageReqVO) {
        return getGiftCardRechargePage(pageReqVO, true);
    }

    @Override
    public PageResult<TzGiftCardRechargeDO> getGiftCardRechargePage(TzGiftCardRechargePageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzGiftCardRechargeDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzGiftCardRechargeDO> query = (QueryWrapper<TzGiftCardRechargeDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, TzGiftCardRechargeDO.class);
        IPage<TzGiftCardRechargeDO> mpPage = tzGiftCardRechargeMapper.selectPage(page, query);
        // 转换返回
        List<TzGiftCardRechargeDO> res = mpPage.getRecords();
        if (null != withBindRel && withBindRel) {
            if (null != res) {
                Binder.bind(res);
            }
        }
        return new PageResult<>(res, mpPage.getTotal());
    }

    /**
     * 导入数据
     * @param file 导入的数据文件
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     */
    @Transactional(readOnly = false)
    @Override
    public String importData(MultipartFile file, Boolean isUpdateSupport) {
        if (file == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_RECHARGE_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzGiftCardRechargeRespVO> list = ei.getDataList(TzGiftCardRechargeRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzGiftCardRechargeDO> dos = BeanUtils.toBean(list, TzGiftCardRechargeDO.class);
                String failMsg = "";
                for (TzGiftCardRechargeDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzGiftCardRechargeMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_RECHARGE_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
