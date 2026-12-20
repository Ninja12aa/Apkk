package com.mastercard.gateway.android.sdk;

import Re.c;
import Re.d;
import Re.g;
import Re.h;
import Re.k;
import android.app.Activity;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3289l;
import p316te.G;
import p316te.InterfaceC3285j;

/* JADX INFO: compiled from: Authentication.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "LRe/d;", "<anonymous>", "(Lte/G;)LRe/d;"}, k = 3, mv = {1, 9, 0})
@e(c = "com.mastercard.gateway.android.sdk.AuthenticationHandler$suspendDoChallenge$2", f = "Authentication.kt", l = {452}, m = "invokeSuspend")
public final class AuthenticationHandler$suspendDoChallenge$2 extends i implements Function2<G, b<? super d>, Object> {
    final /* synthetic */ Activity $context;
    final /* synthetic */ Re.b $params;
    final /* synthetic */ k $this_suspendDoChallenge;
    final /* synthetic */ int $timeout;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationHandler$suspendDoChallenge$2(k kVar, Activity activity, Re.b bVar, int i10, b<? super AuthenticationHandler$suspendDoChallenge$2> bVar2) {
        super(2, bVar2);
        this.$this_suspendDoChallenge = kVar;
        this.$context = activity;
        this.$params = bVar;
        this.$timeout = i10;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new AuthenticationHandler$suspendDoChallenge$2(this.$this_suspendDoChallenge, this.$context, this.$params, this.$timeout, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull G g10, @Nullable b<? super d> bVar) {
        return ((AuthenticationHandler$suspendDoChallenge$2) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.mastercard.gateway.android.sdk.AuthenticationHandler$suspendDoChallenge$2$1$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            q.b(obj);
            k kVar = this.$this_suspendDoChallenge;
            Activity activity = this.$context;
            Re.b bVar = this.$params;
            int i11 = this.$timeout;
            this.L$0 = kVar;
            this.L$1 = activity;
            this.L$2 = bVar;
            this.I$0 = i11;
            this.label = 1;
            final C3289l c3289l = new C3289l(p061dd.a.b(this), 1);
            c3289l.t();
            kVar.a(activity, bVar, new c() { // from class: com.mastercard.gateway.android.sdk.AuthenticationHandler$suspendDoChallenge$2$1$1
                private final void resumeWithException(Exception exception) {
                    InterfaceC3285j<d> interfaceC3285j = c3289l;
                    Result.a aVar = Result.f10350b;
                    interfaceC3285j.resumeWith(q.a(exception));
                }

                @Override // Re.c
                public void cancelled() {
                    InterfaceC3285j<d> interfaceC3285j = c3289l;
                    Result.a aVar = Result.f10350b;
                    interfaceC3285j.resumeWith(null);
                }

                @Override // Re.c
                public void completed(@Nullable d evt) {
                    InterfaceC3285j<d> interfaceC3285j = c3289l;
                    Result.a aVar = Result.f10350b;
                    interfaceC3285j.resumeWith(evt);
                }

                /* JADX WARN: Code duplicated, block: B:7:0x002f  */
                @Override // Re.c
                public void protocolError(@Nullable h error) {
                    String str;
                    g gVar;
                    if (error == null || (gVar = error.f6653a) == null) {
                        str = "Protocol error during EMV 3DS challenge";
                    } else {
                        str = gVar.f6650a + ": " + gVar.f6651b + " (" + gVar.f6652c + ")";
                        if (str == null) {
                            str = "Protocol error during EMV 3DS challenge";
                        }
                    }
                    resumeWithException(new AuthenticationError.Other(str));
                }

                /* JADX WARN: Code duplicated, block: B:5:0x001c  */
                @Override // Re.c
                public void runtimeError(@Nullable Re.i error) {
                    String str;
                    if (error != null) {
                        str = error.f6654a + ": " + error.f6655b;
                        if (str == null) {
                            str = "Runtime error during EMV 3DS challenge";
                        }
                    } else {
                        str = "Runtime error during EMV 3DS challenge";
                    }
                    resumeWithException(new AuthenticationError.Other(str));
                }

                @Override // Re.c
                public void timedout() {
                    resumeWithException(new AuthenticationError.ChallengeTimedOut("Challenge timed out"));
                }
            }, i11);
            obj = c3289l.r();
            if (obj == coroutineSingletons) {
                Intrinsics.checkNotNullParameter(this, "frame");
            }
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
