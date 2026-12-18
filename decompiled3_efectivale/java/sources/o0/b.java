package o0;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class b implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final InputStream f13990b;

    /* renamed from: e, reason: collision with root package name */
    private final Charset f13991e;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f13992f;

    /* renamed from: g, reason: collision with root package name */
    private int f13993g;

    /* renamed from: h, reason: collision with root package name */
    private int f13994h;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
                return new String(((ByteArrayOutputStream) this).buf, 0, i6, b.this.f13991e.name());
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
        InputStream inputStream = this.f13990b;
        byte[] bArr = this.f13992f;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f13993g = 0;
            this.f13994h = read;
            return;
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f13990b) {
            try {
                if (this.f13992f != null) {
                    this.f13992f = null;
                    this.f13990b.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        if (this.f13994h == -1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String m() {
        int i6;
        byte[] bArr;
        int i7;
        synchronized (this.f13990b) {
            try {
                if (this.f13992f != null) {
                    if (this.f13993g >= this.f13994h) {
                        c();
                    }
                    for (int i8 = this.f13993g; i8 != this.f13994h; i8++) {
                        byte[] bArr2 = this.f13992f;
                        if (bArr2[i8] == 10) {
                            int i9 = this.f13993g;
                            if (i8 != i9) {
                                i7 = i8 - 1;
                                if (bArr2[i7] == 13) {
                                    String str = new String(bArr2, i9, i7 - i9, this.f13991e.name());
                                    this.f13993g = i8 + 1;
                                    return str;
                                }
                            }
                            i7 = i8;
                            String str2 = new String(bArr2, i9, i7 - i9, this.f13991e.name());
                            this.f13993g = i8 + 1;
                            return str2;
                        }
                    }
                    a aVar = new a((this.f13994h - this.f13993g) + 80);
                    loop1: while (true) {
                        byte[] bArr3 = this.f13992f;
                        int i10 = this.f13993g;
                        aVar.write(bArr3, i10, this.f13994h - i10);
                        this.f13994h = -1;
                        c();
                        i6 = this.f13993g;
                        while (i6 != this.f13994h) {
                            bArr = this.f13992f;
                            if (bArr[i6] == 10) {
                                break loop1;
                            }
                            i6++;
                        }
                    }
                    int i11 = this.f13993g;
                    if (i6 != i11) {
                        aVar.write(bArr, i11, i6 - i11);
                    }
                    this.f13993g = i6 + 1;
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
            if (charset.equals(c.f13996a)) {
                this.f13990b = inputStream;
                this.f13991e = charset;
                this.f13992f = new byte[i6];
                return;
            }
            throw new IllegalArgumentException("Unsupported encoding");
        }
        throw new IllegalArgumentException("capacity <= 0");
    }
}
