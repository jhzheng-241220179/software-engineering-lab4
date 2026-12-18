package com.campustrade.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ProductImageServiceImageContentTest {

    @Test
    void constructorDefensivelyCopiesBytes() {
        byte[] source = {1, 2, 3};

        ProductImageService.ImageContent content =
                new ProductImageService.ImageContent(source, "image/png");

        source[0] = 9;

        assertArrayEquals(
                new byte[]{1, 2, 3},
                content.bytes()
        );
    }

    @Test
    void bytesAccessorReturnsACopy() {
        ProductImageService.ImageContent content =
                new ProductImageService.ImageContent(
                        new byte[]{1, 2, 3},
                        "image/png"
                );

        byte[] firstRead = content.bytes();
        firstRead[0] = 9;

        assertArrayEquals(
                new byte[]{1, 2, 3},
                content.bytes()
        );
    }
}
