package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Fd extends S2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable f17413c;

    public Fd(String str, Callable callable) {
        super("internal.appMetadata");
        this.f17413c = callable;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    public final InterfaceC1858s4 a(P6 p10, List list) {
        try {
            return N7.a(this.f17413c.call());
        } catch (Exception unused) {
            return InterfaceC1858s4.f18327X2;
        }
    }
}
