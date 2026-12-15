package com.fuint.common.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantPageReqVO;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantSaveReqVO;
import com.fuint.module.mt.controller.admin.merchant.vo.MtMerchantUpdateStatusReqVO;
import com.fuint.repository.model.MtMerchant;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 商户 Service 接口
 *
 * @author yunchao
 */
public interface MerchantService extends IService<MtMerchant> {

    /**
     * 分页查询商户列表
     *
     * @param paginationRequest
     * @return
     */
    PaginationResponse<MtMerchant> queryMerchantListByPagination(PaginationRequest paginationRequest) throws BusinessCheckException;

    /**
     * 保存商户信息
     *
     * @param mtMerchant
     * @return
     * @throws BusinessCheckException
     */
    MtMerchant saveMerchant(MtMerchant mtMerchant) throws BusinessCheckException;

    /**
     * 根据ID获取商户信息
     *
     * @param id 商户ID
     * @return
     * @throws BusinessCheckException
     */
    MtMerchant queryMerchantById(Integer id) throws BusinessCheckException;

    /**
     * 根据名称获取商户信息
     *
     * @param name 商户名称
     * @return
     * @throws BusinessCheckException
     */
    MtMerchant queryMerchantByName(String name) throws BusinessCheckException;

    /**
     * 根据商户号获取商户信息
     *
     * @param merchantNo 商户号
     * @return
     */
    MtMerchant queryMerchantByNo(String merchantNo);

    /**
     * 根据商户号获取商户ID
     *
     * @param merchantNo 商户号
     * @return
     */
    Integer getMerchantId(String merchantNo);

    /**
     * 更新商户状态
     *
     * @param id       商户ID
     * @param operator 操作人
     * @param status   状态
     * @return
     * @throws BusinessCheckException
     */
    void updateStatus(Integer id, String operator, String status) throws BusinessCheckException;

    /**
     * 根据条件查询商户
     *
     * @param params 查询参数
     * @return
     */
    List<MtMerchant> queryMerchantByParams(Map<String, Object> params) throws BusinessCheckException;

    /**
     * 创建商户
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMerchant(@Valid MtMerchantSaveReqVO createReqVO);

    /**
     * 更新商户
     *
     * @param updateReqVO 更新信息
     */
    void updateMerchant(@Valid MtMerchantSaveReqVO updateReqVO);

    /**
     * 更新商户状态
     *
     * @param updateReqVO 更新状态
     */
    void updateMerchantStatus(MtMerchantUpdateStatusReqVO updateReqVO);

    /**
     * 删除商户
     *
     * @param ids 编号
     */
    void deleteMerchant(List<Integer> ids);

    /**
     * 获得商户
     *
     * @param id 编号
     * @return 商户
     */
    MtMerchant getMerchant(Integer id);
    MtMerchant getMerchant(MtMerchantPageReqVO reqVO);

    /**
     * 获得商户列表
     *
     * @param reqVO 查询条件
     * @return 商户列表
     */
    List<MtMerchant> getMerchantList(MtMerchantPageReqVO reqVO);

    /**
     * 获得商户分页
     *
     * @param pageReqVO 分页查询
     * @return 商户分页
     */
    PageResult<MtMerchant> getMerchantPage(MtMerchantPageReqVO pageReqVO);
    PageResult<MtMerchant> getMerchantPage(MtMerchantPageReqVO pageReqVO, Boolean withBindRel);

    /**
    * 用于 Excel导入商户
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);
}
