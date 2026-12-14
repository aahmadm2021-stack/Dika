// Compact Security-Complete Dalvik Bytecode Summary for classes4.dex
// Total Strings Indexed: 48093 of 48093 (465 security indicators preserved)
// Defined Classes: 5502

// === Security-Relevant Symbols, APIs & String Literals (465 matched — 100% preserved) ===
AES/ECB/NoPadding
AES/ECB/PKCS5Padding
ALLOW_ALL_HOSTNAME_VERIFIER
DES
DESEDE
DESede
EC_KEY_get_private_key
EVP_marshal_private_key
EVP_parse_private_key
Lcom/tongdaxing/xchat_framework/im/ping/HttpsUtils$UnSafeTrustManager;
Ljava/security/KeyStore$PrivateKeyEntry;
Ljava/security/PrivateKey;
Ljava/security/interfaces/ECPrivateKey;
Ljava/security/interfaces/RSAPrivateKey;
Ljava/security/spec/ECPrivateKeySpec;
Ljava/security/spec/RSAPrivateKeySpec;
Lorg/conscrypt/OpenSSLECPrivateKey;
Lorg/conscrypt/OpenSSLRSAPrivateKey;
MD5
Must use ECPrivateKeySpec or PKCS8EncodedKeySpec; was 
OpenSSLECPrivateKey{params={
OpenSSLKeyHolder|java.security.interfaces.ECPrivateKey
OpenSSLKeyHolder|java.security.interfaces.RSAPrivateKey|java.security.interfaces.ECPrivateKey|java.security.interfaces.RSAPublicKey
OpenSSLRSAPrivateKey{modulus=
OpenSSLRSAPrivateKey|java.security.interfaces.RSAPrivateKey|
PEM_read_bio_PrivateKey
SHA-1
SHA1
STANDARD_EC_PRIVATE_KEY_INTERFACE_CLASS_NAME
STANDARD_RSA_PRIVATE_KEY_INTERFACE_CLASS_NAME
See also http://www.slf4j.org/codes.html#replay
See also http://www.slf4j.org/codes.html#substituteLogger
See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.
See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation
See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.
See http://www.slf4j.org/codes.html#version_mismatch for further details.
UnSafeTrustManager
channelIdPrivateKey
checkServerTrusted
ecSignDigestWithPrivateKey
fromECPrivateKeyForTLSStackOnly
fromPrivateKey
fromPrivateKeyForTLSStackOnly
fromPrivateKeyPemInputStream
getECPrivateKeyWrapper
getPrivateKey
getRSAPrivateKeyWrapper
java.security.interfaces.ECPrivateKey
java.security.interfaces.RSAPrivateKey
mOpenSslPrivateKey
md5
org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit
rc4
rsaDecryptWithPrivateKey
rsaOpWithPrivateKey
rsaSignDigestWithPrivateKey
setChannelIdPrivateKey
setJavaScriptEnabled
setLocalCertsAndPrivateKey
sha1
signDigestWithPrivateKey
usingPrivateKey
wrapJCAPrivateKeyForTLSStackOnly
wrapPrivateKey
 APPLICATION LEAKS\n\nReferences underlined with "~~~" are likely causes.\nLearn more at https://squ.re/leaks.\n
 LIBRARY LEAKS\n\nA Library Leak is a leak caused by a known bug in 3rd party code that you do not have control over.\nSee https://square.github.io/leakcanary/fundamentals-how-leakcanary-works/#4-categorizing-leaks\n
 cipherSuite=
 does not support RxJava. See https://realm.io/docs/java/latest/#rxjava for more details.
 which is not an existing directory. See https://issuetracker.google.com/issues/36918154
$SwitchMap$org$conscrypt$OpenSSLCipher$Mode
$SwitchMap$org$conscrypt$OpenSSLCipher$Padding
====================================\nHEAP ANALYSIS FAILED\n\nYou can report this failure at https://github.com/square/leakcanary/issues\nPlease provide the stacktrace, metadata and the heap dump file.\n====================================\nSTACKTRACE\n\n
ACCESS_TOKEN_HAS_EXPIRED_SINCE_PASSWORD_CHANGED
AUTH_PASSWORD_ERROR
AccessibilityNodeInfo has a static sPool of AccessibilityNodeInfo. When AccessibilityNodeInfo instances are released back in the pool, AccessibilityNodeInfo.clear() does not clear the mOriginalText field, which causes spans to leak which in turns causes TextView.ChangeWatcher to leak and the whole view hierarchy. Introduced here: https://android.googlesource.com/platform/frameworks/base/+/193520e3dff5248ddcf8435203bf99d2ba667219%5E%21/core/java/android/view/accessibility/AccessibilityNodeInfo.java
AccountManager$AmsTask$Response is a stub and is held in memory by native code, probably because the reference to the response in the other process hasn't been cleared. AccountManager$AmsTask is holding on to the activity reference to use for launching a new sub- Activity. Tracked here: https://code.google.com/p/android/issues/detail?id=173689 Fix: Pass a null activity reference to the AccountManager methods and then deal with the returned future to to get the result and correctly start an activity when it's available.
ActivityChooserModel holds a static reference to the last set ActivityChooserModelPolicy which can be an activity context. Tracked here: https://code.google.com/p/android/issues/detail?id=172659 Hack: https://gist.github.com/andaag/b05ab66ed0f06167d6e0
Alg.Alias.Cipher.1.2.840.113549.3.4
Alg.Alias.Cipher.2.16.840.1.101.3.4.1.26
Alg.Alias.Cipher.2.16.840.1.101.3.4.1.46
Alg.Alias.Cipher.2.16.840.1.101.3.4.1.6
Alg.Alias.Cipher.AES/CBC/PKCS7Padding
Alg.Alias.Cipher.AES/ECB/PKCS7Padding
Alg.Alias.Cipher.AES_128/CBC/PKCS7Padding
Alg.Alias.Cipher.AES_128/ECB/PKCS7Padding
Alg.Alias.Cipher.AES_256/CBC/PKCS7Padding
Alg.Alias.Cipher.AES_256/ECB/PKCS7Padding
Alg.Alias.Cipher.ARCFOUR
Alg.Alias.Cipher.ChaCha20-Poly1305
Alg.Alias.Cipher.DESEDE/CBC/PKCS7Padding
Alg.Alias.Cipher.GCM
Alg.Alias.Cipher.OID.1.2.840.113549.3.4
Alg.Alias.Cipher.PBEWithHmacSHA1AndAES_128
Alg.Alias.Cipher.PBEWithHmacSHA1AndAES_256
Alg.Alias.Cipher.PBEWithHmacSHA224AndAES_128
Alg.Alias.Cipher.PBEWithHmacSHA224AndAES_256
Alg.Alias.Cipher.PBEWithHmacSHA256AndAES_128
Alg.Alias.Cipher.PBEWithHmacSHA256AndAES_256
Alg.Alias.Cipher.PBEWithHmacSHA384AndAES_128
Alg.Alias.Cipher.PBEWithHmacSHA384AndAES_256
Alg.Alias.Cipher.PBEWithHmacSHA512AndAES_128
Alg.Alias.Cipher.PBEWithHmacSHA512AndAES_256
Alg.Alias.Cipher.RC4
Alg.Alias.Cipher.RSA/None/NoPadding
Alg.Alias.Cipher.RSA/None/OAEPPadding
Alg.Alias.Cipher.RSA/None/OAEPWithSHA-1AndMGF1Padding
Alg.Alias.Cipher.RSA/None/OAEPWithSHA-224AndMGF1Padding
Alg.Alias.Cipher.RSA/None/OAEPWithSHA-256AndMGF1Padding
Alg.Alias.Cipher.RSA/None/OAEPWithSHA-384AndMGF1Padding
Alg.Alias.Cipher.RSA/None/OAEPWithSHA-512AndMGF1Padding
Alg.Alias.Cipher.RSA/None/PKCS1Padding
Alg.Alias.SecretKeyFactory.TDEA
Alg.Alias.TrustManagerFactory.X509
Android Q added a new android.app.IRequestFinishCallback$Stub class. android.app.Activity creates an implementation of that interface as an anonymous subclass. That anonymous subclass has a reference to the activity. Another process is keeping the android.app.IRequestFinishCallback$Stub reference alive long after Activity.onDestroyed() has been called, causing the activity to leak. Fix: You can "fix" this leak by overriding Activity.onBackPressed() and calling Activity.finishAfterTransition(); instead of super if the activity is task root and the fragment stack is empty. Tracked here: https://issuetracker.google.com/issues/139738913
At least one cipher suite is required
CLIENT_SECRET_MISMATCH
Cipher not initialized
Cipher.
ClipboardUIManager is a static singleton that leaks an activity context. Fix: trigger a call to ClipboardUIManager.getInstance() in Application.onCreate() , so that the ClipboardUIManager instance gets cached with a reference to the application context. Example: https://gist.github.com/cypressious/91c4fb1455470d803a602838dfcd5774
ConnectionSpec(cipherSuites=
ConnectivityManager has a sInstance field that is set when the first ConnectivityManager instance is created. ConnectivityManager has a mContext field. When calling activity.getSystemService(Context.CONNECTIVITY_SERVICE) , the first ConnectivityManager instance is created with the activity context and stored in sInstance. That activity context then leaks forever. Until this is fixed, app developers can prevent this leak by making sure the ConnectivityManager is first created with an App Context. E.g. in some static init do: context.getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE) Tracked here: https://code.google.com/p/android/issues/detail?id=198852 Introduced here: https://github.com/android/platform_frameworks_base/commit/e0bef71662d81caaaa0d7214fb0bef5d39996a69
CustomTrustRootIndex(trustManager=
DEFAULT_PSK_CIPHER_SUITES
DEFAULT_X509_CIPHER_SUITES
DESEDESecretKeyFactory
DecorView isn't leaking but its mDecorViewSupport field holds\na MultiWindowDecorSupport which has a mWindow field which holds a leaking PhoneWindow.\nDecorView.mDecorViewSupport doesn't exist in AOSP.\nFiled here: https://github.com/square/leakcanary/issues/1819
DisabledHostnameVerifier
EVP_CIPHER_CTX
EVP_CIPHER_CTX_block_size
EVP_CIPHER_CTX_free
EVP_CIPHER_CTX_new
EVP_CIPHER_CTX_set_key_length
EVP_CIPHER_CTX_set_padding
EVP_CIPHER_iv_length
EVP_CipherFinal_ex
EVP_CipherInit_ex
EVP_CipherUpdate
EVP_get_cipherbyname
Editor inserts a special span, which has a reference to the EditText. That span is a NoCopySpan, which makes sure it gets dropped when creating a new SpannableStringBuilder from a given CharSequence. TextView.onSaveInstanceState() does a copy of its mText before saving it in the bundle. Prior to KitKat, that copy was done using the SpannableString constructor, instead of SpannableStringBuilder. The SpannableString constructor does not drop NoCopySpan spans. So we end up with a saved state that holds a reference to the textview and therefore the entire view hierarchy & activity context. Fix: https://github.com/android/platform_frameworks_base/commit/af7dcdf35a37d7a7dbaad7d9869c1c91bce2272b . To fix this, you could override TextView.onSaveInstanceState(), and then use reflection to access TextView.SavedState.mText and clear the NoCopySpan spans.
GestureBoostManager is a static singleton that leaks an activity context. Fix: https://github.com/square/leakcanary/issues/696#issuecomment-296420756
INVALID_CIPHER
In AOSP the Resources class does not have a context. Here we have ZygoteInit.mResources (static field) holding on to a Resources instance that has a context that is the activity. Observed here: https://github.com/square/leakcanary/issues/1#issue-74450184
In AOSP the ViewConfiguration class does not have a context. Here we have ViewConfiguration.sConfigurations (static field) holding on to a ViewConfiguration instance that has a context that is the activity. Observed here: https://github.com/square/leakcanary/issues/1#issuecomment-100324683
In Android 11 DP 2 ApplicationPackageManager.HasSystemFeatureQuery was an inner class.\nIntroduced in https://cs.android.com/android/_/android/platform/frameworks/base/+/89608118192580ffca026b5dacafa637a556d578\nFixed in https://cs.android.com/android/_/android/platform/frameworks/base/+/1f771846c51148b7cb6283e6dc82a216ffaa5353\nRelated blog: https://dev.to/pyricau/beware-packagemanager-leaks-223g
In Android P, ViewLocationHolder has an mRoot field that is not cleared in its clear() method. Introduced in https://github.com/aosp-mirror/platform_frameworks_base/commit/86b326012813f09d8f1de7d6d26c986a909d Bug report: https://issuetracker.google.com/issues/112792715
Invalid cipher list returned by get_cipher_names
Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980
Landroid/content/SharedPreferences$Editor;
Landroid/content/SharedPreferences;
Landroid/net/http/X509TrustManagerExtensions;
LayoutTransition leaks parent ViewGroup through ViewTreeObserver.OnPreDrawListener When triggered, this leaks stays until the window is destroyed. Tracked here: https://code.google.com/p/android/issues/detail?id=171830
Lcom/tongdaxing/xchat_framework/http_image/http/BaseHttpClient$SSLSocketFactoryEx$1;
Lcom/tongdaxing/xchat_framework/http_image/http/BaseHttpClient$SSLSocketFactoryEx;
Lcom/tongdaxing/xchat_framework/im/ping/HttpsUtils$MyTrustManager;
Ljava/net/PasswordAuthentication;
Ljava/security/KeyStore$PasswordProtection;
Ljavax/crypto/Cipher;
Ljavax/crypto/CipherSpi;
Ljavax/crypto/SecretKey;
Ljavax/crypto/SecretKeyFactory;
Ljavax/crypto/SecretKeyFactorySpi;
Ljavax/crypto/spec/SecretKeySpec;
Ljavax/net/ssl/HostnameVerifier;
Ljavax/net/ssl/SSLSocketFactory;
Ljavax/net/ssl/TrustManager;
Ljavax/net/ssl/TrustManagerFactory;
Ljavax/net/ssl/TrustManagerFactorySpi;
Ljavax/net/ssl/X509ExtendedTrustManager;
Ljavax/net/ssl/X509TrustManager;
Lokhttp3/CipherSuite$Companion$ORDER_BY_NAME$1;
Lokhttp3/CipherSuite$Companion;
Lokhttp3/CipherSuite;
Lokhttp3/internal/platform/ConscryptPlatform$DisabledHostnameVerifier;
Lokhttp3/internal/tls/OkHostnameVerifier;
Lorg/apache/http/conn/ssl/SSLSocketFactory;
Lorg/apache/http/conn/ssl/X509HostnameVerifier;
Lorg/conscrypt/ConscryptHostnameVerifier;
Lorg/conscrypt/DESEDESecretKeyFactory;
Lorg/conscrypt/NativeRef$EVP_CIPHER_CTX;
Lorg/conscrypt/OkHostnameVerifier;
Lorg/conscrypt/OpenSSLAeadCipher;
Lorg/conscrypt/OpenSSLAeadCipherAES$GCM$AES_128;
Lorg/conscrypt/OpenSSLAeadCipherAES$GCM$AES_256;
Lorg/conscrypt/OpenSSLAeadCipherAES$GCM;
Lorg/conscrypt/OpenSSLAeadCipherAES$GCM_SIV$AES_128;
Lorg/conscrypt/OpenSSLAeadCipherAES$GCM_SIV$AES_256;
Lorg/conscrypt/OpenSSLAeadCipherAES$GCM_SIV;
Lorg/conscrypt/OpenSSLAeadCipherAES;
Lorg/conscrypt/OpenSSLAeadCipherChaCha20;
Lorg/conscrypt/OpenSSLCipher$Mode;
Lorg/conscrypt/OpenSSLCipher$Padding;
Lorg/conscrypt/OpenSSLCipher;
Lorg/conscrypt/OpenSSLCipherChaCha20;
Lorg/conscrypt/OpenSSLCipherRSA$DirectRSA;
Lorg/conscrypt/OpenSSLCipherRSA$OAEP$SHA1;
Lorg/conscrypt/OpenSSLCipherRSA$OAEP$SHA224;
Lorg/conscrypt/OpenSSLCipherRSA$OAEP$SHA256;
Lorg/conscrypt/OpenSSLCipherRSA$OAEP$SHA384;
Lorg/conscrypt/OpenSSLCipherRSA$OAEP$SHA512;
Lorg/conscrypt/OpenSSLCipherRSA$OAEP;
Lorg/conscrypt/OpenSSLCipherRSA$PKCS1;
Lorg/conscrypt/OpenSSLCipherRSA$Raw;
Lorg/conscrypt/OpenSSLCipherRSA;
Lorg/conscrypt/OpenSSLEvpCipher;
Lorg/conscrypt/OpenSSLEvpCipherAES$1;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES$CBC$NoPadding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES$CBC$PKCS5Padding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES$CBC;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES$CTR;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES$ECB$NoPadding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES$ECB$PKCS5Padding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES$ECB;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_128$CBC$NoPadding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_128$CBC$PKCS5Padding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_128$CBC;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_128$CTR;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_128$ECB$NoPadding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_128$ECB$PKCS5Padding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_128$ECB;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_128;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_256$CBC$NoPadding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_256$CBC$PKCS5Padding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_256$CBC;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_256$CTR;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_256$ECB$NoPadding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_256$ECB$PKCS5Padding;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_256$ECB;
Lorg/conscrypt/OpenSSLEvpCipherAES$AES_256;
Lorg/conscrypt/OpenSSLEvpCipherAES;
Lorg/conscrypt/OpenSSLEvpCipherARC4;
Lorg/conscrypt/OpenSSLEvpCipherDESEDE$1;
Lorg/conscrypt/OpenSSLEvpCipherDESEDE$CBC$NoPadding;
Lorg/conscrypt/OpenSSLEvpCipherDESEDE$CBC$PKCS5Padding;
Lorg/conscrypt/OpenSSLEvpCipherDESEDE$CBC;
Lorg/conscrypt/OpenSSLEvpCipherDESEDE;
Lorg/conscrypt/OpenSSLSocketFactoryImpl;
Lorg/conscrypt/TrustManagerFactoryImpl;
Lorg/conscrypt/TrustManagerImpl$1;
Lorg/conscrypt/TrustManagerImpl$ExtendedKeyUsagePKIXCertPathChecker;
Lorg/conscrypt/TrustManagerImpl$TrustAnchorComparator;
Lorg/conscrypt/TrustManagerImpl;
MediaSessionLegacyHelper is a static singleton that is lazily instantiated and keeps a reference to the context it's given the first time MediaSessionLegacyHelper.getHelper() is called. This leak was introduced in android-5.0.1_r1 and fixed in Android 5.1.0_r1 by calling context.getApplicationContext(). Fix: https://github.com/android/platform_frameworks_base/commit/9b5257c9c99c4cb541d8e8e78fb04f008b1a9091 To fix this, you could call MediaSessionLegacyHelper.getHelper() early in Application.onCreate() and pass it the application context.
Must be NoPadding for AEAD ciphers
MyTrustManager
No X.509 TrustManager
No X509TrustManager in among default TrustManagers: 
Null SecretKey
Only SecretKey is supported
OpenSSLAeadCipherAES$GCM
OpenSSLAeadCipherAES$GCM$AES_128
OpenSSLAeadCipherAES$GCM$AES_256
OpenSSLAeadCipherAES$GCM_SIV
OpenSSLAeadCipherAES$GCM_SIV$AES_128
OpenSSLAeadCipherAES$GCM_SIV$AES_256
OpenSSLAeadCipherChaCha20
OpenSSLCipherChaCha20
OpenSSLCipherRSA$OAEP$SHA1
OpenSSLCipherRSA$OAEP$SHA224
OpenSSLCipherRSA$OAEP$SHA256
OpenSSLCipherRSA$OAEP$SHA384
OpenSSLCipherRSA$OAEP$SHA512
OpenSSLCipherRSA$PKCS1
OpenSSLCipherRSA$Raw
OpenSSLEvpCipherAES$AES$CBC$NoPadding
OpenSSLEvpCipherAES$AES$CBC$PKCS5Padding
OpenSSLEvpCipherAES$AES$CTR
OpenSSLEvpCipherAES$AES$ECB$NoPadding
OpenSSLEvpCipherAES$AES$ECB$PKCS5Padding
OpenSSLEvpCipherAES$AES_128$CBC$NoPadding
OpenSSLEvpCipherAES$AES_128$CBC$PKCS5Padding
OpenSSLEvpCipherAES$AES_128$ECB$NoPadding
OpenSSLEvpCipherAES$AES_128$ECB$PKCS5Padding
OpenSSLEvpCipherAES$AES_256$CBC$NoPadding
OpenSSLEvpCipherAES$AES_256$CBC$PKCS5Padding
OpenSSLEvpCipherAES$AES_256$ECB$NoPadding
OpenSSLEvpCipherAES$AES_256$ECB$PKCS5Padding
OpenSSLEvpCipherARC4
OpenSSLEvpCipherDESEDE$CBC$NoPadding
OpenSSLEvpCipherDESEDE$CBC$PKCS5Padding
Prior to Android 5, SpeechRecognizer.InternalListener was a non static inner class and leaked the SpeechRecognizer which leaked an activity context. Fixed in AOSP: https://github.com/android/platform_frameworks_base/commit /b37866db469e81aca534ff6186bdafd44352329b
Prior to Android M, VideoView required audio focus from AudioManager and never abandoned it, which leaks the Activity context through the AudioManager. The root of the problem is that AudioManager uses whichever context it receives, which in the case of the VideoView example is an Activity, even though it only needs the application's context. The issue is fixed in Android M, and the AudioManager now uses the application's context. Tracked here: https://code.google.com/p/android/issues/detail?id=152173 Fix: https://gist.github.com/jankovd/891d96f476f7a9ce24e2
RealmTransformer doesn't seem to be applied. Please update the project configuration to use the Realm Gradle plugin. See https://docs.mongodb.com/realm/sdk/android/install/#customize-dependecies-defined-by-the-realm-gradle-plugin
RxJava seems to be missing from the classpath. Remember to add it as an implementation dependency. See https://github.com/realm/realm-java/tree/master/examples/rxJavaExample for more details.
SSL3_RT_CHANGE_CIPHER_SPEC
SSLSocketFactoryEx
SSLSocketFactoryEx load error.
SSL_CIPHER_get_kx_name
SSL_OP_CIPHER_SERVER_PREFERENCE
SSL_SESSION_cipher
SSL_get_ciphers
SSL_get_current_cipher
SSL_set_cipher_lists
SUPPORTED_LEGACY_CIPHER_SUITES_SET
SUPPORTED_TLS_1_2_CIPHER_SUITES
SUPPORTED_TLS_1_2_CIPHER_SUITES_SET
SUPPORTED_TLS_1_3_CIPHER_SUITES
SUPPORTED_TLS_1_3_CIPHER_SUITES_SET
Samsung added a static mContext field to ActivityManager, holds a reference to the activity. Observed here: https://github.com/square/leakcanary/issues/177 Fix in comment: https://github.com/square/leakcanary/issues/177#issuecomment-222724283
Samsung added a static mContext_static field to AudioManager, holds a reference to the activity. Observed here: https://github.com/square/leakcanary/issues/32
SecretKey is not a parity-adjusted DESEDE key
SecretKeyFactory.DESEDE
SecretKeySpec is not a parity-adjusted DESEDE key
SemEmergencyManager is a static singleton that leaks a DecorContext. Fix: https://gist.github.com/jankovd/a210460b814c04d500eb12025902d60d
SpellCheckerSessionListenerImpl.mHandler is leaking destroyed Activity when the SpellCheckerSession is closed before the service is connected. Tracked here: https://code.google.com/p/android/issues/detail?id=172542
TICKET_HAS_EXPIRED_SINCE_PASSWORD_CHANGED
TextInputLayout_passwordToggleContentDescription
TextInputLayout_passwordToggleDrawable
TextInputLayout_passwordToggleEnabled
TextInputLayout_passwordToggleTint
TextInputLayout_passwordToggleTintMode
TextLine.sCached is a pool of 3 TextLine instances. TextLine.recycle() has had at least two bugs that created memory leaks by not correctly clearing the recycled TextLine instances. The first was fixed in android-5.1.0_r1: https://github.com/android/platform_frameworks_base/commit/893d6fe48d37f71e683f722457bea646994a10 The second was fixed, not released yet: https://github.com/android/platform_frameworks_base/commit/b3a9bc038d3a218b1dbdf7b5668e3d6c12be5e To fix this, you could access TextLine.sCached and clear the pool every now and then (e.g. on activity destroy).
TextToSpeech.shutdown() does not release its references to context objects. Furthermore, TextToSpeech instances cannot be garbage collected due to other process keeping the references, resulting the context objects leaked. Developers might be able to mitigate the issue by passing application context to TextToSpeech constructor. Tracked at: https://github.com/square/leakcanary/issues/1210 and https://issuetracker.google.com/issues/129250419
The EditText Blink of the Cursor is implemented using a callback and Messages, which trigger the display of the Cursor. If an AlertDialog or DialogFragment that contains a blinking cursor is detached, a message is posted with a delay after the dialog has been closed and as a result leaks the Activity. This can be fixed manually by calling TextView.setCursorVisible(false) in the dismiss() method of the dialog. Tracked here: https://code.google.com/p/android/issues/detail?id=188551 Fixed in AOSP: https://android.googlesource.com/platform/frameworks/base/+/5b734f2430e9f26c769d6af8ea5645e390fcf5af%5E%21/
The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection
The coroutines framework is missing from the classpath. Remember to add it as an implementation dependency. See https://github.com/Kotlin/kotlinx.coroutines#android for more details
The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | 
The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | 
The singleton InputMethodManager is holding a reference to mCurRootView long after the activity has been destroyed. Observed on ICS MR1: https://github.com/square/leakcanary/issues/1#issuecomment-100579429 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414
The static method MediaScannerConnection.scanFile() takes an activity context but the service might not disconnect after the activity has been destroyed. Tracked here: https://code.google.com/p/android/issues/detail?id=173788 Fix: Create an instance of MediaScannerConnection yourself and pass in the application context. Call connect() and disconnect() manually.
TrustManagerFactory is not initialized
TrustManagerFactory.PKIX
USERNAME_PASSWORD_MISMATCH
Unsupported cipher algorithm: 
UserManager has a static sInstance field that creates an instance and caches it the first time UserManager.get() is called. This instance is created with the outer context (which is an activity base context). Tracked here: https://code.google.com/p/android/issues/detail?id=173789 Introduced by: https://github.com/android/platform_frameworks_base/commit/27db46850b708070452c0ce49daf5f79503fbde6 Fix: trigger a call to UserManager.get() in Application.onCreate(), so that the UserManager instance gets cached with a reference to the application context.
When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414
[Ljavax/net/ssl/TrustManager;
[Lokhttp3/CipherSuite;
[Lorg/conscrypt/OpenSSLCipher$Mode;
[Lorg/conscrypt/OpenSSLCipher$Padding;
^(?i)((http|https):\/\/).*[\/|?|#].*\b(password|o?auth|o?auth.?token|access|access.?token)\b
^(?i)(?!(http|https):).*(:|:.*\b)(password|o?auth|o?auth.?token|access|access.?token)\b
android.appwidget.AppWidgetHost$Callbacks is a stub and is held in memory native code. The reference to the `mContext` was not being cleared, which caused the Callbacks instance to retain this reference Fixed in AOSP: https://github.com/android/platform_frameworks_base/commit/7a96f3c917e0001ee739b65da37b2fadec7d7765
auth.password
avd_hide_password
avd_show_password
checkEnabledCipherSuites
chooseTrustManager
cipher is not initialized
cipherCtx
cipherSuite
cipherSuite 
cipherSuite == 
cipherSuite == null
cipherSuiteFromJava
cipherSuiteToJava
cipherSuites
cipherSuites == null
cipherSuitesIntersection
cipherSuites[
cloneWithTrustManager
com.android.org.conscrypt.OpenSSLSocketFactoryImpl
confirm_password
confirm_password_fail
createDefaultX509TrustManager
defaultHostnameVerifier
defaultTrustManager
defaultX509TrustManager
delete from "
design_password_eye
edit_password_selectable
enabledCipherSuites
engineGetTrustManagers
execSQL
filterFromCipherSuites
findFirstX509TrustManager
forget_password
getBaseCipherName
getCipherBlockSize
getCipherKeyTypes
getCipherName
getCipherSuite
getDefaultCipherSuites
getDefaultHostnameVerifier
getDefaultX509TrustManager
getDelegatingTrustManager
getEnabledCipherSuites
getHostnameVerifier
getPassword
getRawQuery
getSharedPreferences
getSslSocketFactory
getSupportedCipherSuites
getTrustManagers
getUseCipherSuitesOrder
getX509TrustManager
get_EVP_CIPHER_CTX_buf_len
get_EVP_CIPHER_CTX_final_used
get_cipher_names
hide_password_duration
hostnameVerifier
https://api2.branch.io/
https://app.link/_strong_match?os=
https://bnc.lt/a/
https://cdn.branch.io/
https://console.firebase.google.com/project/
https://game-res.dikalive.com/dika
https://game.dikalive.com
https://res.dikalive.com/
https://res.dikalive.com/gift/
https://www.dikalive.com/
input_password
javax.net.ssl.keyStorePassword
javax.net.ssl.trustStorePassword
key must be a SecretKey
localTrustManager
login_password_contact_click
login_password_forget_click
login_password_next_click
login_password_tip
no cipher suites for cleartext connections
null cannot be cast to non-null type javax.net.ssl.X509TrustManager
password
passwordToggleContentDescription
passwordToggleDrawable
passwordToggleEnabled
passwordToggleTint
passwordToggleTintMode
password_error_input_again
password_login
password_toggle
password_toggle_content_description
path_password_eye
path_password_eye_mask_strike_through
path_password_eye_mask_visible
path_password_strike_through
please_input_room_password
please_set_room_password
prepareTrustManager
provideTrustManager
provideTrustManagerByDefault
putRSACipherImplClass
putSymmetricCipherImplClass
rawQuery
register_check_password
requestPasswordAuthentication
reset_login_password
reset_password
reset_password_success
room_password
room_set_password
room_set_password_tip
rtcSharedPreferences
sSLSocketFactory
select DISTINCT tbl_name from sqlite_master;
setDefaultHostnameVerifier
setEnabledCipherSuites
setHostnameVerifier
setUseCipherSuitesOrder
show_password_duration
sslSocket.enabledCipherSuites
sslSocketFactory == null
sslSocketFactoryClass
supportedCipherSuites
supportedCipherSuites[indexOfFallbackScsv]
supportsX509ExtendedTrustManager
trustManager
trustManager.acceptedIssuers
two_passwords_are_different
useCipherSuitesOrder
wrapHostnameVerifier
x509TrustManager
x509TrustManager == null
x509TrustManagerExtensions
x509TrustManagerExtensio…ficates, "RSA", hostname)

// === Sample Defined Classes (0) ===
