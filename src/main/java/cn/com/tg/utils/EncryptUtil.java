package cn.com.tg.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.StringReader;
import java.math.BigInteger;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;

import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.SchemaOutputResolver;

import cn.com.tg.constant.CodeConstant;
import cn.com.tg.exception.ApplicationException;
import org.apache.commons.codec.binary.Base64;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemReader;
import org.springframework.util.ObjectUtils;


/**
 * 加密 工具类
 *
 * @author xuja
 * @version V1.0
 * @Package EncryptUtil
 * @Description: 优先使用hutools
 * @date 2019-12-24 16:53:12
 */
public class EncryptUtil {

    /**
     * MD5加密
     */
    private static final String ALGORITHM = "MD5";

    /**
     * 盐值
     */
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd',
            'e', 'f'};

    /**
     * 私钥 保密
     */
    public static final String PRIVATEKEYTEXT = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC9RRxRPTaFPrC6kB1ikH+SpApVphLVKau7huQLafhhUKv1VlDR6rcsBKxzIdNM/rg2LGrPrWoHbu1TyO9nk9C1cr/6HMT5NK5veSCHwVHNdaYti8jx5mNj8amPCIpGYR9PvbnAwsqQvGWEZPbVF5vdLoG7I60pmcfqsNx6s0D0LwgDKOk+yzpfLATNc40grz9sgsZ5goDUX7MXaoH6/7/oO0E1ihvY9egWXeZ7/iygyYJm7cprFq7zdqo5V+FusaN3wAcc10OjrHgBwhekUPRUHUbaBuMQ25AMJsfn6sjq2OHfPorWWRpS5WLCpTddH4ikQP1fcd4qYJJ4TKtCEPyjAgMBAAECggEAbF2sd+sXUzTwlPC8kllvYXNgo2dBsyB3vhfea5aR6o341rBD99xuYdqPLiA4zgWtTP8jbKK6aWUepvEN+XzNa4Y22qosMQ7zrMlqUa/i+UMaEUvOkom5cFjGHynhmagz+EEFoJMmzbXAXgw8swcga4QcLRyhIYd1yi7XHb2SO/vRfzqExbz1rK0how26ieJ2MRTV9S2DixZjVcbwBycV6Vn4I8m0QdCA45oOeloI/YQ2yQ5v+H3SXnPV/ZDM8AQh3mAArgpI1RkG+RaQDxPYv6zWGCyKMh1tAegcjSkkoSIakTLbxzUIEQTamhfvfo0pzWE9aKisYU0MuBYhZzyrMQKBgQDfr1nR/nvVK85UYPuX3bxQK3yp2tuP2ZmZN1FLAMvfaIqJXXs88FTrUph4P8tRGYeH2r0cM6f2JKEXF5irnTqezXWVzS87I3o0kQiOYjL5s00zL6KedvatSDzgcYDdt5ViA1yQGhLVl+P9HFhkqDDs/5MutgTk2VtkTOvvO907qwKBgQDYnPkfxw5VU8RrgjBaILM5yTGQXPEKzi68Du0YWALQ6Aw9Bv2ywAQpNmVnU/i1CfmfzMitrZQvYzxKfzdig3hGO4yUUud0s+Xn3kGMVLIDsRLX3BGTtA+WPfeSwnPQEnoFG1Qzm3ItFVsrfQG7F0DRBMe2s7MkkjoBtpW26yMK6QKBgCVhYFk/deJB19EyA9l1LKsZGVQpRtfbPVflbqhiEa/cAIrEHHwqjYZl3yT5RDjhU0zYuRGlcEQqCuGZB+Jl/A3dt/C4wVPYsetm8U8aCfrAg/4xz7M7ni2HDOVVEnv62fPvK+DI+qzHHUqHGh54HPT+INKFiHvV9vfkAumPz4DRAoGBANMfjCDQ3sODtbojVgVCQe1cj5ZpP/aMJzjcQ3KqtXPv952zpqoGRQf2ILepPIsXgdmiuyWsPPZC/oyNmenGwf+SIt6eP0Gb5cUs9y5Tjn3SpM8Hi4ouwdJp61d7d22h1JQNou/53jraydWFLZ6wd1hCFHWaiExoyWjKEPoMDEehAoGAK/pt9IYpaMTI3gANQSFFP+f8ba921s0fbLrHcCxKe6H9ZysVVfYwwQKlO9ho2VKahW4sq2UZ0D6h+hjSaA/CXEP4o45F82hTcd/fuV6jEkfpRYWiQBMEC+4iICPkcS0CPT9gRv+03qfUbcAGvxGPEhfkDm5XBDTOWcHx/aVk8RU=";

    /**
     * 使用指定的加密方式加密数据
     *
     * @param algorithm 加密方式
     * @param str       需要加密的数据
     * @return String 加密后的数据
     */
    public static String encode(String algorithm, String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
            messageDigest.update(str.getBytes());
            return getFormattedText(messageDigest.digest());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 使用MD5加密数据
     *
     * @param str 需要加密的数据
     * @return String 加密后的数据（32位）
     */
    public static String encodeByMD5(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(ALGORITHM);
            messageDigest.update(str.getBytes());
            BigInteger hash = new BigInteger(1, messageDigest.digest());
            String result = hash.toString(16);
            while (result.length() < 32) {
                result = new StringBuilder().append("0").append(result).toString();
            }
            return result;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 将byte数组转化为16进制字符串
     *
     * @param bytes byte数组
     * @return 16进制字符串
     */
    private static String getFormattedText(byte[] bytes) {
        int len = bytes.length;
        StringBuilder buf = new StringBuilder(len * 2);
        // 把密文转换成十六进制的字符串形式
        for (int j = 0; j < len; j++) {
            buf.append(HEX_DIGITS[(bytes[j] << 4) & 0x0f]);
            buf.append(HEX_DIGITS[bytes[j] & 0x0f]);
        }
        return buf.toString();
    }

    /**
     * 根据盐值加密密码
     *
     * @param password 需要加密的密码
     * @param salt     盐值
     * @return 加密后的密码
     */
    public static String getPassword(String password, String salt) {
        String passwordSHA1 = EncryptUtil.encode("SHA1", password);
        String password_salt = EncryptUtil.encode("SHA1", passwordSHA1 + salt);
        return password_salt;
    }

    /**
     * 根据盐值加密密码
     *
     * @param password 需要加密的密码
     * @param salt     盐值
     * @return 加密后的密码
     */
    public static String encodeBySalt(String password, String salt) {
        // 盐MD5加密
        String md5Salt = encodeByMD5(salt);
        // 加盐密码
        String passwordBySalt = getPassword(password, md5Salt);
        return passwordBySalt;
    }

    /**
     * 将加密后的字节数组转换成字符串
     *
     * @param b 字节数组
     * @return 字符串
     */
    public static String byteArrayToHexString(byte[] b) {
        StringBuilder hs = new StringBuilder();
        String stmp;
        for (int n = 0; b != null && n < b.length; n++) {
            stmp = Integer.toHexString(b[n] & 0XFF);
            if (stmp.length() == 1) {
                hs.append('0');
            }
            hs.append(stmp);
        }
        return hs.toString().toLowerCase();
    }

    /**
     * sha256_HMAC加密
     *
     * @param message 消息
     * @param secret  秘钥
     * @return 加密后字符串
     */
    public static String sha256_HMAC(String message, String secret) {
        String hash;
        try {
            Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
            SecretKeySpec secret_key = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
            sha256_HMAC.init(secret_key);
            byte[] bytes = sha256_HMAC.doFinal(message.getBytes());
            hash = byteArrayToHexString(bytes);
        } catch (Exception e) {
            throw new ApplicationException(CodeConstant.API_ENCRYPTION_FAIL, e.toString());
        }
        return hash;
    }

    /**
     * RSA非对称解密
     * <p>
     * //* @param privateKeyText 私钥
     *
     * @param text 待解密的文本
     * @return /
     * @throws Exception /
     */
    public static String decryptByPrivateKey(String text) throws Exception {
        if (ObjectUtils.isEmpty(text)) {
            return null;
        }
        PKCS8EncodedKeySpec pkcs8EncodedKeySpec5 = new PKCS8EncodedKeySpec(Base64.decodeBase64(PRIVATEKEYTEXT));
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PrivateKey privateKey = keyFactory.generatePrivate(pkcs8EncodedKeySpec5);
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] result = cipher.doFinal(Base64.decodeBase64(text));
        return new String(result);
    }

    public static void main(String[] args) throws Exception {
        //System.out.println(encodeByMD5("123123"));
    String privateKeyText = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC9RRxRPTaFPrC6kB1ikH+SpApVphLVKau7huQLafhhUKv1VlDR6rcsBKxzIdNM/rg2LGrPrWoHbu1TyO9nk9C1cr/6HMT5NK5veSCHwVHNdaYti8jx5mNj8amPCIpGYR9PvbnAwsqQvGWEZPbVF5vdLoG7I60pmcfqsNx6s0D0LwgDKOk+yzpfLATNc40grz9sgsZ5goDUX7MXaoH6/7/oO0E1ihvY9egWXeZ7/iygyYJm7cprFq7zdqo5V+FusaN3wAcc10OjrHgBwhekUPRUHUbaBuMQ25AMJsfn6sjq2OHfPorWWRpS5WLCpTddH4ikQP1fcd4qYJJ4TKtCEPyjAgMBAAECggEAbF2sd+sXUzTwlPC8kllvYXNgo2dBsyB3vhfea5aR6o341rBD99xuYdqPLiA4zgWtTP8jbKK6aWUepvEN+XzNa4Y22qosMQ7zrMlqUa/i+UMaEUvOkom5cFjGHynhmagz+EEFoJMmzbXAXgw8swcga4QcLRyhIYd1yi7XHb2SO/vRfzqExbz1rK0how26ieJ2MRTV9S2DixZjVcbwBycV6Vn4I8m0QdCA45oOeloI/YQ2yQ5v+H3SXnPV/ZDM8AQh3mAArgpI1RkG+RaQDxPYv6zWGCyKMh1tAegcjSkkoSIakTLbxzUIEQTamhfvfo0pzWE9aKisYU0MuBYhZzyrMQKBgQDfr1nR/nvVK85UYPuX3bxQK3yp2tuP2ZmZN1FLAMvfaIqJXXs88FTrUph4P8tRGYeH2r0cM6f2JKEXF5irnTqezXWVzS87I3o0kQiOYjL5s00zL6KedvatSDzgcYDdt5ViA1yQGhLVl+P9HFhkqDDs/5MutgTk2VtkTOvvO907qwKBgQDYnPkfxw5VU8RrgjBaILM5yTGQXPEKzi68Du0YWALQ6Aw9Bv2ywAQpNmVnU/i1CfmfzMitrZQvYzxKfzdig3hGO4yUUud0s+Xn3kGMVLIDsRLX3BGTtA+WPfeSwnPQEnoFG1Qzm3ItFVsrfQG7F0DRBMe2s7MkkjoBtpW26yMK6QKBgCVhYFk/deJB19EyA9l1LKsZGVQpRtfbPVflbqhiEa/cAIrEHHwqjYZl3yT5RDjhU0zYuRGlcEQqCuGZB+Jl/A3dt/C4wVPYsetm8U8aCfrAg/4xz7M7ni2HDOVVEnv62fPvK+DI+qzHHUqHGh54HPT+INKFiHvV9vfkAumPz4DRAoGBANMfjCDQ3sODtbojVgVCQe1cj5ZpP/aMJzjcQ3KqtXPv952zpqoGRQf2ILepPIsXgdmiuyWsPPZC/oyNmenGwf+SIt6eP0Gb5cUs9y5Tjn3SpM8Hi4ouwdJp61d7d22h1JQNou/53jraydWFLZ6wd1hCFHWaiExoyWjKEPoMDEehAoGAK/pt9IYpaMTI3gANQSFFP+f8ba921s0fbLrHcCxKe6H9ZysVVfYwwQKlO9ho2VKahW4sq2UZ0D6h+hjSaA/CXEP4o45F82hTcd/fuV6jEkfpRYWiQBMEC+4iICPkcS0CPT9gRv+03qfUbcAGvxGPEhfkDm5XBDTOWcHx/aVk8RU=";
        String text = "bZmtk47ou83X0XygNx5ozfNELNB5caZqojaFPIzuz4GYdsSkPAifuFa2hYC5TxOox3i0Z/qFK/lb8fZsbmBsoOmsZHpAEoUQ6LaM+7UAFTkFfTHTeqdGPYkTQlfKIr5S3vwupgdGmakr2XsddeVw/WXsYdRjGH3QxDMzhvro5ObNYY9WUGFFpPg23lQJ+5ZAADLbaUlsyWPApJ3Y7rWrsJlQFjP0cWrlqRtjmsbMJhBGoT5PXD242GFu2jIsBorwzUdjwEoWZbCq3E9oOr2CjlQSw3ARcIe3GoLlA7F9CkKwrqY9/RLdKEDcUdJQKCAFZLtT+YEElW1V4xZf6Z67TA==";
        //String text = "bZmtk47ou83X0XygNx5ozfNELNB5caZqojaFPIzuz4GYdsSkPAifuFa2hYC5TxOox3i0Z/qFK/lb8fZsbmBsoOmsZHpAEoUQ6LaM 7UAFTkFfTHTeqdGPYkTQlfKIr5S3vwupgdGmakr2XsddeVw/WXsYdRjGH3QxDMzhvro5ObNYY9WUGFFpPg23lQJ 5ZAADLbaUlsyWPApJ3Y7rWrsJlQFjP0cWrlqRtjmsbMJhBGoT5PXD242GFu2jIsBorwzUdjwEoWZbCq3E9oOr2CjlQSw3ARcIe3GoLlA7F9CkKwrqY9/RLdKEDcUdJQKCAFZLtT YEElW1V4xZf6Z67TA==";
        String message =  decryptByPrivateKey(text);
        System.out.println(message);
    }
}
