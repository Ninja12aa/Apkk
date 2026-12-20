package com.onesignal.common.threading;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p395ye.C3391d;

/* JADX INFO: renamed from: com.onesignal.common.threading.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/common/threading/b;", "Lcom/onesignal/common/threading/f;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C2640b implements InterfaceC2644f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C2650l f25668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C3391d f25669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C3391d f25670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C3391d f25671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C3391d f25672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<C2650l> f25673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final List<p316te.G> f25674g;

    /* JADX INFO: renamed from: com.onesignal.common.threading.b$a */
    /* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class a extends C2986p implements Function1<C2650l, Unit> {
        public a(Object obj) {
            super(1, obj, C2639a.class, "request", "request(Lcom/onesignal/common/threading/GateDispatcher;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(C2650l c2650l) {
            C2650l p10 = c2650l;
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((C2639a) this.receiver).a(p10);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.common.threading.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class C0295b extends C2986p implements Function1<C2650l, Unit> {
        public C0295b(Object obj) {
            super(1, obj, C2639a.class, "request", "request(Lcom/onesignal/common/threading/GateDispatcher;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(C2650l c2650l) {
            C2650l p10 = c2650l;
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((C2639a) this.receiver).a(p10);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.common.threading.b$c */
    /* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class c extends C2986p implements Function1<C2650l, Unit> {
        public c(Object obj) {
            super(1, obj, C2639a.class, "request", "request(Lcom/onesignal/common/threading/GateDispatcher;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(C2650l c2650l) {
            C2650l p10 = c2650l;
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((C2639a) this.receiver).a(p10);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.common.threading.b$d */
    /* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class d extends C2986p implements Function1<C2650l, Unit> {
        public d(Object obj) {
            super(1, obj, C2639a.class, "request", "request(Lcom/onesignal/common/threading/GateDispatcher;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(C2650l c2650l) {
            C2650l p10 = c2650l;
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((C2639a) this.receiver).a(p10);
            return Unit.f31176a;
        }
    }

    public C2640b() {
        C2639a c2639a = new C2639a();
        C2650l c2650l = new C2650l(Lane.IO, new c(c2639a));
        C2650l c2650l2 = new C2650l(Lane.DEFAULT, new a(c2639a));
        C2650l c2650l3 = new C2650l(Lane.SERIAL_IO, new d(c2639a));
        C2650l c2650l4 = new C2650l(Lane.INGRESS, new C0295b(c2639a));
        this.f25668a = c2650l;
        C3391d c3391dA = p316te.H.a(CoroutineContext.Element.a.c(c2650l, C3279g.c()));
        this.f25669b = c3391dA;
        C3391d c3391dA2 = p316te.H.a(CoroutineContext.Element.a.c(c2650l2, C3279g.c()));
        this.f25670c = c3391dA2;
        C3391d c3391dA3 = p316te.H.a(CoroutineContext.Element.a.c(c2650l3, C3279g.c()));
        this.f25671d = c3391dA3;
        C3391d c3391dA4 = p316te.H.a(CoroutineContext.Element.a.c(c2650l4, C3279g.c()));
        this.f25672e = c3391dA4;
        this.f25673f = p174kotlin.collections.p.g(c2650l4, c2650l, c2650l2, c2650l3);
        this.f25674g = p174kotlin.collections.p.g(c3391dA4, c3391dA, c3391dA2, c3391dA3);
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final p316te.G a() {
        return this.f25672e;
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final p316te.G b() {
        return this.f25670c;
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final p316te.G c() {
        return this.f25671d;
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    public final void d() {
        boolean z10;
        for (C2650l c2650l : this.f25673f) {
            synchronized (c2650l.f25682e) {
                if (c2650l.f25684g == LaneState.COLD) {
                    c2650l.f25684g = LaneState.STARTING;
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                c2650l.f25681d.invoke(c2650l);
            }
        }
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final p316te.G e() {
        return this.f25669b;
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final InterfaceC2642d f() {
        return this.f25668a;
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    public final void shutdown() {
        ThreadPoolExecutor threadPoolExecutor;
        Iterator<T> it = this.f25674g.iterator();
        while (it.hasNext()) {
            p316te.H.b((p316te.G) it.next());
        }
        for (C2650l c2650l : this.f25673f) {
            synchronized (c2650l.f25682e) {
                LaneState laneState = c2650l.f25684g;
                LaneState laneState2 = LaneState.CLOSED;
                if (laneState != laneState2) {
                    c2650l.f25684g = laneState2;
                    List<Pair> listI0 = CollectionsKt.i0(c2650l.f25683f);
                    c2650l.f25683f.clear();
                    p pVar = c2650l.f25685h;
                    c2650l.f25685h = null;
                    c2650l.f25686i = null;
                    Unit unit = Unit.f31176a;
                    for (Pair pair : listI0) {
                        C2650l.d1((CoroutineContext) pair.f31174a, (Runnable) pair.f31175b, "OneSignal dispatcher generation was reset");
                    }
                    if (pVar != null && (threadPoolExecutor = pVar.f25705b) != null) {
                        threadPoolExecutor.shutdownNow();
                    }
                }
            }
        }
    }
}
