package cn.com.tg.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.com.tg.base.ResponseResult;
import cn.com.tg.controller.base.ApiCloudController;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.ComplaintStaticPojo;
import cn.com.tg.pojo.UserPojo;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * 投诉控制器
 *
 * @author Jose
 */
@RestController
@RequestMapping(value = "/api/v1/appeal")
public class ComplaintController extends ApiCloudController {

    /**
     * （POST-API）列表获取
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> query(@RequestBody ComplaintPojo pojo) {

        // 验证分页
        this.pageCheck(pojo.getPage(), pojo.getCount());

        // 调用服务
        Map<String, Object> resultData = complaintService.getComplaintList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）我的诉求列表获取
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryMyList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryMyList(@RequestBody ComplaintPojo pojo) {

        // 验证分页
        this.pageCheck(pojo.getPage(), pojo.getCount());

        // 调用服务
        Map<String, Object> resultData = complaintService.getMyComplaintList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）诉求详情
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryDetail", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryDetail(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.getComplaintDetail(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）诉求回复列表
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryReplyList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryReplyList(@RequestBody ComplaintPojo pojo) {

        // 验证分页
        this.pageCheck(pojo.getPage(), pojo.getCount());

        // 调用服务
        Map<String, Object> resultData = complaintService.getComplaintReplyList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）创建投诉
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/create", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> create(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.createComplaint(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）已退回分配列表
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryDistributionBackList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryDistributionBackList(@RequestBody ComplaintPojo pojo) {

        // 验证分页
        this.pageCheck(pojo.getPage(), pojo.getCount());

        // 调用服务
        Map<String, Object> resultData = complaintService.getBackDistributeList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）分配列表
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryDistributionList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> getDistributeList(@RequestBody ComplaintPojo pojo) {

        // 验证分页
        this.pageCheck(pojo.getPage(), pojo.getCount());

        // 调用服务
        Map<String, Object> resultData = complaintService.getDistributeList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）去分配
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/addDistribution", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> addDistribution(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.addDistribution(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）撤销分配
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/deleteDistribution", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> deleteDistribution(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.deleteDistribution(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）退回分配
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/backDistribution", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> backDistribution(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.backDistribution(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }


    /**
     * （POST-API）设置诉求等级
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/setAppealLevel", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> setAppealLevel(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.setAppealLevel(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）设置诉求满意度
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/setAppealsatisfaction", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> setAppealsatisfaction(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.setAppealsatisfaction(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）新增/编辑诉求回复
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/setAppealContent", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> setAppealContent(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.setAppealContent(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）删除诉求回复
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/deleteAppealContent", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> deleteAppealContent(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.deleteAppealContent(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）补充诉求内容
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/supplyAppealContent", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> supplyAppealContent(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.supplyAppealContent(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }


    /**
     * （POST-API）查询可分配部门名称集合
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryDepartmentList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryDepartmentList(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.getDepartmentNameList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）查询诉求反馈列表
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/getComplaintRecordList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> getComplaintRecordList(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.getComplaintRecordList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     *  投诉统计
     *
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryStaticCount", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryStaticCount(@RequestBody ComplaintPojo pojo) {
        // 调用服务
        Map<String, Object> resultData = complaintService.getComplaintStatic(pojo);

//        Map<String,Object> result = new HashMap<>(16);
//        result.put("list",resultData);

        // 返回结果
        return new ResponseResult<>(resultData);
    }


    /**
     *  单位完成统计
     *
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryDepartmentDoneCount", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryDepartmentDoneCount(@RequestBody ComplaintPojo pojo) {
        // 调用服务
        Map<String, Object> resultData = complaintService.queryDepartmentDoneCount(pojo);

//        Map<String,Object> result = new HashMap<>(16);
//        result.put("list",resultData);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     *  诉求交办统计
     *
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryAllDisDoneCount", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryAllDisDoneCount(@RequestBody ComplaintPojo pojo) {
        // 调用服务
        Map<String, Object> resultData = complaintService.queryAllDisDoneCount(pojo);

//        Map<String,Object> result = new HashMap<>(16);
//        result.put("list",resultData);

        // 返回结果
        return new ResponseResult<>(resultData);
    }


    /**
     * （POST-API）修改诉求内容
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/updateAppealContent", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> updateAppealContent(@RequestBody ComplaintPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = complaintService.updateAppealContent(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }


}
