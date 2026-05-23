package cn.com.tg.service.impl;

import java.text.DecimalFormat;
import java.text.ParsePosition;
import java.util.*;

import cn.com.tg.utils.*;

import com.alibaba.fastjson.JSON;

import cn.com.tg.constant.ApiCloudConstant;
import cn.com.tg.constant.CodeConstant;
import cn.com.tg.entity.*;
import cn.com.tg.pojo.ComplaintPojo;
import cn.com.tg.pojo.ComplaintStaticPojo;
import cn.com.tg.pojo.DepartmentPojo;
import cn.com.tg.pojo.UserPojo;
import cn.com.tg.service.ComplaintService;
import cn.com.tg.service.UserService;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * 用户业务逻辑实现类
 */
@Service("complaintService")
@Slf4j
public class ComplaintServiceImpl extends ApiCloudServiceImpl implements ComplaintService {
    @Resource
    private TaskExecutor taskExecutor;

    /**
     * 查询投诉列表
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getComplaintList(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> complaintList = new ArrayList<>();

        DepartmentEntity departmentEntity = departmentRepository.getByIdI(DepartmentEntity.class, pojo.getDepartmentId());
        // 优化办查全部
        if (departmentEntity != null && departmentEntity.getType() == 0) {
            // 根据条件获取列表总数
            int totalCount = comlaintRepository.getComplaintCount(pojo);
            resultData.put("totalCount", totalCount);
            if (totalCount > 0) {
                // 根据条件获取列表
                complaintList = comlaintRepository.getComplaintList(pojo);
            }
        } else {
            // 非优化办查询所有分配0，1数据
            int totalCount = comlaintRepository.getComplaintCountTwo(pojo);
            resultData.put("totalCount", totalCount);
            if (totalCount > 0) {
                // 根据条件获取列表
                complaintList = comlaintRepository.getComplaintListTwo(pojo);

            }
        }
        resultData.put("list", complaintList);
        return resultData;
    }

    /**
     * 查询我的投诉列表
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getMyComplaintList(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> complaintList = new ArrayList<>();

        // 根据条件获取列表总数
        int totalCount = comlaintRepository.getMyComplaintCount(pojo);
        resultData.put("totalCount", totalCount);
        if (totalCount > 0) {
            // 根据条件获取列表
            complaintList = comlaintRepository.getMyComplaintList(pojo);
        }
        resultData.put("list", complaintList);
        return resultData;
    }

    /**
     * 诉求详情
     */
    @Transactional
    @Override
    public Map<String, Object> getComplaintDetail(ComplaintPojo pojo) {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> complaintList = new ArrayList<>();
        List<Map<String, Object>> complainAndDistributionList = new ArrayList<>();
        // 根据条件获取列表
        complaintList = comlaintRepository.getComplaintDetail(pojo);
        if (CollectionUtil.isNotEmpty(complaintList)) {
            result = complaintList.get(0);

            // 查询诉求分配列表
            String lastDoneTimeString = result.get("lastDoneTime").toString();
            // 一个诉求下有多条分配
            List<Map<String, Object>> distributeListTwo = comlaintRepository.getDistributeListTwo(pojo);
            if (null != distributeListTwo && distributeListTwo.size() > 0) {
                for (int i = 0; i < distributeListTwo.size(); i++) {
                    Map<String, Object> distributionMap = new HashMap<>(16);
                    //String lastDoneTimeString = complaintList.get(i).get("lastDoneTime").toString();
                    int status = Integer.parseInt(distributeListTwo.get(i).get("status").toString());
                    String replyDateString = "";
                    if (status == 2 || status == 3) {
                        // 已撤销或退回的分配记录不需要处理状态
                        replyDateString = "";
                    } else {
                        replyDateString = distributeListTwo.get(i).get("replyDate").toString();
                    }
                    int complaintId = Integer.parseInt(distributeListTwo.get(i).get("complaintId").toString());
                    int distributionId = Integer.parseInt(distributeListTwo.get(i).get("distributionId").toString());
                    long lastDoneTime = DateUtils.dateToLongTime(lastDoneTimeString);
                    long replyDate = DateUtils.dateToLongTime(replyDateString);

                    // 获取分配最终状态
                    int doneStatus = DateMothod.getDoneStatus(status, lastDoneTime, replyDate);
                    distributionMap.put("complaintId", complaintId);
                    distributionMap.put("distributionId", distributionId);
                    distributionMap.put("doneStatus", doneStatus);
                    complainAndDistributionList.add(distributionMap);
                }
            }
        }
        result.put("complainAndDistributionList", complainAndDistributionList);
        return result;
    }

