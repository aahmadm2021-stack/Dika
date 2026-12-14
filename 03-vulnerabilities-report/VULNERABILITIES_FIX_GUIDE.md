# البرفيسور (Professor) — دليل الثغرات وطرق إغلاقها (JADX Deep Audit)

## 1. [حرج] SQL Injection via String Concatenation
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-28.java.txt`
- **السطر والموقع**: السطر **4250** (SQLite Query)
- **التصنيف**: CWE-89 · CVSS 9.8
- **الوصف**: Concatenating untrusted input into rawQuery/execSQL allows SQL injection attacks.
- **السطر المصاب**:
```java
sQLiteDatabase.execSQL(AbstractC٠٩٨٦.m٢٩٣٦(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(logEventDropped$Rea
```
- **كيفية إغلاق الثغرة**: Use parameterized queries with '?' placeholders or Room DAO @Query methods.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: db.rawQuery("SELECT * FROM users WHERE id=" + uid, null)
// After:  db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 2. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **12** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
ELF_HARDCODED_SECRET[libCNamaSDK.so]: -----BEGIN EC PRIVATE KEY-----
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 3. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **13** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
ELF_HARDCODED_SECRET[libCNamaSDK.so]: -----BEGIN PRIVATE KEY-----
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 4. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **14** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
ELF_HARDCODED_SECRET[libCNamaSDK.so]: -----BEGIN RSA PRIVATE KEY-----
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 5. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part22.java.txt`
- **السطر والموقع**: السطر **8824** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
if ("password".equals(r5.getSignInMethod())) {
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 6. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **9860** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
private static final String GIFT_CAR_SECRET = "MIIBIjANBgkqhkiG9w0B";
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 7. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-09.java.txt`
- **السطر والموقع**: السطر **5996** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
socketFactory.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 8. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **9491** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
public static class UnSafeTrustManager implements X509TrustManager {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 9. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **9492** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
public /* synthetic */ UnSafeTrustManager(int i) {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 10. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **9500** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
private UnSafeTrustManager() {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 11. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **9526** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
TrustManager myTrustManager = trustManagerArrPrepareTrustManager != null ? new MyTrustManager(chooseTrustManager(trustManagerArrPrepareTrustManager)) : new UnSafeTrustManager(i);
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 12. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **9588** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
public static class MyTrustManager implements X509TrustManager {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 13. [حرج] Bypassed TLS Certificate or Hostname Verification in DEX
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX TLS / HostnameVerifier)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler.
- **السطر المصاب**:
```java
ALLOW_ALL_HOSTNAME_VERIFIER
```
- **كيفية إغلاق الثغرة**: Remove custom TrustAll implementations and call handler.cancel() in onReceivedSslError.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 14. [حرج] Bypassed TLS Certificate or Hostname Verification in DEX
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **15** (DEX TLS / HostnameVerifier)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler.
- **السطر المصاب**:
```java
Lcom/tongdaxing/xchat_framework/im/ping/HttpsUtils$UnSafeTrustManager;
```
- **كيفية إغلاق الثغرة**: Remove custom TrustAll implementations and call handler.cancel() in onReceivedSslError.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 15. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/dika/mobile/room/avroom/fragment/video/RoomGameDetailFragment.java`
- **السطر والموقع**: السطر **402** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 16. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/dika/mobile/room/avroom/fragment/video/RoomGameDetailFragment.java`
- **السطر والموقع**: السطر **411** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webGameView.addJavascriptInterface(new C٢٦٥٠(webGameView), str);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 17. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/dika/mobile/room/dialog/C١٦٠٧.java`
- **السطر والموقع**: السطر **210** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.f٩٤٩٩.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 18. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/dika/mobile/room/dialog/C١٦٠٧.java`
- **السطر والموقع**: السطر **213** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.f٩٤٩٩.addJavascriptInterface(new C١٧١٠(this), "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 19. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/hl/cocos/container/C٠٣٥٤.java`
- **السطر والموقع**: السطر **105** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 20. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **2879** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.f٩٤٩٩.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 21. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **2883** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.f٩٤٩٩.addJavascriptInterface(r0, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 22. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3020** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 23. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3038** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.f٩٥١٣.addJavascriptInterface(r5, "NativeBridge");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 24. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3186** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.f٩٥٢٤.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 25. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3197** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.f٩٥٢٤.addJavascriptInterface(r3, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 26. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part22.java.txt`
- **السطر والموقع**: السطر **405** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webView2.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 27. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part22.java.txt`
- **السطر والموقع**: السطر **414** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webView2.addJavascriptInterface(commonWebViewActivity.m١٠٨٤٣(), "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 28. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-19.java.txt`
- **السطر والموقع**: السطر **3660** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 29. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-19.java.txt`
- **السطر والموقع**: السطر **3766** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webView.addJavascriptInterface(r7, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 30. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-19.java.txt`
- **السطر والموقع**: السطر **3767** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webView.addJavascriptInterface(r7, "DikaLiveAndroid");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 31. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/juxiao/library_utils/log/LogHelper.java`
- **السطر والموقع**: السطر **37** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 32. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part19.java.txt`
- **السطر والموقع**: السطر **7225** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
Matcher matcher = patternCompile.matcher(((ZipEntry) enumerationEntries.nextElement()).getName());
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 33. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-15.java.txt`
- **السطر والموقع**: السطر **5065** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
String name = ((ZipEntry) objectRef.element).getName();
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 34. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-15.java.txt`
- **السطر والموقع**: السطر **5067** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
String name2 = ((ZipEntry) objectRef.element).getName();
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 35. [عالي] OS Command Execution Call (Runtime.exec / ProcessBuilder)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/dika/mobile/ui/web/js/C١٧١٠.java`
- **السطر والموقع**: السطر **121** (Process Execution)
- **التصنيف**: CWE-78 · CVSS 7.8
- **الوصف**: Spawning OS commands with unsanitized parameters can result in shell command injection.
- **السطر المصاب**:
```java
Process processStart = new ProcessBuilder(new String[]{"/system/bin/cat", "/proc/cpuinfo"}).start();
```
- **كيفية إغلاق الثغرة**: Avoid shell execution; use native Android APIs or strict allowlisted argument arrays.
- **مثال الإصلاح الآمن**:
```kotlin
// Avoid shell calls; if mandatory use fixed ProcessBuilder(listOf("/system/bin/id")) without user input.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 36. [عالي] Dynamic Code Loading (DexClassLoader)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part2.java.txt`
- **السطر والموقع**: السطر **8368** (ClassLoader)
- **التصنيف**: CWE-470 · CVSS 7.7
- **الوصف**: Loading external DEX/APK payloads at runtime exposes the app to tampering and Play Store policy violations.
- **السطر المصاب**:
```java
import dalvik.system.PathClassLoader;
```
- **كيفية إغلاق الثغرة**: Remove dynamic code loading or verify cryptographic signatures in read-only app directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Bundle required modules inside the signed APK/AAB rather than loading external DEX files.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/470.html

---

## 37. [عالي] Dynamic Code Loading (DexClassLoader)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part2.java.txt`
- **السطر والموقع**: السطر **8373** (ClassLoader)
- **التصنيف**: CWE-470 · CVSS 7.7
- **الوصف**: Loading external DEX/APK payloads at runtime exposes the app to tampering and Play Store policy violations.
- **السطر المصاب**:
```java
public final class C٢٤٢١ extends PathClassLoader {
```
- **كيفية إغلاق الثغرة**: Remove dynamic code loading or verify cryptographic signatures in read-only app directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Bundle required modules inside the signed APK/AAB rather than loading external DEX files.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/470.html

---

## 38. [عالي] Cleartext HTTP Traffic Permitted
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **107** (<application> / network_security_config)
- **التصنيف**: CWE-319 · CVSS 7.5
- **الوصف**: Allows unencrypted HTTP traffic prone to MitM eavesdropping and tampering.
- **السطر المصاب**:
```java
<application android:name="com.pairip.application.Application" android:theme="@style/i3" android:label="@string/bv" android:icon="@mipmap/l5" android:allowBackup="true" android:largeHeap="true" android:supportsRtl="true"
```
- **كيفية إغلاق الثغرة**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false".
- **مثال الإصلاح الآمن**:
```kotlin
// After (network_security_config.xml):
<base-config cleartextTrafficPermitted="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 39. [عالي] Cleartext HTTP Traffic Permitted
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/f.xml`
- **السطر والموقع**: السطر **3** (<application> / network_security_config)
- **التصنيف**: CWE-319 · CVSS 7.5
- **الوصف**: Allows unencrypted HTTP traffic prone to MitM eavesdropping and tampering.
- **السطر المصاب**:
```java
<base-config cleartextTrafficPermitted="true" />
```
- **كيفية إغلاق الثغرة**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false".
- **مثال الإصلاح الآمن**:
```kotlin
// After (network_security_config.xml):
<base-config cleartextTrafficPermitted="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 40. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/hl/cocos/container/C٠٣٥٤.java`
- **السطر والموقع**: السطر **110** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 41. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/hl/cocos/manager/C٠٣٥٩.java`
- **السطر والموقع**: السطر **78** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 42. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/hl/cocos/manager/C٠٣٥٩.java`
- **السطر والموقع**: السطر **165** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 43. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/turingfd/sdk/pri_mini/C٠١٠٦.java`
- **السطر والموقع**: السطر **30** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 44. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/kshark/internal/AbstractC٠٩٠٢.java`
- **السطر والموقع**: السطر **23** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 45. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part2.java.txt`
- **السطر والموقع**: السطر **7882** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 46. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **4311** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 47. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3031** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 48. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3033** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 49. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3034** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 50. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3191** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
this.f٩٥٢٤.getSettings().setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 51. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3193** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
this.f٩٥٢٤.getSettings().setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 52. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part3.java.txt`
- **السطر والموقع**: السطر **3194** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
this.f٩٥٢٤.getSettings().setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 53. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part5.java.txt`
- **السطر والموقع**: السطر **456** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 54. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part5.java.txt`
- **السطر والموقع**: السطر **4162** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
messageDigest = MessageDigest.getInstance("SHA1");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 55. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part7.java.txt`
- **السطر والموقع**: السطر **5087** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(str3.getBytes());
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 56. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part16.java.txt`
- **السطر والموقع**: السطر **78** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 57. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part22.java.txt`
- **السطر والموقع**: السطر **345** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webView.getSettings().setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 58. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-02.java.txt`
- **السطر والموقع**: السطر **4631** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
private final MessageDigest _messagedigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 59. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **794** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
return MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 60. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-24.java.txt`
- **السطر والموقع**: السطر **7674** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 61. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-29.java.txt`
- **السطر والموقع**: السطر **4324** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 62. [عالي] Weak Block / Stream Cipher Literal in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX Cipher Literal)
- **التصنيف**: CWE-327 · CVSS 7.4
- **الوصف**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر المصاب**:
```java
AES/ECB/NOPADDING
```
- **كيفية إغلاق الثغرة**: Replace ECB mode with AES/GCM/NoPadding using a random 12-byte IV.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 63. [عالي] Weak Block / Stream Cipher Literal in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Cipher Literal)
- **التصنيف**: CWE-327 · CVSS 7.4
- **الوصف**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر المصاب**:
```java
AES/ECB/NoPadding
```
- **كيفية إغلاق الثغرة**: Replace ECB mode with AES/GCM/NoPadding using a random 12-byte IV.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 64. [عالي] Weak Block / Stream Cipher Literal in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **6** (DEX Cipher Literal)
- **التصنيف**: CWE-327 · CVSS 7.4
- **الوصف**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر المصاب**:
```java
AES/ECB/NoPadding
```
- **كيفية إغلاق الثغرة**: Replace ECB mode with AES/GCM/NoPadding using a random 12-byte IV.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 65. [عالي] Weak Block / Stream Cipher Literal in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX Cipher Literal)
- **التصنيف**: CWE-327 · CVSS 7.4
- **الوصف**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر المصاب**:
```java
AES/ECB/PKCS5Padding
```
- **كيفية إغلاق الثغرة**: Replace ECB mode with AES/GCM/NoPadding using a random 12-byte IV.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 66. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **175** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.dika.mobile.room.gift.activity.SendGiftActivity" android:theme="@style/o" android:exported="true" android:launchMode="standard" android:configChanges="keyboardHidden|orientation|screenSize">
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 67. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **187** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.dika.mobile.ui.RoomNotificationActivity" android:theme="@style/o" android:exported="true" android:launchMode="standard" android:configChanges="keyboardHidden|orientation|screenSize">
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 68. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **199** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.dika.mobile.ui.launch.activity.SplashActivity" android:theme="@style/kv" android:label="@string/bv" android:exported="true" android:screenOrientation="portrait">
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 69. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **363** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity" android:theme="@style/uc" android:exported="true" android:launchMode="standard" android:configChanges="keyboardHidden|orientation|scree
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 70. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **21** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 71. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **28** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 72. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **12** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 73. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **17** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 74. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **63** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 75. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **38** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM friend_add_application WHERE
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 76. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **44** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM lstmsg where uid = '
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 77. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **45** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM msg_pin WHERE session_id='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 78. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **46** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM msg_pin WHERE uuid='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 79. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **53** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM quick_comment where uuid='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 80. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/d.xml`
- **السطر والموقع**: السطر **4** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 81. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/g.xml`
- **السطر والموقع**: السطر **5** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 82. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/h.xml`
- **السطر والموقع**: السطر **4** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 83. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/h.xml`
- **السطر والموقع**: السطر **5** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 84. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/n.xml`
- **السطر والموقع**: السطر **5** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-path name="external_path" path="." />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 85. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/n.xml`
- **السطر والموقع**: السطر **6** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-files-path name="external_files_path" path="." />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 86. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/n.xml`
- **السطر والموقع**: السطر **9** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="root-path" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 87. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **18** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libagora-rtc-sdk.so]: http://agoratest
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 88. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **21** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libagora_clear_vision_extension.so]: http://iptc.org/std/Iptc4xmpExt/2008-02-29/
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 89. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **24** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libagora_clear_vision_extension.so]: http://ns.useplus.org/ldf/xmp/1.0/
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 90. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **25** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libagora_clear_vision_extension.so]: http://www.gimp.org/xmp/
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 91. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **37** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libhigh_available_android.so]: http://nos.netease.com
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 92. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **38** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libhigh_available_android.so]: http://45.127.128.24
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 93. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **39** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libhigh_available_android.so]: http://45.127.128.25
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 94. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/turingfd/sdk/pri_mini/C٠٠٧٧.java`
- **السطر والموقع**: السطر **27** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 95. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/turingfd/sdk/pri_mini/C٠٠٧٧.java`
- **السطر والموقع**: السطر **1078** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
if (jAbs <= TimeUnit.SECONDS.toMillis(new Random().nextInt((i3 - i2) + 1) + i2)) {
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 96. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part4.java.txt`
- **السطر والموقع**: السطر **659** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 97. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part11.java.txt`
- **السطر والموقع**: السطر **3198** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 98. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part11.java.txt`
- **السطر والموقع**: السطر **3224** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
double dNextDouble = new Random().nextDouble();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 99. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part11.java.txt`
- **السطر والموقع**: السطر **3225** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
double dNextDouble2 = new Random().nextDouble();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 100. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part14.java.txt`
- **السطر والموقع**: السطر **4224** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 101. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part14.java.txt`
- **السطر والموقع**: السطر **4279** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
public final Random f٣٥٢٢ = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 102. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part14.java.txt`
- **السطر والموقع**: السطر **4567** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 103. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-13.java.txt`
- **السطر والموقع**: السطر **23** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 104. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-13.java.txt`
- **السطر والموقع**: السطر **275** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
return new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 105. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-24.java.txt`
- **السطر والموقع**: السطر **8052** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 106. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-24.java.txt`
- **السطر والموقع**: السطر **8466** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
Random random = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 107. [متوسط] Application Backup Enabled (allowBackup)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **107** (<application> / backup rules)
- **التصنيف**: CWE-921 · CVSS 5.5
- **الوصف**: Enables extracting private app data via adb backup or unrestricted cloud backups.
- **السطر المصاب**:
```java
<application android:name="com.pairip.application.Application" android:theme="@style/i3" android:label="@string/bv" android:icon="@mipmap/l5" android:allowBackup="true" android:largeHeap="true" android:supportsRtl="true"
```
- **كيفية إغلاق الثغرة**: Set android:allowBackup="false" and exclude sensitive databases/prefs in dataExtractionRules.
- **مثال الإصلاح الآمن**:
```kotlin
// After:
<application android:allowBackup="false" android:dataExtractionRules="@xml/data_extraction_rules" ... />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/921.html

---

## 108. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **25** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 109. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **6** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DES
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 110. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
RC4
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 111. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **14** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 112. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DES
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 113. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **11** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DESede
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 114. [منخفض] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX Bytecode Type Reference)
- **التصنيف**: CWE-78 · CVSS 3.8
- **الوصف**: DEX type pool references java.lang.ProcessBuilder. Confirm no user input is passed to commands.
- **السطر المصاب**:
```java
Ljava/lang/ProcessBuilder;
```
- **كيفية إغلاق الثغرة**: Audit ProcessBuilder call sites in decompiled classes.
- **مثال الإصلاح الآمن**:
```kotlin
// Use fixed allowlisted commands only.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 115. [منخفض] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX Bytecode Type Reference)
- **التصنيف**: CWE-78 · CVSS 3.8
- **الوصف**: DEX type pool references java.lang.ProcessBuilder. Confirm no user input is passed to commands.
- **السطر المصاب**:
```java
Ljava/lang/ProcessBuilder;
```
- **كيفية إغلاق الثغرة**: Audit ProcessBuilder call sites in decompiled classes.
- **مثال الإصلاح الآمن**:
```kotlin
// Use fixed allowlisted commands only.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 116. [منخفض] Native ELF Shared Library Missing Stack Canary (__stack_chk_fail)
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **52** (Native Shared Library (.so))
- **التصنيف**: CWE-120 · CVSS 3.7
- **الوصف**: No __stack_chk_fail protector symbol was found in this native .so library.
- **السطر المصاب**:
```java
ELF_NO_CANARY: lib/arm64-v8a/libndklib-common.so (No __stack_chk_fail stack protector symbol detected)
```
- **كيفية إغلاق الثغرة**: Add -fstack-protector-strong and -D_FORTIFY_SOURCE=2 to C/C++ compiler flags.
- **مثال الإصلاح الآمن**:
```kotlin
target_compile_options(native-lib PRIVATE "-fstack-protector-strong")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/120.html

---

## 117. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **223** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 118. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **366** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 119. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **369** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 120. [منخفض] Broad External Storage Permission Requested
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **61** (<uses-permission>)
- **التصنيف**: CWE-276 · CVSS 3.3
- **الوصف**: External storage is shared across older Android versions.
- **السطر المصاب**:
```java
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
```
- **كيفية إغلاق الثغرة**: Use Scoped Storage (SAF / MediaStore) and app-private internal directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Prefer OpenDocumentTree / CreateDocument SAF contracts instead of legacy storage permissions.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/276.html

---

## 121. [منخفض] Broad External Storage Permission Requested
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **63** (<uses-permission>)
- **التصنيف**: CWE-276 · CVSS 3.3
- **الوصف**: External storage is shared across older Android versions.
- **السطر المصاب**:
```java
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
```
- **كيفية إغلاق الثغرة**: Use Scoped Storage (SAF / MediaStore) and app-private internal directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Prefer OpenDocumentTree / CreateDocument SAF contracts instead of legacy storage permissions.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/276.html

---

## 122. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **14** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 123. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **17** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 124. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 125. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 126. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **24** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 127. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **32** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 128. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **920** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
<string name="google_api_key">AIzaSyChHE6NjJwnKjSkvmnYIvIGzve7nPdJerM</string>
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 129. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **922** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
<string name="google_crash_reporting_api_key">AIzaSyChHE6NjJwnKjSkvmnYIvIGzve7nPdJerM</string>
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 130. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-01.java.txt`
- **السطر والموقع**: السطر **5430** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
AnonymousClass1 anonymousClass1 = new AnonymousClass1(new OkHttpClient(), AbstractC٣١٩٠.m٩٧٨٥("https://www.googleapis.com/youtube/v3/videos?part=snippet,contentDetails&id=", this.$videoId, "&key=AIzaSyC4rhAU4q8o5vsXzluxY
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 131. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/bytecode-summaries/com.dika.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **7** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
&key=AIzaSyC4rhAU4q8o5vsXzluxYpjDNo01kG9XQGc
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

