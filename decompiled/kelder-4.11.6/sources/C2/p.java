package C2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class p extends o {

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f841e;

    public p(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f841e = bArr;
    }

    @Override // C2.o
    public final byte[] M() {
        return this.f841e;
    }
}
