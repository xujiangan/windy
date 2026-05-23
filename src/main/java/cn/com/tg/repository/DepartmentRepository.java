package cn.com.tg.repository;

import java.util.List;
import java.util.Map;

import cn.com.tg.base.dao.impl.BaseDao;
import cn.com.tg.entity.DepartmentEntity;
import cn.com.tg.pojo.ClassPojo;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.DepartmentPojo;

/**
 * 投诉访问类
 *
 */
public interface DepartmentRepository extends BaseDao {

    /**
     * 获取总条数
     *
     * @param pojo
     * @return
     * */
    int getDepartmentCount(DepartmentPojo pojo);

    /**
     * 获取所有未删除得 普通部门列表
     *
     * @return
     */
    List<Map<String, Object>> getAllDepartment();

    /**
     * 获取分页列表
     *
     * @param pojo
     * @return
     * */
    List<Map<String,Object>> getDepartmentList(DepartmentPojo pojo);


    /**
     * 根据名称获取部门
     *
     * @param name
     * @return
     * */
    List<Map<String,Object>> getDepartmentByName(String name);


    /**
     * 获取企业名称集合
     *
     * @param pojo
     * @return
     * */
    List<Map<String,Object>> getDepartmentNameList(DepartmentPojo pojo);

    /**
     * 数据分析总条数
     *
     * @param pojo
     * @return
     */
    //int getStaticListCount(DepartmentPojo pojo);

    /**
     * 数据分析
     *
     * @param pojo
     * @return
     */
    //List<Map<String, Object>> getStaticList(DepartmentPojo pojo);

    /**
     * 获取部门名称集合
     *
     */
    List<Map<String, Object>> getClassNameList(ClassPojo pojo);

    /**
     * 删除部门
     *
     * @param id
     * @return
     */
    int deleteByDepartmentId(Integer id);

//    /**
//     * 批量新增企业
//     * */
//    int batchInsertCompany(DepartmentEntity entity);
}
