# تقرير المكتبات الأصلية وواجهات JNI وفحص الحماية الثنائية ELF — com.dika.mobile

- **عدد ملفات `.so`**: 37
- **استدعاءات `System.loadLibrary`**: 6
- **دوال `native` المصرح بها في JADX**: 54

## 1. جدول الحماية الثنائية لمكتبات `.so` (NX / RELRO / PIE / Stack Canary)
| المكتبة | المعمارية | NX | RELRO | PIE | Stack Canary | الحجم |
| --- | --- | --- | --- | --- | --- | ---: |
| `lib/arm64-v8a/libBugly.so` | ELF64 | Yes | FULL | Yes | Yes | 186 KB |
| `lib/arm64-v8a/libBugly_Native.so` | ELF64 | Yes | FULL | Yes | Yes | 194 KB |
| `lib/arm64-v8a/libCNamaSDK.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 9212 KB |
| `lib/arm64-v8a/libagora-fdkaac.so` | ELF64 | Yes | FULL | Yes | Yes | 705 KB |
| `lib/arm64-v8a/libagora-ffmpeg.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 6793 KB |
| `lib/arm64-v8a/libagora-rtc-sdk.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 28765 KB |
| `lib/arm64-v8a/libagora-soundtouch.so` | ELF64 | Yes | FULL | Yes | Yes | 193 KB |
| `lib/arm64-v8a/libagora_clear_vision_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 9458 KB |
| `lib/arm64-v8a/libagora_content_inspect_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 1675 KB |
| `lib/arm64-v8a/libagora_video_encoder_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 578 KB |
| `lib/arm64-v8a/libaosl.so` | ELF64 | Yes | FULL | Yes | Yes | 580 KB |
| `lib/arm64-v8a/libc++_shared.so` | ELF64 | Yes | FULL | Yes | Yes | 914 KB |
| `lib/arm64-v8a/libconscrypt_jni.so` | ELF64 | Yes | FULL | Yes | Yes | 2054 KB |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | ELF64 | Yes | FULL | Yes | Yes | 6 KB |
| `lib/arm64-v8a/libdikaandroid.so` | ELF64 | Yes | FULL | Yes | Yes | 82 KB |
| `lib/arm64-v8a/libfuai.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 7886 KB |
| `lib/arm64-v8a/libglide-webp.so` | ELF64 | Yes | FULL | Yes | Yes | 402 KB |
| `lib/arm64-v8a/libhigh_available_android.so` | ELF64 | Yes | FULL | Yes | Yes | 1858 KB |
| `lib/arm64-v8a/libhttpdns.so` | ELF64 | Yes | FULL | Yes | Yes | 255 KB |
| `lib/arm64-v8a/libkoom-fast-dump.so` | ELF64 | Yes | FULL | Yes | Yes | 339 KB |
| `lib/arm64-v8a/libkoom-native.so` | ELF64 | Yes | FULL | Yes | Yes | 833 KB |
| `lib/arm64-v8a/libkoom-strip-dump.so` | ELF64 | Yes | FULL | Yes | Yes | 332 KB |
| `lib/arm64-v8a/libkoom-thread.so` | ELF64 | Yes | FULL | Yes | Yes | 910 KB |
| `lib/arm64-v8a/libkwai-android-base.so` | ELF64 | Yes | FULL | Yes | Yes | 1024 KB |
| `lib/arm64-v8a/libkwai-unwind.so` | ELF64 | Yes | FULL | Yes | Yes | 591 KB |
| `lib/arm64-v8a/libmarsxlog.so` | ELF64 | Yes | FULL | Yes | Yes | 658 KB |
| `lib/arm64-v8a/libmmkv.so` | ELF64 | Yes | FULL | Yes | Yes | 583 KB |
| `lib/arm64-v8a/libmp3lame.so` | ELF64 | Yes | FULL | Yes | Yes | 226 KB |
| `lib/arm64-v8a/libndklib-common.so` | ELF64 | Yes | FULL | Yes | No | 35 KB |
| `lib/arm64-v8a/libne_audio.so` | ELF64 | Yes | FULL | Yes | Yes | 1570 KB |
| `lib/arm64-v8a/libpl_droidsonroids_gif.so` | ELF64 | Yes | FULL | Yes | Yes | 41 KB |
| `lib/arm64-v8a/librealm-jni.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 8327 KB |
| `lib/arm64-v8a/libtraceroute.so` | ELF64 | Yes | FULL | Yes | Yes | 91 KB |
| `lib/arm64-v8a/libturingpri_mini.so` | ELF64 | Yes | FULL | Yes | Yes | 305 KB |
| `lib/arm64-v8a/libvideo_dec.so` | ELF64 | Yes | FULL | Yes | Yes | 1183 KB |
| `lib/arm64-v8a/libvideo_enc.so` | ELF64 | Yes | FULL | Yes | Yes | 1366 KB |
| `lib/arm64-v8a/libxhook_lib.so` | ELF64 | Yes | FULL | Yes | Yes | 349 KB |

