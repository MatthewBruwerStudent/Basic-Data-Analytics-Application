package com.mycompany.retail_inventory_forecaster;

import java.util.*;

public class ProductCalculationsClass extends CreateGraphClass {

    FileHandling readDataFromStorage = new FileHandling();

    /*
    Calculate then add to StringBuilder:
    Individual Product:
    1. Next 3 day predicitons
    2. Average
    3. Median
    4. Modus
    5. Generate basic graph
    
    All Products:
    1. Most sold product
    2. Most revenue for 1 product
    3. Total income
    4. Total expenses
    5. Total revenue
     */
    public String displayAllCalculatedDetails() {
        StringBuilder outputDetails = new StringBuilder();
        readDataFromStorage.main();
        List<Integer> sumOfSoldHistory = new ArrayList<>();
        List<Double> revenuePerProduct = new ArrayList<>();
        double totalIncome = 0;
        double totalExpenses = 0;

        int loopAmount = FileHandling.listProductName.size();
        for (int i = 0; i < loopAmount; i++) {
            Object[] keepOriginal = FileHandling.listSellHistory.get(i).toArray();
            ArrayList<List<Integer>> sellHistory = FileHandling.listSellHistory;

            int predictions = (int) Math.ceil(nextThreeDaysPrediction(i));

            outputDetails.append("\n\n\nDETAILS FOR: ")
                    .append(FileHandling.listProductName.get(i))
                    .append("\nSales Predictions Over the Next 3 Days: ")
                    .append(predictions).append(", ")
                    .append(predictions).append(", ")
                    .append(predictions)
                    .append("\nAverage Sold per Day: ")
                    .append(averageOfProduct(i))
                    .append("\nMedian Sold Over History: ")
                    .append(medianOfProduct(sellHistory.get(i)))
                    .append("\nModus of Sold History: ")
                    .append(modusOfProduct(sellHistory.get(i)))
                    .append("\nStock Left: ")
                    .append(FileHandling.listStockLeft.get(i));

            //Order more stock based on the sales predictions over the next 3 days
            if (orderMoreStock(i)) {
                outputDetails.append("\tYou Should Order More");
            } else {
                outputDetails.append("\tYou Have Enough for the Next 3 Days");
            }

            //Create graph
            ArrayList<Integer> keepOriginal2 = new ArrayList<>();
            for (Object element : keepOriginal) {
                keepOriginal2.add((Integer) element);
            }

            outputDetails.append(generateGraph(keepOriginal2));

            //Calculate total revenue, income and expenses
            int totalSold = 0;
            for (int qty : FileHandling.listSellHistory.get(i)) {
                totalSold += qty;
            }
            sumOfSoldHistory.add(totalSold);

            double buyPrice = Double.parseDouble(
                    FileHandling.listBuyPrice.get(i).replace("R", "")
            );
            double sellPrice = Double.parseDouble(
                    FileHandling.listSellPrice.get(i).replace("R", "")
            );

            double income = totalSold * sellPrice;
            double expense = totalSold * buyPrice;
            totalIncome += income;
            totalExpenses += expense;
            revenuePerProduct.add(income - expense);

        }

        //Calculate most sold product
        double revenueTotal = 0;
        for (int i = 0; i < revenuePerProduct.size(); i++) {
            revenueTotal += revenuePerProduct.get(i);
        }

        List<Double> biggestList = new ArrayList<>();
        Double highestRevenue = revenuePerProduct.get(0);
        for (int i = 1; i < revenuePerProduct.size(); i++) {
            if (revenuePerProduct.get(i) >= highestRevenue) {
                highestRevenue = revenuePerProduct.get(i);
            }
        }

        for (int i = 0; i < revenuePerProduct.size(); i++) {
            if (revenuePerProduct.get(i).equals(highestRevenue)) {
                double temp = revenuePerProduct.get(i);
                biggestList.add(temp);
            }
        }

        outputDetails
                .append("\n\nGENERAL INFORMATION FOR ALL PRODUCTS:")
                .append("\nMost Sold Product: ");

        for (Integer findAllBiggest : findAllBiggest(sumOfSoldHistory)) {
            outputDetails.append(FileHandling.listProductName.get(findAllBiggest));
        }

        outputDetails.append("\nMost Revenue for ONE Product: ")
                .append(biggestList.toString())
                .append("\nTotal Income: ")
                .append(totalIncome)
                .append("\nTotal Expenses: ")
                .append(totalExpenses)
                .append("\nTotal Profit for All Products: ")
                .append(revenueTotal);

        return outputDetails.toString();
    }

