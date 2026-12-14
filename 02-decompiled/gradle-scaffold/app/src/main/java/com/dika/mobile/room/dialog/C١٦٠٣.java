package com.dika.mobile.room.dialog;

import android.media.MediaPlayer;
import android.os.Vibrator;
import android.view.View;
import androidx.concurrent.futures.C٠٢٢١;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import androidx.work.impl.constraints.C١٠٢٤;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.activity.C١٦٥٤;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogRecordVoiceBinding;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.manager.recording.RecorderManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.आऔङफ;
import kotlinx.coroutines.पखऊय;
import kotlinx.coroutines.मळझॵ;
import p١٨٩.InterfaceC٣٣٨٧;

@Metadata
public final class C١٦٠٣ extends AbstractKeyEventCallbackC١٤٤٤<InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧, ऩॠओय.ओथऱछ {

    public static final /* synthetic */ kotlin.reflect.ऴइवम[] f٥٨٢٣;

    public static final ॠडउऎ.ॺलऎऑ f٥٨٢٤;

    public C١٦٥٤ f٥٨٢٥;

    public मळझॵ f٥٨٢٧;

    public RecorderManager f٥٨٢٨;

    public boolean f٥٨٣٠;

    public final ङऎअइ f٥٨٢٩ = new ङऎअइ(new C١٠٢٤(this, 6));

    public String f٥٨٢٦ = "";