## 2. تفاصيل مكتبات `.so` ورموز JNI
### `lib/arm64-v8a/libBugly.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libBugly_Native.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libCNamaSDK.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_com_faceunity_wrapper_faceunity_00024AvatarInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024RotatedImage_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024SplitViewInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_fuAuthCountWithAPIName`, `Java_com_faceunity_wrapper_faceunity_fuAvatarBindItems`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToCurrentFBO`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTextureWithTrans`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarUnbindItems`, `Java_com_faceunity_wrapper_faceunity_fuBeautifyImage`, `Java_com_faceunity_wrapper_faceunity_fuBindItems`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToInstance`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToScene`, `Java_com_faceunity_wrapper_faceunity_fuCheckDebugItem`, `Java_com_faceunity_wrapper_faceunity_fuCheckGLError`, `Java_com_faceunity_wrapper_faceunity_fuClearCacheResource`, `Java_com_faceunity_wrapper_faceunity_fuClearItemTriggerListener`, `Java_com_faceunity_wrapper_faceunity_fuClearReadbackRelated`, `Java_com_faceunity_wrapper_faceunity_fuCreateEGLContext`, `Java_com_faceunity_wrapper_faceunity_fuCreateInstance`, `Java_com_faceunity_wrapper_faceunity_fuCreateItemFromPackage`, `Java_com_faceunity_wrapper_faceunity_fuCreateScene`

### `lib/arm64-v8a/libagora-fdkaac.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-ffmpeg.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-rtc-sdk.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `JNI_OnLoad`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyRecordingStateChanged`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyPlayoutVolumeChange`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeDataIsRecorded`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeGetPlayoutData`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpen`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpenWithUrl`

### `lib/arm64-v8a/libagora-soundtouch.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_clear_vision_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_content_inspect_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_video_encoder_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (17)**: `JNI_OnLoad`, `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`

### `lib/arm64-v8a/libaosl.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_aosl_lib_aosllog_setlogmethod`

### `lib/arm64-v8a/libc++_shared.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libconscrypt_jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libdatastore_shared_counter.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_androidx_datastore_core_NativeSharedCounter_nativeTruncateFile`, `Java_androidx_datastore_core_NativeSharedCounter_nativeCreateSharedCounter`, `Java_androidx_datastore_core_NativeSharedCounter_nativeGetCounterValue`, `Java_androidx_datastore_core_NativeSharedCounter_nativeIncrementAndGetCounterValue`

### `lib/arm64-v8a/libdikaandroid.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libfuai.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libglide-webp.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libhigh_available_android.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (38)**: `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetDesc`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLBSResponse`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCount`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCountEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDL`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDLList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetName`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeInit`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeNotifyAddressSucceed`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeRegisterCallback`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdate`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdateEx`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeNotifyConnectionTypeChanged`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeSetConnectionTypeQuery`, `JNI_OnLoad`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeCreateHAvailableObject`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeExitHAvailableEnvironment`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetBusinessService`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableNetworkCommunicator`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableObject`

### `lib/arm64-v8a/libhttpdns.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_tencent_msdk_dns_base_jni_Jni_getNetworkStack`, `Java_com_tencent_msdk_dns_base_jni_Jni_sendToUnity`

### `lib/arm64-v8a/libkoom-fast-dump.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_kwai_koom_fastdump_ForkJvmHeapDumper_nativeInit`, `Java_com_kwai_koom_fastdump_ForkJvmHeapDumper_forkDump`

### `lib/arm64-v8a/libkoom-native.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libkoom-strip-dump.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_kwai_koom_javaoom_hprof_ForkStripHeapDumper_initStripDump`, `Java_com_kwai_koom_javaoom_hprof_ForkStripHeapDumper_hprofName`

### `lib/arm64-v8a/libkoom-thread.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (8)**: `JNI_OnLoad`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_disableJavaStack`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_disableNativeStack`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_start`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_refresh`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_stop`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_setThreadLeakDelay`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_enableNativeLog`

