package cn.com.tg.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.entity.BaseEntity;
import lombok.Data;

/**
 * 二维码表实体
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
@Table(name = "QRcode")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})
@Data
public class QRcode extends BaseEntity {

    /**
     * 二维码链接
     * */
    @Column(name = "link")
    private String link;

    /**
     * 企业id
     * */
    @Column(name = "departmentId")
    private Integer departmentId;

    /**
     * 是否展示
     * */
    @Column(name = "showFlag")
    private Boolean showFlag;

    /**
     * 创建人
     * */
    @Column(name = "createor")
    private String createor;

}
