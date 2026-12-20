package p174kotlin.text;

import com.medallia.digital.mobilesdk.C2606t1;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UStrings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {
    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    public static final byte a(@NotNull String str) {
        UByte uByteA;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntC = c(str);
        if (uIntC != null) {
            int i10 = uIntC.f10369a;
            if (Integer.compareUnsigned(i10, C2606t1.f25309c) > 0) {
                uByteA = null;
            } else {
                uByteA = UByte.a((byte) i10);
            }
        } else {
            uByteA = null;
        }
        if (uByteA != null) {
            return uByteA.f10364a;
        }
        StringsKt__StringNumberConversionsKt.f(str);
        throw null;
    }

    public static final int b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntC = c(str);
        if (uIntC != null) {
            return uIntC.f10369a;
        }
        StringsKt__StringNumberConversionsKt.f(str);
        throw null;
    }

    @Nullable
    public static final UInt c(@NotNull String str) {
        int i10;
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.f(cCharAt, 48) >= 0) {
            i10 = 0;
        } else {
            if (length == 1 || cCharAt != '+') {
                return null;
            }
            i10 = 1;
        }
        UInt.a aVar = UInt.f10368b;
        int iDivideUnsigned = 119304647;
        while (i10 < length) {
            int iDigit = Character.digit((int) str.charAt(i10), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i11, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                    if (Integer.compareUnsigned(i11, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int i12 = i11 * 10;
            int i13 = iDigit + i12;
            if (Integer.compareUnsigned(i13, i12) < 0) {
                return null;
            }
            i10++;
            i11 = i13;
        }
        return UInt.a(i11);
    }

    public static final long d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ULong uLongE = e(str);
        if (uLongE != null) {
            return uLongE.f10374a;
        }
        StringsKt__StringNumberConversionsKt.f(str);
        throw null;
    }

    @Nullable
    public static final ULong e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.f(cCharAt, 48) < 0) {
            if (length == 1 || cCharAt != '+') {
                return null;
            }
            i10 = 1;
        }
        long j10 = 10;
        ULong.a aVar = ULong.f10373b;
        long j11 = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i10 < length) {
            int iDigit = Character.digit((int) str.charAt(i10), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j11, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, j10);
                if (Long.compareUnsigned(j11, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j12 = j11 * j10;
            UInt.a aVar2 = UInt.f10368b;
            long j13 = (((long) iDigit) & KeyboardMap.kValueMask) + j12;
            if (Long.compareUnsigned(j13, j12) < 0) {
                return null;
            }
            i10++;
            j11 = j13;
        }
        return ULong.a(j11);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    public static final short f(@NotNull String str) {
        UShort uShortA;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntC = c(str);
        if (uIntC != null) {
            int i10 = uIntC.f10369a;
            if (Integer.compareUnsigned(i10, Settings.DEFAULT_INITIAL_WINDOW_SIZE) > 0) {
                uShortA = null;
            } else {
                uShortA = UShort.a((short) i10);
            }
        } else {
            uShortA = null;
        }
        if (uShortA != null) {
            return uShortA.f10329a;
        }
        StringsKt__StringNumberConversionsKt.f(str);
        throw null;
    }
}
