# Gym Booking App

Android აპლიკაცია სპორტდარბაზის ვარჯიშებზე ჩასაწერად: მომხმარებელი ხედავს ვარჯიშების სიას, ჯავშნის ადგილს და ვარჯიშამდე იღებს შემახსენებელ ნოტიფიკაციას.

## ფუნქციონალი

- ვარჯიშების სია : სახელი, ტრენერი, დრო, დონე, დარჩენილი ადგილები
- დეტალების ეკრანი და დაჯავშნა (სავსე ჯგუფზე ჩაწერა შეუძლებელია)
- My Bookings: ჯავშნების ნახვა და გაუქმება
- მენიუ: სორტირება დროით, სახელით ან თავისუფალი ადგილებით; ეკრანებს შორის ნავიგაცია NavigationBar-ით
- **ახალი ფუნქციონალი:** WorkManager ნოტიფიკაცია. დაჯავშნისას იგეგმება შეხსენება ვარჯიშამდე 1 საათით ადრე, თ  უ ვარჯიში დაჯავშნილია ვარჯიშამდე 1 საათით ადრე, ნოტიფიკაცია 15 წამში მოვა

## ტექნიკური დეტალები

- **MVVM:** Compose UI > ViewModel > Repository > Room
- Kotlin, Jetpack Compose (Material 3), Navigation Compose
- Room: ლოკალური ბაზა ორი ცხრილით (classes, bookings), მონაცემები UI-ს Flow-თი მიეწოდება
- WorkManager: შემახსენებელი ნოტიფიკაციები, Android 13+-ზე POST_NOTIFICATIONS ნებართვით
- XML და findViewById არ გამოიყენება


 დაჯავშნეთ ვარჯიში, რომლამდეც 1 საათზე ნაკლებია, და ნოტიფიკაცია ~15 წამში მოვა


git init
git commit -m "first commit"
git branch -M main
git remote add origin https://github.com/dgegia16/gymBooking-app.git
git push -u origin main