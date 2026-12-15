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
public interface MerchantApi {

    /**
     * 获得所有租户
     *
     * @return 租户编号数组
     */
    List<Long> getMerchantIdList();

    /**
     * 校验租户是否合法
     *
     * @param id 租户编号
     */
    void validateMerchant(Long id);

    /**
     * 获取微信小程序服务
     * @param id 租户编号
     * @return
     */

    MtMerchant getMerchant(Long id);
    Long getMerchantId(String merchantNo);

    boolean isSystemMerchant();
    boolean validateIsSystemMerchant();
    boolean isSystemMerchant(Long merchantId);
    boolean isSystemMerchant(String merchantNo);
}
