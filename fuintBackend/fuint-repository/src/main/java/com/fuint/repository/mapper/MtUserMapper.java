package com.fuint.repository.mapper;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.fuint.module.mt.controller.admin.user.vo.MtUserPageReqVO;
import com.fuint.repository.bean.MemberTopBean;
import com.fuint.repository.model.MtUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


/**
 * 会员个人信息 Mapper 接口
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Mapper
public interface MtUserMapper extends BaseMapperX<MtUser> {

    List<MtUser> queryMemberByMobile(@Param("merchantId") Integer merchantId, @Param("mobile") String mobile);

    List<MtUser> queryMemberByName(@Param("merchantId") Integer merchantId, @Param("name") String name);

    MtUser queryMemberByOpenId(@Param("merchantId") Integer merchantId, @Param("openId") String openId);

    List<MtUser> findMembersByUserNo(@Param("merchantId") Integer merchantId, @Param("userNo") String userNo);

    void updateActiveTime(@Param("userId") Integer userId, @Param("updateTime") Date updateTime);

    void updateUserBalance(@Param("merchantId") Integer merchantId, @Param("userIds") List<Integer> userIds, @Param("amount") BigDecimal amount);

    void resetMobile(@Param("mobile") String mobile, @Param("userId") Integer userId);

    Long getUserCount(@Param("merchantId") Integer merchantId);

    Long getStoreUserCount(@Param("storeId") Integer storeId);

    Long getUserCountByTime(@Param("merchantId") Integer merchantId, @Param("beginTime") Date beginTime, @Param("endTime") Date endTime);

    Long getStoreUserCountByTime(@Param("storeId") Integer storeId, @Param("beginTime") Date beginTime, @Param("endTime") Date endTime);

    List<MemberTopBean> getMemberConsumeTopList(@Param("merchantId") Integer merchantId, @Param("storeId") Integer storeId, @Param("startTime") Date startTime, @Param("endTime") Date endTime);

    List<Integer> getUserIdList(@Param("merchantId") Integer merchantId, @Param("storeId") Integer storeId);

    List<MtUser> searchMembers(@Param("merchantId") Integer merchantId, @Param("keyword") String keyword);

    default PageResult<MtUser> selectPage(MtUserPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MtUser>()
                .eqIfPresent(MtUser::getMobile, reqVO.getMobile())
                .eqIfPresent(MtUser::getGroupId, reqVO.getGroupId())
                .eqIfPresent(MtUser::getUserNo, reqVO.getUserNo())
                .eqIfPresent(MtUser::getAvatar, reqVO.getAvatar())
                .likeIfPresent(MtUser::getName, reqVO.getName())
                .eqIfPresent(MtUser::getOpenId, reqVO.getOpenId())
                .eqIfPresent(MtUser::getIdcard, reqVO.getIdcard())
                .eqIfPresent(MtUser::getGradeId, reqVO.getGradeId())
                .betweenIfPresent(MtUser::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(MtUser::getEndTime, reqVO.getEndTime())
                .eqIfPresent(MtUser::getBalance, reqVO.getBalance())
                .eqIfPresent(MtUser::getPoint, reqVO.getPoint())
                .eqIfPresent(MtUser::getSex, reqVO.getSex())
                .eqIfPresent(MtUser::getBirthday, reqVO.getBirthday())
                .eqIfPresent(MtUser::getCarNo, reqVO.getCarNo())
                .eqIfPresent(MtUser::getSource, reqVO.getSource())
                .eqIfPresent(MtUser::getPassword, reqVO.getPassword())
                .eqIfPresent(MtUser::getSalt, reqVO.getSalt())
                .eqIfPresent(MtUser::getAddress, reqVO.getAddress())
                .eqIfPresent(MtUser::getMerchantId, reqVO.getMerchantId())
                .eqIfPresent(MtUser::getStoreId, reqVO.getStoreId())
                .eqIfPresent(MtUser::getIsStaff, reqVO.getIsStaff())
                .betweenIfPresent(MtUser::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(MtUser::getUpdateTime, reqVO.getUpdateTime())
                .eqIfPresent(MtUser::getStatus, reqVO.getStatus())
                .eqIfPresent(MtUser::getDescription, reqVO.getDescription())
                .eqIfPresent(MtUser::getOperator, reqVO.getOperator())
                .orderByDesc(MtUser::getId));
    }

}
