package com.fuint.module.tz.service.shopproptype;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.shopproptype.vo.ShopPropVo;
import com.fuint.module.tz.controller.admin.shopproptype.vo.TzShopPropTypePageReqVO;
import com.fuint.module.tz.controller.admin.shopproptype.vo.TzShopPropTypeSaveReqVO;
import com.fuint.module.tz.controller.admin.shopproptype.vo.TzShopPropTypeUpdateStatusReqVO;
import com.fuint.repository.tz.model.shopproptype.TzShopPropTypeDO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 店铺属性 Service 接口
 *
 * @author yunchao
 */
public interface TzShopPropTypeService extends IService<TzShopPropTypeDO> {

    /**
     * 创建店铺属性
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createShopPropType(@Valid TzShopPropTypeSaveReqVO createReqVO);

    /**
     * 更新店铺属性
     *
     * @param updateReqVO 更新信息
     */
    void updateShopPropType(@Valid TzShopPropTypeSaveReqVO updateReqVO);

    /**
     * 更新店铺属性状态
     *
     * @param updateReqVO 更新状态
     */
    void updateShopPropTypeStatus(TzShopPropTypeUpdateStatusReqVO updateReqVO);

    /**
     * 删除店铺属性
     *
     * @param ids 编号
     */
    void deleteShopPropType(List<Long> ids);

    /**
     * 获得店铺属性
     *
     * @param id 编号
     * @return 店铺属性
     */
    TzShopPropTypeDO getShopPropType(Long id);

    TzShopPropTypeDO getShopPropType(TzShopPropTypePageReqVO reqVO);

    /**
     * 获得店铺属性列表
     *
     * @param reqVO 查询条件
     * @return 店铺属性列表
     */
    List<TzShopPropTypeDO> getShopPropTypeList(TzShopPropTypePageReqVO reqVO);

    /**
     * 获得店铺属性分页
     *
     * @param pageReqVO 分页查询
     * @return 店铺属性分页
     */
    PageResult<TzShopPropTypeDO> getShopPropTypePage(TzShopPropTypePageReqVO pageReqVO);

    PageResult<TzShopPropTypeDO> getShopPropTypePage(TzShopPropTypePageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入店铺属性
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);

    @Cacheable(cacheNames = "listByPropType", key = "#propType + '_1'")
    List<ShopPropVo> listByPropType(String propType);
}
