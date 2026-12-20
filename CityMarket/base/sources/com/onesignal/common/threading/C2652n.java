package com.onesignal.common.threading;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.InterfaceC3302s;

/* JADX INFO: renamed from: com.onesignal.common.threading.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InFlightResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.common.threading.InFlightResult$share$3", f = "InFlightResult.kt", l = {58}, m = "invokeSuspend")
public final class C2652n extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ce.d f25695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2653o f25696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC3302s f25697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3302s<Object> f25699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f25700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2653o<Object> f25701g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2652n(InterfaceC3302s<Object> interfaceC3302s, Object obj, C2653o<Object> c2653o, p045cd.b<? super C2652n> bVar) {
        super(2, bVar);
        this.f25699e = interfaceC3302s;
        this.f25700f = obj;
        this.f25701g = c2653o;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new C2652n(this.f25699e, this.f25700f, this.f25701g, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C2652n) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C2653o<Object> c2653o;
        InterfaceC3302s<Object> interfaceC3302s;
        Ce.d dVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f25698d;
        if (i10 == 0) {
            kotlin.q.b(obj);
            InterfaceC3302s<Object> interfaceC3302s2 = this.f25699e;
            if (!interfaceC3302s2.B0()) {
                interfaceC3302s2.f0(this.f25700f);
            }
            c2653o = this.f25701g;
            Ce.d dVar2 = c2653o.f25702a;
            this.f25695a = dVar2;
            this.f25696b = c2653o;
            this.f25697c = interfaceC3302s2;
            this.f25698d = 1;
            if (dVar2.a(this, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            interfaceC3302s = interfaceC3302s2;
            dVar = dVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC3302s = this.f25697c;
            c2653o = this.f25696b;
            dVar = this.f25695a;
            kotlin.q.b(obj);
        }
        try {
            if (c2653o.f25703b == interfaceC3302s) {
                c2653o.f25703b = null;
            }
            Unit unit = Unit.f31176a;
            return Unit.f31176a;
        } finally {
            dVar.b(null);
        }
    }
}
