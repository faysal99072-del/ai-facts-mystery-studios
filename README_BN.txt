AI Facts & Mystery Studio — Starter Android Project

এই ZIP-এ অ্যাপের প্রথম ধাপের Android source project আছে:
- Topic input
- English / Hindi / বাংলা language selection
- Facts / Mystery / Technology / Science / History category
- Shorts এবং ৫–৩০ মিনিট Long Video setup
- Smart Balanced UI

গুরুত্বপূর্ণ:
এটি এখনো সম্পূর্ণ ভিডিও তৈরি করার অ্যাপ নয়। বাস্তব ভিডিও তৈরির জন্য পরবর্তী ধাপে নিরাপদ backend/API সংযোগ লাগবে:
1. Research ও script generation
2. Stock footage provider/API integration (প্রতিটি সাইটের লাইসেন্স/শর্ত মেনে)
3. TTS voice provider
4. Subtitle generation
5. Video editing/rendering ও MP4 export

Build করার নিয়ম:
1. ZIP Extract করো।
2. AndroidIDE-তে Open Project / Import Project নির্বাচন করো।
3. Extract করা AIFactsMysteryStudio ফোল্ডার নির্বাচন করো।
4. Gradle sync শেষ হলে Run চাপো।
5. APK তৈরি করতে Build > Build APK ব্যবহার করো।

প্রয়োজন: Android Gradle Plugin 8.2.2, Gradle 8.x এবং Android SDK 34।
AndroidIDE-তে SDK/Gradle download করতে ইন্টারনেট লাগতে পারে।


GitHub Cloud Build:
1. GitHub-এ নতুন Public বা Private repository তৈরি করো।
2. ZIP extract করে ভেতরের সব ফাইল ও .github folder repository-তে upload করো (ZIP ফাইল নিজে নয়)।
3. Actions tab-এ Build Android APK workflow চলবে।
4. সফল হলে workflow run-এর Artifacts থেকে APK ZIP ডাউনলোড করো; extract করে app-debug.apk install করো।
