package com.drew.lang;

import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.drew.metadata.StringValue;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.UByte;

/* loaded from: classes.dex */
public abstract class SequentialReader {
    private boolean _isMotorolaByteOrder = true;

    public abstract int available();

    public abstract byte getByte() throws IOException;

    public abstract void getBytes(byte[] bArr, int i, int i2) throws IOException;

    public abstract byte[] getBytes(int i) throws IOException;

    public abstract long getPosition() throws IOException;

    public abstract void skip(long j) throws IOException;

    public abstract boolean trySkip(long j) throws IOException;

    public void setMotorolaByteOrder(boolean z) {
        this._isMotorolaByteOrder = z;
    }

    public boolean isMotorolaByteOrder() {
        return this._isMotorolaByteOrder;
    }

    public short getUInt8() throws IOException {
        return (short) (getByte() & UByte.MAX_VALUE);
    }

    public byte getInt8() throws IOException {
        return getByte();
    }

    public int getUInt16() throws IOException {
        int i;
        int i2;
        if (this._isMotorolaByteOrder) {
            i = (getByte() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK;
            i2 = getByte() & UByte.MAX_VALUE;
        } else {
            i = getByte() & UByte.MAX_VALUE;
            i2 = 65280 & (getByte() << 8);
        }
        return i | i2;
    }

    public short getInt16() throws IOException {
        int i;
        int i2;
        if (this._isMotorolaByteOrder) {
            i = (getByte() << 8) & InputDeviceCompat.SOURCE_ANY;
            i2 = getByte() & 255;
        } else {
            i = getByte() & 255;
            i2 = (getByte() << 8) & InputDeviceCompat.SOURCE_ANY;
        }
        return (short) (i | i2);
    }

    public long getUInt32() throws IOException {
        if (this._isMotorolaByteOrder) {
            return ((getByte() << 24) & 4278190080L) | ((getByte() << 16) & 16711680) | ((getByte() << 8) & 65280) | (getByte() & 255);
        }
        return ((getByte() << 24) & 4278190080L) | (16711680 & (getByte() << 16)) | (65280 & (getByte() << 8)) | (255 & getByte());
    }

    public int getInt32() throws IOException {
        int i;
        int i2;
        if (this._isMotorolaByteOrder) {
            i = ((getByte() << 24) & ViewCompat.MEASURED_STATE_MASK) | ((getByte() << 16) & 16711680) | ((getByte() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
            i2 = getByte() & UByte.MAX_VALUE;
        } else {
            i = (getByte() & UByte.MAX_VALUE) | (65280 & (getByte() << 8)) | (16711680 & (getByte() << 16));
            i2 = (-16777216) & (getByte() << 24);
        }
        return i | i2;
    }

    public long getInt64() throws IOException {
        long j;
        long j2;
        if (this._isMotorolaByteOrder) {
            j = ((getByte() << 56) & (-72057594037927936L)) | ((getByte() << 48) & 71776119061217280L) | ((getByte() << 40) & 280375465082880L) | ((getByte() << 32) & 1095216660480L) | ((getByte() << 24) & 4278190080L) | ((getByte() << 16) & 16711680) | ((getByte() << 8) & 65280);
            j2 = getByte() & 255;
        } else {
            j = ((getByte() << 8) & 65280) | (getByte() & 255) | ((getByte() << 16) & 16711680) | ((getByte() << 24) & 4278190080L) | (1095216660480L & (getByte() << 32)) | (280375465082880L & (getByte() << 40)) | (71776119061217280L & (getByte() << 48));
            j2 = (getByte() << 56) & (-72057594037927936L);
        }
        return j | j2;
    }

    public float getS15Fixed16() throws IOException {
        if (this._isMotorolaByteOrder) {
            return (float) ((((getByte() & UByte.MAX_VALUE) << 8) | (getByte() & UByte.MAX_VALUE)) + ((((getByte() & UByte.MAX_VALUE) << 8) | (getByte() & UByte.MAX_VALUE)) / 65536.0d));
        }
        return (float) (((getByte() & UByte.MAX_VALUE) | ((getByte() & UByte.MAX_VALUE) << 8)) + (((getByte() & UByte.MAX_VALUE) | ((getByte() & UByte.MAX_VALUE) << 8)) / 65536.0d));
    }

    public float getFloat32() throws IOException {
        return Float.intBitsToFloat(getInt32());
    }

    public double getDouble64() throws IOException {
        return Double.longBitsToDouble(getInt64());
    }

    public String getString(int i) throws IOException {
        return new String(getBytes(i));
    }

    public String getString(int i, String str) throws IOException {
        byte[] bytes = getBytes(i);
        try {
            return new String(bytes, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(bytes);
        }
    }

    public String getString(int i, Charset charset) throws IOException {
        return new String(getBytes(i), charset);
    }

    public StringValue getStringValue(int i, Charset charset) throws IOException {
        return new StringValue(getBytes(i), charset);
    }

    public String getNullTerminatedString(int i, Charset charset) throws IOException {
        return getNullTerminatedStringValue(i, charset).toString();
    }

    public StringValue getNullTerminatedStringValue(int i, Charset charset) throws IOException {
        return new StringValue(getNullTerminatedBytes(i), charset);
    }

    public byte[] getNullTerminatedBytes(int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            byte b = getByte();
            bArr[i2] = b;
            if (b == 0) {
                break;
            }
            i2++;
        }
        if (i2 == i) {
            return bArr;
        }
        byte[] bArr2 = new byte[i2];
        if (i2 > 0) {
            System.arraycopy(bArr, 0, bArr2, 0, i2);
        }
        return bArr2;
    }
}
