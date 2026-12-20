package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.AbstractC2403b;
import com.google.common.util.concurrent.ExecutionSequencer;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class Ye {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ListenableFuture f17842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ze f17843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutionSequencer f17844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1819pf f17845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1819pf f17846f = new C1819pf(new Qe(this, null), com.google.common.util.concurrent.C.a());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f17847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ef f17848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f17849i;

    public Ye(Ze ze2, C1650ff c1650ff, ListenableFuture listenableFuture, boolean z10, String str) {
        Object obj = new Object();
        this.f17847g = obj;
        this.f17849i = new ArrayList();
        this.f17843c = ze2;
        this.f17842b = listenableFuture;
        this.f17841a = ((Ne) ze2).f17603a;
        final Ne ne2 = (Ne) ze2;
        this.f17845e = new C1819pf(new com.google.common.util.concurrent.i() { // from class: com.google.android.gms.internal.measurement.Me
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture call() {
                final Ne ne3 = ne2;
                ne3.getClass();
                return com.google.common.util.concurrent.t.d(com.google.common.util.concurrent.t.f(ne3.f17604b, dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Le
                    @Override // com.google.common.util.concurrent.j
                    public final ListenableFuture apply(Object obj2) {
                        Uri uri = (Uri) obj2;
                        Ne ne4 = ne3;
                        ne4.getClass();
                        Uri uriBuild = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".bak")).build();
                        try {
                            Dd dd2 = ne4.f17607e;
                            Cd cdA = dd2.a(uriBuild);
                            if (cdA.f17325a.b(cdA.f17328d)) {
                                Cd cdA2 = dd2.a(uriBuild);
                                Cd cdA3 = dd2.a(uri);
                                InterfaceC1598ce interfaceC1598ce = cdA2.f17325a;
                                if (interfaceC1598ce != cdA3.f17325a) {
                                    throw new Td("Cannot rename file across backends");
                                }
                                interfaceC1598ce.f(cdA2.f17328d, cdA3.f17328d);
                            }
                            return com.google.common.util.concurrent.x.f21085b;
                        } catch (IOException e10) {
                            return new com.google.common.util.concurrent.x.b(e10);
                        }
                    }
                }), ne3.f17606d));
            }
        }, com.google.common.util.concurrent.C.a());
        this.f17844d = ExecutionSequencer.a();
        this.f17848h = new Ef();
        com.google.common.util.concurrent.j jVar = new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Ve
            @Override // com.google.common.util.concurrent.j
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return this.f17785a.f17845e.a();
            }
        };
        synchronized (obj) {
            this.f17849i.add(jVar);
        }
    }

    public final com.google.common.util.concurrent.g.b a(final Cc cc2, final com.google.common.util.concurrent.A a10) throws IOException {
        final bg bgVarB = dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Te
            @Override // com.google.common.util.concurrent.j
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return com.google.common.util.concurrent.t.c(cc2.apply(obj));
            }
        });
        com.google.common.base.y yVar = new com.google.common.base.y(ig.f18081a);
        com.google.common.base.o.m("This stopwatch is already running.", !yVar.f20553b);
        yVar.f20553b = true;
        yVar.f20554c = yVar.f20552a.a();
        Mf mfA = this.f17848h.a("Update ".concat(String.valueOf(this.f17841a)), zzze.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            final AbstractC2403b abstractC2403bA = this.f17846f.a();
            ExecutionSequencer executionSequencer = this.f17844d;
            executionSequencer.b(new com.google.common.util.concurrent.i() { // from class: com.google.android.gms.internal.measurement.Re
                @Override // com.google.common.util.concurrent.i
                public final /* synthetic */ ListenableFuture call() {
                    return abstractC2403bA;
                }
            }, com.google.common.util.concurrent.C.a());
            ListenableFuture listenableFutureB = executionSequencer.b(dg.a(new com.google.common.util.concurrent.i() { // from class: com.google.android.gms.internal.measurement.Se
                @Override // com.google.common.util.concurrent.i
                public final /* synthetic */ ListenableFuture call() {
                    final Executor executor = a10;
                    final Ye ye2 = this.f17694a;
                    final com.google.common.util.concurrent.j jVar = bgVarB;
                    return com.google.common.util.concurrent.t.f(abstractC2403bA, dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.Ue
                        @Override // com.google.common.util.concurrent.j
                        public final /* synthetic */ ListenableFuture apply(Object obj) {
                            return ((Ne) ye2.f17843c).a(jVar, executor);
                        }
                    }), com.google.common.util.concurrent.C.a());
                }
            }), com.google.common.util.concurrent.C.a());
            com.google.common.util.concurrent.t.propagateCancellation(listenableFutureB, abstractC2403bA);
            com.google.common.util.concurrent.t.d(this.f17842b);
            com.google.common.util.concurrent.g.b bVarE = com.google.common.util.concurrent.t.e(listenableFutureB, new com.google.common.base.h(null), com.google.common.util.concurrent.C.a());
            mfA.a(bVarE);
            mfA.close();
            return bVarE;
        } catch (Throwable th) {
            try {
                mfA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
