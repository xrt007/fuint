package com.fuint.module.tz.service.giftcardworkflow;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowUpdateStatusReqVO;
import com.fuint.repository.tz.model.giftcardworkflow.TzGiftCardWorkFlowDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 专用卡管理 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardWorkFlowService extends IService<TzGiftCardWorkFlowDO> {

    /**
     * 创建专用卡管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGiftCardWorkFlow(@Valid TzGiftCardWorkFlowSaveReqVO createReqVO);

    /**
     * 更新专用卡管理
     *
     * @param updateReqVO 更新信息
     */
    void updateGiftCardWorkFlow(@Valid TzGiftCardWorkFlowSaveReqVO updateReqVO);

    /**
     * 更新专用卡管理状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGiftCardWorkFlowStatus(TzGiftCardWorkFlowUpdateStatusReqVO updateReqVO);

    /**
     * 删除专用卡管理
     *
     * @param ids 编号
     */
    void deleteGiftCardWorkFlow(List<Long> ids);

    /**
     * 获得专用卡管理
     *
     * @param id 编号
     * @return 专用卡管理
     */
    TzGiftCardWorkFlowDO getGiftCardWorkFlow(Long id);

    TzGiftCardWorkFlowDO getGiftCardWorkFlow(TzGiftCardWorkFlowPageReqVO reqVO);

    /**
     * 获得专用卡管理列表
     *
     * @param reqVO 查询条件
     * @return 专用卡管理列表
     */
    List<TzGiftCardWorkFlowDO> getGiftCardWorkFlowList(TzGiftCardWorkFlowPageReqVO reqVO);

    /**
     * 获得专用卡管理分页
     *
     * @param pageReqVO 分页查询
     * @return 专用卡管理分页
     */
    PageResult<TzGiftCardWorkFlowDO> getGiftCardWorkFlowPage(TzGiftCardWorkFlowPageReqVO pageReqVO);

    PageResult<TzGiftCardWorkFlowDO> getGiftCardWorkFlowPage(TzGiftCardWorkFlowPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入专用卡管理
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);

    Boolean submitShenhe(@RequestBody TzGiftCardWorkFlowSaveReqVO giftCardWorkFlow);
}
