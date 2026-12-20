package HTTPClient;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes.dex */
class f0 extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    private t f95a;

    /* renamed from: b, reason: collision with root package name */
    private MessageDigest f96b;

    /* renamed from: c, reason: collision with root package name */
    private long f97c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f98d;

    public f0(InputStream inputStream, t tVar) {
        super(inputStream);
        this.f97c = 0L;
        this.f98d = false;
        this.f95a = tVar;
        try {
            this.f96b = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        } catch (NoSuchAlgorithmException e10) {
            throw new Error(e10.toString());
        }
    }

    private void a() {
        if (this.f98d) {
            return;
        }
        this.f98d = true;
        ((FilterInputStream) this).in.close();
        this.f95a.a(this.f96b.digest(), this.f97c);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        do {
        } while (skip(10000L) > 0);
        a();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        try {
            read = ((FilterInputStream) this).in.read();
            if (read != -1) {
                this.f96b.update((byte) read);
            } else {
                a();
            }
            this.f97c++;
        } catch (Throwable th) {
            throw th;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) {
        int i10 = (int) j10;
        int read = read(new byte[i10], 0, i10);
        if (read <= 0) {
            return 0L;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        int read;
        try {
            read = ((FilterInputStream) this).in.read(bArr, i10, i11);
            if (read > 0) {
                this.f96b.update(bArr, i10, read);
            } else {
                a();
            }
            this.f97c += read;
        } catch (Throwable th) {
            throw th;
        }
        return read;
    }
}
