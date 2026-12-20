package com.onesignal.common.threading;

import io.flutter.Build;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C0;
import p316te.C3279g;
import p316te.L0;
import p316te.X;

/* JADX INFO: compiled from: ThreadUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f25640a = new AtomicBoolean(false);

    /* JADX INFO: compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/C;", "invoke", "()Lte/C;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function0<p316te.C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25641a = new a();

        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p316te.C invoke() {
            Ae.b bVar = X.f36277a;
            return p395ye.s.f38119a;
        }
    }

    /* JADX INFO: compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.common.threading.ThreadUtilsKt$runOnSerialIO$1", f = "ThreadUtils.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f25642a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, p045cd.b<? super b> bVar) {
            super(1, bVar);
            this.f25642a = function0;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new b(this.f25642a, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            this.f25642a.invoke();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.common.threading.ThreadUtilsKt$suspendifyOnMain$1", f = "ThreadUtils.kt", l = {Build.API_LEVELS.API_34}, m = "invokeSuspend")
    public static final class c extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1<p045cd.b<? super Unit>, Object> f25644b;

        /* JADX INFO: compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @p077ed.e(c = "com.onesignal.common.threading.ThreadUtilsKt$suspendifyOnMain$1$1", f = "ThreadUtils.kt", l = {35}, m = "invokeSuspend")
        public static final class a extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f25645a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Function1<p045cd.b<? super Unit>, Object> f25646b;

            /* JADX INFO: renamed from: com.onesignal.common.threading.F$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ThreadUtils.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
            @p077ed.e(c = "com.onesignal.common.threading.ThreadUtilsKt$suspendifyOnMain$1$1$1", f = "ThreadUtils.kt", l = {35}, m = "invokeSuspend")
            public static final class C0294a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f25647a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Function1<p045cd.b<? super Unit>, Object> f25648b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0294a(Function1<? super p045cd.b<? super Unit>, ? extends Object> function1, p045cd.b<? super C0294a> bVar) {
                    super(2, bVar);
                    this.f25648b = function1;
                }

                @Override // p077ed.a
                @NotNull
                public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
                    return new C0294a(this.f25648b, bVar);
                }

                @Override // p174kotlin.jvm.functions.Function2
                public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
                    return ((C0294a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
                }

                @Override // p077ed.a
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f25647a;
                    if (i10 == 0) {
                        kotlin.q.b(obj);
                        this.f25647a = 1;
                        if (this.f25648b.invoke(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.q.b(obj);
                    }
                    return Unit.f31176a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super p045cd.b<? super Unit>, ? extends Object> function1, p045cd.b<? super a> bVar) {
                super(1, bVar);
                this.f25646b = function1;
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
                return new a(this.f25646b, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Object invoke(p045cd.b<? super Unit> bVar) {
                return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f25645a;
                if (i10 == 0) {
                    kotlin.q.b(obj);
                    C0294a c0294a = new C0294a(this.f25646b, null);
                    this.f25645a = 1;
                    if (F.i(c0294a, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super p045cd.b<? super Unit>, ? extends Object> function1, p045cd.b<? super c> bVar) {
            super(1, bVar);
            this.f25644b = function1;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new c(this.f25644b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25643a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                a aVar = new a(this.f25644b, null);
                this.f25643a = 1;
                if (F.a("suspendifyOnMain", aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(String str, Function1 function1, p077ed.c cVar) {
        D d10;
        if (cVar instanceof D) {
            d10 = (D) cVar;
            int i10 = d10.f25635c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d10.f25635c = i10 - Integer.MIN_VALUE;
            } else {
                d10 = new D(cVar);
            }
        } else {
            d10 = new D(cVar);
        }
        Object obj = d10.f25634b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = d10.f25635c;
        try {
            if (i11 == 0) {
                kotlin.q.b(obj);
                d10.f25633a = str;
                d10.f25635c = 1;
                Object objInvoke = function1.invoke(d10);
                str = objInvoke;
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = d10.f25633a;
                kotlin.q.b(obj);
                str = str2;
            }
        } catch (Exception e10) {
            S9.a.c("Exception in " + str, e10);
        } catch (LinkageError e11) {
            S9.a.c("LinkageError in " + str, e11);
        }
        return Unit.f31176a;
    }

    @NotNull
    public static final L0 b(@NotNull Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        z zVar = z.f25743a;
        E e10 = new E(block, null);
        zVar.getClass();
        return z.c(e10);
    }

    @Nullable
    public static final p316te.C c() {
        a resolve = a.f25641a;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        try {
            resolve.getClass();
            Ae.b bVar = X.f36277a;
            C0 c10 = p395ye.s.f38119a;
            try {
                c10.Y0(EmptyCoroutineContext.f31215a);
                return c10;
            } catch (IllegalStateException e10) {
                d(e10);
                return null;
            } catch (LinkageError e11) {
                d(e11);
                return null;
            }
        } catch (LinkageError e12) {
            d(e12);
            return null;
        }
    }

    public static final void d(Throwable th) {
        if (f25640a.compareAndSet(false, true)) {
            S9.a.c("Dispatchers.Main unavailable, skipping main thread work", th);
        } else {
            S9.a.b("Dispatchers.Main unavailable, skipping main thread work");
        }
    }

    public static final void e(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        b block2 = new b(block, null);
        Intrinsics.checkNotNullParameter(block2, "block");
        z zVar = z.f25743a;
        K block3 = new K(block2, null);
        zVar.getClass();
        Intrinsics.checkNotNullParameter(block3, "block");
        C3279g.e(z.a().c(), null, null, new x(block3, null), 3);
    }

    public static final void f(@NotNull Function1<? super p045cd.b<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        new I(z.f25743a).invoke(new G(block, null));
    }

    public static final void g(@NotNull Function1<? super p045cd.b<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        new H(z.f25743a).invoke(new G(block, null));
    }

    public static final void h(@NotNull Function1<? super p045cd.b<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        z zVar = z.f25743a;
        c cVar = new c(block, null);
        zVar.getClass();
        z.c(cVar);
    }

    @Nullable
    public static final Object i(@NotNull Function2 function2, @NotNull p077ed.c cVar) {
        p316te.C c10 = c();
        if (c10 == null) {
            return null;
        }
        return C3279g.h(c10, function2, cVar);
    }
}
