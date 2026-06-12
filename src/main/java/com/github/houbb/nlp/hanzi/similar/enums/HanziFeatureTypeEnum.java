package com.github.houbb.nlp.hanzi.similar.enums;

public enum HanziFeatureTypeEnum {

    SIJIAO_HASH("四角编码哈希特征"),
    STROKE_NORMALIZED("笔画数归一化特征"),
    STRUCTURE_ONEHOT("结构类型独热编码特征"),
    BUSHOU_HASH("部首编码哈希特征"),
    SHENGMU_ONEHOT("拼音声母独热编码特征"),
    YUNMU_ONEHOT("拼音韵母独热编码特征");

    private final String desc;

    HanziFeatureTypeEnum(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

}
