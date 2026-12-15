package com.fuint.module.tz.controller.app.giftcarduserecord;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.fuint.common.dto.StaffDto;
import com.fuint.common.dto.UserInfo;
import com.fuint.common.service.MemberService;
import com.fuint.common.service.StaffService;
import com.fuint.common.util.TokenUtil;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.TzGiftCardUseRecordPageReqVO;
import com.fuint.module.tz.controller.admin.giftcarduserecord.vo.TzGiftCardUseRecordUpdateStatusReqVO;
import com.fuint.module.tz.controller.app.giftcarduserecord.vo.AppTzGiftCardUseRecordPageReqVO;
import com.fuint.module.tz.controller.app.giftcarduserecord.vo.AppTzGiftCardUseRecordRespVO;
import com.fuint.module.tz.controller.app.giftcarduserecord.vo.AppTzGiftCardUseRecordUpdateStatusReqVO;
import com.fuint.module.tz.service.giftcarduserecord.TzGiftCardUseRecordService;
import com.fuint.repository.model.MtUser;
import com.fuint.repository.tz.model.giftcarduserecord.TzGiftCardUseRecordDO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Api(tags = "礼品卡使用记录管理-用户 APP")
@RestController
@RequestMapping("/merchantApi/tz/giftCardUseRecord")
@Validated
@Slf4j
@AllArgsConstructor
public class AppTzGiftCardUseRecordController {

    @Resource
    private TzGiftCardUseRecordService tzGiftCardUseRecordService;

    @Resource
    private StaffService staffService;

    @Resource
    private MemberService memberService;


    @PutMapping("/update-status")
    @ApiOperation(value = "更新状态-礼品卡使用记录", hidden = true)
    public CommonResult<Boolean> updateGiftCardUseRecordStatus(@Valid @RequestBody AppTzGiftCardUseRecordUpdateStatusReqVO updateReqVO) {
        TzGiftCardUseRecordUpdateStatusReqVO reqVO = BeanUtils.toBean(updateReqVO, TzGiftCardUseRecordUpdateStatusReqVO.class);
        tzGiftCardUseRecordService.updateGiftCardUseRecordStatus(reqVO);
        return success(true);
    }


    @GetMapping("/get")
    @ApiOperation(value = "获得详情-礼品卡使用记录", hidden = true)
    public CommonResult<AppTzGiftCardUseRecordRespVO> getGiftCardUseRecord(AppTzGiftCardUseRecordPageReqVO reqVO) {
        TzGiftCardUseRecordPageReqVO pageReqVO = BeanUtils.toBean(reqVO, TzGiftCardUseRecordPageReqVO.class);
        TzGiftCardUseRecordDO giftCardUseRecord = tzGiftCardUseRecordService.getGiftCardUseRecord(pageReqVO);
        return success(BeanUtils.toBean(giftCardUseRecord, AppTzGiftCardUseRecordRespVO.class));
    }

    @GetMapping("/page")
    @ApiOperation(value = "查询-分页-礼品卡使用记录", hidden = true)
    public CommonResult<PageResult<AppTzGiftCardUseRecordRespVO>> getGiftCardUseRecordPage(@Valid AppTzGiftCardUseRecordPageReqVO reqVO) {
        TzGiftCardUseRecordPageReqVO req = BeanUtils.toBean(reqVO, TzGiftCardUseRecordPageReqVO.class);

        UserInfo userInfo = TokenUtil.getClientUserInfo();
        if (null == userInfo) {
            return CommonResult.error("用户未登录");
        }

        MtUser mtUser = memberService.queryMemberById(userInfo.getId());
        StaffDto staffInfo = staffService.getStaffInfoByMobile(mtUser.getMobile());
        if (null == staffInfo) {
            return CommonResult.error("该账号不是商户");
        }

        if (staffInfo.getMerchantId() != 0) {
            req.setMerchantId((long)staffInfo.getMerchantId());
        }

        if (staffInfo.getStoreId() != 0) {
            req.setStoreId((long)staffInfo.getStoreId());
        }

        PageResult<TzGiftCardUseRecordDO> pageResult = tzGiftCardUseRecordService.getGiftCardUseRecordPage(req);
        return success(BeanUtils.toBean(pageResult, AppTzGiftCardUseRecordRespVO.class));
    }

    @GetMapping("/page-simple")
    @ApiOperation(value = "查询-分页-适合下拉筛选-礼品卡使用记录", hidden = true)
    public CommonResult<PageResult<AppTzGiftCardUseRecordRespVO>> getGiftCardUseRecordPageSimple(@Valid AppTzGiftCardUseRecordPageReqVO reqVO) {
        return getGiftCardUseRecordPage(reqVO);
    }

    @GetMapping("/list")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡使用记录", hidden = true)
    public CommonResult<List<AppTzGiftCardUseRecordRespVO>> getGiftCardUseRecordList(@Valid AppTzGiftCardUseRecordPageReqVO reqVO) {
        TzGiftCardUseRecordPageReqVO req = BeanUtils.toBean(reqVO, TzGiftCardUseRecordPageReqVO.class);

        UserInfo userInfo = TokenUtil.getClientUserInfo();
        if (null == userInfo) {
            return CommonResult.error("用户未登录");
        }

        MtUser mtUser = memberService.queryMemberById(userInfo.getId());
        StaffDto staffInfo = staffService.getStaffInfoByMobile(mtUser.getMobile());
        if (null == staffInfo) {
            return CommonResult.error("该账号不是商户");
        }

        if (staffInfo.getMerchantId() != 0) {
            req.setMerchantId((long)staffInfo.getMerchantId());
        }

        if (staffInfo.getStoreId() != 0) {
            req.setStoreId((long)staffInfo.getStoreId());
        }

        List<TzGiftCardUseRecordDO> list = tzGiftCardUseRecordService.getGiftCardUseRecordList(req);
        return success(BeanUtils.toBean(list, AppTzGiftCardUseRecordRespVO.class));
    }

    @GetMapping("/list-simple")
    @ApiOperation(value = "查询-不分页-适合下拉筛选-礼品卡使用记录", hidden = true)
    @PermitAll
    public CommonResult<List<AppTzGiftCardUseRecordRespVO>> getGiftCardUseRecordListSimple(@Valid AppTzGiftCardUseRecordPageReqVO reqVO) {
        return getGiftCardUseRecordList(reqVO);
    }


}
