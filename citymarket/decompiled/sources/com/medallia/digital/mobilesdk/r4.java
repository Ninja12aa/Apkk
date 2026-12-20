package com.medallia.digital.mobilesdk;

import android.annotation.TargetApi;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.stats.CodePackage;
import com.medallia.digital.mobilesdk.c7;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes3.dex */
final class r4 implements l8 {

    /* renamed from: b, reason: collision with root package name */
    private static final String f24250b = "AndroidKeyStore";

    /* renamed from: c, reason: collision with root package name */
    private static final String f24251c = "AES/GCM/NoPadding";

    /* renamed from: d, reason: collision with root package name */
    private static final String f24252d = "RSA/ECB/PKCS1Padding";

    /* renamed from: e, reason: collision with root package name */
    private static final String f24253e = "MD_SDK_KEYSTORE_V2";

    /* renamed from: f, reason: collision with root package name */
    private static final String f24254f = "MD_SDK_KEYSTORE";

    /* renamed from: g, reason: collision with root package name */
    private static final String f24255g = "CN=MD_SDK_KEYSTORE_V2";

    /* renamed from: h, reason: collision with root package name */
    private static final String f24256h = "AndroidOpenSSL";

    /* renamed from: i, reason: collision with root package name */
    private static final int f24257i = 30;

    /* renamed from: j, reason: collision with root package name */
    private static final int f24258j = 16;

    /* renamed from: k, reason: collision with root package name */
    private static final int f24259k = 12;

    /* renamed from: l, reason: collision with root package name */
    private static final int f24260l = 128;

    /* renamed from: m, reason: collision with root package name */
    private static final String f24261m = "AES";

    /* renamed from: n, reason: collision with root package name */
    private static final String f24262n = "RSA";

    /* renamed from: o, reason: collision with root package name */
    private static r4 f24263o;

    /* renamed from: a, reason: collision with root package name */
    private KeyStore f24264a;

    private r4() {
        c();
        if (Build.VERSION.SDK_INT >= 23) {
            k();
        } else {
            j();
        }
    }

    private void c() {
        c7 b10 = c7.b();
        c7.a aVar = c7.a.LENNY;
        if (b10.a(aVar, "").equals("")) {
            byte[] bArr = new byte[12];
            new SecureRandom().nextBytes(bArr);
            c7.b().b(aVar, Base64.encodeToString(bArr, 0));
        }
    }

    private void d() {
        c7 b10 = c7.b();
        c7.a aVar = c7.a.NALA;
        if (b10.a(aVar, (String) null) == null) {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            c7.b().b(aVar, Base64.encodeToString(b(bArr), 0));
        }
    }

    private byte[] e() {
        return Base64.decode(c7.b().a(c7.a.LENNY, ""), 0);
    }

    protected static r4 f() {
        if (f24263o == null) {
            f24263o = new r4();
        }
        return f24263o;
    }

    private Key g() {
        return Build.VERSION.SDK_INT >= 23 ? i() : h();
    }

    private Key h() {
        String a10 = c7.b().a(c7.a.NALA, (String) null);
        if (a10 == null) {
            d();
        }
        return new SecretKeySpec(a(Base64.decode(a10, 0)), f24261m);
    }

    private Key i() {
        try {
            return this.f24264a.getKey(f24253e, null);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }

    @TargetApi(18)
    private void j() {
        try {
            KeyStore keyStore = KeyStore.getInstance(f24250b);
            this.f24264a = keyStore;
            keyStore.load(null);
            if (this.f24264a.containsAlias(f24253e)) {
                return;
            }
            a();
            b();
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 30);
            KeyPairGeneratorSpec build = new KeyPairGeneratorSpec.Builder(g4.c().b()).setAlias(f24253e).setSubject(new X500Principal(f24255g)).setSerialNumber(BigInteger.TEN).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(f24262n, f24250b);
            keyPairGenerator.initialize(build);
            keyPairGenerator.generateKeyPair();
            d();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @TargetApi(23)
    private void k() {
        KeyGenParameterSpec.Builder blockModes;
        KeyGenParameterSpec.Builder encryptionPaddings;
        KeyGenParameterSpec.Builder randomizedEncryptionRequired;
        KeyGenParameterSpec build;
        try {
            KeyStore keyStore = KeyStore.getInstance(f24250b);
            this.f24264a = keyStore;
            keyStore.load(null);
            if (this.f24264a.containsAlias(f24253e)) {
                return;
            }
            a();
            b();
            KeyGenerator keyGenerator = KeyGenerator.getInstance(f24261m, f24250b);
            z1.g.a();
            blockModes = z1.f.a(f24253e, 3).setBlockModes(CodePackage.GCM);
            encryptionPaddings = blockModes.setEncryptionPaddings("NoPadding");
            randomizedEncryptionRequired = encryptionPaddings.setRandomizedEncryptionRequired(false);
            build = randomizedEncryptionRequired.build();
            keyGenerator.init(build);
            keyGenerator.generateKey();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected String a(c7.a aVar) {
        String a10 = c7.b().a(aVar, (String) null);
        if (TextUtils.isEmpty(a10)) {
            return null;
        }
        return a(a10);
    }

    String b(String str) {
        try {
            Cipher cipher = Cipher.getInstance(f24251c);
            cipher.init(1, g(), new GCMParameterSpec(128, e()));
            return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        f24263o = null;
    }

    private void b() {
        try {
            c7.b().c().edit().remove("MD_KEY_IV").commit();
            c7.b().c().edit().remove("MD_KEY_AES").commit();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    String a(String str) {
        try {
            Cipher cipher = Cipher.getInstance(f24251c);
            cipher.init(2, g(), new GCMParameterSpec(128, e()));
            return new String(cipher.doFinal(Base64.decode(str, 0)));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    private void a() {
        try {
            if (this.f24264a.containsAlias(f24254f)) {
                this.f24264a.deleteEntry(f24254f);
            }
        } catch (KeyStoreException e10) {
            z3.c(e10.getMessage());
        }
    }

    private byte[] b(byte[] bArr) {
        try {
            KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) this.f24264a.getEntry(f24253e, null);
            Cipher cipher = Cipher.getInstance(f24252d, f24256h);
            cipher.init(1, privateKeyEntry.getCertificate().getPublicKey());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, cipher);
            cipherOutputStream.write(bArr);
            cipherOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return new byte[0];
        }
    }

    protected void a(c7.a aVar, String str) {
        c7.b().b(aVar, !TextUtils.isEmpty(str) ? b(str) : null);
    }

    private byte[] a(byte[] bArr) {
        try {
            KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) this.f24264a.getEntry(f24253e, null);
            Cipher cipher = Cipher.getInstance(f24252d, f24256h);
            cipher.init(2, privateKeyEntry.getPrivateKey());
            CipherInputStream cipherInputStream = new CipherInputStream(new ByteArrayInputStream(bArr), cipher);
            ArrayList arrayList = new ArrayList();
            while (true) {
                int read = cipherInputStream.read();
                if (read == -1) {
                    break;
                }
                arrayList.add(Byte.valueOf((byte) read));
            }
            cipherInputStream.close();
            int size = arrayList.size();
            byte[] bArr2 = new byte[size];
            for (int i10 = 0; i10 < size; i10++) {
                bArr2[i10] = ((Byte) arrayList.get(i10)).byteValue();
            }
            return bArr2;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return new byte[0];
        }
    }
}
