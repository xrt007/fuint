package com.fuint.common.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.common.dto.StaffDto;
import com.fuint.framework.exception.BusinessCheckException;
import com.fuint.framework.pagination.PaginationRequest;
import com.fuint.framework.pagination.PaginationResponse;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffPageReqVO;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffSaveReqVO;
import com.fuint.module.mt.controller.admin.staff.vo.MtStaffUpdateStatusReqVO;
import com.fuint.repository.model.MtStaff;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 店铺员工业务接口
 *
 * Created by FSQ
 * CopyRight https://www.fuint.cn
 */
public interface StaffService extends IService<MtStaff> {

    /**
     * 员工查询列表
     *
     * @param paginationRequest
     * @return
     */
    PaginationResponse<MtStaff> queryStaffListByPagination(PaginationRequest paginationRequest) throws BusinessCheckException;

    /**
     * 保存员工信息
     *
     * @param reqStaff 员工信息
     * @param operator 操作人
     * @throws BusinessCheckException
     * @return
     */
    MtStaff saveStaff(MtStaff reqStaff, String operator) throws BusinessCheckException;

    /**
     * 根据ID获取店铺信息
     *
     * @param  id 员工id
     * @throws BusinessCheckException
     */
    MtStaff queryStaffById(Integer id) throws BusinessCheckException;

    /**
     * 审核更改状态(禁用，审核通过)
     *
     * @param  id
     * @throws BusinessCheckException
     * @return
     */
    Integer updateAuditedStatus(Integer id, String statusEnum) throws BusinessCheckException;

    /**
     * 根据条件搜索员工
     *
     * @param params 请求参数
     * @return
     * */
    List<MtStaff> queryStaffByParams(Map<String, Object> params) throws BusinessCheckException;

    /**
     * 根据手机号获取员工信息
     *
     * @param  mobile 手机
     * @throws BusinessCheckException
     * @return
     */
    MtStaff queryStaffByMobile(String mobile) throws BusinessCheckException;

    /**
     * 根据会员ID获取员工信息
     *
     * @param userId 会员ID
     * @throws BusinessCheckException
     * @return
     */
    MtStaff queryStaffByUserId(Integer userId) throws BusinessCheckException;

    /**
     * 根据手机号获取员工信息
     *
     * @param  mobile 手机
     * @throws BusinessCheckException
     * @return
     */
    StaffDto getStaffInfoByMobile(String mobile) throws BusinessCheckException;

    /**
     * 创建店铺员工
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStaff(@Valid MtStaffSaveReqVO createReqVO);

    /**
     * 更新店铺员工
     *
     * @param updateReqVO 更新信息
     */
    void updateStaff(@Valid MtStaffSaveReqVO updateReqVO);

    /**
     * 更新店铺员工状态
     *
     * @param updateReqVO 更新状态
     */
    void updateStaffStatus(MtStaffUpdateStatusReqVO updateReqVO);

    /**
     * 删除店铺员工
     *
     * @param ids 编号
     */
    void deleteStaff(List<Integer> ids);

    /**
     * 获得店铺员工
     *
     * @param id 编号
     * @return 店铺员工
     */
    MtStaff getStaff(Integer id);

    MtStaff getStaff(MtStaffPageReqVO reqVO);

    /**
     * 获得店铺员工列表
     *
     * @param reqVO 查询条件
     * @return 店铺员工列表
     */
    List<MtStaff> getStaffList(MtStaffPageReqVO reqVO);

    /**
     * 获得店铺员工分页
     *
     * @param pageReqVO 分页查询
     * @return 店铺员工分页
     */
    PageResult<MtStaff> getStaffPage(MtStaffPageReqVO pageReqVO);

    PageResult<MtStaff> getStaffPage(MtStaffPageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入店铺员工
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);


    List<MtStaff> queryStaffListByMobile(String mobile) ;

}
