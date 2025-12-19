package org.example.repository;

import org.example.entity.Payment;
import org.example.entity.Reciept;

import java.util.HashMap;

public class RecieptRepository {
    public static HashMap<String, Reciept> recieptTable = new HashMap<>();
    public static HashMap<String, Payment> paymentTable = new HashMap<>();

}
