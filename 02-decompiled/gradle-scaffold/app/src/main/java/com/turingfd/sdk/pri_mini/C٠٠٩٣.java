package com.turingfd.sdk.pri_mini;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

public final class C٠٠٩٣ implements LocationListener {

    public static final C٠٠٨٧ f٢٦١ = new C٠٠٨٧(1);

    public final C٠٠٥٩[] f٢٦٢ = new C٠٠٥٩[3];

    public volatile int f٢٦٣ = 0;

    public final void onLocationChanged(Location location) {
        if (location != null && location.isFromMockProvider()) {
            synchronized (this.f٢٦٢) {
                try {
                    C٠٠٥٩ r1 = this.f٢٦٢[this.f٢٦٣];
                    if (r1 == null) {
                        r1 = new C٠٠٥٩();
                        this.f٢٦٢[this.f٢٦٣] = r1;
                    }
                    this.f٢٦٣ = (this.f٢٦٣ + 1) % this.f٢٦٢.length;
                    r1.f١٥٦ = System.currentTimeMillis();
                    r1.f١٥٥ = location.getProvider();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final String m٣٢٥() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f٢٦٢) {
            try {
                int length = this.f٢٦٣;
                do {
                    C٠٠٥٩ r3 = this.f٢٦٢[this.f٢٦٣];
                    if (r3 == null) {
                        break;
                    }
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(r3.f١٥٦);
                    sb.append(":");
                    sb.append(r3.f١٥٥);
                    length = (length + 1) % this.f٢٦٢.length;
                } while (length != this.f٢٦٣);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    public final void onProviderDisabled(String str) {
    }

    public final void onProviderEnabled(String str) {
    }

    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }
}