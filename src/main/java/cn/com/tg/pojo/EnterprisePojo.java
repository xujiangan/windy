package cn.com.tg.pojo;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.BaseRequest;
import lombok.Data;

/**
 * 企业关联pojo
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
public class EnterprisePojo extends BaseRequest {

    /**
     * 企业id
     */

    private Integer enterpriseId;

    /**
     * 企业名称
     * */
    private String ename;

    /**
     * 法人名称
     * */
    private String userName;

    /**
     * 手机号
     * */
    private String phone;

    /**
     * 机构代码
     * */
    private String codeNum;


    private String password;
}
