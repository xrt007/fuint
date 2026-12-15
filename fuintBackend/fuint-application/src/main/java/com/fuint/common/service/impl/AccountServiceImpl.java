package com.fuint.common.service.impl;

import cn.hutool.core.collection.CollUtil;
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
import com.fuint.common.dto.AccountDto;
import com.fuint.common.dto.AccountInfo;
import com.fuint.common.enums.StatusEnum;
import com.fuint.common.filter.merchant.aop.MerchantIgnore;
import com.fuint.common.filter.merchant.util.MerchantUtils;
import com.fuint.common.filter.store.aop.StoreIgnore;
import com.fuint.common.service.*;
import com.fuint.common.util.TokenUtil;
import com.fuint.framework.annoation.OperationServiceLog;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.exception.BusinessRuntimeException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.module.backendApi.request.LoginRequest;
import com.fuint.module.backendApi.response.LoginResponse;
import com.fuint.module.mt.controller.admin.account.vo.TAccountPageReqVO;
import com.fuint.module.mt.controller.admin.account.vo.TAccountRespVO;
import com.fuint.module.mt.controller.admin.account.vo.TAccountSaveReqVO;
import com.fuint.module.mt.controller.admin.account.vo.TAccountUpdateStatusReqVO;
import com.fuint.repository.mapper.*;
import com.fuint.repository.model.*;
import com.fuint.utils.Digests;
import com.fuint.utils.Encodes;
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
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static com.fuint.module.mt.enums.ErrorCodeConstants.T_ACCOUNT_IMPORT_FAIL;
import static com.fuint.module.mt.enums.ErrorCodeConstants.T_ACCOUNT_NOT_EXISTS;


