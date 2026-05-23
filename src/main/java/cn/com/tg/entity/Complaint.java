package cn.com.tg.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.entity.BaseEntity;
import lombok.Data;

/**
 * 投诉表实体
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
@Table(name = "complaint")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})
@Data
public class Complaint extends BaseEntity {

    /**
     * 企业id
     * */
    @Column(name = "enterpriseId")
    private Integer enterpriseId;

    /**
     * 诉求类型 1问题咨询 2企业需求 3投诉举报 4意见建议
     * */
    @Column(name = "appealType")
    private Integer appealType;

    /**
     * 投诉内容
     * */
    @Column(name = "appealComments")
    private String appealComment;

    /**
     * 状态
     * */
    @Column(name = "appealStatus")
    private Integer appealStatus;

    /**
     * 是否保密  0否 1是
     * */
    @Column(name = "secrecy")
    private Boolean secrecy;

    /**
     * 满意度：0未提交满意度、1 满意、2 一般、 3 不满意
     * */
    @Column(name = "satisfaction")
    private Integer satisfaction;

    /**
     * 投诉等级 0未设置、1简单、2一般、3复杂
     * */
    @Column(name = "appealLevel")
    private Integer appealLevel;

    /**
     * 投诉补充说明
     * */
    @Column(name = "appealExpandComments")
    private String appealExpandComments;

    /**
     * 分配id
     * */
    @Column(name = "distributionId")
    private Integer distributionId;

    /**
     * 用户id
     * */
    @Column(name = "userId")
    private Integer userId;

    /**
     * 部门id  备用
     * */
    @Column(name = "departmentId")
    private Integer departmentId;

    /**
     * 图片urls
     * */
    @Column(name = "imageUrls")
    private String imageUrls;

    /**
     * 文件urls
     * */
    @Column(name = "docUrls")
    private String docUrls;
}
