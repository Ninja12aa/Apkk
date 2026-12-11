package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0903n0 implements Iterable, A2, InterfaceC0985w2 {

    /* renamed from: S, reason: collision with root package name */
    public final TreeMap f7458S;

    /* renamed from: T, reason: collision with root package name */
    public final TreeMap f7459T;

    public C0903n0() {
        this.f7458S = new TreeMap();
        this.f7459T = new TreeMap();
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Iterator b() {
        return new L(this, this.f7458S.keySet().iterator(), this.f7459T.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Double c() {
        TreeMap treeMap = this.f7458S;
        return treeMap.size() == 1 ? t(0).c() : treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0903n0)) {
            return false;
        }
        C0903n0 c0903n0 = (C0903n0) obj;
        if (s() != c0903n0.s()) {
            return false;
        }
        TreeMap treeMap = this.f7458S;
        if (treeMap.isEmpty()) {
            return c0903n0.f7458S.isEmpty();
        }
        for (int intValue = ((Integer) treeMap.firstKey()).intValue(); intValue <= ((Integer) treeMap.lastKey()).intValue(); intValue++) {
            if (!t(intValue).equals(c0903n0.t(intValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0985w2
    public final A2 f(String str) {
        A2 a22;
        return "length".equals(str) ? new C0904n1(Double.valueOf(s())) : (!i(str) || (a22 = (A2) this.f7459T.get(str)) == null) ? A2.f6728I : a22;
    }

    public final int hashCode() {
        return this.f7458S.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0985w2
    public final boolean i(String str) {
        return "length".equals(str) || this.f7459T.containsKey(str);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2(2, this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x084d, code lost:
    
        if (com.google.android.gms.internal.measurement.AbstractC0868j5.e(r29, r31, (com.google.android.gms.internal.measurement.C1012z2) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).s() == s()) goto L381;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0284  */
    @Override // com.google.android.gms.internal.measurement.A2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.A2 j(java.lang.String r30, com.google.android.gms.internal.measurement.G3 r31, java.util.ArrayList r32) {
        /*
            Method dump skipped, instructions count: 2366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0903n0.j(java.lang.String, com.google.android.gms.internal.measurement.G3, java.util.ArrayList):com.google.android.gms.internal.measurement.A2");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0985w2
    public final void l(String str, A2 a22) {
        TreeMap treeMap = this.f7459T;
        if (a22 == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, a22);
        }
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        C0903n0 c0903n0 = new C0903n0();
        for (Map.Entry entry : this.f7458S.entrySet()) {
            boolean z2 = entry.getValue() instanceof InterfaceC0985w2;
            TreeMap treeMap = c0903n0.f7458S;
            if (z2) {
                treeMap.put((Integer) entry.getKey(), (A2) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((A2) entry.getValue()).p());
            }
        }
        return c0903n0;
    }

    public final List q() {
        ArrayList arrayList = new ArrayList(s());
        for (int i5 = 0; i5 < s(); i5++) {
            arrayList.add(t(i5));
        }
        return arrayList;
    }

    public final Iterator r() {
        return this.f7458S.keySet().iterator();
    }

    public final int s() {
        TreeMap treeMap = this.f7458S;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final A2 t(int i5) {
        A2 a22;
        if (i5 < s()) {
            return (!v(i5) || (a22 = (A2) this.f7458S.get(Integer.valueOf(i5))) == null) ? A2.f6728I : a22;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final String toString() {
        return x(",");
    }

    public final void u(int i5, A2 a22) {
        if (i5 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i5 < 0) {
            throw new IndexOutOfBoundsException(AbstractC0020i.l(new StringBuilder(String.valueOf(i5).length() + 21), "Out of bounds index: ", i5));
        }
        TreeMap treeMap = this.f7458S;
        if (a22 == null) {
            treeMap.remove(Integer.valueOf(i5));
        } else {
            treeMap.put(Integer.valueOf(i5), a22);
        }
    }

    public final boolean v(int i5) {
        if (i5 >= 0) {
            TreeMap treeMap = this.f7458S;
            if (i5 <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i5));
            }
        }
        throw new IndexOutOfBoundsException(AbstractC0020i.l(new StringBuilder(String.valueOf(i5).length() + 21), "Out of bounds index: ", i5));
    }

    public final void w(int i5) {
        TreeMap treeMap = this.f7458S;
        int intValue = ((Integer) treeMap.lastKey()).intValue();
        if (i5 > intValue || i5 < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i5));
        if (i5 == intValue) {
            int i6 = i5 - 1;
            Integer valueOf = Integer.valueOf(i6);
            if (treeMap.containsKey(valueOf) || i6 < 0) {
                return;
            }
            treeMap.put(valueOf, A2.f6728I);
            return;
        }
        while (true) {
            i5++;
            if (i5 > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            Integer valueOf2 = Integer.valueOf(i5);
            A2 a22 = (A2) treeMap.get(valueOf2);
            if (a22 != null) {
                treeMap.put(Integer.valueOf(i5 - 1), a22);
                treeMap.remove(valueOf2);
            }
        }
    }

    public final String x(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.f7458S.isEmpty()) {
            int i5 = 0;
            while (true) {
                str2 = str == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : str;
                if (i5 >= s()) {
                    break;
                }
                A2 t3 = t(i5);
                sb.append(str2);
                if (!(t3 instanceof E2) && !(t3 instanceof C1003y2)) {
                    sb.append(t3.zzc());
                }
                i5++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        return x(",");
    }

    public C0903n0(List list) {
        this();
        if (list != null) {
            for (int i5 = 0; i5 < list.size(); i5++) {
                u(i5, (A2) list.get(i5));
            }
        }
    }
}
