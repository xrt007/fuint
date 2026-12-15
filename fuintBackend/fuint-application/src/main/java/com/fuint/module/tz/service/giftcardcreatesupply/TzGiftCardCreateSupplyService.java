package com.fuint.module.tz.service.giftcardcreatesupply;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo.TzGiftCardCreateSupplyPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo.TzGiftCardCreateSupplySaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo.TzGiftCardCreateSupplyShenheReqVO;
import com.fuint.module.tz.controller.admin.giftcardcreatesupply.vo.TzGiftCardCreateSupplyUpdateStatusReqVO;
import com.fuint.repository.tz.model.giftcardcreatesupply.TzGiftCardCreateSupplyDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 制卡申请 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardCreateSupplyService extends IService<TzGiftCardCreateSupplyDO> {

    /**
     * 创建制卡申请
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGiftCardCreateSupply(@Valid TzGiftCardCreateSupplySaveReqVO createReqVO);

    /**
     * 更新制卡申请
     *
     * @param updateReqVO 更新信息
     */
    void updateGiftCardCreateSupply(@Valid TzGiftCardCreateSupplySaveReqVO updateReqVO);

    /**
     * 更新制卡申请状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGiftCardCreateSupplyStatus(TzGiftCardCreateSupplyUpdateStatusReqVO updateReqVO);

    /**
     * 删除制卡申请
     *
     * @param ids 编号
     */
    void deleteGiftCardCreateSupply(List<Long> ids);

    /**
     * 获得制卡申请
     *
     * @param id 编号
     * @return 制卡申请
     */
    TzGiftCardCreateSupplyDO getGiftCardCreateSupply(Long id);
    TzGiftCardCreateSupplyDO getGiftCardCreateSupply(TzGiftCardCreateSupplyPageReqVO reqVO);

    /**
     * 获得制卡申请列表
     *
     * @param reqVO 查询条件
     * @return 制卡申请列表
     */
    List<TzGiftCardCreateSupplyDO> getGiftCardCreateSupplyList(TzGiftCardCreateSupplyPageReqVO reqVO);

    /**
     * 获得制卡申请分页
     *
     * @param pageReqVO 分页查询
     * @return 制卡申请分页
     */
    PageResult<TzGiftCardCreateSupplyDO> getGiftCardCreateSupplyPage(TzGiftCardCreateSupplyPageReqVO pageReqVO);
    PageResult<TzGiftCardCreateSupplyDO> getGiftCardCreateSupplyPage(TzGiftCardCreateSupplyPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入制卡申请
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);

    @Transactional(rollbackFor = Exception.class)
    Boolean submitShenhe(TzGiftCardCreateSupplyShenheReqVO supply);
}
