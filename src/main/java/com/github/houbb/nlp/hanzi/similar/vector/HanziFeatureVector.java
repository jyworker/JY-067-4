package com.github.houbb.nlp.hanzi.similar.vector;

import com.github.houbb.nlp.hanzi.similar.constant.HanziVectorConst;

import java.util.Arrays;

public class HanziFeatureVector {

    private final String hanzi;
    private final double[] vector;
    private final String sijiao;
    private final int strokeCount;
    private final String structure;
    private final String bushou;
    private final String shengmu;
    private final String yunmu;

    public HanziFeatureVector(String hanzi, double[] vector,
                              String sijiao, int strokeCount,
                              String structure, String bushou,
                              String shengmu, String yunmu) {
        this.hanzi = hanzi;
        this.vector = vector;
        this.sijiao = sijiao;
        this.strokeCount = strokeCount;
        this.structure = structure;
        this.bushou = bushou;
        this.shengmu = shengmu;
        this.yunmu = yunmu;
    }

    public String getHanzi() {
        return hanzi;
    }

    public double[] getVector() {
        return vector;
    }

    public double[] getSijiaoHashVector() {
        return Arrays.copyOfRange(vector, HanziVectorConst.SIJIAO_START, HanziVectorConst.SIJIAO_END);
    }

    public double getStrokeNormalized() {
        return vector[HanziVectorConst.STROKE_START];
    }

    public double[] getStructureOneHot() {
        return Arrays.copyOfRange(vector, HanziVectorConst.STRUCTURE_START, HanziVectorConst.STRUCTURE_END);
    }

    public double[] getBushouHashVector() {
        return Arrays.copyOfRange(vector, HanziVectorConst.BUSHOU_START, HanziVectorConst.BUSHOU_END);
    }

    public double[] getShengmuOneHot() {
        return Arrays.copyOfRange(vector, HanziVectorConst.SHENGMU_START, HanziVectorConst.SHENGMU_END);
    }

    public double[] getYunmuOneHot() {
        return Arrays.copyOfRange(vector, HanziVectorConst.YUNMU_START, HanziVectorConst.YUNMU_END);
    }

    public String getSijiao() {
        return sijiao;
    }

    public int getStrokeCount() {
        return strokeCount;
    }

    public String getStructure() {
        return structure;
    }

    public String getBushou() {
        return bushou;
    }

    public String getShengmu() {
        return shengmu;
    }

    public String getYunmu() {
        return yunmu;
    }

    public int getDimension() {
        return HanziVectorConst.TOTAL_DIM;
    }

    @Override
    public String toString() {
        return "HanziFeatureVector{" +
                "hanzi='" + hanzi + '\'' +
                ", sijiao='" + sijiao + '\'' +
                ", strokeCount=" + strokeCount +
                ", structure='" + structure + '\'' +
                ", bushou='" + bushou + '\'' +
                ", shengmu='" + shengmu + '\'' +
                ", yunmu='" + yunmu + '\'' +
                ", vector=" + Arrays.toString(vector) +
                '}';
    }

}
