package okhttp3.internal.url;

import g5.r;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.text.d;
import kotlin.text.l;
import okhttp3.internal._UtilCommonKt;
import okio.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class _UrlKt {

    @NotNull
    public static final String FORM_ENCODE_SET = " !\"#$&'()+,/:;<=>?@[\\]^`{|}~";

    @NotNull
    public static final String FRAGMENT_ENCODE_SET = "";

    @NotNull
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";

    @NotNull
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    @NotNull
    public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";

    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";

    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";

    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";

    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";

    @NotNull
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";

    @NotNull
    public static final String QUERY_ENCODE_SET = " \"'<>#";

    @NotNull
    public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";

    @NotNull
    public static final String canonicalize(@NotNull String str, int i6, int i7, @NotNull String str2, boolean z6, boolean z7, boolean z8, boolean z9) {
        h.f(str, "<this>");
        h.f(str2, "encodeSet");
        return canonicalizeWithCharset$default(str, i6, i7, str2, z6, z7, z8, z9, null, 128, null);
    }

    public static /* synthetic */ String canonicalize$default(String str, int i6, int i7, String str2, boolean z6, boolean z7, boolean z8, boolean z9, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        if ((i8 & 8) != 0) {
            z6 = false;
        }
        if ((i8 & 16) != 0) {
            z7 = false;
        }
        if ((i8 & 32) != 0) {
            z8 = false;
        }
        if ((i8 & 64) != 0) {
            z9 = false;
        }
        return canonicalize(str, i6, i7, str2, z6, z7, z8, z9);
    }

    @NotNull
    public static final String canonicalizeWithCharset(@NotNull String str, int i6, int i7, @NotNull String str2, boolean z6, boolean z7, boolean z8, boolean z9, @Nullable Charset charset) {
        h.f(str, "<this>");
        h.f(str2, "encodeSet");
        int i8 = i6;
        while (i8 < i7) {
            int codePointAt = str.codePointAt(i8);
            if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || z9) && !l.G(str2, (char) codePointAt, false, 2, null) && ((codePointAt != 37 || (z6 && (!z7 || isPercentEncoded(str, i8, i7)))) && (codePointAt != 43 || !z8)))) {
                i8 += Character.charCount(codePointAt);
            } else {
                e eVar = new e();
                eVar.N(str, i6, i8);
                writeCanonicalized(eVar, str, i8, i7, str2, z6, z7, z8, z9, charset);
                return eVar.w0();
            }
        }
        String substring = str.substring(i6, i7);
        h.e(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ String canonicalizeWithCharset$default(String str, int i6, int i7, String str2, boolean z6, boolean z7, boolean z8, boolean z9, Charset charset, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        if ((i8 & 8) != 0) {
            z6 = false;
        }
        if ((i8 & 16) != 0) {
            z7 = false;
        }
        if ((i8 & 32) != 0) {
            z8 = false;
        }
        if ((i8 & 64) != 0) {
            z9 = false;
        }
        if ((i8 & 128) != 0) {
            charset = null;
        }
        return canonicalizeWithCharset(str, i6, i7, str2, z6, z7, z8, z9, charset);
    }

    @NotNull
    public static final char[] getHEX_DIGITS() {
        return HEX_DIGITS;
    }

    public static final boolean isPercentEncoded(@NotNull String str, int i6, int i7) {
        h.f(str, "<this>");
        int i8 = i6 + 2;
        if (i8 < i7 && str.charAt(i6) == '%' && _UtilCommonKt.parseHexDigit(str.charAt(i6 + 1)) != -1 && _UtilCommonKt.parseHexDigit(str.charAt(i8)) != -1) {
            return true;
        }
        return false;
    }

    @NotNull
    public static final String percentDecode(@NotNull String str, int i6, int i7, boolean z6) {
        h.f(str, "<this>");
        for (int i8 = i6; i8 < i7; i8++) {
            char charAt = str.charAt(i8);
            if (charAt == '%' || (charAt == '+' && z6)) {
                e eVar = new e();
                eVar.N(str, i6, i8);
                writePercentDecoded(eVar, str, i8, i7, z6);
                return eVar.w0();
            }
        }
        String substring = str.substring(i6, i7);
        h.e(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ String percentDecode$default(String str, int i6, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        return percentDecode(str, i6, i7, z6);
    }

    public static final void writeCanonicalized(@NotNull e eVar, @NotNull String str, int i6, int i7, @NotNull String str2, boolean z6, boolean z7, boolean z8, boolean z9, @Nullable Charset charset) {
        h.f(eVar, "<this>");
        h.f(str, "input");
        h.f(str2, "encodeSet");
        e eVar2 = null;
        while (i6 < i7) {
            int codePointAt = str.codePointAt(i6);
            if (z6 && (codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                r rVar = r.f11914a;
            } else {
                String str3 = "+";
                if (codePointAt == 32 && str2 == FORM_ENCODE_SET) {
                    eVar.H("+");
                } else if (codePointAt == 43 && z8) {
                    if (!z6) {
                        str3 = "%2B";
                    }
                    eVar.H(str3);
                } else if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || z9) && !l.G(str2, (char) codePointAt, false, 2, null) && (codePointAt != 37 || (z6 && (!z7 || isPercentEncoded(str, i6, i7)))))) {
                    eVar.n(codePointAt);
                } else {
                    if (eVar2 == null) {
                        eVar2 = new e();
                    }
                    if (charset != null && !h.a(charset, d.f13351b)) {
                        eVar2.L0(str, i6, Character.charCount(codePointAt) + i6, charset);
                    } else {
                        eVar2.n(codePointAt);
                    }
                    while (!eVar2.u()) {
                        byte readByte = eVar2.readByte();
                        eVar.writeByte(37);
                        char[] cArr = HEX_DIGITS;
                        eVar.writeByte(cArr[((readByte & 255) >> 4) & 15]);
                        eVar.writeByte(cArr[readByte & 15]);
                    }
                    r rVar2 = r.f11914a;
                }
            }
            i6 += Character.charCount(codePointAt);
        }
    }

    public static final void writePercentDecoded(@NotNull e eVar, @NotNull String str, int i6, int i7, boolean z6) {
        int i8;
        h.f(eVar, "<this>");
        h.f(str, "encoded");
        while (i6 < i7) {
            int codePointAt = str.codePointAt(i6);
            if (codePointAt == 37 && (i8 = i6 + 2) < i7) {
                int parseHexDigit = _UtilCommonKt.parseHexDigit(str.charAt(i6 + 1));
                int parseHexDigit2 = _UtilCommonKt.parseHexDigit(str.charAt(i8));
                if (parseHexDigit != -1 && parseHexDigit2 != -1) {
                    eVar.writeByte((parseHexDigit << 4) + parseHexDigit2);
                    i6 = Character.charCount(codePointAt) + i8;
                }
                eVar.n(codePointAt);
                i6 += Character.charCount(codePointAt);
            } else {
                if (codePointAt == 43 && z6) {
                    eVar.writeByte(32);
                    i6++;
                }
                eVar.n(codePointAt);
                i6 += Character.charCount(codePointAt);
            }
        }
    }
}
