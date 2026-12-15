package com.fuint.module.tz.service.giftcardprod;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdUpdateStatusReqVO;
import com.fuint.repository.tz.model.giftcardprod.TzGiftCardProdDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 礼品卡商品关联信息 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardProdService extends IService<TzGiftCardProdDO> {

    /**
     * 创建礼品卡商品关联信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGiftCardProd(@Valid TzGiftCardProdSaveReqVO createReqVO);

    /**
     * 更新礼品卡商品关联信息
     *
     * @param updateReqVO 更新信息
     */
    void updateGiftCardProd(@Valid TzGiftCardProdSaveReqVO updateReqVO);

    /**
     * 更新礼品卡商品关联信息状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGiftCardProdStatus(TzGiftCardProdUpdateStatusReqVO updateReqVO);

    /**
     * 删除礼品卡商品关联信息
     *
     * @param ids 编号
     */
    void deleteGiftCardProd(List<Long> ids);

    /**
     * 获得礼品卡商品关联信息
     *
     * @param id 编号
     * @return 礼品卡商品关联信息
     */
    TzGiftCardProdDO getGiftCardProd(Long id);

    TzGiftCardProdDO getGiftCardProd(TzGiftCardProdPageReqVO reqVO);

    /**
     * 获得礼品卡商品关联信息列表
     *
     * @param reqVO 查询条件
     * @return 礼品卡商品关联信息列表
     */
    List<TzGiftCardProdDO> getGiftCardProdList(TzGiftCardProdPageReqVO reqVO);

    /**
     * 获得礼品卡商品关联信息分页
     *
     * @param pageReqVO 分页查询
     * @return 礼品卡商品关联信息分页
     */
    PageResult<TzGiftCardProdDO> getGiftCardProdPage(TzGiftCardProdPageReqVO pageReqVO);

    PageResult<TzGiftCardProdDO> getGiftCardProdPage(TzGiftCardProdPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入礼品卡商品关联信息
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);
}
