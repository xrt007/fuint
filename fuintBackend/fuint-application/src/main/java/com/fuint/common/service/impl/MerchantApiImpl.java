package com.fuint.common.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import com.fuint.common.filter.merchant.MerchantContextHolder;
import com.fuint.common.service.MerchantApi;
import com.fuint.repository.mapper.MtMerchantMapper;
import com.fuint.repository.model.MtMerchant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class MerchantApiImpl implements MerchantApi {


    @Resource
    private MtMerchantMapper mtMerchantMapper;

    @Override
    public List<Long> getMerchantIdList() {
        return mtMerchantMapper.selectList().stream().map(it -> (long) it.getId()).collect(Collectors.toList());
    }

    @Override
    public void validateMerchant(Long id) {
        if (null == id || id == 0L) {
            return;
        }
        MtMerchant tenant = getMerchant(id);
        if (tenant == null) {
            throw ServiceExceptionUtil.exception("商户不存在");
        }
        if (!tenant.getStatus().equals("A")) {
            throw ServiceExceptionUtil.exception("商户已禁用");
        }
    }

    @Override
    public MtMerchant getMerchant(Long id) {
        return mtMerchantMapper.selectOne(MtMerchant::getId, id);
    }

    @Override
    public Long getMerchantId(String merchantNo) {
        if (merchantNo == null || StrUtil.isEmpty(merchantNo)) {
            return 0L;
        }
        MtMerchant mtMerchant = mtMerchantMapper.queryMerchantByNo(merchantNo);
        if (mtMerchant != null) {
            return (long) mtMerchant.getId();
        } else {
            return 0L;
        }
    }

    @Override
    public boolean isSystemMerchant() {
        return isSystemMerchant(MerchantContextHolder.getMerchantId());
    }

    @Override
    public boolean validateIsSystemMerchant() {
        boolean systemMerchant = isSystemMerchant();
        if (!systemMerchant) {
            throw ServiceExceptionUtil.exception("不是系统商户"); // 不是系统租户，抛出异常。也可以返回 false，但是不建议这样�
        }
        return systemMerchant;
    }

    @Override
    public boolean isSystemMerchant(Long merchantId) {
        if (null == merchantId || merchantId == 0L) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isSystemMerchant(String merchantNo) {
        Long merchantId = getMerchantId(merchantNo);
        return isSystemMerchant(merchantId);
    }


}
