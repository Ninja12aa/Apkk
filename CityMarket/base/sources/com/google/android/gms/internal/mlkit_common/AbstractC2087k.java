package com.google.android.gms.internal.mlkit_common;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2087k extends AbstractC2009c implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient AbstractC2049g f18840b;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final AbstractC2049g g() {
        AbstractC2049g abstractC2049g = this.f18840b;
        if (abstractC2049g != null) {
            return abstractC2049g;
        }
        C2114n c2114n = new C2114n((C2123o) this);
        this.f18840b = c2114n;
        return c2114n;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
