package com.google.android.gms.internal.measurement;

import android.accounts.Account;
import android.content.Context;
import com.google.common.collect.AbstractC2395t;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Jd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Account f17514b = Kd.f17532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17515c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2395t.a f17516d;

    public Jd(Context context, byte[] bArr) {
        AbstractC2395t.b bVar = AbstractC2395t.f20876b;
        this.f17516d = new AbstractC2395t.a();
        Ca.a(context != null, "Context cannot be null", new Object[0]);
        this.f17513a = context.getPackageName();
    }
}
