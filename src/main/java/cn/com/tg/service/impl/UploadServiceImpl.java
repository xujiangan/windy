package cn.com.tg.service.impl;

import cn.com.tg.entity.Complaint;
import cn.com.tg.entity.DepartmentEntity;
import cn.com.tg.entity.EnterpriseEntity;
import cn.com.tg.entity.UserEntity;
import cn.com.tg.exception.ApplicationException;
import cn.com.tg.service.UploadService;
import cn.com.tg.utils.ContentMethod;
import cn.com.tg.utils.DateUtil;
import cn.com.tg.utils.DateUtils;
import cn.hutool.core.date.DateTime;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("uploadService")
@Slf4j
public class UploadServiceImpl extends ApiCloudServiceImpl implements UploadService {

    @Transactional
    @Override
    public Map<String, Object> uploadEnterpriseFile( MultipartFile updateFile) {
        Map<String, Object> resultData = new HashMap<>(16);
//        File file = new File("C:\\Users\\lixingxing\\Desktop\\lixingxing\\work\\sheng\\sheng\\企业数据.xlsx");
//        if (!file.exists()) {
//            resultData.put("errCode", (-30019));
//            resultData.put("msg", "上传文件失败!，文件不存在");
//            return resultData;
//        }

        long t1 = new Date().getTime();
        try {
            excelEnterpriseFile(updateFile);
        } catch (Exception e) {
            e.printStackTrace();
            resultData.put("errCode", (-30019));
            resultData.put("msg", "上传文件失败!");
            return resultData;
        }
        long t2 = new Date().getTime();

        System.out.println((t2 - t1) / 1000 + "秒");

        resultData.put("errCode", (0));
        resultData.put("msg", "上传文件成功!");
        return resultData;


    }

    @Transactional
    @Override
    public Map<String, Object> uploadDepartmentFile( MultipartFile updateFile) {
        Map<String, Object> resultData = new HashMap<>(16);
//        File file = new File("C:\\Users\\lixingxing\\Desktop\\lixingxing\\work\\sheng\\sheng\\部门数据.xlsx");
//        if (!updateFile.exists()) {
//            resultData.put("errCode", (-30019));
//            resultData.put("msg", "上传文件失败!，文件不存在");
//            return resultData;
//        }

        long t1 = new Date().getTime();
        try {
            excelDepartFile(updateFile);
        } catch (Exception e) {
            e.printStackTrace();
            resultData.put("errCode", (-30019));
            resultData.put("msg", "上传文件失败!");
            return resultData;
        }
        long t2 = new Date().getTime();

        System.out.println((t2 - t1) / 1000 + "秒");

        resultData.put("errCode", (0));
        resultData.put("msg", "上传文件成功!");
        return resultData;


    }


    // Map<String, List<String>>
    public static void excel(File file) throws Exception {
        InputStream in = new FileInputStream(file);

        // 读取整个Excel
        XSSFWorkbook sheets = new XSSFWorkbook(in);
        // 获取第一个表单Sheet
        XSSFSheet sheetAt = sheets.getSheetAt(0);

        //默认第一行为标题行，i = 0
        XSSFRow titleRow = sheetAt.getRow(0);
        // 循环获取每一行数据
        for (int i = 1; i < sheetAt.getPhysicalNumberOfRows(); i++) {
            XSSFRow row = sheetAt.getRow(i);
            // 读取每一格内容
            StringBuilder sb = new StringBuilder();
            for (int index = 0; index < row.getPhysicalNumberOfCells(); index++) {
                XSSFCell titleCell = titleRow.getCell(index);
                XSSFCell cell = row.getCell(index);
                cell.setCellType(XSSFCell.CELL_TYPE_STRING);
                if (cell.getStringCellValue().equals("")) {
                    continue;
                }
                sb.append(cell);
                sb.append("\t");
            }
            System.out.println(i + "\t" + sb);
        }
//        return mapData;
    }

