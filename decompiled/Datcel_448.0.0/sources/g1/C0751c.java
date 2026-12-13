package g1;

import com.google.crypto.tink.internal.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import y0.C1521p;

/* renamed from: g1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0751c extends g {

    /* renamed from: b, reason: collision with root package name */
    public long f12116b;

    /* renamed from: c, reason: collision with root package name */
    public long[] f12117c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f12118d;

    public static Serializable l(int i9, C1521p c1521p) {
        if (i9 == 0) {
            return Double.valueOf(Double.longBitsToDouble(c1521p.r()));
        }
        if (i9 == 1) {
            return Boolean.valueOf(c1521p.x() == 1);
        }
        if (i9 == 2) {
            return n(c1521p);
        }
        if (i9 != 3) {
            if (i9 == 8) {
                return m(c1521p);
            }
            if (i9 != 10) {
                if (i9 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(c1521p.r()));
                c1521p.K(2);
                return date;
            }
            int B8 = c1521p.B();
            ArrayList arrayList = new ArrayList(B8);
            for (int i10 = 0; i10 < B8; i10++) {
                Serializable l = l(c1521p.x(), c1521p);
                if (l != null) {
                    arrayList.add(l);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String n2 = n(c1521p);
            int x8 = c1521p.x();
            if (x8 == 9) {
                return hashMap;
            }
            Serializable l8 = l(x8, c1521p);
            if (l8 != null) {
                hashMap.put(n2, l8);
            }
        }
    }

    public static HashMap m(C1521p c1521p) {
        int B8 = c1521p.B();
        HashMap hashMap = new HashMap(B8);
        for (int i9 = 0; i9 < B8; i9++) {
            String n2 = n(c1521p);
            Serializable l = l(c1521p.x(), c1521p);
            if (l != null) {
                hashMap.put(n2, l);
            }
        }
        return hashMap;
    }

    public static String n(C1521p c1521p) {
        int D8 = c1521p.D();
        int i9 = c1521p.f17718b;
        c1521p.K(D8);
        return new String(c1521p.f17717a, i9, D8);
    }
}
