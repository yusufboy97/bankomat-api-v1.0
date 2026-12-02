package org.example.bankomat_api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Version 1.0: tarixdagi bitta yozuv (@Entity YO'Q).
 * id ni TransactionRepository beradi (1, 2, 3, ...).
 * Pul miqdorlari SO'MDA saqlanadi.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)       // null maydonlar API javobida ko'rinmaydi
public class Transaction {

    private Long id;

    @JsonIgnore                                  // API javobida ko'rsatilmaydi
    private String karta;                        // kimning yozuvi

    private String sana;
    private String tur;                          // YECHISH, TOLDIRISH, OTKAZMA_CHIQIM, OTKAZMA_KIRIM
    private long summa;
    private long komissiya;
    private long balansKeyin;
    private String sender;
    private String receiver;

    public Transaction() {
        // Gson uchun bo'sh konstruktor
    }

    public Transaction(String karta, String sana, String tur, long summa, long komissiya,
                       long balansKeyin, String sender, String receiver) {
        this.karta = karta;
        this.sana = sana;
        this.tur = tur;
        this.summa = summa;
        this.komissiya = komissiya;
        this.balansKeyin = balansKeyin;
        this.sender = sender;
        this.receiver = receiver;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }   // faqat TransactionRepository ishlatadi

    public String getKarta() { return karta; }
    public String getSana() { return sana; }
    public String getTur() { return tur; }
    public long getSumma() { return summa; }
    public long getKomissiya() { return komissiya; }
    public long getBalansKeyin() { return balansKeyin; }
    public String getSender() { return sender; }
    public String getReceiver() { return receiver; }
}
