package com.fuint.module.tz.service.giftcardworkflow;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.excel.ExcelImport;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowPageReqVO;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowRespVO;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowSaveReqVO;
import com.fuint.module.tz.controller.admin.giftcardworkflow.vo.TzGiftCardWorkFlowUpdateStatusReqVO;
import com.fuint.repository.mapper.MtStoreMapper;
import com.fuint.repository.model.MtStore;
import com.fuint.repository.tz.mapper.giftcard.TzGiftCardMapper;
import com.fuint.repository.tz.mapper.giftcardworkflow.TzGiftCardWorkFlowMapper;
import com.fuint.repository.tz.model.giftcard.TzGiftCardDO;
import com.fuint.repository.tz.model.giftcardgroup.TzGiftCardGroupDO;
import com.fuint.repository.tz.model.giftcardworkflow.TzGiftCardWorkFlowDO;
import com.tangzc.mpe.bind.Binder;
import com.yun.products.core2020.utils.QueryHelperMybatisPlus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_WORK_FLOW_IMPORT_FAIL;
import static com.fuint.module.tz.enums.ErrorCodeConstants.GIFT_CARD_WORK_FLOW_NOT_EXISTS;


/**
 * 专用卡管理 Service 实现类
 *
 * @author yunchao
 */
@Service
@Validated
@Slf4j
public class TzGiftCardWorkFlowServiceImpl extends ServiceImpl<TzGiftCardWorkFlowMapper, TzGiftCardWorkFlowDO> implements TzGiftCardWorkFlowService {

    @Resource
    private TzGiftCardWorkFlowMapper tzGiftCardWorkFlowMapper;

    @Resource
    private TzGiftCardMapper tzGiftCardMapper;

