package cn.com.tg.utils;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.Set;

/**
 * 读取配置文件资源
 *
 * @author xuja
 * @version V1.0
 * @Package PropertiesUtil
 * @Description: 优先使用hutools
 * @date 2019-12-24 16:53:12
 */
public class PropertiesUtil {

    public final static Properties props = new Properties();
    public final static Properties projectProps = new Properties();

    static {
        //PropertiesUtil.read("setting.properties");
        ResourceBundle resourceBundle = ResourceBundle.getBundle("application");
        //PropertiesUtil.readProject("application.properties");
    }

    /**
     * 读取配置文件
     * @param pathAndName 配置文件地址
     */
    public static void read(String pathAndName) {
        InputStream in = null;
        try {
            in = PropertiesUtil.class.getClassLoader()
                    .getResourceAsStream(pathAndName);
            props.load(new InputStreamReader(in, "utf-8"));
            in.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 读取配置文件
     * @param pathAndName 配置文件地址
     */
    public static void readProject(String pathAndName) {
        InputStream in = null;
        String pjPath = FileUtil.getFatherPath(PropertiesUtil.class.getClassLoader().getResource("").getPath(), 3);
        try {
            in = FileUtil.getFileToStream(pjPath + pathAndName);
            projectProps.load(new InputStreamReader(in, "utf-8"));
            in.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 根据Key取得配置文件中的配置项目
     * @param key 配置文件中的Key
     * @return 配置项目
     */
    public static String getValue(String key) {
        return props.getProperty(key);
    }

    /**
     * 根据Key取得配置文件中的配置项目
     * @param key 配置文件中的Key
     * @return 配置项目
     */
    public static String getValueByProject(String key) {
        return projectProps.getProperty(key);
    }

    /**
     * 根据公用Key部分取得配置文件中的完整key
     * @param commonKey 配置文件中的公用Key部分
     * @return 完整key
     */
    public static List<String> getKeyByCommonKey(String commonKey) {
        List<String> keyList = new ArrayList<String>();
        Set<Object> keys = props.keySet();
        for (Object key : keys) {
            if (key.toString().indexOf(commonKey) >= 0) {
                keyList.add(key.toString());
            }
        }
        return keyList;
    }

    /**
     * 根据公用Key部分取得配置文件中的完整key
     * @param commonKey 配置文件中的公用Key部分
     * @return 完整key
     */
    public static List<String> getKeyByCommonKeyByProject(String commonKey) {
        List<String> keyList = new ArrayList<String>();
        Set<Object> keys = projectProps.keySet();
        for (Object key : keys) {
            if (key.toString().indexOf(commonKey) >= 0) {
                keyList.add(key.toString());
            }
        }
        return keyList;
    }
}
