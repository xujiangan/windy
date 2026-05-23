package cn.com.tg.repository.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.com.tg.base.dao.impl.BaseDaoImpl;
import cn.com.tg.entity.UserEntity;
import cn.com.tg.pojo.UserPojo;
import cn.com.tg.repository.UserRepository;
import cn.hutool.core.collection.CollectionUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

/**
 * 用户账户管理Dao
 */
@Repository("userRepository")
public class UserRepositorympl extends BaseDaoImpl implements UserRepository {

    /**
     * 根据userName查询用户登录账户信息
     *
     * @param userName
     * @return
     */
    @Override
    public UserEntity getUserByName(String userName) {
        Map<String, Object> sqlParams = new HashMap<>(16);
        String hql = "FROM UserEntity WHERE userName = :userName AND deleted = :deleted";
        sqlParams.put("userName", userName);
        sqlParams.put("deleted", UserEntity.FLAG_NO);
        return this.get(UserEntity.class, hql, sqlParams);
    }

    /**
     * 根据手机号查询用户登录账户信息
     *
     * @param phone
     * @return
     */
    @Override
    public UserEntity getUserByPhone(String phone) {
        Map<String, Object> sqlParams = new HashMap<>(16);
        String hql = "FROM UserEntity WHERE phone = :phone AND deleted = :deleted";
        sqlParams.put("phone", phone);
        sqlParams.put("deleted", UserEntity.FLAG_NO);
        return this.get(UserEntity.class, hql, sqlParams);
    }

    /**
     * 根据userName查询用户登录账户信息
     *
     * @param enterpriseId
     * @return
     */
    @Override
    public UserEntity getUserByEntriId(int enterpriseId) {
        Map<String, Object> sqlParams = new HashMap<>(16);
        String hql = "FROM UserEntity WHERE enterpriseId = :enterpriseId AND deleted = :deleted";
        sqlParams.put("enterpriseId", enterpriseId);
        sqlParams.put("deleted", UserEntity.FLAG_NO);
        return this.get(UserEntity.class, hql, sqlParams);
    }

    /**
     * 获取用户总条数
     *
     * @param pojo
     * @return
     */
    @Override
    public int getUserCount(UserPojo pojo) {
        String sql = "SELECT\n" +
                "  u.id AS COUNT\n" +
                "FROM\n" +
                "  admin_user u\n" +
                "  LEFT JOIN department d\n" +
                "    ON u.`departmentId` = d.`id`\n" +
                "  LEFT JOIN enterprise e\n" +
                "    ON u.enterpriseId = e.`id`\n" +
                "WHERE u.`deleted` = 0";
        Map<String, Object> params = new HashMap<>();

        // 搜索参数是否存在
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += " AND u.accountName like :keyword OR u.phone like :keyword ";
            params.put("keyword", "%" + pojo.getKeyword() + "%");
        }
        if (pojo.getUserType() != null && pojo.getUserType() > 0) {
            sql += " AND u.userType = :userType ";
            params.put("userType", pojo.getUserType());
        }
        sql += " order by u.createTime desc";
        return this.countBySql(sql, params);
    }

    /**
     * 获取用户列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getUserList(UserPojo pojo) {
        String sql = "SELECT\n" +
                "  u.`id` AS userId,\n" +
                "  u.phone AS userPhone,\n" +
                "  u.`roleId` AS userRoleId,\n" +
                "  u.`accountName` AS userAccountName,\n" +
                "  u.`userName` AS userName,\n" +
                "  u.`password` AS passwords,\n" +
                "  u.userType AS userType,\n" +
                "  u.`departmentId` AS departmentId,\n" +
                "  u.`enterpriseId` AS enterpriseId,\n" +
                "  d.`name` AS departmentName,\n" +
                "  e.`ename` AS enterpriseName\n" +
                "FROM\n" +
                "  admin_user u\n" +
                "  LEFT JOIN department d\n" +
                "    ON u.`departmentId` = d.`id`\n" +
                "  LEFT JOIN enterprise e\n" +
                "    ON u.enterpriseId = e.`id`\n" +
                "WHERE u.`deleted` = 0";
        Map<String, Object> param = new HashMap<>(16);
        if (pojo.getUserType() != null && pojo.getUserType() > 0) {
            sql += " and u.userType = :userType ";
            param.put("userType", pojo.getUserType());
        }

        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += " and u.accountName like :keyword OR u.phone like :keyword ";
            param.put("keyword", "%" + pojo.getKeyword() + "%");
        }
        sql += " order by u.createTime desc";
        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
    }

    /**
     * 删除用户
     *
     * @param id
     * @return
     */
    @Override
    public int deleteByUserId(Integer id) {
        String hql = "DELETE FROM UserEntity WHERE id = :id";
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        return this.executeHql(hql, params);
    }

    @Override
    public List<Map<String, Object>>  getUserListByDepartmentId(String departmentId) {
        String sql = "SELECT\n" +
                "  u.`id` AS userId,\n" +
                "  u.phone AS userPhone \n" +
                "FROM\n" +
                "  admin_user u\n" +
                "  where u.`departmentId` = :id and " +
                " u.`deleted` = 0  order by createTime desc";
        Map<String, Object> param = new HashMap<>(16);
        param.put("id", departmentId);
        return this.findMapBySql(sql, param);
    }

//    /**新增用户*/
//    @Override
//    public int addUser(UserPojo pojo){
//
//    }

    /**
     * 根据用户管理部门id查询部门id 【数据隔离用】
     *
     * @param userId 账号id
     * @param classId 部门id
     * @param userType 账号类型
     * */
    public Map<String, Object> getClassByUserRelId(Integer userId, Integer classId, Integer userType) {
        String sql = "SELECT\n" +
                "\tusr.id AS userId,\n" +
                "\tusr.userRelId,\n" +
                "\tcls.id AS classId,\n" +
                "\tusr.type AS userType,\n" +
                "\tcls.classType \n" +
                "FROM\n" +
                "\t`user` usr\n" +
                "\tLEFT JOIN class cls ON usr.userRelId = cls.id \n" +
                "WHERE\n" +
                "\tusr.deleted = 0 \n" +
                "\tAND cls.deleted = 0 \n";

        Map<String, Object> params = new HashMap<>(16);
        // 账号id
        if (null != userId && userId != 0) {
            sql += " and usr.id= :userId";
            params.put("userId", userId);
        }

        // 部门id
        if (null != classId && classId != 0) {
            sql += " and cls.id= :classId";
            params.put("classId", classId);
        }

        // 账号类型
        if (null != userType && userType != 0) {
            sql += " and usr.type= :userType";
            params.put("userType", userType);
        }

        return CollectionUtil.isNotEmpty(this.findMapBySql(sql, params)) ? this.findMapBySql(sql, params).get(0) : null;
    }
}
