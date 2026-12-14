package com.dika.mobile.reciever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tongdaxing.xchat_core.im.state.IPhoneCallStateCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.Metadata;

@Metadata
public final class IncomingCallReceiver extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.PHONE_STATE".equals(intent != null ? intent.getAction() : null)) {
            CoreManager.getCore(IPhoneCallStateCore.class).callStateChanged(intent.getStringExtra("state"));
        }
    }
}