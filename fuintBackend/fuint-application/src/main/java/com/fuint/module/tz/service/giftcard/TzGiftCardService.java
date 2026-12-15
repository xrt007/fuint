package com.fuint.module.tz.service.giftcard;

import cn.hutool.core.date.DateTime;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcard.vo.*;
import com.fuint.module.tz.controller.app.vo.OfflineOrderParam;
import com.fuint.module.tz.controller.app.vo.ShopGiftCardDataVo;
import com.fuint.repository.model.MtStaff;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.model.MtUser;
import com.fuint.repository.model.TAccount;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 礼品卡 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardService extends IService<TzGiftCardDO> {

    /**
     * 创建礼品卡
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGiftCard(@Valid TzGiftCardSaveReqVO createReqVO);

    /**
     * 更新礼品卡
     *
     * @param updateReqVO 更新信息
     */
    void updateGiftCard(@Valid TzGiftCardSaveReqVO updateReqVO);

    /**
     * 更新礼品卡状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGiftCardStatus(TzGiftCardUpdateStatusReqVO updateReqVO);

    /**
     * 删除礼品卡
     *
     * @param ids 编号
     */
    void deleteGiftCard(List<Long> ids);

    /**
     * 获得礼品卡
     *
     * @param id 编号
     * @return 礼品卡
     */
    TzGiftCardDO getGiftCard(Long id);

    TzGiftCardDO getGiftCard(TzGiftCardPageReqVO reqVO);

    /**
     * 获得礼品卡列表
     *
     * @param reqVO 查询条件
     * @return 礼品卡列表
     */
    List<TzGiftCardDO> getGiftCardList(TzGiftCardPageReqVO reqVO);

    /**
     * 获得礼品卡分页
     *
     * @param pageReqVO 分页查询
     * @return 礼品卡分页
     */
    PageResult<TzGiftCardDO> getGiftCardPage(TzGiftCardPageReqVO pageReqVO);

    PageResult<TzGiftCardDO> getGiftCardPage(TzGiftCardPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入礼品卡
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    ResponseEntity<String> importData(MultipartFile file, Integer giftCardType, Long isUpdateSupport);

    List<TzGiftCardDO> getStaticDataDateType(TzGiftCardPageReqVO giftCardUseRecord);

    GiftCardStaticVo getStaticData(TzGiftCardPageReqVO giftCard, DateTime startDate);

    GiftCardStaticVo getStaticDataGroups(TzGiftCardPageReqVO giftCard);

    Map<String, List<StaticCommonItemVo>> getStaticDataPutonStatus(TzGiftCardPageReqVO giftCard);

    List<TzGiftCardDO> getGiftCardNames(List<Long> giftCardIdsAll);

    void sendAlertSmsToAdminUnputon(String userId, String shopName, TzGiftCardDO giftCard, MtStore shopDetail, MtStaff mtStaff, String userMobile);

    void sendAlertSmsToAdmin(double per, String userId, MtStore shopDetail);

    boolean checkUseFlag(Integer storeId, String type);

    String submitOrder(OfflineOrderParam orderParam, MtStaff staff, MtUser mtUser, MtStore shopDetail);

    File qrCodeCreateBatch(TzGiftCardPageReqVO giftCard) throws IOException;

    void doSetStoreManager(TzGiftCardPageReqVO params, TAccount storeManager, TAccount updateUser);

    void doSetSellManager(TzGiftCardPageReqVO params, TAccount sellManager, TAccount updateUser);

    void doSellManagerSetOpened(TzGiftCardPageReqVO params, TAccount updateUser);

    void doSetZhuanyongFlag(TzGiftCardPageReqVO params, Integer zhuanyongFlag, TAccount byId);

    ShopGiftCardDataVo staticDataShop(Long cashierId, Integer storeId, Integer allTimeFlag, String dateStartToday);

    void commissionSettlementHandle(DateTime start, int type);

    void changeCouponStatus();
}
