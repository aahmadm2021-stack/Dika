package com.turingfd.sdk.pri_mini;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public final class C٠٠٧٤ extends Thread {

    public final InputStream f١٨٩;

    public final /* synthetic */ androidx.work.impl.इरउच f١٩٠;

    public final ByteArrayOutputStream f١٩١;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C٠٠٧٤(androidx.work.impl.इरउच r1, String str, InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream) {
        super(str);
        this.f١٩٠ = r1;
        this.f١٨٩ = inputStream;
        this.f١٩١ = byteArrayOutputStream;
    }

    public final void run() {
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = this.f١٨٩.read(bArr);
                if (i < 0) {
                    synchronized (this.f١٩٠.ॺलऎऑ) {
                        this.f١٩١.write(":RET=EOF".getBytes());
                        this.f١٩١.flush();
                    }
                    synchronized (this.f١٩٠.ञड़ख़ॡ) {
                        this.f١٩٠.ञड़ख़ॡ.notifyAll();
                    }
                    return;
                }
                if (i > 0) {
                    synchronized (this.f١٩٠.ॺलऎऑ) {
                        this.f١٩١.write(bArr, 0, i);
                        this.f١٩١.flush();
                    }
                    synchronized (this.f١٩٠.ञड़ख़ॡ) {
                        this.f١٩٠.ञड़ख़ॡ.notifyAll();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}