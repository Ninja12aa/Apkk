package kotlin.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class p extends m {
    private static final Function1 d(final String str) {
        if (str.length() == 0) {
            return new Function1() { // from class: kotlin.text.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String e6;
                    e6 = p.e((String) obj);
                    return e6;
                }
            };
        }
        return new Function1() { // from class: kotlin.text.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String f6;
                f6 = p.f(str, (String) obj);
                return f6;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(String str) {
        s5.h.f(str, "line");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(String str, String str2) {
        s5.h.f(str2, "line");
        return str + str2;
    }

    public static final String g(String str, String str2, String str3) {
        String str4;
        String str5;
        s5.h.f(str, "<this>");
        s5.h.f(str2, "newIndent");
        s5.h.f(str3, "marginPrefix");
        if (!y.U(str3)) {
            List b02 = y.b0(str);
            int length = str.length() + (str2.length() * b02.size());
            Function1 d6 = d(str2);
            int l6 = kotlin.collections.m.l(b02);
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            for (Object obj : b02) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    kotlin.collections.m.s();
                }
                String str6 = (String) obj;
                String str7 = null;
                if ((i6 == 0 || i6 == l6) && y.U(str6)) {
                    str4 = str3;
                    str6 = null;
                } else {
                    int length2 = str6.length();
                    int i8 = 0;
                    while (true) {
                        if (i8 < length2) {
                            if (!b.c(str6.charAt(i8))) {
                                break;
                            }
                            i8++;
                        } else {
                            i8 = -1;
                            break;
                        }
                    }
                    if (i8 == -1) {
                        str4 = str3;
                    } else {
                        int i9 = i8;
                        str4 = str3;
                        if (w.B(str6, str4, i9, false, 4, null)) {
                            int length3 = str4.length() + i9;
                            s5.h.d(str6, "null cannot be cast to non-null type java.lang.String");
                            str7 = str6.substring(length3);
                            s5.h.e(str7, "substring(...)");
                        }
                    }
                    if (str7 != null && (str5 = (String) d6.invoke(str7)) != null) {
                        str6 = str5;
                    }
                }
                if (str6 != null) {
                    arrayList.add(str6);
                }
                i6 = i7;
                str3 = str4;
            }
            return ((StringBuilder) kotlin.collections.m.J(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.");
    }

    public static final String h(String str, String str2) {
        s5.h.f(str, "<this>");
        s5.h.f(str2, "marginPrefix");
        return g(str, "", str2);
    }

    public static /* synthetic */ String i(String str, String str2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str2 = "|";
        }
        return h(str, str2);
    }
}
