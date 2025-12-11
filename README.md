# 🛡️ Spring Boot Security & JWT Implementation

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![License](https://img.shields.io/badge/license-MIT-blue)

Bu proje, **Spring Boot 3** ve **Spring Security 6** kullanılarak geliştirilmiş, güvenli, ölçeklenebilir ve **JWT (JSON Web Token)** tabanlı kimlik doğrulama (Authentication) ve yetkilendirme (Authorization) altyapısına sahip bir backend uygulamasıdır.

Medium yazı serisi kapsamında örnek proje olarak geliştirilmiştir.

## 🚀 Özellikler

* **Kullanıcı Kaydı ve Girişi:** Güvenli kayıt ve login işlemleri.
* **JWT (JSON Web Token):** Stateless (durumsuz) kimlik doğrulama.
* **Role Based Access Control (RBAC):** Kullanıcı ve Admin rolleri ile endpoint güvenliği.
* **Password Encryption:** BCrypt ile şifrelerin güvenli bir şekilde hashlenmesi.
* **Exception Handling:** Global hata yönetimi ile kullanıcı dostu hata mesajları.
* **Best Practices:** Katmanlı mimari (Controller, Service, Repository) ve DTO deseni kullanımı.

## 🛠️ Kullanılan Teknolojiler

* **Java 17 / 21**
* **Spring Boot 3.x**
* **Spring Security 6**
* **Spring Data JPA**
* **PostgreSQL**
* **JJWT (Java JWT Library)**
* **Lombok**
* **Maven**

## ⚙️ Kurulum ve Çalıştırma

Projeyi yerel makinenizde çalıştırmak için aşağıdaki adımları izleyin.

### 1. Gereksinimler
* JDK 17 veya üzeri
* Maven
* PostgreSQL Veritabanı

### 2. Projeyi Klonlayın
```bash
git clone [https://github.com/Baranky/spring-security.git](https://github.com/Baranky/spring-security.git)

cd spring-security
