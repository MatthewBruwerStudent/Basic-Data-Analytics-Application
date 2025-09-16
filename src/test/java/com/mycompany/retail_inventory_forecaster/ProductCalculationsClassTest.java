package com.mycompany.retail_inventory_forecaster;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class ProductCalculationsClassTest {
    ProductCalculationsClass Calculations = new ProductCalculationsClass();
    
    @BeforeEach
    void setUp() {
        FileHandling.listStockLeft.clear();
        FileHandling.listSellHistory.clear();
        FileHandling.listSellHistory.add(Arrays.asList(6, 2, 14, 10, 10, 5, 4));
        FileHandling.listSellHistory.add(Arrays.asList(1, 3, 5, 3, 6, 8));
    }

    @org.junit.jupiter.api.Test
    public void testNextThreeDaysPredictionPass() {
        double Expected = 5.6875;
        double Actual = Calculations.nextThreeDaysPrediction(0);

        assertEquals(Expected, Actual);
    }
    
    @org.junit.jupiter.api.Test
    public void testNextThreeDaysPredictionFail() {
        double Expected = 13;
        double Actual = Calculations.nextThreeDaysPrediction(1);

        assertNotEquals(Expected, Actual);
    }

    @org.junit.jupiter.api.Test
    public void testAverageOfProductPass() {
        double Expected = 4.333333333333333;
        double Actual = Calculations.averageOfProduct(1);

        assertEquals(Expected, Actual);
    }
    
        @org.junit.jupiter.api.Test
    public void testAverageOfProductFail() {
        double Expected = 7;
        double Actual = Calculations.averageOfProduct(0);

        assertNotEquals(Expected, Actual);
    }

    @org.junit.jupiter.api.Test
    public void testSortArrayListPass() {
        List<Integer> Expected = new ArrayList<>(Arrays.asList(2, 4, 5, 6, 10, 10, 14));
        List<Integer> Actual = Calculations.sortArrayList(FileHandling.listSellHistory.get(0));

        assertEquals(Expected, Actual);
    }
    
        @org.junit.jupiter.api.Test
    public void testSortArrayListFail() {
        List<Integer> Expected = new ArrayList<>(Arrays.asList(1, 3, 3, 5, 8, 6));
        List<Integer> Actual = Calculations.sortArrayList(FileHandling.listSellHistory.get(1));

        assertNotEquals(Expected, Actual);
    }

    @org.junit.jupiter.api.Test
    public void testMedianOfProductPass() {
        double Expected = 4.0;
        double Actual = Calculations.medianOfProduct(FileHandling.listSellHistory.get(1));

        assertEquals(Expected, Actual);
    }
    
        @org.junit.jupiter.api.Test
    public void testMedianOfProductFail() {
        double Expected = 10.0;
        double Actual = Calculations.medianOfProduct(FileHandling.listSellHistory.get(0));

        assertNotEquals(Expected, Actual);
    }

    @org.junit.jupiter.api.Test
    public void testFindAllBiggestPass() {
        List<Integer> Expected = new ArrayList<>(Arrays.asList(2));
        List<Integer> Actual = Calculations.findAllBiggest(FileHandling.listSellHistory.get(0));

        assertEquals(Expected, Actual);
    }
    
        @org.junit.jupiter.api.Test
    public void testFindAllBiggestFail() {
        List<Integer> Expected = new ArrayList<>(Arrays.asList(3));
        List<Integer> Actual = Calculations.findAllBiggest(FileHandling.listSellHistory.get(1));

        assertNotEquals(Expected, Actual);
    }

    @org.junit.jupiter.api.Test
    public void testModusOfProductPass() {
        List<Integer> Expected = new ArrayList<>(Arrays.asList(3));
        List<Integer> Actual = Calculations.modusOfProduct(FileHandling.listSellHistory.get(1));

        assertEquals(Expected, Actual);
    }
    
        @org.junit.jupiter.api.Test
    public void testModusOfProductFail() {
        List<Integer> Expected = new ArrayList<>(Arrays.asList(2));
        List<Integer> Actual = Calculations.modusOfProduct(FileHandling.listSellHistory.get(0));

        assertNotEquals(Expected, Actual);
    }

    @org.junit.jupiter.api.Test
    public void testOrderMoreStockPass() {
        FileHandling.listStockLeft.add(18);

        boolean Expected = false;
        boolean Actual = Calculations.orderMoreStock(0);

        assertEquals(Expected, Actual);
    }
    
        @org.junit.jupiter.api.Test
    public void testOrderMoreStockFail() {
        FileHandling.listStockLeft.add(50);

        boolean Expected = true;
        boolean Actual = Calculations.orderMoreStock(1);

        assertNotEquals(Expected, Actual);
    }
}
