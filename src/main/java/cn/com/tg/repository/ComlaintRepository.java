package cn.com.tg.repository;

import java.util.List;
import java.util.Map;

import cn.com.tg.base.dao.impl.BaseDao;
import cn.com.tg.entity.UserEntity;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.ComplaintStaticPojo;
import cn.com.tg.pojo.UserPojo;

/**
 * 投诉访问类
 */
public interface ComlaintRepository extends BaseDao {

    /**
     * 获取总条数
     *
     * @param pojo
     * @return
     */
    int getComplaintCount(ComplaintPojo pojo);

    /**
     * 获取总条数
     *
     * @param pojo
     * @return
     */
    int getComplaintCountTwo(ComplaintPojo pojo);

    /**
     * 获取我的诉求总条数
     *
     * @param pojo
     * @return
     */
    int getMyComplaintCount(ComplaintPojo pojo);

    /**
     * 获取分页列表
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getComplaintList(ComplaintPojo pojo);

    /**
     * 获取分页列表
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getComplaintListTwo(ComplaintPojo pojo);

    /**
     * 获取已退回分配分页列表
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getBackDistributeList(ComplaintPojo pojo);

    /**
     * 获取未撤销、未退回分配分页列表
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getDistributeList(ComplaintPojo pojo);

    List<Map<String,Object>> getDistributeListTwo(ComplaintPojo pojo);

    /**
     * 获取所有的 待处理+已处理的分配记录
     *
     * @param departmentId
     * @return
     */
    List<Map<String, Object>> getDistributeDetail(int departmentId);


    /**
     * 获取 部门是否已经分配 （ 存在 待处理 + 已处理的分配记录）
     *
     * @param departmentId
     * @return
     */
    List<Map<String, Object>> getDepartmentHasDis(int applearId, int departmentId);

    /**
     * 获取所有的分配记录
     *
     * @param departmentId
     * @return
     */
    List<Map<String, Object>> getDistributeAll(int departmentId);


    /**
     * 获取我的诉求列表
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getMyComplaintList(ComplaintPojo pojo);

    /**
     * 诉求详情
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getComplaintDetail(ComplaintPojo pojo);

    /**
     * 获取诉求回复总条数
     *
     * @param pojo
     * @return
     */
    int getComplaintReplyCount(ComplaintPojo pojo);

    /**
     * 获取诉求回复列表
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getComplaintReplyList(ComplaintPojo pojo);

    /**
     * 查询可分配部门名称集合
     *
     * @param pojo
     * @return
     * */
    List<Map<String,Object>> getDepartmentNameList(ComplaintPojo pojo);

    /**
     * 查询可分配部门名称集合
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getEnableDepartmentNameList(ComplaintPojo pojo);


    /**
     * 查询可分配部门名称集合
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getCanDisDepartmentNameList(ComplaintPojo pojo);


    /**
     * 获取诉求列表反馈
     *
     * @param pojo
     * @return
     */
    List<Map<String, Object>> getComplaintRecordList(ComplaintPojo pojo);

    /**
     * 获取投诉类型统计数据
     *
     * @param
     * @return
     */
    List<Map<String, Object>> getComplaintStatic(ComplaintPojo pojo);


    /**
     * 获取诉求满意度数据报表
     *
     * @param
     * @return
     */
    List<Map<String, Object>> getComplaintSatisfaction(ComplaintPojo pojo);

    /**
     * 获取诉求交办相关数据
     * @param pojo
     * @param type 0 总数 1完成数 2未完成数
     * @return
     */
    List<Map<String, Object>>  getComplaintJiaoban(int type,ComplaintPojo pojo);
}
