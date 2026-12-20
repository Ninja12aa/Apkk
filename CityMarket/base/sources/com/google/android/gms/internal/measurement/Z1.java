package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z1 implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map.Entry f17852a;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f17852a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C1569b2 c1569b2 = (C1569b2) this.f17852a.getValue();
        if (c1569b2 == null) {
            return null;
        }
        return c1569b2.a();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof InterfaceC1806p2)) {
            throw new IllegalArgumentException("Lazy field only supports MessageLite values.");
        }
        Map.Entry entry = this.f17852a;
        InterfaceC1806p2 interfaceC1806p2 = ((C1569b2) entry.getValue()).f17896d;
        entry.setValue(new C1569b2((InterfaceC1806p2) obj));
        return interfaceC1806p2;
    }
}
