package K0;

import java.io.InputStream;

/* loaded from: classes.dex */
public final class f extends b {
    public f(byte[] bArr) {
        super(bArr);
        this.f2183S.mark(Integer.MAX_VALUE);
    }

    public final void c(long j) {
        int i5 = this.f2184T;
        if (i5 > j) {
            this.f2184T = 0;
            this.f2183S.reset();
        } else {
            j -= i5;
        }
        a((int) j);
    }

    public f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f2183S.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
