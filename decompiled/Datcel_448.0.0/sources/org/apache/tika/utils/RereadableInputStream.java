package org.apache.tika.utils;

import h8.g;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;

/* loaded from: classes.dex */
public class RereadableInputStream extends InputStream {
    private static final int DEFAULT_MAX_BYTES_IN_MEMORY = 536870912;
    private int bufferHighWaterMark;
    private int bufferPointer;
    private byte[] byteBuffer;
    private final boolean closeOriginalStreamOnClose;
    private boolean closed;
    private InputStream inputStream;
    private final int maxBytesInMemory;
    private final InputStream originalInputStream;
    private boolean readingFromBuffer;
    private File storeFile;
    private OutputStream storeOutputStream;

    public RereadableInputStream(InputStream inputStream) {
        this(inputStream, DEFAULT_MAX_BYTES_IN_MEMORY, true);
    }

    private void closeStream() {
        InputStream inputStream = this.originalInputStream;
        InputStream inputStream2 = this.inputStream;
        if (inputStream != inputStream2) {
            inputStream2.close();
        }
        if (this.closeOriginalStreamOnClose) {
            this.originalInputStream.close();
        }
    }

    private void saveByte(int i9) {
        Path createTempFile;
        File file;
        byte[] bArr = this.byteBuffer;
        if (bArr == null) {
            this.storeOutputStream.write(i9);
            return;
        }
        int i10 = this.bufferPointer;
        if (i10 != this.maxBytesInMemory) {
            this.bufferPointer = i10 + 1;
            bArr[i10] = (byte) i9;
            return;
        }
        createTempFile = Files.createTempFile("TIKA_streamstore_", ".tmp", new FileAttribute[0]);
        file = createTempFile.toFile();
        this.storeFile = file;
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.storeFile));
        this.storeOutputStream = bufferedOutputStream;
        bufferedOutputStream.write(this.byteBuffer, 0, this.bufferPointer);
        this.storeOutputStream.write(i9);
        this.byteBuffer = null;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        closeStream();
        OutputStream outputStream = this.storeOutputStream;
        if (outputStream != null) {
            outputStream.close();
            this.storeOutputStream = null;
        }
        super.close();
        File file = this.storeFile;
        if (file != null) {
            file.delete();
        }
        this.closed = true;
    }

    @Override // java.io.InputStream
    public int read() {
        InputStream inputStream;
        if (this.closed) {
            throw new IOException("Stream is already closed");
        }
        int read = this.inputStream.read();
        if (read == -1 && (inputStream = this.inputStream) != this.originalInputStream) {
            if (this.readingFromBuffer) {
                this.readingFromBuffer = false;
                inputStream.close();
            } else {
                inputStream.close();
                this.storeOutputStream = new BufferedOutputStream(new FileOutputStream(this.storeFile, true));
            }
            InputStream inputStream2 = this.originalInputStream;
            this.inputStream = inputStream2;
            read = inputStream2.read();
        }
        if (read != -1 && this.inputStream == this.originalInputStream) {
            saveByte(read);
        }
        return read;
    }

    public void rewind() {
        if (this.closed) {
            throw new IOException("Stream is already closed");
        }
        OutputStream outputStream = this.storeOutputStream;
        if (outputStream != null) {
            outputStream.close();
            this.storeOutputStream = null;
        }
        InputStream inputStream = this.inputStream;
        if (inputStream != this.originalInputStream) {
            inputStream.close();
        }
        int max = Math.max(this.bufferPointer, this.bufferHighWaterMark);
        this.bufferHighWaterMark = max;
        this.bufferPointer = max;
        if (max <= 0) {
            this.inputStream = this.originalInputStream;
            return;
        }
        if (this.byteBuffer == null) {
            this.inputStream = new BufferedInputStream(new FileInputStream(this.storeFile));
            return;
        }
        this.readingFromBuffer = true;
        g gVar = new g();
        gVar.I(this.byteBuffer);
        int i9 = this.bufferHighWaterMark;
        if (i9 < 0) {
            throw new IllegalArgumentException("length cannot be negative");
        }
        gVar.f12406c = i9;
        this.inputStream = gVar.H();
    }

    public RereadableInputStream(InputStream inputStream, boolean z8) {
        this(inputStream, DEFAULT_MAX_BYTES_IN_MEMORY, z8);
    }

    public RereadableInputStream(InputStream inputStream, int i9) {
        this(inputStream, i9, true);
    }

    public RereadableInputStream(InputStream inputStream, int i9, boolean z8) {
        this.inputStream = inputStream;
        this.originalInputStream = inputStream;
        this.maxBytesInMemory = i9;
        this.byteBuffer = new byte[i9];
        this.closeOriginalStreamOnClose = z8;
    }
}
