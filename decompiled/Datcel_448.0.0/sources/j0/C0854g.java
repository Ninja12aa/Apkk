package j0;

import java.io.InputStream;

/* renamed from: j0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0854g extends C0849b {
    public C0854g(byte[] bArr) {
        super(bArr);
        this.f13302a.mark(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    }

    public final void b(long j9) {
        int i9 = this.f13303b;
        if (i9 > j9) {
            this.f13303b = 0;
            this.f13302a.reset();
        } else {
            j9 -= i9;
        }
        a((int) j9);
    }

    public C0854g(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f13302a.mark(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
