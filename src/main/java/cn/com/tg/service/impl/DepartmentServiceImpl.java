package cn.com.tg.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.com.tg.entity.Complaint;
import cn.com.tg.entity.DepartmentEntity;
import cn.com.tg.exception.ApplicationException;
import cn.com.tg.pojo.ClassPojo;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.pojo.ExcelImportPojo;
import cn.com.tg.service.ComplaintService;
import cn.com.tg.service.DepartmentService;
import cn.com.tg.utils.DateUtil;
import cn.com.tg.utils.FileUtil;
import cn.hutool.core.collection.CollUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 用户业务逻辑实现类
 */
@Service("departmentService")
@Slf4j
public class DepartmentServiceImpl extends ApiCloudServiceImpl implements DepartmentService {

    private static final String XLS = "xls";
    private static final String XLSK = "xlsx";

    /**
     * 查询企业列表
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getDepartmentList(DepartmentPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> complaintList = new ArrayList<>();

        // 根据条件获取列表总数
        int totalCount = departmentRepository.getDepartmentCount(pojo);
        resultData.put("totalCount", totalCount);
        if (totalCount > 0) {
            // 根据条件获取列表
            complaintList = departmentRepository.getDepartmentList(pojo);
        }
        resultData.put("list", complaintList);
        return resultData;
    }

    /**
     * 查询企业名称集合
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getDepartmentNameList(DepartmentPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> departmentNameList = new ArrayList<>();
        // 根据条件获取列表
        departmentNameList = departmentRepository.getDepartmentNameList(pojo);
        if (CollUtil.isEmpty(departmentNameList)) {
            resultData.put("errCode", (-30001));
            resultData.put("msg", "企业信息不存在");
        }
        resultData.put("list", departmentNameList);
        //resultData.put("count", departmentNameList.size());
        return resultData;
    }

//    /**
//     * 查询企业名称集合
//     *
//     * @param pojo
//     * @return
//     */
//    @Transactional
//    @Override
//    public Map<String, Object> getStaticList(DepartmentPojo pojo) {
//        Map<String, Object> resultData = new HashMap<>(16);
//        List<Map<String, Object>> staticList = new ArrayList<>();
//
//        // 根据条件获取列表总数
//        int totalCount = departmentRepository.getStaticListCount(pojo);
//        resultData.put("totalCount", totalCount);
//        if (totalCount > 0) {
//            // 根据条件获取列表
//            staticList = departmentRepository.getStaticList(pojo);
//        }
//        resultData.put("list", staticList);
//        return resultData;
//    }

    /**
     * 查询部门名称集合
     *
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getClassNameList(ClassPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> classNameList = new ArrayList<>();
        // 根据条件获取列表
        classNameList = departmentRepository.getClassNameList(pojo);
        if (CollUtil.isEmpty(classNameList)) {
            resultData.put("errCode", (-30003));
            resultData.put("msg", "部门信息不存在");
        }
        resultData.put("list", classNameList);
        resultData.put("count", classNameList.size());
        return resultData;
    }

    /**
     * 删除部门
     *
     * @param id
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> deleteByDepartmentId(Integer id) {
        Map<String, Object> resultData = new HashMap<>();
        if (id <= 1) {
            resultData.put("errCode", (-30020));
            resultData.put("msg", "优化办部门不能被删除!");
            return resultData;
        }

        // 根据用户id删除企业信息
        int result = departmentRepository.deleteByDepartmentId(id);
        if (result <= 0) {
            resultData.put("errCode", (-30019));
            resultData.put("msg", "删除部门失败!");
        }
        return resultData;
    }

    /**
     * 保存或编辑部门
     *
     * @param pojo
     * @return
     */
    @Override
    @Transactional
    public Map<String, Object> saveOrUpdateDepartment(DepartmentPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        DepartmentEntity entity = assembleDepartment(pojo);
        entity = departmentRepository.saveOrUpdate(entity);
        if (entity == null) {
            resultData.put("errCode", (-30020));
            resultData.put("msg", "保存或编辑部门失败!");
        }
        return resultData;
    }

