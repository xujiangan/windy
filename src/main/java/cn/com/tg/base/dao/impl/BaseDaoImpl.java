package cn.com.tg.base.dao.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;

/**
 * Dao实现类父类
 * @author xujiangan
 *
 */
public class BaseDaoImpl implements BaseDao {

    @PersistenceContext
    protected EntityManager entityManager;

    protected Session getCurrentSession() {
        return entityManager.unwrap(Session.class);
    }

    /**
     * 保存对象
     *
     * @param obj 所要保存的对象
     * @return 唯一主键
     */
    @Override
    public <T> Integer saveI(T obj) {
        return (Integer) this.getCurrentSession().save(obj);
    }

    /**
     * 修改对象
     *
     * @param obj 所要修改的对象
     */
    @Override
    public <T> void update(T obj) {
        this.getCurrentSession().update(obj);
    }

    /**
     * 保存或修改
     *
     * @param obj 所要修改的对象
     */
    @Override
    public <T> T saveOrUpdate(T obj) {
        this.getCurrentSession().saveOrUpdate(obj);
        return obj;
    }

    /**
     * 根据主键获取对象
     *
     * @param clazz 所要获取对象的类
     * @param id    主键
     * @return
     */
    @Override
    public <T> T getByIdI(Class<T> clazz, Integer id) {
        return (T) getCurrentSession().get(clazz, id);
    }

    /**
     * hql语句查询单个实体对象
     *
     * @param clazz 所要获取对象的类
     * @param hql 查询语句
     * @return 实体对象
     */
    protected <T> T get(Class<T> clazz, String hql) {
        return get(clazz, hql, null);
    }

    /**
     * hql语句带条件查询单个实体对象
     *
     * @param clazz 所要获取对象的类
     * @param hql    查询语句
     * @param params 条件参数
     * @return 实体对象
     */
    protected <T> T get(Class<T> clazz, String hql, Map<String, Object> params) {
        Query<T> query = getCurrentSession().createQuery(hql, clazz);
        if (params != null && !params.isEmpty()) {
            for (String key : params.keySet()) {
                query.setParameter(key, params.get(key));
            }
        }
        List<T> ls = query.getResultList();
        if (ls != null && ls.size() > 0) {
            return ls.get(0);
        }
        return null;
    }

    /**
     * 执行hql语句（可带事务）
     *
     * @param hql 查询语句
     * @param params 条件参数
     * @return
     */
    protected int executeHql(String hql, Map<String, Object> params) {
        Query<?> query = getCurrentSession().createQuery(hql);
        if (params != null && !params.isEmpty()) {
            for (String key : params.keySet()) {
                Object obj = params.get(key);
                if (obj instanceof Collection<?>) {
                    query.setParameterList(key, (Collection<?>) obj);
                } else if (obj instanceof Object[]) {
                    query.setParameterList(key, (Object[]) obj);
                } else {
                    query.setParameter(key, obj);
                }
            }
        }
        return query.executeUpdate();
    }

