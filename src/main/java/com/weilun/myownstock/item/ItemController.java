package com.weilun.myownstock.item;

import com.weilun.myownstock.common.logging.LogExecutionTime;
import com.weilun.myownstock.item.dto.CreateItemReq;
import com.weilun.myownstock.item.dto.ItemRes;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    @LogExecutionTime
    @ResponseStatus(HttpStatus.CREATED)
    public ItemRes createStorage(@Valid @RequestBody CreateItemReq req) {
        return itemService.createItem(req);
    }

}
