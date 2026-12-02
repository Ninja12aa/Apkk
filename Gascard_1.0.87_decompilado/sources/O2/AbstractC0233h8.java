package O2;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import s5.C1678f;
import u1.AbstractC1782q;
import u1.C1783r;
import u1.EnumC1784s;
import u1.EnumC1785t;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.h8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0233h8 {
    public static void a(EnumC1784s enumC1784s, String str, String str2, Bundle bundle, C1783r c1783r) {
        G5.i.f("typeOfParameter", enumC1784s);
        G5.i.f("key", str);
        G5.i.f("value", str2);
        int i6 = AbstractC1782q.f13463a[d(enumC1784s, str).ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return;
                }
                c1783r.a(enumC1784s, str, str2);
                bundle.putCharSequence(str, str2);
                return;
            }
            c1783r.a(enumC1784s, str, str2);
            return;
        }
        bundle.putCharSequence(str, str2);
    }

    public static C1678f b(EnumC1784s enumC1784s, String str, String str2, Bundle bundle, C1783r c1783r) {
        G5.i.f("typeOfParameter", enumC1784s);
        int i6 = AbstractC1782q.f13463a[d(enumC1784s, str).ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    if (c1783r == null) {
                        c1783r = new C1783r();
                    }
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    c1783r.a(enumC1784s, str, str2);
                    bundle.putCharSequence(str, str2);
                }
            } else {
                if (c1783r == null) {
                    c1783r = new C1783r();
                }
                c1783r.a(enumC1784s, str, str2);
            }
        } else {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putCharSequence(str, str2);
        }
        return new C1678f(bundle, c1783r);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object c(EnumC1784s enumC1784s, String str, Bundle bundle, C1783r c1783r) {
        Object obj;
        Map map;
        G5.i.f("typeOfParameter", enumC1784s);
        G5.i.f("key", str);
        CharSequence charSequence = null;
        if (c1783r != null) {
            LinkedHashMap linkedHashMap = c1783r.f13465a;
            if (linkedHashMap.containsKey(enumC1784s) && (map = (Map) linkedHashMap.get(enumC1784s)) != null) {
                obj = map.get(str);
                if (bundle != null) {
                    charSequence = bundle.getCharSequence(str);
                }
                if (obj != null) {
                    return charSequence;
                }
                return obj;
            }
        }
        obj = null;
        if (bundle != null) {
        }
        if (obj != null) {
        }
    }

    public static EnumC1785t d(EnumC1784s enumC1784s, String str) {
        Set set;
        G5.i.f("typeOfParameter", enumC1784s);
        G5.i.f("parameter", str);
        Map map = C1783r.f13464b;
        C1678f c1678f = (C1678f) map.get(enumC1784s);
        Set set2 = null;
        if (c1678f != null) {
            set = (Set) c1678f.f12839H;
        } else {
            set = null;
        }
        C1678f c1678f2 = (C1678f) map.get(enumC1784s);
        if (c1678f2 != null) {
            set2 = (Set) c1678f2.f12840L;
        }
        if (set != null && set.contains(str)) {
            return EnumC1785t.OperationalData;
        }
        if (set2 != null && set2.contains(str)) {
            return EnumC1785t.CustomAndOperationalData;
        }
        return EnumC1785t.CustomData;
    }
}
