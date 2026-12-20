package p107gc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class L2 extends H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2846y2 f27845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f27848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f27849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f27850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2704a3 f27851g;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2846y2 f27852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f27853b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f27854c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f27855d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f27856e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte[] f27857f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C2704a3 f27858g = null;

        public b(C2846y2 c2846y2) {
            this.f27852a = c2846y2;
        }
    }

    private L2(b bVar) {
        super(true);
        C2846y2 c2846y2 = bVar.f27852a;
        this.f27845a = c2846y2;
        if (c2846y2 == null) {
            throw new NullPointerException("params == null");
        }
        int iA = c2846y2.f28518a.a();
        long j10 = bVar.f27853b;
        this.f27846b = j10;
        byte[] bArr = bVar.f27854c;
        if (bArr == null) {
            this.f27847c = new byte[iA];
        } else {
            if (bArr.length != iA) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f27847c = bArr;
        }
        byte[] bArr2 = bVar.f27855d;
        if (bArr2 == null) {
            this.f27848d = new byte[iA];
        } else {
            if (bArr2.length != iA) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f27848d = bArr2;
        }
        byte[] bArr3 = bVar.f27856e;
        if (bArr3 == null) {
            this.f27849e = new byte[iA];
        } else {
            if (bArr3.length != iA) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f27849e = bArr3;
        }
        byte[] bArr4 = bVar.f27857f;
        if (bArr4 == null) {
            this.f27850f = new byte[iA];
        } else {
            if (bArr4.length != iA) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f27850f = bArr4;
        }
        C2704a3 c2704a3 = bVar.f27858g;
        if (c2704a3 == null) {
            if (!C2852z2.m(c2846y2.f28519b, j10) || bArr3 == null || bArr == null) {
                this.f27851g = new C2704a3();
                return;
            }
            c2704a3 = new C2704a3(c2846y2, bVar.f27853b, bArr3, bArr);
        }
        this.f27851g = c2704a3;
    }

    public final byte[] a() {
        C2846y2 c2846y2 = this.f27845a;
        int iA = c2846y2.f28518a.a();
        int i10 = (c2846y2.f28519b + 7) / 8;
        int i11 = i10 + iA;
        int i12 = i11 + iA;
        int i13 = i12 + iA;
        byte[] bArr = new byte[iA + i13];
        C2852z2.l(bArr, 0, C2852z2.u(i10, this.f27846b));
        C2852z2.l(bArr, i10, this.f27847c);
        C2852z2.l(bArr, i11, this.f27848d);
        C2852z2.l(bArr, i12, this.f27849e);
        C2852z2.l(bArr, i13, this.f27850f);
        try {
            C2704a3 c2704a3 = this.f27851g;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(c2704a3);
            objectOutputStream.flush();
            return C2761k0.h(bArr, byteArrayOutputStream.toByteArray());
        } catch (IOException e10) {
            e10.printStackTrace();
            throw new RuntimeException("error serializing bds state");
        }
    }
}
