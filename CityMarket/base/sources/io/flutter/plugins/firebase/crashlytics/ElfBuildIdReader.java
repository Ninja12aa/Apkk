package io.flutter.plugins.firebase.crashlytics;

import B.q;
import Cc.a;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import io.flutter.embedding.android.KeyboardMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p156jd.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ElfBuildIdReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/ElfBuildIdReader;", "", "<init>", "()V", "ParseResult", "StreamSource", "Companion", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ElfBuildIdReader {
    private static final int ELF32_HEADER_BYTES = 52;
    private static final int ELF32_PHDR_MIN_BYTES = 32;
    private static final int ELF64_HEADER_BYTES = 64;
    private static final int ELF64_PHDR_MIN_BYTES = 56;
    private static final int ELFCLASS32 = 1;
    private static final int ELFCLASS64 = 2;
    private static final int ELFDATA2LSB = 1;
    private static final int ELFDATA2MSB = 2;

    @NotNull
    private static final String GNU_NOTE_NAME = "GNU";
    private static final int INITIAL_PREFIX_BYTES = 4096;
    private static final int MAX_DESC_BYTES = 1024;
    private static final int MAX_PREFIX_BYTES = 262144;
    private static final int NOTE_HEADER_BYTES = 12;
    private static final int NT_GNU_BUILD_ID = 3;
    private static final int PT_NOTE = 4;

    @NotNull
    private static final String TAG = "FLTFirebaseCrashlytics";

    @Nullable
    private static String cachedBuildIdValue;
    private static volatile boolean isCachedBuildIdRead;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final byte[] ELF_MAGIC = {127, 69, 76, 70};

    @NotNull
    private static final Object cachedBuildIdLock = new Object();

    /* JADX INFO: compiled from: ElfBuildIdReader.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\b\u0010\u001f\u001a\u00020 H\u0007J\u0012\u0010!\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J%\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0007¢\u0006\u0002\u0010(J\u0012\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0002¢\u0006\u0002\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u0010,\u001a\u00020-H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u000200H\u0007J\u0018\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\tH\u0002J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0007H\u0007J\u0010\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020:H\u0002J\"\u0010;\u001a\u0004\u0018\u00010\u00052\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\tH\u0002J\u0010\u0010@\u001a\u00020\t2\u0006\u00109\u001a\u00020\tH\u0002J\u0010\u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/ElfBuildIdReader$Companion;", "", "<init>", "()V", "TAG", "", "ELF_MAGIC", "", "ELFCLASS32", "", "ELFCLASS64", "ELFDATA2LSB", "ELFDATA2MSB", "PT_NOTE", "NT_GNU_BUILD_ID", "GNU_NOTE_NAME", "INITIAL_PREFIX_BYTES", "MAX_PREFIX_BYTES", "MAX_DESC_BYTES", "ELF32_HEADER_BYTES", "ELF64_HEADER_BYTES", "ELF32_PHDR_MIN_BYTES", "ELF64_PHDR_MIN_BYTES", "NOTE_HEADER_BYTES", "cachedBuildIdLock", "isCachedBuildIdRead", "", "cachedBuildIdValue", "cachedBuildId", "context", "Landroid/content/Context;", "clearCachedBuildId", "", "readBuildId", "readBuildIdOrThrow", "readBuildIdFromApk", "readBuildIdFromZip", "apkPath", "abis", "", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "runtimeAbis", "()[Ljava/lang/String;", "readBuildIdFromFile", "elfFile", "Ljava/io/File;", "readBuildIdFromSource", "source", "Lio/flutter/plugins/firebase/crashlytics/ElfBuildIdReader$StreamSource;", "readPrefix", "inputStream", "Ljava/io/InputStream;", "limit", "readBuildIdFromBytes", "Lio/flutter/plugins/firebase/crashlytics/ElfBuildIdReader$ParseResult;", "data", "saturateToInt", "value", "", "findGnuBuildIdInBuffer", "buf", "Ljava/nio/ByteBuffer;", "offset", "size", "align4", "bytesToHex", "bytes", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int align4(int value) {
            return (value + 3) & (-4);
        }

        private final String bytesToHex(byte[] bytes) {
            StringBuilder sb2 = new StringBuilder(bytes.length * 2);
            for (byte b10 : bytes) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
                String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b10 & 255)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb2.append(str);
            }
            return sb2.toString();
        }

        private final String findGnuBuildIdInBuffer(ByteBuffer buf, int offset, int size) {
            int i10 = size + offset;
            while (offset <= i10 - 12) {
                int i11 = buf.getInt(offset);
                int i12 = buf.getInt(offset + 4);
                int i13 = buf.getInt(offset + 8);
                if (i11 < 0 || i12 < 0 || i11 > 256 || i12 > 1024) {
                    return null;
                }
                int i14 = offset + 12;
                int iAlign4 = align4(i11) + i14;
                if (i11 > 0 && i13 == 3 && iAlign4 + i12 <= i10) {
                    byte[] bArr = new byte[i11];
                    for (int i15 = 0; i15 < i11; i15++) {
                        bArr[i15] = buf.get(i14 + i15);
                    }
                    int iMax = Math.max(0, i11 - 1);
                    Charset US_ASCII = StandardCharsets.US_ASCII;
                    Intrinsics.checkNotNullExpressionValue(US_ASCII, "US_ASCII");
                    if (new String(bArr, 0, iMax, US_ASCII).equals(ElfBuildIdReader.GNU_NOTE_NAME) && i12 > 0) {
                        byte[] bArr2 = new byte[i12];
                        for (int i16 = 0; i16 < i12; i16++) {
                            bArr2[i16] = buf.get(iAlign4 + i16);
                        }
                        return bytesToHex(bArr2);
                    }
                }
                offset = align4(i12) + iAlign4;
            }
            return null;
        }

        private final String readBuildIdFromApk(Context context) {
            String sourceDir = context.getApplicationInfo().sourceDir;
            Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
            String buildIdFromZip = readBuildIdFromZip(sourceDir);
            if (buildIdFromZip != null) {
                return buildIdFromZip;
            }
            String[] strArr = context.getApplicationInfo().splitSourceDirs;
            if (strArr == null) {
                return null;
            }
            for (String str : strArr) {
                Companion companion = ElfBuildIdReader.INSTANCE;
                Intrinsics.c(str);
                String buildIdFromZip2 = companion.readBuildIdFromZip(str);
                if (buildIdFromZip2 != null) {
                    return buildIdFromZip2;
                }
            }
            return null;
        }

        private final String readBuildIdFromFile(File elfFile) {
            return readBuildIdFromSource(new q(elfFile, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputStream readBuildIdFromFile$lambda$0(File file) {
            return new FileInputStream(file);
        }

        private final String readBuildIdFromZip(String apkPath) {
            return readBuildIdFromZip(apkPath, runtimeAbis());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputStream readBuildIdFromZip$lambda$0$0(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
            InputStream inputStream = zipFile.getInputStream(zipEntry);
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            return inputStream;
        }

        private final String readBuildIdOrThrow(Context context) {
            File file = new File(context.getApplicationInfo().nativeLibraryDir, "libapp.so");
            return file.exists() ? readBuildIdFromFile(file) : readBuildIdFromApk(context);
        }

        private final byte[] readPrefix(InputStream inputStream, int limit) throws IOException {
            byte[] bArr = new byte[limit];
            int i10 = 0;
            while (i10 < limit) {
                int i11 = inputStream.read(bArr, i10, limit - i10);
                if (i11 < 0) {
                    break;
                }
                i10 += i11;
            }
            if (i10 == limit) {
                return bArr;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i10);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return bArrCopyOf;
        }

        private final String[] runtimeAbis() {
            String[] strArr = Process.is64Bit() ? Build.SUPPORTED_64_BIT_ABIS : Build.SUPPORTED_32_BIT_ABIS;
            return strArr == null ? new String[0] : strArr;
        }

        private final int saturateToInt(long value) {
            return (int) Math.min(value, 2147483647L);
        }

        @Nullable
        public final String cachedBuildId(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (!ElfBuildIdReader.isCachedBuildIdRead) {
                synchronized (ElfBuildIdReader.cachedBuildIdLock) {
                    if (!ElfBuildIdReader.isCachedBuildIdRead) {
                        try {
                            ElfBuildIdReader.cachedBuildIdValue = ElfBuildIdReader.INSTANCE.readBuildIdOrThrow(context);
                            ElfBuildIdReader.isCachedBuildIdRead = true;
                        } catch (Exception e10) {
                            Log.d("FLTFirebaseCrashlytics", "Could not read ELF build ID from libapp.so", e10);
                            return null;
                        } catch (OutOfMemoryError e11) {
                            Log.d("FLTFirebaseCrashlytics", "Could not read ELF build ID from libapp.so", e11);
                            return null;
                        }
                    }
                    Unit unit = Unit.f31176a;
                }
            }
            return ElfBuildIdReader.cachedBuildIdValue;
        }

        public final void clearCachedBuildId() {
            synchronized (ElfBuildIdReader.cachedBuildIdLock) {
                ElfBuildIdReader.cachedBuildIdValue = null;
                ElfBuildIdReader.isCachedBuildIdRead = false;
                Unit unit = Unit.f31176a;
            }
        }

        @Nullable
        public final String readBuildId(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                return readBuildIdOrThrow(context);
            } catch (Exception e10) {
                Log.d("FLTFirebaseCrashlytics", "Could not read ELF build ID from libapp.so", e10);
                return null;
            } catch (OutOfMemoryError e11) {
                Log.d("FLTFirebaseCrashlytics", "Could not read ELF build ID from libapp.so", e11);
                return null;
            }
        }

        @NotNull
        public final ParseResult readBuildIdFromBytes(@NotNull byte[] data) {
            boolean z10;
            ByteOrder byteOrder;
            long j10;
            int i10;
            int i11;
            int i12;
            long j11;
            long j12;
            long j13;
            long j14;
            int i13;
            Intrinsics.checkNotNullParameter(data, "data");
            if (data.length < ElfBuildIdReader.ELF32_HEADER_BYTES) {
                return new ParseResult(null, ElfBuildIdReader.ELF32_HEADER_BYTES);
            }
            int length = ElfBuildIdReader.ELF_MAGIC.length;
            for (int i14 = 0; i14 < length; i14++) {
                if (data[i14] != ElfBuildIdReader.ELF_MAGIC[i14]) {
                    return ParseResult.NOT_FOUND;
                }
            }
            int i15 = 4;
            int i16 = data[4] & 255;
            if (i16 == 1) {
                z10 = false;
            } else {
                if (i16 != 2) {
                    return ParseResult.NOT_FOUND;
                }
                if (data.length < 64) {
                    return new ParseResult(null, 64);
                }
                z10 = true;
            }
            int i17 = data[5] & 255;
            if (i17 == 1) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            } else {
                if (i17 != 2) {
                    return ParseResult.NOT_FOUND;
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            }
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(data).order(byteOrder);
            if (z10) {
                j10 = byteBufferOrder.getLong(32);
                i12 = byteBufferOrder.getShort(54) & 65535;
                i11 = ElfBuildIdReader.ELF64_PHDR_MIN_BYTES;
                i10 = 65535 & byteBufferOrder.getShort(ElfBuildIdReader.ELF64_PHDR_MIN_BYTES);
            } else {
                j10 = ((long) byteBufferOrder.getInt(28)) & KeyboardMap.kValueMask;
                int i18 = byteBufferOrder.getShort(42) & 65535;
                i10 = 65535 & byteBufferOrder.getShort(44);
                i11 = 32;
                i12 = i18;
            }
            if (j10 <= 0 || i12 < i11 || i10 <= 0) {
                return ParseResult.NOT_FOUND;
            }
            long j15 = i12;
            long j16 = ((long) i10) * j15;
            if (j10 > Long.MAX_VALUE - j16) {
                return ParseResult.NOT_FOUND;
            }
            long j17 = j16 + j10;
            boolean z11 = z10;
            if (j17 > data.length) {
                return new ParseResult(null, saturateToInt(j17));
            }
            int i19 = 0;
            int i20 = 0;
            while (i19 < i10) {
                long j18 = (((long) i19) * j15) + j10;
                if (j18 > 2147483647L) {
                    return ParseResult.NOT_FOUND;
                }
                int i21 = (int) j18;
                if (byteBufferOrder.getInt(i21) != i15) {
                    j14 = j15;
                    i13 = i10;
                } else {
                    if (z11) {
                        j12 = byteBufferOrder.getLong(i21 + 8);
                        j11 = byteBufferOrder.getLong(i21 + 32);
                        j13 = 0;
                    } else {
                        long j19 = ((long) byteBufferOrder.getInt(i21 + 4)) & KeyboardMap.kValueMask;
                        j11 = ((long) byteBufferOrder.getInt(i21 + 16)) & KeyboardMap.kValueMask;
                        j12 = j19;
                        j13 = 0;
                    }
                    if (j12 < j13 || j11 <= j13 || j12 > Long.MAX_VALUE - j11) {
                        j14 = j15;
                        i13 = i10;
                    } else {
                        i13 = i10;
                        long j20 = j12 + j11;
                        j14 = j15;
                        if (j20 > data.length) {
                            int iSaturateToInt = saturateToInt(j20);
                            if (i20 == 0 || iSaturateToInt < i20) {
                                i20 = iSaturateToInt;
                            }
                        } else {
                            String strFindGnuBuildIdInBuffer = findGnuBuildIdInBuffer(byteBufferOrder, (int) j12, (int) j11);
                            if (strFindGnuBuildIdInBuffer != null) {
                                return new ParseResult(strFindGnuBuildIdInBuffer, 0);
                            }
                        }
                    }
                }
                i19++;
                i10 = i13;
                j15 = j14;
                i15 = 4;
            }
            return i20 == 0 ? ParseResult.NOT_FOUND : new ParseResult(null, i20);
        }

        @Nullable
        public final String readBuildIdFromSource(@NotNull StreamSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            int i10 = 4096;
            while (true) {
                InputStream inputStreamOpen = source.open();
                try {
                    byte[] prefix = ElfBuildIdReader.INSTANCE.readPrefix(inputStreamOpen, i10);
                    c.a(inputStreamOpen, null);
                    ParseResult buildIdFromBytes = readBuildIdFromBytes(prefix);
                    String str = buildIdFromBytes.buildId;
                    if (str != null) {
                        return str;
                    }
                    int i11 = buildIdFromBytes.bytesNeeded;
                    if (i11 <= prefix.length || prefix.length < i10) {
                        return null;
                    }
                    if (i11 > ElfBuildIdReader.MAX_PREFIX_BYTES) {
                        Log.w("FLTFirebaseCrashlytics", "The ELF build ID of libapp.so lies beyond the first 262144 bytes; Crashlytics may not match symbols for this build.");
                        return null;
                    }
                    i10 = i11;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.a(inputStreamOpen, th);
                        throw th2;
                    }
                }
            }
        }

        @Nullable
        public final String readBuildIdFromZip(@NotNull String apkPath, @NotNull String[] abis) {
            int i10 = 0;
            Intrinsics.checkNotNullParameter(apkPath, "apkPath");
            Intrinsics.checkNotNullParameter(abis, "abis");
            ZipFile zipFile = new ZipFile(apkPath);
            try {
                for (String str : abis) {
                    ZipEntry entry = zipFile.getEntry("lib/" + str + "/libapp.so");
                    if (entry != null) {
                        String buildIdFromSource = ElfBuildIdReader.INSTANCE.readBuildIdFromSource(new a(i10, zipFile, entry));
                        c.a(zipFile, null);
                        return buildIdFromSource;
                    }
                }
                Unit unit = Unit.f31176a;
                c.a(zipFile, null);
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.a(zipFile, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ElfBuildIdReader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/ElfBuildIdReader$ParseResult;", "", Constants.BUILD_ID, "", "bytesNeeded", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ParseResult {

        @NotNull
        public static final ParseResult NOT_FOUND = new ParseResult(null, 0);

        @Nullable
        public final String buildId;
        public final int bytesNeeded;

        public ParseResult(@Nullable String str, int i10) {
            this.buildId = str;
            this.bytesNeeded = i10;
        }
    }

    /* JADX INFO: compiled from: ElfBuildIdReader.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lio/flutter/plugins/firebase/crashlytics/ElfBuildIdReader$StreamSource;", "", "open", "Ljava/io/InputStream;", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface StreamSource {
        @NotNull
        InputStream open();
    }

    private ElfBuildIdReader() {
    }

    @Nullable
    public static final String cachedBuildId(@NotNull Context context) {
        return INSTANCE.cachedBuildId(context);
    }

    public static final void clearCachedBuildId() {
        INSTANCE.clearCachedBuildId();
    }

    @Nullable
    public static final String readBuildId(@NotNull Context context) {
        return INSTANCE.readBuildId(context);
    }

    @NotNull
    public static final ParseResult readBuildIdFromBytes(@NotNull byte[] bArr) {
        return INSTANCE.readBuildIdFromBytes(bArr);
    }

    @Nullable
    public static final String readBuildIdFromSource(@NotNull StreamSource streamSource) {
        return INSTANCE.readBuildIdFromSource(streamSource);
    }

    @Nullable
    public static final String readBuildIdFromZip(@NotNull String str, @NotNull String[] strArr) {
        return INSTANCE.readBuildIdFromZip(str, strArr);
    }
}
