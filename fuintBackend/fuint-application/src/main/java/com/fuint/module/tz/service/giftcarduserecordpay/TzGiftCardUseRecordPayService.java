package com.fuint.module.tz.service.giftcarduserecordpay;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcard.vo.GiftCardStaticVo;
import com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo.TzGiftCardUseRecordPayPageReqVO;
import com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo.TzGiftCardUseRecordPaySaveReqVO;
import com.fuint.module.tz.controller.admin.giftcarduserecordpay.vo.TzGiftCardUseRecordPayUpdateStatusReqVO;
import com.fuint.repository.tz.model.giftcarduserecordpay.TzGiftCardUseRecordPayDO;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 礼品卡付款记录 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardUseRecordPayService extends IService<TzGiftCardUseRecordPayDO> {

    /**
     * 创建礼品卡付款记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGiftCardUseRecordPay(@Valid TzGiftCardUseRecordPaySaveReqVO createReqVO);

    /**
     * 更新礼品卡付款记录
     *
     * @param updateReqVO 更新信息
     */
    void updateGiftCardUseRecordPay(@Valid TzGiftCardUseRecordPaySaveReqVO updateReqVO);

    /**
     * 更新礼品卡付款记录状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGiftCardUseRecordPayStatus(TzGiftCardUseRecordPayUpdateStatusReqVO updateReqVO);

    /**
     * 删除礼品卡付款记录
     *
     * @param ids 编号
     */
    void deleteGiftCardUseRecordPay(List<Long> ids);

    /**
     * 获得礼品卡付款记录
     *
     * @param id 编号
     * @return 礼品卡付款记录
     */
    TzGiftCardUseRecordPayDO getGiftCardUseRecordPay(Long id);

    TzGiftCardUseRecordPayDO getGiftCardUseRecordPay(TzGiftCardUseRecordPayPageReqVO reqVO);

    /**
     * 获得礼品卡付款记录列表
     *
     * @param reqVO 查询条件
     * @return 礼品卡付款记录列表
     */
    List<TzGiftCardUseRecordPayDO> getGiftCardUseRecordPayList(TzGiftCardUseRecordPayPageReqVO reqVO);

    /**
     * 获得礼品卡付款记录分页
     *
     * @param pageReqVO 分页查询
     * @return 礼品卡付款记录分页
     */
    PageResult<TzGiftCardUseRecordPayDO> getGiftCardUseRecordPayPage(TzGiftCardUseRecordPayPageReqVO pageReqVO);

    PageResult<TzGiftCardUseRecordPayDO> getGiftCardUseRecordPayPage(TzGiftCardUseRecordPayPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入礼品卡付款记录
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    ResponseEntity<String> importData(MultipartFile file, Integer statusNow);

    GiftCardStaticVo getStaticData(TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay);

    void useRecordPaySubmit(TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay);

    void useRecordPayNotSubmit(TzGiftCardUseRecordPayPageReqVO giftCardUseRecordPay);
}
