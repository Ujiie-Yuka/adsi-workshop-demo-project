package com.example.attendance.attendance.dto;

import jakarta.validation.constraints.Size;

public record MemoRequest(
    @Size(max = 200, message = "備考は200文字以内で入力してください")
    String memo
) {
}
