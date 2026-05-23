package cn.com.tg.pojo;

import java.io.Serializable;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.BaseRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 企业导入excel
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
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExcelImportPojo implements Serializable {

    private static final long serialVersionUID = 5709433199800617689L;

    /**
     * 企业名称
     * */
    private String companyName;

    /**
     * 联系人
     * */
    private String userName;

    /**
     * 联系电话
     * */
    private String telphone;

    /**
     * 联系地址
     * */
    private String address;
}
