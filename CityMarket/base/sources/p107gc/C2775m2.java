package p107gc;

import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: renamed from: gc.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2775m2 extends IvParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28338b;

    public C2775m2(byte[] bArr, int i10) {
        this(bArr, i10, null);
    }

    public C2775m2(byte[] bArr, int i10, byte[] bArr2) {
        super(bArr);
        this.f28338b = i10;
        this.f28337a = C2761k0.d(bArr2);
    }
}
