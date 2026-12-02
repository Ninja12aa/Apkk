package z0;

import android.media.MediaDataSource;
import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1932a extends MediaDataSource {

    /* renamed from: H, reason: collision with root package name */
    public long f14148H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1937f f14149L;

    public C1932a(C1937f c1937f) {
        this.f14149L = c1937f;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j6 = this.f14148H;
            C1937f c1937f = this.f14149L;
            if (j6 != j) {
                if (j6 >= 0 && j >= j6 + c1937f.f14150H.available()) {
                    return -1;
                }
                c1937f.b(j);
                this.f14148H = j;
            }
            if (i7 > c1937f.f14150H.available()) {
                i7 = c1937f.f14150H.available();
            }
            int read = c1937f.read(bArr, i6, i7);
            if (read >= 0) {
                this.f14148H += read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f14148H = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
