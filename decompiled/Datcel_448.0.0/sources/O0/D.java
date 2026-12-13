package O0;

import android.net.Uri;
import java.util.Arrays;
import v0.C1342E;
import x4.AbstractC1444E;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final long f4783a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4784b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f4785c;

    public D(int i9, long j9, Uri uri) {
        this.f4783a = j9;
        this.f4784b = i9;
        this.f4785c = uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099 A[Catch: Exception -> 0x0063, TRY_LEAVE, TryCatch #0 {Exception -> 0x0063, blocks: (B:7:0x0034, B:20:0x0085, B:25:0x008e, B:26:0x0093, B:29:0x0094, B:30:0x0099, B:31:0x0059, B:34:0x0065, B:37:0x0070), top: B:6:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i0 a(Uri uri, String str) {
        char c3;
        AbstractC1484t.d(4, "initialCapacity");
        Object[] objArr = new Object[4];
        String str2 = AbstractC1527v.f17731a;
        int i9 = -1;
        String[] split = str.split(",", -1);
        int length = split.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str3 = split[i10];
            String[] split2 = str3.split(";", i9);
            int length2 = split2.length;
            int i12 = i9;
            long j9 = -9223372036854775807L;
            int i13 = 0;
            Uri uri2 = null;
            while (i13 < length2) {
                String str4 = split2[i13];
                try {
                    String[] split3 = str4.split("=", 2);
                    String str5 = split3[0];
                    String str6 = split3[1];
                    String[] strArr = split;
                    int hashCode = str5.hashCode();
                    int i14 = length;
                    if (hashCode == 113759) {
                        if (str5.equals("seq")) {
                            c3 = 1;
                            if (c3 != 0) {
                            }
                            i13++;
                            split = strArr;
                            length = i14;
                        }
                        c3 = 65535;
                        if (c3 != 0) {
                        }
                        i13++;
                        split = strArr;
                        length = i14;
                    } else if (hashCode != 116079) {
                        if (hashCode == 1524180539 && str5.equals("rtptime")) {
                            c3 = 2;
                            if (c3 != 0) {
                                uri2 = b(uri, str6);
                            } else if (c3 == 1) {
                                i12 = Integer.parseInt(str6);
                            } else {
                                if (c3 != 2) {
                                    throw C1342E.b(str5, null);
                                }
                                j9 = Long.parseLong(str6);
                            }
                            i13++;
                            split = strArr;
                            length = i14;
                        }
                        c3 = 65535;
                        if (c3 != 0) {
                        }
                        i13++;
                        split = strArr;
                        length = i14;
                    } else {
                        if (str5.equals("url")) {
                            c3 = 0;
                            if (c3 != 0) {
                            }
                            i13++;
                            split = strArr;
                            length = i14;
                        }
                        c3 = 65535;
                        if (c3 != 0) {
                        }
                        i13++;
                        split = strArr;
                        length = i14;
                    }
                } catch (Exception e9) {
                    throw C1342E.b(str4, e9);
                }
                throw C1342E.b(str4, e9);
            }
            String[] strArr2 = split;
            int i15 = length;
            if (uri2 == null || uri2.getScheme() == null || (i12 == -1 && j9 == -9223372036854775807L)) {
                throw C1342E.b(str3, null);
            }
            D d4 = new D(i12, j9, uri2);
            int i16 = i11 + 1;
            int e10 = AbstractC1444E.e(objArr.length, i16);
            if (e10 > objArr.length) {
                objArr = Arrays.copyOf(objArr, e10);
            }
            objArr[i11] = d4;
            i10++;
            i9 = -1;
            i11 = i16;
            split = strArr2;
            length = i15;
        }
        return AbstractC1451L.B(i11, objArr);
    }

    public static Uri b(Uri uri, String str) {
        String scheme = uri.getScheme();
        scheme.getClass();
        AbstractC1506a.c(scheme.equals("rtsp"));
        Uri parse = Uri.parse(str);
        if (parse.isAbsolute()) {
            return parse;
        }
        Uri parse2 = Uri.parse("rtsp://" + str);
        String uri2 = uri.toString();
        String host = parse2.getHost();
        host.getClass();
        return host.equals(uri.getHost()) ? parse2 : uri2.endsWith("/") ? AbstractC1506a.y(uri2, str) : AbstractC1506a.y(uri2.concat("/"), str);
    }
}
