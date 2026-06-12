package com.github.houbb.nlp.hanzi.similar.constant;

public final class HanziVectorConst {

    private HanziVectorConst(){}

    public static final int SIJIAO_HASH_DIM = 16;

    public static final int STROKE_NORM_DIM = 1;

    public static final int STRUCTURE_ONEHOT_DIM = 14;

    public static final int BUSHOU_HASH_DIM = 32;

    public static final int SHENGMU_ONEHOT_DIM = 23;

    public static final int YUNMU_ONEHOT_DIM = 24;

    public static final int TOTAL_DIM = SIJIAO_HASH_DIM
            + STROKE_NORM_DIM
            + STRUCTURE_ONEHOT_DIM
            + BUSHOU_HASH_DIM
            + SHENGMU_ONEHOT_DIM
            + YUNMU_ONEHOT_DIM;

    public static final int SIJIAO_START = 0;
    public static final int SIJIAO_END = SIJIAO_START + SIJIAO_HASH_DIM;

    public static final int STROKE_START = SIJIAO_END;
    public static final int STROKE_END = STROKE_START + STROKE_NORM_DIM;

    public static final int STRUCTURE_START = STROKE_END;
    public static final int STRUCTURE_END = STRUCTURE_START + STRUCTURE_ONEHOT_DIM;

    public static final int BUSHOU_START = STRUCTURE_END;
    public static final int BUSHOU_END = BUSHOU_START + BUSHOU_HASH_DIM;

    public static final int SHENGMU_START = BUSHOU_END;
    public static final int SHENGMU_END = SHENGMU_START + SHENGMU_ONEHOT_DIM;

    public static final int YUNMU_START = SHENGMU_END;
    public static final int YUNMU_END = YUNMU_START + YUNMU_ONEHOT_DIM;

    public static final int MAX_STROKE_COUNT = 51;

    public static final double DEFAULT_UNKNOWN_VALUE = 0.0;

}
