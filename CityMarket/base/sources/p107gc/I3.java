package p107gc;

import I8.AbstractC0635c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class I3 extends H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2817t3 f27748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f27751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f27752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T2 f27753f;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2817t3 f27754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27755b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f27756c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f27757d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f27758e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte[] f27759f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public T2 f27760g = null;

        public b(C2817t3 c2817t3) {
            this.f27754a = c2817t3;
        }
    }

    private I3(b bVar) {
        super(true);
        C2817t3 c2817t3 = bVar.f27754a;
        this.f27748a = c2817t3;
        if (c2817t3 == null) {
            throw new NullPointerException("params == null");
        }
        int iA = c2817t3.a();
        byte[] bArr = bVar.f27756c;
        if (bArr == null) {
            this.f27749b = new byte[iA];
        } else {
            if (bArr.length != iA) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f27749b = bArr;
        }
        byte[] bArr2 = bVar.f27757d;
        if (bArr2 == null) {
            this.f27750c = new byte[iA];
        } else {
            if (bArr2.length != iA) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f27750c = bArr2;
        }
        byte[] bArr3 = bVar.f27758e;
        if (bArr3 == null) {
            this.f27751d = new byte[iA];
        } else {
            if (bArr3.length != iA) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f27751d = bArr3;
        }
        byte[] bArr4 = bVar.f27759f;
        if (bArr4 == null) {
            this.f27752e = new byte[iA];
        } else {
            if (bArr4.length != iA) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f27752e = bArr4;
        }
        T2 t10 = bVar.f27760g;
        if (t10 != null) {
            this.f27753f = t10;
            return;
        }
        int i10 = bVar.f27755b;
        if (i10 >= (1 << c2817t3.f28428b) - 2 || bArr3 == null || bArr == null) {
            this.f27753f = new T2(c2817t3, i10);
        } else {
            this.f27753f = new T2(c2817t3, bArr3, bArr, (C2728e3) new C2728e3.b().a(), bVar.f27755b);
        }
    }

    public final byte[] a() {
        int iA = this.f27748a.a();
        int i10 = iA + 4;
        int i11 = i10 + iA;
        int i12 = i11 + iA;
        byte[] bArr = new byte[iA + i12];
        T2 t10 = this.f27753f;
        AbstractC0635c.h(t10.f27992i, 0, bArr);
        C2852z2.l(bArr, 4, this.f27749b);
        C2852z2.l(bArr, i10, this.f27750c);
        C2852z2.l(bArr, i11, this.f27751d);
        C2852z2.l(bArr, i12, this.f27752e);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(t10);
            objectOutputStream.flush();
            return C2761k0.h(bArr, byteArrayOutputStream.toByteArray());
        } catch (IOException e10) {
            throw new RuntimeException("error serializing bds state: " + e10.getMessage());
        }
    }
}
