package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC2403b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ja, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1712ja extends AbstractC2403b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f18094h;

    public C1712ja(Object obj, Runnable runnable) {
        this.f18094h = obj;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final void d() {
        this.f18094h = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final String l() {
        Object obj = this.f18094h;
        return obj == null ? "" : obj.toString();
    }
}
