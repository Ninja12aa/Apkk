package p107gc;

import net.jcip.annotations.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27886b;

    public O0(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new IllegalArgumentException("The cipher text must not be null");
        }
        this.f27885a = bArr;
        if (bArr2 == null) {
            throw new IllegalArgumentException("The authentication tag must not be null");
        }
        this.f27886b = bArr2;
    }
}
