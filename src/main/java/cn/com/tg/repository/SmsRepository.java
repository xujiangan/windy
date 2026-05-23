package cn.com.tg.repository;

import cn.com.tg.base.dao.impl.BaseDao;
import cn.com.tg.entity.SmsEntity;

/**
 * 用户账户数据访问类
 */
public interface SmsRepository extends BaseDao {

    /**
     * 获取最新短信验证码记录
     *
     * @param phone 手机号
     * @return 短信验证码
     */
    SmsEntity getSmsCode(String phone,int sendType);

}
