package cn.com.tg.service;

import java.util.List;
import java.util.Map;

import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.UserPojo;
import org.springframework.transaction.annotation.Transactional;

/**
 * 投诉业务逻辑层接口
 */
public interface ComplaintService {

    /**
     * 查询列表
     */
    Map<String, Object> getComplaintList(ComplaintPojo pojo);

    /**
     * 查询我的投诉列表
     *
     * @param pojo
     * @return
     */
    Map<String, Object> getMyComplaintList(ComplaintPojo pojo);

    /**
     * 诉求详情
     */
    Map<String, Object> getComplaintDetail(ComplaintPojo pojo);

    /**
     * 查询诉求回复列表
     *
     * @param pojo
     * @return
     */
    Map<String, Object> getComplaintReplyList(ComplaintPojo pojo);

    /**
     * 创建投诉
     */
    Map<String, Object> createComplaint(ComplaintPojo pojo);

    /**
     * 查询已退回分配列表
     *
     * @param pojo
     * @return
     */
    Map<String, Object> getBackDistributeList(ComplaintPojo pojo);

    /**
     * 查询分配列表
     *
     * @param pojo
     * @return
     */
    Map<String, Object> getDistributeList(ComplaintPojo pojo);

    /**
     * 批量去分配
     */
    Map<String, Object> addDistribution(ComplaintPojo pojo);

    /**
     * 撤销分配
     */
    Map<String, Object> deleteDistribution(ComplaintPojo pojo);

    /**
     * 退回分配
     */
    Map<String, Object> backDistribution(ComplaintPojo pojo);

    /**
     * 设置诉求等级
     */
    Map<String, Object> setAppealLevel(ComplaintPojo pojo);

    /**
     * 设置诉求满意度
     */
    Map<String, Object> setAppealsatisfaction(ComplaintPojo pojo);

    /**
     * 删除诉求回复
     */
    Map<String, Object> deleteAppealContent(ComplaintPojo pojo);

    /**
     * 新增或编辑诉求回复
     */
    Map<String, Object> setAppealContent(ComplaintPojo pojo);

    /**
     * 补充诉求内容
     *
     * @param pojo
     * @return
     */
    Map<String, Object> supplyAppealContent(ComplaintPojo pojo);

    /**
     * 修改诉求内容
     *
     * @param pojo
     * @return
     */
    Map<String, Object> updateAppealContent(ComplaintPojo pojo);

    /**
     * 查询可分配部门名称集合
     *
     * @param pojo
     * @return
     * */
    Map<String,Object> getDepartmentNameList(ComplaintPojo pojo);

    /**
     * 查询诉求反馈列表
     *
     * @param pojo
     * @return
     */
    Map<String, Object> getComplaintRecordList(ComplaintPojo pojo);

    /**
     * 统计投诉类型数据
     *
     * @param
     * @return
     */
    Map<String, Object> getComplaintStatic(ComplaintPojo pojo);


    /**
     * 统计单位完成情况数据
     *
     * @param
     * @return
     */
    Map<String, Object> queryDepartmentDoneCount(ComplaintPojo pojo);

    /**
     * 诉求交办统计
     *
     * @param
     * @return
     */
    Map<String, Object> queryAllDisDoneCount(ComplaintPojo pojo);
}
