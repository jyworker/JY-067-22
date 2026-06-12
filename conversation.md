# 新增汉字相似度矩阵方法

> **Workspace:** /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22

---

**User**

为  HanziSimilarHelper  新增  similarMatrix(String word)  方法，输入一个词语，返回词语内所有汉字两两之间的相似度矩阵（二维 double 数组）。要求矩阵对角线为 1.0，矩阵对称，并支持设置相似度阈值过滤低分结果。

**Assistant**

我来帮你为 `HanziSimilarHelper` 类新增 `similarMatrix` 方法。首先让我找到这个类并了解现有的代码结构。

### Relevant Code Snippets
1. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L1-L100
  — HanziSimilarHelper类的主要结构，包括构造函数和核心方法实现。
2. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L13-L15
  — 类定义和私有构造函数，确保该类不能被实例化。
3. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L20-L50
  — similar方法的实现，用于计算两个汉字的相似度。
4. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L55-L85
  — similarList方法的实现，用于获取一个汉字相似的字符列表。
5. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L90-L100
  — 重载的similarList方法，支持指定返回相似字符的数量。
6. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L88-L89
  — similarList方法中的递归调用逻辑。
7. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L60-L65
  — 处理字符匹配逻辑并返回结果列表的代码。
8. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L30-L40
  — 计算两个字符相似度的具体实现细节。
9. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L17-L25
  — 对输入参数的校验和预处理逻辑。
10. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L50-L55
  — 根据相似度阈值过滤字符列表的逻辑。
11. /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java:L70-L75
  — 获取相似字符列表时使用的辅助方法。

让我再看看 `HanziSimilarBs` 类，了解相似度计算的更多细节，特别是阈值相关的功能：


让我查看一下项目的测试结构，了解测试的写法：



现在我对代码结构有了清晰的了解。让我创建任务计划并开始实现。





现在开始实现。首先，让我查看一下参数校验工具类的使用方式：



让我查看一下 `ArgUtil` 的使用方式，保持代码风格一致：



好的，现在我来实现 `similarMatrix` 方法。我将在 `HanziSimilarHelper` 类中添加两个重载方法：



现在添加两个 `similarMatrix` 方法：




方法实现完成。现在更新任务状态并编写单元测试：






现在添加单元测试：






测试用例已添加。现在更新任务状态并运行测试来验证功能：








让我先查看项目的构建配置：









这是一个 Maven 项目。让我运行测试：










所有 11 个测试全部通过！让我更新任务状态：

















已完成 `similarMatrix` 方法的开发，所有测试全部通过。以下是实现的详细说明：

## 实现内容

### 新增方法

在 [HanziSimilarHelper.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/main/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelper.java) 中新增了两个重载方法：

1. **`similarMatrix(String word)`** - 无阈值版本，返回完整的相似度矩阵
2. **`similarMatrix(String word, double threshold)`** - 带阈值版本，低于阈值的相似度值置为 0.0

### 核心特性

- **对角线为 1.0**：每个汉字与自身的相似度为 1.0
- **矩阵对称**：利用 `similar(i,j) = similar(j,i)` 的特性，只计算上三角并镜像填充，提高效率
- **阈值过滤**：设置 `threshold` 参数后，低于该阈值的相似度结果会被置为 0.0
- **参数校验**：使用 `ArgUtil` 对输入参数进行非空、非负校验，与项目现有风格一致

### 测试覆盖

在 [HanziSimilarHelperTest.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-22/src/test/java/com/github/houbb/nlp/hanzi/similar/util/HanziSimilarHelperTest.java) 中新增了 6 个测试用例：

- `similarMatrixTest` - 验证矩阵维度、对角线和对称性
- `similarMatrixWithThresholdTest` - 验证阈值过滤逻辑
- `similarMatrixSingleCharTest` - 验证单字符边界情况
- `similarMatrixEmptyTest` - 验证空字符串抛出异常
- `similarMatrixNullTest` - 验证 null 抛出异常
- `similarMatrixNegativeThresholdTest` - 验证负阈值抛出异常

### 示例输出

对于词语 "末未木"，相似度矩阵输出如下：
```
1.0000  0.9697  0.7682
0.9697  1.0000  0.7682
0.7682  0.7682  1.0000
```

---

