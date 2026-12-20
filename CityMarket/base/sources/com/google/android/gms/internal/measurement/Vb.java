package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.collect.AbstractC2397v;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Vb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.base.g f17768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2397v f17770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile String f17771d = null;

    public Vb(com.google.common.base.g gVar, boolean z10, boolean z11, boolean z12, boolean z13, AbstractC2397v abstractC2397v) {
        this.f17768a = gVar;
        this.f17769b = z12;
        this.f17770c = abstractC2397v;
    }

    public final String a(Context context) {
        String str = this.f17771d;
        if (str != null) {
            return str;
        }
        String str2 = (String) this.f17768a.apply(context);
        this.f17771d = str2;
        return str2;
    }
}
