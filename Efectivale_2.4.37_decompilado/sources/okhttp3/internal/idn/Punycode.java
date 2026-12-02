package okhttp3.internal.idn;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.a;
import kotlin.text.l;
import okio.e;
import okio.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;
import v5.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class Punycode {
    private static final int BASE = 36;
    private static final int DAMP = 700;
    private static final int INITIAL_BIAS = 72;
    private static final int INITIAL_N = 128;
    private static final int SKEW = 38;
    private static final int TMAX = 26;
    private static final int TMIN = 1;

    @NotNull
    public static final Punycode INSTANCE = new Punycode();

    @NotNull
    private static final String PREFIX_STRING = "xn--";

    @NotNull
    private static final f PREFIX = f.f14177g.d("xn--");

    private Punycode() {
    }

    private final int adapt(int i6, int i7, boolean z6) {
        int i8;
        if (z6) {
            i8 = i6 / DAMP;
        } else {
            i8 = i6 / 2;
        }
        int i9 = i8 + (i8 / i7);
        int i10 = 0;
        while (i9 > 455) {
            i9 /= 35;
            i10 += 36;
        }
        return i10 + ((i9 * 36) / (i9 + 38));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [char] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    private final List<Integer> codePoints(String str, int i6, int i7) {
        char c7;
        ArrayList arrayList = new ArrayList();
        while (i6 < i7) {
            int charAt = str.charAt(i6);
            if (a.e(charAt)) {
                int i8 = i6 + 1;
                if (i8 < i7) {
                    c7 = str.charAt(i8);
                } else {
                    c7 = 0;
                }
                if (!Character.isLowSurrogate(charAt) && Character.isLowSurrogate(c7)) {
                    charAt = 65536 + (((charAt & 1023) << 10) | (c7 & 1023));
                    i6 = i8;
                } else {
                    charAt = 63;
                }
            }
            arrayList.add(Integer.valueOf(charAt));
            i6++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List, java.util.Collection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean] */
    private final boolean decodeLabel(String str, int i6, int i7, e eVar) {
        int i8;
        boolean z6;
        int i9;
        int i10;
        int i11 = 1;
        if (!l.t(str, i6, PREFIX_STRING, 0, 4, true)) {
            eVar.N(str, i6, i7);
            return true;
        }
        int i12 = i6 + 4;
        ?? arrayList = new ArrayList();
        int X = l.X(str, '-', i7, false, 4, null);
        char c7 = '0';
        char c8 = '[';
        char c9 = '{';
        boolean z7 = false;
        if (X >= i12) {
            while (i12 < X) {
                int i13 = i12 + 1;
                char charAt = str.charAt(i12);
                if (('a' > charAt || charAt >= '{') && (('A' > charAt || charAt >= '[') && (('0' > charAt || charAt >= ':') && charAt != '-'))) {
                    return false;
                }
                arrayList.add(Integer.valueOf(charAt));
                i12 = i13;
            }
            i12++;
        }
        int i14 = 128;
        int i15 = 72;
        int i16 = 0;
        while (i12 < i7) {
            int i17 = i11;
            boolean z8 = z7;
            v5.a h6 = d.h(d.i(36, Integer.MAX_VALUE), 36);
            int a7 = h6.a();
            int b7 = h6.b();
            int c10 = h6.c();
            if ((c10 > 0 && a7 <= b7) || (c10 < 0 && b7 <= a7)) {
                i8 = i16;
                int i18 = i17;
                while (i12 != i7) {
                    int i19 = i12 + 1;
                    char charAt2 = str.charAt(i12);
                    if ('a' <= charAt2 && charAt2 < c9) {
                        i9 = charAt2 - 'a';
                    } else if ('A' <= charAt2 && charAt2 < c8) {
                        i9 = charAt2 - 'A';
                    } else {
                        if (c7 > charAt2 || charAt2 >= ':') {
                            return z8;
                        }
                        i9 = charAt2 - 22;
                    }
                    int i20 = i18;
                    int i21 = i9 * i20;
                    int i22 = i8;
                    if (i22 > Integer.MAX_VALUE - i21) {
                        return z8;
                    }
                    i8 = i22 + i21;
                    if (a7 <= i15) {
                        i10 = i17;
                    } else if (a7 >= i15 + 26) {
                        i10 = 26;
                    } else {
                        i10 = a7 - i15;
                    }
                    if (i9 >= i10) {
                        int i23 = 36 - i10;
                        if (i20 > Integer.MAX_VALUE / i23) {
                            return z8;
                        }
                        i18 = i20 * i23;
                        if (a7 != b7) {
                            a7 += c10;
                            i12 = i19;
                            c7 = '0';
                            c8 = '[';
                            c9 = '{';
                        }
                    }
                    i12 = i19;
                }
                return z8;
            }
            i8 = i16;
            int i24 = i8 - i16;
            int size = arrayList.size() + 1;
            if (i16 == 0) {
                z6 = i17;
            } else {
                z6 = z8;
            }
            i15 = adapt(i24, size, z6);
            int size2 = i8 / (arrayList.size() + 1);
            if (i14 > Integer.MAX_VALUE - size2) {
                return z8;
            }
            i14 += size2;
            int size3 = i8 % (arrayList.size() + 1);
            if (i14 > 1114111) {
                return z8;
            }
            arrayList.add(size3, Integer.valueOf(i14));
            i16 = size3 + 1;
            z7 = z8;
            i11 = i17;
            c7 = '0';
            c8 = '[';
            c9 = '{';
        }
        ?? r16 = i11;
        int size4 = arrayList.size();
        for (?? r13 = z7; r13 < size4; r13++) {
            eVar.n(((Number) arrayList.get(r13)).intValue());
        }
        return r16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean encodeLabel(String str, int i6, int i7, e eVar) {
        int i8;
        int i9;
        int i10;
        boolean z6;
        int i11 = 1;
        if (!requiresEncode(str, i6, i7)) {
            eVar.N(str, i6, i7);
            return true;
        }
        eVar.e0(PREFIX);
        List<Integer> codePoints = codePoints(str, i6, i7);
        Iterator<Integer> it = codePoints.iterator();
        int i12 = 0;
        while (true) {
            i8 = 128;
            if (!it.hasNext()) {
                break;
            }
            int intValue = it.next().intValue();
            if (intValue < 128) {
                eVar.writeByte(intValue);
                i12++;
            }
        }
        if (i12 > 0) {
            eVar.writeByte(45);
        }
        int i13 = 72;
        int i14 = 0;
        int i15 = i12;
        while (i15 < codePoints.size()) {
            Iterator<T> it2 = codePoints.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    int intValue2 = ((Number) next).intValue();
                    if (intValue2 < i8) {
                        intValue2 = Integer.MAX_VALUE;
                    }
                    do {
                        Object next2 = it2.next();
                        int intValue3 = ((Number) next2).intValue();
                        if (intValue3 < i8) {
                            intValue3 = Integer.MAX_VALUE;
                        }
                        if (intValue2 > intValue3) {
                            next = next2;
                            intValue2 = intValue3;
                        }
                    } while (it2.hasNext());
                }
                int intValue4 = ((Number) next).intValue();
                int i16 = (intValue4 - i8) * (i15 + 1);
                if (i14 > Integer.MAX_VALUE - i16) {
                    return false;
                }
                int i17 = i14 + i16;
                Iterator<Integer> it3 = codePoints.iterator();
                while (it3.hasNext()) {
                    int intValue5 = it3.next().intValue();
                    if (intValue5 < intValue4) {
                        if (i17 == Integer.MAX_VALUE) {
                            return false;
                        }
                        i17++;
                    } else if (intValue5 == intValue4) {
                        v5.a h6 = d.h(d.i(36, Integer.MAX_VALUE), 36);
                        int a7 = h6.a();
                        int b7 = h6.b();
                        int c7 = h6.c();
                        if ((c7 > 0 && a7 <= b7) || (c7 < 0 && b7 <= a7)) {
                            i10 = i17;
                            while (true) {
                                if (a7 <= i13) {
                                    i9 = i11;
                                } else {
                                    i9 = i11;
                                    if (a7 >= i13 + 26) {
                                        i11 = 26;
                                    } else {
                                        i11 = a7 - i13;
                                    }
                                }
                                if (i10 < i11) {
                                    break;
                                }
                                int i18 = i10 - i11;
                                int i19 = 36 - i11;
                                eVar.writeByte(getPunycodeDigit(i11 + (i18 % i19)));
                                i10 = i18 / i19;
                                if (a7 == b7) {
                                    break;
                                }
                                a7 += c7;
                                i11 = i9;
                            }
                        } else {
                            i9 = i11;
                            i10 = i17;
                        }
                        eVar.writeByte(getPunycodeDigit(i10));
                        int i20 = i15 + 1;
                        if (i15 == i12) {
                            z6 = i9;
                        } else {
                            z6 = false;
                        }
                        i13 = adapt(i17, i20, z6);
                        i15 = i20;
                        i17 = 0;
                        i11 = i9;
                    }
                }
                i14 = i17 + 1;
                i8 = intValue4 + 1;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i11;
    }

    private final int getPunycodeDigit(int i6) {
        if (i6 < 26) {
            return i6 + 97;
        }
        if (i6 < 36) {
            return i6 + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i6).toString());
    }

    private final boolean requiresEncode(String str, int i6, int i7) {
        while (i6 < i7) {
            if (str.charAt(i6) >= 128) {
                return true;
            }
            i6++;
        }
        return false;
    }

    @Nullable
    public final String decode(@NotNull String str) {
        h.f(str, "string");
        int length = str.length();
        e eVar = new e();
        int i6 = 0;
        while (i6 < length) {
            String str2 = str;
            int R = l.R(str2, '.', i6, false, 4, null);
            if (R == -1) {
                R = length;
            }
            if (!decodeLabel(str2, i6, R, eVar)) {
                return null;
            }
            if (R >= length) {
                break;
            }
            eVar.writeByte(46);
            i6 = R + 1;
            str = str2;
        }
        return eVar.w0();
    }

    @Nullable
    public final String encode(@NotNull String str) {
        h.f(str, "string");
        int length = str.length();
        e eVar = new e();
        int i6 = 0;
        while (i6 < length) {
            String str2 = str;
            int R = l.R(str2, '.', i6, false, 4, null);
            if (R == -1) {
                R = length;
            }
            if (!encodeLabel(str2, i6, R, eVar)) {
                return null;
            }
            if (R >= length) {
                break;
            }
            eVar.writeByte(46);
            i6 = R + 1;
            str = str2;
        }
        return eVar.w0();
    }

    @NotNull
    public final f getPREFIX() {
        return PREFIX;
    }

    @NotNull
    public final String getPREFIX_STRING() {
        return PREFIX_STRING;
    }
}
