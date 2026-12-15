package com.fuint.module.tz.service.giftcardrecycling;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingRespVO;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingUpdateStatusReqVO;
import com.fuint.repository.tz.mapper.giftcard.TzGiftCardMapper;
import com.fuint.repository.tz.mapper.giftcardrecycling.TzGiftCardRecyclingMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardrecycling.TzGiftCardRecyclingDO;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_RECYCLING_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_RECYCLING_NOT_EXISTS;


/**
 * 礼品卡回收 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzGiftCardRecyclingServiceImpl extends ServiceImpl<TzGiftCardRecyclingMapper, TzGiftCardRecyclingDO> implements TzGiftCardRecyclingService {

    @Resource
    private TzGiftCardRecyclingMapper tzGiftCardRecyclingMapper;

    @Resource
    private TzGiftCardMapper tzGiftCardMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGiftCardRecycling(TzGiftCardRecyclingSaveReqVO createReqVO) {
        // 插入
        TzGiftCardRecyclingDO giftCardRecycling = BeanUtils.toBean(createReqVO, TzGiftCardRecyclingDO.class);
        tzGiftCardRecyclingMapper.insert(giftCardRecycling);


        // 返回
        return giftCardRecycling.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardRecycling(TzGiftCardRecyclingSaveReqVO updateReqVO) {
        // 校验存在
        TzGiftCardRecyclingDO old = this.validateGiftCardRecyclingExists(updateReqVO.getId());
        // 更新
        TzGiftCardRecyclingDO updateObj = BeanUtils.toBean(updateReqVO, TzGiftCardRecyclingDO.class);
        tzGiftCardRecyclingMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardRecyclingStatus(TzGiftCardRecyclingUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        tzGiftCardRecyclingMapper.update(new LambdaUpdateWrapper<TzGiftCardRecyclingDO>()
                .eq(null != updateReqVO.getId(), TzGiftCardRecyclingDO::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), TzGiftCardRecyclingDO::getId, updateReqVO.getIds())
                .set(null != updateReqVO.getType(), TzGiftCardRecyclingDO::getType, updateReqVO.getType())
                .set(null != updateReqVO.getStatus(), TzGiftCardRecyclingDO::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteGiftCardRecycling(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzGiftCardRecyclingDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzGiftCardRecyclingDO db = tzGiftCardRecyclingMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzGiftCardRecyclingMapper.deleteBatchIds(ids);
        }

    }

    private TzGiftCardRecyclingDO validateGiftCardRecyclingExists(Long id) {
        TzGiftCardRecyclingDO vo = tzGiftCardRecyclingMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_RECYCLING_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzGiftCardRecyclingDO getGiftCardRecycling(Long id) {
        TzGiftCardRecyclingDO res = tzGiftCardRecyclingMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzGiftCardRecyclingDO getGiftCardRecycling(TzGiftCardRecyclingPageReqVO reqVO) {
        QueryWrapper<TzGiftCardRecyclingDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardRecyclingDO.class);
        query.last("limit 1");
        TzGiftCardRecyclingDO res = tzGiftCardRecyclingMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzGiftCardRecyclingDO> getGiftCardRecyclingList(TzGiftCardRecyclingPageReqVO reqVO) {
        QueryWrapper<TzGiftCardRecyclingDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardRecyclingDO.class);
        List<TzGiftCardRecyclingDO> res = tzGiftCardRecyclingMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzGiftCardRecyclingDO> getGiftCardRecyclingPage(TzGiftCardRecyclingPageReqVO pageReqVO) {
        return getGiftCardRecyclingPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzGiftCardRecyclingDO> getGiftCardRecyclingPage(TzGiftCardRecyclingPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzGiftCardRecyclingDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzGiftCardRecyclingDO> query = (QueryWrapper<TzGiftCardRecyclingDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, TzGiftCardRecyclingDO.class);
        IPage<TzGiftCardRecyclingDO> mpPage = tzGiftCardRecyclingMapper.selectPage(page, query);
        // 转换返回
        List<TzGiftCardRecyclingDO> res = mpPage.getRecords();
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_RECYCLING_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzGiftCardRecyclingRespVO> list = ei.getDataList(TzGiftCardRecyclingRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzGiftCardRecyclingDO> dos = BeanUtils.toBean(list, TzGiftCardRecyclingDO.class);
                String failMsg = "";
                for (TzGiftCardRecyclingDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzGiftCardRecyclingMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_RECYCLING_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public Boolean submitShenhe(TzGiftCardRecyclingSaveReqVO giftCardRecycling) {

        Long id = giftCardRecycling.getId();
        String shenheRemarks = giftCardRecycling.getShenheRemarks();
        Integer status = giftCardRecycling.getStatus();
        TzGiftCardRecyclingDO flow = tzGiftCardRecyclingMapper.selectById(id);
        if (flow == null) {
            throw ServiceExceptionUtil.exception("记录不存在！");
        }
        Integer type = flow.getType();
        if (StrUtil.isBlank(shenheRemarks)) {
            throw ServiceExceptionUtil.exception("审核意见不能为空！");
        }

        if (null == status || status < 1 || status > 2) {
            throw ServiceExceptionUtil.exception("参数错误！");
        }

        // 更新状态
        if (status == 1 || status == 2) {
            tzGiftCardRecyclingMapper.update(new TzGiftCardRecyclingDO(), new LambdaUpdateWrapper<TzGiftCardRecyclingDO>()
                    .eq(TzGiftCardRecyclingDO::getId, id)
                    .set(TzGiftCardRecyclingDO::getStatus, status)
                    .set(TzGiftCardRecyclingDO::getShenheRemarks, shenheRemarks)
            );

            // 更新店铺等
            // 审核通过
            if (status == 1) {
                List<Long> giftCardIds = JSON.parseArray(flow.getGiftCardIds(), Long.class);
                if (type == 0) {
                    // 回收卡（退卡）
                    tzGiftCardMapper.update(new TzGiftCardDO(), new LambdaUpdateWrapper<TzGiftCardDO>()
                            .set(TzGiftCardDO::getOverdueStatus, 1)
                            .set(TzGiftCardDO::getPutonStatus, 0)
                            .set(TzGiftCardDO::getStoreManager, 0L)
                            .set(TzGiftCardDO::getSellManager, 0L)
                            .set(TzGiftCardDO::getGroupId, 0L)
                            .set(TzGiftCardDO::getRealName, "")
                            .set(TzGiftCardDO::getIdCard, "")
                            .set(TzGiftCardDO::getBindMobile, "")
                            .set(TzGiftCardDO::getBindMobile, "")
                            .set(TzGiftCardDO::getUseStatus, 0)
                            .set(TzGiftCardDO::getStoreManagerGetTime, null)
                            .set(TzGiftCardDO::getSellManagerGetTime, null)
                            .set(TzGiftCardDO::getEnableTime, null)
                            .set(TzGiftCardDO::getZhuanyongFlag, 0)
                            .set(TzGiftCardDO::getHuishouDate, DateTime.now())

                            .le(TzGiftCardDO::getUseAmount, 0)
                            .in(TzGiftCardDO::getGiftCardId, giftCardIds)
                    );
                } else {
                    // 12=换卡
                    tzGiftCardMapper.update(new TzGiftCardDO(), new LambdaUpdateWrapper<TzGiftCardDO>()
                            .in(TzGiftCardDO::getGiftCardId, giftCardIds)
                            .set(TzGiftCardDO::getOverdueStatus, 0)
                            .set(TzGiftCardDO::getPutonStatus, 12)
                            .set(TzGiftCardDO::getHuankaDate, new Date())
                    );
                }

            }
        }
        return true;
    }
}
