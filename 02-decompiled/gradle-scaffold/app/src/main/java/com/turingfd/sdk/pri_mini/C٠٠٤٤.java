package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p٠٣٣.AbstractC١٣٠٧;

public final class C٠٠٤٤ {

    public volatile int f١١٩;

    public final Object f١٢٠;

    public C٠٠٤٤() {
        this.f١١٩ = -1;
        this.f١٢٠ = Collections.synchronizedList(new ArrayList());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    public C٠٠٥٥ m٢١٢(byte[] bArr) {
        Context context;
        char c;
        URLConnection uRLConnection;
        int i;
        URLConnection uRLConnection2;
        int i2;
        String property;
        int i3;
        String str = ((String[]) this.f١٢٠)[this.f١١٩];
        synchronized (AbstractC٠٠٤٢.class) {
            context = AbstractC٠٠٤٢.f١٠٧;
        }
        boolean z = true;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !(activeNetworkInfo.getState() == NetworkInfo.State.CONNECTING || activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED)) {
                c = 4;
            } else if (activeNetworkInfo.getType() == 1) {
                c = 1;
            } else if (activeNetworkInfo.getType() != 0 || (property = System.getProperty("http.proxyHost")) == null || property.length() <= 0) {
                c = 3;
            } else {
                try {
                    i3 = Integer.parseInt(System.getProperty("http.proxyPort"));
                } catch (NumberFormatException unused) {
                    i3 = -1;
                }
                if (i3 > 0) {
                    c = 2;
                } else {
                    c = 3;
                }
            }
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null || !message.contains("ACCESS_NETWORK_STATE")) {
                c = 4;
            }
        }
        byte[] byteArray = null;
        if (c == 4) {
            i = -1052;
            uRLConnection = null;
        } else {
            try {
                URL url = new URL(str);
                if (c == 2) {
                    Proxy.Type type = Proxy.Type.HTTP;
                    synchronized (AbstractC٠٠٤٢.class) {
                    }
                    String property2 = System.getProperty("http.proxyHost");
                    synchronized (AbstractC٠٠٤٢.class) {
                    }
                    try {
                        i2 = Integer.parseInt(System.getProperty("http.proxyPort"));
                    } catch (NumberFormatException unused2) {
                        i2 = -1;
                    }
                    uRLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection(new Proxy(type, InetSocketAddress.createUnresolved(property2, i2)))));
                } else {
                    uRLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
                }
                try {
                    uRLConnection2.setReadTimeout(15000);
                    uRLConnection2.setConnectTimeout(15000);
                    uRLConnection = uRLConnection2;
                    i = 0;
                } catch (UnsupportedOperationException e) {
                    uRLConnection = uRLConnection2;
                    e = e;
                    e.printStackTrace();
                    i = -1059;
                } catch (IllegalArgumentException e2) {
                    uRLConnection = uRLConnection2;
                    e = e2;
                    e.printStackTrace();
                    i = -1057;
                } catch (MalformedURLException e3) {
                    uRLConnection = uRLConnection2;
                    e = e3;
                    e.printStackTrace();
                    i = -1053;
                } catch (SecurityException e4) {
                    uRLConnection = uRLConnection2;
                    e = e4;
                    e.printStackTrace();
                    i = -1058;
                } catch (IOException e5) {
                    uRLConnection = uRLConnection2;
                    e = e5;
                    e.printStackTrace();
                    i = -1056;
                } catch (Throwable th2) {
                    uRLConnection = uRLConnection2;
                    th = th2;
                    th.printStackTrace();
                    i = -1000;
                }
            } catch (MalformedURLException e6) {
                e = e6;
                uRLConnection = null;
            } catch (SecurityException e7) {
                e = e7;
                uRLConnection = null;
            } catch (IllegalArgumentException e8) {
                e = e8;
                uRLConnection = null;
            } catch (IOException e9) {
                e = e9;
                uRLConnection = null;
            } catch (UnsupportedOperationException e10) {
                e = e10;
                uRLConnection = null;
            } catch (Throwable th3) {
                th = th3;
                uRLConnection = null;
            }
        }
        if (i != 0) {
            z = false;
        } else {
            i = -2000;
            try {
                try {
                    int length = bArr.length;
                    uRLConnection.setDoOutput(true);
                    uRLConnection.setDoInput(true);
                    uRLConnection.setUseCaches(false);
                    uRLConnection.setRequestMethod("POST");
                    uRLConnection.setRequestProperty("Pragma", "no-cache");
                    uRLConnection.setRequestProperty("Cache-Control", "no-cache");
                    uRLConnection.setInstanceFollowRedirects(false);
                    uRLConnection.setRequestProperty("User-Agent", "Turing");
                    uRLConnection.setRequestProperty("Accept", "*/*");
                    uRLConnection.setRequestProperty("Accept-Charset", "utf-8");
                    uRLConnection.setRequestProperty("Content-Type", "application/octet-stream");
                    uRLConnection.setRequestProperty("Content-length", "" + length);
                    try {
                        if (Build.VERSION.SDK != null) {
                            uRLConnection.setRequestProperty("Connection", "close");
                        }
                    } catch (Exception unused3) {
                    }
                    OutputStream outputStream = uRLConnection.getOutputStream();
                    outputStream.write(bArr);
                    outputStream.flush();
                    outputStream.close();
                    int responseCode = uRLConnection.getResponseCode();
                    if (responseCode == 200) {
                        i = 0;
                    } else {
                        if (responseCode != -1) {
                            i = (-2000) - responseCode;
                        }
                        z = false;
                    }
                } catch (IllegalAccessError e11) {
                    StringBuilder sb = AbstractC١٣٠٧.m٣٣٩٩("illegal access error:");
                    sb.append(e11.getMessage());
                    Log.e("TuringHttpUtil", sb.toString());
                    e11.printStackTrace();
                    i = -2060;
                } catch (Throwable th4) {
                    Log.w("TuringHttpUtil", th4);
                    th4.printStackTrace();
                }
            } catch (ProtocolException e12) {
                StringBuilder sb2 = AbstractC١٣٠٧.m٣٣٩٩("protocol error:");
                sb2.append(e12.getMessage());
                Log.e("TuringHttpUtil", sb2.toString());
                e12.printStackTrace();
                i = -2051;
            } catch (IllegalStateException e13) {
                StringBuilder sb3 = AbstractC١٣٠٧.m٣٣٩٩("illegal state error:");
                sb3.append(e13.getMessage());
                Log.e("TuringHttpUtil", sb3.toString());
                e13.printStackTrace();
                i = -2061;
            } catch (IOException e14) {
                StringBuilder sb4 = AbstractC١٣٠٧.m٣٣٩٩("post io error:");
                sb4.append(e14.getMessage());
                Log.e("TuringHttpUtil", sb4.toString());
                e14.printStackTrace();
                i = -2056;
            }
        }
        if (i != 0) {
            return new C٠٠٥٥(i, 0, new byte[0]);
        }
        AtomicReference atomicReference = new AtomicReference();
        int i4 = -4000;
        if (uRLConnection != null && z) {
            try {
                InputStream inputStream = uRLConnection.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i5 = inputStream.read();
                    if (i5 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(i5);
                }
                byteArray = byteArrayOutputStream.toByteArray();
                i4 = 0;
            } catch (Exception e15) {
                e15.printStackTrace();
            } catch (IOException e16) {
                e16.printStackTrace();
                i4 = -4056;
            }
            atomicReference.set(byteArray);
            uRLConnection.disconnect();
        }
        return i4 != 0 ? new C٠٠٥٥(i4, 0, new byte[0]) : new C٠٠٥٥(i4, 0, (byte[]) atomicReference.get());
    }

    public void m٢١٣(Context context) {
        if (context != null) {
            try {
                int i = औठशन.ओथऱछ.ड़ॴतॿ(context);
                if (this.f١١٩ == -1) {
                    this.f١١٩ = i;
                    return;
                } else if (this.f١١٩ == i) {
                    return;
                } else {
                    this.f١١٩ = i;
                }
            } catch (Exception e) {
                थॺञऋ.षग़य़ख.ञड़ख़ॡ(3, e, "mayChangeNetwork exception occur", new Object[0]);
                return;
            }
        }
        थॺञऋ.षग़य़ख.ओथऱछ("changeNetwork call", new Object[0]);
        synchronized (((List) this.f١٢٠)) {
            try {
                Iterator it = ((List) this.f١٢٠).iterator();
                while (it.hasNext()) {
                    ((com.tencent.msdk.dns.core.rest.share.ञड़ख़ॡ) it.next()).ओथऱछ();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C٠٠٤٤(String[] strArr) {
        this.f١١٩ = 0;
        this.f١٢٠ = strArr;
    }
}