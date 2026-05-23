package cn.com.tg.pojo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.BaseRequest;
import cn.com.tg.base.entity.BaseEntity;
import cn.hutool.core.date.DateTime;
import lombok.Data;

/**
 * 诉求pojo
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
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ComplaintPojo extends BaseRequest {

    /**
     * 用户id
     */
    private Integer userId;

    /**
     * 诉求id
     */
    private Integer appealId;

    /**
     * 企业id
     */
    private Integer enterpriseId;

    /**
     * 部门id
     */
    private Integer departmentId;

    /**
     * 投诉类型 1 2 3 4
     */
    private Integer appealType;

    /**
     * 满意度
     */
    private Integer satisfaction;

    /**
     * 是否保密
     */
    private Boolean secrecy;

    /**
     * 诉求级别
     */
    private Integer appealLevel;

    /**
     * 投诉内容
     */
    private String appealComments;

    /**
     * 投诉状态
     */
    private Integer appealStatus;

    /**
     * 开始时间
     */
    private String startTime;

    /**
     * 结束时间
     */
    private String endTime;

    /**
     * 分配类型
     */
    private Integer distributionStatus;

    /**
     * 分配id
     */
    private Integer distributionId;

    /**
     * 部门id ,号拼接
     */
    private String departmentIds;

    /**
     * 退回原因
     */
    private String backReason;

    /**
     * 诉求回复id
     */
    private Integer contentId;

    /**
     * 诉求回复内容
     */
    private String content;

    /**
     * 投诉补充内容
     */
    private String supplyAppealComments;

    /**
     * 诉求分配时间
     * */
    private String replyDate;

    /** 图片urls 多张,分割*/
    private String imageUrls;

    /**文件urls 多张,分割*/
    private String docUrls;
}
