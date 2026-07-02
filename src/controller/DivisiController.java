package controller;

import entity.Divisi;
import service.DivisiService;
import java.util.List;

public class DivisiController {
    private DivisiService divisiService = new DivisiService();

    public List<Divisi> getListDivisi() {
        try {
            return divisiService.getAllDivisi();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}