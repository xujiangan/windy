package cn.com.tg.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.com.tg.base.dao.impl.BaseDao;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.pojo.EnterprisePojo;
import org.apache.commons.lang3.StringUtils;

/**
 * 企业dao
 */
public interface EnterpriseRepository extends BaseDao {

    /**
     * 获取总条数
     *
     * @param pojo
     * @return
     * */
    int getCount(EnterprisePojo pojo);

    /**
     * 获取分页列表
     *
     * @param pojo
     * @return
     * */
    List<Map<String,Object>> getList(EnterprisePojo pojo);

    /**
     * 删除企业
     *
     * @param id
     * @return
     */
    int deleteById(Integer id);


    /**

     * @return
     */
     List<Map<String, Object>> getByPhone(String phone);
}
