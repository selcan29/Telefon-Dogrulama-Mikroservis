# Telefon Numarası Doğrulama ve Kayıt Sistemi (Mikroservis Mimarisi)

Bu proje, **Konya Teknik Üniversitesi - Web Teknolojileri** dersi dönem ödevi kapsamında geliştirilmiştir. Proje, kurgusal bir kasabadaki özel telefon numarası kurallarını doğrulayan, geçerli numaraları kaydeden ve listeleyen dağıtık (mikroservis) tabanlı bir web uygulamasıdır.

## 👤 Öğrenci Bilgileri

* **Ad Soyad:** Selcan Özdemir
* **Öğrenci No:** 231229028
* **Bölüm:** Yazılım Mühendisliği
* **Ders:** Web Teknolojileri

---

## 🚀 Projenin Özellikleri

* **Matematiksel Doğrulama:** Girilen 6 haneli numaranın kasaba kurallarına (basamak toplamları eşitliği vb.) uyup uymadığını kontrol eder.
* **Kayıt Sistemi:** Geçerli numaraları, kullanıcı adı ve e-posta bilgisiyle birlikte veritabanına kaydeder.
* **Canlı Listeleme (Bonus):** Kayıtlı kullanıcıları arayüzde dinamik bir tablo üzerinde listeler.
* **Validasyon:** Aynı numara ile mükerrer kayıt yapılmasını engeller.
* **Mikroservis Mimarisi:** Frontend, Backend ve Veritabanı tamamen izole Docker konteynerleri içinde çalışır.

---

## 🛠️ Kullanılan Teknolojiler

* **Backend:** Java 21, Spring Boot 3.3.0, Maven
* **Veritabanı:** MySQL 8.0
* **Frontend:** HTML5, CSS3, JavaScript (Fetch API), Nginx Sunucusu
* **Altyapı:** Docker & Docker Compose

---

## ⚙️ Kurulum ve Çalıştırma (Nasıl Ayağa Kaldırılır?)

Bu projeyi çalıştırmak için bilgisayarınızda **Docker Desktop** uygulamasının yüklü ve açık olması yeterlidir.

1.  **Terminali Açın:** Projenin ana klasöründe (`docker-compose.yml` dosyasının olduğu yerde) bir terminal açın.
2.  **Başlatma Komutunu Girin:**
    Aşağıdaki komutu yazarak tüm sistemi (Backend, Frontend ve Veritabanı) tek seferde kurun ve başlatın:
    ```bash
    docker-compose up --build
    ```
3.  **Tarayıcıdan Erişin:**
    Terminalde `Started` yazılarını gördükten sonra tarayıcınızı açın:
    * **Uygulama Arayüzü (Frontend):** [http://localhost](http://localhost)
    * **API Kontrol (Backend):** [http://localhost:8080/api/phone/count](http://localhost:8080/api/phone/count)

---

## 📂 Proje Klasör Yapısı

* `api/` -> **Backend:** Spring Boot Java kodlarını içerir.
* `frontend/` -> **Frontend:** Web arayüzü (HTML/CSS/JS) ve Nginx ayarlarını içerir.
* `docker-compose.yml` -> **Orkestrasyon:** Tüm servisleri yöneten ve ağ bağlantılarını sağlayan Docker yapılandırma dosyasıdır.

---

## 🔌 API Endpoint Listesi

Projenin Backend servisi aşağıdaki adresler üzerinden hizmet verir:

| Metot | Endpoint | Açıklama |
| :--- | :--- | :--- |
| **POST** | `/api/registration` | Yeni kullanıcı ve numara kaydı yapar. |
| **GET** | `/api/registrations` | Sistemdeki tüm kayıtlı kullanıcıları listeler. |
| **GET** | `/api/phone/count` | Toplam kayıtlı numara sayısını döndürür. |
| **POST** | `/api/phone/validate` | Sadece numara doğrulama testi yapar (Kayıt yapmaz). |

---

### Test İçin Örnek Veriler
* **Geçerli Numara:** `054153` (Kurallara uyar, kayıt başarılı olur).
* **Geçersiz Numara:** `123456` (Kurallara uymaz, hata mesajı döner).