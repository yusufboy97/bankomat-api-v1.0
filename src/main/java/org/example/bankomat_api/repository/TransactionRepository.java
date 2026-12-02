package org.example.bankomat_api.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.bankomat_api.model.Transaction;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * Version 1.0: tranzaksiyalar tarixi Tranzaksiyalar.json faylida saqlanadi.
 * Metod nomlari Version 2.0 dagi JpaRepository bilan bir xil.
 */
@Repository
public class TransactionRepository {

    private static final String FAYL = "Tranzaksiyalar.json";
    private final Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private final List<Transaction> tarix = new ArrayList<>();
    private long oxirgiId = 0;

    public TransactionRepository() {
        File fayl = new File(FAYL);
        if (!fayl.exists()) {
            return;                                   // birinchi ishga tushirish: tarix bo'sh
        }
        try (FileReader reader = new FileReader(FAYL)) {
            Type royxatTuri = new TypeToken<List<Transaction>>() {}.getType();
            List<Transaction> oqilgan = gson.fromJson(reader, royxatTuri);
            if (oqilgan != null) {
                tarix.addAll(oqilgan);
            }
            // yangi id'lar eng kattasidan davom etsin
            for (Transaction t : tarix) {
                if (t.getId() != null) {
                    oxirgiId = Math.max(oxirgiId, t.getId());
                }
            }
            System.out.println("Fayldan " + tarix.size() + " ta tranzaksiya yuklandi");
        } catch (Exception e) {
            System.out.println("Tarix faylini o'qishda xato: " + e.getMessage());
        }
    }

    public synchronized Transaction save(Transaction t) {
        oxirgiId++;
        t.setId(oxirgiId);
        tarix.add(t);
        try (FileWriter writer = new FileWriter(FAYL)) {
            writer.write(gson.toJson(tarix));
        } catch (Exception e) {
            System.out.println("Tarix faylini yozishda xato: " + e.getMessage());
        }
        return t;
    }

    // Kartaning tarixi, eng yangisi birinchi
    public synchronized List<Transaction> findByKartaOrderByIdDesc(String karta) {
        List<Transaction> natija = new ArrayList<>();
        for (int i = tarix.size() - 1; i >= 0; i--) {
            Transaction t = tarix.get(i);
            if (karta.equals(t.getKarta())) {
                natija.add(t);
            }
        }
        return natija;
    }
}
