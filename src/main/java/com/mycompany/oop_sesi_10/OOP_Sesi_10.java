/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.oop_sesi_10;

/**
 *
 * @author Jeffrey
 */

public class OOP_Sesi_10 {
    public static void main(String[] args) {
        QueueData<String> patientName = new QueueData<>();
        
        patientName.enqueue("Andi");
        patientName.enqueue("Budi");
        patientName.enqueue("Charlie");
        patientName.enqueue("Anton");
        patientName.enqueue("Joko");
        
        patientName.<String>filter(patientName.queueData, "Budi");
        
        patientName.dequeue();
    }
}
