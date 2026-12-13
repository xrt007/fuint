package com.fuint.repository.tz.mapper.giftcardgroup;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupPageReqVO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import org.apache.ibatis.annotations.Mapper;


/**
 * 礼品卡分组 Mapper
 *
 * @author yunchao
 */
@Mapper
public interface TzGiftCardGroupMapper extends BaseMapperX<TzGiftCardGroupDO> {

    default PageResult<TzGiftCardGroupDO> selectPage(TzGiftCardGroupPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TzGiftCardGroupDO>()
                .likeIfPresent(TzGiftCardGroupDO::getName, reqVO.getName())
                .likeIfPresent(TzGiftCardGroupDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(TzGiftCardGroupDO::getBusinessLicensePic, reqVO.getBusinessLicensePic())
                .likeIfPresent(TzGiftCardGroupDO::getConcatName, reqVO.getConcatName())
                .eqIfPresent(TzGiftCardGroupDO::getConcatMobile, reqVO.getConcatMobile())
                .eqIfPresent(TzGiftCardGroupDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(TzGiftCardGroupDO::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(TzGiftCardGroupDO::getUpdateDate, reqVO.getUpdateDate())
                .eqIfPresent(TzGiftCardGroupDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(TzGiftCardGroupDO::getId));
    }

}
