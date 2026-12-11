package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import u.AbstractC1781v;

/* renamed from: com.google.android.gms.internal.measurement.c8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0801c8 {

    /* renamed from: a, reason: collision with root package name */
    public static final G8 f7283a = new G8(1);

    /* renamed from: b, reason: collision with root package name */
    public static final H8 f7284b = new H8(1);

    public static I8 a(Set set) {
        I8 i8 = new I8();
        i8.f6900d = f7284b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            r8 r8Var = (r8) it.next();
            AbstractC0868j5.b(r8Var, Constants.KEY);
            HashMap hashMap = i8.f6898b;
            HashMap hashMap2 = i8.f6897a;
            boolean z2 = r8Var.f7539c;
            if (z2) {
                H8 h8 = I8.f6896f;
                if (!z2) {
                    throw new IllegalArgumentException("key must be repeating");
                }
                hashMap2.remove(r8Var);
                hashMap.put(r8Var, h8);
            } else {
                G8 g8 = I8.f6895e;
                hashMap.remove(r8Var);
                hashMap2.put(r8Var, g8);
            }
        }
        return i8;
    }

    public static final File b(Uri uri) {
        if (!uri.getScheme().equals(Constants.FILE)) {
            throw new P4.c("Scheme must be 'file'");
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new P4.c("Did not expect uri to have query");
        }
        if (TextUtils.isEmpty(uri.getAuthority())) {
            return new File(uri.getPath());
        }
        throw new P4.c("Did not expect uri to have authority");
    }

    public static void c(String str, int i5, List list) {
        if (list.size() == i5) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires " + i5 + " parameters found " + list.size());
    }

    public static /* synthetic */ boolean e(int i5, AbstractC0901m8 abstractC0901m8, StringBuilder sb) {
        if (i5 - 1 != 0 || abstractC0901m8 == AbstractC0901m8.f7455a) {
            return false;
        }
        sb.append(abstractC0901m8.a());
        sb.append('.');
        sb.append(abstractC0901m8.b());
        sb.append(':');
        sb.append(abstractC0901m8.c());
        return true;
    }

    public static void f(String str, int i5, List list) {
        if (list.size() >= i5) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at least " + i5 + " parameters found " + list.size());
    }

    public static void g(String str, int i5, ArrayList arrayList) {
        if (arrayList.size() <= i5) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at most " + i5 + " parameters found " + arrayList.size());
    }

    public static boolean h(A2 a22) {
        if (a22 == null) {
            return false;
        }
        Double c6 = a22.c();
        return !c6.isNaN() && c6.doubleValue() >= 0.0d && c6.equals(Double.valueOf(Math.floor(c6.doubleValue())));
    }

    public static J2 i(String str) {
        J2 j22 = null;
        if (str != null && !str.isEmpty()) {
            j22 = (J2) J2.f6956d1.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (j22 != null) {
            return j22;
        }
        throw new IllegalArgumentException(AbstractC1781v.d("Unsupported commandId ", str));
    }

    public static boolean j(A2 a22, A2 a23) {
        if (!a22.getClass().equals(a23.getClass())) {
            return false;
        }
        if ((a22 instanceof E2) || (a22 instanceof C1003y2)) {
            return true;
        }
        if (!(a22 instanceof C0904n1)) {
            return a22 instanceof D2 ? a22.zzc().equals(a23.zzc()) : a22 instanceof C0 ? a22.a().equals(a23.a()) : a22 == a23;
        }
        if (Double.isNaN(a22.c().doubleValue()) || Double.isNaN(a23.c().doubleValue())) {
            return false;
        }
        return a22.c().equals(a23.c());
    }

    public static int k(double d4) {
        if (Double.isNaN(d4) || Double.isInfinite(d4) || d4 == 0.0d) {
            return 0;
        }
        return (int) (((d4 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d4))) % 4.294967296E9d);
    }

    public static double l(double d4) {
        if (Double.isNaN(d4)) {
            return 0.0d;
        }
        if (Double.isInfinite(d4) || d4 == 0.0d || d4 == 0.0d) {
            return d4;
        }
        return (d4 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d4));
    }

    public static Object m(A2 a22) {
        if (A2.f6729J.equals(a22)) {
            return null;
        }
        if (A2.f6728I.equals(a22)) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (a22 instanceof C0994x2) {
            return n((C0994x2) a22);
        }
        if (!(a22 instanceof C0903n0)) {
            return !a22.c().isNaN() ? a22.c() : a22.zzc();
        }
        ArrayList arrayList = new ArrayList();
        C0903n0 c0903n0 = (C0903n0) a22;
        c0903n0.getClass();
        int i5 = 0;
        while (i5 < c0903n0.s()) {
            if (i5 >= c0903n0.s()) {
                throw new NoSuchElementException(AbstractC0020i.l(new StringBuilder(String.valueOf(i5).length() + 21), "Out of bounds index: ", i5));
            }
            int i6 = i5 + 1;
            Object m6 = m(c0903n0.t(i5));
            if (m6 != null) {
                arrayList.add(m6);
            }
            i5 = i6;
        }
        return arrayList;
    }

    public static HashMap n(C0994x2 c0994x2) {
        HashMap hashMap = new HashMap();
        Iterator it = new ArrayList(c0994x2.f7660S.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object m6 = m(c0994x2.f(str));
            if (m6 != null) {
                hashMap.put(str, m6);
            }
        }
        return hashMap;
    }

    public static void o(G3 g32) {
        int k6 = k(g32.h("runtime.counter").c().doubleValue() + 1.0d);
        if (k6 > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        g32.f("runtime.counter", new C0904n1(Double.valueOf(k6)));
    }

    public abstract void d(byte[] bArr, int i5, int i6);
}
