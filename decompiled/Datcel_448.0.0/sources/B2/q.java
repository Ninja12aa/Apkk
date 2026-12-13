package B2;

import J2.C0094v;
import J2.C0097y;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import r2.AbstractC1198l;
import r2.C1200n;
import x7.C1496e;

/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final List f394a = AbstractC1198l.m("fb_currency");

    /* renamed from: b, reason: collision with root package name */
    public static final List f395b = AbstractC1198l.m("_valueToSum");

    /* renamed from: c, reason: collision with root package name */
    public static final long f396c = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: d, reason: collision with root package name */
    public static final List f397d = y7.h.K(new C1496e("fb_iap_product_id", AbstractC1198l.m("fb_iap_product_id")), new C1496e("fb_iap_product_description", AbstractC1198l.m("fb_iap_product_description")), new C1496e("fb_iap_product_title", AbstractC1198l.m("fb_iap_product_title")), new C1496e("fb_iap_purchase_token", AbstractC1198l.m("fb_iap_purchase_token")));

    public static C1496e a(Bundle bundle, Bundle bundle2, C1200n c1200n) {
        if (bundle == null) {
            return new C1496e(bundle2, c1200n);
        }
        try {
            for (String key : bundle.keySet()) {
                String string = bundle.getString(key);
                if (string != null) {
                    Map map = C1200n.f15702b;
                    kotlin.jvm.internal.k.e(key, "key");
                    C1496e c3 = u2.i.c(key, string, bundle2, c1200n);
                    Bundle bundle3 = (Bundle) c3.f17658a;
                    c1200n = (C1200n) c3.f17659b;
                    bundle2 = bundle3;
                }
            }
        } catch (Exception unused) {
        }
        return new C1496e(bundle2, c1200n);
    }

    public static List b(boolean z8) {
        C0094v b9 = C0097y.b(q2.s.b());
        if ((b9 != null ? b9.f3645v : null) == null || b9.f3645v.isEmpty()) {
            return f397d;
        }
        ArrayList<C1496e> arrayList = b9.f3645v;
        if (!z8) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (C1496e c1496e : arrayList) {
            Iterator it = ((List) c1496e.f17659b).iterator();
            while (it.hasNext()) {
                arrayList2.add(new C1496e((String) it.next(), AbstractC1198l.m(c1496e.f17658a)));
            }
        }
        return arrayList2;
    }

    public static List c(boolean z8) {
        ArrayList<C1496e> arrayList;
        C0094v b9 = C0097y.b(q2.s.b());
        if (b9 == null || (arrayList = b9.f3646w) == null || arrayList.isEmpty()) {
            return null;
        }
        if (!z8) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (C1496e c1496e : arrayList) {
            Iterator it = ((List) c1496e.f17659b).iterator();
            while (it.hasNext()) {
                arrayList2.add(new C1496e((String) it.next(), AbstractC1198l.m(c1496e.f17658a)));
            }
        }
        return arrayList2;
    }
}
