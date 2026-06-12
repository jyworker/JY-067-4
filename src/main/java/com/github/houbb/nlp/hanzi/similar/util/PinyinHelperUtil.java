package com.github.houbb.nlp.hanzi.similar.util;

import com.github.houbb.heaven.util.lang.StringUtil;
import com.github.houbb.pinyin.util.PinyinHelper;

import java.util.*;

public final class PinyinHelperUtil {

    private PinyinHelperUtil(){}

    private static final Set<String> SHENGMU_SET = new LinkedHashSet<>(Arrays.asList(
            "zh", "ch", "sh", "b", "p", "m", "f", "d", "t", "n", "l",
            "g", "k", "h", "j", "q", "x", "r", "z", "c", "s", "y", "w"
    ));

    private static final Set<String> YUNMU_SET = new LinkedHashSet<>(Arrays.asList(
            "ang", "eng", "ing", "ong", "ai", "ei", "ui", "ao", "ou", "iu",
            "ie", "ve", "er", "an", "en", "in", "un", "vn", "a", "o", "e",
            "i", "u", "v"
    ));

    private static final Map<String, Integer> SHENGMU_INDEX_MAP;
    private static final Map<String, Integer> YUNMU_INDEX_MAP;

    static {
        SHENGMU_INDEX_MAP = new HashMap<>();
        int index = 0;
        for (String s : SHENGMU_SET) {
            SHENGMU_INDEX_MAP.put(s, index++);
        }

        YUNMU_INDEX_MAP = new HashMap<>();
        index = 0;
        for (String s : YUNMU_SET) {
            YUNMU_INDEX_MAP.put(s, index++);
        }
    }

    public static int shengmuSize() {
        return SHENGMU_SET.size();
    }

    public static int yunmuSize() {
        return YUNMU_SET.size();
    }

    public static String getShengmu(final String hanzi) {
        String pinyin = toPlainPinyin(hanzi);
        if (StringUtil.isEmpty(pinyin)) {
            return StringUtil.EMPTY;
        }

        for (String sm : SHENGMU_SET) {
            if (pinyin.startsWith(sm)) {
                return sm;
            }
        }
        return StringUtil.EMPTY;
    }

    public static String getYunmu(final String hanzi) {
        String pinyin = toPlainPinyin(hanzi);
        if (StringUtil.isEmpty(pinyin)) {
            return StringUtil.EMPTY;
        }

        String shengmu = getShengmu(hanzi);
        String yunmuPart = pinyin.substring(shengmu.length());

        for (String ym : YUNMU_SET) {
            if (yunmuPart.equals(ym)) {
                return ym;
            }
        }

        if (StringUtil.isEmpty(yunmuPart)) {
            for (String ym : YUNMU_SET) {
                if (pinyin.equals(ym)) {
                    return ym;
                }
            }
        }

        return yunmuPart;
    }

    public static int getShengmuIndex(final String hanzi) {
        String shengmu = getShengmu(hanzi);
        return SHENGMU_INDEX_MAP.getOrDefault(shengmu, -1);
    }

    public static int getYunmuIndex(final String hanzi) {
        String yunmu = getYunmu(hanzi);
        return YUNMU_INDEX_MAP.getOrDefault(yunmu, -1);
    }

    private static String toPlainPinyin(final String hanzi) {
        String pinyin = PinyinHelper.toPinyin(hanzi, com.github.houbb.pinyin.constant.enums.PinyinStyleEnum.NORMAL);
        return pinyin != null ? pinyin.trim() : StringUtil.EMPTY;
    }

    public static Set<String> getAllShengmu() {
        return Collections.unmodifiableSet(SHENGMU_SET);
    }

    public static Set<String> getAllYunmu() {
        return Collections.unmodifiableSet(YUNMU_SET);
    }

}
