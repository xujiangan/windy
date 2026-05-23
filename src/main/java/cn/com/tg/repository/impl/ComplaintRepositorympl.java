package cn.com.tg.repository.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.com.tg.base.dao.impl.BaseDaoImpl;
import cn.com.tg.entity.UserEntity;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.ComplaintStaticPojo;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.pojo.UserPojo;
import cn.com.tg.repository.ComlaintRepository;
import cn.com.tg.repository.UserRepository;
import cn.hutool.core.collection.CollectionUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

/**
 * 投诉管理Dao
 */
@Repository("comlaintRepository")
public class ComplaintRepositorympl extends BaseDaoImpl implements ComlaintRepository {

    /**
     * 获取总条数
     *
     * @param pojo
     * @return
     */
    @Override
    public int getComplaintCount(ComplaintPojo pojo) {
        String sql = "SELECT\n" +
                " c.id AS count\n" +
                "FROM\n" +
                "  `complaint` c\n" +
                "  LEFT JOIN `enterprise` e ON c.`enterpriseId` = e.`id`\n" +
                "  WHERE e.`deleted` = 0 AND c.`deleted` = 0\n";
        Map<String, Object> params = new HashMap<>();

        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += " and e.ename like :keyword or e.contact like :keyword or e.userName like :keyword";
            params.put("keyword", "%" + pojo.getKeyword() + "%");
        }

        // 诉求类型
        if (pojo.getAppealType() != null && pojo.getAppealType() > 0) {
            sql += " AND c.appealType =:appealType ";
            params.put("appealType", pojo.getAppealType());
        }

        // 诉求等级
        if (pojo.getAppealLevel() != null && pojo.getAppealLevel() != -1) {
            sql += " AND c.appealLevel =:appealLevel ";
            params.put("appealLevel", pojo.getAppealLevel());
        }

        // 满意度
        if (pojo.getSatisfaction() != null && pojo.getSatisfaction() > 0) {
            sql += " AND c.satisfaction =:satisfaction ";
            params.put("satisfaction", pojo.getSatisfaction());
        }

        // 是否保密
        if (pojo.getSecrecy() != null) {
            sql += " AND c.secrecy =:secrecy ";
            params.put("secrecy", pojo.getSecrecy());
        }