    /**
     * 查询诉求回复列表
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getComplaintReplyList(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> complaintList = new ArrayList<>();

        // 根据条件获取列表总数
        int totalCount = comlaintRepository.getComplaintReplyCount(pojo);
        resultData.put("totalCount", totalCount);
        if (totalCount > 0) {
            // 根据条件获取列表
            complaintList = comlaintRepository.getComplaintReplyList(pojo);
        }
        resultData.put("list", complaintList);
        return resultData;
    }

    /**
     * 创建投诉
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> createComplaint(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        int result = comlaintRepository.saveI(assembleComplaintPojo(pojo));

        // 记录诉求操作
        EnterpriseEntity enterpriseEntity = enterpriseRepository.getByIdI(EnterpriseEntity.class, pojo.getEnterpriseId());
        if (null != enterpriseEntity) {
            String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.ADD, enterpriseEntity.getEname(), DateUtils.getTime());
            saveQuestionRecord(0, contents, result);
        }

        if (result <= 0) {
            resultData.put("errCode", (-10019));
            resultData.put("msg", "提交投诉失败!");
        }

        resultData.put("id", result);
        return resultData;
    }

    /**
     * 查询已退回分配列表
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getBackDistributeList(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> complaintList = new ArrayList<>();
        // 根据条件获取列表
        complaintList = comlaintRepository.getBackDistributeList(pojo);
        resultData.put("list", complaintList);
        return resultData;
    }

    /**
     * 查询分配列表
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getDistributeList(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> complaintList = new ArrayList<>();
        // 根据条件获取列表
        complaintList = comlaintRepository.getDistributeList(pojo);

        List<Map<String, Object>> complaintListNew = new ArrayList<>();
        if (null != complaintList && complaintList.size() > 0) {

            Complaint complaint = comlaintRepository.getByIdI(Complaint.class, pojo.getAppealId());

            for (int i = 0; i < complaintList.size(); i++) {

                // by lixingxing
                if (pojo.getDistributionId() != null && pojo.getDistributionId() > 0) {
                    if (pojo.getDistributionId() != complaintList.get(i).get("distributionId")) {
                        continue;
                    }
                }
                String lastDoneTimeString = "";
                if (complaintList.get(i).get("lastDoneTime") == null) {
                    Map<String, Object> stringObjectMap = complaintList.get(i);
                    // 处理脏数据
                    String distributionTime = stringObjectMap.get("distributionTime").toString();
                    int id = Integer.parseInt(stringObjectMap.get("distributionId").toString());
                    if (null == complaint.getAppealLevel() || 0 == complaint.getAppealLevel()) {
                        //
                        lastDoneTimeString = "";
                    } else if (complaint.getAppealLevel() == 1) {
                        // 当前分配时间+3  简单
                        lastDoneTimeString = DateUtil.getExtensionTime(distributionTime, 3);
                    } else if (complaint.getAppealLevel() == 2) {
                        // 当前分配时间+5 一般
                        lastDoneTimeString = DateUtil.getExtensionTime(distributionTime, 5);
                    } else if (complaint.getAppealLevel() == 3) {
                        // 当前分配时间+10 复杂
                        lastDoneTimeString = DateUtil.getExtensionTime(distributionTime, 10);
                    }
                    stringObjectMap.put("lastDoneTime", lastDoneTimeString);

                    QuestionDistribution questionDistribution = comlaintRepository.getByIdI(QuestionDistribution.class, id);
                    if (questionDistribution != null) {
                        questionDistribution.setExtra1(lastDoneTimeString);
                        comlaintRepository.update(questionDistribution);
                    }
                } else {
                    lastDoneTimeString = complaintList.get(i).get("lastDoneTime") == null ? "" : complaintList.get(i).get("lastDoneTime").toString();
                }
                String replyDateString = complaintList.get(i).get("replyDate") == null ? "" : complaintList.get(i).get("replyDate").toString();
                int status = Integer.parseInt(complaintList.get(i).get("status").toString());

                long lastDoneTime = DateUtils.dateToLongTime(lastDoneTimeString);
                long replyDate = DateUtils.dateToLongTime(replyDateString);

                // 获取分配最终状态
                int doneStatus = DateMothod.getDoneStatus(status, lastDoneTime, replyDate);
                complaintList.get(i).put("doneStatus", doneStatus);

                complaintListNew.add(complaintList.get(i));
            }
        }

        resultData.put("list", complaintListNew);
        return resultData;
    }

    /**
     * 新增去分配  （一条诉求分配给多个部门）
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> addDistribution(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        try {
            List<String> departmentIdList = new ArrayList<>();
            // 获取部门ids
            String departmentIds = pojo.getDepartmentIds();
            if (StringUtils.isNotEmpty(departmentIds)) {
                // 按照,号分割
                departmentIdList = Arrays.asList(departmentIds.split(","));
                for (int i = 0; i < departmentIdList.size(); i++) {
                    // 判断部门是否有分配记录
                    List<Map<String, Object>> distributeDetail = comlaintRepository.getDepartmentHasDis(pojo.getAppealId(), Integer.parseInt(departmentIdList.get(i)));
                    if (!distributeDetail.isEmpty()) {
                        resultData.put("errCode", (-10030));
                        resultData.put("msg", "选择的部门已存在分配，请核实!");
                        return resultData;
                    }
                }
            }

            String lastDoneTime = DateUtils.getTime();

            // 获取诉求内容
            Complaint complaint = comlaintRepository.getByIdI(Complaint.class, pojo.getAppealId());
            if (null != complaint) {
                if (null == complaint.getAppealLevel() || 0 == complaint.getAppealLevel()) {
                    resultData.put("errCode", (-10035));
                    resultData.put("msg", "需要分配的诉求没有设置申诉等级，不能进行分配，请检查!");
                    return resultData;
                }

                // 根据不同申诉等级判断最终完成日期
                if (complaint.getAppealLevel() == 1) {
                    // 当前分配时间+3  简单
                    lastDoneTime = DateUtil.getExtensionTime(lastDoneTime, 3);
                } else if (complaint.getAppealLevel() == 2) {
                    // 当前分配时间+5 一般
                    lastDoneTime = DateUtil.getExtensionTime(lastDoneTime, 5);
                } else if (complaint.getAppealLevel() == 3) {
                    // 当前分配时间+10 复杂
                    lastDoneTime = DateUtil.getExtensionTime(lastDoneTime, 10);
                }
                // 更新最终完成时间 可能会有并发问题
//                complaint.setExtra1(lastDoneTime);
                complaint.setUpdateTime(new DateTime());
                comlaintRepository.update(complaint);
            }
            pojo.setReplyDate(lastDoneTime);
            comlaintRepository.batchSave(assembleDistributionPojo(pojo));

            EnterpriseEntity enterpriseEntity = enterpriseRepository.getByIdI(EnterpriseEntity.class, complaint.getEnterpriseId());


            DepartmentEntity departmentEntity = departmentRepository.getByIdI(DepartmentEntity.class, pojo.getDepartmentId());
            UserEntity userEntity = userRepository.getByIdI(UserEntity.class, pojo.getUserId());
            List<String> departmentNameList = new ArrayList<>();
            if (StringUtils.isNotEmpty(departmentIds)) {
                // 按照,号分割
                departmentIdList = Arrays.asList(departmentIds.split(","));
                for (int i = 0; i < departmentIdList.size(); i++) {
                    DepartmentEntity departmentEntitys = departmentRepository.getByIdI(DepartmentEntity.class, Integer.parseInt(departmentIdList.get(i)));
                    departmentNameList.add(departmentEntitys.getName());
                    if (enterpriseEntity != null) {
                        final String ids = departmentIdList.get(i);
                        final String enterName = enterpriseEntity.getEname();
                        sendMsg(ids, enterName);
                    }
                }
            }
            if (null != departmentEntity && null != userEntity) {
                String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.DISTRIBUTION, departmentEntity.getName()
                        , userEntity.getAccountName(), DateUtils.getTime(), StringUtils.join(departmentNameList, ","));
                saveQuestionRecord(5, contents, pojo.getAppealId());
            }
        } catch (Exception ex) {
            resultData.put("errCode", (-10019));
            resultData.put("msg", "新增分配失败!");
        }
        return resultData;
    }

    @Async
    void sendMsg(String id, String enterName) {
        try {
            // 发送短信提醒
            List<Map<String, Object>> listUser = userRepository.getUserListByDepartmentId(id);
            if (!listUser.isEmpty()) {
                String phone = listUser.get(0).get("userPhone").toString();
                SmsUtil.sendMessageDistribution(phone, enterName);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 撤销分配
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> deleteDistribution(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        // 根据分配id查询需要撤销的分配记录
        QuestionDistribution questionDistribution = comlaintRepository.getByIdI(QuestionDistribution.class, pojo.getDistributionId());
        if (1 == questionDistribution.getStatus()) {
            resultData.put("errCode", (-60019));
            resultData.put("msg", "已处理的分配记录无法撤销!");
            // by lixingxing
            return resultData;
        }

        // 已撤销
        questionDistribution.setStatus(2);
        questionDistribution.setUpdateTime(new DateTime());
        comlaintRepository.update(questionDistribution);

        DepartmentEntity departmentEntity = departmentRepository.getByIdI(DepartmentEntity.class, pojo.getDepartmentId());
        UserEntity userEntity = userRepository.getByIdI(UserEntity.class, pojo.getUserId());
        if (null != departmentEntity && null != userEntity) {
            String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.CANCEL_DIS, departmentEntity.getName()
                    , userEntity.getAccountName(), DateUtils.getTime());
            saveQuestionRecord(7, contents, questionDistribution.getComplaintId());
        }
        return resultData;
    }

    /**
     * 退回分配
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> backDistribution(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        // 根据分配id查询需要撤销的分配记录
        QuestionDistribution questionDistribution = comlaintRepository.getByIdI(QuestionDistribution.class, pojo.getDistributionId());
        if (1 == questionDistribution.getStatus()) {
            resultData.put("errCode", (-60019));
            resultData.put("msg", "已处理的分配记录无法退回!");
        }

        // 已退回
        questionDistribution.setStatus(3);
        // 退回原因
        if (StringUtils.isNotEmpty(pojo.getBackReason())) {
            questionDistribution.setReaseon(pojo.getBackReason());
        }
        questionDistribution.setUpdateTime(new DateTime());
        comlaintRepository.update(questionDistribution);

        DepartmentEntity departmentEntity = departmentRepository.getByIdI(DepartmentEntity.class, pojo.getDepartmentId());
        UserEntity userEntity = userRepository.getByIdI(UserEntity.class, pojo.getUserId());
        if (null != departmentEntity && null != userEntity) {
            String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.BACK_DIS, departmentEntity.getName()
                    , userEntity.getAccountName(), DateUtils.getTime(), pojo.getBackReason());
            saveQuestionRecord(8, contents, questionDistribution.getComplaintId());
        }
        return resultData;
    }

    /**
     * 设置诉求级别
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> setAppealLevel(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        String lastDoneTime = "";
        // 根据诉求id和部门id查询是否有分配记录 有则更新最晚完成时间  没有则不更新
        List<Map<String, Object>> distributeListTwo = comlaintRepository.getDistributeListTwo(pojo);
        // 根据诉求id获取诉求
        Complaint complaint = comlaintRepository.getByIdI(Complaint.class, pojo.getAppealId());
        if (null != distributeListTwo && distributeListTwo.size() > 0) {
            for (Map<String, Object> stringObjectMap : distributeListTwo) {
                String distributionTime = stringObjectMap.get("distributionTime").toString();
                int id = Integer.parseInt(stringObjectMap.get("distributionId").toString());
                if (null == pojo.getAppealLevel() || 0 == pojo.getAppealLevel()) {
                    //
                    lastDoneTime = "";
                } else if (pojo.getAppealLevel() == 1) {
                    // 当前分配时间+3  简单
                    lastDoneTime = DateUtil.getExtensionTime(distributionTime, 3);
                } else if (pojo.getAppealLevel() == 2) {
                    // 当前分配时间+5 一般
                    lastDoneTime = DateUtil.getExtensionTime(distributionTime, 5);
                } else if (pojo.getAppealLevel() == 3) {
                    // 当前分配时间+10 复杂
                    lastDoneTime = DateUtil.getExtensionTime(distributionTime, 10);
                }

                QuestionDistribution questionDistribution = comlaintRepository.getByIdI(QuestionDistribution.class, id);
                if (questionDistribution != null) {
                    questionDistribution.setExtra1(lastDoneTime);
                    comlaintRepository.update(questionDistribution);
                }
            }

        }


        // 诉求等级  规则TODO
        complaint.setAppealLevel(pojo.getAppealLevel());
        //complaint.setExtra1(lastDoneTime);
        complaint.setUpdateTime(DateUtil.getCurrDate());
        complaint.setDeleted(0);
        comlaintRepository.update(complaint);

        DepartmentEntity departmentEntity = departmentRepository.getByIdI(DepartmentEntity.class, pojo.getDepartmentId());
        UserEntity userEntity = userRepository.getByIdI(UserEntity.class, pojo.getUserId());
        if (null != departmentEntity && null != userEntity) {
            String appealLevelString = "";
            if (pojo.getAppealLevel() == 0) {
                appealLevelString = "未设置";
            } else if (pojo.getAppealLevel() == 1) {
                appealLevelString = "简单";
            } else if (pojo.getAppealLevel() == 2) {
                appealLevelString = "一般";
            } else if (pojo.getAppealLevel() == 3) {
                appealLevelString = "复杂";
            }
            String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.SET_LEVEL, departmentEntity.getName()
                    , userEntity.getAccountName(), DateUtils.getTime(), appealLevelString);
            saveQuestionRecord(6, contents, pojo.getAppealId());
        }
        return resultData;
    }

    /**
     * 设置诉求满意度
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> setAppealsatisfaction(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        // 根据诉求id获取诉求
        Complaint complaint = comlaintRepository.getByIdI(Complaint.class, pojo.getAppealId());
        // 诉求满意度
        complaint.setSatisfaction(pojo.getSatisfaction());
        complaint.setUpdateTime(DateUtil.getCurrDate());
        complaint.setDeleted(0);
        comlaintRepository.update(complaint);
        return resultData;
    }

    /**
     * 删除诉求回复
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> deleteAppealContent(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        // 根据诉求回复id获取诉求回复
        QuestionReply questionReply = comlaintRepository.getByIdI(QuestionReply.class, pojo.getContentId());
        questionReply.setUpdateTime(DateUtil.getCurrDate());
        // 诉求回复 假删除
        questionReply.setDeleted(1);
        comlaintRepository.update(questionReply);

        DepartmentEntity departmentEntity = departmentRepository.getByIdI(DepartmentEntity.class, pojo.getDepartmentId());
        UserEntity userEntity = userRepository.getByIdI(UserEntity.class, pojo.getUserId());
        if (null != departmentEntity && null != userEntity) {
            // by lixingxing
            String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.DELETE_REVIEW, departmentEntity.getName()
                    , userEntity.getAccountName(), DateUtils.getTime(), questionReply.getReplyContents());
            saveQuestionRecord(3, contents, questionReply.getComplaintId());
        }
        return resultData;
    }

    /**
     * 新增或编辑诉求回复
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> setAppealContent(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        // 新增的时候 发送短信  查询诉求还在不在
        Complaint complaint = comlaintRepository.getByIdI(Complaint.class, pojo.getAppealId());

        DepartmentEntity departmentEntity = departmentRepository.getByIdI(DepartmentEntity.class, pojo.getDepartmentId());
        QuestionDistribution distribution = null;
        if (departmentEntity.getType() == 1) {
            // 获取当前需要回复的分配记录
            distribution = comlaintRepository.getByIdI(QuestionDistribution.class, pojo.getDistributionId());
            if (null == distribution) {
                resultData.put("errCode", (-80019));
                resultData.put("msg", "分配记录不存在!");
                return resultData;
            }

            if (distribution.getStatus() == 2 || distribution.getStatus() == 3) {
                resultData.put("errCode", (-80019));
                resultData.put("msg", "已撤销或退回的分配不能回复!");
                return resultData;
            }
        }

        // 根据诉求回复id获取诉求回复
        QuestionReply questionReply = comlaintRepository.getByIdI(QuestionReply.class, pojo.getContentId());
        if (null == questionReply) {
            QuestionReply addQuestionReply = new QuestionReply();
            // 新增
            // 诉求id 1
            addQuestionReply.setComplaintId(pojo.getAppealId());
            // 回复人id 1
            addQuestionReply.setReplyUserId(pojo.getUserId());
            // 部门id
            addQuestionReply.setReplyDepartmentId(pojo.getDepartmentId());
            // 回复内容
            addQuestionReply.setReplyContents(pojo.getContent());
            // 诉求分配id 1
            addQuestionReply.setDistributionId(pojo.getDistributionId());
            addQuestionReply.setCreateTime(DateUtil.getCurrDate());
            addQuestionReply.setUpdateTime(DateUtil.getCurrDate());
            if (StringUtils.isNotEmpty(pojo.getImageUrls())) {
                addQuestionReply.setImageUrls(pojo.getImageUrls());
            }
            if (StringUtils.isNotEmpty(pojo.getDocUrls())) {
                addQuestionReply.setDocUrls(pojo.getDocUrls());
            }
            // 诉求回复 假删除
            addQuestionReply.setDeleted(0);
            comlaintRepository.saveI(addQuestionReply);

            // 更新分配状态为已处理
            if (departmentEntity.getType() > 0 && pojo.getDistributionId() > 0 && distribution != null) {
                // 非优化办
                if (null != distribution) {
                    // 判断是否已经处理过这个分配
                    if (distribution.getStatus() == 0) {
                        // 已处理
                        distribution.setStatus(1);
                        distribution.setReplyDate(new DateTime());
                    }
                    distribution.setUpdateTime(new DateTime());
                    comlaintRepository.update(distribution);
                }

                // 处理过后，设置这个诉求默认为满意
                if (complaint.getSatisfaction() == null || complaint.getSatisfaction() == 0) {
                    complaint.setSatisfaction(1);
                    comlaintRepository.update(complaint);
                }

            }

//            DepartmentEntity departmentEntity = departmentRepository.getByIdI(DepartmentEntity.class, pojo.getDepartmentId());
            UserEntity userEntity = userRepository.getByIdI(UserEntity.class, pojo.getUserId());
            if (null != departmentEntity && null != userEntity) {
                String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.REVIEW, departmentEntity.getName()
                        , userEntity.getAccountName(), DateUtils.getTime(), pojo.getContent());
                saveQuestionRecord(1, contents, pojo.getAppealId());
            }


            if (complaint != null) {
                // 查询企业信息
                EnterpriseEntity enterpriseEntity = enterpriseRepository.getByIdI(EnterpriseEntity.class, complaint.getEnterpriseId());

                if (enterpriseEntity != null) {
                    try {
                        SmsUtil.sendMessageQuestion(enterpriseEntity.getContact(), departmentEntity.getName());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }

            }
        } else {
            // 编辑
            // 回复人id 1
            questionReply.setReplyUserId(pojo.getUserId());
            // 部门id
            questionReply.setReplyDepartmentId(pojo.getDepartmentId());
            // 回复内容
            questionReply.setReplyContents(pojo.getContent());
            questionReply.setCreateTime(questionReply.getCreateTime());
            questionReply.setUpdateTime(DateUtil.getCurrDate());
            // 诉求分配id 1
            questionReply.setDistributionId(pojo.getDistributionId());
            questionReply.setImageUrls(pojo.getImageUrls());
            questionReply.setDocUrls(pojo.getDocUrls());

            // 诉求回复 假删除
            questionReply.setDeleted(0);
            comlaintRepository.update(questionReply);

            // 非优化办
            if (null != distribution) {
                // 已处理
                distribution.setUpdateTime(new DateTime());
                comlaintRepository.update(distribution);
            }

//            DepartmentEntity departmentEntity = departmentRepository.getByIdI(DepartmentEntity.class, pojo.getDepartmentId());
            UserEntity userEntity = userRepository.getByIdI(UserEntity.class, pojo.getUserId());
            if (null != departmentEntity && null != userEntity) {
                String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.EDIT_REVIEW, departmentEntity.getName()
                        , userEntity.getAccountName(), DateUtils.getTime(), pojo.getContent());
                saveQuestionRecord(4, contents, pojo.getAppealId());
            }
        }


        return resultData;
    }

    /**
     * 组装投诉对象
     *
     * @param pojo
     * @return
     */
    private Complaint assembleComplaintPojo(ComplaintPojo pojo) {
        Complaint entity = new Complaint();
        // 企业id
        entity.setEnterpriseId(pojo.getEnterpriseId());
        // 投诉类型
        entity.setAppealType(pojo.getAppealType());
        // 投诉内容
        entity.setAppealComment(pojo.getAppealComments());
        // 提交
        entity.setAppealStatus(CodeConstant.COMPLAINT_STATUS_NEW);
        // 是否保密
        entity.setSecrecy(pojo.getSecrecy());
        entity.setCreateTime(DateUtil.getCurrDate());
        entity.setUpdateTime(DateUtil.getCurrDate());
        if (StringUtils.isNotEmpty(pojo.getImageUrls())) {
            entity.setImageUrls(pojo.getImageUrls());
        }
        if (StringUtils.isNotEmpty(pojo.getDocUrls())) {
            entity.setDocUrls(pojo.getDocUrls());
        }
        entity.setAppealLevel(0);
        entity.setDeleted(0);
        entity.setExtra1("");
        return entity;
    }


