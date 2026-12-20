package p107gc;

import android.support.v4.media.session.c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.spec.InvalidParameterSpecException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class H2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<C2841x3> f27732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<Integer, Set<C2841x3>> f27733b;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C2841x3 c2841x3 = C2841x3.f28504d;
        linkedHashSet.add(c2841x3);
        C2841x3 c2841x4 = C2841x3.f28505e;
        linkedHashSet.add(c2841x4);
        C2841x3 c2841x5 = C2841x3.f28506f;
        linkedHashSet.add(c2841x5);
        C2841x3 c2841x6 = C2841x3.f28509i;
        linkedHashSet.add(c2841x6);
        C2841x3 c2841x7 = C2841x3.f28510j;
        linkedHashSet.add(c2841x7);
        C2841x3 c2841x8 = C2841x3.f28511k;
        linkedHashSet.add(c2841x8);
        C2841x3 c2841x9 = C2841x3.f28507g;
        linkedHashSet.add(c2841x9);
        C2841x3 c2841x10 = C2841x3.f28508h;
        linkedHashSet.add(c2841x10);
        f27732a = Collections.unmodifiableSet(linkedHashSet);
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        hashSet.add(c2841x6);
        hashSet2.add(c2841x7);
        hashSet3.add(c2841x8);
        hashSet3.add(c2841x3);
        hashSet3.add(c2841x9);
        hashSet4.add(c2841x4);
        hashSet5.add(c2841x5);
        hashSet5.add(c2841x10);
        map.put(128, Collections.unmodifiableSet(hashSet));
        map.put(192, Collections.unmodifiableSet(hashSet2));
        map.put(256, Collections.unmodifiableSet(hashSet3));
        map.put(384, Collections.unmodifiableSet(hashSet4));
        map.put(512, Collections.unmodifiableSet(hashSet5));
        f27733b = Collections.unmodifiableMap(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v29, types: [T, byte[]] */
    public static C2787o2 a(J2 j10, byte[] bArr, SecretKey secretKey, b5 b5Var, P2 p10) throws Throwable {
        DeflaterOutputStream deflaterOutputStream;
        Deflater deflater;
        byte[] byteArray;
        byte[] bArr2;
        int i10;
        O0 o10;
        boolean z10;
        int i11;
        int i12;
        c(secretKey, j10.f27780o);
        T1 t10 = j10.f27782q;
        if (t10 == null) {
            byteArray = bArr;
        } else {
            if (!t10.equals(T1.f27982b)) {
                throw new C2827v1("Unsupported compression algorithm: " + t10);
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    deflater = new Deflater(8, true);
                    try {
                        DeflaterOutputStream deflaterOutputStream2 = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                        try {
                            deflaterOutputStream2.write(bArr);
                            deflaterOutputStream2.close();
                            deflater.end();
                            byteArray = byteArrayOutputStream.toByteArray();
                        } catch (Throwable th) {
                            th = th;
                            deflaterOutputStream = deflaterOutputStream2;
                            if (deflaterOutputStream != null) {
                                deflaterOutputStream.close();
                            }
                            if (deflater != null) {
                                deflater.end();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        deflaterOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    deflaterOutputStream = null;
                    deflater = null;
                }
            } catch (Exception e10) {
                throw new C2827v1(c.i(e10, new StringBuilder("Couldn't compress plain text: ")), e10);
            }
        }
        b5 b5VarC = j10.f27776f;
        byte[] bytes = (b5VarC == null ? b5.c(j10.toString().getBytes(C2760k.f28305a)) : b5VarC).f27951a.getBytes(Charset.forName("ASCII"));
        C2841x3 c2841x3 = C2841x3.f28504d;
        C2841x3 c2841x4 = j10.f27780o;
        if (c2841x4.equals(c2841x3) || c2841x4.equals(C2841x3.f28505e) || c2841x4.equals(C2841x3.f28506f)) {
            bArr2 = new byte[16];
            p10.a().nextBytes(bArr2);
            Provider providerB = p10.b();
            Provider provider = p10.f27915e;
            if (provider == null) {
                provider = p10.f28372a;
            }
            M1 m1 = new M1(secretKey);
            try {
                byte[] bArrDoFinal = C2852z2.k(m1.f27871b, true, bArr2, providerB).doFinal(byteArray);
                if (bytes == null) {
                    i10 = 0;
                } else {
                    long length = ((long) bytes.length) * 8;
                    i10 = (int) length;
                    if (i10 != length) {
                        throw new R0();
                    }
                }
                byte[] bArrArray = ByteBuffer.allocate(8).putLong(i10).array();
                o10 = new O0(bArrDoFinal, Arrays.copyOf(C2807s.f(m1.f27870a, ByteBuffer.allocate(bytes.length + 16 + bArrDoFinal.length + bArrArray.length).put(bytes).put(bArr2).put(bArrDoFinal).put(bArrArray).array(), provider), m1.f27872c));
            } catch (Exception e11) {
                throw new C2827v1(e11.getMessage(), e11);
            }
        } else if (c2841x4.equals(C2841x3.f28509i) || c2841x4.equals(C2841x3.f28510j) || c2841x4.equals(C2841x3.f28511k)) {
            byte[] bArr3 = new byte[12];
            p10.a().nextBytes(bArr3);
            B2 b10 = new B2(bArr3);
            Provider providerB2 = p10.b();
            SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getEncoded(), "AES");
            byte[] bArr4 = (byte[]) b10.f27638a;
            try {
                try {
                    Cipher cipher = providerB2 != null ? Cipher.getInstance("AES/GCM/NoPadding", providerB2) : Cipher.getInstance("AES/GCM/NoPadding");
                    try {
                        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr4));
                        cipher.updateAAD(bytes);
                        try {
                            byte[] bArrDoFinal2 = cipher.doFinal(byteArray);
                            int length2 = bArrDoFinal2.length - 16;
                            byte[] bArr5 = new byte[length2];
                            System.arraycopy(bArrDoFinal2, 0, bArr5, 0, length2);
                            byte[] bArr6 = new byte[16];
                            System.arraycopy(bArrDoFinal2, length2, bArr6, 0, 16);
                            AlgorithmParameters parameters = cipher.getParameters();
                            if (parameters == null) {
                                throw new C2827v1("AES GCM ciphers are expected to make use of algorithm parameters");
                            }
                            try {
                                GCMParameterSpec gCMParameterSpec = (GCMParameterSpec) parameters.getParameterSpec(GCMParameterSpec.class);
                                ?? iv = gCMParameterSpec.getIV();
                                int tLen = gCMParameterSpec.getTLen();
                                if (iv == 0) {
                                    i11 = 0;
                                } else {
                                    long length3 = ((long) iv.length) * 8;
                                    i11 = (int) length3;
                                    if (i11 != length3) {
                                        throw new R0();
                                    }
                                }
                                if (i11 != 96) {
                                    if (iv != 0) {
                                        long length4 = ((long) iv.length) * 8;
                                        i12 = (int) length4;
                                        if (i12 != length4) {
                                            throw new R0();
                                        }
                                    } else {
                                        i12 = 0;
                                    }
                                    throw new C2827v1(String.format("IV length of %d bits is required, got %d", 96, Integer.valueOf(i12)));
                                }
                                if (tLen != 128) {
                                    throw new C2827v1(String.format("Authentication tag length of %d bits is required, got %d", 128, Integer.valueOf(tLen)));
                                }
                                b10.f27638a = iv;
                                o10 = new O0(bArr5, bArr6);
                                bArr2 = (byte[]) b10.f27638a;
                            } catch (InvalidParameterSpecException e12) {
                                throw new C2827v1(e12.getMessage(), e12);
                            }
                        } catch (BadPaddingException | IllegalBlockSizeException e13) {
                            throw new C2827v1("Couldn't encrypt with AES/GCM/NoPadding: " + e13.getMessage(), e13);
                        }
                    } catch (NoClassDefFoundError unused) {
                        z10 = true;
                        U3 u3F = C2813t.f(secretKeySpec, z10, bArr4, bytes);
                        byte[] bArr7 = new byte[u3F.e(byteArray.length)];
                        int iF = u3F.f(byteArray, 0, byteArray.length, bArr7, 0);
                        try {
                            int iA = (iF + u3F.a(iF, bArr7)) - 16;
                            byte[] bArr8 = new byte[iA];
                            byte[] bArr9 = new byte[16];
                            System.arraycopy(bArr7, 0, bArr8, 0, iA);
                            System.arraycopy(bArr7, iA, bArr9, 0, 16);
                            o10 = new O0(bArr8, bArr9);
                        } catch (C2750i1 e14) {
                            throw new C2827v1("Couldn't generate GCM authentication tag: " + e14.getMessage(), e14);
                        }
                    }
                } catch (NoClassDefFoundError unused2) {
                    z10 = true;
                }
            } catch (InvalidAlgorithmParameterException e15) {
                e = e15;
                throw new C2827v1("Couldn't create AES/GCM/NoPadding cipher: " + e.getMessage(), e);
            } catch (InvalidKeyException e16) {
                e = e16;
                throw new C2827v1("Couldn't create AES/GCM/NoPadding cipher: " + e.getMessage(), e);
            } catch (NoSuchAlgorithmException e17) {
                e = e17;
                throw new C2827v1("Couldn't create AES/GCM/NoPadding cipher: " + e.getMessage(), e);
            } catch (NoSuchPaddingException e18) {
                e = e18;
                throw new C2827v1("Couldn't create AES/GCM/NoPadding cipher: " + e.getMessage(), e);
            }
        } else {
            if (!c2841x4.equals(C2841x3.f28507g) && !c2841x4.equals(C2841x3.f28508h)) {
                throw new C2827v1(C2852z2.g(c2841x4, f27732a));
            }
            bArr2 = new byte[16];
            p10.a().nextBytes(bArr2);
            Provider providerB3 = p10.b();
            Provider provider2 = p10.f27915e;
            if (provider2 == null) {
                provider2 = p10.f28372a;
            }
            Map<String, Object> map = j10.f27775e;
            byte[] bArrA = map.get("epu") instanceof String ? new b5((String) map.get("epu")).a() : null;
            byte[] bArrA2 = map.get("epv") instanceof String ? new b5((String) map.get("epv")).a() : null;
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream2.write(C2852z2.f28543a);
                byte[] encoded = secretKey.getEncoded();
                byteArrayOutputStream2.write(encoded);
                int length5 = encoded.length * 8;
                byteArrayOutputStream2.write(C2807s.e(length5 / 2));
                String str = c2841x4.f27867a;
                Charset charset = C2760k.f28305a;
                byteArrayOutputStream2.write(str.getBytes(charset));
                byte[] bArr10 = C2852z2.f28544b;
                if (bArrA != null) {
                    byteArrayOutputStream2.write(C2807s.e(bArrA.length));
                    byteArrayOutputStream2.write(bArrA);
                } else {
                    byteArrayOutputStream2.write(bArr10);
                }
                if (bArrA2 != null) {
                    byteArrayOutputStream2.write(C2807s.e(bArrA2.length));
                    byteArrayOutputStream2.write(bArrA2);
                } else {
                    byteArrayOutputStream2.write(bArr10);
                }
                byteArrayOutputStream2.write(C2852z2.f28545c);
                try {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-" + length5).digest(byteArrayOutputStream2.toByteArray());
                    int length6 = bArrDigest.length / 2;
                    byte[] bArr11 = new byte[length6];
                    System.arraycopy(bArrDigest, 0, bArr11, 0, length6);
                    try {
                        byte[] bArrDoFinal3 = C2852z2.k(new SecretKeySpec(bArr11, "AES"), true, bArr2, providerB3).doFinal(byteArray);
                        SecretKeySpec secretKeySpecR = C2852z2.r(secretKey, c2841x4, bArrA, bArrA2);
                        StringBuilder sb2 = new StringBuilder();
                        if (b5VarC == null) {
                            b5VarC = b5.c(j10.toString().getBytes(charset));
                        }
                        sb2.append(b5VarC.f27951a);
                        sb2.append(".");
                        sb2.append(b5Var.f27951a);
                        sb2.append(".");
                        sb2.append(b5.c(bArr2).f27951a);
                        sb2.append(".");
                        sb2.append(b5.c(bArrDoFinal3));
                        o10 = new O0(bArrDoFinal3, C2807s.f(secretKeySpecR, sb2.toString().getBytes(charset), provider2));
                    } catch (Exception e19) {
                        throw new C2827v1(e19.getMessage(), e19);
                    }
                } catch (NoSuchAlgorithmException e20) {
                    throw new C2827v1(e20.getMessage(), e20);
                }
            } catch (IOException e21) {
                throw new C2827v1(e21.getMessage(), e21);
            }
        }
        return new C2787o2(j10, b5Var, b5.c(bArr2), b5.c(o10.f27885a), b5.c(o10.f27886b));
    }

    public static SecretKeySpec b(C2841x3 c2841x3, SecureRandom secureRandom) throws C2827v1 {
        Set<C2841x3> set = f27732a;
        if (!set.contains(c2841x3)) {
            throw new C2827v1(C2852z2.g(c2841x3, set));
        }
        byte[] bArr = new byte[c2841x3.f28512c / 8];
        secureRandom.nextBytes(bArr);
        return new SecretKeySpec(bArr, "AES");
    }

    public static void c(SecretKey secretKey, C2841x3 c2841x3) throws C2753i4 {
        int i10;
        try {
            int i11 = c2841x3.f28512c;
            byte[] encoded = secretKey.getEncoded();
            if (encoded == null) {
                i10 = 0;
            } else {
                long length = ((long) encoded.length) * 8;
                i10 = (int) length;
                if (i10 != length) {
                    throw new R0();
                }
            }
            if (i11 == i10) {
                return;
            }
            throw new C2753i4("The Content Encryption Key (CEK) length for " + c2841x3 + " must be " + c2841x3.f28512c + " bits");
        } catch (R0 e10) {
            throw new C2753i4("The Content Encryption Key (CEK) is too long: " + e10.getMessage());
        }
    }
}
