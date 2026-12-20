package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.hd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1682hd extends S2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1681hc f18054c;

    public C1682hd(InterfaceC1681hc interfaceC1681hc) {
        super("internal.logger");
        this.f18054c = interfaceC1681hc;
        this.f17681b.put("log", new Hc(this, false, true));
        this.f17681b.put("silent", new C1680hb(this, "silent"));
        ((S2) this.f17681b.get("silent")).c("log", new Hc(this, true, true));
        this.f17681b.put("unmonitored", new Gb(this, "unmonitored"));
        ((S2) this.f17681b.get("unmonitored")).c("log", new Hc(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.S2
    public final InterfaceC1858s4 a(P6 p10, List list) {
        return InterfaceC1858s4.f18327X2;
    }
}
