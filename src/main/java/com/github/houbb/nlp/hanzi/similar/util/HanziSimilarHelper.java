package com.github.houbb.nlp.hanzi.similar.util;

import com.github.houbb.heaven.util.common.ArgUtil;
import com.github.houbb.nlp.hanzi.similar.bs.HanziSimilarBs;

import java.util.List;

/**
 * 汉字相似度工具类
 *
 * @author binbin.hou
 * @since 1.0.0
 */
public final class HanziSimilarHelper {

    private HanziSimilarHelper(){}

    /**
     * 默认实例
     * @since 1.4.0
     */
    private static final HanziSimilarBs DEFAULT_INSTANCE = HanziSimilarBs.newInstance().init();

    /**
     * 相似度
     * @param hanziOne 汉字一
     * @param hanziTwo 汉字二
     * @return 结果
     */
    public static double similar(char hanziOne, char hanziTwo) {
        return DEFAULT_INSTANCE.similar(hanziOne, hanziTwo);
    }

    /**
     * 相似的列表
     * @param hanziOne 汉字一
     * @param limit 大小
     * @return 结果
     * @since 1.3.0
     */
    public static List<String> similarList(char hanziOne, int limit) {
        return DEFAULT_INSTANCE.similarList(hanziOne, limit);
    }

    /**
     * 相似的列表
     * @param hanziOne 汉字一
     * @return 结果
     * @since 1.3.0
     */
    public static List<String> similarList(char hanziOne) {
        return similarList(hanziOne, 10);
    }

    /**
     * 相似度矩阵
     * @param word 词语
     * @return 相似度矩阵
     * @since 1.5.0
     */
    public static double[][] similarMatrix(String word) {
        return similarMatrix(word, 0.0);
    }

    /**
     * 相似度矩阵
     * @param word 词语
     * @param threshold 相似度阈值，低于该值的结果将被置为 0.0
     * @return 相似度矩阵
     * @since 1.5.0
     */
    public static double[][] similarMatrix(String word, double threshold) {
        ArgUtil.notEmpty(word, "word");
        ArgUtil.notNegative(threshold, "threshold");

        char[] chars = word.toCharArray();
        int n = chars.length;
        double[][] matrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            matrix[i][i] = 1.0;
            for (int j = i + 1; j < n; j++) {
                double sim = similar(chars[i], chars[j]);
                if (sim < threshold) {
                    sim = 0.0;
                }
                matrix[i][j] = sim;
                matrix[j][i] = sim;
            }
        }

        return matrix;
    }

}
