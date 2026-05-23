package cn.com.tg.utils;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.net.ssl.HttpsURLConnection;

import com.alibaba.fastjson.JSONObject;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * https/http发送 工具类
 *
 * @author xuja
 * @version V1.0
 * @Package HttpClientUtil
 * @Description: 优先使用hutools
 * @date 2019-12-24 16:53:12
 */
@Slf4j
public class HttpClientUtil {

    /**
     * 超时时长
     * */
    private static final int CONNECTION_TIME_OUT_VALUE = 20 * 1000;

    /**
     * 响应时长
     * */
    private static final int SOCKET_TIME_OUT_VALUE = 10 * 1000;

    /**
     * http POST
     * */
    public static JSONObject postJson(String strUrl, JSONObject object) {
        JSONObject result = null;
        if (strUrl.startsWith("https")) {
            try {
                URL url = new URL(strUrl);
                HttpsURLConnection con = (HttpsURLConnection) url.openConnection();
                // HTTPS
                con.setDoOutput(true);
                // 不使用请求缓存
                con.setUseCaches(false);
                con.setRequestMethod("POST");
                // 指定编码方式
                con.setRequestProperty("Content-Type", "application/JSON; charset=utf-8");
                // post数据长度设定
                con.setRequestProperty("Content-Length", String.valueOf(object.toJSONString().length()));
                con.setConnectTimeout(CONNECTION_TIME_OUT_VALUE);

                // 网络不正常设定读取超时时间
                con.setReadTimeout(SOCKET_TIME_OUT_VALUE);
                //建立连接
                con.connect();
                // 请求内容
                OutputStreamWriter out = new OutputStreamWriter(con.getOutputStream(), "utf-8");
                if (null != out) {
                    out.write(object.toJSONString().toString());
                    out.flush();
                    // 释放
                    out.close();
                }
                // 返回结果
                final InputStream in = con.getInputStream();
                String encoding = con.getContentEncoding();
                if (null == encoding) {
                    encoding = "utf-8";
                }
                final InputStreamReader inReader = new InputStreamReader(in, encoding);
                final BufferedReader bufReader = new BufferedReader(inReader);
                StringBuffer resultStr = new StringBuffer();
                String line = null;
                while ((line = bufReader.readLine()) != null) {
                    resultStr.append(line);
                }
                result = JSONObject.parseObject(resultStr.toString());
                result.put("Status Code", con.getResponseCode());
                // 释放
                bufReader.close();
                inReader.close();
                in.close();

                // 关闭连接
                con.disconnect();
            } catch (Exception e) {
                log.error("http连接异常",e);
            }
        } else if (strUrl.startsWith("http")) {
            try {
                URL url = new URL(strUrl);
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                // HTTP
                con.setDoOutput(true);
                // 不使用请求缓存
                con.setUseCaches(false);
                con.setRequestMethod("POST");
                // 指定编码方式
                con.setRequestProperty("Content-Type", "application/JSON;charset=utf-8");
                // post数据长度设定
                con.setRequestProperty("Content-Length", String.valueOf(object.toJSONString().length()));
                // 设定超时时间
                con.setConnectTimeout(CONNECTION_TIME_OUT_VALUE);
                // 网络不正常设定读取超时时间
                con.setReadTimeout(SOCKET_TIME_OUT_VALUE);
                // 建立连接
                con.connect();
                // 请求内容
                OutputStreamWriter out = new OutputStreamWriter(con.getOutputStream(), "utf-8");
                if (null != out) {
                    out.write(object.toJSONString());
                    out.flush();
                    out.close();
                }
                // 返回结果
                final InputStream in = con.getInputStream();
                String encoding = con.getContentEncoding();
                if (null == encoding) {
                    encoding = "utf-8";
                }
                final InputStreamReader inReader = new InputStreamReader(in, encoding);
                final BufferedReader bufReader = new BufferedReader(inReader);
                StringBuffer resultStr = new StringBuffer();
                String line = null;
                while ((line = bufReader.readLine()) != null) {
                    resultStr.append(line);
                }
                result = JSONObject.parseObject(resultStr.toString());
                result.put("Status Code", con.getResponseCode());
                //释放
                bufReader.close();
                inReader.close();
                in.close();

                // 关闭连接
                con.disconnect();

            } catch (Exception e) {
                log.error("http连接异常",e);
            }
        }
        return result;
    }