    /**
     * 组装分配对象
     *
     * @param pojo
     * @return
     */
    private List<QuestionDistribution> assembleDistributionPojo(ComplaintPojo pojo) {
        List<QuestionDistribution> questionDistributionList = new ArrayList<>();
        List<String> departmentIdList = new ArrayList<>();

        // 获取部门ids
        String departmentIds = pojo.getDepartmentIds();
        if (StringUtils.isNotEmpty(departmentIds)) {
            // 按照,号分割
            departmentIdList = Arrays.asList(departmentIds.split(","));
        }

        for (String s : departmentIdList) {
            QuestionDistribution entity = new QuestionDistribution();
            entity.setComplaintId(pojo.getAppealId());
            entity.setDepartmentId(Integer.parseInt(s));
            // 新增分配 待处理
            entity.setStatus(0);
            entity.setCreateTime(DateUtil.getCurrDate());
            entity.setUpdateTime(DateUtil.getCurrDate());
            // 当前分配时间
            entity.setExtra1(pojo.getReplyDate());
            entity.setDeleted(0);
            questionDistributionList.add(entity);
        }
        return questionDistributionList;
    }

    /**
     * 补充诉求内容
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> supplyAppealContent(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        String supplyContent = "";
        Complaint complaint = comlaintRepository.getByIdI(Complaint.class, pojo.getAppealId());
        if (null != complaint) {
            // 取出已存在的补充内容
            supplyContent = complaint.getAppealExpandComments() + "#**#" + pojo.getSupplyAppealComments();
            complaint.setAppealExpandComments(supplyContent);
            complaint.setEnterpriseId(pojo.getEnterpriseId());
            complaint.setId(pojo.getAppealId());
            comlaintRepository.update(complaint);

            EnterpriseEntity enterpriseEntity = departmentRepository.getByIdI(EnterpriseEntity.class, pojo.getEnterpriseId());
            if (null != enterpriseEntity) {
                // by lixingxing
                String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.EXTRA, enterpriseEntity.getEname()
                        , DateUtils.getTime(), pojo.getSupplyAppealComments());
                saveQuestionRecord(2, contents, pojo.getAppealId());
            }
        }
        return resultData;
    }

    /**
     * 补充诉求内容
     * TODO
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> updateAppealContent(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        String supplyContent = "";
        Complaint complaint = comlaintRepository.getByIdI(Complaint.class, pojo.getAppealId());
        if (null != complaint) {
            supplyContent = pojo.getAppealComments();
            complaint.setAppealComment(supplyContent);
            complaint.setId(pojo.getAppealId());
            comlaintRepository.update(complaint);

//            DepartmentEntity departmentEntity =
//            if (null != departmentEntity && null != userEntity) {
//                String contents = ContentMethod.getQuestionRecordContent(ContentMethod.RecordType.DISTRIBUTION, departmentEntity.getName()
//                        , userEntity.getAccountName(), DateUtils.getTime(), StringUtils.join(departmentNameList, ","));
//                saveQuestionRecord(9, contents, pojo.getAppealId());
//            }
        } else {
            resultData.put("errCode", (-80019));
            resultData.put("msg", "诉求不存在!");
            return resultData;
        }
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
    public Map<String, Object> getDepartmentNameList(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        // 根据条件获取列表
        // by lixingxing
        List<Map<String, Object>> departmentNameList = comlaintRepository.getCanDisDepartmentNameList(pojo);
//        List<Map<String, Object>> departmentEnableNameList = comlaintRepository.getEnableDepartmentNameList(pojo);
//        departmentNameList.addAll(departmentEnableNameList);
        resultData.put("list", departmentNameList);
        //resultData.put("count", departmentNameList.size());
        return resultData;
    }

    /**
     * 查询诉求反馈列表
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getComplaintRecordList(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> complaintRecordList = comlaintRepository.getComplaintRecordList(pojo);
        resultData.put("complaintRecordList", complaintRecordList);
        return resultData;
    }

    /**
     * 保存操作记录
     *
     * @param complaintId
     * @param contents
     * @param type
     */
    public void saveQuestionRecord(int type, String contents, int complaintId) {
        QuestionRecord questionRecord = new QuestionRecord();
        questionRecord.setType(type);
        questionRecord.setComplaintId(complaintId);
        questionRecord.setExtra1(String.valueOf(complaintId));
        questionRecord.setContents(contents);
        questionRecord.setDeleted(0);
        questionRecord.setCreateTime(new DateTime());
        questionRecord.setUpdateTime(new DateTime());
        int result = comlaintRepository.saveI(questionRecord);
        if (result <= 0) {
            System.out.println("保存记录失败");
        }
    }


