package cn.com.tg.utils;

/**
 * @author lixingxing
 * @Description
 * @CreateDate 2022-05-12 23:34:09
 * @UpdateUser
 * @UpdateDate
 * @UpdateRemark
 */
public class DateMothod {
    /**
     1. 没有超过最晚完成时间，并且待处理：待处理；
     2. 待处理且距离最晚完成时间1天内：即将到期；
     3. 已完成并且没有超过最晚完成时间：已完成:
     4. 已完成但是超过了最晚完成时间：超时完成；
     5. 未完成并且超过了最晚完成时间：已过期；

     完成情况按分配时间计算：简单诉求（3天），一般诉求（5天），复杂诉求（10天），

     待处理，且当前时间在最晚完成时间1天内，算即将到期
     待处理，且当前时间在最晚完成时间1天前，算待处理
     待处理且当前时间超过最晚完成时间后算已过期

     已处理，处理时间超过最晚时间，算超时完成
     已处理，处理时间未超过最晚时间，算已完成

     举个例子：分配给A部门的时间是2022.4.18 12:00 级别为简单（3天）。
     晚完成时间为 2022.4.21 12:00
     2022.4.20 12:00 ~ 2022.4.21 12:00 为即将到期
     > 2022.4.21 12:00 为过期
     */
    /**
     * 获取分配处理状态
     *
     * @param lastDoneTime 最晚完成时间
     * @param status       分配状态 0待处理 1已处理 2 已撤销 3已退回
     * @param replyDate    完成时间 如果分配状态是 1 的时候，需要用到这个值  replyDate
     * @return
     */
    public static int getDoneStatus(int status, long lastDoneTime, long replyDate) {
        // 获取当前日期
        long currTime = System.currentTimeMillis();
        int doneStatus = 0;
        if (status == 0) {
            // 待处理
            //超过了最晚完成时间 已过期 5
            if (lastDoneTime < currTime) {
                doneStatus = 5;
            } else {
                // 待处理且距离最晚完成时间 <1天 ：即将到期 2
                if ((lastDoneTime - currTime) <= 1000 * 60 * 60 * 24) {
                    doneStatus = 2;
                } else {
                    // 待处理且距离最晚完成时间 > 1天 ：待处理 1
                    doneStatus = 0;
                }
            }
        } else if (status == 1) {
            // 已处理
            //  已完成并且没有超过最晚完成时间：已完成 3
            if (replyDate <= lastDoneTime) {
                doneStatus = 3;
            } else {
                //  已完成但是超过了最晚完成时间：超时完成 4
                doneStatus = 4;
            }
        }else{
            // 如果是已撤销或已退回 则不处理
           doneStatus = status;
        }
        return doneStatus;
    }

//    public static void main(String[] args) {
//        int status = 1;
//        String lastDoneTimeString = "2022-05-13 14:09:00";
//        String replyDateString = "2022-05-12 22:21:33";
//        long lastDoneTime = DateUtils.dateToLongTime(lastDoneTimeString);
//        long replyDate = DateUtils.dateToLongTime(replyDateString);
//        System.out.println(getDoneStatus(status, lastDoneTime, replyDate));
//    }
}
