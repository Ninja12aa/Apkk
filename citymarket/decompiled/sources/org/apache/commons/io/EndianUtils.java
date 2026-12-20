package org.apache.commons.io;

import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public class EndianUtils {
    private static int read(InputStream inputStream) {
        int read = inputStream.read();
        if (-1 != read) {
            return read;
        }
        throw new EOFException("Unexpected EOF reached");
    }

    public static double readSwappedDouble(InputStream inputStream) {
        return Double.longBitsToDouble(readSwappedLong(inputStream));
    }

    public static float readSwappedFloat(InputStream inputStream) {
        return Float.intBitsToFloat(readSwappedInteger(inputStream));
    }

    public static int readSwappedInteger(InputStream inputStream) {
        return (read(inputStream) & j3.f23711c) + ((read(inputStream) & j3.f23711c) << 8) + ((read(inputStream) & j3.f23711c) << 16) + ((read(inputStream) & j3.f23711c) << 24);
    }

    public static long readSwappedLong(InputStream inputStream) {
        byte[] bArr = new byte[8];
        for (int i10 = 0; i10 < 8; i10++) {
            bArr[i10] = (byte) read(inputStream);
        }
        return readSwappedLong(bArr, 0);
    }

    public static short readSwappedShort(InputStream inputStream) {
        return (short) ((read(inputStream) & j3.f23711c) + ((read(inputStream) & j3.f23711c) << 8));
    }

    public static long readSwappedUnsignedInteger(InputStream inputStream) {
        int read = read(inputStream);
        int read2 = read(inputStream);
        int read3 = read(inputStream);
        return ((read(inputStream) & j3.f23711c) << 24) + (((read & j3.f23711c) + ((read2 & j3.f23711c) << 8) + ((read3 & j3.f23711c) << 16)) & 4294967295L);
    }

    public static int readSwappedUnsignedShort(InputStream inputStream) {
        return (read(inputStream) & j3.f23711c) + ((read(inputStream) & j3.f23711c) << 8);
    }

    public static double swapDouble(double d10) {
        return Double.longBitsToDouble(swapLong(Double.doubleToLongBits(d10)));
    }

    public static float swapFloat(float f10) {
        return Float.intBitsToFloat(swapInteger(Float.floatToIntBits(f10)));
    }

    public static int swapInteger(int i10) {
        return ((i10 & j3.f23711c) << 24) + (((i10 >> 8) & j3.f23711c) << 16) + (((i10 >> 16) & j3.f23711c) << 8) + ((i10 >> 24) & j3.f23711c);
    }

    public static long swapLong(long j10) {
        return ((j10 & 255) << 56) + (((j10 >> 8) & 255) << 48) + (((j10 >> 16) & 255) << 40) + (((j10 >> 24) & 255) << 32) + (((j10 >> 32) & 255) << 24) + (((j10 >> 40) & 255) << 16) + (((j10 >> 48) & 255) << 8) + ((j10 >> 56) & 255);
    }

    public static short swapShort(short s10) {
        return (short) (((s10 & 255) << 8) + ((s10 >> 8) & j3.f23711c));
    }

    public static void writeSwappedDouble(OutputStream outputStream, double d10) {
        writeSwappedLong(outputStream, Double.doubleToLongBits(d10));
    }

    public static void writeSwappedFloat(OutputStream outputStream, float f10) {
        writeSwappedInteger(outputStream, Float.floatToIntBits(f10));
    }

    public static void writeSwappedInteger(OutputStream outputStream, int i10) {
        outputStream.write((byte) (i10 & j3.f23711c));
        outputStream.write((byte) ((i10 >> 8) & j3.f23711c));
        outputStream.write((byte) ((i10 >> 16) & j3.f23711c));
        outputStream.write((byte) ((i10 >> 24) & j3.f23711c));
    }

    public static void writeSwappedLong(OutputStream outputStream, long j10) {
        outputStream.write((byte) (j10 & 255));
        outputStream.write((byte) ((j10 >> 8) & 255));
        outputStream.write((byte) ((j10 >> 16) & 255));
        outputStream.write((byte) ((j10 >> 24) & 255));
        outputStream.write((byte) ((j10 >> 32) & 255));
        outputStream.write((byte) ((j10 >> 40) & 255));
        outputStream.write((byte) ((j10 >> 48) & 255));
        outputStream.write((byte) ((j10 >> 56) & 255));
    }

    public static void writeSwappedShort(OutputStream outputStream, short s10) {
        outputStream.write((byte) (s10 & 255));
        outputStream.write((byte) ((s10 >> 8) & j3.f23711c));
    }

    public static double readSwappedDouble(byte[] bArr, int i10) {
        return Double.longBitsToDouble(readSwappedLong(bArr, i10));
    }

    public static float readSwappedFloat(byte[] bArr, int i10) {
        return Float.intBitsToFloat(readSwappedInteger(bArr, i10));
    }

    public static int readSwappedInteger(byte[] bArr, int i10) {
        return (bArr[i10] & UnsignedBytes.MAX_VALUE) + ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) + ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16) + ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << 24);
    }

    public static long readSwappedLong(byte[] bArr, int i10) {
        return (((((bArr[i10 + 4] & UnsignedBytes.MAX_VALUE) + ((bArr[i10 + 5] & UnsignedBytes.MAX_VALUE) << 8)) + ((bArr[i10 + 6] & UnsignedBytes.MAX_VALUE) << 16)) + ((bArr[i10 + 7] & UnsignedBytes.MAX_VALUE) << 24)) << 32) + (((bArr[i10] & UnsignedBytes.MAX_VALUE) + ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) + ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16) + ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << 24)) & 4294967295L);
    }

    public static short readSwappedShort(byte[] bArr, int i10) {
        return (short) ((bArr[i10] & UnsignedBytes.MAX_VALUE) + ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8));
    }

    public static long readSwappedUnsignedInteger(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << 24) + (((bArr[i10] & UnsignedBytes.MAX_VALUE) + ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) + ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16)) & 4294967295L);
    }

    public static int readSwappedUnsignedShort(byte[] bArr, int i10) {
        return (bArr[i10] & UnsignedBytes.MAX_VALUE) + ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8);
    }

    public static void writeSwappedDouble(byte[] bArr, int i10, double d10) {
        writeSwappedLong(bArr, i10, Double.doubleToLongBits(d10));
    }

    public static void writeSwappedFloat(byte[] bArr, int i10, float f10) {
        writeSwappedInteger(bArr, i10, Float.floatToIntBits(f10));
    }

    public static void writeSwappedInteger(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 & j3.f23711c);
        bArr[i10 + 1] = (byte) ((i11 >> 8) & j3.f23711c);
        bArr[i10 + 2] = (byte) ((i11 >> 16) & j3.f23711c);
        bArr[i10 + 3] = (byte) ((i11 >> 24) & j3.f23711c);
    }

    public static void writeSwappedLong(byte[] bArr, int i10, long j10) {
        bArr[i10] = (byte) (j10 & 255);
        bArr[i10 + 1] = (byte) ((j10 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((j10 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((j10 >> 24) & 255);
        bArr[i10 + 4] = (byte) ((j10 >> 32) & 255);
        bArr[i10 + 5] = (byte) ((j10 >> 40) & 255);
        bArr[i10 + 6] = (byte) ((j10 >> 48) & 255);
        bArr[i10 + 7] = (byte) ((j10 >> 56) & 255);
    }

    public static void writeSwappedShort(byte[] bArr, int i10, short s10) {
        bArr[i10] = (byte) (s10 & 255);
        bArr[i10 + 1] = (byte) ((s10 >> 8) & j3.f23711c);
    }
}
