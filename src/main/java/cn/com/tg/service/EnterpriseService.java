package cn.com.tg.service;

import java.util.Map;

import cn.com.tg.pojo.ClassPojo;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.pojo.EnterprisePojo;

/**
 * 企业管理service
 */
public interface EnterpriseService {

    /**
     * 查询列表
     */
    Map<String, Object> getEnteroriseList(EnterprisePojo pojo);

    /**
     * 删除企业
     *
     * @param id
     * @return
     */
    Map<String, Object> deleteByEnteroriseId(Integer id);

    /**
     * 保存或编辑企业
     *
     * @param pojo
     * @return
     * */
    Map<String,Object> saveOrUpdateEnterorise(EnterprisePojo pojo);
}
