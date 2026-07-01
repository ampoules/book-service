package com.example.ampouless.dto;

import com.example.ampouless.enums.ReadStatus;
import lombok.Data;

@Data
public class BookUpdateStatusDto {

    private ReadStatus status;
}