    /**
     *
     * http GET
     * */
    public static JSONObject getJson(String strUrl) {
        JSONObject result = null;
        BufferedReader in = null;
        try {
            URL realUrl = new URL(strUrl);
            // 打开和URL之间的连接
            HttpsURLConnection connection = (HttpsURLConnection) realUrl.openConnection();
            ;
            // 设置通用的请求属性
            connection.setRequestProperty("accept", "*/*");
            connection.setRequestProperty("connection", "Keep-Alive");
            connection.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            // 建立实际的连接
            connection.connect();
            // 定义 BufferedReader输入流来读取URL的响应
            in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuffer sb = new StringBuffer();
            String line;
            while ((line = in.readLine()) != null) {
                sb.append(line);
            }
            result = JSONObject.parseObject(sb.toString());
        } catch (Exception e) {

        }
        // 使用finally块来关闭输入流
        finally {
            try {
                if (in != null) {
                    in.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return result;
    }

    public static JSONObject getJson(String strUrl, JSONObject object, String token) {
        JSONObject result = null;
        if (strUrl.startsWith("https")) {
            try {
                URL url = new URL(strUrl);
                HttpsURLConnection con = (HttpsURLConnection) url.openConnection();
                // HTTP
                con.setDoOutput(true);
                con.setRequestMethod("GET");
                // 指定编码方式
                con.setRequestProperty("Content-Type", "application/JSON; charset=UTF-8");
                // post数据长度设定
                con.setRequestProperty("Content-Length", String.valueOf(object.toJSONString().length()));
                con.setRequestProperty("Authorization", "Bearer " + " " + token);
                // 设定超时时间
                con.setReadTimeout(10000);

                // 返回结果
                final InputStream in = con.getInputStream();
                String encoding = con.getContentEncoding();
                if (null == encoding) {
                    encoding = "UTF-8";
                }
                final InputStreamReader inReader = new InputStreamReader(in, encoding);
                final BufferedReader bufReader = new BufferedReader(inReader);
                StringBuffer resultStr = new StringBuffer();
                String line = null;
                while ((line = bufReader.readLine()) != null) {
                    resultStr.append(line);
                }
                result = JSONObject.parseObject(resultStr.toString());
                bufReader.close();
                inReader.close();
                in.close();
            } catch (Exception e) {
                log.error("http连接异常",e);
            }
        } else if (strUrl.startsWith("http")) {
            try {
                URL url = new URL(strUrl);
                // 服务器版
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                // HTTP
                con.setDoOutput(true);
                con.setRequestMethod("GET");
                // 指定编码方式
                con.setRequestProperty("Content-Type", "application/JSON;charset=UTF-8");
                // post数据长度设定
                con.setRequestProperty("Content-Length", String.valueOf(object.toJSONString().length()));
                con.setRequestProperty("Authorization", "Bearer " + " " + token);
                // 设定超时时间
                con.setReadTimeout(10000);

                // 返回结果
                final InputStream in = con.getInputStream();
                String encoding = con.getContentEncoding();
                if (null == encoding) {
                    encoding = "UTF-8";
                }
                final InputStreamReader inReader = new InputStreamReader(in, encoding);
                final BufferedReader bufReader = new BufferedReader(inReader);
                StringBuffer resultStr = new StringBuffer();
                String line = null;
                while ((line = bufReader.readLine()) != null) {
                    resultStr.append(line);
                }
                result = JSONObject.parseObject(resultStr.toString());
                bufReader.close();
                inReader.close();
                in.close();
            } catch (Exception e) {
                log.error("http连接异常",e);
            }
        }

        return result;
    }

    public static JSONObject postJson(String strUrl, JSONObject object, String token) {
        JSONObject result = null;
        if (strUrl.startsWith("https")) {
            try {
                URL url = new URL(strUrl);
                HttpsURLConnection con = (HttpsURLConnection) url.openConnection();
                // HTTP
                con.setDoOutput(true);
                con.setRequestMethod("POST");
                // 指定编码方式
                con.setRequestProperty("Content-Type", "application/JSON; charset=UTF-8");
                // post数据长度设定
                con.setRequestProperty("Content-Length", String.valueOf(object.toJSONString().length()));
                con.setRequestProperty("Authorization", "Bearer " + " " + token);
                // 设定超时时间
                con.setReadTimeout(10000);
                // 请求内容
                OutputStreamWriter out = new OutputStreamWriter(con.getOutputStream());
                out.write(object.toJSONString());
                out.flush();
                con.connect();

                // 返回结果
                final InputStream in = con.getInputStream();
                String encoding = con.getContentEncoding();
                if (null == encoding) {
                    encoding = "UTF-8";
                }
                final InputStreamReader inReader = new InputStreamReader(in, encoding);
                final BufferedReader bufReader = new BufferedReader(inReader);
                StringBuffer resultStr = new StringBuffer();
                String line = null;
                while ((line = bufReader.readLine()) != null) {
                    resultStr.append(line);
                }
                result = JSONObject.parseObject(resultStr.toString());
                if (result != null) {
                    result.put("Status Code", con.getResponseCode());
                } else {
                    result = new JSONObject();
                    result.put("Status Code", con.getResponseCode());
                }
                bufReader.close();
                inReader.close();
                in.close();
            } catch (Exception e) {
                log.error("http连接异常",e);
            }
        } else if (strUrl.startsWith("http")) {
            try {
                URL url = new URL(strUrl);
                // 服务器版
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                // HTTP
                con.setDoOutput(true);
                con.setRequestMethod("POST");
                // 指定编码方式
                con.setRequestProperty("Content-Type", "application/JSON;charset=UTF-8");
                // post数据长度设定
                con.setRequestProperty("Content-Length", String.valueOf(object.toJSONString().length()));
                con.setRequestProperty("Authorization", "Bearer " + " " + token);
                // 设定超时时间
                con.setReadTimeout(10000);
                // 请求内容
                OutputStreamWriter out = new OutputStreamWriter(con.getOutputStream(), "utf-8");
                out.write(object.toJSONString());
                out.flush();
                con.connect();

                // 返回结果
                final InputStream in = con.getInputStream();
                String encoding = con.getContentEncoding();
                if (null == encoding) {
                    encoding = "UTF-8";
                }
                final InputStreamReader inReader = new InputStreamReader(in, encoding);
                final BufferedReader bufReader = new BufferedReader(inReader);
                StringBuffer resultStr = new StringBuffer();
                String line = null;
                while ((line = bufReader.readLine()) != null) {
                    resultStr.append(line);
                }
                result = JSONObject.parseObject(resultStr.toString());
                if (result != null) {
                    result.put("Status Code", con.getResponseCode());
                } else {
                    result = new JSONObject();
                    result.put("Status Code", con.getResponseCode());
                }
                bufReader.close();
                inReader.close();
                in.close();

            } catch (Exception e) {
                log.error("http连接异常",e);
            }
        }

        return result;
    }

}
