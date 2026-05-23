package cn.com.tg.repository.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.com.tg.base.dao.impl.BaseDaoImpl;
import cn.com.tg.entity.SmsEntity;
import cn.com.tg.entity.UserEntity;
import cn.com.tg.pojo.EnterprisePojo;
import cn.com.tg.repository.EnterpriseRepository;
import cn.com.tg.repository.SmsRepository;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

/**
 * 企业管理dao实现类
 */
@Repository("smsRepository")
public class SmsRepositoryImpl extends BaseDaoImpl implements SmsRepository {

    /**
     * 获取最新短信验证码记录
     *
     * @param phone 手机号
     * @return 短信验证码
     * */
    @Override
    public SmsEntity getSmsCode(String phone,int sendType) {
        Map<String, Object> sqlParams = new HashMap<>(16);
        String hql = "FROM SmsEntity WHERE phone = :phone AND sendType = :sendType AND deleted = :deleted ORDER BY createTime DESC";
        sqlParams.put("phone", phone);
        sqlParams.put("sendType",sendType);
        sqlParams.put("deleted", UserEntity.FLAG_NO);
        return this.get(SmsEntity.class, hql, sqlParams);
    }
}
