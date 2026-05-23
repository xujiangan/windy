package cn.com.tg.service;


import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface UploadService {


    /**
     * 解析企业excel
     */
    Map<String, Object> uploadEnterpriseFile( MultipartFile updateFile);



    /**
     * 解析部门excel
     */
    Map<String, Object> uploadDepartmentFile( MultipartFile updateFile);
}
