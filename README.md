Bu proje, Hastalar ve Doktorlar arasındaki randevu süreçlerini yönetmek amacıyla Java ve Swing (GUI) kullanılarak geliştirilmiş masaüstü tabanlı bir otomasyon sistemidir.
Proje, Nesne Yönelimli Programlama (OOP) prensiplerine sadık kalınarak ve Tasarım Desenleri (Design Patterns) etkin bir şekilde kullanılarak, genişletilebilir ve modüler bir mimaride tasarlanmıştır.

-Projenin Özellikleri:

*Doktor Modülü
Randevu Yönetimi: Kendisine atanan randevuları listeleyebilir.
Durum Güncelleme: Randevuları "Tamamlandı", "İptal Edildi" veya "Gelmedi" olarak işaretleyebilir (State Pattern).
Hasta Arama: İsim veya soyisime göre anlık filtreleme yapabilir.
Detaylı Kayıt: Muayene tamamlandığında ücret hesaplama ve güvenlik logları oluşturabilir (Decorator Pattern).

*Hasta Modülü
Kayıt ve Giriş: Sisteme yeni kayıt olabilir ve giriş yapabilir.
Akıllı Randevu Alma:
Tarih, Poliklinik ve Doktor seçimi.
Dinamik Saat Kontrolü: Sadece müsait olan saatler (Beyaz) seçilebilir, dolu saatler (Kırmızı) engellenir.
Randevu Yönetimi: "Randevularım" sekmesinden geçmiş ve gelecek randevularını görebilir.
İptal İşlemi: Alınan randevuyu iptal edebilir, iptal edilen saat anında başkası için boşa çıkar.

-Kullanılan Tasarım Desenleri:

Singleton, DatabaseConnectionManager ve AppointmentScheduler. Veritabanı bağlantısının ve randevu havuzunun tek bir merkezden yönetilmesini sağlar.
Factory, UserFactory Kullanıcı giriş yaparken rolüne göre (Doktor veya Hasta) doğru nesnenin üretilmesini sağlar.
Observer; DoctorNotifier, PatientNotifier. Bir randevu durumu değiştiğinde (örn: İptal edildiğinde) ilgili kişilere otomatik bildirim (Log) gönderir.
State; Scheduled, Cancelled, Completed, NoShow. Randevu durum geçişlerini yönetir. Tamamlanmış bir randevunun iptal edilememesi gibi kuralları uygular.
Decorator, SecurityLogDecorator Muayene kaydı oluşturulurken temel ücrete ek hizmet bedellerini ekler ve güvenlik loglarını tutar.

-Kurulum ve Çalıştırma
git clone https://github.com/seymaaltunn/HastaneRandevuSistemi.git
Intellij Idea ile açın.
Projeyi çalıştırın. (Run ile)

-Demo Giriş Bilgileri

Rol,Kullanıcı Adı,Şifre,Not
*/Doktor,doktor,1234,"Branş: Kardiyoloji, Dr. Ali Veli"
*/Hasta,hasta,1234,İsim: Ahmet Yılmaz


Projeye ait ER, Use Case ve Sequence diyagramları (https://github.com/5210505034) tarafından yapılmıştır.

