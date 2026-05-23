package cn.com.tg.pojo;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 查询二维码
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
public class QuerQRcodePojo {

    /**
     * 部门id
     * */
    @NotNull(message = "{v.notnull}",groups = {QuerQRcodePojo.class})
    private Integer classId;

    public interface QuerQRCode{

    }
}
