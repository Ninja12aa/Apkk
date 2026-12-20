package p024b8;

import P0.InterfaceC0992l;
import Y7.U;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.f;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2980a;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.m;
import p316te.C3279g;
import p316te.G;
import p316te.H;
import p363we.C3327g;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: SettingsCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lb8/o;", "Lb8/n;", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "LY7/U;", "timeProvider", "LP0/l;", "Lb8/i;", "sessionConfigsDataStore", "<init>", "(Lkotlin/coroutines/CoroutineContext;LY7/U;LP0/l;)V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f16347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final U f16348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC0992l<i> f16349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AtomicReference<i> f16350d;

    /* JADX INFO: compiled from: SettingsCache.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$1", f = "SettingsCache.kt", l = {73}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16351a;

        /* JADX INFO: renamed from: b8.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SettingsCache.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class C0210a implements InterfaceC3326f, m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AtomicReference<i> f16353a;

            public C0210a(AtomicReference<i> atomicReference) {
                this.f16353a = atomicReference;
            }

            @Override // p174kotlin.jvm.internal.m
            public final f<?> b() {
                return new C2980a(2, this.f16353a, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
            }

            @Override // p363we.InterfaceC3326f
            public final Object emit(Object obj, p045cd.b bVar) {
                this.f16353a.set((i) obj);
                Unit unit = Unit.f31176a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC3326f) && (obj instanceof m)) {
                    return Intrinsics.a(b(), ((m) obj).b());
                }
                return false;
            }

            public final int hashCode() {
                return b().hashCode();
            }
        }

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return o.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16351a;
            if (i10 == 0) {
                q.b(obj);
                o oVar = o.this;
                InterfaceC3325e<i> data = oVar.f16349c.getData();
                C0210a c0210a = new C0210a(oVar.f16350d);
                this.f16351a = 1;
                if (data.collect(c0210a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: SettingsCache.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Lb8/i;", "<anonymous>", "(Lte/G;)Lb8/i;"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$sessionConfigs$1", f = "SettingsCache.kt", l = {64}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements Function2<G, p045cd.b<? super i>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16354a;

        public b(p045cd.b<? super b> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return o.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super i> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16354a;
            if (i10 == 0) {
                q.b(obj);
                InterfaceC3325e<i> data = o.this.f16349c.getData();
                this.f16354a = 1;
                obj = C3327g.d(data, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return obj;
        }
    }

    public o(@p245p7.a @NotNull CoroutineContext backgroundDispatcher, @NotNull U timeProvider, @NotNull InterfaceC0992l<i> sessionConfigsDataStore) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(sessionConfigsDataStore, "sessionConfigsDataStore");
        this.f16347a = backgroundDispatcher;
        this.f16348b = timeProvider;
        this.f16349c = sessionConfigsDataStore;
        this.f16350d = new AtomicReference<>();
        C3279g.e(H.a(backgroundDispatcher), null, null, new a(null), 3);
    }

    @Override // p024b8.n
    @Nullable
    public final Double a() {
        return f().f16333b;
    }

    @Override // p024b8.n
    @Nullable
    public final Integer b() {
        return f().f16334c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p024b8.n
    @Nullable
    public final Object c(@NotNull i iVar, @NotNull c cVar) {
        p pVar;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.f16358c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f16358c = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, cVar);
            }
        } else {
            pVar = new p(this, cVar);
        }
        Object obj = pVar.f16356a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = pVar.f16358c;
        try {
            if (i11 == 0) {
                q.b(obj);
                InterfaceC0992l<i> interfaceC0992l = this.f16349c;
                q qVar = new q(iVar, null);
                pVar.f16358c = 1;
                if (interfaceC0992l.a(qVar, pVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
        } catch (IOException e10) {
            Log.w("FirebaseSessions", "Failed to update config values: " + e10);
        }
        return Unit.f31176a;
    }

    @Override // p024b8.n
    public final boolean d() {
        Long l9 = f().f16336e;
        Integer num = f().f16335d;
        if (l9 == null || num == null) {
            return true;
        }
        return this.f16348b.a().f9975c - l9.longValue() >= ((long) num.intValue());
    }

    @Override // p024b8.n
    @Nullable
    public final Boolean e() {
        return f().f16332a;
    }

    public final i f() throws Throwable {
        AtomicReference<i> atomicReference = this.f16350d;
        if (atomicReference.get() == null) {
            Object objG = C3279g.g(EmptyCoroutineContext.f31215a, new b(null));
            while (!atomicReference.compareAndSet(null, (i) objG) && atomicReference.get() == null) {
            }
        }
        i iVar = atomicReference.get();
        Intrinsics.checkNotNullExpressionValue(iVar, "get(...)");
        return iVar;
    }
}
