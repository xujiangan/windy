package cn.com.tg.base;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import cn.hutool.core.date.DateTime;
import lombok.Data;

@Data
public class BaseRequest {

    /**
     * 系统来源 1 网页 2 小程序 3 APP
     * */
    //@NotNull(message = "{v.notnull}",groups = {})
    private Integer formType;

    /**
     * 关键字
     */
    private String keyword;
    /**
     * 页码，默认为0
     */
    @Min(value = 1)
    private int page = 1;
    /**
     * 每页数量，默认20
     */
    private int count = 10;
    /**
     * 第几条开始
     */
    private int startAt;

    /**
     * 逻辑删除标记(0启用，1禁用)
     */
    private Integer deleted;

    /**
     * 创建时间
     * */
    private DateTime createTime;

    /**
     * 修改时间
     * */
    private DateTime updateTime;

    private String extra1;

    private String extra2;

    private String extra3;

    /**
     * mysql 分页查询 limit 用
     *
     * @return
     */
    public int getStartAt() {
        int page = this.getPage();
        int count = this.getCount();
        return (page - 1) * count;
    }

    public void setStartAt(int startAt) {
        this.startAt = startAt;
    }

}
