package cn.com.tg.repository.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.com.tg.base.dao.impl.BaseDaoImpl;
import cn.com.tg.entity.DepartmentEntity;
import cn.com.tg.pojo.ClassPojo;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.repository.ComlaintRepository;
import cn.com.tg.repository.DepartmentRepository;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

/**
 * 企业管理Dao
 */
@Repository("DapartmentRepository")
public class DepartmentRepositorympl extends BaseDaoImpl implements DepartmentRepository {

    /**
     * 获取总条数
     *
     * @param pojo
     * @return
     */
    @Override
    public int getDepartmentCount(DepartmentPojo pojo) {
//        String sql = "SELECT COUNT(1) AS count FROM(\n" +
//                "SELECT d.id AS departmentId,d.name AS departmentName,COUNT(d.id) AS totalCount FROM department d\n" +
//                "LEFT JOIN admin_user a\n" +
//                "ON d.id  = a.departmentId\n" +
//                "WHERE a.deleted = :deleted AND d.deleted = :deleted\n" +
//                "GROUP BY d.id) t";
        String sql = "SELECT d.id AS departmentId, d.name AS departmentName,d.type, \n" +
                "(SELECT COUNT(a.id) from admin_user a where a.departmentId = d.id and a.deleted = 0) AS totalCount \n" +
                "FROM department d  WHERE  d.deleted = 0";
        Map<String, Object> params = new HashMap<>(16);
//        // 企业名称/联系人/联系方式
//        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
//            sql += " and userName like :keyword or telphone like :keyword or extra1 like :keyword";
//            params.put("keyword", "%" + pojo.getKeyword() + "%");
//        }
//        params.put("deleted", 0);
        return this.countBySql(sql, params);
    }

    /**
     * 获取所有未删除得 普通部门列表
     *
     * @return
     */
    @Override
    public List<Map<String, Object>> getAllDepartment() {
        Map<String, Object> param = new HashMap<>(16);
        String sql = "select id,name from department where deleted = 0 and type = 1";

        return this.findMapBySql(sql,param);
    }

    /**
     * 获取列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getDepartmentList(DepartmentPojo pojo) {
        // by lixingxing
        String sql = "SELECT d.id AS departmentId, d.name AS departmentName,d.type, \n" +
                "(SELECT COUNT(a.id) from admin_user a where a.departmentId = d.id and a.deleted = 0) AS totalCount \n" +
                "FROM department d  WHERE  d.deleted = 0";
        Map<String, Object> param = new HashMap<>(16);
//        // 企业名称/联系人/联系方式
//        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
//            sql += " and name like :keyword";
//            param.put("keyword", "%" + pojo.getKeyword() + "%");
//        }
//        param.put("deleted", 0);
        sql += " order by d.createTime desc";
        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
    }

    /**
     * 获取企业名称集合
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getDepartmentNameList(DepartmentPojo pojo) {
        Map<String, Object> param = new HashMap<>(16);
        String sql = "select id,name from department where deleted = 0";
        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += " and name like :keyword";
            param.put("keyword", "%" + pojo.getKeyword() + "%");
        }
        sql += " order by createTime desc";
        return this.findMapBySql(sql, param);
    }

    /**
     * 根据名称获取部门
     *
     * @param name
     * @return
     */
    @Override
    public List<Map<String, Object>> getDepartmentByName(String name){
        Map<String, Object> param = new HashMap<>(16);
        String sql = "select id,name from department where deleted = 0";
        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(name)) {
            sql += " and name = :keyword";
            param.put("keyword", name);
        }
        sql += " order by createTime desc";
        return this.findMapBySql(sql, param);
    }


//    /**
//     * 数据分析总条数
//     *
//     * @param pojo
//     * @return
//     */
//    @Override
//    public int getStaticListCount(DepartmentPojo pojo) {
//        String sql = "SELECT\n" +
//                "\tcom.id as count\n" +
//                "FROM\n" +
//                "\tcomplaint com\n" +
//                "\tLEFT JOIN department dep ON dep.id = com.departmentId \n" +
//                "WHERE\n" +
//                "\tdep.deleted = 0 \n" +
//                "\tAND com.deleted = 0 ";
//        Map<String, Object> param = new HashMap<>(16);
//
//        // 企业名称/联系人/联系方式
//        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
//            sql += " and dep.userName like :keyword or dep.telphone like :keyword or dep.extra1 like :keyword";
//            //sql += " and (dep.userName like :keyword)";
//            param.put("keyword", "%" + pojo.getKeyword() + "%");
//        }
//
//        // 投诉类型
//        if (null != pojo.getComplaintType() && pojo.getComplaintType() > 0) {
//            sql += " and com.type= :complaintType";
//            param.put("complaintType", pojo.getComplaintType());
//        }
//
//        // 是否匿名
//        if (null != pojo.getSecrety() && pojo.getSecrety() != -1) {
//            sql += " and com.secrecy= :secrety";
//            param.put("secrety", pojo.getSecrety());
//        }
//
//        // 开始时间
//        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
//            sql += " and com.createTime >= :startTime";
//            param.put("startTime", pojo.getStartTime());
//        }
//
//        // 结束时间
//        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
//            sql += " and com.createTime <= :endTime";
//            param.put("endTime", pojo.getEndTime());
//        }
//        return this.countBySql(sql, param);
//    }

