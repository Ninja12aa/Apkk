package i2;

import java.io.OutputStream;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class o extends OutputStream {

    /* renamed from: b, reason: collision with root package name */
    private long f11997b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long b() {
        return this.f11997b;
    }

    @Override // java.io.OutputStream
    public final void write(int i6) {
        this.f11997b++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f11997b += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i6, int i7) {
        int length;
        int i8;
        if (i6 >= 0 && i6 <= (length = bArr.length) && i7 >= 0 && (i8 = i6 + i7) <= length && i8 >= 0) {
            this.f11997b += i7;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
