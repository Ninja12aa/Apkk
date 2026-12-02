package E1;

import M1.A;
import M1.D;
import O2.AbstractC0233h8;
import O2.U7;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import s5.C1678f;
import t5.AbstractC1728g;
import u1.C1783r;
import u1.EnumC1784s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final List f870a = U7.a("fb_currency");

    /* renamed from: b, reason: collision with root package name */
    public static final List f871b = U7.a("_valueToSum");

    /* renamed from: c, reason: collision with root package name */
    public static final long f872c = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: d, reason: collision with root package name */
    public static final List f873d = AbstractC1728g.a(new C1678f[]{new C1678f("fb_iap_product_id", U7.a("fb_iap_product_id")), new C1678f("fb_iap_product_description", U7.a("fb_iap_product_description")), new C1678f("fb_iap_product_title", U7.a("fb_iap_product_title")), new C1678f("fb_iap_purchase_token", U7.a("fb_iap_purchase_token"))});

    public static C1678f a(Bundle bundle, Bundle bundle2, C1783r c1783r) {
        if (bundle == null) {
            return new C1678f(bundle2, c1783r);
        }
        try {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    Map map = C1783r.f13464b;
                    EnumC1784s enumC1784s = EnumC1784s.IAPParameters;
                    G5.i.e("key", str);
                    C1678f b6 = AbstractC0233h8.b(enumC1784s, str, string, bundle2, c1783r);
                    Bundle bundle3 = (Bundle) b6.f12839H;
                    c1783r = (C1783r) b6.f12840L;
                    bundle2 = bundle3;
                }
            }
        } catch (Exception unused) {
        }
        return new C1678f(bundle2, c1783r);
    }

    public static List b(boolean z3) {
        List list;
        A b6 = D.b(t1.s.b());
        if (b6 != null) {
            list = b6.f1985v;
        } else {
            list = null;
        }
        if (list != null) {
            List<C1678f> list2 = b6.f1985v;
            if (!list2.isEmpty()) {
                if (!z3) {
                    return list2;
                }
                ArrayList arrayList = new ArrayList();
                for (C1678f c1678f : list2) {
                    Iterator it = ((List) c1678f.f12840L).iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C1678f((String) it.next(), U7.a(c1678f.f12839H)));
                    }
                }
                return arrayList;
            }
        }
        return f873d;
    }

    public static List c(boolean z3) {
        List<C1678f> list;
        A b6 = D.b(t1.s.b());
        if (b6 != null && (list = b6.f1986w) != null && !list.isEmpty()) {
            if (!z3) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (C1678f c1678f : list) {
                Iterator it = ((List) c1678f.f12840L).iterator();
                while (it.hasNext()) {
                    arrayList.add(new C1678f((String) it.next(), U7.a(c1678f.f12839H)));
                }
            }
            return arrayList;
        }
        return null;
    }
}
