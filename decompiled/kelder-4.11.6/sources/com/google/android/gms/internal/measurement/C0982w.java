package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.measurement.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0982w extends AbstractMap {

    /* renamed from: X, reason: collision with root package name */
    public static final C0955t f7626X = new C0955t(1);

    /* renamed from: S, reason: collision with root package name */
    public final Object[] f7627S;

    /* renamed from: T, reason: collision with root package name */
    public final int[] f7628T;

    /* renamed from: U, reason: collision with root package name */
    public final C0973v f7629U;

    /* renamed from: V, reason: collision with root package name */
    public Integer f7630V;

    /* renamed from: W, reason: collision with root package name */
    public String f7631W;

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0171, code lost:
    
        if (r8 < 0) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.w, java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.measurement.w] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0982w(com.google.android.gms.internal.measurement.C0982w r22, com.google.android.gms.internal.measurement.C0982w r23) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0982w.<init>(com.google.android.gms.internal.measurement.w, com.google.android.gms.internal.measurement.w):void");
    }

    public static boolean b(int i5, int i6) {
        return i5 > 16 && i5 * 9 > i6 * 10;
    }

    public final int a(Map.Entry entry, int i5, int i6, Object[] objArr, int[] iArr) {
        C0973v c0973v = (C0973v) entry.getValue();
        int b2 = c0973v.b() - c0973v.a();
        System.arraycopy(c0973v.f7603T.f7627S, c0973v.a(), objArr, i6, b2);
        objArr[i5] = new AbstractMap.SimpleImmutableEntry((String) entry.getKey(), new C0973v(this, i5));
        int i7 = i6 + b2;
        iArr[i5 + 1] = i7;
        return i7;
    }

    public final Map.Entry c(int i5) {
        if (i5 < this.f7628T[0]) {
            return (Map.Entry) this.f7627S[i5];
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.f7629U;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.f7630V == null) {
            this.f7630V = Integer.valueOf(super.hashCode());
        }
        return this.f7630V.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.f7631W == null) {
            this.f7631W = super.toString();
        }
        return this.f7631W;
    }

    public C0982w() {
        List list = Collections.EMPTY_LIST;
        this.f7629U = new C0973v(this, -1);
        this.f7630V = null;
        this.f7631W = null;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.f7627S = b(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.f7628T = iArr;
                return;
            }
            throw AbstractC0020i.h(it2);
        }
        throw AbstractC0020i.h(it);
    }
}
