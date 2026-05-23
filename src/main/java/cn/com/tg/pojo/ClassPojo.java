package cn.com.tg.pojo;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.BaseRequest;
import lombok.Data;

/**
 * 部门pojo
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
public class ClassPojo {

    /**
     * 部门id
     * */
    //@NotNull(message = "{v.notnull}",groups = {})
    private Integer classId;
}