    /**
     * sql带条件查询Map结果集
     *
     * @param sql    查询语句
     * @param params 条件参数
     * @return
     */
    @SuppressWarnings({ "rawtypes", "deprecation", "unchecked" })
    protected List<Map<String, Object>> findMapBySql(String sql, Map<String, Object> params) {
        NativeQuery sqlQuery = this.getCurrentSession().createNativeQuery(sql);
        if (params != null && !params.isEmpty()) {
            for (String key : params.keySet()) {
                Object obj = params.get(key);
                if (obj instanceof Collection<?>)
                    sqlQuery.setParameterList(key, (Collection<?>) obj);
                else if (obj instanceof Object[])
                    sqlQuery.setParameterList(key, (Object[]) obj);
                else
                    sqlQuery.setParameter(key, obj);
            }
        }
        return sqlQuery.setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP).getResultList();
    }



    /**
     * sql带条件分页查询Map结果集
     *
     * @param sql    查询语句
     * @param params 条件参数
     * @param page   当前页
     * @param rows   行数
     * @return
     */
    @SuppressWarnings({ "rawtypes", "unchecked", "deprecation" })
    protected List<Map<String, Object>> findMapBySql(String sql, Map<String, Object> params, int page, int rows) {
        NativeQuery sqlQuery = this.getCurrentSession().createNativeQuery(sql);
        if (params != null && !params.isEmpty()) {
            for (String key : params.keySet()) {
                Object obj = params.get(key);
                if (obj instanceof Collection<?>)
                    sqlQuery.setParameterList(key, (Collection<?>) obj);
                else if (obj instanceof Object[])
                    sqlQuery.setParameterList(key, (Object[]) obj);
                else
                    sqlQuery.setParameter(key, obj);
            }
        }
        return sqlQuery.setFirstResult((page - 1) * rows).setMaxResults(rows)
                .setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP).getResultList();
    }

    /**
     * sql带条件查询记录数
     *
     * @param sql    查询语句
     * @param params 条件参数
     * @return
     */
    protected int countBySql(String sql, Map<String, Object> params) {
        return findMapBySql(sql, params).size();
    }

    /**
     * sql查询获取实体对象
     *
     * @param clazz 所要获取对象的类
     * @param sql   查询语句
     * @return
     */
    protected <T> T getBySql(Class<T> clazz, String sql) {
        return getBySql(clazz, sql, null);
    }

    /**
     * sql带条件查询获取实体对象
     *
     * @param clazz  所要获取对象的类
     * @param sql    查询语句
     * @param params 条件参数
     * @return
     */
    protected <T> T getBySql(Class<T> clazz, String sql, Map<String, Object> params) {
        NativeQuery<T> sqlQuery = getCurrentSession().createNativeQuery(sql, clazz);
        if (params != null && !params.isEmpty()) {
            for (String key : params.keySet()) {
                sqlQuery.setParameter(key, params.get(key));
            }
        }
        List<T> ls = sqlQuery.getResultList();
        if (ls != null && ls.size() > 0) {
            return ls.get(0);
        }
        return null;
    }

    /**
     * sql查询实体结果集
     *
     * @param clazz 所要获取对象的类
     * @param sql   查询语句
     * @return
     */
    protected <T> List<T> findBySql(Class<T> clazz, String sql) {
        return findBySql(clazz, sql, null);
    }

    /**
     * sql带条件查询实体结果集
     *
     * @param clazz  所要获取对象的类
     * @param sql    查询语句
     * @param params 条件参数
     * @return
     */
    protected <T> List<T> findBySql(Class<T> clazz, String sql, Map<String, Object> params) {
        NativeQuery<T> sqlQuery = getCurrentSession().createNativeQuery(sql, clazz);
        if (params != null && !params.isEmpty()) {
            for (String key : params.keySet()) {
                sqlQuery.setParameter(key, params.get(key));
            }
        }
        return sqlQuery.getResultList();
    }

    /**
     * sql分页查询结果集
     *
     * @param clazz 所要获取对象的类
     * @param sql   查询语句
     * @param page  当前页
     * @param rows  行数
     * @return
     */
    protected <T> List<T> findBySql(Class<T> clazz, String sql, int page, int rows) {
        return findBySql(clazz, sql, null, page, rows);
    }

    /**
     * sql分页查询结果集
     *
     * @param clazz  所要获取对象的类
     * @param sql    查询语句
     * @param params 条件参数
     * @param page   当前页
     * @param rows   行数
     * @return
     */
    protected <T> List<T> findBySql(Class<T> clazz, String sql, Map<String, Object> params, int page, int rows) {
        NativeQuery<T> sqlQuery = this.getCurrentSession().createNativeQuery(sql, clazz);
        if (params != null && !params.isEmpty()) {
            for (String key : params.keySet()) {
                sqlQuery.setParameter(key, params.get(key));
            }
        }
        return sqlQuery.setFirstResult((page - 1) * rows).setMaxResults(rows).getResultList();
    }

    /**
     * 执行sql语句（带事务）
     *
     * @param sql    执行语句
     * @param params 条件参数
     * @return
     */
    protected int executeSql(String sql, Map<String, Object> params) {
        NativeQuery<?> sqlQuery = this.getCurrentSession().createNativeQuery(sql);
        if (params != null && !params.isEmpty()) {
            for (String key : params.keySet()) {
                Object obj = params.get(key);
                if (obj instanceof Collection<?>) {
                    sqlQuery.setParameterList(key, (Collection<?>) obj);
                } else if (obj instanceof Object[]) {
                    sqlQuery.setParameterList(key, (Object[]) obj);
                } else {
                    sqlQuery.setParameter(key, obj);
                }
            }
        }
        return sqlQuery.executeUpdate();
    }

    /**
     * 删除对象
     *
     * @param obj 所要删除的对象
     */
    @Override
    public <T> void delete(T obj) {
        this.getCurrentSession().delete(obj);
    }

    /**
     * 批量保存
     *
     * @param entityList 所要批量保存的对象
     */
    @Override
    public <T> void batchSave(List<T> entityList) {
        Session session = getCurrentSession();
        for (int i = 0; i < entityList.size(); i++) {
            T entity = entityList.get(i);
            session.save(entity);
            if (i % 20 == 0) {
                session.flush();
                session.clear();
            }
        }
    }

    /**
     * 批量更新
     *
     * @param entityList 所要批量更新的对象
     */
    @Override
    public <T> void batchUpdate(List<T> entityList) {
        Session session = getCurrentSession();
        for (int i = 0; i < entityList.size(); i++) {
            T entity = entityList.get(i);
            session.update(entity);
            if (i % 20 == 0) {
                session.flush();
                session.clear();
            }
        }
    }

    /**
     * 批量删除
     *
     * @param entityList 所要批量删除的对象
     */
    @Override
    public <T> void batchDelete(List<T> entityList) {
        Session session = getCurrentSession();
        for (int i = 0; i < entityList.size(); i++) {
            T entity = entityList.get(i);
            session.delete(entity);
            if (i % 20 == 0) {
                session.flush();
                session.clear();
            }
        }
    }
}
