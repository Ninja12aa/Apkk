package h8;

import S0.f0;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public abstract class c extends FilterInputStream {
    private final g8.c afterRead;
    private boolean closed;
    private final g8.a exceptionHandler;

    public c(InputStream inputStream) {
        super(inputStream);
        this.exceptionHandler = new f0(25);
        this.afterRead = g8.c.f12306n;
    }

    public void afterRead(int i9) {
        this.afterRead.getClass();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        if (((FilterInputStream) this).in == null || isClosed()) {
            return 0;
        }
        try {
            return ((FilterInputStream) this).in.available();
        } catch (IOException e9) {
            handleIOException(e9);
            return 0;
        }
    }

    public void checkOpen() {
        if (isClosed()) {
            throw new IOException("Closed");
        }
    }

    public void handleIOException(IOException iOException) {
        this.exceptionHandler.accept(iOException);
    }

    public boolean isClosed() {
        return this.closed;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i9) {
        if (((FilterInputStream) this).in != null) {
            ((FilterInputStream) this).in.mark(i9);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in != null && ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i9 = 1;
        try {
            beforeRead(1);
            int read = ((FilterInputStream) this).in.read();
            if (read == -1) {
                i9 = -1;
            }
            afterRead(i9);
            return read;
        } catch (IOException e9) {
            handleIOException(e9);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e9) {
            handleIOException(e9);
        }
    }

    public c setReference(InputStream inputStream) {
        ((FilterInputStream) this).in = inputStream;
        return this;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j9) {
        try {
            return ((FilterInputStream) this).in.skip(j9);
        } catch (IOException e9) {
            handleIOException(e9);
            return 0L;
        }
    }

    public InputStream unwrap() {
        return ((FilterInputStream) this).in;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        try {
            byte[] bArr2 = d8.d.f11483a;
            beforeRead(bArr == null ? 0 : bArr.length);
            int read = ((FilterInputStream) this).in.read(bArr);
            afterRead(read);
            return read;
        } catch (IOException e9) {
            handleIOException(e9);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) {
        try {
            beforeRead(i10);
            int read = ((FilterInputStream) this).in.read(bArr, i9, i10);
            afterRead(read);
            return read;
        } catch (IOException e9) {
            handleIOException(e9);
            return -1;
        }
    }

    public void beforeRead(int i9) {
    }
}
