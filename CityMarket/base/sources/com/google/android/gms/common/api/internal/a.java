package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p243p5.h;
import p243p5.o;
import p259q5.InterfaceC3187d;
import p275r5.C3247p;
import p5.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<R extends o, A extends p5.a.b> extends BasePendingResult<R> implements InterfaceC3187d<R> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p5.a.c<A> f17136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p243p5.a<?> f17137l;

    public a(@NonNull BasePendingResult.a<R> aVar) {
        super(aVar);
        this.f17136k = new p5.a.c<>();
        this.f17137l = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public a(@NonNull p5.a.c<A> cVar, @NonNull h hVar) {
        super(hVar);
        C3247p.i(hVar, "GoogleApiClient must not be null");
        C3247p.h(cVar);
        this.f17136k = cVar;
        this.f17137l = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NonNull p243p5.a<?> aVar, @NonNull h hVar) {
        super(hVar);
        C3247p.i(hVar, "GoogleApiClient must not be null");
        C3247p.i(aVar, "Api must not be null");
        this.f17136k = aVar.f34405b;
        this.f17137l = aVar;
    }

    public abstract void j(@NonNull A a10);

    public final void k(@NonNull Status status) {
        C3247p.a("Failed result must not be success", !status.t());
        a(c(status));
    }
}
