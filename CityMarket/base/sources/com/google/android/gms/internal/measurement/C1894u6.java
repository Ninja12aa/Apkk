package com.google.android.gms.internal.measurement;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1894u6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzfe f18409a;

    public C1894u6(zzfe zzfeVar) {
        this.f18409a = zzfeVar;
    }

    public static C1894u6 a(String str) {
        return new C1894u6((TextUtils.isEmpty(str) || str.length() > 1) ? zzfe.UNINITIALIZED : C1945x6.f(str.charAt(0)));
    }
}
