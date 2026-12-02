package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import okhttp3.internal._UtilJvmKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class Http2 {

    @NotNull
    private static final String[] BINARY;
    public static final int FLAG_ACK = 1;
    public static final int FLAG_COMPRESSED = 32;
    public static final int FLAG_END_HEADERS = 4;
    public static final int FLAG_END_PUSH_PROMISE = 4;
    public static final int FLAG_END_STREAM = 1;
    public static final int FLAG_NONE = 0;
    public static final int FLAG_PADDED = 8;
    public static final int FLAG_PRIORITY = 32;
    public static final int INITIAL_MAX_FRAME_SIZE = 16384;
    public static final int TYPE_CONTINUATION = 9;
    public static final int TYPE_DATA = 0;
    public static final int TYPE_GOAWAY = 7;
    public static final int TYPE_HEADERS = 1;
    public static final int TYPE_PING = 6;
    public static final int TYPE_PRIORITY = 2;
    public static final int TYPE_PUSH_PROMISE = 5;
    public static final int TYPE_RST_STREAM = 3;
    public static final int TYPE_SETTINGS = 4;
    public static final int TYPE_WINDOW_UPDATE = 8;

    @NotNull
    public static final Http2 INSTANCE = new Http2();

    @JvmField
    @NotNull
    public static final okio.f CONNECTION_PREFACE = okio.f.f14177g.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    @NotNull
    private static final String[] FRAME_NAMES = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    @NotNull
    private static final String[] FLAGS = new String[64];

    static {
        String[] strArr = new String[256];
        for (int i6 = 0; i6 < 256; i6++) {
            String binaryString = Integer.toBinaryString(i6);
            s5.h.e(binaryString, "toBinaryString(...)");
            strArr[i6] = kotlin.text.l.x(_UtilJvmKt.format("%8s", binaryString), ' ', '0', false, 4, null);
        }
        BINARY = strArr;
        String[] strArr2 = FLAGS;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i7 = iArr[0];
        strArr2[i7 | 8] = strArr2[i7] + "|PADDED";
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i8 = 0; i8 < 3; i8++) {
            int i9 = iArr2[i8];
            int i10 = iArr[0];
            String[] strArr3 = FLAGS;
            int i11 = i10 | i9;
            strArr3[i11] = strArr3[i10] + '|' + strArr3[i9];
            strArr3[i11 | 8] = strArr3[i10] + '|' + strArr3[i9] + "|PADDED";
        }
        int length = FLAGS.length;
        for (int i12 = 0; i12 < length; i12++) {
            String[] strArr4 = FLAGS;
            if (strArr4[i12] == null) {
                strArr4[i12] = BINARY[i12];
            }
        }
    }

    private Http2() {
    }

    @NotNull
    public final String formatFlags(int i6, int i7) {
        String str;
        if (i7 == 0) {
            return "";
        }
        if (i6 != 2 && i6 != 3) {
            if (i6 != 4 && i6 != 6) {
                if (i6 != 7 && i6 != 8) {
                    String[] strArr = FLAGS;
                    if (i7 < strArr.length) {
                        str = strArr[i7];
                        s5.h.c(str);
                    } else {
                        str = BINARY[i7];
                    }
                    String str2 = str;
                    if (i6 == 5 && (i7 & 4) != 0) {
                        return kotlin.text.l.y(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
                    }
                    if (i6 == 0 && (i7 & 32) != 0) {
                        return kotlin.text.l.y(str2, "PRIORITY", "COMPRESSED", false, 4, null);
                    }
                    return str2;
                }
            } else {
                if (i7 == 1) {
                    return "ACK";
                }
                return BINARY[i7];
            }
        }
        return BINARY[i7];
    }

    @NotNull
    public final String formattedType$okhttp(int i6) {
        String[] strArr = FRAME_NAMES;
        if (i6 < strArr.length) {
            return strArr[i6];
        }
        return _UtilJvmKt.format("0x%02x", Integer.valueOf(i6));
    }

    @NotNull
    public final String frameLog(boolean z6, int i6, int i7, int i8, int i9) {
        String str;
        String formattedType$okhttp = formattedType$okhttp(i8);
        String formatFlags = formatFlags(i8, i9);
        if (z6) {
            str = "<<";
        } else {
            str = ">>";
        }
        return _UtilJvmKt.format("%s 0x%08x %5d %-13s %s", str, Integer.valueOf(i6), Integer.valueOf(i7), formattedType$okhttp, formatFlags);
    }

    @NotNull
    public final String frameLogWindowUpdate(boolean z6, int i6, int i7, long j6) {
        String str;
        String formattedType$okhttp = formattedType$okhttp(8);
        if (z6) {
            str = "<<";
        } else {
            str = ">>";
        }
        return _UtilJvmKt.format("%s 0x%08x %5d %-13s %d", str, Integer.valueOf(i6), Integer.valueOf(i7), formattedType$okhttp, Long.valueOf(j6));
    }
}
