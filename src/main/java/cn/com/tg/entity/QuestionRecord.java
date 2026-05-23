package cn.com.tg.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.entity.BaseEntity;
import lombok.Data;

/**
 * 诉求记录表实体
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
@Table(name = "question_record")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})
@Data
public class QuestionRecord extends BaseEntity {

    /**
     * 诉求id
     * */
    @Column(name = "complaintId")
    private Integer complaintId;

    /**
     * 操作类型
     *
     * 0 提交、
     * 1 回复、
     * 2 补充诉求、
     * 3 删除回复、
     * 4 编辑回复、（也可以跟1合并）
     * 5 分配诉求、
     * 6 设置诉求级别、
     * 7 撤销分配、
     * 8 退回分配
     * 9  修改诉求内容
     * */
    @Column(name = "type")
    private Integer type;

    /**
     * 操作内容描述：
     * xxx于xxx时间提交了诉求  ；  xxx于xxx时间分配了诉求给A\B\C\D部门....
     * */
    @Column(name = "contents")
    private String contents;
}
