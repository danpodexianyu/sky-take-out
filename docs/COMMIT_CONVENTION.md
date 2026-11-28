# COMMIT_CONVENTION.md
> 项目 Git 提交规范，遵循 [Conventional Commits](https://www.conventionalcommits.org/) 约定式提交，用于统一团队提交信息、自动生成变更日志、版本管理。

## 1. 提交消息格式


| type     | description                                                         |
| -------- | ------------------------------------------------------------ |
| feat     | 新功能（feature）                                            |
| fix      | bug 修复                                                     |
| docs     | 文档修改，注释、README                                       |
| style    | 代码格式调整，不影响逻辑（空格、格式化、分号）               |
| refactor | 代码重构，既不新增功能也不修 bug                             |
| perf     | 性能优化                                                     |
| test     | 新增 / 修改测试用例                                          |
| chore    | 构建流程、工具、依赖、脚手架配置调整（mvn、docker、ci、依赖升级） |
| revert   | 回滚某次提交                                                 |
