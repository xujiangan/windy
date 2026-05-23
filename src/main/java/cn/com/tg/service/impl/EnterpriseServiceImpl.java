package cn.com.tg.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.com.tg.entity.DepartmentEntity;
import cn.com.tg.entity.EnterpriseEntity;
import cn.com.tg.entity.UserEntity;
import cn.com.tg.exception.ApplicationException;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.pojo.EnterprisePojo;
import cn.com.tg.service.EnterpriseService;
import cn.com.tg.utils.DateUtil;
import cn.hutool.core.date.DateTime;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 企业管理Service实现类
 */
@Service("enterpriseService")
@Slf4j
public class EnterpriseServiceImpl extends ApiCloudServiceImpl implements EnterpriseService {

    /**
     * 查询企业列表
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getEnteroriseList(EnterprisePojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> list = new ArrayList<>();

        // 根据条件获取列表总数
        int totalCount = enterpriseRepository.getCount(pojo);
        resultData.put("totalCount", totalCount);
        if (totalCount > 0) {
            // 根据条件获取列表
            list = enterpriseRepository.getList(pojo);
        }
        resultData.put("list", list);
        return resultData;
    }

    /**
     * 删除企业
     *
     * @param id
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> deleteByEnteroriseId(Integer id) {
        Map<String, Object> resultData = new HashMap<>();
        UserEntity userByEntriId = userRepository.getUserByEntriId(id);
        if (null == userByEntriId) {
            resultData.put("errCode", (-30021));
            resultData.put("msg", "企业关联账户不存在，请检查!");
        } else {
            // 根据用户id删除用户信息 1009
            int result = userRepository.deleteByUserId(userByEntriId.getId());
            if (result <= 0) {
                resultData.put("errCode", (-10019));
                resultData.put("msg", "删除用户失败!");
            }
            // 根据用户id删除企业信息
            result = enterpriseRepository.deleteById(id);

            if (result <= 0) {
                resultData.put("errCode", (-30019));
                resultData.put("msg", "删除企业失败!");
            }
        }
        return resultData;
    }

    /**
     * 保存或编辑企业
     *
     * @param pojo
     * @return
     */
    @Override
    @Transactional
    public Map<String, Object> saveOrUpdateEnterorise(EnterprisePojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);

        // 1.插入企业信息表
        EnterpriseEntity entity = assembleEnterprise(pojo);
        entity = enterpriseRepository.saveOrUpdate(entity);
        if (entity == null) {
            resultData.put("errCode", (-30020));
            resultData.put("msg", "保存或编辑企业失败!");
        }

        // 企业id
        if (pojo.getEnterpriseId() != null && pojo.getEnterpriseId() > 0) {
            // 编辑企业场景
            // 根据企业id查询用户信息(不需要更新密码)
            UserEntity userByEntriId = userRepository.getUserByEntriId(pojo.getEnterpriseId());
            if (null == userByEntriId) {
                resultData.put("errCode", (-30021));
                resultData.put("msg", "企业关联账户不存在，请检查!");
            }

            // 根据userid和phone查询用户手机号是否为自己
            if (!userByEntriId.getUserName().equals(pojo.getPhone())) {
                // 查询手机号是否存在
                UserEntity userPhone = userRepository.getUserByPhone(pojo.getPhone());
                if (userPhone != null && userPhone.getPhone().equals(pojo.getPhone())) {
                    throw new ApplicationException(-10024, "手机号已被添加");
                }
            }

            // 手机号
            if (StringUtils.isNotEmpty(pojo.getPhone())) {
                userByEntriId.setPhone(pojo.getPhone());
            }
            // 企业账户就是手机号
            userByEntriId.setUserName(pojo.getPhone());
            userByEntriId.setUpdateTime(new DateTime());
            userByEntriId.setDeleted(0);
            userRepository.update(userByEntriId);
        } else {
            // 判断用户名称是否重复
            UserEntity userNameEntity = userRepository.getUserByName(pojo.getPhone());
            if (null != userNameEntity) {
                throw new ApplicationException(-10032, "用户名称已经注册，请核实");
            }
            // 判断用户手机是否重复
            UserEntity userPhoneEntity = userRepository.getUserByPhone(pojo.getPhone());
            if (userPhoneEntity != null && userPhoneEntity.getPhone().equals(pojo.getPhone())) {
                throw new ApplicationException(-10033, "手机号已被添加");
            }
            // 新增企业场景
            // 1.插入用户账户表
            UserEntity userEntity = new UserEntity();
            // 用户名称 = 企业法人名称
            userEntity.setAccountName(pojo.getUserName());
            if (pojo.getPassword() == null || "".equals(pojo.getPassword())) {
                // 密码
                userEntity.setPassword("123456");
            } else {
                userEntity.setPassword(pojo.getPassword());
            }

            // 手机号
            if (StringUtils.isNotEmpty(pojo.getPhone())) {
                userEntity.setPhone(pojo.getPhone());
            }
            // 企业账户就是手机号
            userEntity.setUserName(pojo.getPhone());
            // 普通权限
            userEntity.setRoleId(2);
            // 企业id
            userEntity.setEnterpriseId(entity.getId());
            // 企业用户
            userEntity.setUserType(2);
            userEntity.setDeleted(0);
            userEntity.setCreateTime(new DateTime());
            userEntity.setUpdateTime(new DateTime());
            userRepository.saveI(userEntity);
        }
        return resultData;
    }

    /**
     * 组装企业
     *
     * @param pojo
     * @return
     */
    private EnterpriseEntity assembleEnterprise(EnterprisePojo pojo) {
        EnterpriseEntity entity = new EnterpriseEntity();

        // 企业id
        if (pojo.getEnterpriseId() != null && pojo.getEnterpriseId() > 0) {
            entity.setId(pojo.getEnterpriseId());
        }

        entity.setEname(pojo.getEname());
        entity.setUserName(pojo.getUserName());
        entity.setContact(pojo.getPhone());
        entity.setCodeNum(pojo.getCodeNum());
        entity.setDeleted(0);
        entity.setCreateTime(DateUtil.getCurrDate());
        entity.setUpdateTime(DateUtil.getCurrDate());
        return entity;
    }
}
