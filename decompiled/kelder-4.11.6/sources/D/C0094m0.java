package D;

import B.RunnableC0008c;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: D.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0094m0 implements androidx.lifecycle.F {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f1143a = new AtomicBoolean(true);

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0105s0 f1144b;

    /* renamed from: c, reason: collision with root package name */
    public final G.e f1145c;

    public C0094m0(G.e eVar, InterfaceC0105s0 interfaceC0105s0) {
        this.f1145c = eVar;
        this.f1144b = interfaceC0105s0;
    }

    @Override // androidx.lifecycle.F
    public final void a(Object obj) {
        this.f1145c.execute(new RunnableC0008c(15, this, (C0096n0) obj));
    }
}
