package cn.com.tg.repository.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.com.tg.base.dao.impl.BaseDaoImpl;
import cn.com.tg.entity.EnterpriseEntity;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.pojo.EnterprisePojo;
import cn.com.tg.repository.EnterpriseRepository;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

/**
 * 企业管理dao实现类
 */
@Repository("enterpriseRepository")
public class EnterpriseRepositoryImpl extends BaseDaoImpl implements EnterpriseRepository {

    /**
     * 获取总条数
     *
     * @param pojo
     * @return
     */
    @Override
    public int getCount(EnterprisePojo pojo) {
        String sql = "select id AS count from enterprise where deleted = :deleted";
        Map<String, Object> params = new HashMap<>(16);
        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += " and ename like :keyword or contact like :keyword or userName like :keyword";
            params.put("keyword", "%" + pojo.getKeyword() + "%");
        }
        params.put("deleted", 0);
        return this.countBySql(sql, params);
    }

    /**
     * 获取列表
     *
     * @param pojo
     * @return
     */
    @Override
    public List<Map<String, Object>> getList(EnterprisePojo pojo) {
        String sql = "select * from enterprise where deleted = :deleted";
        Map<String, Object> param = new HashMap<>(16);
        // 企业名称/联系人/联系方式
        if (StringUtils.isNotEmpty(pojo.getKeyword())) {
            sql += " and ename like :keyword or contact like :keyword or userName like :keyword";
            param.put("keyword", "%" + pojo.getKeyword() + "%");
        }
        param.put("deleted", 0);
        sql += " order by createTime desc";
        return this.findMapBySql(sql, param, pojo.getPage(), pojo.getCount());
    }

    /**
     * 删除企业
     *
     * @param id
     * @return
     */
    @Override
    public int deleteById(Integer id) {
        //String hql = "DELETE FROM EnterpriseEntity WHERE id = :id";
        String hql ="UPDATE EnterpriseEntity SET deleted=1 where id = :id";
        Map<String, Object> params = new HashMap<>(16);
        params.put("id", id);
        return this.executeHql(hql, params);
    }

    @Override
    public List<Map<String, Object>> getByPhone(String phone) {

            Map<String, Object> param = new HashMap<>(16);
            String sql = "select id from enterprise where deleted = 0";
            // 企业名称/联系人/联系方式
            if (StringUtils.isNotEmpty(phone)) {
                sql += " and contact = :phone";
                param.put("phone", phone);
            }
            return this.findMapBySql(sql, param);
        }

}
