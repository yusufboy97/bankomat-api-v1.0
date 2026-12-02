package org.example.bankomat_api.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.bankomat_api.model.Client;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Version 1.0: mijozlar Clients_Info.json faylida saqlanadi.
 *
 * Metod nomlari ataylab Version 2.0 dagi JpaRepository bilan bir xil
 * (findByCardNumber, save, findAll, count). Shuning uchun service'lar
 * ikkala versiyada deyarli bir xil ko'rinadi: faqat "ma'lumot qayerda
 * saqlanishi" o'zgaradi.
 */
@Repository
public class ClientRepository {

    private static final String FAYL = "Clients_Info.json";
    private final Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private final List<Client> clients = new ArrayList<>();

    // Spring obyektni yaratganda faylni bir marta o'qiydi
    public ClientRepository() {
        File fayl = new File(FAYL);
        if (!fayl.exists()) {
            System.out.println(FAYL + " topilmadi, mijozlar ro'yxati bo'sh");
            return;
        }
        try (FileReader reader = new FileReader(FAYL)) {
            Type royxatTuri = new TypeToken<List<Client>>() {}.getType();
            List<Client> oqilgan = gson.fromJson(reader, royxatTuri);
            if (oqilgan != null) {
                // takroriy karta raqamlarini tashlab yuboramiz
                Set<String> korilgan = new HashSet<>();
                for (Client c : oqilgan) {
                    if (korilgan.add(c.getCardNumber())) {
                        clients.add(c);
                    } else {
                        System.out.println("Takroriy karta o'tkazib yuborildi: " + c.getCardNumber());
                    }
                }
            }
            System.out.println("Fayldan " + clients.size() + " ta mijoz yuklandi");
        } catch (Exception e) {
            System.out.println("Mijozlar faylini o'qishda xato: " + e.getMessage());
        }
    }

    public synchronized Optional<Client> findByCardNumber(String karta) {
        for (Client c : clients) {
            if (c.getCardNumber().equals(karta)) {
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }

    public synchronized List<Client> findAll() {
        return new ArrayList<>(clients);
    }

    public synchronized long count() {
        return clients.size();
    }

    // Faylda bitta mijozni alohida yozib bo'lmaydi: butun ro'yxat qayta yoziladi
    public synchronized Client save(Client c) {
        if (!clients.contains(c)) {
            clients.add(c);
        }
        try (FileWriter writer = new FileWriter(FAYL)) {
            writer.write(gson.toJson(clients));
        } catch (Exception e) {
            System.out.println("Mijozlar faylini yozishda xato: " + e.getMessage());
        }
        return c;
    }
}
