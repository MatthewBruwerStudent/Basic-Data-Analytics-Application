package com.mycompany.retail_inventory_forecaster;

import java.util.*;

public class CreateGraphClass {

    //Create a basic graph based on the data
    public static String generateGraph(List<Integer> arr) {
        ProductCalculationsClass retreiveCalculations = new ProductCalculationsClass();
        StringBuilder buildGraph = new StringBuilder();
        buildGraph.append("\n\n");
        
        for (int graphMaximum = arr.get(retreiveCalculations.findAllBiggest(arr).get(0)); graphMaximum > 0; graphMaximum--) {
            buildGraph.append("\n" + graphMaximum + "|\t");

            for (int arraySize = 0; arraySize < arr.size(); arraySize++) {
                if (!(arr.get(arraySize) >= graphMaximum)) {
                    buildGraph.append(" \t");
                } else {
                    buildGraph.append("*\t");
                }
            }
        }
        
        StringBuilder indexSeperator = new StringBuilder();
        StringBuilder indicies = new StringBuilder();
        indicies.append("0\t");
        
        for (int i = 1; i < arr.size() + 1; i++) {
            indexSeperator.append("---------");
            indicies.append(i + "\t");
        }
        buildGraph.append("\n" + indexSeperator);
        buildGraph.append("\n" + indicies);
        
        return buildGraph.toString();
    }
}
