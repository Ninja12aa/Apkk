package K0;

import android.media.MediaDataSource;
import java.io.IOException;

/* loaded from: classes.dex */
public final class a extends MediaDataSource {

    /* renamed from: S, reason: collision with root package name */
    public long f2181S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ f f2182T;

    public a(f fVar) {
        this.f2182T = fVar;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j6 = this.f2181S;
            f fVar = this.f2182T;
            if (j6 != j) {
                if (j6 >= 0 && j >= j6 + fVar.f2183S.available()) {
                    return -1;
                }
                fVar.c(j);
                this.f2181S = j;
            }
            if (i6 > fVar.f2183S.available()) {
                i6 = fVar.f2183S.available();
            }
            int read = fVar.read(bArr, i5, i6);
            if (read >= 0) {
                this.f2181S += read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f2181S = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
