package com.turingfd.sdk.pri_mini;

import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Stack;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import top.zibin.luban.io.C١٢١٠;

public final class C٠١٠٥ {

    public static final String[] f٢٩٩ = {"px", "dp", "sp", "pt", "in", "mm"};

    public int[] f٣٠٠;

    public int f٣٠١;

    public C١٢١٠ f٣٠٢;

    public byte[] f٣٠٣;

    public int f٣٠٤;

    public int f٣٠٥;

    public HashMap f٣٠٦;

    public String[] f٣٠٧;

    public int f٣٠٨;

    public final int m٣٤٨(int i) {
        byte[] bArr = this.f٣٠٣;
        return (bArr[i] & 255) | ((bArr[i + 3] << 24) & (-16777216)) | ((bArr[i + 2] << 16) & 16711680) | ((bArr[i + 1] << 8) & 65280);
    }

    public final void m٣٤٩(boolean z) {
        int i = m٣٤٨(this.f٣٠٥ + 16);
        String str = m٣٥١(m٣٤٨(this.f٣٠٥ + 20));
        String str2 = m٣٥١(i);
        HashMap map = this.f٣٠٦;
        if (z) {
            this.f٣٠٢.getClass();
            map.put(str, str2);
        } else {
            this.f٣٠٢.getClass();
            map.remove(str);
        }
        this.f٣٠٥ += 24;
    }

