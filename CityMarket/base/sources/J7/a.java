package J7;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: compiled from: LengthCountingOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3818a = 0;

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f3818a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f3818a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > bArr.length || i11 < 0 || (i12 = i10 + i11) > bArr.length || i12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f3818a += (long) i11;
    }
}