    static {
        kotlin.reflect.ऴइवम propertyReference1Impl = new PropertyReference1Impl(C١٦٠٣.class, "mBinding", "getMBinding()Lcom/tongdaxing/erban/databinding/DialogRecordVoiceBinding;", 0);
        kotlin.jvm.internal.छऎएध.ओथऱछ.getClass();
        f٥٨٢٣ = new kotlin.reflect.ऴइवम[]{propertyReference1Impl};
        f٥٨٢٤ = new ॠडउऎ.ॺलऎऑ(9);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.fd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initiate() {
        setCancelable(false);
    }

    public final void onCompletion() {
        m٥٤٨٣().btnRecord.setImageResource(R.mipmap.ic);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onDestroyView() {
        super.onDestroyView();
        m٥٤٨٠();
    }

    public final void onPause() {
        super.onPause();
        m٥٤٨٠();
    }

    public final void onSetListener() {
        ऩॠओय.षग़य़ख.इॡॵग.ऴइवम().इॡॵग(this);
        final int i = 1;
        m٥٤٨٣().btnClose.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.dialog.दॾउऑ

            public final /* synthetic */ C١٦٠٣ f٥٨٣٥;

            {
                this.f٥٨٣٥ = this;
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.dialog.ढऒॶख़, java.lang.Object, ऩॠओय.ओथऱछ] */
            public final void onClick(View view) throws IllegalStateException, IOException {
                String recordFilePath;
                ?? r4 = this.f٥٨٣٥;
                switch (i) {
                    case 0:
                        ॠडउऎ.ॺलऎऑ r5 = C١٦٠٣.f٥٨٢٤;
                        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        } else if (r4.f٥٨٢٦.length() == 0) {
                            RecorderManager recorderManager = r4.f٥٨٢٨;
                            if (recorderManager != null && recorderManager.isRecording()) {
                                r4.m٥٤٨٥();
                            } else {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_begin");
                                RecorderManager recorderManager2 = RecorderManager.getInstance(String.valueOf(System.currentTimeMillis()));
                                r4.f٥٨٢٨ = recorderManager2;
                                if (recorderManager2 != null) {
                                    recorderManager2.start();
                                }
                                मळझॵ r1 = r4.f٥٨٢٧;
                                if (r1 != null) {
                                    r1.cancel((CancellationException) null);
                                }
                                C٠٢٢١ r2 = पखऊय.ओथऱछ(com.tongdaxing.erban.libcommon.ext.षग़य़ख.ओथऱछ);
                                यअईओ.इॡॵग r3 = आऔङफ.ओथऱछ;
                                r4.f٥٨٢٧ = पखऊय.ॿऋओह(r2, kotlinx.coroutines.internal.छकवध.ओथऱछ, (CoroutineStart) null, new UserRecordVoiceDialog$startRealTimeAudio$1(r4, null), 2);
                                r4.m٥٤٨٣().btnRecord.setImageResource(R.mipmap.ib);
                                long[] jArr = {0, 50};
                                Object systemService = AbstractC١٢٩٥.m٣٥١٦().getSystemService("vibrator");
                                Intrinsics.ॺलऎऑ(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                                Vibrator vibrator = (Vibrator) systemService;
                                if (vibrator.hasVibrator()) {
                                    vibrator.vibrate(jArr, -1);
                                }
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(r4.m٥٤٨٣().g2);
                            }
                        } else {
                            णडहऐ.ओथऱछ r7 = ऩॠओय.षग़य़ख.इॡॵग;
                            if (r7.ऴइवम().षग़य़ख == null) {
                                r7.ऴइवम().इॡॵग((ऩॠओय.ओथऱछ) r4);
                            }
                            MediaPlayer mediaPlayer = r7.ऴइवम().ओथऱछ;
                            if (mediaPlayer != null && mediaPlayer.getCurrentPosition() == 0) {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_play");
                            }
                            try {
                                r7.ऴइवम().ओथऱछ(r4.f٥٨٢٦);
                            } catch (Exception e) {
                                AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "VoicePlayManager");
                                return;
                            }
                        }
                        break;
                    case 1:
                        मळझॵ r8 = r4.f٥٨٢٧;
                        if (r8 != null) {
                            r8.cancel((CancellationException) null);
                        }
                        RecorderManager recorderManager3 = r4.f٥٨٢٨;
                        if (recorderManager3 != null) {
                            recorderManager3.stop();
                        }
                        r4.dismiss();
                        break;
                    case 2:
                        ॠडउऎ.ॺलऎऑ r9 = C١٦٠٣.f٥٨٢٤;
                        r4.dismiss();
                        break;
                    case 3:
                        ॠडउऎ.ॺलऎऑ r10 = C١٦٠٣.f٥٨٢٤;
                        r4.getClass();
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_delete");
                        r4.m٥٤٨٠();
                        break;
                    default:
                        ॠडउऎ.ॺलऎऑ r11 = C١٦٠٣.f٥٨٢٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_confirm");
                        if (AvRoomDataManager.get().getCurrentRoomInfo() == null) {
                            RecorderManager recorderManager4 = r4.f٥٨٢٨;
                            int duration = recorderManager4 != null ? recorderManager4.getDuration() : 0;
                            if (duration <= 5000) {
                                r4.m٥٤٨٠();
                                C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_min_time), new Object[0]);
                            } else {
                                C١٦٥٤ r0 = r4.f٥٨٢٥;
                                if (r0 != null) {
                                    Integer numValueOf = Integer.valueOf(duration);
                                    RecorderManager recorderManager5 = r4.f٥٨٢٨;
                                    if (recorderManager5 == null || (recordFilePath = recorderManager5.getRecordFilePath()) == null) {
                                        recordFilePath = "";
                                    }
                                    r0.invoke(numValueOf, recordFilePath);
                                    r4.f٥٨٣٠ = true;
                                }
                                r4.dismiss();
                            }
                        } else {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        }
                        break;
                }
            }
        });
        final int i2 = 2;
        m٥٤٨٣().blankClose.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.dialog.दॾउऑ

            public final /* synthetic */ C١٦٠٣ f٥٨٣٥;

            {
                this.f٥٨٣٥ = this;
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.dialog.ढऒॶख़, java.lang.Object, ऩॠओय.ओथऱछ] */
            public final void onClick(View view) throws IllegalStateException, IOException {
                String recordFilePath;
                ?? r4 = this.f٥٨٣٥;
                switch (i2) {
                    case 0:
                        ॠडउऎ.ॺलऎऑ r5 = C١٦٠٣.f٥٨٢٤;
                        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        } else if (r4.f٥٨٢٦.length() == 0) {
                            RecorderManager recorderManager = r4.f٥٨٢٨;
                            if (recorderManager != null && recorderManager.isRecording()) {
                                r4.m٥٤٨٥();
                            } else {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_begin");
                                RecorderManager recorderManager2 = RecorderManager.getInstance(String.valueOf(System.currentTimeMillis()));
                                r4.f٥٨٢٨ = recorderManager2;
                                if (recorderManager2 != null) {
                                    recorderManager2.start();
                                }
                                मळझॵ r1 = r4.f٥٨٢٧;
                                if (r1 != null) {
                                    r1.cancel((CancellationException) null);
                                }
                                C٠٢٢١ r2 = पखऊय.ओथऱछ(com.tongdaxing.erban.libcommon.ext.षग़य़ख.ओथऱछ);
                                यअईओ.इॡॵग r3 = आऔङफ.ओथऱछ;
                                r4.f٥٨٢٧ = पखऊय.ॿऋओह(r2, kotlinx.coroutines.internal.छकवध.ओथऱछ, (CoroutineStart) null, new UserRecordVoiceDialog$startRealTimeAudio$1(r4, null), 2);
                                r4.m٥٤٨٣().btnRecord.setImageResource(R.mipmap.ib);
                                long[] jArr = {0, 50};
                                Object systemService = AbstractC١٢٩٥.m٣٥١٦().getSystemService("vibrator");
                                Intrinsics.ॺलऎऑ(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                                Vibrator vibrator = (Vibrator) systemService;
                                if (vibrator.hasVibrator()) {
                                    vibrator.vibrate(jArr, -1);
                                }
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(r4.m٥٤٨٣().g2);
                            }
                        } else {
                            णडहऐ.ओथऱछ r7 = ऩॠओय.षग़य़ख.इॡॵग;
                            if (r7.ऴइवम().षग़य़ख == null) {
                                r7.ऴइवम().इॡॵग((ऩॠओय.ओथऱछ) r4);
                            }
                            MediaPlayer mediaPlayer = r7.ऴइवम().ओथऱछ;
                            if (mediaPlayer != null && mediaPlayer.getCurrentPosition() == 0) {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_play");
                            }
                            try {
                                r7.ऴइवम().ओथऱछ(r4.f٥٨٢٦);
                            } catch (Exception e) {
                                AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "VoicePlayManager");
                                return;
                            }
                        }
                        break;
                    case 1:
                        मळझॵ r8 = r4.f٥٨٢٧;
                        if (r8 != null) {
                            r8.cancel((CancellationException) null);
                        }
                        RecorderManager recorderManager3 = r4.f٥٨٢٨;
                        if (recorderManager3 != null) {
                            recorderManager3.stop();
                        }
                        r4.dismiss();
                        break;
                    case 2:
                        ॠडउऎ.ॺलऎऑ r9 = C١٦٠٣.f٥٨٢٤;
                        r4.dismiss();
                        break;
                    case 3:
                        ॠडउऎ.ॺलऎऑ r10 = C١٦٠٣.f٥٨٢٤;
                        r4.getClass();
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_delete");
                        r4.m٥٤٨٠();
                        break;
                    default:
                        ॠडउऎ.ॺलऎऑ r11 = C١٦٠٣.f٥٨٢٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_confirm");
                        if (AvRoomDataManager.get().getCurrentRoomInfo() == null) {
                            RecorderManager recorderManager4 = r4.f٥٨٢٨;
                            int duration = recorderManager4 != null ? recorderManager4.getDuration() : 0;
                            if (duration <= 5000) {
                                r4.m٥٤٨٠();
                                C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_min_time), new Object[0]);
                            } else {
                                C١٦٥٤ r0 = r4.f٥٨٢٥;
                                if (r0 != null) {
                                    Integer numValueOf = Integer.valueOf(duration);
                                    RecorderManager recorderManager5 = r4.f٥٨٢٨;
                                    if (recorderManager5 == null || (recordFilePath = recorderManager5.getRecordFilePath()) == null) {
                                        recordFilePath = "";
                                    }
                                    r0.invoke(numValueOf, recordFilePath);
                                    r4.f٥٨٣٠ = true;
                                }
                                r4.dismiss();
                            }
                        } else {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        }
                        break;
                }
            }
        });
        final int i3 = 3;
        m٥٤٨٣().btnCancel.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.dialog.दॾउऑ

            public final /* synthetic */ C١٦٠٣ f٥٨٣٥;

            {
                this.f٥٨٣٥ = this;
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.dialog.ढऒॶख़, java.lang.Object, ऩॠओय.ओथऱछ] */
            public final void onClick(View view) throws IllegalStateException, IOException {
                String recordFilePath;
                ?? r4 = this.f٥٨٣٥;
                switch (i3) {
                    case 0:
                        ॠडउऎ.ॺलऎऑ r5 = C١٦٠٣.f٥٨٢٤;
                        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        } else if (r4.f٥٨٢٦.length() == 0) {
                            RecorderManager recorderManager = r4.f٥٨٢٨;
                            if (recorderManager != null && recorderManager.isRecording()) {
                                r4.m٥٤٨٥();
                            } else {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_begin");
                                RecorderManager recorderManager2 = RecorderManager.getInstance(String.valueOf(System.currentTimeMillis()));
                                r4.f٥٨٢٨ = recorderManager2;
                                if (recorderManager2 != null) {
                                    recorderManager2.start();
                                }
                                मळझॵ r1 = r4.f٥٨٢٧;
                                if (r1 != null) {
                                    r1.cancel((CancellationException) null);
                                }
                                C٠٢٢١ r2 = पखऊय.ओथऱछ(com.tongdaxing.erban.libcommon.ext.षग़य़ख.ओथऱछ);
                                यअईओ.इॡॵग r3 = आऔङफ.ओथऱछ;
                                r4.f٥٨٢٧ = पखऊय.ॿऋओह(r2, kotlinx.coroutines.internal.छकवध.ओथऱछ, (CoroutineStart) null, new UserRecordVoiceDialog$startRealTimeAudio$1(r4, null), 2);
                                r4.m٥٤٨٣().btnRecord.setImageResource(R.mipmap.ib);
                                long[] jArr = {0, 50};
                                Object systemService = AbstractC١٢٩٥.m٣٥١٦().getSystemService("vibrator");
                                Intrinsics.ॺलऎऑ(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                                Vibrator vibrator = (Vibrator) systemService;
                                if (vibrator.hasVibrator()) {
                                    vibrator.vibrate(jArr, -1);
                                }
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(r4.m٥٤٨٣().g2);
                            }
                        } else {
                            णडहऐ.ओथऱछ r7 = ऩॠओय.षग़य़ख.इॡॵग;
                            if (r7.ऴइवम().षग़य़ख == null) {
                                r7.ऴइवम().इॡॵग((ऩॠओय.ओथऱछ) r4);
                            }
                            MediaPlayer mediaPlayer = r7.ऴइवम().ओथऱछ;
                            if (mediaPlayer != null && mediaPlayer.getCurrentPosition() == 0) {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_play");
                            }
                            try {
                                r7.ऴइवम().ओथऱछ(r4.f٥٨٢٦);
                            } catch (Exception e) {
                                AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "VoicePlayManager");
                                return;
                            }
                        }
                        break;
                    case 1:
                        मळझॵ r8 = r4.f٥٨٢٧;
                        if (r8 != null) {
                            r8.cancel((CancellationException) null);
                        }
                        RecorderManager recorderManager3 = r4.f٥٨٢٨;
                        if (recorderManager3 != null) {
                            recorderManager3.stop();
                        }
                        r4.dismiss();
                        break;
                    case 2:
                        ॠडउऎ.ॺलऎऑ r9 = C١٦٠٣.f٥٨٢٤;
                        r4.dismiss();
                        break;
                    case 3:
                        ॠडउऎ.ॺलऎऑ r10 = C١٦٠٣.f٥٨٢٤;
                        r4.getClass();
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_delete");
                        r4.m٥٤٨٠();
                        break;
                    default:
                        ॠडउऎ.ॺलऎऑ r11 = C١٦٠٣.f٥٨٢٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_confirm");
                        if (AvRoomDataManager.get().getCurrentRoomInfo() == null) {
                            RecorderManager recorderManager4 = r4.f٥٨٢٨;
                            int duration = recorderManager4 != null ? recorderManager4.getDuration() : 0;
                            if (duration <= 5000) {
                                r4.m٥٤٨٠();
                                C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_min_time), new Object[0]);
                            } else {
                                C١٦٥٤ r0 = r4.f٥٨٢٥;
                                if (r0 != null) {
                                    Integer numValueOf = Integer.valueOf(duration);
                                    RecorderManager recorderManager5 = r4.f٥٨٢٨;
                                    if (recorderManager5 == null || (recordFilePath = recorderManager5.getRecordFilePath()) == null) {
                                        recordFilePath = "";
                                    }
                                    r0.invoke(numValueOf, recordFilePath);
                                    r4.f٥٨٣٠ = true;
                                }
                                r4.dismiss();
                            }
                        } else {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        }
                        break;
                }
            }
        });
        final int i4 = 4;
        m٥٤٨٣().btnConfirm.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.dialog.दॾउऑ

            public final /* synthetic */ C١٦٠٣ f٥٨٣٥;

            {
                this.f٥٨٣٥ = this;
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.dialog.ढऒॶख़, java.lang.Object, ऩॠओय.ओथऱछ] */
            public final void onClick(View view) throws IllegalStateException, IOException {
                String recordFilePath;
                ?? r4 = this.f٥٨٣٥;
                switch (i4) {
                    case 0:
                        ॠडउऎ.ॺलऎऑ r5 = C١٦٠٣.f٥٨٢٤;
                        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        } else if (r4.f٥٨٢٦.length() == 0) {
                            RecorderManager recorderManager = r4.f٥٨٢٨;
                            if (recorderManager != null && recorderManager.isRecording()) {
                                r4.m٥٤٨٥();
                            } else {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_begin");
                                RecorderManager recorderManager2 = RecorderManager.getInstance(String.valueOf(System.currentTimeMillis()));
                                r4.f٥٨٢٨ = recorderManager2;
                                if (recorderManager2 != null) {
                                    recorderManager2.start();
                                }
                                मळझॵ r1 = r4.f٥٨٢٧;
                                if (r1 != null) {
                                    r1.cancel((CancellationException) null);
                                }
                                C٠٢٢١ r2 = पखऊय.ओथऱछ(com.tongdaxing.erban.libcommon.ext.षग़य़ख.ओथऱछ);
                                यअईओ.इॡॵग r3 = आऔङफ.ओथऱछ;
                                r4.f٥٨٢٧ = पखऊय.ॿऋओह(r2, kotlinx.coroutines.internal.छकवध.ओथऱछ, (CoroutineStart) null, new UserRecordVoiceDialog$startRealTimeAudio$1(r4, null), 2);
                                r4.m٥٤٨٣().btnRecord.setImageResource(R.mipmap.ib);
                                long[] jArr = {0, 50};
                                Object systemService = AbstractC١٢٩٥.m٣٥١٦().getSystemService("vibrator");
                                Intrinsics.ॺलऎऑ(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                                Vibrator vibrator = (Vibrator) systemService;
                                if (vibrator.hasVibrator()) {
                                    vibrator.vibrate(jArr, -1);
                                }
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(r4.m٥٤٨٣().g2);
                            }
                        } else {
                            णडहऐ.ओथऱछ r7 = ऩॠओय.षग़य़ख.इॡॵग;
                            if (r7.ऴइवम().षग़य़ख == null) {
                                r7.ऴइवम().इॡॵग((ऩॠओय.ओथऱछ) r4);
                            }
                            MediaPlayer mediaPlayer = r7.ऴइवम().ओथऱछ;
                            if (mediaPlayer != null && mediaPlayer.getCurrentPosition() == 0) {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_play");
                            }
                            try {
                                r7.ऴइवम().ओथऱछ(r4.f٥٨٢٦);
                            } catch (Exception e) {
                                AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "VoicePlayManager");
                                return;
                            }
                        }
                        break;
                    case 1:
                        मळझॵ r8 = r4.f٥٨٢٧;
                        if (r8 != null) {
                            r8.cancel((CancellationException) null);
                        }
                        RecorderManager recorderManager3 = r4.f٥٨٢٨;
                        if (recorderManager3 != null) {
                            recorderManager3.stop();
                        }
                        r4.dismiss();
                        break;
                    case 2:
                        ॠडउऎ.ॺलऎऑ r9 = C١٦٠٣.f٥٨٢٤;
                        r4.dismiss();
                        break;
                    case 3:
                        ॠडउऎ.ॺलऎऑ r10 = C١٦٠٣.f٥٨٢٤;
                        r4.getClass();
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_delete");
                        r4.m٥٤٨٠();
                        break;
                    default:
                        ॠडउऎ.ॺलऎऑ r11 = C١٦٠٣.f٥٨٢٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_confirm");
                        if (AvRoomDataManager.get().getCurrentRoomInfo() == null) {
                            RecorderManager recorderManager4 = r4.f٥٨٢٨;
                            int duration = recorderManager4 != null ? recorderManager4.getDuration() : 0;
                            if (duration <= 5000) {
                                r4.m٥٤٨٠();
                                C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_min_time), new Object[0]);
                            } else {
                                C١٦٥٤ r0 = r4.f٥٨٢٥;
                                if (r0 != null) {
                                    Integer numValueOf = Integer.valueOf(duration);
                                    RecorderManager recorderManager5 = r4.f٥٨٢٨;
                                    if (recorderManager5 == null || (recordFilePath = recorderManager5.getRecordFilePath()) == null) {
                                        recordFilePath = "";
                                    }
                                    r0.invoke(numValueOf, recordFilePath);
                                    r4.f٥٨٣٠ = true;
                                }
                                r4.dismiss();
                            }
                        } else {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        }
                        break;
                }
            }
        });
        final int i5 = 0;
        m٥٤٨٣().btnRecord.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.dialog.दॾउऑ

            public final /* synthetic */ C١٦٠٣ f٥٨٣٥;

            {
                this.f٥٨٣٥ = this;
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.इॡॵग, com.dika.mobile.room.dialog.ढऒॶख़, java.lang.Object, ऩॠओय.ओथऱछ] */
            public final void onClick(View view) throws IllegalStateException, IOException {
                String recordFilePath;
                ?? r4 = this.f٥٨٣٥;
                switch (i5) {
                    case 0:
                        ॠडउऎ.ॺलऎऑ r5 = C١٦٠٣.f٥٨٢٤;
                        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        } else if (r4.f٥٨٢٦.length() == 0) {
                            RecorderManager recorderManager = r4.f٥٨٢٨;
                            if (recorderManager != null && recorderManager.isRecording()) {
                                r4.m٥٤٨٥();
                            } else {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_begin");
                                RecorderManager recorderManager2 = RecorderManager.getInstance(String.valueOf(System.currentTimeMillis()));
                                r4.f٥٨٢٨ = recorderManager2;
                                if (recorderManager2 != null) {
                                    recorderManager2.start();
                                }
                                मळझॵ r1 = r4.f٥٨٢٧;
                                if (r1 != null) {
                                    r1.cancel((CancellationException) null);
                                }
                                C٠٢٢١ r2 = पखऊय.ओथऱछ(com.tongdaxing.erban.libcommon.ext.षग़य़ख.ओथऱछ);
                                यअईओ.इॡॵग r3 = आऔङफ.ओथऱछ;
                                r4.f٥٨٢٧ = पखऊय.ॿऋओह(r2, kotlinx.coroutines.internal.छकवध.ओथऱछ, (CoroutineStart) null, new UserRecordVoiceDialog$startRealTimeAudio$1(r4, null), 2);
                                r4.m٥٤٨٣().btnRecord.setImageResource(R.mipmap.ib);
                                long[] jArr = {0, 50};
                                Object systemService = AbstractC١٢٩٥.m٣٥١٦().getSystemService("vibrator");
                                Intrinsics.ॺलऎऑ(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                                Vibrator vibrator = (Vibrator) systemService;
                                if (vibrator.hasVibrator()) {
                                    vibrator.vibrate(jArr, -1);
                                }
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(r4.m٥٤٨٣().g2);
                            }
                        } else {
                            णडहऐ.ओथऱछ r7 = ऩॠओय.षग़य़ख.इॡॵग;
                            if (r7.ऴइवम().षग़य़ख == null) {
                                r7.ऴइवम().इॡॵग((ऩॠओय.ओथऱछ) r4);
                            }
                            MediaPlayer mediaPlayer = r7.ऴइवम().ओथऱछ;
                            if (mediaPlayer != null && mediaPlayer.getCurrentPosition() == 0) {
                                FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_play");
                            }
                            try {
                                r7.ऴइवम().ओथऱछ(r4.f٥٨٢٦);
                            } catch (Exception e) {
                                AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "VoicePlayManager");
                                return;
                            }
                        }
                        break;
                    case 1:
                        मळझॵ r8 = r4.f٥٨٢٧;
                        if (r8 != null) {
                            r8.cancel((CancellationException) null);
                        }
                        RecorderManager recorderManager3 = r4.f٥٨٢٨;
                        if (recorderManager3 != null) {
                            recorderManager3.stop();
                        }
                        r4.dismiss();
                        break;
                    case 2:
                        ॠडउऎ.ॺलऎऑ r9 = C١٦٠٣.f٥٨٢٤;
                        r4.dismiss();
                        break;
                    case 3:
                        ॠडउऎ.ॺलऎऑ r10 = C١٦٠٣.f٥٨٢٤;
                        r4.getClass();
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_delete");
                        r4.m٥٤٨٠();
                        break;
                    default:
                        ॠडउऎ.ॺलऎऑ r11 = C١٦٠٣.f٥٨٢٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_confirm");
                        if (AvRoomDataManager.get().getCurrentRoomInfo() == null) {
                            RecorderManager recorderManager4 = r4.f٥٨٢٨;
                            int duration = recorderManager4 != null ? recorderManager4.getDuration() : 0;
                            if (duration <= 5000) {
                                r4.m٥٤٨٠();
                                C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_min_time), new Object[0]);
                            } else {
                                C١٦٥٤ r0 = r4.f٥٨٢٥;
                                if (r0 != null) {
                                    Integer numValueOf = Integer.valueOf(duration);
                                    RecorderManager recorderManager5 = r4.f٥٨٢٨;
                                    if (recorderManager5 == null || (recordFilePath = recorderManager5.getRecordFilePath()) == null) {
                                        recordFilePath = "";
                                    }
                                    r0.invoke(numValueOf, recordFilePath);
                                    r4.f٥٨٣٠ = true;
                                }
                                r4.dismiss();
                            }
                        } else {
                            C١٣٠٧.m٣٥٤١(r4.getString(R.string.record_voice_not_in_room), new Object[0]);
                        }
                        break;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٤٨٠() {
        RecorderManager recorderManager;
        मळझॵ r0 = this.f٥٨٢٧;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        RecorderManager recorderManager2 = this.f٥٨٢٨;
        if (recorderManager2 != null) {
            recorderManager2.stop();
        }
        m٥٤٨٣().tvTime.setText("00:00");
        m٥٤٨٣().tvRecord.setText(getString(R.string.record_voice_start));
        m٥٤٨٣().btnRecord.setImageResource(R.mipmap.id);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٨٣().g2);
        ऩॠओय.षग़य़ख.इॡॵग.ऴइवम().ॺलऎऑ();
        this.f٥٨٢٦ = "";
        if (this.f٥٨٣٠ || (recorderManager = this.f٥٨٢٨) == null) {
            return;
        }
        recorderManager.deleteRecordFile();
    }

    public final void m٥٤٨١() {
        m٥٤٨٣().btnRecord.setImageResource(R.mipmap.ib);
    }

    public final void m٥٤٨٢(int i) {
        ऩॠओय.षग़य़ख.इॡॵग.ऴइवम().षग़य़ख();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogRecordVoiceBinding m٥٤٨٣() {
        return this.f٥٨٢٩.ॿऋओह(this, f٥٨٢٣[0]);
    }

    public final void m٥٤٨٤() {
        m٥٤٨٣().btnRecord.setImageResource(R.mipmap.ic);
    }

    public final void m٥٤٨٥() {
        String recordFilePath;
        मळझॵ r0 = this.f٥٨٢٧;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        RecorderManager recorderManager = this.f٥٨٢٨;
        if (recorderManager != null) {
            recorderManager.stop();
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٨٣().g2);
        m٥٤٨٣().btnRecord.setImageResource(R.mipmap.ic);
        m٥٤٨٣().tvRecord.setText(R.string.record_voice_play);
        RecorderManager recorderManager2 = this.f٥٨٢٨;
        if (recorderManager2 == null || (recordFilePath = recorderManager2.getRecordFilePath()) == null) {
            recordFilePath = "";
        }
        this.f٥٨٢٦ = recordFilePath;
    }

    public final void reset() {
    }

    public final void setProgress(int i) {
    }
}