package cn.com.tg.utils;

public class ContentMethod {
    //企业提交诉求接口:
    static String format_contents_0 = "%s于%s提交了该诉求";
    //诉求回复新增接口：
    static String format_contents_1 = "%s的%s于%s发表了回复，回复内容为：%s";
    //补充诉求内容接口：
    static String format_contents_2 = "%s于%s追加了诉求说明，说明内容为：%s";
    //删除回复接口：
    static String format_contents_3 = "%s的%s于%s删除了回复，回复内容为：%s";
    //诉求回复编辑接口：
    static String format_contents_4 = "%s的%s于%s编辑了回复，回复内容为：%s";
    //诉求分配接口：
    static String format_contents_5 = "%s的%s于%s分配该诉求给%s";
    //设置诉求级别接口：
    static String format_contents_6 = "%s的%s于%s设置诉求级别为 %s";
    //撤销分配接口：
    static String format_contents_7 = "%s的%s于%s撤销了诉求";
    //退回分配接口：
    static String format_contents_8 = "%s的%s于%s退回了诉求，退回原因为：%s";
    // 修改诉求内容
    static String format_contents_9 = "%s的%s于%s编辑了诉求内容";

    // 获取描述文字
    public static String getQuestionRecordContent(RecordType recordType,String... str) {
        String strFormat = recordType.format;
        return String.format(strFormat,str);
    }

    public enum RecordType {
        ADD(format_contents_0), // 新增诉求
        REVIEW(format_contents_1), // 新增回复
        EXTRA(format_contents_2), // 诉求补充说明
        DELETE_REVIEW(format_contents_3), //删除回复
        EDIT_REVIEW(format_contents_4), // 编辑回复
        DISTRIBUTION(format_contents_5), // 分配诉求
        SET_LEVEL(format_contents_6),// 设置诉求级别
        CANCEL_DIS(format_contents_7),// 撤销分配
        BACK_DIS(format_contents_8) ,// 退回分配
        EDIT_CONTENT(format_contents_9); // 修改诉求内容
        String format;
        RecordType(String format) {
            this.format = format;
        }

        @Override
        public String toString() {
            return format;
        }
    }
}
