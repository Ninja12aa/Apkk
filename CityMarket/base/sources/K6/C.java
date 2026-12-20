package K6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2321s1;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.medallia.digital.mobilesdk.W0;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import okhttp3.internal.http2.Http2;
import okio.Utf8;
import p174kotlin.collections.IntIterator;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;
import p174kotlin.text.StringsKt;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static A f4199a;

    public static HttpsURLConnection a(Context context, String str, String str2) throws IOException {
        String str3;
        String strO;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
            Logger.w("URLConnectionHelper", "urlConnection is not an instance of HttpsURLConnection");
            return null;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        try {
            httpsURLConnection.setSSLSocketFactory(G8.a.a(context));
            httpsURLConnection.setHostnameVerifier(G8.a.f2425a);
        } catch (IllegalArgumentException unused) {
            Logger.w("URLConnectionHelper", "init https ssl socket failed.");
        }
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setReadTimeout(10000);
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setUseCaches(false);
        if (context == null) {
            Locale locale = Locale.ROOT;
            strO = "NetworkKit-grs/8.0.1.304";
        } else {
            String packageName = (ContextHolder.getAppContext() == null ? context : ContextHolder.getAppContext()).getPackageName();
            if (ContextHolder.getAppContext() != null) {
                context = ContextHolder.getAppContext();
            }
            try {
                str3 = context.getPackageManager().getPackageInfo(context.getPackageName(), Http2.INITIAL_MAX_FRAME_SIZE).versionName;
            } catch (PackageManager.NameNotFoundException | RuntimeException e10) {
                Logger.w("AgentUtil", "", e10);
                str3 = "";
            }
            String str4 = Build.VERSION.RELEASE;
            String str5 = Build.MODEL;
            Locale locale2 = Locale.ROOT;
            if (TextUtils.isEmpty(str2)) {
                str2 = "no_service_name";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(packageName);
            sb2.append(W0.f24417c);
            sb2.append(str3);
            sb2.append(" (Linux; Android ");
            sb2.append(str4);
            strO = C1443e.o(sb2, "; ", str5, ") NetworkKit-grs/8.0.1.304 ", str2);
        }
        Logger.d("URLConnectionHelper", "request to grs server with a User-Agent header is: ".concat(strO));
        httpsURLConnection.setRequestProperty("User-Agent", strO);
        return httpsURLConnection;
    }

    public static void b(HttpsURLConnection httpsURLConnection, String str) throws Throwable {
        OutputStream outputStream;
        if (str == null) {
            Logger.i("URLConnectionHelper", "sendHttpBody: The Body Data is Null");
            return;
        }
        try {
            outputStream = httpsURLConnection.getOutputStream();
            try {
                outputStream.write(str.getBytes("UTF-8"));
                outputStream.flush();
                IoUtils.closeSecure(outputStream);
            } catch (Throwable th) {
                th = th;
                IoUtils.closeSecure(outputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
    }

    public static p174kotlin.reflect.jvm.internal.impl.name.f c(p174kotlin.reflect.jvm.internal.impl.name.f fVar, String str, String str2, int i10) {
        char cCharAt;
        char cCharAt2;
        Object next;
        boolean z10 = (i10 & 4) != 0;
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if (!fVar.f32400b) {
            String strD = fVar.d();
            Intrinsics.checkNotNullExpressionValue(strD, "getIdentifier(...)");
            if (p174kotlin.text.n.q(strD, str, false) && strD.length() != str.length() && ('a' > (cCharAt = strD.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    StringBuilder sbN = android.support.v4.media.session.c.n(str2);
                    sbN.append(StringsKt.L(strD, str));
                    return p174kotlin.reflect.jvm.internal.impl.name.f.j(sbN.toString());
                }
                if (!z10) {
                    return fVar;
                }
                String strL = StringsKt.L(strD, str);
                Intrinsics.checkNotNullParameter(strL, "<this>");
                if (strL.length() != 0 && p189le.a.b(0, strL)) {
                    if (strL.length() == 1 || !p189le.a.b(1, strL)) {
                        Intrinsics.checkNotNullParameter(strL, "<this>");
                        if (strL.length() != 0 && 'A' <= (cCharAt2 = strL.charAt(0)) && cCharAt2 < '[') {
                            char lowerCase = Character.toLowerCase(cCharAt2);
                            String strSubstring = strL.substring(1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            strL = lowerCase + strSubstring;
                        }
                    } else {
                        Intrinsics.checkNotNullParameter(strL, "<this>");
                        Iterator<Integer> it = new IntRange(0, strL.length() - 1).iterator();
                        do {
                            if (!((p299sd.a) it).f35960c) {
                                next = null;
                                break;
                            }
                            next = ((IntIterator) it).next();
                        } while (p189le.a.b(((Number) next).intValue(), strL));
                        Integer num = (Integer) next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            StringBuilder sb2 = new StringBuilder();
                            String strSubstring2 = strL.substring(0, iIntValue);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            sb2.append(p189le.a.c(strSubstring2));
                            String strSubstring3 = strL.substring(iIntValue);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            sb2.append(strSubstring3);
                            strL = sb2.toString();
                        } else {
                            strL = p189le.a.c(strL);
                        }
                    }
                }
                if (p174kotlin.reflect.jvm.internal.impl.name.f.k(strL)) {
                    return p174kotlin.reflect.jvm.internal.impl.name.f.j(strL);
                }
            }
        }
        return null;
    }

    public static int d(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            default:
                return 0;
        }
    }

    public static /* bridge */ /* synthetic */ void e(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws C2321s1 {
        if (!k(b11)) {
            if ((((b11 + 112) + (b10 << 28)) >> 30) == 0 && !k(b12) && !k(b13)) {
                int i11 = ((b10 & 7) << 18) | ((b11 & Utf8.REPLACEMENT_BYTE) << 12) | ((b12 & Utf8.REPLACEMENT_BYTE) << 6) | (b13 & Utf8.REPLACEMENT_BYTE);
                cArr[i10] = (char) ((i11 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                cArr[i10 + 1] = (char) ((i11 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                return;
            }
        }
        throw new C2321s1("Protocol message had invalid UTF-8.");
    }

    public static void f(int i10) {
        boolean z10 = true;
        if (i10 != 100 && i10 != 102 && i10 != 104) {
            if (i10 == 105) {
                i10 = 105;
            } else {
                z10 = false;
            }
        }
        C3247p.c(z10, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i10));
    }

    public static String g(int i10) {
        if (i10 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i10 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i10 == 104) {
            return "LOW_POWER";
        }
        if (i10 == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public static /* bridge */ /* synthetic */ void h(byte b10, byte b11, byte b12, char[] cArr, int i10) throws C2321s1 {
        if (!k(b11)) {
            if (b10 != -32) {
                if (b10 != -19) {
                    if (!k(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & Utf8.REPLACEMENT_BYTE) << 6) | (b12 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                } else if (b11 < -96) {
                    b10 = -19;
                    if (!k(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & Utf8.REPLACEMENT_BYTE) << 6) | (b12 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                }
            } else if (b11 >= -96) {
                b10 = -32;
                if (b10 != -19) {
                    if (!k(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & Utf8.REPLACEMENT_BYTE) << 6) | (b12 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                } else if (b11 < -96) {
                    b10 = -19;
                    if (!k(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & Utf8.REPLACEMENT_BYTE) << 6) | (b12 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                }
            }
        }
        throw new C2321s1("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void i(byte b10, byte b11, char[] cArr, int i10) throws C2321s1 {
        if (b10 < -62 || k(b11)) {
            throw new C2321s1("Protocol message had invalid UTF-8.");
        }
        cArr[i10] = (char) (((b10 & 31) << 6) | (b11 & Utf8.REPLACEMENT_BYTE));
    }

    public static /* bridge */ /* synthetic */ boolean j(byte b10) {
        return b10 >= 0;
    }

    public static boolean k(byte b10) {
        return b10 > -65;
    }
}
