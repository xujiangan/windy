package cn.com.tg.base;

import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSON;

import cn.com.tg.constant.CodeConstant;

/**
 * 统一API响应结果封装
 *

 */
public class ResponseResult<T> {
    private int code = 0;
    private String message = CodeConstant.OK_STR;
    private T data;

    /**
     * 响应
     *
     * @param
     */
    public ResponseResult() {
        this.code = code;
        this.message = message;
        Map<String,Object> mapsResult = new HashMap<>(3);
        mapsResult.put("errCode",0);
        mapsResult.put("msg","成功");
        mapsResult.put("data",null);
        this.data = (T) mapsResult;
    }

    /**
     * 响应
     *
     * @param data
     */
    public ResponseResult(T data) {
        Map<String,Object> maps = new HashMap<>(16);
        Map<String,Object> mapsResult = new HashMap<>(3);
        if(data == null){
            mapsResult.put("errCode",0);
            mapsResult.put("msg","成功");
            mapsResult.put("data",null);
        }else if(data instanceof Map){
            maps = (Map<String, Object>) data;
            int errCode = maps.get("errCode") == null ? 0 : (Integer) maps.get("errCode");
            if(errCode == 0){
                mapsResult.put("errCode",0);
                mapsResult.put("msg","成功");
                mapsResult.put("data",maps.get("data") == null ? maps:maps.get("data"));
            }else{
                mapsResult.put("errCode",errCode);
                mapsResult.put("msg",maps.get("msg"));
                mapsResult.put("data",null);
            }
        }
        this.data = (T) mapsResult;
    }

    /**
     * 错误提示
     *
     * @param code
     * @param message
     */
    public ResponseResult(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public ResponseResult setMessage(String message) {
        this.message = message;
        return this;
    }

    public T getData() {
        return data;
    }

    public ResponseResult setData(T data) {
        this.data = data;
        return this;
    }

    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
