package ha;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class j extends i {

    static final class a extends aa.l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        public static final a f28745b = new a();

        a() {
            super(1);
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String j(String str) {
            aa.k.f(str, "line");
            return str;
        }
    }

    static final class b extends aa.l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f28746b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f28746b = str;
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String j(String str) {
            aa.k.f(str, "line");
            return this.f28746b + str;
        }
    }

    private static final z9.l b(String str) {
        return str.length() == 0 ? a.f28745b : new b(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String c(String str, String str2, String str3) {
        boolean q10;
        boolean q11;
        int i10;
        String str4;
        boolean A;
        aa.k.f(str, "<this>");
        aa.k.f(str2, "newIndent");
        aa.k.f(str3, "marginPrefix");
        q10 = q.q(str3);
        if (!(!q10)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List b02 = r.b0(str);
        int length = str.length() + (str2.length() * b02.size());
        z9.l b10 = b(str2);
        int i11 = o9.o.i(b02);
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        for (Object obj : b02) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                o9.o.o();
            }
            String str5 = (String) obj;
            String str6 = null;
            if (i12 == 0 || i12 == i11) {
                q11 = q.q(str5);
                if (q11) {
                    str5 = null;
                    if (str5 == null) {
                        arrayList.add(str5);
                    }
                    i12 = i13;
                }
            }
            int length2 = str5.length();
            int i14 = 0;
            while (true) {
                if (i14 >= length2) {
                    i10 = -1;
                    break;
                }
                if (!ha.b.c(str5.charAt(i14))) {
                    i10 = i14;
                    break;
                }
                i14++;
            }
            if (i10 != -1) {
                int i15 = i10;
                A = q.A(str5, str3, i10, false, 4, null);
                if (A) {
                    int length3 = i15 + str3.length();
                    aa.k.d(str5, "null cannot be cast to non-null type java.lang.String");
                    str6 = str5.substring(length3);
                    aa.k.e(str6, "this as java.lang.String).substring(startIndex)");
                }
            }
            if (str6 != null && (str4 = (String) b10.j(str6)) != null) {
                str5 = str4;
            }
            if (str5 == null) {
            }
            i12 = i13;
        }
        String sb2 = ((StringBuilder) o9.m.F(arrayList, new StringBuilder(length), IOUtils.LINE_SEPARATOR_UNIX, null, null, 0, null, null, 124, null)).toString();
        aa.k.e(sb2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb2;
    }

    public static final String d(String str, String str2) {
        aa.k.f(str, "<this>");
        aa.k.f(str2, "marginPrefix");
        return c(str, "", str2);
    }

    public static /* synthetic */ String e(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "|";
        }
        return d(str, str2);
    }
}
