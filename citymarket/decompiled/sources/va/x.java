package va;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import va.m;

/* loaded from: classes3.dex */
public final class x implements n {

    /* renamed from: c, reason: collision with root package name */
    private final CookieHandler f35142c;

    public x(CookieHandler cookieHandler) {
        aa.k.g(cookieHandler, "cookieHandler");
        this.f35142c = cookieHandler;
    }

    private final List c(v vVar, String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int n10 = wa.c.n(str, ";,", i10, length);
            int m10 = wa.c.m(str, '=', i10, n10);
            String U = wa.c.U(str, i10, m10);
            if (!ha.q.B(U, "$", false, 2, null)) {
                String U2 = m10 < n10 ? wa.c.U(str, m10 + 1, n10) : "";
                if (ha.q.B(U2, "\"", false, 2, null) && ha.q.m(U2, "\"", false, 2, null)) {
                    U2 = U2.substring(1, U2.length() - 1);
                    aa.k.b(U2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(new m.a().d(U).e(U2).b(vVar.h()).a());
            }
            i10 = n10 + 1;
        }
        return arrayList;
    }

    @Override // va.n
    public List a(v vVar) {
        Map<String, List<String>> d10;
        aa.k.g(vVar, ImagesContract.URL);
        try {
            CookieHandler cookieHandler = this.f35142c;
            URI r10 = vVar.r();
            d10 = o9.f0.d();
            Map<String, List<String>> map = cookieHandler.get(r10, d10);
            aa.k.b(map, "cookieHeaders");
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (ha.q.n(HttpHeaders.COOKIE, key, true) || ha.q.n("Cookie2", key, true)) {
                    aa.k.b(value, "value");
                    if (!value.isEmpty()) {
                        for (String str : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            aa.k.b(str, "header");
                            arrayList.addAll(c(vVar, str));
                        }
                    }
                }
            }
            if (arrayList == null) {
                return o9.o.h();
            }
            List unmodifiableList = Collections.unmodifiableList(arrayList);
            aa.k.b(unmodifiableList, "Collections.unmodifiableList(cookies)");
            return unmodifiableList;
        } catch (IOException e10) {
            fb.m g10 = fb.m.f27882c.g();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Loading cookies failed for ");
            v p10 = vVar.p("/...");
            if (p10 == null) {
                aa.k.o();
            }
            sb2.append(p10);
            g10.k(sb2.toString(), 5, e10);
            return o9.o.h();
        }
    }

    @Override // va.n
    public void b(v vVar, List list) {
        Map<String, List<String>> b10;
        aa.k.g(vVar, ImagesContract.URL);
        aa.k.g(list, "cookies");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(wa.b.a((m) it.next(), true));
        }
        b10 = o9.e0.b(n9.q.a(HttpHeaders.SET_COOKIE, arrayList));
        try {
            this.f35142c.put(vVar.r(), b10);
        } catch (IOException e10) {
            fb.m g10 = fb.m.f27882c.g();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Saving cookies failed for ");
            v p10 = vVar.p("/...");
            if (p10 == null) {
                aa.k.o();
            }
            sb2.append(p10);
            g10.k(sb2.toString(), 5, e10);
        }
    }
}
