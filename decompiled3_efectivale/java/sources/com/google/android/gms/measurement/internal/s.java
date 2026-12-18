package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class s implements Iterator {

    /* renamed from: b, reason: collision with root package name */
    final Iterator f8619b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzau f8620e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(zzau zzauVar) {
        Bundle bundle;
        this.f8620e = zzauVar;
        bundle = zzauVar.f8899b;
        this.f8619b = bundle.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f8619b.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8619b.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
