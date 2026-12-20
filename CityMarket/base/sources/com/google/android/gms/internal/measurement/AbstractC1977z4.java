package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1977z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f18522a = new ArrayList();

    public abstract InterfaceC1858s4 a(String str, P6 p10, ArrayList arrayList);

    public final void b(String str) {
        if (!this.f18522a.contains(C1828q7.e(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
    }
}
