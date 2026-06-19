# Yapay Zeka Destekli Yazılım Test Mühendisliği Sunumu

## Slayt 1: Kapak
**Başlık:** Yapay Zeka Destekli Yazılım Test Mühendisliği ve Otomasyon
**Alt Başlık:** Rest Assured ile Otomatik Regresyon Testi Uygulaması
**Hazırlayan:** Musa Adıgüzel

---

## Slayt 2: Yazılım Test Mühendisliği Nedir?
- Yazılım ürünlerinin beklenen gereksinimleri karşılayıp karşılamadığını kontrol eden disiplindir.
- Hataları (bug) kullanıcıya ulaşmadan tespit etmeyi amaçlar.
- **Manuel Test:** İnsan müdahalesiyle yapılan testler.
- **Otomasyon Testi:** Kod ve araçlar kullanılarak test senaryolarının tekrarlı olarak çalıştırılmasıdır.

---

## Slayt 3: Yapay Zeka Destekli Yazılım Test Mühendisliği
- Yapay Zeka (AI), test mühendisliğinde çığır açan bir dönüşüm yaratmaktadır.
- **Yararları:**
  - **Akıllı Test Senaryosu Üretimi:** AI, uygulama kodunu ve kullanıcı davranışlarını analiz ederek yeni ve etkili test senaryoları önerebilir.
  - **Otomatik Test Bakımı (Self-Healing):** UI elementlerindeki veya API yapılarındaki değişiklikleri otomatik algılayıp test kodlarını güncelleyebilir.
  - **Hata Analizi ve Tahmini:** Hangi modüllerin daha çok hata çıkarabileceğini tahmin ederek (Predictive Analysis) test eforunu optimize eder.

---

## Slayt 4: Proje Konusu ve Seçilen Araçlar
**Proje Amacı:** Bir API servisi için otomatik regresyon testleri yazmak.
- **Kullanılan Kütüphane:** **Rest Assured** (Java dünyasında RESTful API'leri test etmek için en popüler kütüphane)
- **Framework:** **JUnit 5** (Testleri organize etmek ve koşmak için)
- **Build Aracı:** **Maven** (Bağımlılık yönetimi için)
- **Hedef API:** **Restful-Booker** (Rezervasyon işlemlerini simüle eden gerçekçi bir açık kaynak test API'si)

---

## Slayt 5: Test Senaryoları (Kod Anlatımı)
- **Senaryo 1: Rezervasyon Oluşturma (POST)**
  - Sisteme `POST /booking` isteği ile JSON formatında müşteri adı, fiyat ve rezervasyon tarihleri gönderilir.
  - *Kontroller:* Durum kodunun `200 OK` olması, cevabın **3000 ms** altında dönmesi ve dönen JSON body'deki isimlerin gönderilenlerle eşleşmesi.
- **Senaryo 2: Rezervasyon Detayını Getirme (GET)**
  - Birinci senaryoda dönen `bookingid` kullanılarak `GET /booking/{id}` isteği atılır.
  - *Kontroller:* Durum kodunun `200 OK` olması, cevabın **2500 ms** altında dönmesi ve verilerin (isim, soyisim) eksiksiz dönmesi.

---

## Slayt 6: Canlı Demo
*(Bu aşamada IDE üzerinden proje çalıştırılır)*
- Maven veya IDE üzerinden testler tetiklenir.
- Konsol loglarında `Request` ve `Response` çıktıları gösterilir.
- Testlerin başarılı (`Passed`) olduğu ekranda teyit edilir.

---

## Slayt 7: Teşekkürler ve Soru-Cevap
- Dinlediğiniz için teşekkürler!
- Sorularınız?

---
*Not: Bu içerikleri PowerPoint veya benzeri bir sunum programına slaytlar halinde aktarabilirsiniz.*
