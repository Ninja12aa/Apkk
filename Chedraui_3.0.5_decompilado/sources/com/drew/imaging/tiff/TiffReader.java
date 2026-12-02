package com.drew.imaging.tiff;

import com.drew.lang.RandomAccessReader;
import com.drew.lang.Rational;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class TiffReader {
    private static int calculateTagOffset(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    public void processTiff(RandomAccessReader randomAccessReader, TiffHandler tiffHandler, int i) throws TiffProcessingException, IOException {
        short int16 = randomAccessReader.getInt16(i);
        if (int16 == 19789) {
            randomAccessReader.setMotorolaByteOrder(true);
        } else if (int16 == 18761) {
            randomAccessReader.setMotorolaByteOrder(false);
        } else {
            throw new TiffProcessingException("Unclear distinction between Motorola/Intel byte ordering: " + ((int) int16));
        }
        int i2 = i + 2;
        tiffHandler.setTiffMarker(randomAccessReader.getUInt16(i2));
        int int32 = randomAccessReader.getInt32(i + 4) + i;
        if (int32 >= randomAccessReader.getLength() - 1) {
            tiffHandler.warn("First IFD offset is beyond the end of the TIFF data segment -- trying default offset");
            int32 = i2 + 2 + 4;
        }
        processIfd(tiffHandler, randomAccessReader, new HashSet(), int32, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void processIfd(TiffHandler tiffHandler, RandomAccessReader randomAccessReader, Set<Integer> set, int i, int i2) throws IOException {
        Boolean bool;
        long componentSizeBytes;
        int i3;
        long j;
        int i4;
        boolean z;
        Boolean bool2 = null;
        try {
            if (set.contains(Integer.valueOf(i))) {
                tiffHandler.endingIFD();
                return;
            }
            set.add(Integer.valueOf(i));
            if (i < randomAccessReader.getLength() && i >= 0) {
                int uInt16 = randomAccessReader.getUInt16(i);
                if (uInt16 > 255 && (uInt16 & 255) == 0) {
                    bool2 = Boolean.valueOf(randomAccessReader.isMotorolaByteOrder());
                    uInt16 >>= 8;
                    randomAccessReader.setMotorolaByteOrder(!randomAccessReader.isMotorolaByteOrder());
                }
                Boolean bool3 = bool2;
                int i5 = uInt16;
                int i6 = 2;
                try {
                    try {
                        if ((i5 * 12) + 2 + 4 + i > randomAccessReader.getLength()) {
                            tiffHandler.error("Illegally sized IFD");
                            tiffHandler.endingIFD();
                            if (bool3 != null) {
                                randomAccessReader.setMotorolaByteOrder(bool3.booleanValue());
                                return;
                            }
                            return;
                        }
                        int i7 = 0;
                        int i8 = 0;
                        while (i7 < i5) {
                            int calculateTagOffset = calculateTagOffset(i, i7);
                            int uInt162 = randomAccessReader.getUInt16(calculateTagOffset);
                            int uInt163 = randomAccessReader.getUInt16(calculateTagOffset + 2);
                            TiffDataFormat fromTiffFormatCode = TiffDataFormat.fromTiffFormatCode(uInt163);
                            long uInt32 = randomAccessReader.getUInt32(calculateTagOffset + 4);
                            if (fromTiffFormatCode == null) {
                                Long tryCustomProcessFormat = tiffHandler.tryCustomProcessFormat(uInt162, uInt163, uInt32);
                                if (tryCustomProcessFormat == null) {
                                    Object[] objArr = new Object[i6];
                                    objArr[0] = Integer.valueOf(uInt163);
                                    objArr[1] = Integer.valueOf(uInt162);
                                    tiffHandler.error(String.format("Invalid TIFF tag format code %d for tag 0x%04X", objArr));
                                    int i9 = i8 + 1;
                                    if (i9 > 5) {
                                        tiffHandler.error("Stopping processing as too many errors seen in TIFF IFD");
                                        tiffHandler.endingIFD();
                                        if (bool3 != null) {
                                            randomAccessReader.setMotorolaByteOrder(bool3.booleanValue());
                                            return;
                                        }
                                        return;
                                    }
                                    i8 = i9;
                                    i4 = i7;
                                    bool = bool3;
                                    i3 = i5;
                                    i7 = i4 + 1;
                                    i5 = i3;
                                    bool3 = bool;
                                    i6 = 2;
                                } else {
                                    componentSizeBytes = tryCustomProcessFormat.longValue();
                                }
                            } else {
                                componentSizeBytes = fromTiffFormatCode.getComponentSizeBytes() * uInt32;
                            }
                            if (componentSizeBytes > 4) {
                                long uInt322 = randomAccessReader.getUInt32(calculateTagOffset + 8);
                                if (uInt322 + componentSizeBytes > randomAccessReader.getLength()) {
                                    tiffHandler.error("Illegal TIFF tag pointer offset");
                                    i4 = i7;
                                    bool = bool3;
                                    i3 = i5;
                                    i7 = i4 + 1;
                                    i5 = i3;
                                    bool3 = bool;
                                    i6 = 2;
                                } else {
                                    bool = bool3;
                                    i3 = i5;
                                    j = i2 + uInt322;
                                }
                            } else {
                                bool = bool3;
                                i3 = i5;
                                j = calculateTagOffset + 8;
                            }
                            if (j >= 0) {
                                try {
                                    if (j <= randomAccessReader.getLength()) {
                                        if (componentSizeBytes >= 0 && j + componentSizeBytes <= randomAccessReader.getLength()) {
                                            i4 = i7;
                                            if (componentSizeBytes == 4 * uInt32) {
                                                boolean z2 = false;
                                                for (int i10 = 0; i10 < uInt32; i10++) {
                                                    if (tiffHandler.tryEnterSubIfd(uInt162)) {
                                                        processIfd(tiffHandler, randomAccessReader, set, randomAccessReader.getInt32((int) ((i10 * 4) + j)) + i2, i2);
                                                        z2 = true;
                                                    }
                                                }
                                                z = z2;
                                            } else {
                                                z = false;
                                            }
                                            if (!z) {
                                                int i11 = (int) j;
                                                if (!tiffHandler.customProcessTag(i11, set, i2, randomAccessReader, uInt162, (int) componentSizeBytes)) {
                                                    processTag(tiffHandler, uInt162, i11, (int) uInt32, uInt163, randomAccessReader);
                                                }
                                                i7 = i4 + 1;
                                                i5 = i3;
                                                bool3 = bool;
                                                i6 = 2;
                                            }
                                            i7 = i4 + 1;
                                            i5 = i3;
                                            bool3 = bool;
                                            i6 = 2;
                                        }
                                        i4 = i7;
                                        tiffHandler.error("Illegal number of bytes for TIFF tag data: " + componentSizeBytes);
                                        i7 = i4 + 1;
                                        i5 = i3;
                                        bool3 = bool;
                                        i6 = 2;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bool2 = bool;
                                    tiffHandler.endingIFD();
                                    if (bool2 != null) {
                                    }
                                    throw th;
                                }
                            }
                            i4 = i7;
                            tiffHandler.error("Illegal TIFF tag pointer offset");
                            i7 = i4 + 1;
                            i5 = i3;
                            bool3 = bool;
                            i6 = 2;
                        }
                        bool = bool3;
                        int int32 = randomAccessReader.getInt32(calculateTagOffset(i, i5));
                        if (int32 != 0) {
                            int i12 = int32 + i2;
                            if (i12 >= randomAccessReader.getLength()) {
                                tiffHandler.endingIFD();
                                if (bool != null) {
                                    randomAccessReader.setMotorolaByteOrder(bool.booleanValue());
                                    return;
                                }
                                return;
                            }
                            if (i12 < i) {
                                tiffHandler.endingIFD();
                                if (bool != null) {
                                    randomAccessReader.setMotorolaByteOrder(bool.booleanValue());
                                    return;
                                }
                                return;
                            }
                            if (tiffHandler.hasFollowerIfd()) {
                                processIfd(tiffHandler, randomAccessReader, set, i12, i2);
                            }
                        }
                        tiffHandler.endingIFD();
                        if (bool != null) {
                            randomAccessReader.setMotorolaByteOrder(bool.booleanValue());
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        bool2 = bool3;
                        tiffHandler.endingIFD();
                        if (bool2 != null) {
                            randomAccessReader.setMotorolaByteOrder(bool2.booleanValue());
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bool = bool3;
                }
            }
            tiffHandler.error("Ignored IFD marked to start outside data segment");
            tiffHandler.endingIFD();
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private static void processTag(TiffHandler tiffHandler, int i, int i2, int i3, int i4, RandomAccessReader randomAccessReader) throws IOException {
        int i5 = 0;
        switch (i4) {
            case 1:
                if (i3 == 1) {
                    tiffHandler.setInt8u(i, randomAccessReader.getUInt8(i2));
                    return;
                }
                short[] sArr = new short[i3];
                while (i5 < i3) {
                    sArr[i5] = randomAccessReader.getUInt8(i2 + i5);
                    i5++;
                }
                tiffHandler.setInt8uArray(i, sArr);
                return;
            case 2:
                tiffHandler.setString(i, randomAccessReader.getNullTerminatedStringValue(i2, i3, null));
                return;
            case 3:
                if (i3 == 1) {
                    tiffHandler.setInt16u(i, randomAccessReader.getUInt16(i2));
                    return;
                }
                int[] iArr = new int[i3];
                while (i5 < i3) {
                    iArr[i5] = randomAccessReader.getUInt16((i5 * 2) + i2);
                    i5++;
                }
                tiffHandler.setInt16uArray(i, iArr);
                return;
            case 4:
                if (i3 == 1) {
                    tiffHandler.setInt32u(i, randomAccessReader.getUInt32(i2));
                    return;
                }
                long[] jArr = new long[i3];
                while (i5 < i3) {
                    jArr[i5] = randomAccessReader.getUInt32((i5 * 4) + i2);
                    i5++;
                }
                tiffHandler.setInt32uArray(i, jArr);
                return;
            case 5:
                if (i3 == 1) {
                    tiffHandler.setRational(i, new Rational(randomAccessReader.getUInt32(i2), randomAccessReader.getUInt32(i2 + 4)));
                    return;
                }
                if (i3 > 1) {
                    Rational[] rationalArr = new Rational[i3];
                    while (i5 < i3) {
                        int i6 = i5 * 8;
                        rationalArr[i5] = new Rational(randomAccessReader.getUInt32(i2 + i6), randomAccessReader.getUInt32(i2 + 4 + i6));
                        i5++;
                    }
                    tiffHandler.setRationalArray(i, rationalArr);
                    return;
                }
                return;
            case 6:
                if (i3 == 1) {
                    tiffHandler.setInt8s(i, randomAccessReader.getInt8(i2));
                    return;
                }
                byte[] bArr = new byte[i3];
                while (i5 < i3) {
                    bArr[i5] = randomAccessReader.getInt8(i2 + i5);
                    i5++;
                }
                tiffHandler.setInt8sArray(i, bArr);
                return;
            case 7:
                tiffHandler.setByteArray(i, randomAccessReader.getBytes(i2, i3));
                return;
            case 8:
                if (i3 == 1) {
                    tiffHandler.setInt16s(i, randomAccessReader.getInt16(i2));
                    return;
                }
                short[] sArr2 = new short[i3];
                while (i5 < i3) {
                    sArr2[i5] = randomAccessReader.getInt16((i5 * 2) + i2);
                    i5++;
                }
                tiffHandler.setInt16sArray(i, sArr2);
                return;
            case 9:
                if (i3 == 1) {
                    tiffHandler.setInt32s(i, randomAccessReader.getInt32(i2));
                    return;
                }
                int[] iArr2 = new int[i3];
                while (i5 < i3) {
                    iArr2[i5] = randomAccessReader.getInt32((i5 * 4) + i2);
                    i5++;
                }
                tiffHandler.setInt32sArray(i, iArr2);
                return;
            case 10:
                if (i3 == 1) {
                    tiffHandler.setRational(i, new Rational(randomAccessReader.getInt32(i2), randomAccessReader.getInt32(i2 + 4)));
                    return;
                }
                if (i3 > 1) {
                    Rational[] rationalArr2 = new Rational[i3];
                    while (i5 < i3) {
                        int i7 = i5 * 8;
                        rationalArr2[i5] = new Rational(randomAccessReader.getInt32(i2 + i7), randomAccessReader.getInt32(i2 + 4 + i7));
                        i5++;
                    }
                    tiffHandler.setRationalArray(i, rationalArr2);
                    return;
                }
                return;
            case 11:
                if (i3 == 1) {
                    tiffHandler.setFloat(i, randomAccessReader.getFloat32(i2));
                    return;
                }
                float[] fArr = new float[i3];
                while (i5 < i3) {
                    fArr[i5] = randomAccessReader.getFloat32((i5 * 4) + i2);
                    i5++;
                }
                tiffHandler.setFloatArray(i, fArr);
                return;
            case 12:
                if (i3 == 1) {
                    tiffHandler.setDouble(i, randomAccessReader.getDouble64(i2));
                    return;
                }
                double[] dArr = new double[i3];
                while (i5 < i3) {
                    dArr[i5] = randomAccessReader.getDouble64((i5 * 4) + i2);
                    i5++;
                }
                tiffHandler.setDoubleArray(i, dArr);
                return;
            default:
                tiffHandler.error(String.format("Invalid TIFF tag format code %d for tag 0x%04X", Integer.valueOf(i4), Integer.valueOf(i)));
                return;
        }
    }
}
