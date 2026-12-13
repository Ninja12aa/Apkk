package h8;

import java.io.InputStream;
import java.util.Objects;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* loaded from: classes.dex */
public final class h extends InputStream {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f12407e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f12408a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12409b;

    /* renamed from: c, reason: collision with root package name */
    public int f12410c;

    /* renamed from: d, reason: collision with root package name */
    public int f12411d;

    public h(byte[] bArr) {
        int length = bArr.length;
        this.f12408a = bArr;
        this.f12409b = length;
        this.f12410c = 0;
        this.f12411d = 0;
    }

    public static void a(int i9, String str) {
        if (i9 < 0) {
            throw new IllegalArgumentException(str.concat(" cannot be negative"));
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        int i9 = this.f12410c;
        int i10 = this.f12409b;
        if (i9 < i10) {
            return i10 - i9;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final void mark(int i9) {
        this.f12411d = this.f12410c;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        int i9 = this.f12410c;
        if (i9 >= this.f12409b) {
            return -1;
        }
        this.f12410c = i9 + 1;
        return this.f12408a[i9] & ForkServer.ERROR;
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.f12410c = this.f12411d;
    }

    @Override // java.io.InputStream
    public final long skip(long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException("Skipping backward is not supported");
        }
        int i9 = this.f12410c;
        long j10 = this.f12409b - i9;
        if (j9 < j10) {
            j10 = j9;
        }
        this.f12410c = Math.addExact(i9, Math.toIntExact(j9));
        return j10;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        Objects.requireNonNull(bArr, "dest");
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) {
        Objects.requireNonNull(bArr, "dest");
        if (i9 >= 0 && i10 >= 0 && i9 + i10 <= bArr.length) {
            int i11 = this.f12410c;
            int i12 = this.f12409b;
            if (i11 >= i12) {
                return -1;
            }
            int i13 = i12 - i11;
            if (i10 >= i13) {
                i10 = i13;
            }
            if (i10 <= 0) {
                return 0;
            }
            System.arraycopy(this.f12408a, i11, bArr, i9, i10);
            this.f12410c += i10;
            return i10;
        }
        throw new IndexOutOfBoundsException();
    }

    public h(byte[] bArr, int i9) {
        a(0, MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR);
        a(i9, "length");
        Objects.requireNonNull(bArr, "data");
        this.f12408a = bArr;
        a(0, "defaultValue");
        this.f12409b = Math.min(Math.min(0, bArr.length > 0 ? bArr.length : 0) + i9, bArr.length);
        a(0, "defaultValue");
        this.f12410c = Math.min(0, bArr.length > 0 ? bArr.length : 0);
        a(0, "defaultValue");
        this.f12411d = Math.min(0, bArr.length > 0 ? bArr.length : 0);
    }
}
