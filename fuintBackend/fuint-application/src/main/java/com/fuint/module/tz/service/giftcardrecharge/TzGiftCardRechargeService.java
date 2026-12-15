package com.fuint.module.tz.service.giftcardrecharge;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargePageReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargeSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecharge.vo.TzGiftCardRechargeUpdateStatusReqVO;
import com.fuint.repository.tz.model.giftcardrecharge.TzGiftCardRechargeDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 礼品卡充值记录 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardRechargeService extends IService<TzGiftCardRechargeDO> {

    /**
     * 创建礼品卡充值记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGiftCardRecharge(@Valid TzGiftCardRechargeSaveReqVO createReqVO);

    /**
     * 更新礼品卡充值记录
     *
     * @param updateReqVO 更新信息
     */
    void updateGiftCardRecharge(@Valid TzGiftCardRechargeSaveReqVO updateReqVO);

    /**
     * 更新礼品卡充值记录状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGiftCardRechargeStatus(TzGiftCardRechargeUpdateStatusReqVO updateReqVO);

    /**
     * 删除礼品卡充值记录
     *
     * @param ids 编号
     */
    void deleteGiftCardRecharge(List<Long> ids);

    /**
     * 获得礼品卡充值记录
     *
     * @param id 编号
     * @return 礼品卡充值记录
     */
    TzGiftCardRechargeDO getGiftCardRecharge(Long id);
    TzGiftCardRechargeDO getGiftCardRecharge(TzGiftCardRechargePageReqVO reqVO);

    /**
     * 获得礼品卡充值记录列表
     *
     * @param reqVO 查询条件
     * @return 礼品卡充值记录列表
     */
    List<TzGiftCardRechargeDO> getGiftCardRechargeList(TzGiftCardRechargePageReqVO reqVO);

    /**
     * 获得礼品卡充值记录分页
     *
     * @param pageReqVO 分页查询
     * @return 礼品卡充值记录分页
     */
    PageResult<TzGiftCardRechargeDO> getGiftCardRechargePage(TzGiftCardRechargePageReqVO pageReqVO);
    PageResult<TzGiftCardRechargeDO> getGiftCardRechargePage(TzGiftCardRechargePageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入礼品卡充值记录
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);
}
