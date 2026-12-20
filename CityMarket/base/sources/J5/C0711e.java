package J5;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: renamed from: J5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0711e extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3541a = 0;

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f3541a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f3541a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i10, int i11) {
        int length;
        int i12;
        if (i10 < 0 || i10 > (length = bArr.length) || i11 < 0 || (i12 = i10 + i11) > length || i12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f3541a += (long) i11;
    }
}
