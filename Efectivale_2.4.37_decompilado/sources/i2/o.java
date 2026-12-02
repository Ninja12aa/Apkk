package i2;

import java.io.OutputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class o extends OutputStream {

    /* renamed from: b, reason: collision with root package name */
    private long f12000b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long b() {
        return this.f12000b;
    }

    @Override // java.io.OutputStream
    public final void write(int i6) {
        this.f12000b++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f12000b += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i6, int i7) {
        int length;
        int i8;
        if (i6 >= 0 && i6 <= (length = bArr.length) && i7 >= 0 && (i8 = i6 + i7) <= length && i8 >= 0) {
            this.f12000b += i7;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
