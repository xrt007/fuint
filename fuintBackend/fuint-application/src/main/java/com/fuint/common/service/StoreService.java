package com.fuint.common.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.common.dto.StoreDto;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.module.mt.controller.admin.store.vo.MtStorePageReqVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreSaveReqVO;
import com.fuint.module.mt.controller.admin.store.vo.MtStoreUpdateStatusReqVO;
import com.fuint.module.tz.controller.app.vo.ShopDataVo;
import com.fuint.repository.model.MtStore;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 店铺 Service 接口
 *
 * @author yunchao
 */
public interface StoreService extends IService<MtStore> {

    /**
     * 分页查询店铺列表
     *
     * @param paginationRequest
     * @return
     */
    PaginationResponse<StoreDto> queryStoreListByPagination(PaginationRequest paginationRequest) throws BusinessCheckException;

    /**
     * 保存店铺信息
     *
     * @param reqStoreDto
     * @throws BusinessCheckException
     */
    MtStore saveStore(StoreDto reqStoreDto) throws BusinessCheckException;

    /**
     * 获取系统默认店铺
     *
     * @return
     * @throws BusinessCheckException
     */
    MtStore getDefaultStore(String merchantNo) throws BusinessCheckException;

    /**
     * 根据店铺ID获取店铺信息
     *
     * @param id 店铺ID
     * @return
     * @throws BusinessCheckException
     */
    MtStore queryStoreById(Integer id) throws BusinessCheckException;

    /**
     * 根据店铺名称获取店铺信息
     *
     * @param storeName 店铺名称
     * @throws BusinessCheckException
     */
    StoreDto queryStoreByName(String storeName) throws BusinessCheckException;

    /**
     * 根据店铺ID查询店铺信息
     *
     * @param id 店铺ID
     * @return
     * @throws BusinessCheckException
     */
    StoreDto queryStoreDtoById(Integer id) throws BusinessCheckException;

    /**
     * 更新店铺状态
     *
     * @param id       店铺ID
     * @param operator 操作人
     * @param status   状态
     * @throws BusinessCheckException
     */
    void updateStatus(Integer id, String operator, String status) throws BusinessCheckException;

    /**
     * 根据条件查询店铺列表
     *
     * @param params 查询参数
     * @return
     */
    List<MtStore> queryStoresByParams(Map<String, Object> params) throws BusinessCheckException;

    /**
     * 根据距离远近查找店铺
     *
     * @param merchantNo 商户号
     * @param keyword    关键字
     * @param latitude   维度
     * @param longitude  经度
     * @return
     */
    List<MtStore> queryByDistance(String merchantNo, String keyword, String latitude, String longitude) throws BusinessCheckException;

    /**
     * 获取店铺名称
     *
     * @param storeIds 店铺ID
     * @return
     */
    String getStoreNames(String storeIds);

    /**
     * 创建店铺
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStore(@Valid MtStoreSaveReqVO createReqVO);

    /**
     * 更新店铺
     *
     * @param updateReqVO 更新信息
     */
    void updateStore(@Valid MtStoreSaveReqVO updateReqVO);

    /**
     * 更新店铺状态
     *
     * @param updateReqVO 更新状态
     */
    void updateStoreStatus(MtStoreUpdateStatusReqVO updateReqVO);

    /**
     * 删除店铺
     *
     * @param ids 编号
     */
    void deleteStore(List<Integer> ids);

    /**
     * 获得店铺
     *
     * @param id 编号
     * @return 店铺
     */
    MtStore getStore(Integer id);
    MtStore getStore(MtStorePageReqVO reqVO);

    /**
     * 获得店铺列表
     *
     * @param reqVO 查询条件
     * @return 店铺列表
     */
    List<MtStore> getStoreList(MtStorePageReqVO reqVO);

    /**
     * 获得店铺分页
     *
     * @param pageReqVO 分页查询
     * @return 店铺分页
     */
    PageResult<MtStore> getStorePage(MtStorePageReqVO pageReqVO);
    PageResult<MtStore> getStorePage(MtStorePageReqVO pageReqVO, Boolean withBindRel);

    /**
    * 用于 Excel导入店铺
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    String importData(MultipartFile file, Integer userId);

    ResponseEntity importConfigData(MultipartFile file, boolean isUpdateSupport);

    List<MtStore> getShopNames(List<Long> shopIdsAll);

    ShopDataVo staticDataShop(Long cashierId, Integer storeId, Integer allTimeFlag, String dateStartToday);
}
