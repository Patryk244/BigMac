package com.kodilla.patterns.builder.bigmac;

import org.junit.jupiter.api.Test;

class BigmacTestSuite {

    @Test
    void createBigMac() {
        Bigmac bigmac = new Bigmac.BigmacBuilder()
                .bun("Regular bun")
                .sauce("sauce for big mac")
                .ingredients("pickles")
                .ingredients("lettuce")
                .ingredients("bacon")
                .build();
        System.out.println("My bigmac: "  + bigmac);
    }
}