### `lib/arm64-v8a/libkwai-android-base.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libkwai-unwind.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libmarsxlog.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (15)**: `JNI_OnLoad`, `Java_com_tencent_mars_xlog_Xlog_appenderClose`, `Java_com_tencent_mars_xlog_Xlog_appenderFlush`, `Java_com_tencent_mars_xlog_Xlog_appenderOpen`, `Java_com_tencent_mars_xlog_Xlog_getLogLevel`, `Java_com_tencent_mars_xlog_Xlog_getXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_logWrite`, `Java_com_tencent_mars_xlog_Xlog_logWrite2`, `Java_com_tencent_mars_xlog_Xlog_newXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_releaseXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_setAppenderMode`, `Java_com_tencent_mars_xlog_Xlog_setConsoleLogOpen`, `Java_com_tencent_mars_xlog_Xlog_setLogLevel`, `Java_com_tencent_mars_xlog_Xlog_setMaxAliveTime`, `Java_com_tencent_mars_xlog_Xlog_setMaxFileSize`

### `lib/arm64-v8a/libmmkv.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libmp3lame.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_com_czt_mp3recorder_util_LameUtil_init`, `Java_com_czt_mp3recorder_util_LameUtil_encode`, `Java_com_czt_mp3recorder_util_LameUtil_flush`, `Java_com_czt_mp3recorder_util_LameUtil_close`

### `lib/arm64-v8a/libndklib-common.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=false)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libne_audio.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (3)**: `Java_com_netease_share_media_internal_audio_AudioProcessModule_Create`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Free`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Process`

### `lib/arm64-v8a/libpl_droidsonroids_gif.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (44)**: `Java_pl_droidsonroids_gif_GifInfoHandle_renderFrame`, `Java_pl_droidsonroids_gif_GifInfoHandle_reset`, `Java_pl_droidsonroids_gif_GifInfoHandle_setSpeedFactor`, `Java_pl_droidsonroids_gif_GifInfoHandle_seekToTime`, `Java_pl_droidsonroids_gif_GifInfoHandle_seekToFrame`, `Java_pl_droidsonroids_gif_GifInfoHandle_saveRemainder`, `Java_pl_droidsonroids_gif_GifInfoHandle_restoreRemainder`, `Java_pl_droidsonroids_gif_GifInfoHandle_free`, `Java_pl_droidsonroids_gif_GifInfoHandle_openFile`, `Java_pl_droidsonroids_gif_GifInfoHandle_openByteArray`, `Java_pl_droidsonroids_gif_GifInfoHandle_openDirectByteBuffer`, `Java_pl_droidsonroids_gif_GifInfoHandle_openStream`, `Java_pl_droidsonroids_gif_GifInfoHandle_extractNativeFileDescriptor`, `Java_pl_droidsonroids_gif_GifInfoHandle_createTempNativeFileDescriptor`, `Java_pl_droidsonroids_gif_GifInfoHandle_openNativeFileDescriptor`, `Java_pl_droidsonroids_gif_GifInfoHandle_setOptions`, `JNI_OnLoad`, `Java_pl_droidsonroids_gif_GifInfoHandle_getComment`, `Java_pl_droidsonroids_gif_GifInfoHandle_isAnimationCompleted`, `Java_pl_droidsonroids_gif_GifInfoHandle_getLoopCount`, `Java_pl_droidsonroids_gif_GifInfoHandle_setLoopCount`, `Java_pl_droidsonroids_gif_GifInfoHandle_getDuration`, `Java_pl_droidsonroids_gif_GifInfoHandle_getSourceLength`, `Java_pl_droidsonroids_gif_GifInfoHandle_getCurrentPosition`, `Java_pl_droidsonroids_gif_GifInfoHandle_getMetadataByteCount`

### `lib/arm64-v8a/librealm-jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_realm_RealmQuery_nativeSerializeQuery`, `Java_io_realm_internal_CheckedRow_nativeGetColumnCount`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnCount`, `Java_io_realm_internal_CheckedRow_nativeGetColumnKey`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnKey`, `Java_io_realm_internal_CheckedRow_nativeGetColumnType`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnType`, `Java_io_realm_internal_CheckedRow_nativeGetLong`, `Java_io_realm_internal_UncheckedRow_nativeGetLong`, `Java_io_realm_internal_CheckedRow_nativeGetBoolean`, `Java_io_realm_internal_UncheckedRow_nativeGetBoolean`, `Java_io_realm_internal_CheckedRow_nativeGetFloat`, `Java_io_realm_internal_UncheckedRow_nativeGetFloat`, `Java_io_realm_internal_CheckedRow_nativeGetDouble`, `Java_io_realm_internal_UncheckedRow_nativeGetDouble`, `Java_io_realm_internal_CheckedRow_nativeGetTimestamp`, `Java_io_realm_internal_UncheckedRow_nativeGetTimestamp`, `Java_io_realm_internal_CheckedRow_nativeGetString`, `Java_io_realm_internal_UncheckedRow_nativeGetString`, `Java_io_realm_internal_CheckedRow_nativeGetByteArray`, `Java_io_realm_internal_UncheckedRow_nativeGetByteArray`, `Java_io_realm_internal_CheckedRow_nativeGetLink`, `Java_io_realm_internal_UncheckedRow_nativeGetLink`, `Java_io_realm_internal_CheckedRow_nativeIsNullLink`, `Java_io_realm_internal_UncheckedRow_nativeIsNullLink`

