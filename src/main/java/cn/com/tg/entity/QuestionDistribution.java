package cn.com.tg.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.entity.BaseEntity;
import lombok.Data;

/**
 * 诉求分配表实体
 *
 * @ProjectName: []
 * @Package: [.]
 * @ClassName: []
 * @Description: [一句话描述该类的功能]
 * @Author: jose
 * @CreateDate: [ ]
 * @UpdateUser: []
 * @UpdateDate: [ ]
 * @UpdateRemark: [说明本次修改内容]
 * @Version: [v1.0]  *
 */
@Entity
@Table(name = "question_distribution")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})
@Data
public class QuestionDistribution extends BaseEntity {

    /**
     * 诉求id
     * */
    @Column(name = "complaintId")
    private Integer complaintId;

    /**
     * 部门id
     * */
    @Column(name = "departmentId")
    private Integer departmentId;

    /**
     * 第一次回复时间（处理时间，用该时间判断是否过期）
     * */
    @Column(name = "replyDate")
    private Date replyDate;

    /**
     *分配状态：0待处理 1已处理 2 已撤销 3已退回
     * */
    @Column(name = "status")
    private Integer status;

    /**
     * 退回原因
     * */
    @Column(name = "reaseon")
    private String reaseon;
}
