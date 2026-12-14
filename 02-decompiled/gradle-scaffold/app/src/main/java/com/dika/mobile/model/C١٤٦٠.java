package com.dika.mobile.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import androidx.work.C١١٧٩;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.अरचॶ;
import com.tongdaxing.erban.databinding.ActivityCommonWebViewBinding;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import kotlin.jvm.internal.Intrinsics;
import p٠٦١.AbstractC٢٧١٧;
import p٠٦١.AbstractC٢٧١٩;
import p٠٦١.AbstractC٢٧٢٠;
import p٠٦١.C٢٧١٦;
import ढमणऎ.रझॵऋ;

public final class C١٤٦٠ extends BroadcastReceiver {

    public final /* synthetic */ int f٤٢١٩;

    public Object f٤٢٢٠;

    public final void onReceive(Context context, Intent intent) {
        switch (this.f٤٢١٩) {
            case 0:
                boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(context);
                C١٤٦١ r6 = (C١٤٦١) this.f٤٢٢٠;
                if (r6.f٤٢٢٢ || !zIsNetworkAvailable) {
                    return;
                }
                r6.m٤٠٧٢();
                return;
            case 1:
                अरचॶ r5 = (अरचॶ) this.f٤٢٢٠;
                if (r5 != null && r5.ओथऱछ()) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    अरचॶ r7 = (अरचॶ) this.f٤٢٢٠;
                    r7.ळउॷठ.getClass();
                    FirebaseMessaging.षग़य़ख(0L, r7);
                    ((अरचॶ) this.f٤٢٢٠).ळउॷठ.षग़य़ख.unregisterReceiver(this);
                    this.f٤٢٢٠ = null;
                    return;
                }
                return;
            case 2:
                ((org.bson.षग़य़ख) this.f٤٢٢٠).ॿशऔठ();
                return;
            case 3:
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                C٢٧١٦ r8 = (C٢٧١٦) this.f٤٢٢٠;
                switch (r8.f١٠٥٢٢) {
                    case 0:
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        String action = intent.getAction();
                        if (action == null) {
                            return;
                        }
                        C١١٧٩.m٣٢٤٥().m٣٢٤٨(AbstractC٢٧٢٠.f١٠٥٢٦, "Received ".concat(action));
                        switch (action) {
                            case "android.intent.action.ACTION_POWER_DISCONNECTED":
                                r8.m٨٩٤٩(Boolean.FALSE);
                                return;
                            case "android.os.action.DISCHARGING":
                                r8.m٨٩٤٩(Boolean.FALSE);
                                return;
                            case "android.os.action.CHARGING":
                                r8.m٨٩٤٩(Boolean.TRUE);
                                return;
                            case "android.intent.action.ACTION_POWER_CONNECTED":
                                r8.m٨٩٤٩(Boolean.TRUE);
                                return;
                            default:
                                return;
                        }
                    case 1:
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        if (intent.getAction() == null) {
                            return;
                        }
                        C١١٧٩.m٣٢٤٥().m٣٢٤٨(AbstractC٢٧١٧.f١٠٥٢٣, "Received " + intent.getAction());
                        String action2 = intent.getAction();
                        if (action2 != null) {
                            int iHashCode = action2.hashCode();
                            if (iHashCode == -1980154005) {
                                if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                    r8.m٨٩٤٩(Boolean.TRUE);
                                    return;
                                }
                                return;
                            } else {
                                if (iHashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                    r8.m٨٩٤٩(Boolean.FALSE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    default:
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        if (intent.getAction() == null) {
                            return;
                        }
                        C١١٧٩.m٣٢٤٥().m٣٢٤٨(AbstractC٢٧١٩.f١٠٥٢٥, "Received " + intent.getAction());
                        String action3 = intent.getAction();
                        if (action3 != null) {
                            int iHashCode2 = action3.hashCode();
                            if (iHashCode2 == -1181163412) {
                                if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                    r8.m٨٩٤٩(Boolean.FALSE);
                                    return;
                                }
                                return;
                            } else {
                                if (iHashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                    r8.m٨٩٤٩(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                }
            default:
                Intrinsics.checkNotNullParameter(intent, "intent");
                boolean zEquals = "ACTION_RELOAD".equals(intent.getAction());
                CommonWebViewActivity commonWebViewActivity = (CommonWebViewActivity) this.f٤٢٢٠;
                if (zEquals) {
                    ActivityCommonWebViewBinding activityCommonWebViewBinding = commonWebViewActivity.f٦٩٧٩;
                    if (activityCommonWebViewBinding == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    activityCommonWebViewBinding.webview.reload();
                }
                if ("ACTION_BACK".equals(intent.getAction())) {
                    commonWebViewActivity.m٦٥١١();
                    return;
                }
                if ("ACTION_RELOAD_ORI_URL".equals(intent.getAction())) {
                    try {
                        String stringExtra = intent.getStringExtra("url");
                        if (stringExtra == null) {
                            stringExtra = "";
                        }
                        if (TextUtils.isEmpty(stringExtra)) {
                            return;
                        }
                        ActivityCommonWebViewBinding activityCommonWebViewBinding2 = commonWebViewActivity.f٦٩٧٩;
                        if (activityCommonWebViewBinding2 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        activityCommonWebViewBinding2.webview.loadUrl(stringExtra);
                        ActivityCommonWebViewBinding activityCommonWebViewBinding3 = commonWebViewActivity.f٦٩٧٩;
                        if (activityCommonWebViewBinding3 != null) {
                            activityCommonWebViewBinding3.webview.postDelayed(new रझॵऋ(commonWebViewActivity, 9), 1000L);
                            return;
                        } else {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                    } catch (Exception e) {
                        AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "CommonWebViewActivity");
                        return;
                    }
                }
                return;
        }
    }

    public void m٤٠٦٨() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        ((अरचॶ) this.f٤٢٢٠).ळउॷठ.षग़य़ख.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public /* synthetic */ C١٤٦٠(Object obj, int i) {
        this.f٤٢١٩ = i;
        this.f٤٢٢٠ = obj;
    }
}