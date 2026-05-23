package cn.com.tg.repository;

import java.util.List;
import java.util.Map;

import cn.com.tg.base.dao.impl.BaseDao;
import cn.com.tg.entity.UserEntity;
import cn.com.tg.pojo.UserPojo;

/**
 * 用户账户数据访问类
 *
 */
public interface UserRepository extends BaseDao {

    /**
     * 根据登录名查询用户登录账户信息
     *
     * @param userName
     * @return
     */
    UserEntity getUserByName(String userName);

    /**
     * 根据手机号查询用户登录账户信息
     *
     * @param phone
     * @return
     */
    UserEntity getUserByPhone(String phone);

    /**
     * 根据userName查询用户登录账户信息
     *
     * @param enterpriseId
     * @return
     */
    UserEntity getUserByEntriId(int enterpriseId);

    /**
     * 获取用户列表总条数
     *
     * @param pojo
     * @return
     * */
    int getUserCount(UserPojo pojo);

    /**
     * 获取用户分页列表
     *
     * @param pojo
     * @return
     * */
    List<Map<String,Object>> getUserList(UserPojo pojo);

    /**
     * 删除用户
     *
     * @param userId
     * @return
     * */
    int deleteByUserId(Integer userId);

    /**
     * 获取部门id获取用户列表
     *
     * @param departmentId
     * @return
     * */
    List<Map<String, Object>>  getUserListByDepartmentId(String departmentId);

}
