package com.github.houbb.nlp.hanzi.similar.vector;

import com.github.houbb.nlp.hanzi.similar.constant.HanziVectorConst;
import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

public class HanziVectorizerTest {

    private final HanziVectorizer vectorizer = new HanziVectorizer();

    @Test
    public void vectorizeTest() {
        HanziFeatureVector result = vectorizer.vectorize("中");

        System.out.println("汉字: " + result.getHanzi());
        System.out.println("四角编码: " + result.getSijiao());
        System.out.println("笔画数: " + result.getStrokeCount());
        System.out.println("结构: " + result.getStructure());
        System.out.println("部首: " + result.getBushou());
        System.out.println("声母: " + result.getShengmu());
        System.out.println("韵母: " + result.getYunmu());
        System.out.println("向量维度: " + result.getDimension());
        System.out.println("完整向量: " + Arrays.toString(result.getVector()));

        Assert.assertEquals("中", result.getHanzi());
        Assert.assertEquals(HanziVectorConst.TOTAL_DIM, result.getDimension());
        Assert.assertEquals(HanziVectorConst.TOTAL_DIM, result.getVector().length);
    }

    @Test
    public void vectorDimensionTest() {
        String[] testChars = {"中", "国", "人", "民", "爱", "好"};
        for (String c : testChars) {
            double[] vec = vectorizer.vectorizeToArray(c);
            Assert.assertEquals(HanziVectorConst.TOTAL_DIM, vec.length);
        }
    }

    @Test
    public void sijiaoHashTest() {
        HanziFeatureVector vec1 = vectorizer.vectorize("中");
        HanziFeatureVector vec2 = vectorizer.vectorize("国");

        double[] hash1 = vec1.getSijiaoHashVector();
        double[] hash2 = vec2.getSijiaoHashVector();

        Assert.assertEquals(HanziVectorConst.SIJIAO_HASH_DIM, hash1.length);
        Assert.assertEquals(HanziVectorConst.SIJIAO_HASH_DIM, hash2.length);

        for (double v : hash1) {
            Assert.assertTrue(v == 0.0 || v == 1.0);
        }
    }

    @Test
    public void strokeNormalizedTest() {
        HanziFeatureVector vec = vectorizer.vectorize("中");
        double strokeNorm = vec.getStrokeNormalized();

        System.out.println("笔画归一化值: " + strokeNorm);
        Assert.assertTrue(strokeNorm > 0.0 && strokeNorm <= 1.0);

        int strokeCount = vec.getStrokeCount();
        double expected = (double) strokeCount / HanziVectorConst.MAX_STROKE_COUNT;
        Assert.assertEquals(expected, strokeNorm, 0.0001);
    }

    @Test
    public void structureOneHotTest() {
        HanziFeatureVector vec = vectorizer.vectorize("中");
        double[] oneHot = vec.getStructureOneHot();

        Assert.assertEquals(HanziVectorConst.STRUCTURE_ONEHOT_DIM, oneHot.length);

        int oneCount = 0;
        for (double v : oneHot) {
            Assert.assertTrue(v == 0.0 || v == 1.0);
            if (v == 1.0) oneCount++;
        }
        Assert.assertEquals(1, oneCount);
    }

    @Test
    public void bushouHashTest() {
        HanziFeatureVector vec = vectorizer.vectorize("中");
        double[] hash = vec.getBushouHashVector();

        Assert.assertEquals(HanziVectorConst.BUSHOU_HASH_DIM, hash.length);

        int oneCount = 0;
        for (double v : hash) {
            Assert.assertTrue(v == 0.0 || v == 1.0);
            if (v == 1.0) oneCount++;
        }
        Assert.assertEquals(1, oneCount);
    }

    @Test
    public void shengmuOneHotTest() {
        HanziFeatureVector vec = vectorizer.vectorize("中");
        double[] oneHot = vec.getShengmuOneHot();

        Assert.assertEquals(HanziVectorConst.SHENGMU_ONEHOT_DIM, oneHot.length);

        int oneCount = 0;
        for (double v : oneHot) {
            Assert.assertTrue(v == 0.0 || v == 1.0);
            if (v == 1.0) oneCount++;
        }
        Assert.assertEquals(1, oneCount);
    }

    @Test
    public void yunmuOneHotTest() {
        HanziFeatureVector vec = vectorizer.vectorize("中");
        double[] oneHot = vec.getYunmuOneHot();

        Assert.assertEquals(HanziVectorConst.YUNMU_ONEHOT_DIM, oneHot.length);

        int oneCount = 0;
        for (double v : oneHot) {
            Assert.assertTrue(v == 0.0 || v == 1.0);
            if (v == 1.0) oneCount++;
        }
        Assert.assertEquals(1, oneCount);
    }

    @Test
    public void vectorizeBatchTest() {
        List<String> chars = Arrays.asList("中", "国", "人");
        List<double[]> vectors = vectorizer.vectorizeBatch(chars);

        Assert.assertEquals(3, vectors.size());
        for (double[] vec : vectors) {
            Assert.assertEquals(HanziVectorConst.TOTAL_DIM, vec.length);
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void invalidInputTest() {
        vectorizer.vectorize("中国");
    }

    @Test
    public void differentCharsDifferentVectorsTest() {
        double[] v1 = vectorizer.vectorizeToArray("中");
        double[] v2 = vectorizer.vectorizeToArray("国");
        double[] v3 = vectorizer.vectorizeToArray("人");

        Assert.assertFalse(Arrays.equals(v1, v2));
        Assert.assertFalse(Arrays.equals(v1, v3));
        Assert.assertFalse(Arrays.equals(v2, v3));
    }

    @Test
    public void sameCharSameVectorTest() {
        double[] v1 = vectorizer.vectorizeToArray("中");
        double[] v2 = vectorizer.vectorizeToArray("中");

        Assert.assertArrayEquals(v1, v2, 0.0001);
    }

    @Test
    public void vectorStructurePrintTest() {
        HanziFeatureVector vec = vectorizer.vectorize("好");

        System.out.println("\n=== 向量各段结构 ===");
        System.out.println("总维度: " + HanziVectorConst.TOTAL_DIM);
        System.out.println("四角编码哈希 [0-" + (HanziVectorConst.SIJIAO_END-1) + "]: " + Arrays.toString(vec.getSijiaoHashVector()));
        System.out.println("笔画数归一化 [" + HanziVectorConst.STROKE_START + "]: " + vec.getStrokeNormalized());
        System.out.println("结构one-hot [" + HanziVectorConst.STRUCTURE_START + "-" + (HanziVectorConst.STRUCTURE_END-1) + "]: " + Arrays.toString(vec.getStructureOneHot()));
        System.out.println("部首哈希 [" + HanziVectorConst.BUSHOU_START + "-" + (HanziVectorConst.BUSHOU_END-1) + "]: " + Arrays.toString(vec.getBushouHashVector()));
        System.out.println("声母one-hot [" + HanziVectorConst.SHENGMU_START + "-" + (HanziVectorConst.SHENGMU_END-1) + "]: " + Arrays.toString(vec.getShengmuOneHot()));
        System.out.println("韵母one-hot [" + HanziVectorConst.YUNMU_START + "-" + (HanziVectorConst.YUNMU_END-1) + "]: " + Arrays.toString(vec.getYunmuOneHot()));
    }

}
