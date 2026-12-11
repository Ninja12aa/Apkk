package m4;

import java.io.FileInputStream;
import java.io.FilterInputStream;

/* loaded from: classes.dex */
public final class q extends FilterInputStream {

    /* renamed from: S, reason: collision with root package name */
    public long f10994S;

    public q(FileInputStream fileInputStream) {
        super(fileInputStream);
        this.f10994S = 0L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = super.read();
        if (read != -1) {
            long j = this.f10994S + 1;
            this.f10994S = j;
            if (j > Long.MAX_VALUE) {
                throw new SecurityException("too many bytes from stream. Limit is 9223372036854775807");
            }
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        int read = super.read(bArr, i5, i6);
        if (read > 0) {
            long j = this.f10994S + read;
            this.f10994S = j;
            if (j > Long.MAX_VALUE) {
                throw new SecurityException("too many bytes from stream. Limit is 9223372036854775807");
            }
        }
        return read;
    }
}