        // 开始时间
        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
            sql += " and c.createTime >=:startTime";
            params.put("startTime", pojo.getStartTime());
        }

        // 结束时间
        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
            sql += " and c.createTime <=:endTime";
            params.put("endTime", pojo.getEndTime());
        }

        return this.countBySql(sql, params);
    }

    /**
     * 获取列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getComplaintList(ComplaintPojo pojo) {
        Map<String, Object> params = new HashMap<>();
        String sql = "SELECT\n" +
                "  c.`id`,\n" +
                "  c.`createTime` AS createDate,\n" +
                "  c.`deleted`,\n" +
                "  c.`updateTime` AS updateDate,\n" +
                "  c.`appealComments`,\n" +
                "  c.`enterpriseId`,\n" +
                "  c.`appealLevel`,\n" +
                "  c.`departmentId`,\n" +
                "  c.`secrecy`,\n" +
                "  c.`appealStatus`,\n" +
                "  c.`appealType`,\n" +
                "  c.`distributionId`,\n" +
                "  c.`satisfaction`,\n" +
                "  c.`appealExpandComments`,\n" +
                "  c.`docUrls`,\n" +
                "  c.`imageUrls`,\n" +
                "  e.`ename` AS enterpriseName,\n" +
                "  e.`userName` AS enterpriseUserName,\n" +
                "  e.`contact` AS enterprisePhone\n" +
                "FROM\n" +
                "  `complaint` c\n" +
                "  LEFT JOIN `enterprise` e ON c.`enterpriseId` = e.`id`\n" +
                "  WHERE e.`deleted` = 0 AND c.`deleted` = 0";
        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += " and e.ename like :keyword or e.contact like :keyword or e.userName like :keyword";
            params.put("keyword", "%" + pojo.getKeyword() + "%");
        }

        // 诉求类型
        if (pojo.getAppealType() != null && pojo.getAppealType() > 0) {
            sql += " AND c.appealType =:appealType ";
            params.put("appealType", pojo.getAppealType());
        }

        // 诉求等级
        if (pojo.getAppealLevel() != null && pojo.getAppealLevel() != -1) {
            sql += " AND c.appealLevel =:appealLevel ";
            params.put("appealLevel", pojo.getAppealLevel());
        }

        // 满意度
        if (pojo.getSatisfaction() != null && pojo.getSatisfaction() > 0) {
            sql += " AND c.satisfaction =:satisfaction ";
            params.put("satisfaction", pojo.getSatisfaction());
        }

        // 是否保密
        if (pojo.getSecrecy() != null) {
            sql += " AND c.secrecy =:secrecy ";
            params.put("secrecy", pojo.getSecrecy());
        }

        // 开始时间
        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
            sql += " and c.createTime >=:startTime";
            params.put("startTime", pojo.getStartTime());
        }

        // 结束时间
        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
            sql += " and c.createTime <=:endTime";
            params.put("endTime", pojo.getEndTime());
        }

        sql += " order by  c.createTime desc";
        return this.findMapBySql(sql, params, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取总条数
     *
     * @param pojo
     * @return
     */
    @Override
    public int getComplaintCountTwo(ComplaintPojo pojo) {
        String sql = "SELECT\n" +
                " c.id AS COUNT\n" +
                "FROM\n" +
                "  `complaint` c\n" +
                "  LEFT JOIN `enterprise` e\n" +
                "    ON c.`enterpriseId` = e.`id`\n" +
                "    LEFT JOIN question_distribution qd\n" +
                "    ON qd.`complaintId` = c.`id`\n" +
                "WHERE e.`deleted` = 0\n" +
                "  AND c.`deleted` = 0\n" +
                "  AND qd.`delete` = 0\n" +
                "  AND qd.`status` IN (0,1)";
        Map<String, Object> params = new HashMap<>(16);

        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += " and e.ename like :keyword or e.contact like :keyword or e.userName like :keyword";
            params.put("keyword", "%" + pojo.getKeyword() + "%");
        }

        // 部门id
        if (pojo.getDepartmentId() != null && pojo.getDepartmentId() > 0) {
            sql += " AND qd.`departmentId` =:departmentId ";
            params.put("departmentId", pojo.getDepartmentId());
        }

        // 诉求类型
        if (pojo.getAppealType() != null && pojo.getAppealType() > 0) {
            sql += " AND c.appealType =:appealType ";
            params.put("appealType", pojo.getAppealType());
        }

        // 诉求等级
        if (pojo.getAppealLevel() != null && pojo.getAppealLevel() != -1) {
            sql += " AND c.appealLevel =:appealLevel ";
            params.put("appealLevel", pojo.getAppealLevel());
        }

        // 满意度
        if (pojo.getSatisfaction() != null && pojo.getSatisfaction() > 0) {
            sql += " AND c.satisfaction =:satisfaction ";
            params.put("satisfaction", pojo.getSatisfaction());
        }

        // 是否保密
        if (pojo.getSecrecy() != null) {
            sql += " AND c.secrecy =:secrecy ";
            params.put("secrecy", pojo.getSecrecy());
        }

        // 开始时间
        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
            sql += " and c.createTime >=:startTime";
            params.put("startTime", pojo.getStartTime());
        }

        // 结束时间
        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
            sql += " and c.createTime <=:endTime";
            params.put("endTime", pojo.getEndTime());
        }

        return this.countBySql(sql, params);
    }

    /**
     * 获取列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getComplaintListTwo(ComplaintPojo pojo) {
        Map<String, Object> params = new HashMap<>();
        String sql = "SELECT\n" +
                "  c.`id`,\n" +
                "  c.`createTime` AS createDate,\n" +
                "  c.`deleted`,\n" +
                "  c.`updateTime` AS updateDate,\n" +
                "  c.`appealComments`,\n" +
                "  c.`enterpriseId`,\n" +
                "  c.`appealLevel`,\n" +
                "  c.`departmentId`,\n" +
                "  c.`secrecy`,\n" +
                "  c.`appealStatus`,\n" +
                "  c.`appealType`,\n" +
                "  c.`distributionId` AS distributionComplaintId,\n" +
                "  c.`satisfaction`,\n" +
                "  c.`appealExpandComments`,\n" +
                "  c.`docUrls`,\n" +
                "  c.`imageUrls`,\n" +
                "  e.`ename` AS enterpriseName,\n" +
                "  e.`userName` AS enterpriseUserName,\n" +
                "  e.`contact` AS enterprisePhone,\n" +
                "  qd.`id` AS distributionId,\n" +
                "  qd.`status`,\n" +
                "  qd.`departmentId` AS distributionDepartmentId,\n" +
                "  qd.`extra1` AS lastDoneTime\n" +
                "FROM\n" +
                "  `complaint` c\n" +
                "  LEFT JOIN `enterprise` e\n" +
                "    ON c.`enterpriseId` = e.`id`\n" +
                "    LEFT JOIN question_distribution qd\n" +
                "    ON qd.`complaintId` = c.`id`\n" +
                "WHERE e.`deleted` = 0\n" +
                "  AND c.`deleted` = 0\n" +
                "  AND qd.`delete` = 0\n" +
                "  AND qd.`status` IN (0,1)";
        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += " and e.ename like :keyword or e.contact like :keyword or e.userName like :keyword";
            params.put("keyword", "%" + pojo.getKeyword() + "%");
        }

        // 部门id
        if (pojo.getDepartmentId() != null && pojo.getDepartmentId() > 0) {
            sql += " AND qd.`departmentId` =:departmentId ";
            params.put("departmentId", pojo.getDepartmentId());
        }

        // 诉求类型
        if (pojo.getAppealType() != null && pojo.getAppealType() > 0) {
            sql += " AND c.appealType =:appealType ";
            params.put("appealType", pojo.getAppealType());
        }

        // 诉求等级
        if (pojo.getAppealLevel() != null && pojo.getAppealLevel() != -1) {
            sql += " AND c.appealLevel =:appealLevel ";
            params.put("appealLevel", pojo.getAppealLevel());
        }

        // 满意度
        if (pojo.getSatisfaction() != null && pojo.getSatisfaction() > 0) {
            sql += " AND c.satisfaction =:satisfaction ";
            params.put("satisfaction", pojo.getSatisfaction());
        }

        // 是否保密
        if (pojo.getSecrecy() != null) {
            sql += " AND c.secrecy =:secrecy ";
            params.put("secrecy", pojo.getSecrecy());
        }

        // 开始时间
        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
            sql += " and c.createTime >=:startTime";
            params.put("startTime", pojo.getStartTime());
        }

        // 结束时间
        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
            sql += " and c.createTime <=:endTime";
            params.put("endTime", pojo.getEndTime());
        }

        sql += " order by  c.createTime desc";
        return this.findMapBySql(sql, params, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取已退回的分配列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getBackDistributeList(ComplaintPojo pojo) {
        String sql = "SELECT\n" +
                "  qd.`complaintId`,\n" +
                "  qd.`id` AS distributionId,\n" +
                "  d.`id` AS departmentId,\n" +
                "  d.`name` AS departmentName,\n" +
                "  qd.`createTime` AS distributionTime,\n" +
                "  qd.`updateTime` AS backTime,\n" +
                "  qd.`reaseon` AS backReason,\n" +
                "  qd.`status`\n" +
                "FROM\n" +
                "  `question_distribution` qd\n" +
                "  LEFT JOIN department d\n" +
                "    ON qd.`departmentId` = d.`id`\n" +
                "WHERE qd.`delete` = 0\n" +
                "  AND d.`deleted` = 0";
        Map<String, Object> param = new HashMap<>(16);

        // 诉求id
        if (pojo.getAppealId() != null && pojo.getAppealId() > 0) {
            sql += " AND qd.`complaintId` =:appealId ";
            param.put("appealId", pojo.getAppealId());
        }

        // 分配状态 3 已退回
        if (pojo.getDistributionStatus() != null && pojo.getDistributionStatus() > 0) {
            sql += " AND qd.`status` = :distributionStatus ";
            param.put("distributionStatus", pojo.getDistributionStatus());
        }

        sql += " ORDER BY qd.`replyDate` DESC";
        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取所有的分配列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getDistributeList(ComplaintPojo pojo) {
        String sql = "  SELECT\n" +
                "  qd.`complaintId`,\n" +
                "  qd.`id` AS distributionId,\n" +
                "  d.`id` AS departmentId,\n" +
                "  d.`name` AS departmentName,\n" +
                "  qd.`createTime` AS distributionTime,\n" +
                "  qd.`replyDate` AS replyDate,\n" +
                "  qd.`createTime`,\n" +
                "  qd.`reaseon` AS backReason,\n" +
                "  qd.`status`,\n" +
                "  qd.`extra1` AS lastDoneTime,\n" +
                "  c.`appealLevel`\n" +
                "FROM\n" +
                "  `question_distribution` qd\n" +
                "  LEFT JOIN department d\n" +
                "    ON qd.`departmentId` = d.`id`\n" +
                "    LEFT JOIN complaint c\n" +
                "    ON c.`id` = qd.`complaintId`\n" +
                "WHERE qd.`delete` = 0\n" +
                "  AND d.`deleted` = 0\n" +
                "  AND c.`deleted` = 0\n" +
                "  AND qd.`status` IN (0, 1)";
        Map<String, Object> param = new HashMap<>(16);

        // 诉求id
        if (pojo.getAppealId() != null && pojo.getAppealId() > 0) {
            sql += " AND qd.complaintId = :appealId ";
            param.put("appealId", pojo.getAppealId());
        }

        // 部门用户id
        if (pojo.getDepartmentId() != null && pojo.getDepartmentId() > 0) {
            sql += " AND qd.departmentId = :departmentId ";
            param.put("departmentId", pojo.getDepartmentId());
        }

        sql += " ORDER BY qd.`replyDate` DESC";
        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取所有的分配列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getDistributeListTwo(ComplaintPojo pojo) {
        String sql = "  SELECT\n" +
                "  qd.`complaintId`,\n" +
                "  qd.`id` AS distributionId,\n" +
                "  d.`id` AS departmentId,\n" +
                "  d.`name` AS departmentName,\n" +
                "  qd.`createTime` AS distributionTime,\n" +
                "  qd.`replyDate` AS replyDate,\n" +
                "  qd.`createTime`,\n" +
                "  qd.`reaseon` AS backReason,\n" +
                "  qd.`status`,\n" +
                "  c.`extra1` AS lastDoneTime,\n" +
                "  c.`appealLevel`\n" +
                "FROM\n" +
                "  `question_distribution` qd\n" +
                "  LEFT JOIN department d\n" +
                "    ON qd.`departmentId` = d.`id`\n" +
                "    LEFT JOIN complaint c\n" +
                "    ON c.`id` = qd.`complaintId`\n" +
                "WHERE qd.`delete` = 0\n" +
                "  AND d.`deleted` = 0\n" +
                "  AND c.`deleted` = 0";
        Map<String, Object> param = new HashMap<>(16);

        // 诉求id
        if (pojo.getAppealId() != null && pojo.getAppealId() > 0) {
            sql += " AND qd.complaintId = :appealId ";
            param.put("appealId", pojo.getAppealId());
        }

        // 部门用户id
        if (pojo.getDepartmentId() != null && pojo.getDepartmentId() > 1) {
            sql += " AND qd.departmentId = :departmentId ";
            param.put("departmentId", pojo.getDepartmentId());
        }

        sql += " ORDER BY qd.`replyDate` DESC";
        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取所有的分配记录
     *
     * @param departmentId
     * @return
     */
    @Override
    public List<Map<String, Object>> getDistributeDetail(int departmentId) {
        String sql = "SELECT\n" +
                "  qd.`complaintId`,\n" +
                "  qd.`id` AS distributionId,\n" +
                "  d.`id` AS departmentId,\n" +
                "  d.`name` AS departmentName,\n" +
                "  qd.`createTime` AS distributionTime,\n" +
                "  qd.`replyDate` AS lastDoneTime,\n" +
                "  qd.`reaseon` AS backReason,\n" +
                "  qd.`status`\n" +
                "FROM\n" +
                "  `question_distribution` qd\n" +
                "  LEFT JOIN department d\n" +
                "    ON qd.`departmentId` = d.`id`\n" +
                "WHERE qd.`delete` = 0\n" +
                "  AND d.`deleted` = 0 AND qd.`status` NOT IN (2,3)";
        Map<String, Object> param = new HashMap<>(16);

//        // 诉求id
//        if (pojo.getAppealId() != null && pojo.getAppealId() > 0) {
//            sql += " AND qd.complaintId = :appealId ";
//            param.put("appealId", pojo.getAppealId());
//        }

        // 诉求id
        if (departmentId > 0) {
            sql += " AND d.`id` = :departmentId ";
            param.put("departmentId", departmentId);
        }

        sql += " ORDER BY qd.`replyDate` DESC";
        return this.findMapBySql(sql, param);
    }



    /**
     * 获取此部门是否有分配记录
     *
     * @param departmentId
     * @return
     */
    @Override
    public List<Map<String, Object>> getDepartmentHasDis(int appealId,int departmentId) {
        String sql = "SELECT\n" +
                "  qd.`complaintId`,\n" +
                "  qd.`id` AS distributionId,\n" +
                "  d.`id` AS departmentId,\n" +
                "  d.`name` AS departmentName,\n" +
                "  qd.`createTime` AS distributionTime,\n" +
                "  qd.`replyDate` AS lastDoneTime,\n" +
                "  qd.`reaseon` AS backReason,\n" +
                "  qd.`status`\n" +
                "FROM\n" +
                "  `question_distribution` qd\n" +
                "  LEFT JOIN department d\n" +
                "    ON qd.`departmentId` = d.`id`\n" +
                "WHERE qd.`delete` = 0\n" +
                "  AND d.`deleted` = 0 AND qd.`status` NOT IN (2,3)";
        Map<String, Object> param = new HashMap<>(16);

//        // 诉求id
        if (appealId > 0) {
            sql += " AND qd.complaintId = :appealId ";
            param.put("appealId", appealId);
        }

        // 诉求id
        if (departmentId > 0) {
            sql += " AND d.`id` = :departmentId ";
            param.put("departmentId", departmentId);
        }
        return this.findMapBySql(sql, param);
    }

    /**
     * 获取所有的分配记录
     *
     * @param departmentId
     * @return
     */
    @Override
    public List<Map<String, Object>> getDistributeAll(int departmentId) {
        String sql = "SELECT\n" +
                "  qd.`complaintId`,\n" +
                "  qd.`id` AS distributionId,\n" +
                "  qd.`createTime` AS distributionTime,\n" +
                "  qd.`replyDate` AS replyDate,\n" +
                "  qd.`extra1` AS lastDoneTime,\n" +
                "  qd.`reaseon` AS backReason,\n" +
                "  qd.`status`\n" +
                "FROM\n" +
                "  `question_distribution` qd\n" +
                "    LEFT JOIN complaint c\n" +
                "    ON c.`id` = qd.`complaintId`\n" +
                "WHERE qd.`delete` = 0\n" ;
        Map<String, Object> param = new HashMap<>(16);

        // 部门id
        if (departmentId > 0) {
            sql += " AND qd.`departmentId` = :departmentId ";
            param.put("departmentId", departmentId);
        }
        return this.findMapBySql(sql, param);
    }

    /**
     * 获取总条数
     *
     * @param pojo
     * @return
     */
    @Override
    public int getMyComplaintCount(ComplaintPojo pojo) {
        String sql = "SELECT\n" +
                " c.id AS count\n" +
                "FROM\n" +
                "  `complaint` c\n" +
                "  LEFT JOIN `enterprise` e ON c.`enterpriseId` = e.`id`\n" +
                "  WHERE e.`deleted` = 0 AND c.`deleted` = 0\n";
        Map<String, Object> params = new HashMap<>();

        // 企业名称/联系人   /联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            if(pojo.getKeyword().length() == 11){
                sql += " and e.contact =:keyword";
                params.put("keyword", pojo.getKeyword());
            }else{
                sql += " and e.ename like :keyword or e.userName like :keyword";
                params.put("keyword", "%" + pojo.getKeyword() + "%");
            }
        }

        // 企业id
        if (null != pojo.getEnterpriseId() && pojo.getEnterpriseId() > 0) {
            sql += " and c.enterpriseId =:enterpriseId";
            params.put("enterpriseId", pojo.getEnterpriseId());
        }

        // 开始时间
        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
            sql += " and c.createTime >=:startTime";
            params.put("startTime", pojo.getStartTime());
        }

        // 结束时间
        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
            sql += " and c.createTime <=:endTime";
            params.put("endTime", pojo.getEndTime());
        }
        sql += " ORDER BY c.createTime DESC";
        return this.countBySql(sql, params);
    }

    /**
     * 获取我的诉求列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getMyComplaintList(ComplaintPojo pojo) {
        Map<String, Object> params = new HashMap<>();
        String sql = "SELECT\n" +
                "  c.`id`,\n" +
                "  c.`createTime` AS createDate,\n" +
                "  c.`deleted`,\n" +
                "  c.`updateTime` AS updateDate,\n" +
                "  c.`appealComments`,\n" +
                "  c.`enterpriseId`,\n" +
                "  c.`appealLevel`,\n" +
                "  c.`departmentId`,\n" +
                "  c.`secrecy`,\n" +
                "  c.`appealStatus`,\n" +
                "  c.`appealType`,\n" +
                "  c.`distributionId`,\n" +
                "  c.`satisfaction`,\n" +
                "  c.`appealExpandComments`,\n" +
                "  e.`ename` AS enterpriseName,\n" +
                "  e.`userName` AS enterpriseUserName,\n" +
                "  e.`contact` AS enterprisePhone\n" +
                "FROM\n" +
                "  `complaint` c\n" +
                "  LEFT JOIN `enterprise` e ON c.`enterpriseId` = e.`id`\n" +
                "  WHERE e.`deleted` = 0 AND c.`deleted` = 0";
        // 企业名称/联系人   /联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            if(pojo.getKeyword().length() == 11){
                sql += " and e.contact =:keyword";
                params.put("keyword", pojo.getKeyword());
            }else{
                sql += " and e.ename like :keyword or e.userName like :keyword";
                params.put("keyword", "%" + pojo.getKeyword() + "%");
            }
        }

        // 企业id
        if (null != pojo.getEnterpriseId() && pojo.getEnterpriseId() > 0) {
            sql += " and c.enterpriseId =:enterpriseId";
            params.put("enterpriseId", pojo.getEnterpriseId());
        }

        // 开始时间
        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
            sql += " and c.createTime >=:startTime";
            params.put("startTime", pojo.getStartTime());
        }

        // 结束时间
        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
            sql += " and c.createTime <=:endTime";
            params.put("endTime", pojo.getEndTime());
        }
        sql += " ORDER BY c.createTime DESC";
        return this.findMapBySql(sql, params, pojo.getPage(), pojo.getCount());
    }

    /**
     * 诉求详情
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getComplaintDetail(ComplaintPojo pojo) {
        Map<String, Object> params = new HashMap<>();
        String sql = "SELECT\n" +
                "  c.`id`,\n" +
                "  c.`createTime` AS createDate,\n" +
                "  c.`deleted`,\n" +
                "  c.`updateTime` AS updateDate,\n" +
                "  c.`appealComments`,\n" +
                "  c.`enterpriseId`,\n" +
                "  c.`appealLevel`,\n" +
                "  c.`departmentId`,\n" +
                "  c.`secrecy`,\n" +
                "  c.`appealStatus`,\n" +
                "  c.`appealType`,\n" +
                "  c.`distributionId`,\n" +
                "  c.`satisfaction`,\n" +
                "  c.`appealExpandComments`,\n" +
                "  e.`ename` AS enterpriseName,\n" +
                "  e.`userName` AS enterpriseUserName,\n" +
                "  e.`contact` AS enterprisePhone,\n" +
                "  c.`imageUrls`,\n" +
                "  c.`docUrls`,\n" +
                "  c.`extra1` AS lastDoneTime\n" +
                " FROM\n" +
                "  `complaint` c\n" +
                "  LEFT JOIN `enterprise` e ON c.`enterpriseId` = e.`id`\n" +
                "  WHERE e.`deleted` = 0 AND c.`deleted` = 0 AND  c.`id`=:appealId";
        params.put("appealId", pojo.getAppealId());

        return this.findMapBySql(sql, params, 1, 1);
    }

    /**
     * 获取诉求回复总条数
     *
     * @param pojo
     * @return
     */
    @Override
    public int getComplaintReplyCount(ComplaintPojo pojo) {
        String sql = "SELECT\n" +
                "  id AS count\n" +
                "FROM\n" +
                "  question_reply\n" +
                "WHERE deleted = 0\n" +
                "  AND complaintId =:appealId";
        Map<String, Object> params = new HashMap<>();

        params.put("appealId", pojo.getAppealId());
        sql += " ORDER BY createTime DESC";
        return this.countBySql(sql, params);
    }

    /**
     * 获取诉求回复列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getComplaintReplyList(ComplaintPojo pojo) {
        Map<String, Object> params = new HashMap<>();
        String sql = "SELECT\n" +
                "  qr.`id`,\n" +
                "  qr.`complaintId`,\n" +
                "  qr.`replyUserId`,\n" +
                "  qr.`replyDepartmentId`,\n" +
                "  qr.`replyContents`,\n" +
                "  qr.`createTime`,\n" +
                "  qr.`updateTime`,\n" +
                "  qr.`deleted`,\n" +
                "  qr.`distributionId`,\n" +
                "  qr.`extra1`,\n" +
                "  qr.`extra2`,\n" +
                "  qr.`extra3`,\n" +
                "  qr.`imageUrls`,\n" +
                "  qr.`docUrls`,\n" +
                "  d.`name` AS departmentName,\n" +
                "  d.`id` AS departmentId\n" +
                "FROM\n" +
                "  question_reply qr\n" +
                "  LEFT JOIN department d\n" +
                "    ON qr.`replyDepartmentId` = d.`id`\n" +
                "WHERE qr.deleted = 0\n" +
                "  AND d.`deleted` = 0 AND complaintId =:appealId";
        params.put("appealId", pojo.getAppealId());
        sql += " ORDER BY qr.createTime DESC";
        return this.findMapBySql(sql, params, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取部门名称集合
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getDepartmentNameList(ComplaintPojo pojo) {
        Map<String, Object> param = new HashMap<>(16);
        String sql = "SELECT d.`id` AS departmentId,d.`name` AS departmentName,qd.`status` FROM question_distribution qd\n" +
                "                RIGHT JOIN department d\n" +
                "                ON qd.`departmentId` = d.`id`\n" +
                "                WHERE   d.`deleted` = 0 AND d.`id` NOT IN (1) AND ISNULL(qd.`status`)";
        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += "  qd.`id` =:appealId";
            param.put("appealId", pojo.getAppealId());
        }
        sql += " order by d.createTime desc";
        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取可分配的部门集合
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getEnableDepartmentNameList(ComplaintPojo pojo) {
        Map<String, Object> param = new HashMap<>(16);
        String sql = "SELECT d.`id` AS departmentId,d.`name` AS departmentName,qd.`status` FROM question_distribution qd\n" +
                "                RIGHT JOIN department d\n" +
                "                ON qd.`departmentId` = d.`id`\n" +
                "                WHERE   d.`deleted` = 0 AND d.`type` = 1 AND qd.`status` IN (2,3) AND qd.`delete` = 0";
        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += "  qd.`id` =:appealId";
            param.put("appealId", pojo.getAppealId());
        }
        sql += " order by d.createTime desc";
        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取可分配的部门集合
     *  // by lixingxing
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getCanDisDepartmentNameList(ComplaintPojo pojo) {
        Map<String, Object> param = new HashMap<>(16);
        String sql = "SELECT d.`id` AS departmentId,d.`name` AS departmentName from department d\n" +
                "         where  d.`type` = 1 and d.`deleted` = 0\n" +
                "and \n" +
                "(select count(1) from question_distribution qd where qd.`complaintId` = :appealId and qd.`departmentId` = d.`id` and qd.`status` in (0,1)) = 0";
        sql += " order by d.createTime desc";
        param.put("appealId", pojo.getAppealId());
        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取诉求列表反馈
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getComplaintRecordList(ComplaintPojo pojo) {
        Map<String, Object> params = new HashMap<>();
        String sql = "SELECT * FROM question_record WHERE deleted = 0";
        // 诉求id
        if (pojo.getAppealId() != null && pojo.getAppealId() > 0) {
            sql += " AND `extra1` =:appealId ";
            params.put("appealId", pojo.getAppealId());
        }
        return this.findMapBySql(sql, params);
    }

    /**
     * 获取投诉类型统计数据
     *
     * @param
     * @return
     */
    @Override
    public List<Map<String, Object>> getComplaintStatic(ComplaintPojo pojo) {
        String sql = "SELECT\n" +
                "SUM(CASE c.`appealType` WHEN 1 THEN 1 ELSE 0 END) AS typeOneCount,\n" +
                "SUM(CASE c.`appealType` WHEN 2 THEN 1 ELSE 0 END) AS typeTwoCount,\n" +
                "SUM(CASE c.`appealType` WHEN 3 THEN 1 ELSE 0 END) AS typeThreeCount,\n" +
                "SUM(CASE c.`appealType` WHEN 4 THEN 1 ELSE 0 END) AS typeFourCount,\n" +
                "COUNT(c.id) AS totalCount\n" +
                "FROM `complaint` c WHERE c.deleted = 0";

        Map<String, Object> param = new HashMap<>(16);
        // 诉求等级
        if (pojo.getAppealLevel() != null && pojo.getAppealLevel() != -1) {
            sql += " AND c.appealLevel =:appealLevel ";
            param.put("appealLevel", pojo.getAppealLevel());
        }

        // 开始时间
        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
            sql += " and c.createTime >=:startTime";
            param.put("startTime", pojo.getStartTime());
        }

        // 结束时间
        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
            sql += " and c.createTime <=:endTime";
            param.put("endTime", pojo.getEndTime());
        }

        return this.findMapBySql(sql, param);
    }



    /**
     * 获取诉求满意度数据报表
     *
     * @param
     * @return
     */
    @Override
    public List<Map<String, Object>> getComplaintSatisfaction(ComplaintPojo pojo) {
        String sql = "SELECT\n" +
                "SUM(if(c.`satisfaction` is NULL or c.`satisfaction` = 0 ,1,0)) AS countNoWrite,\n" +
                "SUM(CASE c.`satisfaction` WHEN 1 THEN 1 ELSE 0 END) AS countManyi,\n" +
                "SUM(CASE c.`satisfaction` WHEN 2 THEN 1 ELSE 0 END) AS countYiban,\n" +
                "SUM(CASE c.`satisfaction` WHEN 3 THEN 1 ELSE 0 END) AS countBuManyi,\n" +
                "COUNT(c.id) AS totalCount\n" +
                "FROM `complaint` c WHERE c.deleted = 0 and (select count(1) from question_distribution d where d.complaintId = c.id and d.status in (0,1)) > 0";

        Map<String, Object> param = new HashMap<>(16);

        // 开始时间
        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
            sql += " and c.createTime >=:startTime";
            param.put("startTime", pojo.getStartTime());
        }

        // 结束时间
        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
            sql += " and c.createTime <=:endTime";
            param.put("endTime", pojo.getEndTime());
        }

        return this.findMapBySql(sql, param);
    }


    @Override
    public List<Map<String, Object>> getComplaintJiaoban(int type, ComplaintPojo pojo) {
        Map<String, Object> param = new HashMap<>(16);

        String sql = "";
        if(type == 0){
            sql = "SELECT count(1) count FROM `complaint` c  WHERE c.deleted = 0 and \n" +
                    "(select count(1) from question_distribution d where d.complaintId = c.id and d.status in (0,1)) > 0 ";
        }
        else if(type == 1){
            sql = "SELECT COUNT(1) count FROM `complaint` c  WHERE c.deleted = 0 and \n" +
                    "(select count(1) from question_distribution d where d.complaintId = c.id and d.status = 0 ) = 0\n" +
                    "and \n" +
                    "(select count(1) from question_distribution d where d.complaintId = c.id and d.status = 1 ) > 0";
        }
        else if(type == 2){
            sql = "SELECT count(1) count FROM `complaint` c  WHERE c.deleted = 0 and \n" +
                    "(select count(1) from question_distribution d where d.complaintId = c.id and d.status = 0) > 0 ";
        }

        // 开始时间
        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
            sql += " and c.createTime >=:startTime";
            param.put("startTime", pojo.getStartTime());
        }

        // 结束时间
        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
            sql += " and c.createTime <=:endTime";
            param.put("endTime", pojo.getEndTime());
        }
        return this.findMapBySql(sql, param);
    }
}
