# MyOwnStock

家用庫存管理系統的後端 API。管理冰箱、櫥櫃等儲藏區裡的食材與日用品，家人之間可以依權限共用。

這是個人練習專案，重點放在身分驗證、權限控管與資料庫版本管理的實作。

## 技術棧

| 類別 | 使用 |
| --- | --- |
| 語言與框架 | Java 25、Spring Boot 4、Spring Security、Spring Data JPA / Hibernate |
| 資料庫 | PostgreSQL 17、Flyway |
| 驗證 | JWT（jjwt） |
| 其他 | Spring AOP、Bean Validation、Docker Compose |
| 快取 | Redis 8（已加入開發環境，快取功能開發中） |

## 快速啟動

### 需要的環境

- JDK 25
- Docker（啟動時會自動跑 `compose.yaml`，建立 PostgreSQL 與 Redis，不需要手動 `docker compose up`）

### 啟動

```bash
git clone https://github.com/Wei-Lun272/my-own-stock.git
cd my-own-stock

# JWT 簽章金鑰只從環境變數讀取，不寫在設定檔裡
export JWT_SECRET=$(openssl rand -base64 32)

./mvnw spring-boot:run
```

使用 IntelliJ 的話，在 Run Configuration 的 Environment variables 設定 `JWT_SECRET` 即可。

資料表由 Flyway 在啟動時自動建立（`src/main/resources/db/migration`）。

### 執行測試

```bash
./mvnw verify
```

測試使用 `test` profile，會同樣啟動 Docker Compose，並使用測試專用的 JWT 金鑰，所以執行前要先開啟 Docker。

## API 一覽

除了 `/api/auth/**` 以外，所有 API 都需要在 `Authorization` 標頭帶上 `Bearer <access token>`。

| 方法 | 路徑 | 說明 | 需要登入 |
| --- | --- | --- | --- |
| POST | `/api/auth/register` | 註冊 | 否 |
| POST | `/api/auth/login` | 登入，取得 Access Token 與 Refresh Token | 否 |
| POST | `/api/auth/refresh` | 用 Refresh Token 換發新的一組 Token | 否 |
| POST | `/api/auth/logout` | 登出，撤銷 Refresh Token | 否 |
| GET | `/api/users/me` | 目前登入的使用者 | 是 |
| POST | `/api/households` | 建立家庭 | 是 |
| POST | `/api/storages` | 建立儲藏區 | 是 |
| GET | `/api/storages` | 列出自己看得到的儲藏區 | 是 |
| GET | `/api/storages/{storageId}` | 查詢單一儲藏區 | 是 |
| POST | `/api/items` | 在儲藏區新增物品，並記錄價格 | 是 |

請求與回應的欄位定義在各功能的 `dto` 套件中。

## 設計重點

### JWT 驗證與 Refresh Token 輪替

- **Access Token**：有效 15 分鐘，由自訂的 Filter 驗證。過期時，自訂的 `AuthenticationEntryPoint` 回傳 401 與錯誤碼 `token_expired`，讓前端知道該換發，而不是重新登入。
- **Refresh Token**：有效 14 天，資料庫只存 SHA-256 雜湊，不存原文。
- **輪替**：每次換發都會撤銷舊的 Refresh Token、發一個新的。
- **重複使用偵測**：已撤銷的 Refresh Token 又被拿來換發，代表 Token 可能外流，此時撤銷該使用者的全部 Refresh Token。這個撤銷用 `noRollbackFor` 確保不會因為後續拋出的例外而被交易回滾。
- **登出是冪等的**：只撤銷還有效的 Token；重複登出、或帶不存在的 Token 登出都不會報錯，一律回 204。

### 權限模型

- 使用者可以建立家庭，成員角色分為 `MANAGE` 與 `MEMBER`。
- 儲藏區可以透過家庭成員身分共用，也可以直接授權給個人，授權等級同樣分為 `MANAGE` 與 `MEMBER`。
- 「使用者看得到哪些儲藏區」用單一 JPQL 查詢判斷（`EXISTS` 子查詢 + `JOIN FETCH`），避免 N+1。
- **看不到的資源一律回 404**，不回 403，不讓外人從錯誤碼推測資源是否存在。所有依 id 存取的 API 都會先確認權限，避免 IDOR（直接改 id 存取他人資料）。

### 資料庫版本管理

- 資料表結構全部由 Flyway migration 管理。
- JPA 設定 `ddl-auto: validate`：Hibernate 不會自動改資料表，只在啟動時檢查 Entity 與資料表是否一致，不一致就啟動失敗。
- 關閉 `open-in-view`，資料庫連線不會被拉長到整個 HTTP 請求。

### 其他

- 以功能分套件（`auth`、`user`、`household`、`storage`、`item`），同一個功能的 Controller、Service、Entity、Repository 放在一起。
- 以 `@RestControllerAdvice` 統一錯誤回應格式。
- 以自訂註解 `@LogExecutionTime` 搭配 AOP 記錄方法執行時間。

## 規劃中

以下功能尚未完成：

- 以 Redis 快取條碼查詢結果
- 服務層與 API 的自動化測試（Testcontainers）
- 分類與單位的管理 API（管理員角色）
