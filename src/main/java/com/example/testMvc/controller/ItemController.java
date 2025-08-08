package com.example.testMvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.testMvc.dto.ItemDto;



import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ItemController {



    @GetMapping("/itemlist")
    public String viewItemList(Model model) {

        List<ItemDto> itemDtoList = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            itemDtoList.add(new ItemDto(
                    "테스트 상품"+ i,
                    "상품 상세 설명입니다  " + i,
                    10000 * i ,
                    LocalDateTime.of(2023, 6, 30, 4, 7, 38)
            ));
        }
        model.addAttribute("items", itemDtoList);
        return "articles/item"; //=> item.thml 템플릿으로 이동
    }
}
