package org.apache.tika.io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.tika.exception.TikaException;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public class EndianUtils {
    private static final int LONG_SIZE = 8;

    public static class BufferUnderrunException extends TikaException {
        private static final long serialVersionUID = 8358288231138076276L;

        public BufferUnderrunException() {
            super("Insufficient data left in stream for required read");
        }
    }

    public static int getIntBE(byte[] bArr) {
        return getIntBE(bArr, 0);
    }

    public static int getIntLE(byte[] bArr) {
        return getIntLE(bArr, 0);
    }

    public static long getLongLE(byte[] bArr, int i9) {
        long j9 = 0;
        for (int i10 = i9 + 7; i10 >= i9; i10--) {
            j9 = (j9 << 8) | (bArr[i10] & ForkServer.ERROR);
        }
        return j9;
    }

    public static short getShortBE(byte[] bArr) {
        return getShortBE(bArr, 0);
    }

    public static short getShortLE(byte[] bArr) {
        return getShortLE(bArr, 0);
    }

    public static short getUByte(byte[] bArr, int i9) {
        return (short) (bArr[i9] & ForkServer.ERROR);
    }

    public static long getUIntBE(byte[] bArr) {
        return getUIntBE(bArr, 0);
    }

    public static long getUIntLE(byte[] bArr) {
        return getUIntLE(bArr, 0);
    }

    public static int getUShortBE(byte[] bArr) {
        return getUShortBE(bArr, 0);
    }

    public static int getUShortLE(byte[] bArr) {
        return getUShortLE(bArr, 0);
    }

    public static int readIntBE(InputStream inputStream) {
        int read = inputStream.read();
        int read2 = inputStream.read();
        int read3 = inputStream.read();
        int read4 = inputStream.read();
        if ((read | read2 | read3 | read4) >= 0) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new BufferUnderrunException();
    }

    public static int readIntLE(InputStream inputStream) {
        int read = inputStream.read();
        int read2 = inputStream.read();
        int read3 = inputStream.read();
        int read4 = inputStream.read();
        if ((read | read2 | read3 | read4) >= 0) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        throw new BufferUnderrunException();
    }

    public static int readIntME(InputStream inputStream) {
        int read = inputStream.read();
        int read2 = inputStream.read();
        int read3 = inputStream.read();
        int read4 = inputStream.read();
        if ((read | read2 | read3 | read4) >= 0) {
            return (read2 << 24) + (read << 16) + (read4 << 8) + read3;
        }
        throw new BufferUnderrunException();
    }

    public static long readLongBE(InputStream inputStream) {
        int read = inputStream.read();
        int read2 = inputStream.read();
        int read3 = inputStream.read();
        int read4 = inputStream.read();
        int read5 = inputStream.read();
        int read6 = inputStream.read();
        int read7 = inputStream.read();
        int read8 = inputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
            return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
        }
        throw new BufferUnderrunException();
    }

    public static long readLongLE(InputStream inputStream) {
        int read = inputStream.read();
        int read2 = inputStream.read();
        int read3 = inputStream.read();
        int read4 = inputStream.read();
        int read5 = inputStream.read();
        int read6 = inputStream.read();
        int read7 = inputStream.read();
        int read8 = inputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
            return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        throw new BufferUnderrunException();
    }

    public static short readShortBE(InputStream inputStream) {
        return (short) readUShortBE(inputStream);
    }

    public static short readShortLE(InputStream inputStream) {
        return (short) readUShortLE(inputStream);
    }

    public static long readUE7(InputStream inputStream) {
        int read;
        long j9 = 0;
        int i9 = 0;
        while (true) {
            read = inputStream.read();
            if (read < 0) {
                break;
            }
            int i10 = i9 + 1;
            if (i9 >= 6) {
                break;
            }
            long j10 = j9 << 7;
            if ((read & 128) != 128) {
                j9 = j10 + read;
                break;
            }
            j9 = j10 + (read & 127);
            i9 = i10;
        }
        if (read >= 0) {
            return j9;
        }
        throw new IOException("Buffer underun; expected one more byte");
    }

    public static long readUIntBE(InputStream inputStream) {
        int read = inputStream.read();
        int read2 = inputStream.read();
        int read3 = inputStream.read();
        if ((read | read2 | read3 | inputStream.read()) >= 0) {
            return ((read << 24) + (read2 << 16) + (read3 << 8) + r4) & 4294967295L;
        }
        throw new BufferUnderrunException();
    }

    public static long readUIntLE(InputStream inputStream) {
        int read = inputStream.read();
        int read2 = inputStream.read();
        int read3 = inputStream.read();
        if ((read | read2 | read3 | inputStream.read()) >= 0) {
            return ((r4 << 24) + (read3 << 16) + (read2 << 8) + read) & 4294967295L;
        }
        throw new BufferUnderrunException();
    }

    public static int readUShortBE(InputStream inputStream) {
        int read = inputStream.read();
        int read2 = inputStream.read();
        if ((read | read2) >= 0) {
            return (read << 8) + read2;
        }
        throw new BufferUnderrunException();
    }

    public static int readUShortLE(InputStream inputStream) {
        int read = inputStream.read();
        int read2 = inputStream.read();
        if ((read | read2) >= 0) {
            return (read2 << 8) + read;
        }
        throw new BufferUnderrunException();
    }

    public static int ubyteToInt(byte b9) {
        return b9 & ForkServer.ERROR;
    }

    public static int getIntBE(byte[] bArr, int i9) {
        int i10 = bArr[i9] & ForkServer.ERROR;
        int i11 = bArr[i9 + 1] & ForkServer.ERROR;
        int i12 = bArr[i9 + 2] & ForkServer.ERROR;
        return (i10 << 24) + (i11 << 16) + (i12 << 8) + (bArr[i9 + 3] & ForkServer.ERROR);
    }

    public static int getIntLE(byte[] bArr, int i9) {
        int i10 = bArr[i9] & ForkServer.ERROR;
        int i11 = bArr[i9 + 1] & ForkServer.ERROR;
        return ((bArr[i9 + 3] & ForkServer.ERROR) << 24) + ((bArr[i9 + 2] & ForkServer.ERROR) << 16) + (i11 << 8) + i10;
    }

    public static short getShortBE(byte[] bArr, int i9) {
        return (short) getUShortBE(bArr, i9);
    }

    public static short getShortLE(byte[] bArr, int i9) {
        return (short) getUShortLE(bArr, i9);
    }

    public static long getUIntBE(byte[] bArr, int i9) {
        return getIntBE(bArr, i9) & 4294967295L;
    }

    public static long getUIntLE(byte[] bArr, int i9) {
        return getIntLE(bArr, i9) & 4294967295L;
    }

    public static int getUShortBE(byte[] bArr, int i9) {
        int i10 = bArr[i9] & ForkServer.ERROR;
        return (i10 << 8) + (bArr[i9 + 1] & ForkServer.ERROR);
    }

    public static int getUShortLE(byte[] bArr, int i9) {
        return ((bArr[i9 + 1] & ForkServer.ERROR) << 8) + (bArr[i9] & ForkServer.ERROR);
    }
}
