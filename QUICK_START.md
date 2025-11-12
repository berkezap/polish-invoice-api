# Quick Start Guide

## Hızlı Başlangıç (3 adımda)

### 1. Uygulamayı Başlat

```bash
cd invoice-api
mvn spring-boot:run
```

Veya JAR ile:

```bash
java -jar target/invoice-api-1.0.0.jar
```

### 2. Test Et

Terminal'de:

```bash
./test-api.sh
```

Veya manuel olarak:

```bash
# FA2.xml'i Base64'e çevir
BASE64_XML=$(base64 -i FA2.xml | tr -d '\n')

# API'ye gönder
curl -X POST http://localhost:8080/api/invoices \
  -H "Content-Type: application/json" \
  -d "{\"base64xml\": \"$BASE64_XML\"}"
```

### 3. Sonucu Kontrol Et

Tarayıcıda aç: http://localhost:8080/h2-console

- **JDBC URL:** `jdbc:h2:mem:invoicedb`
- **Username:** `sa`
- **Password:** *(boş)*

SQL:
```sql
SELECT * FROM INVOICE;
```

---

## Proje Özeti

- Spring Boot 3.2.0
- JAXB XML İşleme
- H2 Database
- Global Exception Handling
- RESTful API
- Swagger UI

## Endpoints

- `POST /api/invoices` - Fatura kaydet
- `GET /api/invoices` - Health check
- `GET /h2-console` - Database console
- `GET /swagger-ui.html` - API dokümantasyonu (Swagger UI)

## Önemli Dosyalar

| Dosya | Açıklama |
|-------|----------|
| `FA2.xml` | Örnek fatura |
| `test-api.sh` | Test betiği |
| `Invoice_API.postman_collection.json` | Postman collection |
| `README.md` | Detaylı dokümantasyon |

## Hızlı Test

```bash
# Uygulama çalışıyor mu?
curl http://localhost:8080/api/invoices

# Yanıt: "Invoice API is running"
```

## Sorun Giderme

**Port 8080 kullanımda:**
```bash
# application.properties'de portu değiştir
server.port=8081
```

**Build hatası:**
```bash
mvn clean install -U
```

**H2 console açılmıyor:**
- `spring.h2.console.enabled=true` olduğundan emin ol
- URL: http://localhost:8080/h2-console

---

Daha fazla bilgi için: `README.md`
