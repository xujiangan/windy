package cn.com.tg.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.entity.BaseEntity;
import lombok.Data;

/**
 * Simple to Introduction
 *
 * @ProjectName: []
 * @Package: [.]
 * @ClassName: []
 * @Description: [一句话描述该类的功能]
 * @Author: []
 * @CreateDate: [ ]
 * @UpdateUser: []
 * @UpdateDate: [ ]
 * @UpdateRemark: [说明本次修改内容]
 * @Version: [v1.0]  *
 */
@Entity
@Table(name = "sms")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})
@Data
public class SmsEntity extends BaseEntity {

    private Integer id;

    /**
     * 短信验证码 6位
     * */
    private String smsCode;

    /**
     * 发送场景 1 注册 2 登录
     * */
    private int sendType;

    /**
     * 手机号
     * */
    private String phone;
}
