package O0;

import java.util.HashMap;
import java.util.Locale;
import org.apache.tika.utils.StringUtils;
import v0.C1342E;
import x4.AbstractC1456Q;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: O0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0190a {

    /* renamed from: a, reason: collision with root package name */
    public final String f4818a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4819b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4820c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4821d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f4822e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public int f4823f = -1;

    /* renamed from: g, reason: collision with root package name */
    public String f4824g;

    /* renamed from: h, reason: collision with root package name */
    public String f4825h;

    /* renamed from: i, reason: collision with root package name */
    public String f4826i;

    public C0190a(String str, int i9, int i10, String str2) {
        this.f4818a = str;
        this.f4819b = i9;
        this.f4820c = str2;
        this.f4821d = i10;
    }

    public static String b(int i9, int i10, int i11, String str) {
        String str2 = AbstractC1527v.f17731a;
        Locale locale = Locale.US;
        return i9 + StringUtils.SPACE + str + "/" + i10 + "/" + i11;
    }

    public final C0192c a() {
        String b9;
        C0191b a2;
        HashMap hashMap = this.f4822e;
        try {
            if (hashMap.containsKey("rtpmap")) {
                String str = (String) hashMap.get("rtpmap");
                String str2 = AbstractC1527v.f17731a;
                a2 = C0191b.a(str);
            } else {
                int i9 = this.f4821d;
                AbstractC1506a.c(i9 < 96);
                if (i9 == 0) {
                    b9 = b(0, 8000, 1, "PCMU");
                } else if (i9 == 8) {
                    b9 = b(8, 8000, 1, "PCMA");
                } else if (i9 == 10) {
                    b9 = b(10, 44100, 2, "L16");
                } else {
                    if (i9 != 11) {
                        throw new IllegalStateException(h.e.i(i9, "Unsupported static paylod type "));
                    }
                    b9 = b(11, 44100, 1, "L16");
                }
                a2 = C0191b.a(b9);
            }
            return new C0192c(this, AbstractC1456Q.a(hashMap), a2);
        } catch (C1342E e9) {
            throw new IllegalStateException(e9);
        }
    }
}
