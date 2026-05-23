package cn.com.tg.controller.base;

import javax.annotation.Resource;

import cn.com.tg.service.*;


/**
 * API接口Controller父类
 *
 * @author xuja
 */
public class ApiCloudController extends BaseController {


    //############################################################################
    //###########################   注入Service类      ###########################
    @Resource(name = "userService",description = "用户管理Service")
    protected UserService userService;

    @Resource(name = "complaintService",description = "投诉管理Service")
    protected ComplaintService complaintService;

    @Resource(name = "departmentService", description = "部门管理Service")
    protected DepartmentService departmentService;

    @Resource(name = "enterpriseService",description = "企业管理Service")
    protected EnterpriseService enterpriseService;

    @Resource(name = "uploadService",description = "上传文件Service")
    protected UploadService uploadService;

    @Resource(name = "testService",description = "测试")
    protected TestService testService;
}
