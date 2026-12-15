package com.fuint.module.tz.service.shoppropdata;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataPageReqVO;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataSaveReqVO;
import com.fuint.module.tz.controller.admin.shoppropdata.vo.TzShopPropDataUpdateStatusReqVO;
import com.fuint.repository.tz.model.shoppropdata.TzShopPropDataDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 店铺属性内容 Service 接口
 *
 * @author yunchao
 */
public interface TzShopPropDataService extends IService<TzShopPropDataDO> {

    /**
     * 创建店铺属性内容
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createShopPropData(@Valid TzShopPropDataSaveReqVO createReqVO);

    /**
     * 更新店铺属性内容
     *
     * @param updateReqVO 更新信息
     */
    void updateShopPropData(@Valid TzShopPropDataSaveReqVO updateReqVO);

    /**
     * 更新店铺属性内容状态
     *
     * @param updateReqVO 更新状态
     */
    void updateShopPropDataStatus(TzShopPropDataUpdateStatusReqVO updateReqVO);

    /**
     * 删除店铺属性内容
     *
     * @param ids 编号
     */
    void deleteShopPropData(List<Long> ids);

    /**
     * 获得店铺属性内容
     *
     * @param id 编号
     * @return 店铺属性内容
     */
    TzShopPropDataDO getShopPropData(Long id);

    TzShopPropDataDO getShopPropData(TzShopPropDataPageReqVO reqVO);

    /**
     * 获得店铺属性内容列表
     *
     * @param reqVO 查询条件
     * @return 店铺属性内容列表
     */
    List<TzShopPropDataDO> getShopPropDataList(TzShopPropDataPageReqVO reqVO);

    /**
     * 获得店铺属性内容分页
     *
     * @param pageReqVO 分页查询
     * @return 店铺属性内容分页
     */
    PageResult<TzShopPropDataDO> getShopPropDataPage(TzShopPropDataPageReqVO pageReqVO);

    PageResult<TzShopPropDataDO> getShopPropDataPage(TzShopPropDataPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入店铺属性内容
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);
}
