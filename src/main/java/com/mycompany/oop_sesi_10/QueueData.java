/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop_sesi_10;

/**
 *
 * @author Jeffrey
 */

import java.util.ArrayList;

public class QueueData<E> {
    public ArrayList<E> queueData = new ArrayList();
    
    public void enqueue(E newData) {
        queueData.add(newData);
        System.out.println("Data " + newData + " was added successfully");
    }
    
    public void dequeue() {
        if (queueData.isEmpty()) {
            System.out.println("The queue is empty");
        } else if (!queueData.isEmpty()) {
            queueData.remove(0);
            System.out.println("The first data was removed successfully");
        }
    }
    
    public static <E> void filter(ArrayList<E> listData, E dataToBeFiltered) {
        System.out.print("\n\n\n");
        System.out.println("filtering data ...");
        System.out.println("==================");
        for (int i = 0; i < listData.size(); i++) {
            if (listData.get(i).equals(dataToBeFiltered)) {
                System.out.println("Data filtered at index " + i);
            } else {
                System.out.println(listData.get(i));
            }
        }
        System.out.println("==================\n");
    }
}
