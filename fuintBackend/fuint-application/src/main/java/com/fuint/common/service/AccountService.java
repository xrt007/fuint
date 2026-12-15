package com.fuint.common.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.common.dto.AccountDto;
import com.fuint.common.dto.AccountInfo;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.module.backendApi.request.LoginRequest;
import com.fuint.module.backendApi.response.LoginResponse;
import com.fuint.module.mt.controller.admin.account.vo.TAccountPageReqVO;
import com.fuint.module.mt.controller.admin.account.vo.TAccountSaveReqVO;
import com.fuint.module.mt.controller.admin.account.vo.TAccountUpdateStatusReqVO;
import com.fuint.repository.model.TAccount;
import com.fuint.repository.model.TDuty;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * t_account Service 接口
 *
 * @author yunchao
 */
public interface AccountService extends IService<TAccount> {

    /**
     * 分页查询账号列表
     *
     * @param paginationRequest
     * @return
     */
    PaginationResponse<AccountDto> getAccountListByPagination(PaginationRequest paginationRequest) throws BusinessCheckException;

    /**
     * 根据账号名称获取账号信息
     *
     * @param userName 账号名称
     * @return
     * */
    AccountInfo getAccountByName(String userName);

    /**
     * 获取用户信息
     *
     * @param id 账号ID
     * @return
     */
    TAccount getAccountInfoById(Integer id);

    /**
     * 创建账号信息
     *
     * @param accountInfo 账号信息
     * @param duties 角色
     * @return
     * */
    TAccount createAccountInfo(TAccount accountInfo, List<TDuty> duties) throws BusinessCheckException;

    /**
     * 获取账号角色ID
     *
     * @param accountId 账号ID
     * @return
     * */
    List<Long> getRoleIdsByAccountId(Integer accountId);

    /**
     * 修改账户
     *
     * @param tAccount 账户实体
     * @throws BusinessCheckException
     * @return
     */
    void editAccount(TAccount tAccount, List<TDuty> duties) throws BusinessCheckException;

    /**
     * 根据账户名称获取账户所分配的角色ID集合
     *
     * @param accountId 账户
     * @return 角色ID集合
     */
    List<Integer> getDutyIdsByAccountId(Integer accountId);

    /**
     * 更新账户信息
     *
     * @param tAccount
     * @return
     */
    void updateAccount(TAccount tAccount);

    /**
     * 删除后台账号
     *
     * @param accountId 账号ID
     * @return
     * */
    void deleteAccount(Long accountId);

    /**
     * 密码加密
     *
     * @param tAccount 账号信息
     * @return
     * */
    void entryptPassword(TAccount tAccount);

    /**
     * 获取加密密码
     *
     * @param password
     * @param salt
     * @return
     * */
    String getEntryptPassword(String password, String salt);

    /**
     * 登录后台系统
     *
     * @param loginRequest 登录参数
     * @param userAgent 登录浏览器
     * @return
     * */
    LoginResponse doLogin(LoginRequest loginRequest, String userAgent) throws BusinessCheckException;

    /**
     * 创建t_account
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createTAccount(@Valid TAccountSaveReqVO createReqVO);

    /**
     * 更新t_account
     *
     * @param updateReqVO 更新信息
     */
    void updateTAccount(@Valid TAccountSaveReqVO updateReqVO);

    /**
     * 更新t_account状态
     *
     * @param updateReqVO 更新状态
     */
    void updateTAccountStatus(TAccountUpdateStatusReqVO updateReqVO);

    /**
     * 删除t_account
     *
     * @param ids 编号
     */
    void deleteTAccount(List<Integer> ids);

    /**
     * 获得t_account
     *
     * @param id 编号
     * @return t_account
     */
    TAccount getTAccount(Integer id);

    TAccount getTAccount(TAccountPageReqVO reqVO);

    /**
     * 获得t_account列表
     *
     * @param reqVO 查询条件
     * @return t_account列表
     */
    List<TAccount> getTAccountList(TAccountPageReqVO reqVO);

    /**
     * 获得t_account分页
     *
     * @param pageReqVO 分页查询
     * @return t_account分页
     */
    PageResult<TAccount> getTAccountPage(TAccountPageReqVO pageReqVO);

    PageResult<TAccount> getTAccountPage(TAccountPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入t_account
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);

    boolean isGiftCardManager(Long sysUserId);

    boolean isStoreManager(Long sysUserId);

    boolean isSellManager(Long sysUserId);

    boolean hasRoles(Long sysUserId, List<Long> roleIds);
}
