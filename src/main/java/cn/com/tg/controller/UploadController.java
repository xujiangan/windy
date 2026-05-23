package cn.com.tg.controller;

import cn.com.tg.base.ResponseResult;
import cn.com.tg.controller.base.ApiCloudController;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.utils.ExcelUtil;
import cn.com.tg.utils.OSSUtil;
import cn.hutool.core.date.DateTime;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * 文件上传控制器
 *
 * @author Jose
 */
@RestController
@RequestMapping(value = "/api/v1/file")
public class UploadController extends ApiCloudController {

    /**
     * 文件上传路径
     */
    @Value("${oss.filepath}")
    private String UPLOAD_DIR;

//    /**
//     * 单个文件上传
//     *
//     * @param updateFile 单个文件流（前端上传控件传）
//     * @return 上传结果
//     */
//    @PostMapping(value = "/multipartUpload")
//    public ResponseResult<Object> multipartUpload(@RequestParam("file") MultipartFile[] updateFile) {
//        Map<String, Object> resultData = new HashMap<>(16);
//        try {
//            List<String> uploadUrlList = OSSUtil.uploadArrayFile(updateFile);
//            resultData.put("uploadUrl", uploadUrlList);
//        } catch (Exception e) {
//            resultData.put("errCode", (-30019));
//            resultData.put("msg", "上传文件失败!");
//        }
//        return new ResponseResult<>(resultData);
//    }

    @PostMapping(value = "/multipartUpload")
    public ResponseResult<Object> multipartUpload(@RequestParam("file") MultipartFile[] updateFile) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<String> uploadUrlList = new ArrayList<>(16);
        try {
            for (MultipartFile file : updateFile) {
                if (!file.isEmpty()) {
                    // 获取原文件名
                    //String originalFilename = file.getOriginalFilename();
                    // 生成新文件名，规则：年月日+UUID+原文件名
                    String originalFilename = new DateTime().toString("yyyyMMdd")
                            + UUID.randomUUID().toString().replace("-", "")
                            + "_" + file.getOriginalFilename();

                    //File dest = new File("D:\\" + File.separator + originalFilename);
                    // 组装上传路径
                    File dest = new File(UPLOAD_DIR + originalFilename);
                    file.transferTo(dest);
                    uploadUrlList.add(dest.getAbsolutePath());
                }else{
                    resultData.put("errCode", -30019);
                    resultData.put("msg", "上传文件为空!");
                }
            }
            resultData.put("uploadUrl", uploadUrlList);
        } catch (IOException e) {
            resultData.put("errCode", -30019);
            resultData.put("msg", "上传文件失败!");
        }
        return new ResponseResult<>(resultData);
    }

//    /**
//     * 单个文件获取 （测试用）
//     *
//     * @return 测试结果
//     */
//    @PostMapping(value = "/getFileUrl")
//    public ResponseResult<Object> getFileUrl() {
//        Map<String, Object> resultData = new HashMap<>(16);
//        try {
//            String uploadUrl = OSSUtil.getFileUrl();
//            resultData.put("uploadUrl", uploadUrl);
//        } catch (Exception e) {
//            resultData.put("errCode", (-30019));
//            resultData.put("msg", "上传文件失败!");
//        }
//        return new ResponseResult<>(resultData);
//    }

//    public void checkExcelFile(MultipartFile multipartFile) throws Exception {
//        if (null == multipartFile || multipartFile.isEmpty()) {
//            throw new RuntimeException("失败");
//        }
//        if (!multipartFile.getOriginalFilename().endsWith(".xls") &&
//                !multipartFile.getOriginalFilename().endsWith(".xlsx")) {
//            throw new RuntimeException("不支持的文件格式");
//        }
//        if (multipartFile.getSize() > 20 * 1024 * 1024) {
//            throw new RuntimeException("超过20M");
//        }
//    }
//
}
