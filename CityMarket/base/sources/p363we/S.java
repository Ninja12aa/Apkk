package p363we;

import kotlin.KotlinNothingValueException;
import kotlin.q;
import kotlinx.coroutines.flow.SharingCommand;
import org.jetbrains.annotations.NotNull;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.F;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/flow/StartedLazily;", "Lkotlinx/coroutines/flow/SharingStarted;", "<init>", "()V", "command", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/SharingCommand;", "subscriptionCount", "Lkotlinx/coroutines/flow/StateFlow;", "", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class S implements P {

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements InterfaceC3325e<SharingCommand> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U f36980a;

        /* JADX INFO: renamed from: we.S$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @e(c = "kotlinx.coroutines.flow.StartedLazily$command$$inlined$unsafeFlow$1", f = "SharingStarted.kt", l = {113}, m = "collect", v = 1)
        public static final class C0485a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f36981a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f36982b;

            public C0485a(p045cd.b bVar) {
                super(bVar);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                this.f36981a = obj;
                this.f36982b |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(U u10) {
            this.f36980a = u10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p363we.InterfaceC3325e
        public final Object collect(InterfaceC3326f<? super SharingCommand> interfaceC3326f, p045cd.b<? super Unit> bVar) {
            C0485a c0485a;
            if (bVar instanceof C0485a) {
                c0485a = (C0485a) bVar;
                int i10 = c0485a.f36982b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0485a.f36982b = i10 - Integer.MIN_VALUE;
                } else {
                    c0485a = new C0485a(bVar);
                }
            } else {
                c0485a = new C0485a(bVar);
            }
            Object obj = c0485a.f36981a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0485a.f36982b;
            if (i11 == 0) {
                q.b(obj);
                b bVar2 = new b(new F(), interfaceC3326f);
                c0485a.f36982b = 1;
                if (this.f36980a.collect(bVar2, c0485a) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: SharingStarted.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements InterfaceC3326f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F f36984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3326f<SharingCommand> f36985b;

        /* JADX INFO: compiled from: SharingStarted.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @e(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", l = {155}, m = "emit", v = 1)
        public static final class a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f36986a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b<T> f36987b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f36988c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, p045cd.b<? super a> bVar2) {
                super(bVar2);
                this.f36987b = bVar;
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                this.f36986a = obj;
                this.f36988c |= Integer.MIN_VALUE;
                return this.f36987b.a(0, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(F f10, InterfaceC3326f<? super SharingCommand> interfaceC3326f) {
            this.f36984a = f10;
            this.f36985b = interfaceC3326f;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object a(int i10, p045cd.b<? super Unit> bVar) {
            a aVar;
            if (bVar instanceof a) {
                aVar = (a) bVar;
                int i11 = aVar.f36988c;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    aVar.f36988c = i11 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, bVar);
                }
            } else {
                aVar = new a(this, bVar);
            }
            Object obj = aVar.f36986a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i12 = aVar.f36988c;
            if (i12 == 0) {
                q.b(obj);
                if (i10 > 0) {
                    F f10 = this.f36984a;
                    if (!f10.f31217a) {
                        f10.f31217a = true;
                        SharingCommand sharingCommand = SharingCommand.START;
                        aVar.f36988c = 1;
                        if (this.f36985b.emit(sharingCommand, aVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return Unit.f31176a;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
            return Unit.f31176a;
        }

        @Override // p363we.InterfaceC3326f
        public final /* bridge */ /* synthetic */ Object emit(Object obj, p045cd.b bVar) {
            return a(((Number) obj).intValue(), bVar);
        }
    }

    @Override // p363we.P
    @NotNull
    public final InterfaceC3325e<SharingCommand> a(@NotNull U<Integer> u10) {
        return new a(u10);
    }

    @NotNull
    public final String toString() {
        return "SharingStarted.Lazily";
    }
}
