package com.campustrade.dto;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TradePageResponseTest {

    @Test
    void constructorDefensivelyCopiesItems() {
        List<TradeListItemResponse> source = new ArrayList<>();

        TradePageResponse response =
                new TradePageResponse(source, 0, 1, 10);

        source.add(null);

        assertEquals(0, response.items().size());
    }

    @Test
    void itemsAccessorDoesNotExposeMutableList() {
        TradePageResponse response =
                new TradePageResponse(List.of(), 0, 1, 10);

        assertThrows(
                UnsupportedOperationException.class,
                () -> response.items().add(null)
        );
    }
}
