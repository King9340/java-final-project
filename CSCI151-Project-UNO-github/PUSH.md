# 上传到 GitHub

> 建议把仓库设为 **Private**。这是课程作业，公开仓库可能带来学术诚信问题。

## 方式 A：网页上传（不用安装任何工具）

1. 打开 https://github.com/new
2. Repository name 填 `CSCI151-Project-UNO`，选择 **Private**，点 Create repository。
3. 在新仓库页面点 **uploading an existing file**。
4. 把本文件夹里的 `src`、`docs`、`README.md`、`.gitignore` 一起拖进去。
5. Commit message 填 `CSCI 151 Project UNO`，点 **Commit changes**。

## 方式 B：安装 Git 后用命令行

1. 安装 Git：https://git-scm.com/download/win
2. 打开 PowerShell，进入本文件夹：

```bat
cd CSCI151-Project-UNO
git init
git add .
git commit -m "CSCI 151 Project UNO"
git branch -M main
git remote add origin https://github.com/<你的用户名>/CSCI151-Project-UNO.git
git push -u origin main
```

第一次 push 会弹出浏览器让你登录 GitHub。

## 方式 C：GitHub Desktop

1. 安装 GitHub Desktop 并登录。
2. File → Add local repository，选择本文件夹。
3. 点 **Publish repository**，勾选 **Keep this code private**。

## 上传后检查

- 仓库首页能看到 `README.md` 的说明。
- `src/` 下有 16 个 `.java` 文件。
- `docs/代码逐行讲解.md` 能正常打开。
- 仓库是 Private（右上角会显示 Private）。
