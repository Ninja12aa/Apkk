package S6;

import android.media.MediaDataSource;

/* loaded from: classes.dex */
public final class c extends MediaDataSource {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f6294a;

    public c(byte[] bArr) {
        this.f6294a = bArr;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f6294a.length;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j9, byte[] bArr, int i9, int i10) {
        byte[] bArr2 = this.f6294a;
        if (j9 >= bArr2.length) {
            return -1;
        }
        if (i10 + j9 > bArr2.length) {
            i10 = (int) (bArr2.length - j9);
        }
        System.arraycopy(bArr2, (int) j9, bArr, i9, i10);
        return i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