    /*
    Formula for nextThreeDaysPrediction:
    
    [9, 5, 6, 9, 8]
    
    9 * 0.5 + 5 * 0.5 = 7
                        |
    |-------------------|
    |
    7 * 0.5 + 6 * 0.5 = 7.5
                        |
    |-------------------|
    |  
    7.5 * 0.5 + 9 * 0.5 = 8.25
                        |
    |-------------------|
    |
    8.25 * 0.5 + 8 * 0.5 = 8.125
                        |
    |-------------------|
    |
    |
    Predicted sales = 8.125
     */
    public double nextThreeDaysPrediction(int Index) {
        readDataFromStorage.main();
        List<Integer> numbers = FileHandling.listSellHistory.get(Index);

        double Store = numbers.get(0);
        for (int i = 0; i < numbers.size(); i++) {
            Store = (Store * 0.5) + (numbers.get(i) * 0.5);
        }

        return Store;
    }

    //Calculate thr average
    public double averageOfProduct(int Index) {
        readDataFromStorage.main();
        List<Integer> numbers = FileHandling.listSellHistory.get(Index);

        double Total = 0;
        for (int i = 0; i < numbers.size(); i++) {
            Total += numbers.get(i);
        }

        double Average = Total / numbers.size();
        return Average;
    }

    //Sort array using Bubble Sort
    public List<Integer> sortArrayList(List<Integer> arr) {
        int temp;

        for (int OUTER = 0; OUTER < arr.size() - 1; OUTER++) {
            for (int INNER = 0; INNER < arr.size() - OUTER - 1; INNER++) {
                if (arr.get(INNER) > arr.get(INNER + 1)) {
                    temp = arr.get(INNER);
                    arr.set(INNER, arr.get(INNER + 1));
                    arr.set(INNER + 1, temp);
                }
            }
        }

        return arr;
    }

    //Claculate the middle value of a sorted list
    public double medianOfProduct(List<Integer> arr) {
        arr = sortArrayList(arr);
        int midPoint = arr.size() / 2;

        if (arr.size() % 2 == 0) {
            return (arr.get(midPoint) + arr.get(midPoint - 1)) / 2;
        } else {
            return arr.get(midPoint);
        }
    }

    //Find the indicies of the biggest element in an array
    public List<Integer> findAllBiggest(List<Integer> arr) {
        List<Integer> biggestList = new ArrayList<>();
        int biggest = arr.get(0);

        for (int i = 1; i < arr.size(); i++) {
            if (arr.get(i) > biggest) {
                biggest = arr.get(i);
            }
        }

        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) == biggest) {
                biggestList.add(i);
            }
        }

        return biggestList;
    }

    //Find the most occuring number/s in a list
    public List<Integer> modusOfProduct(List<Integer> arr) {
        List<Integer> values = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();

        for (Integer num : arr) {
            int Index = values.indexOf(num);
            if (Index == -1) {
                values.add(num);
                counts.add(1);
            } else {
                counts.set(Index, counts.get(Index) + 1);
            }
        }

        List<Integer> modeIndices = findAllBiggest(counts);
        List<Integer> modes = new ArrayList<>();

        for (int Index : modeIndices) {
            modes.add(values.get(Index));
        }

        return modes;
    }

    //If stock is less than the predicted sales over the next 3 days then order more
    public boolean orderMoreStock(int Index) {
        readDataFromStorage.main();

        return FileHandling.listStockLeft.get(Index) <= (nextThreeDaysPrediction(Index) * 3);
    }
}
