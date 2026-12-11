package io.flutter.plugins.firebase.crashlytics;

import android.content.Context;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.embedding.android.KeyboardMap;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
final class ElfBuildIdReader {
    private static final int ELFCLASS64 = 2;
    private static final byte[] ELF_MAGIC = {Byte.MAX_VALUE, 69, 76, 70};
    private static final String GNU_NOTE_NAME = "GNU";
    private static final int NT_GNU_BUILD_ID = 3;
    private static final int PT_NOTE = 4;
    private static final String TAG = "FLTFirebaseCrashlytics";

    private ElfBuildIdReader() {
    }

    private static int align4(int i5) {
        return (i5 + 3) & (-4);
    }

    private static String bytesToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(String.format("%02x", Integer.valueOf(b2 & 255)));
        }
        return sb.toString();
    }

    private static String findGnuBuildId(RandomAccessFile randomAccessFile, long j, long j6, ByteOrder byteOrder) {
        long j7 = j6 + j;
        while (true) {
            long j8 = 12 + j;
            if (j8 > j7) {
                return null;
            }
            randomAccessFile.seek(j);
            int readInt = readInt(randomAccessFile, byteOrder);
            int readInt2 = readInt(randomAccessFile, byteOrder);
            int readInt3 = readInt(randomAccessFile, byteOrder);
            if (readInt < 0 || readInt2 < 0 || readInt > 256) {
                return null;
            }
            long align4 = j8 + align4(readInt);
            if (readInt > 0 && readInt3 == 3 && readInt2 + align4 <= j7) {
                byte[] bArr = new byte[readInt];
                randomAccessFile.readFully(bArr);
                if (GNU_NOTE_NAME.equals(readInt > 0 ? new String(bArr, 0, Math.max(0, readInt - 1), "US-ASCII") : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING) && readInt2 > 0) {
                    randomAccessFile.seek(align4);
                    byte[] bArr2 = new byte[readInt2];
                    randomAccessFile.readFully(bArr2);
                    return bytesToHex(bArr2);
                }
            }
            j = align4(readInt2) + align4;
        }
    }

    private static String findGnuBuildIdInBuffer(ByteBuffer byteBuffer, long j, long j6) {
        long j7 = j6 + j;
        while (true) {
            long j8 = 12 + j;
            if (j8 > j7) {
                return null;
            }
            byteBuffer.position((int) j);
            int i5 = byteBuffer.getInt();
            int i6 = byteBuffer.getInt();
            int i7 = byteBuffer.getInt();
            if (i5 < 0 || i6 < 0 || i5 > 256) {
                return null;
            }
            long align4 = j8 + align4(i5);
            if (i5 > 0 && i7 == 3 && i6 + align4 <= j7) {
                byte[] bArr = new byte[i5];
                byteBuffer.get(bArr);
                if (GNU_NOTE_NAME.equals(new String(bArr, 0, Math.max(0, i5 - 1), StandardCharsets.US_ASCII)) && i6 > 0) {
                    byteBuffer.position((int) align4);
                    byte[] bArr2 = new byte[i6];
                    byteBuffer.get(bArr2);
                    return bytesToHex(bArr2);
                }
            }
            j = align4(i6) + align4;
        }
    }

    public static String readBuildId(Context context) {
        try {
            File file = new File(context.getApplicationInfo().nativeLibraryDir, "libapp.so");
            return file.exists() ? readBuildIdFromElf(file) : readBuildIdFromApk(context);
        } catch (Exception e6) {
            Log.d("FLTFirebaseCrashlytics", "Could not read ELF build ID from libapp.so", e6);
            return null;
        }
    }

    private static String readBuildIdFromApk(Context context) {
        String readBuildIdFromZip = readBuildIdFromZip(context.getApplicationInfo().sourceDir);
        if (readBuildIdFromZip != null) {
            return readBuildIdFromZip;
        }
        String[] strArr = context.getApplicationInfo().splitSourceDirs;
        if (strArr == null) {
            return null;
        }
        for (String str : strArr) {
            String readBuildIdFromZip2 = readBuildIdFromZip(str);
            if (readBuildIdFromZip2 != null) {
                return readBuildIdFromZip2;
            }
        }
        return null;
    }

    private static String readBuildIdFromBuffer32(ByteBuffer byteBuffer) {
        byteBuffer.position(28);
        long j = byteBuffer.getInt() & KeyboardMap.kValueMask;
        byteBuffer.position(42);
        int i5 = byteBuffer.getShort() & 65535;
        int i6 = 65535 & byteBuffer.getShort();
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = (int) ((i7 * i5) + j);
            byteBuffer.position(i8);
            if (byteBuffer.getInt() == 4) {
                byteBuffer.position(i8 + 4);
                long j6 = byteBuffer.getInt() & KeyboardMap.kValueMask;
                byteBuffer.position(i8 + 16);
                String findGnuBuildIdInBuffer = findGnuBuildIdInBuffer(byteBuffer, j6, byteBuffer.getInt() & KeyboardMap.kValueMask);
                if (findGnuBuildIdInBuffer != null) {
                    return findGnuBuildIdInBuffer;
                }
            }
        }
        return null;
    }

    private static String readBuildIdFromBuffer64(ByteBuffer byteBuffer) {
        byteBuffer.position(32);
        long j = byteBuffer.getLong();
        byteBuffer.position(54);
        int i5 = byteBuffer.getShort() & 65535;
        int i6 = 65535 & byteBuffer.getShort();
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = (int) ((i7 * i5) + j);
            byteBuffer.position(i8);
            if (byteBuffer.getInt() == 4) {
                byteBuffer.position(i8 + 8);
                long j6 = byteBuffer.getLong();
                byteBuffer.position(i8 + 32);
                String findGnuBuildIdInBuffer = findGnuBuildIdInBuffer(byteBuffer, j6, byteBuffer.getLong());
                if (findGnuBuildIdInBuffer != null) {
                    return findGnuBuildIdInBuffer;
                }
            }
        }
        return null;
    }

    private static String readBuildIdFromBytes(byte[] bArr) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            for (int i5 = 0; i5 < 4; i5++) {
                if (wrap.get() != ELF_MAGIC[i5]) {
                    return null;
                }
            }
            boolean z2 = (wrap.get() & 255) == 2;
            wrap.order((wrap.get() & 255) == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
            return z2 ? readBuildIdFromBuffer64(wrap) : readBuildIdFromBuffer32(wrap);
        } catch (Exception e6) {
            Log.d("FLTFirebaseCrashlytics", "Could not parse ELF from APK", e6);
            return null;
        }
    }

    private static String readBuildIdFromElf(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            String readBuildIdFromRaf = readBuildIdFromRaf(randomAccessFile);
            randomAccessFile.close();
            return readBuildIdFromRaf;
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static String readBuildIdFromElf32(RandomAccessFile randomAccessFile, ByteOrder byteOrder) {
        RandomAccessFile randomAccessFile2 = randomAccessFile;
        randomAccessFile2.seek(28L);
        long readInt = readInt(randomAccessFile, byteOrder) & KeyboardMap.kValueMask;
        randomAccessFile2.seek(42L);
        int readUnsignedShort = readUnsignedShort(randomAccessFile, byteOrder);
        int readUnsignedShort2 = readUnsignedShort(randomAccessFile, byteOrder);
        int i5 = 0;
        while (i5 < readUnsignedShort2) {
            long j = (i5 * readUnsignedShort) + readInt;
            randomAccessFile2.seek(j);
            if (readInt(randomAccessFile, byteOrder) == 4) {
                randomAccessFile2.seek(4 + j);
                long readInt2 = readInt(randomAccessFile, byteOrder) & KeyboardMap.kValueMask;
                randomAccessFile2.seek(j + 16);
                String findGnuBuildId = findGnuBuildId(randomAccessFile2, readInt2, readInt(randomAccessFile, byteOrder) & KeyboardMap.kValueMask, byteOrder);
                if (findGnuBuildId != null) {
                    return findGnuBuildId;
                }
            }
            i5++;
            randomAccessFile2 = randomAccessFile;
        }
        return null;
    }

    private static String readBuildIdFromElf64(RandomAccessFile randomAccessFile, ByteOrder byteOrder) {
        randomAccessFile.seek(32L);
        long readLong = readLong(randomAccessFile, byteOrder);
        randomAccessFile.seek(54L);
        int readUnsignedShort = readUnsignedShort(randomAccessFile, byteOrder);
        int readUnsignedShort2 = readUnsignedShort(randomAccessFile, byteOrder);
        for (int i5 = 0; i5 < readUnsignedShort2; i5++) {
            long j = (i5 * readUnsignedShort) + readLong;
            randomAccessFile.seek(j);
            if (readInt(randomAccessFile, byteOrder) == 4) {
                randomAccessFile.seek(8 + j);
                long readLong2 = readLong(randomAccessFile, byteOrder);
                randomAccessFile.seek(j + 32);
                String findGnuBuildId = findGnuBuildId(randomAccessFile, readLong2, readLong(randomAccessFile, byteOrder), byteOrder);
                if (findGnuBuildId != null) {
                    return findGnuBuildId;
                }
            }
        }
        return null;
    }

    private static String readBuildIdFromRaf(RandomAccessFile randomAccessFile) {
        byte[] bArr = new byte[4];
        randomAccessFile.readFully(bArr);
        for (int i5 = 0; i5 < 4; i5++) {
            if (bArr[i5] != ELF_MAGIC[i5]) {
                return null;
            }
        }
        boolean z2 = randomAccessFile.read() == 2;
        ByteOrder byteOrder = randomAccessFile.read() == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
        return z2 ? readBuildIdFromElf64(randomAccessFile, byteOrder) : readBuildIdFromElf32(randomAccessFile, byteOrder);
    }

    private static String readBuildIdFromZip(String str) {
        ZipFile zipFile = new ZipFile(str);
        try {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                if (nextElement.getName().endsWith("/libapp.so")) {
                    InputStream inputStream = zipFile.getInputStream(nextElement);
                    try {
                        int size = (int) nextElement.getSize();
                        byte[] bArr = new byte[size];
                        int i5 = 0;
                        while (i5 < size) {
                            int read = inputStream.read(bArr, i5, size - i5);
                            if (read < 0) {
                                break;
                            }
                            i5 += read;
                        }
                        String readBuildIdFromBytes = readBuildIdFromBytes(bArr);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        zipFile.close();
                        return readBuildIdFromBytes;
                    } finally {
                    }
                }
            }
            zipFile.close();
            return null;
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static int readInt(RandomAccessFile randomAccessFile, ByteOrder byteOrder) {
        byte[] bArr = new byte[4];
        randomAccessFile.readFully(bArr);
        return ByteBuffer.wrap(bArr).order(byteOrder).getInt();
    }

    private static long readLong(RandomAccessFile randomAccessFile, ByteOrder byteOrder) {
        byte[] bArr = new byte[8];
        randomAccessFile.readFully(bArr);
        return ByteBuffer.wrap(bArr).order(byteOrder).getLong();
    }

    private static int readUnsignedShort(RandomAccessFile randomAccessFile, ByteOrder byteOrder) {
        byte[] bArr = new byte[2];
        randomAccessFile.readFully(bArr);
        return ByteBuffer.wrap(bArr).order(byteOrder).getShort() & 65535;
    }
}
