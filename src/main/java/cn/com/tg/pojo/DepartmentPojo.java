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
public class DepartmentPojo extends BaseRequest {

    /**
     * 部门id
     */
    //@NotNull(message = "{v.notnull}",groups = {DeleteDepartment.class,UpdateDepartment.class})
    private Integer departmentId;

    /**
     * 企业名称
     * */
    @NotNull(message = "{v.notnull}",groups = {AddDepartment.class,UpdateDepartment.class})
    @NotEmpty(message = "{v.notempty}",groups = {AddDepartment.class,UpdateDepartment.class})
    private String departmentName;



    /**
     * 删除企业
     * */
    public interface DeleteDepartment {

    }

    /**
     * 添加企业
     * */
    public interface AddDepartment{

    }

    /**
     * 编辑企业
     * */
    public interface UpdateDepartment{

    }

}
