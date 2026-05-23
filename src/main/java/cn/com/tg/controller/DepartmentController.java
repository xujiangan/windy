package cn.com.tg.controller;

import java.io.IOException;
import java.util.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.com.tg.base.ResponseResult;
import cn.com.tg.controller.base.ApiCloudController;
import cn.com.tg.pojo.ClassPojo;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.pojo.UserPojo;
import cn.com.tg.repository.DepartmentRepository;
import cn.com.tg.utils.ExcelUtil;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 部门控制器
 *

 */
@RestController
@RequestMapping(value = "/api/v1/department")
public class DepartmentController extends ApiCloudController {

    @Resource(description = "部门管理Dao")
    protected DepartmentRepository departmentRepository;

    /**
     * （POST-API）列表获取
     *
     * @param pojo   请求参数
     * @param result 参数验证结果
     * @return 返回JSON
     */
    @RequestMapping(value = "/query", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> query(
            @RequestBody DepartmentPojo pojo, BindingResult result
    ) {
        // 参数校验
        super.checkBindingResult(result);

        // 验证分页
        this.pageCheck(pojo.getPage(), pojo.getCount());

        // 调用服务
        Map<String, Object> resultData = departmentService.getDepartmentList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）列表获取
     *
     * @param pojo   请求参数
     * @param result 参数验证结果
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryNameList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryNameList(
            @RequestBody DepartmentPojo pojo, BindingResult result
    ) {
        // 参数校验
        //super.checkBindingResult(result);

        // 调用服务
        Map<String, Object> resultData = departmentService.getDepartmentNameList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）数据统计列表获取
     *
     * @param pojo   请求参数
     * @param result 参数验证结果
     * @return 返回JSON
     */
    @RequestMapping(value = "/staticList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryStaticList(
            @RequestBody DepartmentPojo pojo, BindingResult result
    ) {
        // 参数校验
        super.checkBindingResult(result);

        // 验证分页
        this.pageCheck(pojo.getPage(), pojo.getCount());

        // 调用服务
        //Map<String, Object> resultData = departmentService.getStaticList(pojo);

        // 返回结果
        return new ResponseResult<>();
    }

    /**
     * （POST-API）列表获取
     *
     * @return 返回JSON
     */
    @RequestMapping(value = "/queryClassNameList", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> queryClassNameList(
            @RequestBody ClassPojo pojo
    ) {
        // 参数校验
        //super.checkBindingResult(result);

        // 调用服务
        Map<String, Object> resultData = departmentService.getClassNameList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

//    /**
//     * （POST-API）企业导入
//     *
//     * @param file   请求参数
//     * @return 返回JSON
//     */
//    @RequestMapping(value = "/import", method = RequestMethod.POST)
//    public ResponseResult<Map<String, Object>> importExcel(@RequestParam("file") MultipartFile file) throws IOException,Exception {
//
//        // 调用服务
//        Map<String, Object> resultData = departmentService.importCompany(file);
//
//        // 返回结果
//        return new ResponseResult<>(resultData);
//    }

    /**
     * （POST-API）数据分析导出
     *
     * @param pojo   请求参数
     * @return 返回JSON
     */
    @Transactional
    @RequestMapping(value = "/export", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> exportExcel(@RequestBody DepartmentPojo pojo, BindingResult result, HttpServletRequest request, HttpServletResponse repsonse) throws IOException,Exception {

        Map<String,Object> resultData = new HashMap<>(16);
        //表头
        Map<String, String> headNameMap = new LinkedHashMap<String, String>();
        headNameMap.put("complaintId", "ID");
        headNameMap.put("departmentUserName", "企业名称");
        headNameMap.put("comments", "投诉内容");
        headNameMap.put("departmentPhone", "企业联系方式");

        // 查询投诉报表
      //  List<Map<String, Object>> staticList = departmentRepository.getStaticList(pojo);

//        //表格数据
//        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
//        if (staticList != null && staticList.size() > 0) {
//            for (Map<String,Object> entry : staticList) {
//                Map<String, Object> map = new HashMap<String, Object>(16);
//                map.put("complaintId", entry.get("complaintId"));
//                map.put("departmentUserName", entry.get("departmentUserName"));
//                map.put("comments", entry.get("comments"));
//                map.put("departmentPhone", entry.get("departmentPhone"));
//                list.add(map);
//            }
//        }

       // ExcelUtil.exportXlsx(repsonse, "投诉分析", headNameMap, list);

        resultData.put("200","投诉数据分析报表导出成功");

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）删除部门
     *
     * @param pojo   请求参数
     * @param result 参数验证结果
     * @return 返回JSON
     */
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> deleteDepartment(
            @RequestBody @Validated({DepartmentPojo.DeleteDepartment.class})  DepartmentPojo pojo, BindingResult result
    ) {
        // 参数校验
        super.checkBindingResult(result);

        // 调用服务
        Map<String, Object> resultData = departmentService.deleteByDepartmentId(pojo.getDepartmentId());

        // 返回结果
        return new ResponseResult<>(resultData);
    }


    /**
     * （POST-API）保存或编辑部门
     *
     * @param pojo   请求参数
     * @param result 参数验证结果
     * @return 返回JSON
     */
    @RequestMapping(value = "/saveOrUpdate", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> saveOrUpdateDepartment(
            @RequestBody @Validated({DepartmentPojo.AddDepartment.class,DepartmentPojo.UpdateDepartment.class})  DepartmentPojo pojo, BindingResult result
    ) {
        // 参数校验
        super.checkBindingResult(result);

        // 调用服务
        Map<String, Object> resultData = departmentService.saveOrUpdateDepartment(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }
}
