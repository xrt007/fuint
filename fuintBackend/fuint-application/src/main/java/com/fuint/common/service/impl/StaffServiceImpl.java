package com.fuint.common.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.common.dto.StaffDto;
import com.fuint.common.enums.StatusEnum;
import com.fuint.common.enums.YesOrNoEnum;
import com.fuint.common.service.*;
import com.fuint.framework.annoation.OperationServiceLog;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffPageReqVO;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffRespVO;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffSaveReqVO;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffUpdateStatusReqVO;
import com.fuint.repository.mapper.MtStaffMapper;
import com.fuint.repository.model.MtMerchant;
import com.fuint.repository.model.MtStaff;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.model.MtUser;
import com.fuint.utils.StringUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.*;

import static com.fuint.module.mt.enums.ErrorCodeConstants.STAFF_IMPORT_FAIL;
import static com.fuint.module.mt.enums.ErrorCodeConstants.STAFF_NOT_EXISTS;


/**
 * 员工管理接口实现类
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
@Service
@Validated
@Slf4j
@AllArgsConstructor
public class StaffServiceImpl extends ServiceImpl<MtStaffMapper, MtStaff> implements StaffService {

    @Resource
    private MtStaffMapper mtStaffMapper;

    /**
     * 会员服务接口
     */
    private MemberService memberService;

    /**
     * 短信发送接口
     */
    private SendSmsService sendSmsService;

    /**
     * 店铺接口
     */
    private StoreService storeService;

    /**
     * 商户接口
     */
    private MerchantService merchantService;

    /**
     * 员工查询列表
     *
     * @param paginationRequest
     * @return
     */
    @Override
    public PaginationResponse<MtStaff> queryStaffListByPagination(PaginationRequest paginationRequest) {
        Page<MtStaff> pageHelper = PageHelper.startPage(paginationRequest.getCurrentPage(), paginationRequest.getPageSize());
        LambdaQueryWrapper<MtStaff> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.ne(MtStaff::getAuditedStatus, StatusEnum.DISABLE.getKey());

        String name = paginationRequest.getSearchParams().get("name") == null ? "" : paginationRequest.getSearchParams().get("name").toString();
        if (StringUtils.isNotBlank(name)) {
            lambdaQueryWrapper.like(MtStaff::getRealName, name);
        }
        String status = paginationRequest.getSearchParams().get("status") == null ? "" : paginationRequest.getSearchParams().get("status").toString();
        if (StringUtils.isNotBlank(status)) {
            lambdaQueryWrapper.eq(MtStaff::getAuditedStatus, status);
        }
        String mobile = paginationRequest.getSearchParams().get("mobile") == null ? "" : paginationRequest.getSearchParams().get("mobile").toString();
        if (StringUtils.isNotBlank(mobile)) {
            lambdaQueryWrapper.eq(MtStaff::getMobile, mobile);
        }
        String merchantId = paginationRequest.getSearchParams().get("merchantId") == null ? "" : paginationRequest.getSearchParams().get("merchantId").toString();
        if (StringUtils.isNotBlank(merchantId)) {
            lambdaQueryWrapper.eq(MtStaff::getMerchantId, merchantId);
        }
        String storeId = paginationRequest.getSearchParams().get("storeId") == null ? "" : paginationRequest.getSearchParams().get("storeId").toString();
        if (StringUtils.isNotBlank(storeId)) {
            lambdaQueryWrapper.eq(MtStaff::getStoreId, storeId);
        }
        String category = paginationRequest.getSearchParams().get("category") == null ? "" : paginationRequest.getSearchParams().get("category").toString();
        if (StringUtils.isNotBlank(category)) {
            lambdaQueryWrapper.eq(MtStaff::getCategory, category);
        }

        lambdaQueryWrapper.orderByDesc(MtStaff::getId);
        List<MtStaff> dataList = mtStaffMapper.selectList(lambdaQueryWrapper);
        if (dataList != null && dataList.size() > 0) {
            for (MtStaff mtStaff : dataList) {
                // 隐藏手机号中间四位
                String phone = mtStaff.getMobile();
                if (phone != null && StringUtil.isNotEmpty(phone) && phone.length() == 11) {
                    mtStaff.setMobile(phone.substring(0, 3) + "****" + phone.substring(7));
                }
            }
        }
        PageRequest pageRequest = PageRequest.of(paginationRequest.getCurrentPage(), paginationRequest.getPageSize());
        PageImpl pageImpl = new PageImpl(dataList, pageRequest, pageHelper.getTotal());
        PaginationResponse<MtStaff> paginationResponse = new PaginationResponse(pageImpl, MtStaff.class);
        paginationResponse.setTotalPages(pageHelper.getPages());
        paginationResponse.setTotalElements(pageHelper.getTotal());
        paginationResponse.setContent(dataList);

        return paginationResponse;
    }

    /**
     * 保存员工信息
     *
     * @param  mtStaff 员工参数
     * @param operator 操作人
     * @throws BusinessCheckException
     * @return
     */
    @Override
    @OperationServiceLog(description = "保存店铺员工")
    public MtStaff saveStaff(MtStaff mtStaff, String operator) throws BusinessCheckException {
        mtStaff.setUpdateTime(new Date());
        if (mtStaff.getId() == null || mtStaff.getId() <= 0) {
            mtStaff.setCreateTime(new Date());
            if (mtStaff.getAuditedStatus() == null) {
                mtStaff.setAuditedStatus(StatusEnum.UnAudited.getKey());
            } else {
                mtStaff.setAuditedStatus(mtStaff.getAuditedStatus());
            }
            this.save(mtStaff);
        } else {
            Integer id = mtStaff.getId();
            MtStaff mtStaffOld = mtStaffMapper.selectById(id);
            if (mtStaffOld.getAuditedStatus().equals(StatusEnum.ENABLED.getKey())) {
                mtStaff.setAuditedTime(new Date());
            }
            mtStaff.setMerchantId(mtStaffOld.getMerchantId());
        }

        MtUser mtUser = null;
        if (mtStaff.getUserId() != null) {
            mtUser = memberService.queryMemberById(mtStaff.getUserId());
        }

        // 关联会员信息
        if (mtStaff.getUserId() == null || mtUser == null) {
            MtUser userInfo = new MtUser();
            userInfo.setName(mtStaff.getRealName());
            userInfo.setDescription("系统自动注册店铺员工账号");
            userInfo.setStoreId(mtStaff.getStoreId());
            userInfo.setMerchantId(mtStaff.getMerchantId());
            userInfo.setIsStaff(YesOrNoEnum.YES.getKey());
            userInfo.setOperator(operator);
            mtUser = memberService.addMember(userInfo, "0");
            if (mtUser != null) {
                mtStaff.setUserId(mtUser.getId());
            } else {
                throw new BusinessCheckException("新增员工失败");
            }
        } else {
            mtUser.setIsStaff(YesOrNoEnum.YES.getKey());
            mtUser.setOperator(operator);
            memberService.updateMember(mtUser, false);
        }

        // 更新员工
        this.updateById(mtStaff);
        return mtStaff;
    }

    /**
     * 根据ID获取员工信息
     *
     * @param  id 员工ID
     * @throws BusinessCheckException
     * @return
     */
    @Override
    public MtStaff queryStaffById(Integer id) {
        if (id == null || id <= 0) {
            return null;
        }
        return mtStaffMapper.selectById(id);
    }

    /**
     * 修改店铺员工状态
     *
     * @param  staffId 员工ID
     * @throws BusinessCheckException
     * @return
     */
    @Override
    @OperationServiceLog(description = "修改店铺员工状态")
    public Integer updateAuditedStatus(Integer staffId, String status) throws BusinessCheckException {
        MtStaff mtStaff = mtStaffMapper.selectById(staffId);
        if (mtStaff != null) {
            mtStaff.setAuditedStatus(status);
            mtStaff.setUpdateTime(new Date());
            mtStaff.setAuditedTime(new Date());
            mtStaffMapper.updateById(mtStaff);

            // 发送短信通知
            MtStore mtStore = storeService.queryStoreById(mtStaff.getStoreId());
            if (mtStore == null) {
                mtStore = new MtStore();
                mtStore.setName("全部店铺");
            }
            List<String> mobileList = new ArrayList<>();
            mobileList.add(mtStaff.getMobile());

            try {
                Map<String, String> params = new HashMap<>();
                params.put("name", mtStaff.getRealName());
                params.put("storeId", mtStaff.getStoreId().toString());
                sendSmsService.sendSms(mtStaff.getMerchantId(), "confirmer-authed", mobileList, params);
            } catch (Exception e) {
                log.error("修改店铺员工状态发送短信出错：", e.getMessage());
            }
        } else {
            return 0;
        }

        return staffId;
    }

    /**
     * 根据条件搜索员工
     *
     * @param params 查询参数
     * @return
     * */
    @Override
    public List<MtStaff> queryStaffByParams(Map<String, Object> params) {
        if (params == null) {
            params = new HashMap<>();
        }
        return mtStaffMapper.selectByMap(params);
    }

    /**
     * 根据手机号获取员工信息
     *
     * @param mobile 手机号
     * @throws BusinessCheckException
     * @return
     */
    @Override
    public MtStaff queryStaffByMobile(String mobile) {
        return mtStaffMapper.queryStaffByMobile(mobile);
    }

    /**
     * 根据会员ID获取员工信息
     *
     * @param  userId 会员ID
     * @throws BusinessCheckException
     * @return
     */
    @Override
    public MtStaff queryStaffByUserId(Integer userId) {
        return mtStaffMapper.queryStaffByUserId(userId);
    }

    /**
     * 根据手机号获取员工信息
     *
     * @param mobile 手机号
     * @throws BusinessCheckException
     * @return
     */
    @Override
    public StaffDto getStaffInfoByMobile(String mobile) throws BusinessCheckException {
        MtStaff mtStaff =  mtStaffMapper.queryStaffByMobile(mobile);
        StaffDto staffDto = new StaffDto();
        if (mtStaff != null) {
            org.springframework.beans.BeanUtils.copyProperties(mtStaff, staffDto);
            if (staffDto.getStoreId() != null && staffDto.getStoreId() > 0) {
                MtStore mtStore = storeService.queryStoreById(staffDto.getStoreId());
                if (mtStore != null) {
                    staffDto.setStoreInfo(mtStore);
                }
            }
            if (staffDto.getMerchantId() != null && staffDto.getMerchantId() > 0) {
                MtMerchant mtMerchant = merchantService.getById(staffDto.getMerchantId());
                if (mtMerchant != null) {
                    staffDto.setMerchantInfo(mtMerchant);
                }
            }
        } else {
            return null;
        }
        return staffDto;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createStaff(MtStaffSaveReqVO createReqVO) {
        // 插入
        MtStaff staff = BeanUtils.toBean(createReqVO, MtStaff.class);
        mtStaffMapper.insert(staff);


        // 返回
        return staff.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStaff(MtStaffSaveReqVO updateReqVO) {
        // 校验存在
        MtStaff old = this.validateStaffExists(updateReqVO.getId());
        // 更新
        MtStaff updateObj = BeanUtils.toBean(updateReqVO, MtStaff.class);
        mtStaffMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStaffStatus(MtStaffUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        mtStaffMapper.update(new LambdaUpdateWrapper<MtStaff>()
                .eq(null != updateReqVO.getId(), MtStaff::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), MtStaff::getId, updateReqVO.getIds())
                .set(StrUtil.isNotBlank(updateReqVO.getAuditedStatus()), MtStaff::getAuditedStatus, updateReqVO.getAuditedStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteStaff(List<Integer> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<MtStaff> dataList = new ArrayList<>();
            // 删除
            for (Integer id : ids) {
                MtStaff db = mtStaffMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            mtStaffMapper.deleteBatchIds(ids);
        }

    }

    private MtStaff validateStaffExists(Integer id) {
        MtStaff vo = mtStaffMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(STAFF_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public MtStaff getStaff(Integer id) {
        MtStaff res = mtStaffMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public MtStaff getStaff(MtStaffPageReqVO reqVO) {
        QueryWrapper<MtStaff> query = QueryHelperMybatisPlus.buildQuery(reqVO, MtStaff.class);
        query.last("limit 1");
        MtStaff res = mtStaffMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<MtStaff> getStaffList(MtStaffPageReqVO reqVO) {
        QueryWrapper<MtStaff> query = QueryHelperMybatisPlus.buildQuery(reqVO, MtStaff.class);
        List<MtStaff> res = mtStaffMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<MtStaff> getStaffPage(MtStaffPageReqVO pageReqVO) {
        return getStaffPage(pageReqVO, true);
    }

    @Override
    public PageResult<MtStaff> getStaffPage(MtStaffPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<MtStaff> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<MtStaff> query = (QueryWrapper<MtStaff>) QueryHelperMybatisPlus.buildQuery(pageReqVO, MtStaff.class);
        IPage<MtStaff> mpPage = mtStaffMapper.selectPage(page, query);
        // 转换返回
        List<MtStaff> res = mpPage.getRecords();
        if (null != withBindRel && withBindRel) {
            if (null != res) {
                Binder.bind(res);
            }
        }
        return new PageResult<>(res, mpPage.getTotal());
    }

    /**
     * 导入数据
     *
     * @param file            导入的数据文件
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     */
    @Transactional(readOnly = false)
    @Override
    public String importData(MultipartFile file, Boolean isUpdateSupport) {
        if (file == null) {
            throw ServiceExceptionUtil.exception(STAFF_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<MtStaffRespVO> list = ei.getDataList(MtStaffRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<MtStaff> dos = BeanUtils.toBean(list, MtStaff.class);
                String failMsg = "";
                for (MtStaff data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        mtStaffMapper.insert(data);
                        successNum++;
                        successMsg.append("<br/>" + successNum + "、导入成功");
                    } catch (Exception e) {
                        failureNum++;
                        String msg = "<br/>" + failureNum + "、导入失败：";
                        msg += e.getMessage();
                        failureMsg.append(msg);
                        log.error(msg, e);
                    }
                }
            } else {
                failureNum++;
                failureMsg.append("数据模板解析失败（请使用导入界面的下载模板填写数据导入）或者模板数据为空");
            }
        } catch (Exception e) {
            failureNum += 1;
            failureMsg.append(e.getMessage());
            log.error(e.getMessage(), e);
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw ServiceExceptionUtil.exception(STAFF_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public List<MtStaff> queryStaffListByMobile(String mobile) {
        return mtStaffMapper.selectList(new LambdaQueryWrapper<MtStaff>()
            .eq(MtStaff::getMobile, mobile)
            .ne(MtStaff::getAuditedStatus, "D")
        );
    }

}
