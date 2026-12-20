package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1566b f17283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1566b f17284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f17285c;

    public B() {
        this.f17283a = new C1566b("", 0L, null);
        this.f17284b = new C1566b("", 0L, null);
        this.f17285c = new ArrayList();
    }

    public B(C1566b c1566b) {
        this.f17283a = c1566b;
        this.f17284b = c1566b.clone();
        this.f17285c = new ArrayList();
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        B b10 = new B(this.f17283a.clone());
        Iterator it = this.f17285c.iterator();
        while (it.hasNext()) {
            b10.f17285c.add(((C1566b) it.next()).clone());
        }
        return b10;
    }
}
