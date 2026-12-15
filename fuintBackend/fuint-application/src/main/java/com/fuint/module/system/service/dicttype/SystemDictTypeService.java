package com.fuint.module.system.service.dicttype;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypePageReqVO;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypeSaveReqVO;
import com.fuint.module.system.controller.admin.dicttype.vo.SystemDictTypeUpdateStatusReqVO;
import com.fuint.repository.system.model.dicttype.SystemDictTypeDO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 字典类型 Service 接口
 *
 * @author yunchao
 */
public interface SystemDictTypeService extends IService<SystemDictTypeDO> {

    /**
     * 创建字典类型
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDictType(@Valid SystemDictTypeSaveReqVO createReqVO);

    /**
     * 更新字典类型
     *
     * @param updateReqVO 更新信息
     */
    void updateDictType(@Valid SystemDictTypeSaveReqVO updateReqVO);

    /**
     * 更新字典类型状态
     *
     * @param updateReqVO 更新状态
     */
    void updateDictTypeStatus(SystemDictTypeUpdateStatusReqVO updateReqVO);

    /**
     * 删除字典类型
     *
     * @param ids 编号
     */
    void deleteDictType(List<Long> ids);

    /**
     * 获得字典类型
     *
     * @param id 编号
     * @return 字典类型
     */
    SystemDictTypeDO getDictType(Long id);

    SystemDictTypeDO getDictType(SystemDictTypePageReqVO reqVO);

    /**
     * 获得字典类型列表
     *
     * @param reqVO 查询条件
     * @return 字典类型列表
     */
    List<SystemDictTypeDO> getDictTypeList(SystemDictTypePageReqVO reqVO);

    /**
     * 获得字典类型分页
     *
     * @param pageReqVO 分页查询
     * @return 字典类型分页
     */
    PageResult<SystemDictTypeDO> getDictTypePage(SystemDictTypePageReqVO pageReqVO);

    PageResult<SystemDictTypeDO> getDictTypePage(SystemDictTypePageReqVO pageReqVO, Boolean withBindRel);

    /**
     * 用于 Excel导入字典类型
     *
     * @param file MultipartFile
     * @return 导入结果
     */
    @Transactional(readOnly = false)
    String importData(MultipartFile file, Boolean isUpdateSupport);

    /**
     * 获得字典类型详情
     *
     * @param type 字典类型
     * @return 字典类型详情
     */
    SystemDictTypeDO getDictType(String type);

    /**
     * 获得全部字典类型列表
     *
     * @return 字典类型列表
     */
    List<SystemDictTypeDO> getDictTypeList();
}
