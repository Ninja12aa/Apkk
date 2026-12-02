package o0;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class b implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final InputStream f13993b;

    /* renamed from: e, reason: collision with root package name */
    private final Charset f13994e;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f13995f;

    /* renamed from: g, reason: collision with root package name */
    private int f13996g;

    /* renamed from: h, reason: collision with root package name */
    private int f13997h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends ByteArrayOutputStream {
        a(int i6) {
            super(i6);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i6 = ((ByteArrayOutputStream) this).count;
            if (i6 > 0 && ((ByteArrayOutputStream) this).buf[i6 - 1] == 13) {
                i6--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i6, b.this.f13994e.name());
            } catch (UnsupportedEncodingException e6) {
                throw new AssertionError(e6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void c() {
        InputStream inputStream = this.f13993b;
        byte[] bArr = this.f13995f;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f13996g = 0;
            this.f13997h = read;
            return;
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f13993b) {
            try {
                if (this.f13995f != null) {
                    this.f13995f = null;
                    this.f13993b.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        if (this.f13997h == -1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String m() {
        int i6;
        byte[] bArr;
        int i7;
        synchronized (this.f13993b) {
            try {
                if (this.f13995f != null) {
                    if (this.f13996g >= this.f13997h) {
                        c();
                    }
                    for (int i8 = this.f13996g; i8 != this.f13997h; i8++) {
                        byte[] bArr2 = this.f13995f;
                        if (bArr2[i8] == 10) {
                            int i9 = this.f13996g;
                            if (i8 != i9) {
                                i7 = i8 - 1;
                                if (bArr2[i7] == 13) {
                                    String str = new String(bArr2, i9, i7 - i9, this.f13994e.name());
                                    this.f13996g = i8 + 1;
                                    return str;
                                }
                            }
                            i7 = i8;
                            String str2 = new String(bArr2, i9, i7 - i9, this.f13994e.name());
                            this.f13996g = i8 + 1;
                            return str2;
                        }
                    }
                    a aVar = new a((this.f13997h - this.f13996g) + 80);
                    loop1: while (true) {
                        byte[] bArr3 = this.f13995f;
                        int i10 = this.f13996g;
                        aVar.write(bArr3, i10, this.f13997h - i10);
                        this.f13997h = -1;
                        c();
                        i6 = this.f13996g;
                        while (i6 != this.f13997h) {
                            bArr = this.f13995f;
                            if (bArr[i6] == 10) {
                                break loop1;
                            }
                            i6++;
                        }
                    }
                    int i11 = this.f13996g;
                    if (i6 != i11) {
                        aVar.write(bArr, i11, i6 - i11);
                    }
                    this.f13996g = i6 + 1;
                    return aVar.toString();
                }
                throw new IOException("LineReader is closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    b(InputStream inputStream, int i6, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i6 >= 0) {
            if (charset.equals(c.f13999a)) {
                this.f13993b = inputStream;
                this.f13994e = charset;
                this.f13995f = new byte[i6];
                return;
            }
            throw new IllegalArgumentException("Unsupported encoding");
        }
        throw new IllegalArgumentException("capacity <= 0");
    }
}
