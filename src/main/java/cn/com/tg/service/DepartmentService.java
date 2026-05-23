package cn.com.tg.service;

import java.util.Map;

import cn.com.tg.pojo.ClassPojo;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.DepartmentPojo;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 企业业务逻辑层接口
 */
public interface DepartmentService {

    /**
     * 查询列表
     */
    Map<String, Object> getDepartmentList(DepartmentPojo pojo);

    /**
     * 查询企业名称集合
     */
    Map<String, Object> getDepartmentNameList(DepartmentPojo pojo);

    /**
     * 查询企业名称集合
     *
     * @param pojo
     * @return
     */
   // Map<String, Object> getStaticList(DepartmentPojo pojo);

    /**
     * 查询部门名称集合
     *
     * @return
     */
    Map<String, Object> getClassNameList(ClassPojo pojo);

    /**
     * 导入企业excel
     */
    //Map<String, Object> importCompany(MultipartFile file) throws Exception;

    /**
     * 删除企业
     *
     * @param id
     * @return
     */
    Map<String, Object> deleteByDepartmentId(Integer id);

    /**
     * 保存或编辑部门
     *
     * @param pojo
     * @return
     * */
    Map<String,Object> saveOrUpdateDepartment(DepartmentPojo pojo);
}
