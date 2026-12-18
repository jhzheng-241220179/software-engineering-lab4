package com.campustrade.dto;

import java.util.List;

public record TradePageResponse(

        List<TradeListItemResponse> items,

        long total,

        int page,

        int size

) {

    public TradePageResponse {
        items = List.copyOf(items);
    }

    @Override
    public List<TradeListItemResponse> items() {
        return List.copyOf(items);
    }
}