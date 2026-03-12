# 📊 Büyük Veri Analitiğinde Olasılıksal Veri Yapıları: HyperLogLog Tasarımı

Bu depo, büyük veri setlerinde benzersiz öğe sayısını (cardinality) minimum bellek kullanımı ile tahmin etmeyi sağlayan **HyperLogLog (HLL)** algoritmasının sıfırdan Java implementasyonunu ve teorik analizini içermektedir.

## 🚀 Algoritma Tasarım Detayları

Ödev isterleri doğrultusunda geliştirilen bu tasarım şu temel bileşenleri içermektedir:

### 1. Yüksek Kaliteli Hashleme & Bucketing (Kovalama)

Veriler, homojen dağılım sergilemesi için 64-bitlik bir hash fonksiyonu (`HashProvider`) üzerinden işlenir.

* **Bucketing:** Hash değerinin ilk $p$ biti (varsayılan: 12), verinin hangi register (kova) içerisinde işleneceğini belirler. Bu mekanizma, tek bir büyük register yerine $m = 2^p$ adet küçük register kullanarak varyansı minimize eder.

### 2. Register Yapısı ve Ardışık Sıfır Takibi

Her bir register, kendisine atanan hash değerlerindeki "ardışık sıfır sayısını" (bit deseni) takip eder. İstatistiksel olarak, rastgele bir hash değerinde ne kadar uzun sıfır serisi varsa, o kümede o kadar fazla benzersiz öğe bulunma olasılığı yüksektir.

### 3. Harmonik Ortalama Hesaplaması

Nihai tahminin hesaplanmasında aritmetik ortalama yerine **Harmonik Ortalama** kullanılmıştır.

* **Nedeni:** Harmonik ortalama, uç değerlere (outliers) karşı daha dirençlidir. Tesadüfen çok uzun sıfır serisi üreten tekil bir hash değerinin tüm tahmini bozmasını engeller.
* **Formül:** $E = \alpha_m \cdot m^2 \cdot \left( \sum_{j=1}^{m} 2^{-R_j} \right)^{-1}$

### 4. Düzeltme Faktörleri (Small/Large Range Correction)

* **Küçük Veri Setleri:** Tahmin $2.5 \cdot m$ değerinden küçükse, düşük yoğunluklu verilerdeki hatayı gidermek için **Linear Counting** düzeltmesi uygulanır.
* **Büyük Veri Setleri:** $2^{32}$ sınırına yaklaşan çok büyük veriler için bias düzeltmesi entegre edilmiştir.

## 📊 Teorik Hata Analizi

Algoritmanın başarısı, kova sayısının ($m$) artırılmasıyla doğrudan ilişkilidir. Teorik standart hata payı şu yöntemle analiz edilmiştir:

$$Standard Error \approx \frac{1.04}{\sqrt{m}}$$

| Kova Sayısı (m) | Hassasiyet (p) | Tahmini Hata Payı |
| --- | --- | --- |
| 1024 | 10 | %3.25 |
| 4096 | 12 | %1.62 |
| 16384 | 14 | %0.81 |

**Analiz sonucu:** $m$ değeri arttıkça örneklem kümesi büyür ve hata payı matematiksel olarak azalır. Ancak her bir register bellekte yer kapladığı için "Bellek vs. Hassasiyet" dengesi gözetilmelidir.

## 🛠️ Kurulum ve Kullanım

### Proje Yapısı

* `HashProvider.java`: 64-bit hashing mantığı.
* `HyperLogLog.java`: Çekirdek HLL algoritması ve düzeltme faktörleri.
* `Main.java`: Uygulama giriş noktası ve test senaryosu.

### Çalıştırma

```bash
javac *.java
java Main

```

## 💻 Geliştirme Notları

Bu uygulama **Agentic Kodlama** yöntemleri kullanılarak; modülerlik, sürdürülebilirlik ve "birleştirilebilir" (mergeable) özellik ön planda tutularak tasarlanmıştır.

---
