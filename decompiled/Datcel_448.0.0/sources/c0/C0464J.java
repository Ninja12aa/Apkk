package c0;

import Q7.C0240t;
import java.util.concurrent.atomic.AtomicInteger;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: c0.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0464J extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f9526a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9527b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0468N f9528c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B7.i f9529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0464J(C0468N c0468n, I7.p pVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f9528c = c0468n;
        this.f9529d = (B7.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B7.i, I7.p] */
    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0464J c0464j = new C0464J(this.f9528c, this.f9529d, interfaceC1572f);
        c0464j.f9527b = obj;
        return c0464j;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0464J) create((Q7.C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [B7.i, I7.p] */
    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f9526a;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
            return obj;
        }
        p8.a.B(obj);
        Q7.C c3 = (Q7.C) this.f9527b;
        C0240t a2 = Q7.E.a();
        C0468N c0468n = this.f9528c;
        C0479Z c0479z = new C0479Z(this.f9529d, a2, c0468n.f9551u.t(), c3.a());
        J5.B b9 = c0468n.f9555y;
        Object d4 = ((S7.c) b9.f3832d).d(c0479z);
        if (d4 instanceof S7.h) {
            S7.h hVar = d4 != null ? (S7.h) d4 : null;
            Throwable th = hVar != null ? hVar.f6340a : null;
            if (th == null) {
                throw new S7.m("Channel was closed normally");
            }
            throw th;
        }
        if (d4 instanceof S7.i) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) ((androidx.lifecycle.G) b9.f3833e).f9048b).getAndIncrement() == 0) {
            Q7.E.p((Q7.C) b9.f3830b, new C0485c0(b9, null));
        }
        this.f9526a = 1;
        Object i10 = a2.i(this);
        return i10 == aVar ? aVar : i10;
    }
}
