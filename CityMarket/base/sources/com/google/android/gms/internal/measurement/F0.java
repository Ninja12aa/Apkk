package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F0 extends AbstractMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0 f17391f = new C0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f17392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f17393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E0 f17394c = new E0(this, -1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f17395d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17396e = null;

    public F0(F0 f10, F0 f11) {
        int i10;
        int i11;
        int i12;
        Object obj;
        Object[] objArr;
        int size = f11.size() + f10.size();
        int i13 = f10.f17393b[f10.size()] + f11.f17393b[f11.size()];
        int i14 = 1;
        int i15 = size + 1;
        Object[] objArr2 = new Object[i13];
        int[] iArr = new int[i15];
        int i16 = 0;
        iArr[0] = size;
        Map.Entry entryC = f10.c(0);
        int i17 = size;
        Map.Entry entryC2 = f11.c(0);
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        while (true) {
            if (entryC == null && entryC2 == null) {
                break;
            }
            i18++;
            if (entryC == null) {
                i10 = i14;
            } else {
                if (entryC2 == null) {
                    i10 = i14;
                } else {
                    int iCompareTo = ((String) entryC.getKey()).compareTo((String) entryC2.getKey());
                    if (iCompareTo == 0) {
                        int i21 = i19 + 1;
                        int i22 = i20 + 1;
                        objArr2[i18] = new AbstractMap.SimpleImmutableEntry((String) entryC.getKey(), new E0(this, i18));
                        E0 e10 = (E0) entryC.getValue();
                        E0 e11 = (E0) entryC2.getValue();
                        int i23 = i16;
                        int i24 = i23;
                        while (true) {
                            if (i23 >= e10.c() - e10.b() && i24 >= e11.c() - e11.b()) {
                                break;
                            }
                            int iCompare = i23 == e10.c() - e10.b() ? i14 : i24 == e11.c() - e11.b() ? -1 : 0;
                            F0 f12 = e10.f17371b;
                            if (iCompare == 0) {
                                C1973z0 c1973z0 = G0.f17416b;
                                iCompare = G0.f17416b.compare(f12.f17392a[e10.b() + i23], e11.f17371b.f17392a[e11.b() + i24]);
                            }
                            if (iCompare < 0) {
                                i11 = 1;
                                i12 = i23 + 1;
                                obj = f12.f17392a[e10.b() + i23];
                            } else {
                                i11 = 1;
                                int i25 = i24 + 1;
                                Object obj2 = e11.f17371b.f17392a[e11.b() + i24];
                                i24 = i25;
                                i12 = iCompare == 0 ? i23 + 1 : i23;
                                obj = obj2;
                            }
                            objArr2[i17] = obj;
                            i23 = i12;
                            i17++;
                            i14 = i11;
                            i21 = i21;
                            i22 = i22;
                        }
                        iArr[i18] = i17;
                        entryC = f10.c(i22);
                        entryC2 = f11.c(i21);
                        i19 = i21;
                        i20 = i22;
                    } else {
                        i10 = i14;
                        if (iCompareTo < 0) {
                        }
                        i14 = i10;
                    }
                    i16 = 0;
                }
                int i26 = i20 + 1;
                int iA = a(entryC, i18, i17, objArr2, iArr);
                entryC = f10.c(i26);
                i17 = iA;
                i20 = i26;
                i14 = i10;
                i16 = 0;
            }
            int i27 = i19 + 1;
            int iA2 = a(entryC2, i18, i17, objArr2, iArr);
            entryC2 = f11.c(i27);
            i17 = iA2;
            i19 = i27;
            i14 = i10;
            i16 = 0;
        }
        int i28 = iArr[i16];
        int i29 = i28 - i18;
        if (i29 != 0) {
            for (int i30 = i16; i30 <= i18; i30 += i14) {
                iArr[i30] = iArr[i30] - i29;
            }
            int i31 = iArr[i18];
            int i32 = i31 - i18;
            if (b(i13, i31)) {
                objArr = new Object[i31];
                System.arraycopy(objArr2, i16, objArr, i16, i18);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i28, objArr, i18, i32);
            objArr2 = objArr;
        }
        this.f17392a = objArr2;
        int i33 = iArr[i16] + i14;
        this.f17393b = b(i15, i33) ? Arrays.copyOf(iArr, i33) : iArr;
    }

    public F0(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw null;
        }
        int size = list.size();
        Object[] objArr = new Object[size];
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            throw null;
        }
        int[] iArr = {0};
        this.f17392a = b(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
        this.f17393b = iArr;
    }

    public static boolean b(int i10, int i11) {
        return i10 > 16 && i10 * 9 > i11 * 10;
    }

    public final int a(Map.Entry entry, int i10, int i11, Object[] objArr, int[] iArr) {
        E0 e10 = (E0) entry.getValue();
        int iC = e10.c() - e10.b();
        System.arraycopy(e10.f17371b.f17392a, e10.b(), objArr, i11, iC);
        objArr[i10] = new AbstractMap.SimpleImmutableEntry((String) entry.getKey(), new E0(this, i10));
        int i12 = i11 + iC;
        iArr[i10 + 1] = i12;
        return i12;
    }

    public final Map.Entry c(int i10) {
        if (i10 < this.f17393b[0]) {
            return (Map.Entry) this.f17392a[i10];
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.f17394c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.f17395d == null) {
            this.f17395d = Integer.valueOf(super.hashCode());
        }
        return this.f17395d.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.f17396e == null) {
            this.f17396e = super.toString();
        }
        return this.f17396e;
    }
}
