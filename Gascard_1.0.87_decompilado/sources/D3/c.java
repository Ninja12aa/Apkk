package D3;

import java.io.OutputStream;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends OutputStream {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f749H;

    /* renamed from: L, reason: collision with root package name */
    public long f750L;

    @Override // java.io.OutputStream
    public final void write(int i6) {
        switch (this.f749H) {
            case 0:
                this.f750L++;
                return;
            case 1:
                this.f750L++;
                return;
            default:
                this.f750L++;
                return;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.f749H) {
            case 0:
                this.f750L += bArr.length;
                return;
            case 1:
                this.f750L += bArr.length;
                return;
            default:
                this.f750L += bArr.length;
                return;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i6, int i7) {
        int i8;
        int length;
        int i9;
        int length2;
        int i10;
        switch (this.f749H) {
            case 0:
                if (i6 >= 0 && i6 <= bArr.length && i7 >= 0 && (i8 = i6 + i7) <= bArr.length && i8 >= 0) {
                    this.f750L += i7;
                    return;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                if (i6 >= 0 && i6 <= (length = bArr.length) && i7 >= 0 && (i9 = i6 + i7) <= length && i9 >= 0) {
                    this.f750L += i7;
                    return;
                }
                throw new IndexOutOfBoundsException();
            default:
                if (i6 >= 0 && i6 <= (length2 = bArr.length) && i7 >= 0 && (i10 = i6 + i7) <= length2 && i10 >= 0) {
                    this.f750L += i7;
                    return;
                }
                throw new IndexOutOfBoundsException();
        }
    }
}
