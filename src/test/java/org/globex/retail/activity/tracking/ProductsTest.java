package org.globex.retail.activity.tracking;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

public class ProductsTest {

    @Test
    public void testProducts() {
        Products products = new Products();
        String[][] group = products.group();
        Arrays.stream(group).flatMap((Function<String[], Stream<String>>) Arrays::stream).forEach(s -> System.out.println(s));
        for (int i = 0; i < 1000; i++) {
            String product = products.product(group);
            if (product == null) {
                System.out.println("iteration " + i + ": product null");
            }
        }
    }

}
