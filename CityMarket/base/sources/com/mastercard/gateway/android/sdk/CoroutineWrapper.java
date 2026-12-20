package com.mastercard.gateway.android.sdk;

import io.flutter.Build;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C;
import p316te.C3279g;
import p316te.G;
import p316te.H;

/* JADX INFO: compiled from: Coroutines.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\f\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00052\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\f\u0010\rJE\u0010\f\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\f\u0010\u000fJM\u0010\u0011\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00052\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u000e\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u0015Ja\u0010\u000e\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00052\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u0016JU\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00052\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/mastercard/gateway/android/sdk/CoroutineWrapper;", "", "<init>", "()V", "T", "Lkotlin/Function1;", "", "success", "", "error", "Lcd/b;", "operation", "io", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "callback", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "main", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lte/C;", "dispatcher", "(Lte/C;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "(Lte/C;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "(Lte/C;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/mastercard/gateway/android/sdk/DispatcherProvider;", "dispatchers", "Lcom/mastercard/gateway/android/sdk/DispatcherProvider;", "getDispatchers", "()Lcom/mastercard/gateway/android/sdk/DispatcherProvider;", "setDispatchers", "(Lcom/mastercard/gateway/android/sdk/DispatcherProvider;)V", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CoroutineWrapper {

    @NotNull
    public static final CoroutineWrapper INSTANCE = new CoroutineWrapper();

    @NotNull
    private static DispatcherProvider dispatchers = new DefaultDispatcherProvider();

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$1, reason: invalid class name */
    /* JADX INFO: compiled from: Coroutines.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @e(c = "com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$1", f = "Coroutines.kt", l = {25, 26}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements Function2<G, b<? super Unit>, Object> {
        final /* synthetic */ Function1<T, Unit> $callback;
        final /* synthetic */ Function1<b<? super T>, Object> $operation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super b<? super T>, ? extends Object> function1, Function1<? super T, Unit> function2, b<? super AnonymousClass1> bVar) {
            super(2, bVar);
            this.$operation = function1;
            this.$callback = function2;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
            return new AnonymousClass1(this.$operation, this.$callback, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull G g10, @Nullable b<? super Unit> bVar) {
            return ((AnonymousClass1) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$1 for r6v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p077ed.a
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.q.b(r7)
                goto L45
            L10:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L18:
                kotlin.q.b(r7)
                goto L2a
            L1c:
                kotlin.q.b(r7)
                kotlin.jvm.functions.Function1<cd.b<? super T>, java.lang.Object> r7 = r6.$operation
                r6.label = r3
                java.lang.Object r7 = r7.invoke(r6)
                if (r7 != r0) goto L2a
                return r0
            L2a:
                kotlin.jvm.functions.Function1<T, kotlin.Unit> r1 = r6.$callback
                com.mastercard.gateway.android.sdk.CoroutineWrapper r3 = com.mastercard.gateway.android.sdk.CoroutineWrapper.INSTANCE
                com.mastercard.gateway.android.sdk.DispatcherProvider r3 = r3.getDispatchers()
                te.C r3 = r3.main()
                com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$1$1$1 r4 = new com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$1$1$1
                r5 = 0
                r4.<init>(r1, r7, r5)
                r6.label = r2
                java.lang.Object r7 = p316te.C3279g.h(r3, r4, r6)
                if (r7 != r0) goto L45
                return r0
            L45:
                kotlin.Unit r7 = p174kotlin.Unit.f31176a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mastercard.gateway.android.sdk.CoroutineWrapper.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$2, reason: invalid class name */
    /* JADX INFO: compiled from: Coroutines.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @e(c = "com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$2", f = "Coroutines.kt", l = {Build.API_LEVELS.API_34, 35, 38}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements Function2<G, b<? super Unit>, Object> {
        final /* synthetic */ Function1<Throwable, Unit> $error;
        final /* synthetic */ Function1<b<? super T>, Object> $operation;
        final /* synthetic */ Function1<T, Unit> $success;
        int label;

        /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Coroutines.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
        @e(c = "com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$2$2", f = "Coroutines.kt", l = {}, m = "invokeSuspend")
        public static final class C02832 extends i implements Function2<G, b<? super Unit>, Object> {
            final /* synthetic */ Exception $e;
            final /* synthetic */ Function1<Throwable, Unit> $error;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02832(Function1<? super Throwable, Unit> function1, Exception exc, b<? super C02832> bVar) {
                super(2, bVar);
                this.$error = function1;
                this.$e = exc;
            }

            @Override // p077ed.a
            @NotNull
            public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
                return new C02832(this.$error, this.$e, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull G g10, @Nullable b<? super Unit> bVar) {
                return ((C02832) create(g10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                this.$error.invoke(this.$e);
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super b<? super T>, ? extends Object> function1, Function1<? super T, Unit> function2, Function1<? super Throwable, Unit> function3, b<? super AnonymousClass2> bVar) {
            super(2, bVar);
            this.$operation = function1;
            this.$success = function2;
            this.$error = function3;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
            return new AnonymousClass2(this.$operation, this.$success, this.$error, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull G g10, @Nullable b<? super Unit> bVar) {
            return ((AnonymousClass2) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$2 for r7v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p077ed.a
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L26
                if (r1 == r5) goto L22
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                kotlin.q.b(r8)
                goto L68
            L14:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1c:
                kotlin.q.b(r8)     // Catch: java.lang.Exception -> L20
                goto L68
            L20:
                r8 = move-exception
                goto L4e
            L22:
                kotlin.q.b(r8)     // Catch: java.lang.Exception -> L20
                goto L34
            L26:
                kotlin.q.b(r8)
                kotlin.jvm.functions.Function1<cd.b<? super T>, java.lang.Object> r8 = r7.$operation     // Catch: java.lang.Exception -> L20
                r7.label = r5     // Catch: java.lang.Exception -> L20
                java.lang.Object r8 = r8.invoke(r7)     // Catch: java.lang.Exception -> L20
                if (r8 != r0) goto L34
                return r0
            L34:
                kotlin.jvm.functions.Function1<T, kotlin.Unit> r1 = r7.$success     // Catch: java.lang.Exception -> L20
                com.mastercard.gateway.android.sdk.CoroutineWrapper r5 = com.mastercard.gateway.android.sdk.CoroutineWrapper.INSTANCE     // Catch: java.lang.Exception -> L20
                com.mastercard.gateway.android.sdk.DispatcherProvider r5 = r5.getDispatchers()     // Catch: java.lang.Exception -> L20
                te.C r5 = r5.main()     // Catch: java.lang.Exception -> L20
                com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$2$1$1 r6 = new com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$2$1$1     // Catch: java.lang.Exception -> L20
                r6.<init>(r1, r8, r2)     // Catch: java.lang.Exception -> L20
                r7.label = r4     // Catch: java.lang.Exception -> L20
                java.lang.Object r8 = p316te.C3279g.h(r5, r6, r7)     // Catch: java.lang.Exception -> L20
                if (r8 != r0) goto L68
                return r0
            L4e:
                com.mastercard.gateway.android.sdk.CoroutineWrapper r1 = com.mastercard.gateway.android.sdk.CoroutineWrapper.INSTANCE
                com.mastercard.gateway.android.sdk.DispatcherProvider r1 = r1.getDispatchers()
                te.C r1 = r1.main()
                com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$2$2 r4 = new com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$2$2
                kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r5 = r7.$error
                r4.<init>(r5, r8, r2)
                r7.label = r3
                java.lang.Object r8 = p316te.C3279g.h(r1, r4, r7)
                if (r8 != r0) goto L68
                return r0
            L68:
                kotlin.Unit r8 = p174kotlin.Unit.f31176a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mastercard.gateway.android.sdk.CoroutineWrapper.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$3, reason: invalid class name */
    /* JADX INFO: compiled from: Coroutines.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @e(c = "com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$3", f = "Coroutines.kt", l = {46, 47, 49}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends i implements Function2<G, b<? super Unit>, Object> {
        final /* synthetic */ Function1<Throwable, Unit> $error;
        final /* synthetic */ Function1<b<? super Unit>, Object> $operation;
        final /* synthetic */ Function0<Unit> $success;
        int label;

        /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: Coroutines.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
        @e(c = "com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$3$1", f = "Coroutines.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements Function2<G, b<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $success;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Function0<Unit> function0, b<? super AnonymousClass1> bVar) {
                super(2, bVar);
                this.$success = function0;
            }

            @Override // p077ed.a
            @NotNull
            public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
                return new AnonymousClass1(this.$success, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull G g10, @Nullable b<? super Unit> bVar) {
                return ((AnonymousClass1) create(g10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                this.$success.invoke();
                return Unit.f31176a;
            }
        }

        /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: Coroutines.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
        @e(c = "com.mastercard.gateway.android.sdk.CoroutineWrapper$callback$3$2", f = "Coroutines.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass2 extends i implements Function2<G, b<? super Unit>, Object> {
            final /* synthetic */ Exception $e;
            final /* synthetic */ Function1<Throwable, Unit> $error;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(Function1<? super Throwable, Unit> function1, Exception exc, b<? super AnonymousClass2> bVar) {
                super(2, bVar);
                this.$error = function1;
                this.$e = exc;
            }

            @Override // p077ed.a
            @NotNull
            public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
                return new AnonymousClass2(this.$error, this.$e, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull G g10, @Nullable b<? super Unit> bVar) {
                return ((AnonymousClass2) create(g10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                this.$error.invoke(this.$e);
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function1<? super b<? super Unit>, ? extends Object> function1, Function0<Unit> function0, Function1<? super Throwable, Unit> function2, b<? super AnonymousClass3> bVar) {
            super(2, bVar);
            this.$operation = function1;
            this.$success = function0;
            this.$error = function2;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
            return new AnonymousClass3(this.$operation, this.$success, this.$error, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull G g10, @Nullable b<? super Unit> bVar) {
            return ((AnonymousClass3) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        if (i10 != 2 && i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        q.b(obj);
                    }
                    return Unit.f31176a;
                }
                q.b(obj);
                Function1<b<? super Unit>, Object> function1 = this.$operation;
                this.label = 1;
                if (function1.invoke(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                C cMain = CoroutineWrapper.INSTANCE.getDispatchers().main();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$success, null);
                this.label = 2;
                if (C3279g.h(cMain, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Exception e10) {
                C cMain2 = CoroutineWrapper.INSTANCE.getDispatchers().main();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$error, e10, null);
                this.label = 3;
                if (C3279g.h(cMain2, anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f31176a;
        }
    }

    private CoroutineWrapper() {
    }

    public final void callback(@NotNull C dispatcher, @NotNull Function0<Unit> success, @NotNull Function1<? super Throwable, Unit> error, @NotNull Function1<? super b<? super Unit>, ? extends Object> operation) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(operation, "operation");
        C3279g.e(H.a(dispatcher), null, null, new AnonymousClass3(operation, success, error, null), 3);
    }

    public final <T> void callback(@NotNull C dispatcher, @NotNull Function1<? super T, Unit> callback, @NotNull Function1<? super b<? super T>, ? extends Object> operation) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(operation, "operation");
        C3279g.e(H.a(dispatcher), null, null, new AnonymousClass1(operation, callback, null), 3);
    }

    public final <T> void callback(@NotNull C dispatcher, @NotNull Function1<? super T, Unit> success, @NotNull Function1<? super Throwable, Unit> error, @NotNull Function1<? super b<? super T>, ? extends Object> operation) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(operation, "operation");
        C3279g.e(H.a(dispatcher), null, null, new AnonymousClass2(operation, success, error, null), 3);
    }

    @NotNull
    public final DispatcherProvider getDispatchers() {
        return dispatchers;
    }

    public final <T> void io(@NotNull Function1<? super T, Unit> callback, @NotNull Function1<? super b<? super T>, ? extends Object> operation) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(operation, "operation");
        callback(dispatchers.io(), callback, operation);
    }

    public final <T> void io(@NotNull Function1<? super T, Unit> success, @NotNull Function1<? super Throwable, Unit> error, @NotNull Function1<? super b<? super T>, ? extends Object> operation) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(operation, "operation");
        callback(dispatchers.io(), success, error, operation);
    }

    public final void main(@NotNull Function0<Unit> success, @NotNull Function1<? super Throwable, Unit> error, @NotNull Function1<? super b<? super Unit>, ? extends Object> operation) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(operation, "operation");
        callback(dispatchers.main(), success, error, operation);
    }

    public final void setDispatchers(@NotNull DispatcherProvider dispatcherProvider) {
        Intrinsics.checkNotNullParameter(dispatcherProvider, "<set-?>");
        dispatchers = dispatcherProvider;
    }
}
