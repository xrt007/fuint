package com.fuint.repository.tz.mapper.giftcardprod;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fuint.module.tz.controller.admin.giftcardprod.vo.TzGiftCardProdPageReqVO;
import com.fuint.repository.tz.model.giftcardprod.TzGiftCardProdDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 礼品卡商品关联信息 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzGiftCardProdMapper extends BaseMapperX<TzGiftCardProdDO> {

    default PageResult<TzGiftCardProdDO> selectPage(TzGiftCardProdPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzGiftCardProdDO>()
                .eqIfPresent(TzGiftCardProdDO::getGiftCardId, reqVO.getGiftCardId())
                .eqIfPresent(TzGiftCardProdDO::getProdId, reqVO.getProdId())
                .orderByDesc(TzGiftCardProdDO::getGiftCardProdId));
    }

    default List<TzGiftCardProdDO> selectByProdId(Long prodId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardProdDO>().eq(TzGiftCardProdDO::getProdId, prodId));
    }

    default List<TzGiftCardProdDO> selectByGiftCardId(Long giftCardId) {
        return selectList(new LambdaQueryWrapper<TzGiftCardProdDO>().eq(TzGiftCardProdDO::getGiftCardId, giftCardId));
    }
}
