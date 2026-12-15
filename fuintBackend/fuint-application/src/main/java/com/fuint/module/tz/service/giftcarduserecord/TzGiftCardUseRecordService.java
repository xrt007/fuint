package com.fuint.module.tz.service.giftcarduserecord;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.TzGiftCardUseRecordPageReqVO;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.TzGiftCardUseRecordSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.TzGiftCardUseRecordUpdateStatusReqVO;
import com.fuint.repository.tz.model.giftcarduserecord.TzGiftCardUseRecordDO;
import com.fuint.repository.tz.vo.ConfigCardSetting;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 礼品卡使用记录 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardUseRecordService extends IService<TzGiftCardUseRecordDO> {

    /**
     * 创建礼品卡使用记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGiftCardUseRecord(@Valid TzGiftCardUseRecordSaveReqVO createReqVO);

    /**
     * 更新礼品卡使用记录
     *
     * @param updateReqVO 更新信息
     */
    void updateGiftCardUseRecord(@Valid TzGiftCardUseRecordSaveReqVO updateReqVO);

    /**
     * 更新礼品卡使用记录状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGiftCardUseRecordStatus(TzGiftCardUseRecordUpdateStatusReqVO updateReqVO);

    /**
     * 删除礼品卡使用记录
     *
     * @param ids 编号
     */
    void deleteGiftCardUseRecord(List<Long> ids);

    /**
     * 获得礼品卡使用记录
     *
     * @param id 编号
     * @return 礼品卡使用记录
     */
    TzGiftCardUseRecordDO getGiftCardUseRecord(Long id);

    TzGiftCardUseRecordDO getGiftCardUseRecord(TzGiftCardUseRecordPageReqVO reqVO);

    /**
     * 获得礼品卡使用记录列表
     *
     * @param reqVO 查询条件
     * @return 礼品卡使用记录列表
     */
    List<TzGiftCardUseRecordDO> getGiftCardUseRecordList(TzGiftCardUseRecordPageReqVO reqVO);

    /**
     * 获得礼品卡使用记录分页
     *
     * @param pageReqVO 分页查询
     * @return 礼品卡使用记录分页
     */
    PageResult<TzGiftCardUseRecordDO> getGiftCardUseRecordPage(TzGiftCardUseRecordPageReqVO pageReqVO);

    PageResult<TzGiftCardUseRecordDO> getGiftCardUseRecordPage(TzGiftCardUseRecordPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入礼品卡使用记录
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);

    List<TzGiftCardUseRecordDO> getStaticDataDateType(TzGiftCardUseRecordPageReqVO giftCardUseRecord);

    void changeSettlementStatusBatch(TzGiftCardUseRecordPageReqVO giftCardUseRecord);

    List<TzGiftCardUseRecordDO> exportCommonData(TzGiftCardUseRecordPageReqVO giftCardUseRecord);

    List<TzGiftCardUseRecordDO> exportCommonShopData(TzGiftCardUseRecordPageReqVO giftCard);
}
