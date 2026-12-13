package u3;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class p extends o {

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f16562b;

    public p(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f16562b = bArr;
    }

    @Override // u3.o
    public final byte[] d() {
        return this.f16562b;
    }
}
