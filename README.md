# Polonya E-Fatura XML İşleme API'si

Bu proje, Polonya e-fatura (FA2) standardına uygun XML faturalarını işleyen bir Spring Boot REST API servisidir.

## Proje Amacı

Base64 formatında kodlanmış XML faturalarını alır, XSD şemasına göre doğrular, içinden kritik verileri (NIP, P_1, P_2) çıkarır ve veritabanına kaydeder.

## Teknoloji Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (In-memory)
- **JAXB** (XML işleme)
- **Maven**

## Özellikler

- Base64 kodlu XML fatura kabul eder
- XSD şemasına göre XML doğrulama
- JAXB ile XML parsing
- Veri çıkarımı: NIP, P_1, P_2
- H2 in-memory veritabanına kayıt
- Global hata yönetimi
- RESTful API tasarımı

## Kurulum ve Çalıştırma

### Gereksinimler

- Java 17 veya üzeri
- Maven 3.6+

### Projeyi Çalıştırma

```bash
# Proje dizinine gidin
cd invoice-api

# Maven ile derleyin ve çalıştırın
mvn clean install
mvn spring-boot:run
```

Alternatif olarak:

```bash
# JAR dosyası oluşturun
mvn clean package

# JAR'ı çalıştırın
java -jar target/invoice-api-1.0.0.jar
```

Uygulama başarıyla çalıştığında `http://localhost:8080` adresinde erişilebilir olacaktır.

## API Endpoints

### 1. Fatura Kaydetme

**Endpoint:** `POST /api/invoices`

**Request Body:**

```json
{
  "base64xml": "PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0idXRmLTgiPz4KPEZha3R1cmEgeG1sbnM6eH..."
}
```

**Başarılı Response (HTTP 201):**

```json
{
  "message": "Invoice saved successfully",
  "invoiceId": 1
}
```

**Hata Response (HTTP 400):**

```json
{
  "timestamp": "2023-11-09T12:34:56",
  "error": "XML Validation Error",
  "message": "Missing Podmiot1/DaneIdentyfikacyjne/NIP in XML",
  "path": "/api/invoices"
}
```

### 2. Health Check

**Endpoint:** `GET /api/invoices`

**Response (HTTP 200):**

```
Invoice API is running
```

## Swagger UI (API Dokümantasyonu)

Uygulama çalışırken Swagger UI'ye erişerek API'yi görsel olarak test edebilirsiniz:

**URL:** `http://localhost:8080/swagger-ui.html`

**Özellikler:**
- Tüm endpoint'leri görüntüleme
- Request/Response formatlarını görme
- "Try it out" ile direkt test etme
- HTTP kodları ve hata mesajlarını görme

**Alternatif URL'ler:**
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Test Etme

### 1. FA2.xml Dosyasını Base64'e Çevirme

Proje kök dizinindeki `FA2.xml` dosyasını kullanarak:

**macOS/Linux:**

```bash
base64 -i FA2.xml
```

**Windows (PowerShell):**

```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes("FA2.xml"))
```

### 2. cURL ile Test

```bash
curl -X POST http://localhost:8080/api/invoices \
  -H "Content-Type: application/json" \
  -d '{
    "base64xml": "PD94bWwgdmVyc2lvbj0iMS4wIiBlbmNvZGluZz0idXRmLTgiPz4KPEZha3R1cmEgeG1sbnM6eHNkPSJodHRwOi8vd3d3LnczLm9yZy8yMDAxL1hNTFNjaGVtYSIgeG1sbnM6eHNpPSJodHRwOi8vd3d3LnczLm9yZy8yMDAxL1hNTFNjaGVtYS1pbnN0YW5jZSIgeG1sbnM9Imh0dHA6Ly9jcmQuZ292LnBsL3d6b3IvMjAyMy8wNi8yOS8xMjY0OC8iPgogICAgPE5hZ2xvd2VrPgogICAgICAgIDxLb2RGb3JtdWxhcnpha29kU3lzdGVtb3d5PSJGQSA"
  }'
```

### 3. Postman ile Test

1. **Method:** POST
2. **URL:** `http://localhost:8080/api/invoices`
3. **Headers:** `Content-Type: application/json`
4. **Body (raw JSON):**

```json
{
  "base64xml": "BURAYA_BASE64_STRING_GELECEK"
}
```

## H2 Console ile Veritabanı Kontrolü

Uygulama çalışırken H2 Console'a erişerek kaydedilen faturaları görebilirsiniz:

1. Tarayıcıda açın: `http://localhost:8080/h2-console`
2. Bağlantı bilgileri:
   - **JDBC URL:** `jdbc:h2:mem:invoicedb`
   - **Username:** `sa`
   - **Password:** *(boş bırakın)*
3. "Connect" butonuna tıklayın
4. SQL sorgusu çalıştırın:

```sql
SELECT * FROM INVOICE;
```

## Proje Yapısı

```
invoice-api/
├── src/
│   ├── main/
│   │   ├── java/com/melasoft/invoice/
│   │   │   ├── controller/          # REST Controller
│   │   │   ├── service/              # İş mantığı
│   │   │   ├── repository/           # JPA Repository
│   │   │   ├── entity/               # JPA Entity
│   │   │   ├── model/                # JAXB Model sınıfları
│   │   │   ├── dto/                  # Request/Response DTO
│   │   │   ├── exception/            # Exception handling
│   │   │   └── InvoiceApiApplication.java
│   │   └── resources/
│   │       ├── xsd/
│   │       │   └── invoice.xsd       # XML şema dosyası
│   │       └── application.properties
├── FA2.xml                           # Örnek XML fatura
├── pom.xml
└── README.md
```

## İş Akışı

1. **Client → API:** Base64 kodlu XML gönderir
2. **API → Service:** Base64 decode işlemi
3. **Service:** XSD ile validation
4. **Service:** JAXB ile XML → Java nesne dönüşümü
5. **Service:** NIP, P_1, P_2 verilerini çıkarma
6. **Service → Database:** InvoiceEntity kaydı
7. **API → Client:** HTTP 201 + success mesajı

## Önemli Notlar

- XSD validation tam olarak implement edilmiştir (SchemaFactory ile)
- H2 in-memory database uygulama her başlatıldığında sıfırlanır
- Üretim ortamı için PostgreSQL veya MySQL kullanılması önerilir
- Swagger UI üzerinden API'yi test edebilirsiniz

## Hata Ayıklama

Logları görmek için:

```bash
# Konsol çıktısını kontrol edin
# Log seviyesi: DEBUG (application.properties'de ayarlanmış)
```

## Lisans

Bu proje Melasoft teknik görevi için hazırlanmıştır.


**Not:** Bu API, Polonya e-Fatura FA (2) standardına uygun XML faturalarını işlemek için tasarlanmıştır.

