package com.github.houbb.nlp.hanzi.similar.vector;

import com.github.houbb.heaven.support.instance.impl.Instances;
import com.github.houbb.heaven.util.lang.StringUtil;
import com.github.houbb.nlp.hanzi.similar.api.IHanziData;
import com.github.houbb.nlp.hanzi.similar.constant.HanziVectorConst;
import com.github.houbb.nlp.hanzi.similar.support.data.BihuashuData;
import com.github.houbb.nlp.hanzi.similar.support.data.BushouData;
import com.github.houbb.nlp.hanzi.similar.support.data.JiegouData;
import com.github.houbb.nlp.hanzi.similar.support.data.SijiaoData;
import com.github.houbb.nlp.hanzi.similar.util.PinyinHelperUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class HanziVectorizer {

    private final IHanziData<String> sijiaoData;
    private final IHanziData<Integer> bihuashuData;
    private final IHanziData<String> jiegouData;
    private final IHanziData<String> bushouData;

    public HanziVectorizer() {
        this.sijiaoData = Instances.singleton(SijiaoData.class);
        this.bihuashuData = Instances.singleton(BihuashuData.class);
        this.jiegouData = Instances.singleton(JiegouData.class);
        this.bushouData = Instances.singleton(BushouData.class);
    }

    public HanziFeatureVector vectorize(final String hanzi) {
        if (StringUtil.isEmpty(hanzi) || hanzi.length() != 1) {
            throw new IllegalArgumentException("Input must be a single Chinese character");
        }

        double[] vector = new double[HanziVectorConst.TOTAL_DIM];

        String sijiao = encodeSijiao(hanzi);
        int strokeCount = getStrokeCount(hanzi);
        String structure = getStructure(hanzi);
        String bushou = getBushou(hanzi);
        String shengmu = PinyinHelperUtil.getShengmu(hanzi);
        String yunmu = PinyinHelperUtil.getYunmu(hanzi);

        fillSijiaoHash(vector, sijiao);
        fillStrokeNormalized(vector, strokeCount);
        fillStructureOneHot(vector, structure);
        fillBushouHash(vector, bushou);
        fillShengmuOneHot(vector, shengmu);
        fillYunmuOneHot(vector, yunmu);

        return new HanziFeatureVector(hanzi, vector, sijiao, strokeCount, structure, bushou, shengmu, yunmu);
    }

    public double[] vectorizeToArray(final String hanzi) {
        return vectorize(hanzi).getVector();
    }

    public List<double[]> vectorizeBatch(final List<String> hanziList) {
        double[][] result = new double[hanziList.size()][];
        for (int i = 0; i < hanziList.size(); i++) {
            result[i] = vectorizeToArray(hanziList.get(i));
        }
        return Arrays.asList(result);
    }

    private String encodeSijiao(String hanzi) {
        Map<String, String> map = sijiaoData.dataMap();
        return map.getOrDefault(hanzi, StringUtil.EMPTY);
    }

    private int getStrokeCount(String hanzi) {
        Map<String, Integer> map = bihuashuData.dataMap();
        return map.getOrDefault(hanzi, 0);
    }

    private String getStructure(String hanzi) {
        Map<String, String> map = jiegouData.dataMap();
        return map.getOrDefault(hanzi, StringUtil.EMPTY);
    }

    private String getBushou(String hanzi) {
        Map<String, String> map = bushouData.dataMap();
        return map.getOrDefault(hanzi, StringUtil.EMPTY);
    }

    private void fillSijiaoHash(double[] vector, String sijiao) {
        int dim = HanziVectorConst.SIJIAO_HASH_DIM;
        if (StringUtil.isEmpty(sijiao)) {
            Arrays.fill(vector, HanziVectorConst.SIJIAO_START, HanziVectorConst.SIJIAO_END, 0.0);
            return;
        }

        int hash = 0;
        for (char c : sijiao.toCharArray()) {
            hash = hash * 31 + c;
        }

        for (int i = 0; i < dim; i++) {
            int bitPos = hash >>> i;
            vector[HanziVectorConst.SIJIAO_START + i] = (bitPos & 1) == 1 ? 1.0 : 0.0;
        }
    }

    private void fillStrokeNormalized(double[] vector, int strokeCount) {
        double normalized = (strokeCount > 0)
                ? (double) strokeCount / HanziVectorConst.MAX_STROKE_COUNT
                : HanziVectorConst.DEFAULT_UNKNOWN_VALUE;
        vector[HanziVectorConst.STROKE_START] = normalized;
    }

    private void fillStructureOneHot(double[] vector, String structure) {
        if (StringUtil.isEmpty(structure)) {
            return;
        }

        try {
            int structIndex = Integer.parseInt(structure);
            if (structIndex >= 0 && structIndex < HanziVectorConst.STRUCTURE_ONEHOT_DIM) {
                vector[HanziVectorConst.STRUCTURE_START + structIndex] = 1.0;
            }
        } catch (NumberFormatException e) {
            // ignore
        }
    }

    private void fillBushouHash(double[] vector, String bushou) {
        int dim = HanziVectorConst.BUSHOU_HASH_DIM;
        if (StringUtil.isEmpty(bushou)) {
            Arrays.fill(vector, HanziVectorConst.BUSHOU_START, HanziVectorConst.BUSHOU_END, 0.0);
            return;
        }

        int hash = 0;
        for (char c : bushou.toCharArray()) {
            hash = hash * 31 + c;
        }
        int positiveHash = (hash & 0x7fffffff) % dim;

        for (int i = 0; i < dim; i++) {
            vector[HanziVectorConst.BUSHOU_START + i] = (i == positiveHash) ? 1.0 : 0.0;
        }
    }

    private void fillShengmuOneHot(double[] vector, String shengmu) {
        int index = PinyinHelperUtil.getShengmuIndex(shengmu);
        if (index >= 0 && index < HanziVectorConst.SHENGMU_ONEHOT_DIM) {
            vector[HanziVectorConst.SHENGMU_START + index] = 1.0;
        }
    }

    private void fillYunmuOneHot(double[] vector, String yunmu) {
        int index = PinyinHelperUtil.getYunmuIndex(yunmu);
        if (index >= 0 && index < HanziVectorConst.YUNMU_ONEHOT_DIM) {
            vector[HanziVectorConst.YUNMU_START + index] = 1.0;
        }
    }

}
