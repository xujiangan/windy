package cn.com.tg.base.dao.impl;

import java.util.List;
import java.util.Map;

/**
 * Dao接口父类
 * @author xujiangan
 *
 */
public interface BaseDao {

    /**
     * 保存对象
     *
     * @param obj 所要保存的对象
     * @return 唯一主键
     */
    <T> Integer saveI(T obj);

    /**
     * 修改对象
     *
     * @param obj 所要修改的对象
     */
    <T> void update(T obj);

    /**
     * 删除对象
     *
     * @param obj 所要删除的对象
     */
    <T> void delete(T obj);

    /**
     * 保存或修改
     *
     * @param obj 所要修改的对象
     * @return 保存或修改的对象
     */
    <T> T saveOrUpdate(T obj);

    /**
     * 根据主键获取对象
     *
     * @param clazz 所要获取对象的类
     * @param id    主键
     * @return
     */
    <T> T getByIdI(Class<T> clazz, Integer id);

    /**
     * 批量保存
     *
     * @param entityList 所要批量保存的对象
     */
    <T> void batchSave(List<T> entityList);

    /**
     * 批量更新
     *
     * @param entityList 所要批量更新的对象
     */
    <T> void batchUpdate(List<T> entityList);

    /**
     * 批量删除
     *
     * @param entityList 所要批量删除的对象
     */
    <T> void batchDelete(List<T> entityList);
}
