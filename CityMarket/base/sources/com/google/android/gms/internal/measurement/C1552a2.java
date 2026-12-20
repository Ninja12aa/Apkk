package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1552a2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f17872a;

    public C1552a2(Iterator it) {
        this.f17872a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17872a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f17872a.next();
        return entry.getValue() instanceof C1569b2 ? new Z1(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f17872a.remove();
    }
}
