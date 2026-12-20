package com.google.common.collect;

/* JADX INFO: compiled from: Multisets.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class L<E> implements J.a<E> {
    public final boolean equals(Object obj) {
        if (!(obj instanceof J.a)) {
            return false;
        }
        J.a aVar = (J.a) obj;
        return getCount() == aVar.getCount() && com.google.common.base.l.a(a(), aVar.a());
    }

    public final int hashCode() {
        E eA = a();
        return (eA == null ? 0 : eA.hashCode()) ^ getCount();
    }

    public final String toString() {
        String strValueOf = String.valueOf(a());
        int count = getCount();
        if (count == 1) {
            return strValueOf;
        }
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 14);
        sb2.append(strValueOf);
        sb2.append(" x ");
        sb2.append(count);
        return sb2.toString();
    }
}
