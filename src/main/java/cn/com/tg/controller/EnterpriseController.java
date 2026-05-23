package cn.com.tg.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.com.tg.base.ResponseResult;
import cn.com.tg.controller.base.ApiCloudController;
import cn.com.tg.pojo.ClassPojo;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.pojo.EnterprisePojo;
import cn.com.tg.repository.DepartmentRepository;
import cn.com.tg.repository.EnterpriseRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * 企业控制器
 *

 */
@RestController
@RequestMapping(value = "/api/v1/enterprise")
public class EnterpriseController extends ApiCloudController {

    @Resource(description = "企业管理Dao")
    protected EnterpriseRepository enterpriseRepository;

    /**
     * （POST-API）列表获取
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/query", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> query(
            @RequestBody EnterprisePojo pojo
    ) {

        // 验证分页
        this.pageCheck(pojo.getPage(), pojo.getCount());

        // 调用服务
        Map<String, Object> resultData = enterpriseService.getEnteroriseList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）删除企业
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> deleteDepartment(
            @RequestBody  EnterprisePojo pojo
    ) {
        // 调用服务
        Map<String, Object> resultData = enterpriseService.deleteByEnteroriseId(pojo.getEnterpriseId());

        // 返回结果
        return new ResponseResult<>(resultData);
    }


    /**
     * （POST-API）保存或编辑企业
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/saveOrUpdate", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> saveOrUpdateDepartment(
            @RequestBody EnterprisePojo pojo
    ) {
        // 调用服务
        Map<String, Object> resultData = enterpriseService.saveOrUpdateEnterorise(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }
}
