package j0;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: j0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0848a extends MediaDataSource {

    /* renamed from: a, reason: collision with root package name */
    public long f13300a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0854g f13301b;

    public C0848a(C0854g c0854g) {
        this.f13301b = c0854g;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j9, byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (j9 < 0) {
            return -1;
        }
        try {
            long j10 = this.f13300a;
            C0854g c0854g = this.f13301b;
            if (j10 != j9) {
                if (j10 >= 0 && j9 >= j10 + c0854g.f13302a.available()) {
                    return -1;
                }
                c0854g.b(j9);
                this.f13300a = j9;
            }
            if (i10 > c0854g.f13302a.available()) {
                i10 = c0854g.f13302a.available();
            }
            int read = c0854g.read(bArr, i9, i10);
            if (read >= 0) {
                this.f13300a += read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f13300a = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
