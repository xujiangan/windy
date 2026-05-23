package cn.com.tg.service.impl;

import javax.annotation.Resource;

import cn.com.tg.repository.*;
import cn.com.tg.utils.DateUtil;


/**
 * 接口层Service父类
 *
 * @author xuja
 */
public class ApiCloudServiceImpl {

  /*  @Autowired
    protected HttpSession session;

    @Autowired
    protected HttpServletRequest request;

    @Autowired
    protected HttpServletResponse response;*/

    //#####################################################################
    //###########################   注入Dao类   ###########################
    @Resource(description = "账户管理Dao")
    protected UserRepository userRepository;

    @Resource(description = "投诉关联Dao")
    protected ComlaintRepository comlaintRepository;

    @Resource(description = "部门管理Dao")
    protected DepartmentRepository departmentRepository;

    @Resource(description = "企业管理Dao")
    protected EnterpriseRepository enterpriseRepository;

    @Resource(description = "企业管理Dao")
    protected SmsRepository smsRepository;
}
