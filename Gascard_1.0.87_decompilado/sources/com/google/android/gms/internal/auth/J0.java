package com.google.android.gms.internal.auth;

import O2.AbstractC0243i8;
import com.google.android.gms.common.api.Status;
import u2.AbstractBinderC1808g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J0 extends AbstractBinderC1808g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b3.j f6570f;

    public J0(b3.j jVar) {
        this.f6570f = jVar;
    }

    @Override // u2.InterfaceC1809h
    public final void g(Status status) {
        io.sentry.util.q qVar = C0784a.f6585k;
        if (!AbstractC0243i8.b(status, null, this.f6570f)) {
            C0784a.f6586l.c("The task is already complete.", new Object[0]);
        }
    }
}
