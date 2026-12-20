package com.google.android.gms.internal.identity;

import W5.C1246k;
import com.google.android.gms.common.api.Status;
import p259q5.C3220u;
import p259q5.InterfaceC3193g;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G extends InterfaceC3193g.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1246k f17178f;

    public G(Object obj, C1246k c1246k) {
        this.f17177e = obj;
        this.f17178f = c1246k;
    }

    @Override // p259q5.InterfaceC3193g
    public final void R0(Status status) {
        C3220u.a(status, this.f17177e, this.f17178f);
    }
}
