package com.medallia.digital.mobilesdk;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2561l2 implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f25059c = "AndroidKeyStore";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f25060d = "AES/GCM/NoPadding";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f25061e = "MD_SDK_KEYSTORE_V3";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f25062f = "MD_SDK_KEYSTORE_V2";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f25063g = 12;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f25064h = 128;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static C2561l2 f25065i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KeyStore f25066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25067b = false;

    public C2561l2() {
        try {
            KeyStore keyStore = KeyStore.getInstance(f25059c);
            this.f25066a = keyStore;
            keyStore.load(null);
            if (this.f25066a.containsAlias(f25061e)) {
                return;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", f25059c);
            try {
                boolean zHasSystemFeature = S1.c().b().getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore");
                J1.b("using Strong Box: " + zHasSystemFeature);
                keyGenerator.init(new KeyGenParameterSpec.Builder(f25061e, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).setIsStrongBoxBacked(zHasSystemFeature).build());
            } catch (Exception e10) {
                J1.c(e10.getMessage());
                keyGenerator.init(new KeyGenParameterSpec.Builder(f25061e, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).build());
            }
            keyGenerator.generateKey();
            e();
        } catch (Exception e11) {
            J1.c(e11.getMessage());
        }
    }

    private String b(C2638z3.a aVar) {
        String strA = C2638z3.b().a(aVar, (String) null);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return b(strA);
    }

    private String b(String str) {
        try {
            Cipher cipher = Cipher.getInstance(f25060d);
            cipher.init(2, this.f25066a.getKey(f25062f, null), new GCMParameterSpec(128, b()));
            return new String(cipher.doFinal(Base64.decode(str, 0)));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    private byte[] b() {
        return Base64.decode(C2638z3.b().a(C2638z3.a.LENNY, ""), 0);
    }

    public static C2561l2 c() {
        if (f25065i == null) {
            f25065i = new C2561l2();
        }
        return f25065i;
    }

    private Key d() {
        try {
            return this.f25066a.getKey(f25061e, null);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    public String a(C2638z3.a aVar) {
        String strA = C2638z3.b().a(aVar, (String) null);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return a(strA);
    }

    public String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            byte[] bArrDecode = Base64.decode(str, 0);
            if (bArrDecode.length < 12) {
                return b(str);
            }
            byte[] bArr = new byte[12];
            System.arraycopy(bArrDecode, 0, bArr, 0, 12);
            int length = bArrDecode.length - 12;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArrDecode, 12, bArr2, 0, length);
            Cipher cipher = Cipher.getInstance(f25060d);
            cipher.init(2, d(), new GCMParameterSpec(128, bArr));
            return new String(cipher.doFinal(bArr2));
        } catch (GeneralSecurityException e10) {
            J1.b("Decrypt fails trying to decrypt with fixed IV: " + e10.getMessage());
            return b(str);
        } catch (Exception e11) {
            J1.c(e11.getMessage());
            return "";
        }
    }

    public void a() {
        if (this.f25067b) {
            try {
                if (this.f25066a.containsAlias(f25062f)) {
                    this.f25066a.deleteEntry(f25062f);
                }
                C2638z3.b().c().edit().remove("LENNY").commit();
            } catch (KeyStoreException e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    public void a(C2638z3.a aVar, String str) {
        C2638z3.b().b(aVar, !TextUtils.isEmpty(str) ? c(str) : null);
    }

    public String c(String str) {
        try {
            Cipher cipher = Cipher.getInstance(f25060d);
            cipher.init(1, d());
            byte[] bArrDoFinal = cipher.doFinal(str.getBytes());
            byte[] iv = cipher.getIV();
            byte[] bArr = new byte[iv.length + bArrDoFinal.length];
            System.arraycopy(iv, 0, bArr, 0, iv.length);
            System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
            return Base64.encodeToString(bArr, 0);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        f25065i = null;
    }

    public void e() {
        C2638z3.a aVar = C2638z3.a.API_TOKEN;
        a(aVar, b(aVar));
        C2638z3.a aVar2 = C2638z3.a.ACCESS_TOKEN;
        a(aVar2, b(aVar2));
        C2638z3.a aVar3 = C2638z3.a.OCQ_USER_ID;
        a(aVar3, b(aVar3));
        C2638z3.a aVar4 = C2638z3.a.OCQ_PREVIOUS_USER_ID;
        a(aVar4, b(aVar4));
        this.f25067b = true;
    }
}
