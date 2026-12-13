package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class b extends e implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f11105a = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof b) && ((b) obj).f11105a.equals(this.f11105a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f11105a.hashCode();
    }

    @Override // com.google.gson.e
    public final boolean i() {
        return w().i();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f11105a.iterator();
    }

    @Override // com.google.gson.e
    public final String v() {
        return w().v();
    }

    public final e w() {
        ArrayList arrayList = this.f11105a;
        int size = arrayList.size();
        if (size == 1) {
            return (e) arrayList.get(0);
        }
        throw new IllegalStateException(h.e.i(size, "Array must have size 1, but has size "));
    }
}
