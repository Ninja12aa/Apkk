package K0;

import android.util.Log;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public class b extends InputStream implements DataInput {

    /* renamed from: S, reason: collision with root package name */
    public final DataInputStream f2183S;

    /* renamed from: T, reason: collision with root package name */
    public int f2184T;

    /* renamed from: U, reason: collision with root package name */
    public ByteOrder f2185U;

    /* renamed from: V, reason: collision with root package name */
    public byte[] f2186V;

    /* renamed from: W, reason: collision with root package name */
    public final int f2187W;

    public b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f2187W = bArr.length;
    }

    public final void a(int i5) {
        int i6 = 0;
        while (i6 < i5) {
            DataInputStream dataInputStream = this.f2183S;
            int i7 = i5 - i6;
            int skip = (int) dataInputStream.skip(i7);
            if (skip <= 0) {
                if (this.f2186V == null) {
                    this.f2186V = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
                }
                skip = dataInputStream.read(this.f2186V, 0, Math.min(UserMetadata.MAX_INTERNAL_KEY_SIZE, i7));
                if (skip == -1) {
                    throw new EOFException(AbstractC1781v.c(i5, "Reached EOF while skipping ", " bytes."));
                }
            }
            i6 += skip;
        }
        this.f2184T += i6;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f2183S.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i5) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f2184T++;
        return this.f2183S.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f2184T++;
        return this.f2183S.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        this.f2184T++;
        int read = this.f2183S.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f2184T += 2;
        return this.f2183S.readChar();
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
    public final void readFully(byte[] bArr, int i5, int i6) {
        this.f2184T += i6;
        this.f2183S.readFully(bArr, i5, i6);
    }

    @Override // java.io.DataInput
    public final int readInt() {
        this.f2184T += 4;
        DataInputStream dataInputStream = this.f2183S;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2185U;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new IOException("Invalid byte order: " + this.f2185U);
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
        this.f2184T += 8;
        DataInputStream dataInputStream = this.f2183S;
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
        ByteOrder byteOrder = this.f2185U;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            j = (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8);
            j6 = read;
        } else {
            if (byteOrder != ByteOrder.BIG_ENDIAN) {
                throw new IOException("Invalid byte order: " + this.f2185U);
            }
            j = (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8);
            j6 = read8;
        }
        return j + j6;
    }

    @Override // java.io.DataInput
    public final short readShort() {
        this.f2184T += 2;
        DataInputStream dataInputStream = this.f2183S;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2185U;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((read2 << 8) + read);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((read << 8) + read2);
        }
        throw new IOException("Invalid byte order: " + this.f2185U);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f2184T += 2;
        return this.f2183S.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f2184T++;
        return this.f2183S.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        this.f2184T += 2;
        DataInputStream dataInputStream = this.f2183S;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2185U;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 8) + read2;
        }
        throw new IOException("Invalid byte order: " + this.f2185U);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i5) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        int read = this.f2183S.read(bArr, i5, i6);
        this.f2184T += read;
        return read;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        this.f2184T += bArr.length;
        this.f2183S.readFully(bArr);
    }

    public b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f2183S = dataInputStream;
        dataInputStream.mark(0);
        this.f2184T = 0;
        this.f2185U = byteOrder;
        this.f2187W = inputStream instanceof b ? ((b) inputStream).f2187W : -1;
    }
}
