package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Of extends Pf {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pf f17624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pf f17625f;

    static {
        Pf pfB = new Of(null, new p080f0.h(0)).b();
        f17624e = pfB;
        Of of = new Of(pfB, new p080f0.h(), null);
        boolean z10 = !of.f17643c;
        Boolean bool = Boolean.TRUE;
        com.google.common.base.o.m("Can't mutate after handing to trace", z10);
        Nf nf = Pf.f17640d;
        com.google.common.base.o.m("Key already present", !of.c(nf));
        of.f17642b.put(nf, bool);
        f17625f = of.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Of(Pf pf, p080f0.h hVar) {
        super(null, hVar, 0 == true ? 1 : 0);
    }

    public /* synthetic */ Of(Pf pf, p080f0.h hVar, byte[] bArr) {
        super(pf, hVar, null);
    }
}