    public final Document m٣٥٠(InputStream inputStream) {
        String str;
        String str2;
        String string;
        byte[] bArr;
        C١٢١٠ r1 = new C١٢١٠(19);
        this.f٣٠٢ = r1;
        byte[] bArr2 = new byte[inputStream.available()];
        this.f٣٠٣ = bArr2;
        inputStream.read(bArr2);
        inputStream.close();
        while (true) {
            int i = this.f٣٠٥;
            if (i >= this.f٣٠٣.length) {
                this.f٣٠٢.getClass();
                return (Document) r1.f٢٩٨٩;
            }
            int i2 = m٣٤٨(i);
            if (i2 == -1) {
                this.f٣٠٢.getClass();
            } else if (i2 == 524291) {
                C١٢١٠ r2 = this.f٣٠٢;
                Document documentNewDocument = ((DocumentBuilder) r2.f٢٩٩٠).newDocument();
                r2.f٢٩٨٩ = documentNewDocument;
                ((Stack) r2.f٢٩٩١).push(documentNewDocument);
                this.f٣٠٥ += 8;
            } else if (i2 == 524672) {
                int i3 = m٣٤٨(this.f٣٠٥ + 4);
                int i4 = (i3 / 4) - 2;
                this.f٣٠٨ = i4;
                this.f٣٠٠ = new int[i4];
                for (int i5 = 0; i5 < this.f٣٠٨; i5++) {
                    this.f٣٠٠[i5] = m٣٤٨(((i5 + 2) * 4) + this.f٣٠٥);
                }
                this.f٣٠٥ += i3;
            } else if (i2 != 1835009) {
                switch (i2) {
                    case 1048832:
                        m٣٤٩(true);
                        break;
                    case 1048833:
                        m٣٤٩(false);
                        break;
                    case 1048834:
                        int i6 = m٣٤٨(this.f٣٠٥ + 16);
                        int i7 = m٣٤٨(this.f٣٠٥ + 20);
                        int i8 = this.f٣٠٥;
                        byte[] bArr3 = this.f٣٠٣;
                        int i9 = (65280 & (bArr3[i8 + 29] << 8)) | (bArr3[i8 + 28] & 255);
                        String str3 = m٣٥١(i7);
                        HashMap map = this.f٣٠٦;
                        if (i6 == -1) {
                            str2 = str3;
                            str = "";
                        } else {
                            str = m٣٥١(i6);
                            str2 = map.containsKey(str) ? ((String) map.get(str)) + ':' + str3 : str3;
                        }
                        this.f٣٠٥ += 36;
                        com.google.firebase.messaging.घसथॼ[] r12 = new com.google.firebase.messaging.घसथॼ[i9];
                        int i10 = 0;
                        while (i10 < i9) {
                            int i11 = m٣٤٨(this.f٣٠٥);
                            int i12 = m٣٤٨(this.f٣٠٥ + 4);
                            int i13 = m٣٤٨(this.f٣٠٥ + 8);
                            int i14 = m٣٤٨(this.f٣٠٥ + 12);
                            int i15 = m٣٤٨(this.f٣٠٥ + 16);
                            com.google.firebase.messaging.घसथॼ[] r18 = r12;
                            com.google.firebase.messaging.घसथॼ r3 = new com.google.firebase.messaging.घसथॼ(6, false);
                            r3.ॿशऔठ = m٣٥١(i12);
                            if (i11 == -1) {
                                r3.ॺटॸऎ = null;
                                r3.ळउॷठ = null;
                            } else {
                                String str4 = m٣٥١(i11);
                                if (map.containsKey(str4)) {
                                    r3.ॺटॸऎ = str4;
                                    r3.ळउॷठ = (String) map.get(str4);
                                }
                            }
                            if (i13 == -1) {
                                switch (i14) {
                                    case 16777224:
                                        string = String.format("@id/0x%08X", new Object[]{Integer.valueOf(i15)});
                                        break;
                                    case 33554440:
                                        string = String.format("?id/0x%08X", new Object[]{Integer.valueOf(i15)});
                                        break;
                                    case 50331656:
                                        string = m٣٥١(i15);
                                        break;
                                    case 67108872:
                                        string = Float.toString(Float.intBitsToFloat(i15));
                                        break;
                                    case 83886088:
                                        string = Integer.toString(i15 >> 8) + f٢٩٩[i15 & 255];
                                        break;
                                    case 100663304:
                                        string = new DecimalFormat("#.##%").format(((double) i15) / 2.147483647E9d);
                                        break;
                                    case 268435464:
                                    case 285212680:
                                        string = Integer.toString(i15);
                                        break;
                                    case 301989896:
                                        string = Boolean.toString(i15 != 0);
                                        break;
                                    case 469762056:
                                    case 486539272:
                                        string = String.format("#%08X", new Object[]{Integer.valueOf(i15)});
                                        break;
                                    default:
                                        string = String.format("%08X/0x%08X", new Object[]{Integer.valueOf(i14), Integer.valueOf(i15)});
                                        break;
                                }
                                r3.छकवध = string;
                            } else {
                                r3.छकवध = m٣٥١(i13);
                            }
                            r18[i10] = r3;
                            this.f٣٠٥ += 20;
                            i10++;
                            r12 = r18;
                        }
                        com.google.firebase.messaging.घसथॼ[] r19 = r12;
                        C١٢١٠ r4 = this.f٣٠٢;
                        r4.getClass();
                        Element elementCreateElement = (str == null || "".equals(str)) ? ((Document) r4.f٢٩٨٩).createElement(str3) : ((Document) r4.f٢٩٨٩).createElementNS(str, str2);
                        for (int i16 = 0; i16 < i9; i16++) {
                            com.google.firebase.messaging.घसथॼ r5 = r19[i16];
                            String str5 = (String) r5.ॺटॸऎ;
                            if (str5 == null || "".equals(str5)) {
                                elementCreateElement.setAttribute((String) r5.ॿशऔठ, (String) r5.छकवध);
                            } else {
                                elementCreateElement.setAttributeNS((String) r5.ॺटॸऎ, ((String) r5.ळउॷठ) + ':' + ((String) r5.ॿशऔठ), (String) r5.छकवध);
                            }
                        }
                        Stack stack = (Stack) r4.f٢٩٩١;
                        ((Node) stack.peek()).appendChild(elementCreateElement);
                        stack.push(elementCreateElement);
                        break;
                    case 1048835:
                        int i17 = m٣٤٨(this.f٣٠٥ + 16);
                        m٣٥١(m٣٤٨(this.f٣٠٥ + 20));
                        if (i17 != -1) {
                            m٣٥١(i17);
                        }
                        ((Stack) this.f٣٠٢.f٢٩٩١).pop();
                        this.f٣٠٥ += 24;
                        break;
                    case 1048836:
                        String str6 = m٣٥١(m٣٤٨(this.f٣٠٥ + 16));
                        C١٢١٠ r6 = this.f٣٠٢;
                        ((Node) ((Stack) r6.f٢٩٩١).peek()).appendChild(((Document) r6.f٢٩٨٩).createCDATASection(str6));
                        this.f٣٠٥ += 28;
                        break;
                    default:
                        this.f٣٠٥ += 4;
                        break;
                }
            } else {
                int i18 = m٣٤٨(this.f٣٠٥ + 4);
                this.f٣٠١ = m٣٤٨(this.f٣٠٥ + 8);
                this.f٣٠٤ = m٣٤٨(this.f٣٠٥ + 12);
                int i19 = this.f٣٠٥;
                int i20 = m٣٤٨(i19 + 20) + i19;
                int i21 = m٣٤٨(this.f٣٠٥ + 24);
                this.f٣٠٧ = new String[this.f٣٠١];
                for (int i22 = 0; i22 < this.f٣٠١; i22++) {
                    int i23 = m٣٤٨(((i22 + 7) * 4) + this.f٣٠٥) + i20;
                    String[] strArr = this.f٣٠٧;
                    byte[] bArr4 = this.f٣٠٣;
                    int i24 = bArr4[i23 + 1];
                    int i25 = bArr4[i23];
                    if (i24 == i25) {
                        bArr = new byte[i25];
                        for (int i26 = 0; i26 < i25; i26++) {
                            bArr[i26] = this.f٣٠٣[i23 + 2 + i26];
                        }
                    } else {
                        int i27 = (i25 & 255) | ((i24 << 8) & 65280);
                        bArr = new byte[i27];
                        for (int i28 = 0; i28 < i27; i28++) {
                            bArr[i28] = this.f٣٠٣[(i28 * 2) + i23 + 2];
                        }
                    }
                    strArr[i22] = new String(bArr);
                }
                if (i21 > 0) {
                    for (int i29 = 0; i29 < this.f٣٠٤; i29++) {
                    }
                }
                this.f٣٠٥ += i18;
            }
        }
    }

    public final String m٣٥١(int i) {
        if (i < 0 || i >= this.f٣٠١) {
            return null;
        }
        return this.f٣٠٧[i];
    }
}