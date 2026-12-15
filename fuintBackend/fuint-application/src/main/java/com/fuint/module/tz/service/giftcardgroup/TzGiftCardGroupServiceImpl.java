package com.fuint.module.tz.service.giftcardgroup;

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
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupRespVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardgroup.vo.TzGiftCardGroupUpdateStatusReqVO;
import com.fuint.repository.tz.mapper.giftcardgroup.TzGiftCardGroupMapper;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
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

import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_GROUP_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_GROUP_NOT_EXISTS;


/**
 * 礼品卡分组 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzGiftCardGroupServiceImpl extends ServiceImpl<TzGiftCardGroupMapper, TzGiftCardGroupDO> implements TzGiftCardGroupService {

    @Resource
    private TzGiftCardGroupMapper tzGiftCardGroupMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGiftCardGroup(TzGiftCardGroupSaveReqVO createReqVO) {
        // 插入
        TzGiftCardGroupDO giftCardGroup = BeanUtils.toBean(createReqVO, TzGiftCardGroupDO.class);
        tzGiftCardGroupMapper.insert(giftCardGroup);


        // 返回
        return giftCardGroup.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardGroup(TzGiftCardGroupSaveReqVO updateReqVO) {
        // 校验存在
        TzGiftCardGroupDO old = this.validateGiftCardGroupExists(updateReqVO.getId());
        // 更新
        TzGiftCardGroupDO updateObj = BeanUtils.toBean(updateReqVO, TzGiftCardGroupDO.class);
        tzGiftCardGroupMapper.updateById(updateObj);
    }



    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardGroupStatus(TzGiftCardGroupUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        tzGiftCardGroupMapper.update(new LambdaUpdateWrapper<TzGiftCardGroupDO>()
                .eq(null != updateReqVO.getId(), TzGiftCardGroupDO::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), TzGiftCardGroupDO::getId, updateReqVO.getIds())
                .set(null != updateReqVO.getStatus(), TzGiftCardGroupDO::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteGiftCardGroup(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzGiftCardGroupDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzGiftCardGroupDO db = tzGiftCardGroupMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzGiftCardGroupMapper.deleteBatchIds(ids);
        }

    }

    private TzGiftCardGroupDO validateGiftCardGroupExists(Long id) {
        TzGiftCardGroupDO vo = tzGiftCardGroupMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_GROUP_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzGiftCardGroupDO getGiftCardGroup(Long id) {
        TzGiftCardGroupDO res = tzGiftCardGroupMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzGiftCardGroupDO getGiftCardGroup(TzGiftCardGroupPageReqVO reqVO) {
        QueryWrapper<TzGiftCardGroupDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardGroupDO.class);
        query.last("limit 1");
        TzGiftCardGroupDO res = tzGiftCardGroupMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzGiftCardGroupDO> getGiftCardGroupList(TzGiftCardGroupPageReqVO reqVO) {
        QueryWrapper<TzGiftCardGroupDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardGroupDO.class);
        List<TzGiftCardGroupDO> res = tzGiftCardGroupMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzGiftCardGroupDO> getGiftCardGroupPage(TzGiftCardGroupPageReqVO pageReqVO) {
        return getGiftCardGroupPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzGiftCardGroupDO> getGiftCardGroupPage(TzGiftCardGroupPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzGiftCardGroupDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzGiftCardGroupDO> query = (QueryWrapper<TzGiftCardGroupDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, TzGiftCardGroupDO.class);
        IPage<TzGiftCardGroupDO> mpPage = tzGiftCardGroupMapper.selectPage(page, query);
        // 转换返回
        List<TzGiftCardGroupDO> res = mpPage.getRecords();
        if (null != withBindRel && withBindRel) {
            if (null != res) {
                Binder.bind(res);
            }
        }
        return new PageResult<>(res, mpPage.getTotal());
    }

    /**
     * 导入数据
     * @param file 导入的数据文件
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     */
    @Transactional(readOnly = false)
    @Override
    public String importData(MultipartFile file, Boolean isUpdateSupport) {
        if (file == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_GROUP_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzGiftCardGroupRespVO> list = ei.getDataList(TzGiftCardGroupRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzGiftCardGroupDO> dos = BeanUtils.toBean(list, TzGiftCardGroupDO.class);
                String failMsg = "";
                for (TzGiftCardGroupDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzGiftCardGroupMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_GROUP_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