/**
 * t_account Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
@AllArgsConstructor
public class AccountServiceImpl extends ServiceImpl<TAccountMapper, TAccount> implements AccountService {

    @Resource
    private TAccountMapper tAccountMapper;

    private TDutyMapper tDutyMapper;

    private TAccountDutyMapper tAccountDutyMapper;

    private MtMerchantMapper mtMerchantMapper;

    private MtStoreMapper mtStoreMapper;

    /**
     * 员工接口
     */
    private StaffService staffService;

    /**
     * 店铺服务接口
     * */
    private StoreService storeService;

    /**
     * 验证码服务接口
     * */
    private CaptchaService captchaService;

    /**
     * 角色接口
     */
    private DutyService tDutyService;

    /**
     * 分页查询账号列表
     *
     * @param paginationRequest
     * @return
     */
    @Override
    public PaginationResponse<AccountDto> getAccountListByPagination(PaginationRequest paginationRequest) {
        Page<MtBanner> pageHelper = PageHelper.startPage(paginationRequest.getCurrentPage(), paginationRequest.getPageSize());
        LambdaQueryWrapper<TAccount> lambdaQueryWrapper = Wrappers.lambdaQuery();
        lambdaQueryWrapper.ne(TAccount::getAccountStatus, -1); // 1:启用；0:禁用；-1:删除

        String name = paginationRequest.getSearchParams().get("name") == null ? "" : paginationRequest.getSearchParams().get("name").toString();
        if (StringUtils.isNotEmpty(name)) {
            lambdaQueryWrapper.like(TAccount::getAccountName, name);
        }
        String realName = paginationRequest.getSearchParams().get("realName") == null ? "" : paginationRequest.getSearchParams().get("realName").toString();
        if (StringUtils.isNotEmpty(realName)) {
            lambdaQueryWrapper.like(TAccount::getRealName, realName);
        }
        String status = paginationRequest.getSearchParams().get("status") == null ? "" : paginationRequest.getSearchParams().get("status").toString();
        if (StringUtils.isNotEmpty(status)) {
            lambdaQueryWrapper.eq(TAccount::getAccountStatus, status);
        }
        String merchantId = paginationRequest.getSearchParams().get("merchantId") == null ? "" : paginationRequest.getSearchParams().get("merchantId").toString();
        if (StringUtils.isNotEmpty(merchantId)) {
            lambdaQueryWrapper.eq(TAccount::getMerchantId, merchantId);
        }
        String storeId = paginationRequest.getSearchParams().get("storeId") == null ? "" : paginationRequest.getSearchParams().get("storeId").toString();
        if (StringUtils.isNotEmpty(storeId)) {
            lambdaQueryWrapper.eq(TAccount::getStoreId, storeId);
        }

        lambdaQueryWrapper.orderByDesc(TAccount::getAcctId);
        List<TAccount> accountList = tAccountMapper.selectList(lambdaQueryWrapper);
        List<AccountDto> dataList = new ArrayList<>();

        for (TAccount tAccount : accountList) {
            AccountDto accountDto = new AccountDto();
            org.springframework.beans.BeanUtils.copyProperties(tAccount, accountDto);
            accountDto.setId(tAccount.getAcctId());
            MtMerchant mtMerchant = mtMerchantMapper.selectById(tAccount.getMerchantId());
            if (mtMerchant != null) {
                accountDto.setMerchantName(mtMerchant.getName());
            }
            MtStore mtStore = mtStoreMapper.selectById(tAccount.getStoreId());
            if (mtStore != null) {
                accountDto.setStoreName(mtStore.getName());
            }
            accountDto.setSalt(null);
            accountDto.setPassword(null);
            dataList.add(accountDto);
        }

        PageRequest pageRequest = PageRequest.of(paginationRequest.getCurrentPage(), paginationRequest.getPageSize());
        PageImpl pageImpl = new PageImpl(dataList, pageRequest, pageHelper.getTotal());
        PaginationResponse<AccountDto> paginationResponse = new PaginationResponse(pageImpl, AccountDto.class);
        paginationResponse.setTotalPages(pageHelper.getPages());
        paginationResponse.setTotalElements(pageHelper.getTotal());
        paginationResponse.setContent(dataList);

        return paginationResponse;
    }

    /**
     * 根据账号名称获取账号信息
     *
     * @param userName 账号名称
     * @return
     * */
    @Override
    @MerchantIgnore
    @StoreIgnore
    public AccountInfo getAccountByName(String userName) {
        Map<String, Object> param = new HashMap();
        param.put("account_name", userName);
        param.put("account_status", 1);
        List<TAccount> accountList = tAccountMapper.selectByMap(param);
        if (accountList != null && accountList.size() > 0) {
            AccountInfo accountInfo = new AccountInfo();
            TAccount account = accountList.get(0);
            accountInfo.setId(account.getAcctId());
            accountInfo.setAccountName(account.getAccountName());
            accountInfo.setRealName(account.getRealName());
            accountInfo.setRoleIds(account.getRoleIds());
            accountInfo.setStaffId(account.getStaffId());
            accountInfo.setStoreId(account.getStoreId());
            accountInfo.setMerchantId(account.getMerchantId());
            if (account.getMerchantId() != null && account.getMerchantId() > 0) {
                MtMerchant mtMerchant = mtMerchantMapper.selectById(account.getMerchantId());
                if (mtMerchant != null) {
                    accountInfo.setMerchantName(mtMerchant.getName());
                }
            }
            if (account.getStoreId() != null && account.getStoreId() > 0) {
                MtStore mtStore = mtStoreMapper.selectById(account.getStoreId());
                if (mtStore != null) {
                    accountInfo.setStoreName(mtStore.getName());
                }
            }
            return accountInfo;
        } else {
            return null;
        }
    }

    /**
     * 根据ID获取账号信息
     *
     * @param userId 账号ID
     * @return
     * */
    @Override
    @MerchantIgnore
    @StoreIgnore
    public TAccount getAccountInfoById(Integer userId) {
        TAccount tAccount = tAccountMapper.selectById(userId);
        return tAccount;
    }

    /**
     * 新增后台账户
     *
     * @param tAccount
     * @return
     * */
    @Override
    @OperationServiceLog(description = "新增后台账户")
    public TAccount createAccountInfo(TAccount tAccount, List<TDuty> duties) throws BusinessCheckException {
        TAccount account = new TAccount();
        account.setAccountKey(tAccount.getAccountKey());
        account.setAccountName(tAccount.getAccountName().toLowerCase());
        account.setAccountStatus(1);
        account.setRealName(tAccount.getRealName());
        account.setRoleIds(tAccount.getRoleIds());
        account.setStaffId(tAccount.getStaffId());
        Integer storeId = tAccount.getStoreId() == null ? 0 : tAccount.getStoreId();
        if (tAccount.getMerchantId() == null || tAccount.getMerchantId() <= 0) {
            MtStore mtStore = storeService.queryStoreById(storeId);
            if (mtStore != null) {
                tAccount.setMerchantId(mtStore.getMerchantId());
            }
        }
        account.setMerchantId(tAccount.getMerchantId());
        account.setStoreId(tAccount.getStoreId());
        account.setCreateDate(new Date());
        account.setModifyDate(new Date());
        account.setStoreId(tAccount.getStoreId());
        account.setStaffId(tAccount.getStaffId());
        account.setPassword(tAccount.getPassword());
        this.entryptPassword(account);
        int id = tAccountMapper.insert(account);

        if (id > 0 && duties != null && duties.size() > 0) {
            for (TDuty tDuty : duties) {
                TAccountDuty tAccountDuty = new TAccountDuty();
                tAccountDuty.setDutyId(tDuty.getDutyId());
                tAccountDuty.setAcctId(account.getAcctId());
                tAccountDutyMapper.insert(tAccountDuty);
            }
        }

        if (id > 0 ) {
            return this.getAccountInfoById(id);
        } else {
            throw new BusinessRuntimeException("创建账号错误");
        }
    }

    /**
     * 获取账号角色ID
     *
     * @param accountId
     * @return
     * */
    @Override
    public List<Long> getRoleIdsByAccountId(Integer accountId) {
        List<Long> roleIds = tDutyMapper.getRoleIdsByAccountId((long)accountId);
        return roleIds;
    }

    /**
     * 修改账户
     *
     * @param  tAccount 账户实体
     * @throws BusinessCheckException
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OperationServiceLog(description = "修改后台账户")
    public void editAccount(TAccount tAccount, List<TDuty> duties) throws BusinessCheckException {
        TAccount oldAccount = tAccountMapper.selectById(tAccount.getAcctId());
        if (oldAccount == null) {
            throw new BusinessCheckException("账户不存在.");
        }
        tAccount.setModifyDate(new Date());
        if (duties != null && duties.size() > 0) {
            if (tAccount.getAcctId() != null && tAccount.getAcctId() > 0) {
                tAccountDutyMapper.deleteDutiesByAccountId(tAccount.getAcctId());
                for (TDuty tDuty : duties) {
                    TAccountDuty tAccountDuty = new TAccountDuty();
                    tAccountDuty.setDutyId(tDuty.getDutyId());
                    tAccountDuty.setAcctId(tAccount.getAcctId());
                    tAccountDutyMapper.insert(tAccountDuty);
                }
            }
        }
        if (tAccount.getStaffId() != null && tAccount.getStaffId() > 0) {
            MtStaff mtStaff = staffService.queryStaffById(tAccount.getStaffId());
            if (mtStaff == null) {
                tAccount.setStaffId(0);
            }
        }
        tAccountMapper.updateById(tAccount);
    }

    /**
     * 根据账户名称获取账户所分配的角色ID集合
     *
     * @param  accountId 账户
     * @return 角色ID集合
     */
    @Override
    public List<Integer> getDutyIdsByAccountId(Integer accountId) {
        return tAccountDutyMapper.getDutyIdsByAccountId(accountId);
    }

    /**
     * 更新账户
     *
     * @param tAccount
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OperationServiceLog(description = "修改后台账户")
    public void updateAccount(TAccount tAccount) {
        tAccountMapper.updateById(tAccount);
    }

    /**
     * 删除账号
     *
     * @param accountId 账号ID
     * @return
     * */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @OperationServiceLog(description = "删除后台账户")
    public void deleteAccount(Long accountId) {
        TAccount tAccount = tAccountMapper.selectById(accountId);
        tAccount.setAccountStatus(-1);
        tAccount.setModifyDate(new Date());
        tAccountMapper.updateById(tAccount);
    }

    /**
     * 设定安全的密码
     *
     * @param tAccount 账号信息
     * @return
     */
    @Override
    public void entryptPassword(TAccount tAccount) {
        byte[] salt = Digests.generateSalt(8);
        tAccount.setSalt(Encodes.encodeHex(salt));
        byte[] hashPassword = Digests.sha1(tAccount.getPassword().getBytes(), salt, 1024);
        tAccount.setPassword(Encodes.encodeHex(hashPassword));
    }

    /**
     * 获取加密密码
     *
     * @param password
     * @param salt
     * @return
     * */
    @Override
    public String getEntryptPassword(String password, String salt) {
        byte[] salt1 = Encodes.decodeHex(salt);
        byte[] hashPassword = Digests.sha1(password.getBytes(), salt1, 1024);
        return Encodes.encodeHex(hashPassword);
    }

    /**
     * 登录后台系统
     *
     * @param loginRequest 登录参数
     * @param userAgent 登录浏览器
     * @return
     * */
    @Override
    @OperationServiceLog(description = "登录后台系统")
    public LoginResponse doLogin(LoginRequest loginRequest, String userAgent) throws BusinessCheckException {
        String accountName = loginRequest.getUsername();
        String password = loginRequest.getPassword();
        String captchaCode = loginRequest.getCaptchaCode();
        String uuid = loginRequest.getUuid();

        Boolean captchaVerify = captchaService.checkCodeByUuid(captchaCode, uuid);
        if (!captchaVerify) {
            throw new BusinessCheckException("图形验证码有误");
        }

        if (StringUtil.isEmpty(accountName)|| StringUtil.isEmpty(password) || StringUtil.isEmpty(captchaCode)) {
            throw new BusinessCheckException("登录参数有误");
        } else {
            AccountInfo accountInfo = MerchantUtils.executeIgnoreAll(()->getAccountByName(loginRequest.getUsername()));
            if (accountInfo == null) {
                throw new BusinessCheckException("登录账号或密码有误");
            }

            TAccount tAccount = MerchantUtils.executeIgnoreAll(()->getAccountInfoById(accountInfo.getId()));
            String myPassword = tAccount.getPassword();
            String inputPassword = getEntryptPassword(password, tAccount.getSalt());
            if (!myPassword.equals(inputPassword) || !tAccount.getAccountStatus().toString().equals("1")) {
                throw new BusinessCheckException("登录账号或密码有误");
            }

            // 商户已禁用
            if (tAccount.getMerchantId() != null && tAccount.getMerchantId() > 0) {
                MtMerchant mtMerchant = mtMerchantMapper.selectById(tAccount.getMerchantId());
                if (mtMerchant != null && !mtMerchant.getStatus().equals(StatusEnum.ENABLED.getKey())) {
                    throw new BusinessCheckException("您的商户已被禁用，请联系平台方");
                }
            }

            // 店铺已禁用
            if (tAccount.getStoreId() != null && tAccount.getStoreId() > 0) {
                MtStore mtStore = mtStoreMapper.selectById(tAccount.getStoreId());
                if (mtStore != null && !mtStore.getStatus().equals(StatusEnum.ENABLED.getKey())) {
                    throw new BusinessCheckException("您的店铺已被禁用，请联系平台方");
                }
            }

            String token = TokenUtil.generateToken(userAgent, accountInfo);
            LoginResponse response = new LoginResponse();
            response.setLogin(true);
            response.setToken(token);
            response.setTokenCreatedTime(new Date());

            return response;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createTAccount(TAccountSaveReqVO createReqVO) {
        // 插入
        TAccount tAccount = BeanUtils.toBean(createReqVO, TAccount.class);
        tAccountMapper.insert(tAccount);


        // 返回
        return tAccount.getAcctId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateTAccount(TAccountSaveReqVO updateReqVO) {
        // 校验存在
        TAccount old = this.validateTAccountExists(updateReqVO.getAcctId());
        // 更新
        TAccount updateObj = BeanUtils.toBean(updateReqVO, TAccount.class);
        tAccountMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateTAccountStatus(TAccountUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getAcctId() && CollUtil.isEmpty(updateReqVO.getAcctIds())) {
            return;
        }
        // 更新
        tAccountMapper.update(new LambdaUpdateWrapper<TAccount>()
                .eq(null != updateReqVO.getAcctId(), TAccount::getAcctId, updateReqVO.getAcctId())
                .in(CollUtil.isNotEmpty(updateReqVO.getAcctIds()), TAccount::getAcctId, updateReqVO.getAcctIds())
                .set(null != updateReqVO.getAccountStatus(), TAccount::getAccountStatus, updateReqVO.getAccountStatus())
                .set(null != updateReqVO.getLocked(), TAccount::getLocked, updateReqVO.getLocked())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteTAccount(List<Integer> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TAccount> dataList = new ArrayList<>();
            // 删除
            for (Integer id : ids) {
                TAccount db = tAccountMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tAccountMapper.deleteBatchIds(ids);
        }

    }

    private TAccount validateTAccountExists(Integer id) {
        TAccount vo = tAccountMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(T_ACCOUNT_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TAccount getTAccount(Integer id) {
        TAccount res = tAccountMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TAccount getTAccount(TAccountPageReqVO reqVO) {
        QueryWrapper<TAccount> query = QueryHelperMybatisPlus.buildQuery(reqVO, TAccount.class);
        query.last("limit 1");
        TAccount res = tAccountMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TAccount> getTAccountList(TAccountPageReqVO reqVO) {

        Set<Long> roleIdList = new HashSet<>();
        if (null != reqVO.getRoleTypeId() && reqVO.getRoleTypeId() > 0) {
            roleIdList.add(reqVO.getRoleTypeId());
        }

        if (CollUtil.isNotEmpty(reqVO.getRoleIdList())) {
            roleIdList.addAll(reqVO.getRoleIdList());
        }

        Set<Integer> userIds = new HashSet<>();
        if (CollUtil.isNotEmpty(roleIdList)) {
            List<TAccount> sysUsers = tDutyService.findAccountListByRoleIds(roleIdList);
            if (CollUtil.isNotEmpty(sysUsers)) {
                for (TAccount sysUser : sysUsers) {
                    userIds.add(sysUser.getAcctId());
                }
                reqVO.setAcctIds(new ArrayList<>(userIds));
            } else {
                return null;
            }
        }

        QueryWrapper<TAccount> query = QueryHelperMybatisPlus.buildQuery(reqVO, TAccount.class);

        List<TAccount> res = tAccountMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TAccount> getTAccountPage(TAccountPageReqVO pageReqVO) {
        return getTAccountPage(pageReqVO, true);
    }

    @Override
    public PageResult<TAccount> getTAccountPage(TAccountPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TAccount> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TAccount> query = (QueryWrapper<TAccount>) QueryHelperMybatisPlus.buildQuery(pageReqVO, TAccount.class);
        IPage<TAccount> mpPage = tAccountMapper.selectPage(page, query);
        // 转换返回
        List<TAccount> res = mpPage.getRecords();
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
            throw ServiceExceptionUtil.exception(T_ACCOUNT_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TAccountRespVO> list = ei.getDataList(TAccountRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TAccount> dos = BeanUtils.toBean(list, TAccount.class);
                String failMsg = "";
                for (TAccount data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tAccountMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(T_ACCOUNT_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public boolean isGiftCardManager(Long sysUserId) {
        List<Long> roleIds = new ArrayList<>();
        roleIds.add(21L);
        return hasRoles(sysUserId, roleIds);
    }

    @Override
    public boolean isStoreManager(Long sysUserId) {
        List<Long> roleIds = new ArrayList<>();
        roleIds.add(22L);
        return hasRoles(sysUserId, roleIds);
    }

    @Override
    public boolean isSellManager(Long sysUserId) {
        List<Long> roleIds = new ArrayList<>();
        roleIds.add(23L);
        return hasRoles(sysUserId, roleIds);
    }

    @Override
    public boolean hasRoles(Long sysUserId, List<Long> roleIds) {
        List<Long> roleIdDBs = tDutyMapper.getRoleIdsByAccountId(sysUserId);
        if (CollUtil.isNotEmpty(roleIdDBs) && CollUtil.containsAny(roleIdDBs, roleIds)) {
            return true;
        }
        return false;
    }

}
