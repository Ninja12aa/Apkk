package com.google.android.gms.internal.measurement;

import S5.InterfaceC1051b4;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1708j6 extends AbstractBinderC1893u5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1051b4 f18090e;

    public BinderC1708j6(InterfaceC1051b4 interfaceC1051b4) {
        this.f18090e = interfaceC1051b4;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1910v5
    public final void I(String str, String str2, Bundle bundle, long j10) {
        this.f18090e.a(str, str2, bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1910v5
    public final int zzf() {
        return System.identityHashCode(this.f18090e);
    }
}
