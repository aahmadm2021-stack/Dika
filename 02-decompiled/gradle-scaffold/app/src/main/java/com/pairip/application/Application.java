package com.pairip.application;

import android.content.Context;
import com.dika.mobile.DikaLiveApplication;
import com.pairip.licensecheck.LicenseClient;

public class Application extends DikaLiveApplication {
    @Override // com.dika.mobile.DikaLiveApplication
    public void attachBaseContext(Context context) {
        LicenseClient.checkLicense(context);
        super.attachBaseContext(context);
    }
}