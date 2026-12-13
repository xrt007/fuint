package cn.iocoder.yudao.framework.common.exception.util;


import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.symmetric.DES;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DesUtil {

    private static final String KEY_DEFAULT = "025f065f6d3b9a4bc922cb500c4b251e926d3b882f26b251eb59a52f26622cb5";
    private String key = KEY_DEFAULT;

    public DesUtil() {
    }

    public DesUtil(String key) {
        this.key = key;
    }

    public String encode(String rawPassword) {
        return encodeStr(rawPassword, null, key);
    }

    public String genIv(String iv) {
        return SecureUtil.des(key.getBytes()).encryptHex(iv).substring(0, 8);
    }

    public static String genIv(String iv, String key) {
        return SecureUtil.des(key.getBytes()).encryptHex(iv).substring(0, 8);
    }

    public String encodeWithIv(String rawPassword, String iv) {
        return encodeStr(rawPassword, iv, this.key);
    }

    public static String encodeWithKey(String rawPassword, String key) {
        return encodeStr(rawPassword, null, key);
    }

    public static String encodeStr(String rawPassword, String iv, String key) {
        if (StrUtil.isBlank(rawPassword)) {
            return null;
        }
        byte[] ivB = null;
        if (null != iv) {
            int size = iv.length();
            if (size >= 8) {
                ivB = iv.substring(0, 8).getBytes();
            } else {
                ivB = StrUtil.fill(iv, '0', 8, false).getBytes();
            }
        }
        DES des = new DES(Mode.CTS, Padding.PKCS5Padding, key.getBytes(), ivB);
        return des.encryptHex(rawPassword);
    }

    public String decode(String encodedPassword) {
        return decodeStr(encodedPassword, null, this.key);
    }

    public String decodeWithIv(String encodedPassword, String iv) {
        return decodeStr(encodedPassword, iv, this.key);
    }

    public static String decodeWithKey(String encodedPassword, String key) {
        return decodeStr(encodedPassword, null, key);
    }

    public static String decodeStr(String encodedPassword, String iv, String key) {
        if (StrUtil.isBlank(encodedPassword)) {
            return null;
        }
        byte[] ivB = null;
        if (null != iv) {
            int size = iv.length();
            if (size >= 8) {
                ivB = iv.substring(0, 8).getBytes();
            } else {
                ivB = StrUtil.fill(iv, '0', 8, false).getBytes();
            }
        }
        DES des = new DES(Mode.CTS, Padding.PKCS5Padding, key.getBytes(), ivB);
        return des.decryptStr(encodedPassword);
    }

    public boolean matches(String rawPassword, String encodedPassword) {
        return matchesStr(rawPassword, encodedPassword, null, this.key);
    }

    public boolean matchesWithIv(String rawPassword, String encodedPassword, String iv) {
        return matchesStr(rawPassword, encodedPassword, iv, this.key);
    }

    public static boolean matchesWithKey(String rawPassword, String encodedPassword, String key) {
        return matchesStr(rawPassword, encodedPassword, null, key);
    }

    public static boolean matchesStr(String rawPassword, String encodedPassword, String iv, String key) {
        return decodeStr(encodedPassword, iv, key).equals(rawPassword);
    }

}