    // Map<String, List<String>>
    public void excelEnterpriseFile(MultipartFile file) throws Exception {
        InputStream in = file.getInputStream();//new FileInputStream(file);

        // 读取整个Excel
        XSSFWorkbook sheets = new XSSFWorkbook(in);
        // 获取第一个表单Sheet
        XSSFSheet sheetAt = sheets.getSheetAt(0);

        //默认第一行为标题行，i = 0
        XSSFRow titleRow = sheetAt.getRow(0);

        int addErrorNum = 0; // 错误数据
        StringBuilder stringBuilderError = new StringBuilder();
        int repeatNum = 0; // 重复数据
        StringBuilder stringBuilderRepeat = new StringBuilder();

        // 循环获取每一行数据
        for (int i = 1; i < sheetAt.getPhysicalNumberOfRows(); i++) {
            XSSFRow row = sheetAt.getRow(i);
            EnterpriseEntity enterpriseEntity = new EnterpriseEntity();

            boolean flag = true;
            // 读取每一格内容
            StringBuilder sb = new StringBuilder();
            for (int index = 0; index < row.getPhysicalNumberOfCells(); index++) {
                XSSFCell titleCell = titleRow.getCell(index);
                XSSFCell cell = row.getCell(index);
                cell.setCellType(XSSFCell.CELL_TYPE_STRING);
                if (cell.getStringCellValue().equals("")) {
                    continue;
                }
                sb.append(cell);
                sb.append("\t");

                if (index == 0) {
                    // 企业名
                    enterpriseEntity.setEname(cell.toString());
                } else if (index == 1) {
                    // 企业名
                    enterpriseEntity.setUserName(cell.toString());
                } else if (index == 2) {
                    // 手机号
                    if (cell.toString().equals("") || cell.toString().length() != 11) {
                        addErrorNum += 1;
                        flag = false;
                    }
                    enterpriseEntity.setContact(cell.toString());
                }
            }

            if (flag) {
                enterpriseEntity.setCreateTime(DateUtil.getCurrDate());
                enterpriseEntity.setUpdateTime(DateUtil.getCurrDate());


                List<Map<String, Object>> maps = enterpriseRepository.getByPhone(enterpriseEntity.getContact());
                if (maps.size() > 0) {
                    flag = false;
                    stringBuilderRepeat.append(sb);
                    stringBuilderRepeat.append("\n");
                    repeatNum += 1;
                } else {
                    int id = enterpriseRepository.saveI(enterpriseEntity);

                    // 判断用户手机是否重复
                    UserEntity userPhoneEntity = userRepository.getUserByPhone(enterpriseEntity.getContact());
                    if (userPhoneEntity != null) {
                        flag = false;
                        stringBuilderRepeat.append(sb);
                        stringBuilderRepeat.append("\n");
                        repeatNum += 1;
                    } else {
                        // 新增企业场景
                        // 1.插入用户账户表
                        UserEntity userEntity = new UserEntity();
                        // 用户名称 = 企业法人名称
                        userEntity.setAccountName(enterpriseEntity.getUserName());
                        // 密码
                        userEntity.setPassword("Yhb"+enterpriseEntity.getContact()+"...");
                        // 手机号
                        userEntity.setPhone(enterpriseEntity.getContact());
                        // 企业账户就是手机号
                        userEntity.setUserName(enterpriseEntity.getContact());
                        // 普通权限
                        userEntity.setRoleId(3);
                        // 企业id
                        userEntity.setEnterpriseId(id);
                        // 企业用户
                        userEntity.setUserType(2);
                        userEntity.setDeleted(0);
                        userEntity.setCreateTime(new DateTime());
                        userEntity.setUpdateTime(new DateTime());
                        userRepository.saveI(userEntity);
                    }

                }
            } else {
                stringBuilderError.append(sb);
                stringBuilderError.append("\n");
            }
        }

        System.out.println("失败" + addErrorNum + "：");
        System.out.println(stringBuilderError);
        System.out.println("重复" + repeatNum + "：");
        System.out.println(stringBuilderRepeat);
//        return mapData;
    }


    // Map<String, List<String>>
    public void excelDepartFile(MultipartFile file) throws Exception {
        InputStream in = file.getInputStream();//new FileInputStream(file);

        // 读取整个Excel
        XSSFWorkbook sheets = new XSSFWorkbook(in);
        // 获取第一个表单Sheet
        XSSFSheet sheetAt = sheets.getSheetAt(0);

        //默认第一行为标题行，i = 0
        XSSFRow titleRow = sheetAt.getRow(0);

        int addErrorNum = 0; // 错误数据
        StringBuilder stringBuilderError = new StringBuilder();
        int repeatNum = 0; // 重复数据
        StringBuilder stringBuilderRepeat = new StringBuilder();

        // 循环获取每一行数据
        for (int i = 1; i < sheetAt.getPhysicalNumberOfRows(); i++) {
            XSSFRow row = sheetAt.getRow(i);
            DepartmentEntity enterpriseEntity = new DepartmentEntity();
            UserEntity userEntity = new UserEntity();
            boolean flag = true;
            // 读取每一格内容
            StringBuilder sb = new StringBuilder();
            for (int index = 0; index < row.getPhysicalNumberOfCells(); index++) {
                XSSFCell titleCell = titleRow.getCell(index);
                XSSFCell cell = row.getCell(index);
                cell.setCellType(XSSFCell.CELL_TYPE_STRING);
                if (cell.getStringCellValue().equals("")) {
                    continue;
                }
                sb.append(cell);
                sb.append("\t");

                if (index == 0) {
                    // 部门名称
                    enterpriseEntity.setName(cell.toString());
                } else if (index == 1) {
                    userEntity.setAccountName(cell.toString());
                } else if (index == 2) {
                    userEntity.setPhone(cell.toString());
                    // 部门账户 == 手机号
                    userEntity.setUserName(cell.toString());
                }

            }

            if (flag) {

                // 判断用户手机是否重复
                UserEntity userPhoneEntity = userRepository.getUserByPhone(userEntity.getPhone());
                if (userPhoneEntity != null) {
                    flag = false;
                    stringBuilderRepeat.append(sb);
                    stringBuilderRepeat.append("\n");
                    repeatNum += 1;
                } else {
                    // 新增部门场景
                    // 1.插入用户账户表
                    enterpriseEntity.setType(1);
                    enterpriseEntity.setCreateTime(DateUtil.getCurrDate());
                    enterpriseEntity.setUpdateTime(DateUtil.getCurrDate());


                    int id = departmentRepository.saveI(enterpriseEntity);

                    // 密码
                    userEntity.setPassword("Yhb123456...");

                    // 部门权限
                    userEntity.setRoleId(2);
                    // 部门id
                    userEntity.setDepartmentId(id);
                    // 部门用户
                    userEntity.setUserType(1);
                    userEntity.setDeleted(0);
                    userEntity.setCreateTime(new DateTime());
                    userEntity.setUpdateTime(new DateTime());
                    userRepository.saveI(userEntity);
                }
            } else {
                stringBuilderError.append(sb);
                stringBuilderError.append("\n");
            }
        }

        System.out.println("失败" + addErrorNum +"：");
        System.out.println(stringBuilderError);
        System.out.println("重复" + repeatNum +"：");
        System.out.println(stringBuilderRepeat);

//        return mapData;
    }
}
