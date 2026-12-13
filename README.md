# 最大数 · 持续集成

用 `(y + x).compareTo(x + y)` 确定两个非负整数的相对顺序，避免拼接结果转回定长整数时造成溢出。全零输入只返回一个 0。

使用 JDK 17 或更高版本和 Maven 3.9，在本目录执行 `mvn -B test`。测试包括公共前缀、全零、溢出和 3,905 组小规模数组的全排列对照。GitHub Actions 在 push 和 pull_request 时重复执行测试。
