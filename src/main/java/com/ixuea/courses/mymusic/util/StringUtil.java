package com.ixuea.courses.mymusic.util;

import java.util.ArrayList;
import java.util.List;

/**
 * 字符串相关工具类。
 */
public class StringUtil {

    private static final String REGEX_PHONE = "^(13[0-9]|14[579]|15[0-3,5-9]|16[6]|17[0135678]|18[0-9]|19[89])\\d{8}$";
    private static final String REGEX_EMAIL = "^([a-z0-9_\\.-]+)@([\\da-z\\.-]+)\\.([a-z\\.]{2,6})$";

    /**
     * 是否是手机号
     *
     * @param value 待判断字符串
     * @return 是否匹配手机号格式
     */
    public static boolean isPhone(String value) {
        return value.matches(REGEX_PHONE);
    }

    /**
     * 是否是邮箱
     *
     * @param value 待判断字符串
     * @return 是否匹配邮箱格式
     */
    public static boolean isEmail(String value) {
        return value.matches(REGEX_EMAIL);
    }

    /**
     * 是否符合密码格式
     *
     * @param value 待判断字符串
     * @return 是否符合密码长度要求
     */
    public static boolean isPassword(String value) {
        return value.length() >= 6 && value.length() <= 15;
    }

    /**
     * 是否符合昵称格式
     *
     * @param value 待判断字符串
     * @return 是否符合昵称长度要求
     */
    public static boolean isNickname(String value) {
        return value.length() >= 2 && value.length() <= 10;
    }

    /**
     * 是否符合验证码格式
     *
     * @param value 待判断字符串
     * @return 是否符合验证码长度要求
     */
    public static boolean isCode(String value) {
        return value.length() == 4;
    }

    /**
     * 将一行字符串拆分为单个字。
     *
     * @param data 原始字符串
     * @return 单字数组
     */
    public static String[] words(String data) {
        List<String> results = new ArrayList<>();
        char[] chars = data.toCharArray();

        for (char c : chars) {
            results.add(String.valueOf(c));
        }

        return results.toArray(new String[results.size()]);
    }

    /**
     * 给用户 id 添加占位字符。
     *
     * @param data 用户 id
     * @return 添加占位后的用户 id
     */
    public static String wrapperUserId(String data) {
        return "100" + data;
    }

    /**
     * 去除用户 id 占位符。
     *
     * @param data 带占位符的用户 id
     * @return 原始用户 id
     */
    public static String unwrapUserId(String data) {
        return data.substring(3);
    }

    /**
     * 格式化消息数量。
     *
     * @param data 消息数
     * @return 格式化后的消息数
     */
    public static String formatMessageCount(int data) {
        if (data > 99) {
            return "99+";
        }

        return String.valueOf(data);
    }

    /**
     * 截断字符串，超过 maxLength 时添加省略号。
     *
     * @param value 原始字符串
     * @param maxLength 最大长度，不含省略号
     * @return 截断后的字符串
     */
    public static String truncate(String value, int maxLength) {
        if (value == null) return "";
        if (maxLength <= 0) return "...";
        if (value.length() <= maxLength) return value;
        return value.substring(0, maxLength) + "...";
    }

    /**
     * 将秒数格式化为 mm:ss 字符串，用于音乐播放时间显示。
     *
     * @param seconds 总秒数，负数会按 0 处理
     * @return 格式化时间，如 "03:45"
     */
    public static String formatDuration(int seconds) {
        if (seconds < 0) seconds = 0;
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }

    public static String classify(int score) {
        if (score >= 90) {
            return "A";
        }
        if (score >= 70) {
            return "B";
        }
        return "C";
    }

    /**
     * 给播放时长打个标签，用于多仓库增量覆盖率验证：只在主工程调用一个分支，
     * 故意不覆盖另外两个分支，验证组件自己的增量覆盖率能正确反映"只测了部分分支"。
     *
     * @param seconds 总秒数
     * @return "short" / "medium" / "long"
     */
    public static String durationLabel(int seconds) {
        if (seconds < 60) {
            return "short";
        }
        if (seconds < 300) {
            return "medium";
        }
        return "long";
    }
}
