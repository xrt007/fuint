package com.fuint.module.tz.service.giftcardgroup;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupUpdateStatusReqVO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 礼品卡分组 Service 接口
 *
 * @author yunchao
 */
public interface TzGiftCardGroupService extends IService<TzGiftCardGroupDO> {

    /**
     * 创建礼品卡分组
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGiftCardGroup(@Valid TzGiftCardGroupSaveReqVO createReqVO);

    /**
     * 更新礼品卡分组
     *
     * @param updateReqVO 更新信息
     */
    void updateGiftCardGroup(@Valid TzGiftCardGroupSaveReqVO updateReqVO);

    /**
     * 更新礼品卡分组状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGiftCardGroupStatus(TzGiftCardGroupUpdateStatusReqVO updateReqVO);

    /**
     * 删除礼品卡分组
     *
     * @param ids 编号
     */
    void deleteGiftCardGroup(List<Long> ids);

    /**
     * 获得礼品卡分组
     *
     * @param id 编号
     * @return 礼品卡分组
     */
    TzGiftCardGroupDO getGiftCardGroup(Long id);
    TzGiftCardGroupDO getGiftCardGroup(TzGiftCardGroupPageReqVO reqVO);

    /**
     * 获得礼品卡分组列表
     *
     * @param reqVO 查询条件
     * @return 礼品卡分组列表
     */
    List<TzGiftCardGroupDO> getGiftCardGroupList(TzGiftCardGroupPageReqVO reqVO);

    /**
     * 获得礼品卡分组分页
     *
     * @param pageReqVO 分页查询
     * @return 礼品卡分组分页
     */
    PageResult<TzGiftCardGroupDO> getGiftCardGroupPage(TzGiftCardGroupPageReqVO pageReqVO);
    PageResult<TzGiftCardGroupDO> getGiftCardGroupPage(TzGiftCardGroupPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入礼品卡分组
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);
}
