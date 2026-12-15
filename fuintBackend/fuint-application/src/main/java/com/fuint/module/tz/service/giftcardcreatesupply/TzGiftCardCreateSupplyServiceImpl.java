package com.fuint.module.tz.service.giftcardcreatesupply;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import cn.iocoder.yudao.framework.common.exception.util.DesUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.system.service.dictdata.SystemDictDataService;
import com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo.*;
import com.fuint.repository.system.model.dictdata.SystemDictDataDO;
import com.fuint.repository.tz.mapper.giftcard.TzGiftCardMapper;
import com.fuint.repository.tz.mapper.giftcardcreatesupply.TzGiftCardCreateSupplyMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardcreatesupply.TzGiftCardCreateSupplyDO;
import com.fuint.utils.StringUtil;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_CREATE_SUPPLY_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_CREATE_SUPPLY_NOT_EXISTS;



/**
 * 制卡申请 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzGiftCardCreateSupplyServiceImpl extends ServiceImpl<TzGiftCardCreateSupplyMapper, TzGiftCardCreateSupplyDO> implements TzGiftCardCreateSupplyService {

    @Resource
    private TzGiftCardCreateSupplyMapper tzGiftCardCreateSupplyMapper;

    @Resource
    private TzGiftCardMapper tzGiftCardMapper;

    @Resource
    private SystemDictDataService systemDictDataService;

    @Resource
    private DesUtil desUtil;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGiftCardCreateSupply(TzGiftCardCreateSupplySaveReqVO createReqVO) {
        // 插入
        TzGiftCardCreateSupplyDO giftCardCreateSupply = BeanUtils.toBean(createReqVO, TzGiftCardCreateSupplyDO.class);
        // 校验
        List<Long> cardIds = genGiftCardIds(giftCardCreateSupply);
        giftCardCreateSupply.setGiftCardIds(JSON.toJSONString(cardIds));
        TzGiftCardDO giftCardDb = tzGiftCardMapper.selectOne(new LambdaQueryWrapper<TzGiftCardDO>()
                .in(TzGiftCardDO::getCardNo, cardIds)
                .orderByAsc(TzGiftCardDO::getCardNo)
                .last("limit 1")
        );
        if (null != giftCardDb) {
            throw ServiceExceptionUtil.exception("生成卡号:" + giftCardDb.getCardNo() + "已存在");
        }
        tzGiftCardCreateSupplyMapper.insert(giftCardCreateSupply);

        // 返回
        return giftCardCreateSupply.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardCreateSupply(TzGiftCardCreateSupplySaveReqVO updateReqVO) {
        // 校验存在
        TzGiftCardCreateSupplyDO old = this.validateGiftCardCreateSupplyExists(updateReqVO.getId());
        // 更新
        TzGiftCardCreateSupplyDO updateObj = BeanUtils.toBean(updateReqVO, TzGiftCardCreateSupplyDO.class);
        tzGiftCardCreateSupplyMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardCreateSupplyStatus(TzGiftCardCreateSupplyUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        tzGiftCardCreateSupplyMapper.update(new LambdaUpdateWrapper<TzGiftCardCreateSupplyDO>()
                .eq(null != updateReqVO.getId(), TzGiftCardCreateSupplyDO::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), TzGiftCardCreateSupplyDO::getId, updateReqVO.getIds())
                .set(null != updateReqVO.getTotalAmount(), TzGiftCardCreateSupplyDO::getTotalAmount, updateReqVO.getTotalAmount())
                .set(null != updateReqVO.getStatus(), TzGiftCardCreateSupplyDO::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteGiftCardCreateSupply(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzGiftCardCreateSupplyDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzGiftCardCreateSupplyDO db = tzGiftCardCreateSupplyMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzGiftCardCreateSupplyMapper.deleteBatchIds(ids);
        }

    }

    private TzGiftCardCreateSupplyDO validateGiftCardCreateSupplyExists(Long id) {
        TzGiftCardCreateSupplyDO vo = tzGiftCardCreateSupplyMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_CREATE_SUPPLY_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzGiftCardCreateSupplyDO getGiftCardCreateSupply(Long id) {
        TzGiftCardCreateSupplyDO res = tzGiftCardCreateSupplyMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzGiftCardCreateSupplyDO getGiftCardCreateSupply(TzGiftCardCreateSupplyPageReqVO reqVO) {
        QueryWrapper<TzGiftCardCreateSupplyDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardCreateSupplyDO.class);
        query.last("limit 1");
        TzGiftCardCreateSupplyDO res = tzGiftCardCreateSupplyMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzGiftCardCreateSupplyDO> getGiftCardCreateSupplyList(TzGiftCardCreateSupplyPageReqVO reqVO) {
        QueryWrapper<TzGiftCardCreateSupplyDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardCreateSupplyDO.class);
        List<TzGiftCardCreateSupplyDO> res = tzGiftCardCreateSupplyMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzGiftCardCreateSupplyDO> getGiftCardCreateSupplyPage(TzGiftCardCreateSupplyPageReqVO pageReqVO) {
        return getGiftCardCreateSupplyPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzGiftCardCreateSupplyDO> getGiftCardCreateSupplyPage(TzGiftCardCreateSupplyPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzGiftCardCreateSupplyDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzGiftCardCreateSupplyDO> query = (QueryWrapper<TzGiftCardCreateSupplyDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, TzGiftCardCreateSupplyDO.class);
        IPage<TzGiftCardCreateSupplyDO> mpPage = tzGiftCardCreateSupplyMapper.selectPage(page, query);
        // 转换返回
        List<TzGiftCardCreateSupplyDO> res = mpPage.getRecords();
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_CREATE_SUPPLY_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzGiftCardCreateSupplyRespVO> list = ei.getDataList(TzGiftCardCreateSupplyRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzGiftCardCreateSupplyDO> dos = BeanUtils.toBean(list, TzGiftCardCreateSupplyDO.class);
                String failMsg = "";
                for (TzGiftCardCreateSupplyDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzGiftCardCreateSupplyMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_CREATE_SUPPLY_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean submitShenhe(TzGiftCardCreateSupplyShenheReqVO supply) {
        Long id = supply.getId();
        String shenheRemarks = supply.getShenheRemarks();
        Integer status = supply.getStatus();
        TzGiftCardCreateSupplyDO db = tzGiftCardCreateSupplyMapper.selectById(id);
        if (null == db) {
            throw ServiceExceptionUtil.exception("记录不存在");
        }

        // 更新状态
        if (status == 1 || status == 2) {
            tzGiftCardCreateSupplyMapper.update(new TzGiftCardCreateSupplyDO(), new LambdaUpdateWrapper<TzGiftCardCreateSupplyDO>()
                    .eq(TzGiftCardCreateSupplyDO::getId, id)
                    .set(TzGiftCardCreateSupplyDO::getStatus, status)
                    .set(TzGiftCardCreateSupplyDO::getShenheRemarks, shenheRemarks)
            );

            // 审核通过
            if (status == 1) {
                List<Long> giftCardIds = JSON.parseArray(db.getGiftCardIds(), Long.class);
                TzGiftCardDO giftCard = null;
                DateTime start = DateTime.now();
                DateTime end = start.offsetNew(DateField.YEAR, db.getValidYear());
                TzGiftCardDO giftCardDb = tzGiftCardMapper.selectOne(new LambdaQueryWrapper<TzGiftCardDO>()
                        .in(TzGiftCardDO::getCardNo, giftCardIds)
                        .orderByAsc(TzGiftCardDO::getCardNo)
                        .last("limit 1")
                );
                if (null != giftCardDb) {
                    throw ServiceExceptionUtil.exception("生成卡号:" + giftCardDb.getCardNo() + "已存在，当前无法审核通过");
                }

                for (Long no : giftCardIds) {
                    giftCard = new TzGiftCardDO();
                    giftCard.setCardNo(no);
                    giftCard.setCardSn("DF" + IdUtil.fastSimpleUUID().toUpperCase());
                    giftCard.setSalt(RandomUtil.randomString(4));
                    giftCard.setCardPass(desUtil.encodeWithIv(RandomStringUtils.randomAlphanumeric(6).toLowerCase(), desUtil.genIv(giftCard.getSalt())));
                    SystemDictDataDO dictData = systemDictDataService.getDictData("tz_gift_card_gift_card_create_type", giftCard.getGiftCardCreateType() + "");
                    if (null == dictData || StringUtil.isBlank(dictData.getLabel())) {
                        giftCard.setGiftCardName("安永万悦通");
                    } else {
                        giftCard.setGiftCardName(dictData.getLabel());
                    }
                    giftCard.setStartTime(start);
                    giftCard.setEndTime(end);
                    giftCard.setOverdueStatus(1);
                    giftCard.setSellChannel(0);
                    giftCard.setPutonStatus(-1);
                    giftCard.setSubTitle(giftCard.getGiftCardName());
                    giftCard.setTotalAmount(db.getTotalAmount());
                    giftCard.setUseAmount(BigDecimal.ZERO);
                    giftCard.setGiftCardType(1);
                    giftCard.setMerchantId(db.getMerchantId());
                    giftCard.setMerchantNo(db.getMerchantId()+"");
                    tzGiftCardMapper.insert(giftCard);
                }

            }
        }

        return true;
    }

    private List<Long> genGiftCardIds(TzGiftCardCreateSupplyDO tzGiftCardCreateSupply) {
        List<Long> res = new ArrayList<>();
        Long startNo = tzGiftCardCreateSupply.getStartNo();
        for (long i = startNo; i < startNo+tzGiftCardCreateSupply.getNum(); i++) {
            res.add(Long.parseLong(tzGiftCardCreateSupply.getMerchantId() + "" + i));
        }
        return res;
    }

}