    /**
     * 组装部门
     *
     * @param pojo
     * @return
     */
    private DepartmentEntity assembleDepartment(DepartmentPojo pojo) {
        DepartmentEntity departmentEntity = new DepartmentEntity();

        List<Map<String, Object>> departmentNameList = departmentRepository.getDepartmentByName(pojo.getDepartmentName());

        // 部门id
        if (pojo.getDepartmentId() != null && pojo.getDepartmentId() != 0) {
            // 根据部门id查询部门
           for (Map<String, Object> stringObjectMap : departmentNameList) {
                if(!stringObjectMap.get("id").toString().equals(pojo.getDepartmentId() + "")){
                    // 判断当前名称是否重复
                    throw new ApplicationException(-200042, "输入的部门名称已经存在");
                }
            }
            departmentEntity.setId(pojo.getDepartmentId());
        } else {
            // 根据部门名称搜索
            if (null != departmentNameList && departmentNameList.size() > 0) {
                throw new ApplicationException(-200042, "输入的部门名称已经存在");
            }
        }

        departmentEntity.setName(pojo.getDepartmentName());
        departmentEntity.setType(1);
        departmentEntity.setDeleted(0);
        departmentEntity.setCreateTime(DateUtil.getCurrDate());
        departmentEntity.setUpdateTime(DateUtil.getCurrDate());
        return departmentEntity;
    }

//    /**
//     * 导入企业excel
//     *
//     * @param file
//     * @return
//     */
//    @Override
//    @Transactional
//    public Map<String, Object> importCompany(MultipartFile file) throws Exception {
//        Map<String, Object> resultData = new HashMap<>(16);
//        List<DepartmentEntity> excelImportPojoList = new ArrayList<>();
//
//        Workbook workbook = null;
//        String fileName = file.getOriginalFilename();
//        if (fileName.endsWith(XLS)) {
//            // 2003
//            try {
//                workbook = new HSSFWorkbook(file.getInputStream());
//            } catch (Exception e) {
//                log.error("HSSFWorkbook错误", e);
//            }
//
//        } else if (fileName.endsWith(XLSK)) {
//            try {
//                // 2007
//                workbook = new XSSFWorkbook(file.getInputStream());
//            } catch (Exception e) {
//                log.error("XSSFWorkbook", e);
//            }
//        } else {
//            throw new ApplicationException(-80001, "文件不是Excel文件");
//        }
//
//        // excel 表格
//        assert workbook != null;
//        Sheet sheet = workbook.getSheet("Sheet1");
//        // 指定行数。一共多少+
//        int rows = sheet.getLastRowNum();
//        if (rows == 0) {
//            throw new ApplicationException(-80002, "请填写行数");
//        }
//
//        for (int i = 1; i < rows + 1; i++) {
//            // 读取左上端单元格
//            Row row = sheet.getRow(i);
//            // 行不为空
//            if (row != null) {
//                // 读取cell
//                DepartmentEntity tblFixChange = new DepartmentEntity();
//                // 企业名称
//                String companyName = FileUtil.getCellValue(row.getCell(0));
//                tblFixChange.setName(companyName);
//
//                // 企业联系人
//                String userName = FileUtil.getCellValue(row.getCell(1));
//                tblFixChange.setExtra1(userName);
//
//                // 企业联系方式
//                String telphone = FileUtil.getCellValue(row.getCell(2));
//                tblFixChange.setTelphone(telphone);
//
//                // 企业地址
//                String address = FileUtil.getCellValue(row.getCell(3));
//                tblFixChange.setAddress(address);
//
//                tblFixChange.setCreateTime(DateUtil.getCurrDate());
//                tblFixChange.setUpdateTime(DateUtil.getCurrDate());
//                tblFixChange.setType(0);
//                tblFixChange.setDeleted(0);
//
//                //把实数据放入集合里
//                excelImportPojoList.add(tblFixChange);
//            }
//        }
//
//        try {
//            //批量添加 (执行sql语句批量增加)
//            departmentRepository.batchSave(excelImportPojoList);
//            resultData.put("status", 200);
//            resultData.put("data", "导入数据成功");
//        } catch (Exception e) {
//            log.error("企业数据导入失败", e);
//            resultData.put("status", -80003);
//            resultData.put("data", "导入数据异常");
//        }
//
//        return resultData;
//    }
}
