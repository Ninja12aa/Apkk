package Z4;

import android.media.MediaDataSource;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends MediaDataSource {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ byte[] f5352H;

    public d(byte[] bArr) {
        this.f5352H = bArr;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f5352H.length;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i6, int i7) {
        byte[] bArr2 = this.f5352H;
        if (j >= bArr2.length) {
            return -1;
        }
        if (i7 + j > bArr2.length) {
            i7 = (int) (bArr2.length - j);
        }
        System.arraycopy(bArr2, (int) j, bArr, i6, i7);
        return i7;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
