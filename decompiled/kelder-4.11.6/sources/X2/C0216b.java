package X2;

import java.io.OutputStream;

/* renamed from: X2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0216b extends OutputStream {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3779S;

    /* renamed from: T, reason: collision with root package name */
    public long f3780T;

    @Override // java.io.OutputStream
    public final void write(int i5) {
        switch (this.f3779S) {
            case 0:
                this.f3780T++;
                break;
            default:
                this.f3780T++;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.f3779S) {
            case 0:
                this.f3780T += bArr.length;
                break;
            default:
                this.f3780T += bArr.length;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) {
        int length;
        int i7;
        int length2;
        int i8;
        switch (this.f3779S) {
            case 0:
                if (i5 >= 0 && i5 <= (length = bArr.length) && i6 >= 0 && (i7 = i5 + i6) <= length && i7 >= 0) {
                    this.f3780T += i6;
                    return;
                }
                throw new IndexOutOfBoundsException();
            default:
                if (i5 >= 0 && i5 <= (length2 = bArr.length) && i6 >= 0 && (i8 = i5 + i6) <= length2 && i8 >= 0) {
                    this.f3780T += i6;
                    return;
                }
                throw new IndexOutOfBoundsException();
        }
    }
}
