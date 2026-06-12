package com.github.houbb.nlp.hanzi.similar.util;

import org.junit.Assert;
import org.junit.Test;

import java.util.List;

/**
 * @author binbin.hou
 * @since 1.0.0
 */
public class HanziSimilarHelperTest {

    @Test
    public void helloTest() {
        double rate1 = HanziSimilarHelper.similar('末', '未');
        System.out.println(rate1);
    }

    @Test
    public void similarTest() {
        double rate1 = HanziSimilarHelper.similar('末', '未');
        double rate2 = HanziSimilarHelper.similar('末', '木');
        double rate3 = HanziSimilarHelper.similar('末', '来');
        double rate4 = HanziSimilarHelper.similar('米', '来');

        System.out.println(rate1);
        System.out.println(rate2);
        System.out.println(rate3);
        System.out.println(rate4);
    }

    @Test
    public void userDefineTest() {
        double rate = HanziSimilarHelper.similar('人', '入');
        System.out.println(rate);
    }

    @Test
    public void test() {
        //[月丷夫马言卂]
        System.out.println(ChaiziHelper.chai("腾讯的微信"));
    }

    @Test
    public void similarListTest() {
        List<String> list = HanziSimilarHelper.similarList('爱');
        Assert.assertEquals("[爰, 爯, 受, 爭, 妥, 憂, 李, 爳, 叐, 雙]", list.toString());
    }

    @Test
    public void similarMatrixTest() {
        double[][] matrix = HanziSimilarHelper.similarMatrix("末未木");

        Assert.assertEquals(3, matrix.length);
        Assert.assertEquals(3, matrix[0].length);

        for (int i = 0; i < 3; i++) {
            Assert.assertEquals(1.0, matrix[i][i], 0.0001);
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Assert.assertEquals(matrix[i][j], matrix[j][i], 0.0001);
            }
        }

        System.out.println("Similarity matrix for 末未木:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%.4f ", matrix[i][j]);
            }
            System.out.println();
        }
    }

    @Test
    public void similarMatrixWithThresholdTest() {
        double[][] fullMatrix = HanziSimilarHelper.similarMatrix("末未木");
        double threshold = 0.5;
        double[][] filteredMatrix = HanziSimilarHelper.similarMatrix("末未木", threshold);

        Assert.assertEquals(3, filteredMatrix.length);
        Assert.assertEquals(3, filteredMatrix[0].length);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == j) {
                    Assert.assertEquals(1.0, filteredMatrix[i][j], 0.0001);
                } else if (fullMatrix[i][j] < threshold) {
                    Assert.assertEquals(0.0, filteredMatrix[i][j], 0.0001);
                } else {
                    Assert.assertEquals(fullMatrix[i][j], filteredMatrix[i][j], 0.0001);
                }
            }
        }

        System.out.println("Filtered similarity matrix (threshold=0.5) for 末未木:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%.4f ", filteredMatrix[i][j]);
            }
            System.out.println();
        }
    }

    @Test
    public void similarMatrixSingleCharTest() {
        double[][] matrix = HanziSimilarHelper.similarMatrix("爱");
        Assert.assertEquals(1, matrix.length);
        Assert.assertEquals(1, matrix[0].length);
        Assert.assertEquals(1.0, matrix[0][0], 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void similarMatrixEmptyTest() {
        HanziSimilarHelper.similarMatrix("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void similarMatrixNullTest() {
        HanziSimilarHelper.similarMatrix(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void similarMatrixNegativeThresholdTest() {
        HanziSimilarHelper.similarMatrix("测试", -0.1);
    }

}