    @Resource
    private MtStoreMapper mtStoreMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createGiftCardWorkFlow(TzGiftCardWorkFlowSaveReqVO createReqVO) {
        // 插入
        TzGiftCardWorkFlowDO giftCardWorkFlow = BeanUtils.toBean(createReqVO, TzGiftCardWorkFlowDO.class);
        tzGiftCardWorkFlowMapper.insert(giftCardWorkFlow);


        // 返回
        return giftCardWorkFlow.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardWorkFlow(TzGiftCardWorkFlowSaveReqVO updateReqVO) {
        // 校验存在
        TzGiftCardWorkFlowDO old = this.validateGiftCardWorkFlowExists(updateReqVO.getId());
        // 更新
        TzGiftCardWorkFlowDO updateObj = BeanUtils.toBean(updateReqVO, TzGiftCardWorkFlowDO.class);
        tzGiftCardWorkFlowMapper.updateById(updateObj);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateGiftCardWorkFlowStatus(TzGiftCardWorkFlowUpdateStatusReqVO updateReqVO) {
        // 校验存在
        if (null == updateReqVO.getId() && CollUtil.isEmpty(updateReqVO.getIds())) {
            return;
        }
        // 更新
        tzGiftCardWorkFlowMapper.update(new LambdaUpdateWrapper<TzGiftCardWorkFlowDO>()
                .eq(null != updateReqVO.getId(), TzGiftCardWorkFlowDO::getId, updateReqVO.getId())
                .in(CollUtil.isNotEmpty(updateReqVO.getIds()), TzGiftCardWorkFlowDO::getId, updateReqVO.getIds())
                .set(null != updateReqVO.getType(), TzGiftCardWorkFlowDO::getType, updateReqVO.getType())
                .set(null != updateReqVO.getStatus(), TzGiftCardWorkFlowDO::getStatus, updateReqVO.getStatus())
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteGiftCardWorkFlow(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            List<TzGiftCardWorkFlowDO> dataList = new ArrayList<>();
            // 删除
            for (Long id : ids) {
                TzGiftCardWorkFlowDO db = tzGiftCardWorkFlowMapper.selectById(id);
                if (null != db) {
                    dataList.add(db);
                }
            }
            tzGiftCardWorkFlowMapper.deleteBatchIds(ids);
        }

    }

    private TzGiftCardWorkFlowDO validateGiftCardWorkFlowExists(Long id) {
        TzGiftCardWorkFlowDO vo = tzGiftCardWorkFlowMapper.selectById(id);
        if (vo == null) {
            throw ServiceExceptionUtil.exception(GIFT_CARD_WORK_FLOW_NOT_EXISTS);
        }
        return vo;
    }

    @Override
    public TzGiftCardWorkFlowDO getGiftCardWorkFlow(Long id) {
        TzGiftCardWorkFlowDO res = tzGiftCardWorkFlowMapper.selectById(id);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public TzGiftCardWorkFlowDO getGiftCardWorkFlow(TzGiftCardWorkFlowPageReqVO reqVO) {
        QueryWrapper<TzGiftCardWorkFlowDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardWorkFlowDO.class);
        query.last("limit 1");
        TzGiftCardWorkFlowDO res = tzGiftCardWorkFlowMapper.selectOne(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public List<TzGiftCardWorkFlowDO> getGiftCardWorkFlowList(TzGiftCardWorkFlowPageReqVO reqVO) {
        QueryWrapper<TzGiftCardWorkFlowDO> query = QueryHelperMybatisPlus.buildQuery(reqVO, TzGiftCardWorkFlowDO.class);
        List<TzGiftCardWorkFlowDO> res = tzGiftCardWorkFlowMapper.selectList(query);
        if (null != res) {
            Binder.bind(res);
        }
        return res;
    }

    @Override
    public PageResult<TzGiftCardWorkFlowDO> getGiftCardWorkFlowPage(TzGiftCardWorkFlowPageReqVO pageReqVO) {
        return getGiftCardWorkFlowPage(pageReqVO, true);
    }

    @Override
    public PageResult<TzGiftCardWorkFlowDO> getGiftCardWorkFlowPage(TzGiftCardWorkFlowPageReqVO pageReqVO, Boolean withBindRel) {
        IPage<TzGiftCardWorkFlowDO> page = MyBatisUtils.buildPage(pageReqVO);
        QueryWrapper<TzGiftCardWorkFlowDO> query = (QueryWrapper<TzGiftCardWorkFlowDO>) QueryHelperMybatisPlus.buildQuery(pageReqVO, TzGiftCardWorkFlowDO.class);
        IPage<TzGiftCardWorkFlowDO> mpPage = tzGiftCardWorkFlowMapper.selectPage(page, query);
        // 转换返回
        List<TzGiftCardWorkFlowDO> res = mpPage.getRecords();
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_WORK_FLOW_IMPORT_FAIL, "文件为空");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        try {
            ExcelImport ei = new ExcelImport(file, 2, 0);
            List<TzGiftCardWorkFlowRespVO> list = ei.getDataList(TzGiftCardWorkFlowRespVO.class);
            if (CollUtil.isNotEmpty(list)) {
                List<TzGiftCardWorkFlowDO> dos = BeanUtils.toBean(list, TzGiftCardWorkFlowDO.class);
                String failMsg = "";
                for (TzGiftCardWorkFlowDO data : dos) {
                    try {
                        // TODO 这里实现具体导入逻辑
                        tzGiftCardWorkFlowMapper.insert(data);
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
            throw ServiceExceptionUtil.exception(GIFT_CARD_WORK_FLOW_IMPORT_FAIL, failureMsg);
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public Boolean submitShenhe(@RequestBody TzGiftCardWorkFlowSaveReqVO giftCardWorkFlow) {

        Long id = giftCardWorkFlow.getId();
        String shenheRemarks = giftCardWorkFlow.getShenheRemarks();
        Integer status = giftCardWorkFlow.getStatus();
        TzGiftCardWorkFlowDO flow = tzGiftCardWorkFlowMapper.selectById(id);
        if (flow == null) {
            throw ServiceExceptionUtil.exception("记录不存在！");
        }
        if (StrUtil.isBlank(shenheRemarks)) {
            throw ServiceExceptionUtil.exception("审核意见不能为空！");
        }

        if (null == status || status < 1 || status > 2) {
            throw ServiceExceptionUtil.exception("参数错误！");
        }

        // 更新状态
        tzGiftCardWorkFlowMapper.update(new TzGiftCardWorkFlowDO(), new LambdaUpdateWrapper<TzGiftCardWorkFlowDO>()
                .eq(TzGiftCardWorkFlowDO::getId, id)
                .set(TzGiftCardWorkFlowDO::getStatus, status)
                .set(TzGiftCardWorkFlowDO::getShenheRemarks, shenheRemarks)
        );

        // 更新店铺等
        // 审核通过
        if (status == 1) {
            // 0=设置专用，1=设置非专用
            List<Long> giftCardIds = JSON.parseArray(flow.getGiftCardIds(), Long.class);
            if (flow.getType() == 0) {
                // 分组
                TzGiftCardGroupDO giftCardGroup = new TzGiftCardGroupDO();
                giftCardGroup.setId(flow.getGroupId());

                List<Long> shopIds = JSON.parseArray(flow.getShopIds(), Long.class);
                tzGiftCardMapper.update(new TzGiftCardDO(), new LambdaUpdateWrapper<TzGiftCardDO>()
                        .in(TzGiftCardDO::getGiftCardId, giftCardIds)
                        .set(TzGiftCardDO::getGroupId, giftCardGroup.getId())
                        .set(TzGiftCardDO::getZhuanyongFlag, 1)
                );
                mtStoreMapper.update(new MtStore(), new LambdaUpdateWrapper<MtStore>()
                        .in(MtStore::getId, shopIds)
                        .set(MtStore::getGiftCardGroupId, giftCardGroup.getId())
                );
            } else {
                tzGiftCardMapper.update(new TzGiftCardDO(), new LambdaUpdateWrapper<TzGiftCardDO>()
                        .in(TzGiftCardDO::getGiftCardId, giftCardIds)
                        .set(TzGiftCardDO::getZhuanyongFlag, 0)
                );
            }
        }
        return true;
    }

}
