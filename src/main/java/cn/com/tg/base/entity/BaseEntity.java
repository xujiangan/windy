package cn.com.tg.base.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.*;

import cn.hutool.core.date.DateTime;
import lombok.Data;

/**
 * DB共通Entity
 *
 * @author xuja
 */
@MappedSuperclass
@Data
public abstract class BaseEntity implements Serializable {

    private static final long serialVersionUID = -3700447065609070788L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * 标志位标记（是，允许）
     */
    @Transient
    public static final Integer FLAG_YES = 1;
    /**
     * 标志位标记（否，不允许）
     */
    @Transient
    public static final Integer FLAG_NO = 0;

    /**
     * 逻辑删除标记(0启用，1禁用)
     */
    @Column(name = "deleted")
    private Integer deleted = FLAG_NO;

    /**
     * 创建时间
     * */
    @Column(name = "createTime")
    private Date createTime;

    /**
     * 修改时间
     * */
    @Column(name = "updateTime")
    private Date updateTime;

    @Column(name = "extra1")
    private String extra1;


    @Column(name = "extra2")
    private String extra2;


    @Column(name = "extra3")
    private String extra3;
}
