# メモ（備考）欄機能 — 設計

## DB 変更

```sql
-- V5__add_memo_to_attendance_records.sql
ALTER TABLE attendance_records ADD COLUMN memo VARCHAR(200);
```

## API

### 新規: PUT /api/attendance/memo

- 認証: 本人のみ
- 条件: 当日の勤怠レコードが存在し、clock_out が NULL（勤務中）
- リクエスト: `{ "memo": "string (max 200)" }`
- レスポンス: 200 + 更新後のレコード / 404 (レコードなし) / 400 (退勤済み)

### 既存 API レスポンス変更

以下のレスポンス DTO に `memo: string | null` を追加:
- TodayStatusResponse → records 内
- AttendanceHistoryResponse → records 内
- TeamMemberSummaryResponse
- MonthlyReportResponse → records 内

## Frontend

- ClockButtons.tsx: ステータスが CLOCKED_IN のとき備考テキストエリア + 保存ボタン表示
- TodayRecords.tsx: 打刻記録にメモ列追加
- history ページ / team ページ / reports ページ: メモ列追加
