package j0;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* renamed from: j0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0849b extends InputStream implements DataInput {

    /* renamed from: a, reason: collision with root package name */
    public final DataInputStream f13302a;

    /* renamed from: b, reason: collision with root package name */
    public int f13303b;

    /* renamed from: c, reason: collision with root package name */
    public ByteOrder f13304c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f13305d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13306e;

    public C0849b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f13306e = bArr.length;
    }

    public final void a(int i9) {
        int i10 = 0;
        while (i10 < i9) {
            DataInputStream dataInputStream = this.f13302a;
            int i11 = i9 - i10;
            int skip = (int) dataInputStream.skip(i11);
            if (skip <= 0) {
                if (this.f13305d == null) {
                    this.f13305d = new byte[8192];
                }
                skip = dataInputStream.read(this.f13305d, 0, Math.min(8192, i11));
                if (skip == -1) {
                    throw new EOFException(U4.e.g("Reached EOF while skipping ", i9, " bytes."));
                }
            }
            i10 += skip;
        }
        this.f13303b += i10;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f13302a.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i9) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f13303b++;
        return this.f13302a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f13303b++;
        return this.f13302a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        this.f13303b++;
        int read = this.f13302a.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f13303b += 2;
        return this.f13302a.readChar();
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
    public final void readFully(byte[] bArr, int i9, int i10) {
        this.f13303b += i10;
        this.f13302a.readFully(bArr, i9, i10);
    }

    @Override // java.io.DataInput
    public final int readInt() {
        this.f13303b += 4;
        DataInputStream dataInputStream = this.f13302a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f13304c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new IOException("Invalid byte order: " + this.f13304c);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() {
        long j9;
        long j10;
        this.f13303b += 8;
        DataInputStream dataInputStream = this.f13302a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f13304c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            j9 = (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8);
            j10 = read;
        } else {
            if (byteOrder != ByteOrder.BIG_ENDIAN) {
                throw new IOException("Invalid byte order: " + this.f13304c);
            }
            j9 = (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8);
            j10 = read8;
        }
        return j9 + j10;
    }

    @Override // java.io.DataInput
    public final short readShort() {
        this.f13303b += 2;
        DataInputStream dataInputStream = this.f13302a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f13304c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((read2 << 8) + read);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((read << 8) + read2);
        }
        throw new IOException("Invalid byte order: " + this.f13304c);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f13303b += 2;
        return this.f13302a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f13303b++;
        return this.f13302a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        this.f13303b += 2;
        DataInputStream dataInputStream = this.f13302a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f13304c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 8) + read2;
        }
        throw new IOException("Invalid byte order: " + this.f13304c);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i9) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public C0849b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) {
        int read = this.f13302a.read(bArr, i9, i10);
        this.f13303b += read;
        return read;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        this.f13303b += bArr.length;
        this.f13302a.readFully(bArr);
    }

    public C0849b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f13302a = dataInputStream;
        dataInputStream.mark(0);
        this.f13303b = 0;
        this.f13304c = byteOrder;
        this.f13306e = inputStream instanceof C0849b ? ((C0849b) inputStream).f13306e : -1;
    }
}
