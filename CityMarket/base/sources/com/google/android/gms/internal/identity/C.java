package com.google.android.gms.internal.identity;

import N5.j;
import W5.C1246k;
import p243p5.a;
import p259q5.InterfaceC3213q;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements InterfaceC3213q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f17172a;

    public /* synthetic */ C(j jVar) {
        this.f17172a = jVar;
    }

    @Override // p259q5.InterfaceC3213q
    public final /* synthetic */ void b(a.b bVar, C1246k c1246k) {
        T t10 = (T) bVar;
        j jVar = this.f17172a;
        C3247p.a("locationSettingsRequest can't be null", jVar != null);
        ((w0) t10.y()).J3(jVar, new E(c1246k));
    }
}
