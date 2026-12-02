package okhttp3.internal;

import a6.c;
import a6.t;
import kotlin.Metadata;
import kotlin.text.l;
import kotlin.time.a;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class _CacheControlCommonKt {
    @NotNull
    public static final a6.c commonBuild(@NotNull c.a aVar) {
        h.f(aVar, "<this>");
        return new a6.c(aVar.f(), aVar.g(), aVar.c(), -1, false, false, false, aVar.d(), aVar.e(), aVar.i(), aVar.h(), aVar.b(), null);
    }

    public static final int commonClampToInt(long j6) {
        if (j6 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j6;
    }

    @NotNull
    public static final a6.c commonForceCache(@NotNull c.b bVar) {
        h.f(bVar, "<this>");
        c.a l6 = new c.a().l();
        a.C0147a c0147a = kotlin.time.a.f13390b;
        return l6.j(kotlin.time.c.d(Integer.MAX_VALUE, kotlin.time.d.f13399h)).a();
    }

    @NotNull
    public static final a6.c commonForceNetwork(@NotNull c.b bVar) {
        h.f(bVar, "<this>");
        return new c.a().k().a();
    }

    @NotNull
    public static final c.a commonImmutable(@NotNull c.a aVar) {
        h.f(aVar, "<this>");
        aVar.m(true);
        return aVar;
    }

    @NotNull
    public static final c.a commonNoCache(@NotNull c.a aVar) {
        h.f(aVar, "<this>");
        aVar.n(true);
        return aVar;
    }

    @NotNull
    public static final c.a commonNoStore(@NotNull c.a aVar) {
        h.f(aVar, "<this>");
        aVar.o(true);
        return aVar;
    }

    @NotNull
    public static final c.a commonNoTransform(@NotNull c.a aVar) {
        h.f(aVar, "<this>");
        aVar.p(true);
        return aVar;
    }

    @NotNull
    public static final c.a commonOnlyIfCached(@NotNull c.a aVar) {
        h.f(aVar, "<this>");
        aVar.q(true);
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ea  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final a6.c commonParse(@NotNull c.b bVar, @NotNull t tVar) {
        String str;
        int i6;
        int i7;
        String str2;
        int i8;
        String str3;
        t tVar2 = tVar;
        h.f(bVar, "<this>");
        h.f(tVar2, "headers");
        int size = tVar2.size();
        boolean z6 = true;
        boolean z7 = true;
        int i9 = 0;
        String str4 = null;
        boolean z8 = false;
        boolean z9 = false;
        int i10 = -1;
        int i11 = -1;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        int i12 = -1;
        int i13 = -1;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        while (i9 < size) {
            String c7 = tVar2.c(i9);
            String f6 = tVar2.f(i9);
            if (l.r(c7, "Cache-Control", z6)) {
                if (str4 == null) {
                    str4 = f6;
                    i6 = 0;
                    while (i6 < f6.length()) {
                        int indexOfElement = indexOfElement(f6, "=,;", i6);
                        String substring = f6.substring(i6, indexOfElement);
                        boolean z16 = z6;
                        h.e(substring, "substring(...)");
                        String obj = l.z0(substring).toString();
                        if (indexOfElement != f6.length()) {
                            i7 = size;
                            if (f6.charAt(indexOfElement) != ',' && f6.charAt(indexOfElement) != ';') {
                                int indexOfNonWhitespace = _UtilCommonKt.indexOfNonWhitespace(f6, indexOfElement + 1);
                                if (indexOfNonWhitespace < f6.length() && f6.charAt(indexOfNonWhitespace) == '\"') {
                                    int i14 = indexOfNonWhitespace + 1;
                                    String str5 = f6;
                                    int R = l.R(str5, '\"', i14, false, 4, null);
                                    str2 = str5;
                                    String substring2 = str2.substring(i14, R);
                                    h.e(substring2, "substring(...)");
                                    i8 = R + 1;
                                    str3 = substring2;
                                } else {
                                    str2 = f6;
                                    i8 = indexOfElement(str2, ",;", indexOfNonWhitespace);
                                    String substring3 = str2.substring(indexOfNonWhitespace, i8);
                                    h.e(substring3, "substring(...)");
                                    str3 = l.z0(substring3).toString();
                                }
                                if (!l.r("no-cache", obj, z16)) {
                                    i6 = i8;
                                    z6 = z16;
                                    z8 = z6;
                                } else if (l.r("no-store", obj, z16)) {
                                    i6 = i8;
                                    z6 = z16;
                                    z9 = z6;
                                } else {
                                    if (l.r("max-age", obj, z16)) {
                                        i10 = _UtilCommonKt.toNonNegativeInt(str3, -1);
                                    } else if (l.r("s-maxage", obj, z16)) {
                                        i11 = _UtilCommonKt.toNonNegativeInt(str3, -1);
                                    } else if (l.r("private", obj, z16)) {
                                        i6 = i8;
                                        z6 = z16;
                                        z10 = z6;
                                    } else if (l.r("public", obj, z16)) {
                                        i6 = i8;
                                        z6 = z16;
                                        z11 = z6;
                                    } else if (l.r("must-revalidate", obj, z16)) {
                                        i6 = i8;
                                        z6 = z16;
                                        z12 = z6;
                                    } else if (l.r("max-stale", obj, z16)) {
                                        i12 = _UtilCommonKt.toNonNegativeInt(str3, Integer.MAX_VALUE);
                                    } else if (l.r("min-fresh", obj, z16)) {
                                        i13 = _UtilCommonKt.toNonNegativeInt(str3, -1);
                                    } else if (l.r("only-if-cached", obj, z16)) {
                                        i6 = i8;
                                        z6 = z16;
                                        z13 = z6;
                                    } else if (l.r("no-transform", obj, z16)) {
                                        i6 = i8;
                                        z6 = z16;
                                        z14 = z6;
                                    } else if (l.r("immutable", obj, z16)) {
                                        i6 = i8;
                                        z6 = z16;
                                        z15 = z6;
                                    }
                                    i6 = i8;
                                    z6 = z16;
                                }
                                f6 = str2;
                                size = i7;
                            }
                        } else {
                            i7 = size;
                        }
                        str2 = f6;
                        i8 = indexOfElement + 1;
                        str3 = null;
                        if (!l.r("no-cache", obj, z16)) {
                        }
                        f6 = str2;
                        size = i7;
                    }
                    i9++;
                    tVar2 = tVar;
                    z6 = z6;
                    size = size;
                }
            } else if (!l.r(c7, "Pragma", z6)) {
                i9++;
                tVar2 = tVar;
                z6 = z6;
                size = size;
            }
            z7 = false;
            i6 = 0;
            while (i6 < f6.length()) {
            }
            i9++;
            tVar2 = tVar;
            z6 = z6;
            size = size;
        }
        if (!z7) {
            str = null;
        } else {
            str = str4;
        }
        return new a6.c(z8, z9, i10, i11, z10, z11, z12, i12, i13, z13, z14, z15, str);
    }

    @NotNull
    public static final String commonToString(@NotNull a6.c cVar) {
        h.f(cVar, "<this>");
        String a7 = cVar.a();
        if (a7 == null) {
            StringBuilder sb = new StringBuilder();
            if (cVar.i()) {
                sb.append("no-cache, ");
            }
            if (cVar.j()) {
                sb.append("no-store, ");
            }
            if (cVar.e() != -1) {
                sb.append("max-age=");
                sb.append(cVar.e());
                sb.append(", ");
            }
            if (cVar.m() != -1) {
                sb.append("s-maxage=");
                sb.append(cVar.m());
                sb.append(", ");
            }
            if (cVar.c()) {
                sb.append("private, ");
            }
            if (cVar.d()) {
                sb.append("public, ");
            }
            if (cVar.h()) {
                sb.append("must-revalidate, ");
            }
            if (cVar.f() != -1) {
                sb.append("max-stale=");
                sb.append(cVar.f());
                sb.append(", ");
            }
            if (cVar.g() != -1) {
                sb.append("min-fresh=");
                sb.append(cVar.g());
                sb.append(", ");
            }
            if (cVar.l()) {
                sb.append("only-if-cached, ");
            }
            if (cVar.k()) {
                sb.append("no-transform, ");
            }
            if (cVar.b()) {
                sb.append("immutable, ");
            }
            if (sb.length() == 0) {
                return "";
            }
            h.e(sb.delete(sb.length() - 2, sb.length()), "delete(...)");
            String sb2 = sb.toString();
            cVar.n(sb2);
            return sb2;
        }
        return a7;
    }

    private static final int indexOfElement(String str, String str2, int i6) {
        int length = str.length();
        while (i6 < length) {
            if (l.G(str2, str.charAt(i6), false, 2, null)) {
                return i6;
            }
            i6++;
        }
        return str.length();
    }

    static /* synthetic */ int indexOfElement$default(String str, String str2, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return indexOfElement(str, str2, i6);
    }
}
