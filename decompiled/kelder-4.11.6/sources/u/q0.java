package u;

import D.C0073c;
import D.C0080f0;
import D.C0100p0;
import D.F0;
import D.a1;
import D.c1;
import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import t.C1737a;

/* loaded from: classes.dex */
public abstract class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0073c f12077a = new C0073c("camera2.streamSpec.streamUseCase", Long.TYPE, null);

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f12078b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f12079c;

    static {
        HashMap hashMap = new HashMap();
        f12078b = hashMap;
        HashMap hashMap2 = new HashMap();
        f12079c = hashMap2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            c1 c1Var = c1.f1065T;
            hashSet.add(c1Var);
            c1 c1Var2 = c1.f1069X;
            hashSet.add(c1Var2);
            hashMap.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(c1Var);
            hashSet2.add(c1Var2);
            hashSet2.add(c1.f1066U);
            hashMap.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            c1 c1Var3 = c1.f1064S;
            hashSet3.add(c1Var3);
            hashMap.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            c1 c1Var4 = c1.f1067V;
            hashSet4.add(c1Var4);
            hashMap.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(c1Var);
            hashSet5.add(c1Var3);
            hashSet5.add(c1Var4);
            hashMap2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(c1Var);
            hashSet6.add(c1Var4);
            hashMap2.put(3L, hashSet6);
        }
    }

    public static C1737a a(C1737a c1737a, long j) {
        C0073c c0073c = f12077a;
        if (c1737a.h(c0073c) && ((Long) c1737a.f(c0073c)).longValue() == j) {
            return null;
        }
        C0100p0 v3 = C0100p0.v(c1737a);
        v3.x(c0073c, Long.valueOf(j));
        return new C1737a(2, v3);
    }

    public static boolean b(c1 c1Var, long j, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (c1Var != c1.f1068W) {
            HashMap hashMap = f12078b;
            return hashMap.containsKey(Long.valueOf(j)) && ((Set) hashMap.get(Long.valueOf(j))).contains(c1Var);
        }
        HashMap hashMap2 = f12079c;
        if (!hashMap2.containsKey(Long.valueOf(j))) {
            return false;
        }
        Set set = (Set) hashMap2.get(Long.valueOf(j));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((c1) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(F0 f02, c1 c1Var) {
        if (((Boolean) f02.g(a1.f1055y, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        C0073c c0073c = C0080f0.f1099T;
        if (f02.h(c0073c)) {
            return c1Var.ordinal() == 0 && ((Integer) f02.f(c0073c)).intValue() == 2;
        }
        return false;
    }
}
