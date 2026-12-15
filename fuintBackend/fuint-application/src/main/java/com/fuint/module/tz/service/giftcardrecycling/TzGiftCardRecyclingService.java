package com.fuint.module.tz.service.giftcardrecycling;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardrecycling.vo.TzGiftCardRecyclingUpdateStatusReqVO;
import com.fuint.repository.tz.model.giftcardrecycling.TzGiftCardRecyclingDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 礼品卡回收 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardRecyclingService extends IService<TzGiftCardRecyclingDO> {

    /**
     * 创建礼品卡回收
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGiftCardRecycling(@Valid TzGiftCardRecyclingSaveReqVO createReqVO);

    /**
     * 更新礼品卡回收
     *
     * @param updateReqVO 更新信息
     */
    void updateGiftCardRecycling(@Valid TzGiftCardRecyclingSaveReqVO updateReqVO);

    /**
     * 更新礼品卡回收状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGiftCardRecyclingStatus(TzGiftCardRecyclingUpdateStatusReqVO updateReqVO);

    /**
     * 删除礼品卡回收
     *
     * @param ids 编号
     */
    void deleteGiftCardRecycling(List<Long> ids);

    /**
     * 获得礼品卡回收
     *
     * @param id 编号
     * @return 礼品卡回收
     */
    TzGiftCardRecyclingDO getGiftCardRecycling(Long id);

    TzGiftCardRecyclingDO getGiftCardRecycling(TzGiftCardRecyclingPageReqVO reqVO);

    /**
     * 获得礼品卡回收列表
     *
     * @param reqVO 查询条件
     * @return 礼品卡回收列表
     */
    List<TzGiftCardRecyclingDO> getGiftCardRecyclingList(TzGiftCardRecyclingPageReqVO reqVO);

    /**
     * 获得礼品卡回收分页
     *
     * @param pageReqVO 分页查询
     * @return 礼品卡回收分页
     */
    PageResult<TzGiftCardRecyclingDO> getGiftCardRecyclingPage(TzGiftCardRecyclingPageReqVO pageReqVO);

    PageResult<TzGiftCardRecyclingDO> getGiftCardRecyclingPage(TzGiftCardRecyclingPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入礼品卡回收
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);


    Boolean submitShenhe(TzGiftCardRecyclingSaveReqVO giftCardRecycling);

}
