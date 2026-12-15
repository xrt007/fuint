package com.fuint.common.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.common.dto.GoodsDto;
import com.fuint.common.dto.GoodsSpecValueDto;
import com.fuint.common.dto.GoodsTopDto;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.module.mt.controller.admin.goods.vo.MtGoodsPageReqVO;
import com.fuint.module.mt.controller.admin.goods.vo.MtGoodsSaveReqVO;
import com.fuint.module.mt.controller.admin.goods.vo.MtGoodsUpdateStatusReqVO;
import com.fuint.repository.model.MtGoods;
import com.fuint.repository.model.MtGoodsSku;
import com.fuint.repository.model.MtGoodsSpec;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 商品 Service 接口
 *
 * @author yunchao
 */
public interface GoodsService extends IService<MtGoods> {

    /**
     * 分页查询商品列表
     *
     * @param  paginationRequest
     * @return
     */
    PaginationResponse<GoodsDto> queryGoodsListByPagination(PaginationRequest paginationRequest) throws BusinessCheckException;

    /**
     * 保存商品
     *
     * @param  reqDto
     * @throws BusinessCheckException
     * @return
     */
    MtGoods saveGoods(MtGoods reqDto) throws BusinessCheckException;

    /**
     * 根据ID获取商品信息
     *
     * @param  id 商品ID
     * @throws BusinessCheckException
     * @return
     */
    MtGoods queryGoodsById(Integer id) throws BusinessCheckException;

    /**
     * 根据编码获取商品信息
     *
     * @param  merchantId
     * @param  goodsNo
     * @throws BusinessCheckException
     * @return
     */
    MtGoods queryGoodsByGoodsNo(Integer merchantId, String goodsNo) throws BusinessCheckException;

    /**
     * 根据条码获取sku信息
     *
     * @param  skuNo skuNo
     * @throws BusinessCheckException
     * @return
     * */
    MtGoodsSku getSkuInfoBySkuNo(String skuNo) throws BusinessCheckException;

    /**
     * 根据ID获取商品详情
     *
     * @param  id
     * @throws BusinessCheckException
     * @return
     */
    GoodsDto getGoodsDetail(Integer id, boolean getDeleteSpec) throws InvocationTargetException, IllegalAccessException;

    /**
     * 根据ID删除
     *
     * @param  id       ID
     * @param  operator 操作人
     * @throws BusinessCheckException
     * @return
     */
    void deleteGoods(Integer id, String operator) throws BusinessCheckException;

    /**
     * 获取店铺的商品列表
     *
     * @param storeId
     * @param keyword
     * @param cateId
     * @param page
     * @param pageSize
     * @return
     * */
    Map<String, Object> getStoreGoodsList(Integer storeId, String keyword, Integer cateId, Integer page, Integer pageSize) throws BusinessCheckException;

    /**
     * 根据skuId获取规格列表
     *
     * @param skuId
     * @return
     * */
    List<GoodsSpecValueDto> getSpecListBySkuId(Integer skuId) throws BusinessCheckException;

    /**
     * 获取规格详情
     *
     * @param specId
     * @return
     * */
    MtGoodsSpec getSpecDetail(Integer specId);

    /**
     * 更新已售数量
     *
     * @param goodsId 商品ID
     * @return
     * */
    Boolean updateInitSale(Integer goodsId);

    /**
     * 获取选择商品列表
     *
     * @param params 查询参数
     * @return
     */
    PaginationResponse<GoodsDto> selectGoodsList(Map<String, Object> params) throws BusinessCheckException;

    /**
     * 获取商品销售排行榜
     *
     * @param merchantId 商户ID
     * @param storeId 店铺ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return
     * */
    List<GoodsTopDto> getGoodsSaleTopList(Integer merchantId, Integer storeId, Date startTime, Date endTime);

    /**
     * 创建商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createGoods(@Valid MtGoodsSaveReqVO createReqVO);

    /**
     * 更新商品
     *
     * @param updateReqVO 更新信息
     */
    void updateGoods(@Valid MtGoodsSaveReqVO updateReqVO);

    /**
     * 更新商品状态
     *
     * @param updateReqVO 更新状态
     */
    void updateGoodsStatus(MtGoodsUpdateStatusReqVO updateReqVO);

    /**
     * 删除商品
     *
     * @param ids 编号
     */
    void deleteGoods(List<Integer> ids);

    /**
     * 获得商品
     *
     * @param id 编号
     * @return 商品
     */
    MtGoods getGoods(Integer id);

    MtGoods getGoods(MtGoodsPageReqVO reqVO);

    /**
     * 获得商品列表
     *
     * @param reqVO 查询条件
     * @return 商品列表
     */
    List<MtGoods> getGoodsList(MtGoodsPageReqVO reqVO);

    /**
     * 获得商品分页
     *
     * @param pageReqVO 分页查询
     * @return 商品分页
     */
    PageResult<MtGoods> getGoodsPage(MtGoodsPageReqVO pageReqVO);

    PageResult<MtGoods> getGoodsPage(MtGoodsPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入商品
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);
}
