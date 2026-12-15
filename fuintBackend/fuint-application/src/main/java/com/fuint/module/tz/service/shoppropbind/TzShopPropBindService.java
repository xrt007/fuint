package com.fuint.module.tz.service.shoppropbind;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindPageReqVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindSaveReqVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindUpdateStatusReqVO;
import com.fuint.repository.tz.model.shoppropbind.TzShopPropBindDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 商家属性绑定 Service 接口
 *
 * @author yunchao
 */
public interface TzShopPropBindService extends IService<TzShopPropBindDO> {

    /**
     * 创建商家属性绑定
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createShopPropBind(@Valid TzShopPropBindSaveReqVO createReqVO);

    /**
     * 更新商家属性绑定
     *
     * @param updateReqVO 更新信息
     */
    void updateShopPropBind(@Valid TzShopPropBindSaveReqVO updateReqVO);

    /**
     * 更新商家属性绑定状态
     *
     * @param updateReqVO 更新状态
     */
    void updateShopPropBindStatus(TzShopPropBindUpdateStatusReqVO updateReqVO);

    /**
     * 删除商家属性绑定
     *
     * @param ids 编号
     */
    void deleteShopPropBind(List<Long> ids);

    /**
     * 获得商家属性绑定
     *
     * @param id 编号
     * @return 商家属性绑定
     */
    TzShopPropBindDO getShopPropBind(Long id);

    TzShopPropBindDO getShopPropBind(TzShopPropBindPageReqVO reqVO);

    /**
     * 获得商家属性绑定列表
     *
     * @param reqVO 查询条件
     * @return 商家属性绑定列表
     */
    List<TzShopPropBindDO> getShopPropBindList(TzShopPropBindPageReqVO reqVO);

    /**
     * 获得商家属性绑定分页
     *
     * @param pageReqVO 分页查询
     * @return 商家属性绑定分页
     */
    PageResult<TzShopPropBindDO> getShopPropBindPage(TzShopPropBindPageReqVO pageReqVO);

    PageResult<TzShopPropBindDO> getShopPropBindPage(TzShopPropBindPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入商家属性绑定
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);
}
