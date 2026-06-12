package com.github.houbb.nlp.hanzi.similar.vector;

import com.github.houbb.nlp.hanzi.similar.util.PinyinHelperUtil;
import org.junit.Assert;
import org.junit.Test;

public class PinyinHelperUtilTest {

    @Test
    public void shengmuTest() {
        Assert.assertEquals("zh", PinyinHelperUtil.getShengmu("中"));
        Assert.assertEquals("h", PinyinHelperUtil.getShengmu("好"));
        Assert.assertEquals("m", PinyinHelperUtil.getShengmu("美"));
        Assert.assertEquals("sh", PinyinHelperUtil.getShengmu("是"));
        Assert.assertEquals("", PinyinHelperUtil.getShengmu("爱"));
        Assert.assertEquals("y", PinyinHelperUtil.getShengmu("一"));
        Assert.assertEquals("w", PinyinHelperUtil.getShengmu("五"));
    }

    @Test
    public void yunmuTest() {
        Assert.assertEquals("ong", PinyinHelperUtil.getYunmu("中"));
        Assert.assertEquals("ao", PinyinHelperUtil.getYunmu("好"));
        Assert.assertEquals("ei", PinyinHelperUtil.getYunmu("美"));
        Assert.assertEquals("i", PinyinHelperUtil.getYunmu("是"));
        Assert.assertEquals("ai", PinyinHelperUtil.getYunmu("爱"));
        Assert.assertEquals("i", PinyinHelperUtil.getYunmu("一"));
        Assert.assertEquals("u", PinyinHelperUtil.getYunmu("五"));
    }

    @Test
    public void shengmuIndexTest() {
        int indexZhong = PinyinHelperUtil.getShengmuIndex("中");
        int indexHao = PinyinHelperUtil.getShengmuIndex("好");
        Assert.assertTrue(indexZhong >= 0 && indexZhong < 23);
        Assert.assertTrue(indexHao >= 0 && indexHao < 23);
        Assert.assertNotEquals(indexZhong, indexHao);
    }

    @Test
    public void yunmuIndexTest() {
        int indexZhong = PinyinHelperUtil.getYunmuIndex("中");
        int indexHao = PinyinHelperUtil.getYunmuIndex("好");
        Assert.assertTrue(indexZhong >= 0 && indexZhong < 24);
        Assert.assertTrue(indexHao >= 0 && indexHao < 24);
        Assert.assertNotEquals(indexZhong, indexHao);
    }

    @Test
    public void sizeTest() {
        Assert.assertEquals(23, PinyinHelperUtil.shengmuSize());
        Assert.assertEquals(24, PinyinHelperUtil.yunmuSize());
    }

}
