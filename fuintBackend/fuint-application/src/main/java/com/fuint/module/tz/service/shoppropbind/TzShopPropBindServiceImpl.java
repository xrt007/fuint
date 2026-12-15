package com.fuint.module.tz.service.shoppropbind;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindPageReqVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindRespVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindSaveReqVO;
import com.fuint.module.tz.controller.admin.shoppropbind.vo.TzShopPropBindUpdateStatusReqVO;
import com.fuint.repository.tz.mapper.shoppropbind.TzShopPropBindMapper;
import com.fuint.repository.tz.model.shoppropbind.TzShopPropBindDO;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static com.fuint.module.tz.enums.ErrorCodeConstants.SHOP_PROP_BIND_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.SHOP_PROP_BIND_NOT_EXISTS;


/**
 * 商家属性绑定 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzShopPropBindServiceImpl extends ServiceImpl<TzShopPropBindMapper, TzShopPropBindDO> implements TzShopPropBindService {

    @Resource
    private TzShopPropBindMapper tzShopPropBindMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createShopPropBind(TzShopPropBindSaveReqVO createReqVO) {
        // 插入
        TzShopPropBindDO shopPropBind = BeanUtils.toBean(createReqVO, TzShopPropBindDO.class);
        tzShopPropBindMapper.insert(shopPropBind);


        // 返回
        return shopPropBind.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateShopPropBind(TzShopPropBindSaveReqVO updateReqVO) {
        // 校验存在
        TzShopPropBindDO old = this.validateShopPropBindExists(updateReqVO.getId());
        // 更新
        TzShopPropBindDO updateObj = BeanUtils.toBean(updateReqVO, TzShopPropBindDO.class);
        tzShopPropBindMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateShopPropBindStatus(TzShopPropBindUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        tzShopPropBindMapper.update(new LambdaUpdateWrapper<TzShopPropBindDO>()
                .eq(null != updateReqVO.getId(), TzShopPropBindDO::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), TzShopPropBindDO::getId, updateReqVO.getIds())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteShopPropBind(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzShopPropBindDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzShopPropBindDO db = tzShopPropBindMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzShopPropBindMapper.deleteBatchIds(ids);
        }

    }

    private TzShopPropBindDO validateShopPropBindExists(Long id) {
        TzShopPropBindDO vo = tzShopPropBindMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(SHOP_PROP_BIND_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzShopPropBindDO getShopPropBind(Long id) {
        TzShopPropBindDO res = tzShopPropBindMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzShopPropBindDO getShopPropBind(TzShopPropBindPageReqVO reqVO) {
        QueryWrapper<TzShopPropBindDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzShopPropBindDO.class);
        query.last("limit 1");
        TzShopPropBindDO res = tzShopPropBindMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzShopPropBindDO> getShopPropBindList(TzShopPropBindPageReqVO reqVO) {
        QueryWrapper<TzShopPropBindDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzShopPropBindDO.class);
        List<TzShopPropBindDO> res = tzShopPropBindMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzShopPropBindDO> getShopPropBindPage(TzShopPropBindPageReqVO pageReqVO) {
        return getShopPropBindPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzShopPropBindDO> getShopPropBindPage(TzShopPropBindPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzShopPropBindDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzShopPropBindDO> query = QueryHelperMybatisPlus.buildQuery(pageReqVO, TzShopPropBindDO.class);
        IPage<TzShopPropBindDO> mpPage = tzShopPropBindMapper.selectPage(page, query);
        // 转换返回
        List<TzShopPropBindDO> res = mpPage.getRecords();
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
            throw ServiceExceptionUtil.exception(SHOP_PROP_BIND_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzShopPropBindRespVO> list = ei.getDataList(TzShopPropBindRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzShopPropBindDO> dos = BeanUtils.toBean(list, TzShopPropBindDO.class);
                String failMsg = "";
                for (TzShopPropBindDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzShopPropBindMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(SHOP_PROP_BIND_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
