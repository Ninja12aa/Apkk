package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qd f17450b = new Qd();

    public /* synthetic */ Gd(Context context, byte[] bArr) {
        Ca.a(context != null, "Context cannot be null", new Object[0]);
        this.f17449a = context.getApplicationContext();
    }
}
