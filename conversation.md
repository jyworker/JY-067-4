# 汉字多维特征向量化模块设计

> **Workspace:** /home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-4

---

**User**

设计一个「汉字多维特征向量化」模块，将每个汉字映射为一个固定维度向量，向量各分量分别表示四角编码 hash、笔画数归一化值、结构类型 one-hot、部首编码、拼音声母韵母编码。要求向量可用于下游机器学习模型的输入特征。

**Assistant**

我来帮你设计这个汉字多维特征向量化模块。首先让我查看当前项目结构，了解代码环境。

很好，这是一个Java汉字处理项目，已经包含了所需的资源文件。让我查看现有代码结构和资源文件格式。


让我查看现有数据加载类和拼音相关实现，了解项目编码风格。


让我查看更多现有代码，了解结构类型定义和拼音API的使用。




让我查看拼音库API和结构类型的完整分布。






让我重新统计部首数量，并查看拼音库的API文档。




让我探索拼音库的可用API，并获取部首列表。








让我编译并运行测试来查看拼音库API。









现在我已充分了解项目结构。让我创建实现计划并开始开发。












好的，笔画数最大为51。现在开始实现。首先创建拼音工具类和声母韵母解析。


















现在创建特征枚举类和向量化核心类。
























现在创建特征类型枚举和向量结果对象。




























现在创建核心的向量化类。


























现在创建测试类。首先查看现有测试类的写法。



























现在创建测试类。




























现在编译并运行测试来验证功能。






























所有测试都通过了！让我再运行诊断检查确保代码质量。



























完美！所有工作已完成。以下是「汉字多维特征向量化」模块的完整设计与实现总结：

---

## 一、模块架构设计

### 向量总维度：110 维

| 特征类型 | 维度 | 起止索引 | 编码方式 |
|---------|------|---------|---------|
| 四角编码哈希 | 16 | [0-15] | 位哈希编码 |
| 笔画数归一化 | 1 | [16] | 线性归一化 [0,1] |
| 结构类型独热 | 14 | [17-30] | One-Hot 编码 |
| 部首哈希 | 32 | [31-62] | Hash 编码 |
| 声母独热 | 23 | [63-85] | One-Hot 编码 |
| 韵母独热 | 24 | [86-109] | One-Hot 编码 |

---

## 二、核心文件清单

### 1. 常量定义
[HanziVectorConst.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-4/src/main/java/com/github/houbb/nlp/hanzi/similar/constant/HanziVectorConst.java)
- 定义各特征维度大小、起止位置
- 最大笔画数（51）用于归一化

### 2. 特征类型枚举
[HanziFeatureTypeEnum.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-4/src/main/java/com/github/houbb/nlp/hanzi/similar/enums/HanziFeatureTypeEnum.java)
- 六种特征类型的语义化描述

### 3. 拼音工具类
[PinyinHelperUtil.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-4/src/main/java/com/github/houbb/nlp/hanzi/similar/util/PinyinHelperUtil.java)
- **声母解析**：23个声母（zh, ch, sh, b, p, m, f...）
- **韵母解析**：24个韵母（ang, eng, ing, ong, ai, ei...）
- 基于 `PinyinHelper` 库实现拼音无声调化

### 4. 向量结果对象
[HanziFeatureVector.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-4/src/main/java/com/github/houbb/nlp/hanzi/similar/vector/HanziFeatureVector.java)
- 封装原始特征（四角编码、笔画数、结构、部首、声母、韵母）
- 提供各分段向量的便捷获取方法

### 5. 向量化核心类
[HanziVectorizer.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-067/JY-067-4/src/main/java/com/github/houbb/nlp/hanzi/similar/vector/HanziVectorizer.java)

#### 核心编码算法：

**1. 四角编码哈希**
```java
// 将5位四角编码通过位运算映射到16维空间
hash = hash * 31 + c;
vector[i] = ((hash >>> i) & 1) == 1 ? 1.0 : 0.0;
```

**2. 笔画数归一化**
```java
normalized = (double) strokeCount / MAX_STROKE_COUNT;  // /51
```

**3. 结构类型 One-Hot**
- 14种结构类型（0-13），对应位置设为1

**4. 部首哈希编码**
- 264个部首通过 Hash 映射到32维空间

**5. 声母/韵母 One-Hot**
- 23个声母 × 24个韵母，各位置设为1

---

## 三、使用示例

```java
HanziVectorizer vectorizer = new HanziVectorizer();

// 单个汉字向量化
HanziFeatureVector result = vectorizer.vectorize("中");
double[] fullVector = result.getVector();  // 110维完整向量

// 获取各分段向量
double[] sijiaoHash = result.getSijiaoHashVector();  // 16维
double strokeNorm = result.getStrokeNormalized();     // 标量
double[] structureHot = result.getStructureOneHot();  // 14维
double[] bushouHash = result.getBushouHashVector();   // 32维
double[] shengmuHot = result.getShengmuOneHot();      // 23维
double[] yunmuHot = result.getYunmuOneHot();          // 24维

// 批处理
List<double[]> batchVecs = vectorizer.vectorizeBatch(
    Arrays.asList("中", "国", "人")
);
```

---

## 四、测试验证结果

**18 个测试全部通过**（Tests run: 18, Failures: 0, Errors: 0）

### 输出示例（"好"字的向量）：
```
总维度: 110
四角编码哈希  [0-15]:  [0,0,1,0,1,0,1,0,0,0,0,0,1,0,0,1]
笔画数归一化  [16]:     0.1176  (6画 ÷ 51)
结构one-hot   [17-30]:  [0,1,0,0,0,0,0,0,0,0,0,0,0,0]  (结构类型1)
部首哈希      [31-62]:  [0,0,...1...0,0]  (部首"女"哈希到索引19)
声母one-hot   [63-85]:  [0,...1...0]  (声母"h"索引13)
韵母one-hot   [86-109]: [0,...1...0]  (韵母"ao"索引7)
```

---

## 五、设计要点

1. **面向下游机器学习**：所有分量均为数值型（0/1或连续值），可直接输入模型
2. **鲁棒性**：缺失特征自动填充0，无效输入抛出`IllegalArgumentException`
3. **确定性**：同一汉字多次向量化结果完全一致
4. **区分度**：不同汉字向量差异显著
5. **复用现有资源**：基于项目已有2万汉字的四角、笔画、结构、部首数据
6. **编码风格一致**：遵循项目现有单例模式、工具类风格

---

