# Bankomat API — Version 1.0 (JSON fayllar)

Spring Boot REST API. Ma'lumotlar bazasi **yo'q**: hamma narsa JSON fayllarda saqlanadi.

| Ma'lumot | Fayl |
|---|---|
| Mijozlar | `Clients_Info.json` |
| Tranzaksiyalar tarixi | `Tranzaksiyalar.json` (birinchi amalda o'zi yaratiladi) |

## Ishga tushirish

IntelliJ'da `BankomatApiApplication` → ▶

- Swagger: http://localhost:8080/swagger-ui/index.html
- Frontend: http://localhost:8080

## Endpointlar

| Usul | Manzil | Vazifasi |
|---|---|---|
| GET | `/api/atm/{karta}/balans` | balans |
| GET | `/api/atm/{karta}/tarix` | tarix (eng yangisi birinchi) |
| POST | `/api/atm/yechish` | pul yechish (1% komissiya, kunlik limit) |
| POST | `/api/atm/toldirish` | pul qo'yish |
| POST | `/api/atm/otkazma` | kartadan kartaga |
| PATCH | `/api/atm/pin` | PIN almashtirish |
| PATCH | `/api/atm/sms` | SMS yoqish/o'chirish |
| PATCH | `/api/atm/limit` | kunlik limit |

## Arxitektura

```
AtmController → Service'lar → ClientRepository      → Clients_Info.json
                            → TransactionRepository → Tranzaksiyalar.json
```

Repository metod nomlari (`findByCardNumber`, `save`, `findByKartaOrderByIdDesc`)
Version 2.0 dagi `JpaRepository` bilan bir xil, shuning uchun service'lar ikkala
versiyada deyarli bir xil.

## Version 2.0 dan farqi

- har bir `save` **butun faylni** qayta yozadi
- `@Transactional` yo'q: o'tkazma o'rtasida xato bo'lsa, ortga qaytarish yo'q
- takroriy karta raqamlari faqat yuklashda tashlab yuboriladi (bazadagi `UNIQUE` yo'q)
