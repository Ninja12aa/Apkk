package z0;

import java.io.InputStream;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1937f extends C1933b {
    public C1937f(byte[] bArr) {
        super(bArr);
        this.f14150H.mark(Integer.MAX_VALUE);
    }

    public final void b(long j) {
        int i6 = this.f14151L;
        if (i6 > j) {
            this.f14151L = 0;
            this.f14150H.reset();
        } else {
            j -= i6;
        }
        a((int) j);
    }

    public C1937f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f14150H.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
