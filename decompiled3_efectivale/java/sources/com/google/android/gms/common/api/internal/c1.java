package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class c1 extends r1.m {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f7163a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ d1 f7164b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c1(d1 d1Var, Dialog dialog) {
        this.f7164b = d1Var;
        this.f7163a = dialog;
    }

    @Override // r1.m
    public final void a() {
        this.f7164b.f7174e.o();
        if (this.f7163a.isShowing()) {
            this.f7163a.dismiss();
        }
    }
}
