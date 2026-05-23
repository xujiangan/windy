package cn.com.tg.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.entity.BaseEntity;
import lombok.Data;

/**
 * 诉求回复表实体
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
@Table(name = "question_reply")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})
@Data
public class QuestionReply extends BaseEntity {

    /**
     * 诉求id
     * */
    @Column(name = "complaintId")
    private Integer complaintId;

    /**
     * 回复人账号id(admin_user表）
     * */
    @Column(name = "replyUserId")
    private Integer replyUserId;

    /**
     * 回复人部门id
     * */
    @Column(name = "replyDepartmentId")
    private Integer replyDepartmentId;

    /**
     * 分配id
     * */
    @Column(name = "distributionId")
    private Integer distributionId;

    /**
     * 回复内容
     * */
    @Column(name = "replyContents")
    private String replyContents;


    /** 图片urls 多张,分割*/
    @Column(name = "imageUrls")
    private String imageUrls;

    /**文件urls 多张,分割*/
    @Column(name = "docUrls")
    private String docUrls;
}
