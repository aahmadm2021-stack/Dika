package com.dika.mobile.service;

import com.dika.mobile.R;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.dika.mobile.ui.launch.activity.SplashActivity;
import com.faceunity.wrapper.faceunity;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.ढऒॶख़;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import p٠٧٢.C٢٨١٨;
import p١٠٦.AbstractC٢٩٨٦;

public class FirebaseMessageService extends FirebaseMessagingService {
    public final void onMessageReceived(ढऒॶख़ r8) {
        Log.d("MyFirebase", "RemoteMessage = " + r8.getData() + " Notification " + r8.getNotification());
        if (r8.getData() != null) {
            Json json = Json.parse((String) r8.getData().get("notify_extra"));
            Intent intent = new Intent(this, SplashActivity.class);
            intent.addFlags(faceunity.FUAITYPE_FACEPROCESSOR_DISNEYGAN);
            intent.setAction("com.dika.mobile.PUSH");
            intent.putExtra("MessageExtra", json.toString());
            PendingIntent activity = PendingIntent.getActivity(this, 0, intent, faceunity.FUAITYPE_FACEPROCESSOR_DISNEYGAN);
            Uri defaultUri = RingtoneManager.getDefaultUri(2);
            try {
                C٢٨١٨ r4 = new C٢٨١٨(this, "notify_channel_fire");
                r4.f١٠٧٦٣.icon = R.mipmap.l5;
                r4.f١٠٧٤٩ = C٢٨١٨.m٩١٤٢(json.has("title") ? json.str("title", "Dika") : "Dika");
                r4.f١٠٧٥٠ = C٢٨١٨.m٩١٤٢(json.has("body") ? json.str("body", "Dika") : "Dika");
                r4.m٩١٤٦(16, true);
                r4.m٩١٤٣(defaultUri);
                r4.f١٠٧٦١ = activity;
                NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                if (Build.VERSION.SDK_INT >= 26) {
                    AbstractC٢٩٨٦.m٩٤٢٧();
                    notificationManager.createNotificationChannel(AbstractC٢٩٨٦.m٩٤٣٢());
                }
                notificationManager.notify(0, r4.m٩١٤٥());
            } catch (Exception e) {
                CrashReport.postCatchedException(e);
            }
        }
    }

    public final void onNewToken(String str) {
        Log.d("MyFirebase", "Token = " + str);
    }
}