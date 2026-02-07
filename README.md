Spring Boot ga Kirish (Introduction to Spring Boot)
Spring Boot tarixi (History of Spring Boot)

Spring Boot Spring jamoasi tomonidan Pivotal Software kompaniyasida ishlab chiqilgan. Spring Boot’ning birinchi versiyasi — 1.0.0, 2014-yil aprel oyida chiqarilgan.

Spring Boot paydo bo‘lishidan oldin dasturchilar Spring ilovalarini qo‘lda sozlashga juda ko‘p vaqt sarflashardi. Bu jarayon:

vaqt talab qiluvchi,

xatolarga moyil,

va juda ko‘p ortiqcha (boilerplate) kod yozishni talab qilardi.

Spring Boot aynan shu muammolarni hal qilish uchun yaratilgan va u:

mustaqil (stand-alone),

ishlab chiqarishga tayyor (production-grade)
ilovalarni tez va oson yaratishga yordam beradi.

👉 Misol:
Oldin Spring’da Tomcat, DataSource, DispatcherServlet’ni qo‘lda sozlash kerak edi.
Spring Boot’da esa:

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}

— shu kodning o‘zi yetarli 🚀

Spring Boot ning asosiy g‘oyasi

Spring Boot’ning asosiy g‘oyasi — oldindan sozlangan kutubxonalar va vositalar (pre-configured tools & dependencies) taqdim etishdir.

Bu vositalar:

bir-biri bilan muammosiz ishlaydi

dasturchidan qo‘lda sozlashni talab qilmaydi

Spring Boot quyidagi Spring loyihalari bilan integratsiya qilingan:

Spring Data

Spring Security

Spring Cloud

👉 Misol:
Agar spring-boot-starter-data-jpa qo‘shsang, Hibernate avtomatik sozlanadi.

Spring Boot ning mashhurligi

Chiqarilganidan beri Spring Boot:

Java ekotizimidagi

eng ko‘p ishlatiladigan
frameworklardan biriga aylandi.

U ayniqsa:

Web ilovalar

Microservices
yaratishda juda keng qo‘llaniladi.

Spring Boot ning Afzalliklari (Advantages of Spring Boot)
1️⃣ Foydalanish qulayligi (Ease of Use)

Spring Boot:

tayyor sozlamalar beradi

kam kod yozishni talab qiladi

👉 Misol:
Web loyiha uchun faqat bitta dependency:

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
2️⃣ Ish unumdorligi (Productivity)

Dasturchi:

konfiguratsiya bilan emas,

biznes mantiq (business logic) bilan shug‘ullanadi

👉 Misol:

@RestController
public class HelloController {


    @GetMapping("/hello")
    public String hello() {
        return "Salom Spring Boot!";
    }
}
3️⃣ Tez ishga tushish (Quick Setup Time)

Spring Boot’da loyiha:

bir necha daqiqada ishga tushadi

👉 Misol:
Spring Initializr orqali 1 daqiqada loyiha yaratish mumkin.

4️⃣ Avtomatik sozlash (Auto-configuration)

Spring Boot:

qo‘shilgan dependency’ga qarab

o‘zi avtomatik sozlanadi

👉 Misol:
Agar postgresql dependency bo‘lsa, Spring o‘zi DataSource yaratadi.

5️⃣ Ichki serverlar (Embedded Servers)

Spring Boot:

Tomcat

Jetty

Undertow
serverlarini ichiga oladi

👉 Misol:
.jar faylni ishga tushirsang kifoya:

java -jar app.jar
Qo‘shimcha Afzalliklar
📊 Monitoring (Metrics & Health Checks)

Spring Actuator yordamida:

/actuator/health

/actuator/metrics
endpointlar mavjud

👉 Misol:

http://localhost:8080/actuator/health
🔗 Boshqa Spring loyihalar bilan integratsiya

Spring Boot:

Spring Security → xavfsizlik

Spring Data → DB

Spring Cloud → microservices

Spring Boot Arxitekturasi (Architecture of Spring Boot)

Spring Boot qatlamli (layered) arxitekturaga ega:

1️⃣ Presentation Layer

Foydalanuvchi so‘rovlarini qabul qiladi
👉 Spring MVC / WebFlux

@RestController
public class UserController {}
2️⃣ Service Layer

Biznes mantiq joylashadi

@Service
public class UserService {}
3️⃣ Data Access Layer

Ma’lumotlar bazasi bilan ishlaydi

@Repository
public interface UserRepository extends JpaRepository<User, Long> {}
4️⃣ Configuration Layer

Ilovani sozlash

👉 Auto-configuration orqali

5️⃣ Infrastructure Layer

Server, cache, messaging

👉 Spring Boot Starters

Spring Boot xususiyatlari (Features)
⚙️ Starter dependencies

Masalan:

spring-boot-starter-web

spring-boot-starter-security

spring-boot-starter-data-jpa

🩺 Spring Actuator

Monitoring va health check’lar

🖥 Spring Boot CLI

Terminal orqali tezkor loyiha yaratish

🔁 Spring Boot DevTools

Hot reload

Automatic restart

👉 Kod o‘zgarsa, server qayta ishga tushadi

☁️ Microservices qo‘llab-quvvatlash

Spring Boot:

REST API

Cloud

Kubernetes
uchun juda mos

👉 Misol:
Netflix, Amazon, Uber — microservices’da Spring Boot ishlatadi.

Real Hayotdagi Misollar (Real-World Examples)

Bank tizimlari

Internet magazinlar

Davlat axborot tizimlari

REST API xizmatlari