### `lib/arm64-v8a/libtraceroute.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_com_netease_nimlib_net_trace_TraceRoute_execute`

### `lib/arm64-v8a/libturingpri_mini.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libvideo_dec.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libvideo_enc.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libxhook_lib.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_com_kuaishou_xhook_NativeHandler_refresh`, `Java_com_kuaishou_xhook_NativeHandler_clear`, `Java_com_kuaishou_xhook_NativeHandler_enableDebug`, `Java_com_kuaishou_xhook_NativeHandler_enableSigSegvProtection`

## 3. نقاط التحميل (`System.loadLibrary`)
- `com.czt.mp3recorder.util.LameUtil calls System.loadLibrary("mp3lame")`
- `com.dika.mobile.DikaLiveApplication calls System.loadLibrary("turingpri_mini")`
- `com.juxiao.jni.JniUtils calls System.loadLibrary("dikaandroid")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("c++_shared")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("marsxlog")`
- `pl.droidsonroids.gif.GifInfoHandle calls System.loadLibrary("pl_droidsonroids_gif")`

## 4. الدوال الأصلية (`native`)
- `com.czt.mp3recorder.util.LameUtil -> native void close()`
- `com.czt.mp3recorder.util.LameUtil -> native int encode(short[] sArr, short[] sArr2, int i, byte[] bArr)`
- `com.czt.mp3recorder.util.LameUtil -> native int flush(byte[] bArr)`
- `com.czt.mp3recorder.util.LameUtil -> native void init(int i, int i2, int i3, int i4, int i5)`
- `com.juxiao.jni.JniUtils -> native String getAk(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getAkIv(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getDk(Object obj)`
- `com.kwai.koom.fastdump.ForkJvmHeapDumper -> native boolean forkDump(String str, boolean z)`
- `com.kwai.koom.fastdump.ForkJvmHeapDumper -> native void nativeInit()`
- `com.kwai.koom.javaoom.hprof.ForkStripHeapDumper -> native void hprofName(String str)`
- `com.kwai.koom.javaoom.hprof.ForkStripHeapDumper -> native void initStripDump()`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native long nativeGetAllocIndex()`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native void nativeGetLeakAllocs(Map<String, LeakRecord> map)`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native boolean nativeInstallMonitor(String[] strArr, String[] strArr2, boolean z)`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native void nativeSetMonitorThreshold(int i)`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native void nativeUninstallMonitor()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void disableJavaStack()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void disableNativeStack()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void enableNativeLog()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void refresh()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void setThreadLeakDelay(long j)`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void start()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void stop()`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> a90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Map<Integer, String> map2, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> b90_D97A2DB9093760EF(SparseArray<Object> sparseArray, byte[] bArr, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> c90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> d90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> e90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> f90_D97A2DB9093760EF(SparseArray<Object> sparseArray, byte[] bArr, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> g90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> h90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> i90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Object obj, Object obj2, Object obj3)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native String j90_D97A2DB9093760EF()`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native byte[] k90_D97A2DB9093760EF(byte[] bArr)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void l90_D97A2DB9093760EF(InvocationHandler invocationHandler, AtomicReference<Object> atomicReference, ClassLoader classLoader)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> m90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void onServiceConnected(ComponentName componentName, IBinder iBinder)`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m1()`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m2()`
- `pl.droidsonroids.gif.GifInfoHandle -> native int createTempNativeFileDescriptor()`
- `pl.droidsonroids.gif.GifInfoHandle -> native int extractNativeFileDescriptor(FileDescriptor fileDescriptor, boolean z)`
- `pl.droidsonroids.gif.GifInfoHandle -> native void free(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long getAllocationByteCount(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getDuration(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getHeight(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getLoopCount(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long getMetadataByteCount(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getNumberOfFrames(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getWidth(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openByteArray(byte[] bArr)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openDirectByteBuffer(ByteBuffer byteBuffer)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openFile(String str)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openNativeFileDescriptor(int i, long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openStream(InputStream inputStream)`
