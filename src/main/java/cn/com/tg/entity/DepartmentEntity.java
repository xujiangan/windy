package cn.com.tg.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.entity.BaseEntity;
import lombok.Data;

/**
 * 部门表实体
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
@Table(name = "department")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})
@Data
public class DepartmentEntity extends BaseEntity {

    /**
     * 部门名
     * */
    @Column(name = "name")
    private String name;

    /**
     * 企业类型
     * */
    @Column(name = "type")
    private Integer type;
}
