package com.example.cicddemo.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloTest {
    @Test
    void testHello() {

        String result = "Hello World";

        assertEquals("Hello World", result);
    }
}