//    /**
//     * 数据分析
//     *
//     * @param pojo
//     * @return
//     */
//    @Override
//    public List<Map<String, Object>> getStaticList(DepartmentPojo pojo) {
//        String sql = "SELECT\n" +
//                "\tcom.id AS complaintId,\n" +
//                "\tdep.id AS departmentId,\n" +
//                "\tdep.userName AS departmentUserName,\n" +
//                "\tcom.userName AS complaintUserName,\n" +
//                "\tcom.comments,\n" +
//                "\tdep.telphone AS departmentPhone,\n" +
//                "\tcom.telphone AS comlaintPhone,\n" +
//                "\tcom.type AS complaintType,\n" +
//                "\tcom.secrecy,\n" +
//                "\tcom.statu,\n" +
//                "\tcom.createTime AS complaintCreateTime,\n" +
//                "\tcom.updateTime AS complaintUpdateTime \n" +
//                "FROM\n" +
//                "\tcomplaint com\n" +
//                "\tLEFT JOIN department dep ON dep.id = com.departmentId \n" +
//                "WHERE\n" +
//                "\tdep.deleted = 0 \n" +
//                "\tAND com.deleted = 0 ";
//        Map<String, Object> param = new HashMap<>(16);
//
//        // 企业名称/联系人/联系方式
//        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
//            sql += " and dep.userName like :keyword or dep.telphone like :keyword or dep.extra1 like :keyword";
//            //sql += " and (dep.userName like :keyword)";
//            param.put("keyword", "%" + pojo.getKeyword() + "%");
//        }
//
//        // 投诉类型
//        if (null != pojo.getComplaintType() && pojo.getComplaintType() > 0) {
//            sql += " and com.type= :complaintType";
//            param.put("complaintType", pojo.getComplaintType());
//        }
//
//        // 是否匿名
//        if (null != pojo.getSecrety() && pojo.getSecrety() != -1) {
//            sql += " and com.secrecy= :secrety";
//            param.put("secrety", pojo.getSecrety());
//        }
//
//        // 开始时间
//        if (StringUtils.isNotEmpty(pojo.getStartTime())) {
//            sql += " and com.createTime >= :startTime";
//            param.put("startTime", pojo.getStartTime());
//        }
//
//        // 结束时间
//        if (StringUtils.isNotEmpty(pojo.getEndTime())) {
//            sql += " and com.createTime <= :endTime";
//            param.put("endTime", pojo.getEndTime());
//        }
//
//        sql += " order by com.createTime desc";
//        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
//    }

    /**
     * 获取部门名称集合
     */
    @Override
    public List<Map<String, Object>> getClassNameList(ClassPojo pojo) {
        String sql = "select id,userName from class where deleted = 0 ";
        Map<String, Object> param = new HashMap<>(16);

        if (pojo.getClassId() != null && pojo.getClassId() > 0) {
            sql += " and id= :id";
            param.put("id", pojo.getClassId());
        }

        sql += " order by createTime desc";

        return this.findMapBySql(sql, param);
    }

//    /**
//     * 批量新增企业
//     * */
//    @Override
//    public int batchInsertCompany(DepartmentEntity entity){
//        String sql = "INSERT INTO department ( createTime, deleted, extra1, extra2, extra3, updateTime, address, logo, DESC, images, userName, telphone, type )\n" +
//                "VALUES\n" +
//                "\t(?,\n" +
//                "\t\t?,\n" +
//                "\t\t?,\n" +
//                "\t\t?,\n" +
//                "\t\t?,\n" +
//                "\t\t?,\n" +
//                "\t\t?,\n" +
//                "\t\t?,\n" +
//                "\t\t?,\n" +
//                "\t\t?,\n" +
//                "\t\t?,\n" +
//                "\t?,\n" +
//                "\t?)";
//
//        return this.executeSql(sql,)
//    }

    /**
     * 删除部门
     *
     * @param id
     * @return
     */
    @Override
    public int deleteByDepartmentId(Integer id) {
        //String hql = "DELETE FROM DepartmentEntity WHERE id = :id";
        String hql ="UPDATE DepartmentEntity SET deleted=1 where id = :id";
        Map<String, Object> params = new HashMap<>(16);
        params.put("id", id);
        return this.executeHql(hql, params);
    }
}
