package com.netflix.discovery.converters;

import org.junit.Assert;
import org.junit.Test;

public class EnumLookupTest {
    
    enum TestEnum {
        VAL_ONE("one"), VAL_TWO("two"), VAL_THREE("three");
        private final String name;
        
        private TestEnum(String name) {
            this.name = name;
        }
    }

    // Aa and BB have the same Arrays.hashCode, so they collide in the lookup
    enum CollidingEnum {
        Aa, BB, zz
    }

    @Test
    public void testLookupWithHashCollision() {
        EnumLookup<CollidingEnum> lookup = new EnumLookup<>(CollidingEnum.class);
        Assert.assertSame(CollidingEnum.Aa, lookup.find("Aa".toCharArray(), 0, 2));
        Assert.assertSame(CollidingEnum.BB, lookup.find("BB".toCharArray(), 0, 2));
        Assert.assertSame(CollidingEnum.zz, lookup.find("zz".toCharArray(), 0, 2));
    }

    @Test
    public void testLookup() {
        EnumLookup<TestEnum> lookup = new EnumLookup<>(TestEnum.class, v->v.name.toCharArray());
        char[] buffer = "zeroonetwothreefour".toCharArray();
        Assert.assertSame(TestEnum.VAL_ONE, lookup.find(buffer, 4, 3));
        Assert.assertSame(TestEnum.VAL_TWO, lookup.find(buffer, 7, 3));
        Assert.assertSame(TestEnum.VAL_THREE, lookup.find(buffer, 10, 5));
    }

}
