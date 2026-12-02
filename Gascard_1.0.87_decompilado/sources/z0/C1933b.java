package z0;

import B.AbstractC0025m0;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1933b extends InputStream implements DataInput {

    /* renamed from: H, reason: collision with root package name */
    public final DataInputStream f14150H;

    /* renamed from: L, reason: collision with root package name */
    public int f14151L;

    /* renamed from: M, reason: collision with root package name */
    public ByteOrder f14152M;

    /* renamed from: Q, reason: collision with root package name */
    public byte[] f14153Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f14154X;

    public C1933b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f14154X = bArr.length;
    }

    public final void a(int i6) {
        int i7 = 0;
        while (i7 < i6) {
            int i8 = i6 - i7;
            DataInputStream dataInputStream = this.f14150H;
            int skip = (int) dataInputStream.skip(i8);
            if (skip <= 0) {
                if (this.f14153Q == null) {
                    this.f14153Q = new byte[8192];
                }
                skip = dataInputStream.read(this.f14153Q, 0, Math.min(8192, i8));
                if (skip == -1) {
                    throw new EOFException(AbstractC0025m0.k("Reached EOF while skipping ", i6, " bytes."));
                }
            }
            i7 += skip;
        }
        this.f14151L += i7;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f14150H.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i6) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f14151L++;
        return this.f14150H.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f14151L++;
        return this.f14150H.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        this.f14151L++;
        int read = this.f14150H.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f14151L += 2;
        return this.f14150H.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i6, int i7) {
        this.f14151L += i7;
        this.f14150H.readFully(bArr, i6, i7);
    }

    @Override // java.io.DataInput
    public final int readInt() {
        this.f14151L += 4;
        DataInputStream dataInputStream = this.f14150H;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) >= 0) {
            ByteOrder byteOrder = this.f14152M;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            throw new IOException("Invalid byte order: " + this.f14152M);
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() {
        long j;
        long j6;
        this.f14151L += 8;
        DataInputStream dataInputStream = this.f14150H;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
            ByteOrder byteOrder = this.f14152M;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                j = (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8);
                j6 = read;
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                j = (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8);
                j6 = read8;
            } else {
                throw new IOException("Invalid byte order: " + this.f14152M);
            }
            return j + j6;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final short readShort() {
        this.f14151L += 2;
        DataInputStream dataInputStream = this.f14150H;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f14152M;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((read << 8) + read2);
            }
            throw new IOException("Invalid byte order: " + this.f14152M);
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f14151L += 2;
        return this.f14150H.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f14151L++;
        return this.f14150H.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        this.f14151L += 2;
        DataInputStream dataInputStream = this.f14150H;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f14152M;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (read2 << 8) + read;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (read << 8) + read2;
            }
            throw new IOException("Invalid byte order: " + this.f14152M);
        }
        throw new EOFException();
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i6) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public C1933b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        int read = this.f14150H.read(bArr, i6, i7);
        this.f14151L += read;
        return read;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        this.f14151L += bArr.length;
        this.f14150H.readFully(bArr);
    }

    public C1933b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f14150H = dataInputStream;
        dataInputStream.mark(0);
        this.f14151L = 0;
        this.f14152M = byteOrder;
        this.f14154X = inputStream instanceof C1933b ? ((C1933b) inputStream).f14154X : -1;
    }
}
