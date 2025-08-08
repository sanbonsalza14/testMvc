package com.example.testMvc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode

public class ItemDto {
    private String itemName;
    private String itemDetail;
    private Integer price;
    private LocalDateTime regTime;


}
