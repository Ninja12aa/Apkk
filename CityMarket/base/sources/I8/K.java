package I8;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static K f2977c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2979b;

    public static boolean b(String str) {
        W.c("hmsSdk", "refresh sp aes key");
        if (TextUtils.isEmpty(str)) {
            W.c("hmsSdk", "refreshLocalKey(): encrypted key is empty");
            return false;
        }
        C0642j.e(AbstractC0635c.s(), "Privacy_MY", "PrivacyData", str);
        C0642j.d(AbstractC0635c.s(), "flashKeyTime", System.currentTimeMillis());
        return true;
    }

    public static K c() {
        if (f2977c == null) {
            synchronized (K.class) {
                if (f2977c == null) {
                    f2977c = new K();
                }
            }
        }
        return f2977c;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d9 A[LOOP:0: B:28:0x00d7->B:29:0x00d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:36:0x0105  */
    /* JADX WARN: Code duplicated, block: B:38:0x0108  */
    /* JADX WARN: Code duplicated, block: B:39:0x0110  */
    public final String a() throws Throwable {
        String strA;
        String strG;
        String strC;
        String strC2;
        String strC3;
        String strC4;
        byte[] bArrB;
        byte[] bArrB2;
        byte[] bArrB3;
        byte[] bArrB4;
        int length;
        char[] cArr;
        int i10;
        byte[] bArrB5;
        byte[] bArr;
        if (TextUtils.isEmpty(this.f2978a)) {
            String strB = C0642j.b(AbstractC0635c.s(), "Privacy_MY", "PrivacyData");
            if (TextUtils.isEmpty(strB)) {
                strA = S8.b.c(16);
                b(R8.a.g("analytics_keystore", strA));
            } else {
                String strE = R8.a.e("analytics_keystore", strB);
                if (TextUtils.isEmpty(strE)) {
                    W.c("hmsSdk", "deCrypt work key first");
                    if (TextUtils.isEmpty(this.f2979b)) {
                        Y y10 = new Y();
                        long jA = C0642j.a(AbstractC0635c.s(), "assemblyFlash");
                        if (-1 == jA) {
                            W.c("hmsSdk", "First init components");
                        } else {
                            if (System.currentTimeMillis() - jA <= 31536000000L) {
                                strC = y10.c("aprpap");
                                strC2 = y10.c("febdoc");
                                strC3 = y10.c("marfil");
                                strC4 = y10.c("maywnj");
                            }
                            bArrB = S8.c.b(strC);
                            bArrB2 = S8.c.b(strC2);
                            bArrB3 = S8.c.b(strC3);
                            bArrB4 = S8.c.b("f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc");
                            length = bArrB.length;
                            if (length > bArrB2.length) {
                                length = bArrB2.length;
                            }
                            if (length > bArrB3.length) {
                                length = bArrB3.length;
                            }
                            if (length > bArrB4.length) {
                                length = bArrB4.length;
                            }
                            cArr = new char[length];
                            for (i10 = 0; i10 < length; i10++) {
                                cArr[i10] = (char) (((bArrB[i10] ^ bArrB2[i10]) ^ bArrB3[i10]) ^ bArrB4[i10]);
                            }
                            bArrB5 = S8.c.b(strC4);
                            if (length <= 0) {
                                S8.e.a("PBKDF2", "pbkdf password is empty.");
                                bArr = new byte[0];
                            } else if (bArrB5.length <= 0) {
                                S8.e.a("PBKDF2", "pbkdf salt is empty.");
                                bArr = new byte[0];
                            } else if (bArrB5.length < 16) {
                                S8.e.a("PBKDF2", "pbkdf salt parameter length is not enough, length must be more than 16.");
                                bArr = new byte[0];
                            } else {
                                S8.e.a("PBKDF2", "pbkdf bytes parameter count is less than 256.");
                                bArr = new byte[0];
                            }
                            this.f2979b = S8.c.a(bArr);
                        }
                        W.c("hmsSdk", "refresh components");
                        strC = S8.b.c(128);
                        y10.b("aprpap", strC);
                        strC2 = S8.b.c(128);
                        y10.b("febdoc", strC2);
                        strC3 = S8.b.c(128);
                        y10.b("marfil", strC3);
                        strC4 = S8.b.c(128);
                        y10.b("maywnj", strC4);
                        C0642j.d(AbstractC0635c.s(), "assemblyFlash", System.currentTimeMillis());
                        bArrB = S8.c.b(strC);
                        bArrB2 = S8.c.b(strC2);
                        bArrB3 = S8.c.b(strC3);
                        bArrB4 = S8.c.b("f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc");
                        length = bArrB.length;
                        if (length > bArrB2.length) {
                            length = bArrB2.length;
                        }
                        if (length > bArrB3.length) {
                            length = bArrB3.length;
                        }
                        if (length > bArrB4.length) {
                            length = bArrB4.length;
                        }
                        cArr = new char[length];
                        while (i10 < length) {
                            cArr[i10] = (char) (((bArrB[i10] ^ bArrB2[i10]) ^ bArrB3[i10]) ^ bArrB4[i10]);
                        }
                        bArrB5 = S8.c.b(strC4);
                        if (length <= 0) {
                            S8.e.a("PBKDF2", "pbkdf password is empty.");
                            bArr = new byte[0];
                        } else if (bArrB5.length <= 0) {
                            S8.e.a("PBKDF2", "pbkdf salt is empty.");
                            bArr = new byte[0];
                        } else if (bArrB5.length < 16) {
                            S8.e.a("PBKDF2", "pbkdf salt parameter length is not enough, length must be more than 16.");
                            bArr = new byte[0];
                        } else {
                            S8.e.a("PBKDF2", "pbkdf bytes parameter count is less than 256.");
                            bArr = new byte[0];
                        }
                        this.f2979b = S8.c.a(bArr);
                    }
                    strA = I.a(strB, this.f2979b);
                    if (TextUtils.isEmpty(strA)) {
                        strA = S8.b.c(16);
                        strG = R8.a.g("analytics_keystore", strA);
                    } else {
                        strG = R8.a.g("analytics_keystore", strA);
                    }
                    b(strG);
                    Y.e();
                } else {
                    strA = strE;
                }
            }
            this.f2978a = strA;
        }
        return this.f2978a;
    }
}
