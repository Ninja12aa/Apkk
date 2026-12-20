package p037c5;

import Cc.i;
import U4.k;
import X4.n;
import X4.r;
import Y4.d;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p053d5.h;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f16477f = Logger.getLogger(r.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f16478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f16479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f16480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p069e5.d f16481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p085f5.b f16482e;

    public b(Executor executor, d dVar, h hVar, p069e5.d dVar2, p085f5.b bVar) {
        this.f16479b = executor;
        this.f16480c = dVar;
        this.f16478a = hVar;
        this.f16481d = dVar2;
        this.f16482e = bVar;
    }

    @Override // p037c5.d
    public final void a(n nVar, X4.b bVar, k kVar) {
        this.f16479b.execute(new i(this, nVar, kVar, bVar, 3));
    }
}