    /**
     * 统计投诉类型数据
     *
     * @param
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getComplaintStatic(ComplaintPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(5);
        List<Map<String, Object>> complaintStatic = comlaintRepository.getComplaintStatic(pojo);
        if (null != complaintStatic.get(0)) {
            resultData.put("typeOneCount", Integer.parseInt(getNum(complaintStatic.get(0).get("typeOneCount"))));
            resultData.put("typeTwoCount", Integer.parseInt(getNum(complaintStatic.get(0).get("typeTwoCount"))));
            resultData.put("typeThreeCount", Integer.parseInt(getNum(complaintStatic.get(0).get("typeThreeCount"))));
            resultData.put("typeFourCount", Integer.parseInt(getNum(complaintStatic.get(0).get("typeFourCount"))));
            resultData.put("totalCount", Integer.parseInt(getNum(complaintStatic.get(0).get("totalCount"))));
        }
        return resultData;
    }

    public String getNum(Object str) {
        String string = "0";
        if (str != null) {
            string = str.toString();
        }
        return string;
    }


    /**
     * 统计单位完成情况数据
     *
     * @param
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> queryDepartmentDoneCount(ComplaintPojo pojo) {

        Map<String, Object> resultData = new HashMap<>(5);
        List<Map<String, Object>> departmentEntityList = departmentRepository.getAllDepartment();

        for (Map<String, Object> stringObjectMap : departmentEntityList) {
            String id = stringObjectMap.get("id").toString();
            String departmentName = stringObjectMap.get("name").toString();

            stringObjectMap.put("departmentName", departmentName);
            stringObjectMap.put("id", id);

            // 获取这个部门所有的分配
            List<Map<String, Object>> disList = comlaintRepository.getDistributeAll(Integer.parseInt(id));
            stringObjectMap.put("totalCount", disList.size());

            int chexiaoCount = 0;
            int backCount = 0;
            int noCount = 0;
            int successDoneCount = 0;
            int moreTimeDoneCount = 0;
            for (Map<String, Object> objectMap : disList) {
                int status = Integer.parseInt(objectMap.get("status").toString());
                if (status == 2) {
                    // 撤销
                    chexiaoCount = chexiaoCount + 1;
                } else if (status == 3) {
                    // 退回
                    backCount = backCount + 1;
                } else if (status == 0) {
                    // 未完成
                    noCount = noCount + 1;
                } else {
                    String lastDoneTimeString = objectMap.get("lastDoneTime").toString();
                    String replyDateString = objectMap.get("replyDate").toString();

                    long lastDoneTime = DateUtils.dateToLongTime(lastDoneTimeString);
                    long replyDate = DateUtils.dateToLongTime(replyDateString);

                    // 已完成  判断是否延时
                    int doneStatus = DateMothod.getDoneStatus(status, lastDoneTime, replyDate);

                    if (doneStatus == 3) {
                        // 按时完成
                        successDoneCount = successDoneCount + 1;
                    } else {
                        // 超时完成
                        moreTimeDoneCount = moreTimeDoneCount + 1;
                    }
                }
            }

            stringObjectMap.put("chexiaoCount", chexiaoCount);
            stringObjectMap.put("backCount", backCount);
            stringObjectMap.put("noCount", noCount);
            stringObjectMap.put("successDoneCount", successDoneCount);
            stringObjectMap.put("moreTimeDoneCount", moreTimeDoneCount);


        }

        resultData.put("list", departmentEntityList);

        return resultData;
    }


    /**
     * 诉求交办统计
     * 增加办结数、未办结数，办结率和满意度统计
     * a. 数据相关：
     * 假设现在有100条建议， 30条分配并且单位全部回复了，20条没分配，50条分配但是有单位没有回复。
     * 诉求总数： 80（30+50）
     * 办结数：  所有分配过并且所有单位都回复的诉求数   30
     * 未办结数： 所有分配过的、但是有单位没有回复的   50
     * 办结率：办结数/办结数加上未办结数    30/80
     * 满意数、
     * 不满意数、
     * 满意度一般数、
     * 未填写数
     *
     * @param
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> queryAllDisDoneCount(ComplaintPojo pojo) {

        Map<String, Object> resultData = new HashMap<>(5);
        Map<String, Object> stringObjectMap = new HashMap<>(5);
        // 获取这个部门所有的分配
        int chexiaoCount = 0;
        int backCount = 0;
        int noCount = 0;
        int successDoneCount = 0;
        int moreTimeDoneCount = 0;
        //* 假设现在有100条建议， 30条分配并且单位全部回复了，20条没分配，50条分配但是有单位没有回复。
        //     * 诉求总数： 80（30+50）
        //     * 办结数：  所有分配过并且所有单位都回复的诉求数   30
        //     * 未办结数： 所有分配过的、但是有单位没有回复的   50
        //     * 办结率：办结数/办结数加上未办结数    30/80
        //     * 满意数、
        //     * 不满意数、
        //     * 满意度一般数、
        //     * 未填写数
        String total = comlaintRepository.getComplaintJiaoban(0, pojo).get(0).get("count").toString();
        String total1 = comlaintRepository.getComplaintJiaoban(1, pojo).get(0).get("count").toString();
        String total2 = comlaintRepository.getComplaintJiaoban(2, pojo).get(0).get("count").toString();
        stringObjectMap.put("countSum", total);
        stringObjectMap.put("countDone", total1);
        stringObjectMap.put("countNoDone", total2);
        stringObjectMap.put("countDoneRate", new DecimalFormat("0.##").format(Double.parseDouble(total1) / Double.parseDouble(total) * 100) + "%");

        Map<String, Object> manyiList = comlaintRepository.getComplaintSatisfaction(pojo).get(0);

        String manyiCountRate =
                new DecimalFormat("0.##").format(Double.parseDouble( manyiList.get("countManyi").toString()) / Double.parseDouble(total) * 100) + "%"
               ;
        manyiList.put("countManyiRate",manyiCountRate);
        stringObjectMap.put("manyi", manyiList);
        resultData.put("data", stringObjectMap);

        return resultData;
    }

}
