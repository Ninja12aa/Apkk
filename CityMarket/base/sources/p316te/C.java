package p316te;

import B8.h;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.coroutines.AbstractCoroutineContextElement;
import p174kotlin.coroutines.AbstractCoroutineContextKey;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.d;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p395ye.C3395h;
import p395ye.C3396i;
import p395ye.l;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bH\u0017J!\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\n\u0010\u0010\u001a\u00060\u0011j\u0002`\u0012H&¢\u0006\u0002\u0010\u0013J!\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\n\u0010\u0010\u001a\u00060\u0011j\u0002`\u0012H\u0017¢\u0006\u0002\u0010\u0013J \u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0016\"\u0004\b\u0000\u0010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0016J\u0012\u0010\u0019\u001a\u00020\u000f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0016J\u0011\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0000H\u0087\u0002J\b\u0010\u001c\u001a\u00020\rH\u0016¨\u0006\u001e"}, d2 = {"Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlin/coroutines/ContinuationInterceptor;", "<init>", "()V", "isDispatchNeeded", "", "context", "Lkotlin/coroutines/CoroutineContext;", "limitedParallelism", "parallelism", "", Constants.NAME, "", "dispatch", "", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "dispatchYield", "interceptContinuation", "Lkotlin/coroutines/Continuation;", "T", "continuation", "releaseInterceptedContinuation", "plus", "other", "toString", "Key", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class C extends AbstractCoroutineContextElement implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f36246b = new a(null);

    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/CoroutineDispatcher$Key;", "Lkotlin/coroutines/AbstractCoroutineContextKey;", "Lkotlin/coroutines/ContinuationInterceptor;", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends AbstractCoroutineContextKey<d, C> {
        private a() {
            super(d.f31213f3, new A3.a(20));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C() {
        super(d.f31213f3);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to te.C for r2v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p174kotlin.coroutines.AbstractCoroutineContextElement, p174kotlin.coroutines.CoroutineContext
    @org.jetbrains.annotations.NotNull
    public final p174kotlin.coroutines.CoroutineContext D(@org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext.a<?> r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r1 = r3 instanceof p174kotlin.coroutines.AbstractCoroutineContextKey
            if (r1 == 0) goto L2d
            kotlin.coroutines.b r3 = (p174kotlin.coroutines.AbstractCoroutineContextKey) r3
            r3.getClass()
            kotlin.coroutines.CoroutineContext$a<?> r1 = r2.f31208a
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            if (r1 == r3) goto L19
            kotlin.coroutines.CoroutineContext$a<?> r0 = r3.f31210b
            if (r0 != r1) goto L2b
        L19:
            java.lang.String r0 = "element"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.jvm.functions.Function1<kotlin.coroutines.CoroutineContext$Element, E extends B> r3 = r3.f31209a
            java.lang.Object r3 = r3.invoke(r2)
            kotlin.coroutines.CoroutineContext$Element r3 = (kotlin.coroutines.CoroutineContext.Element) r3
            if (r3 == 0) goto L2b
            kotlin.coroutines.e r3 = p174kotlin.coroutines.EmptyCoroutineContext.f31215a
            goto L33
        L2b:
            r3 = r2
            goto L33
        L2d:
            kotlin.coroutines.d$a r0 = p174kotlin.coroutines.d.f31213f3
            if (r0 != r3) goto L2b
            kotlin.coroutines.e r3 = p174kotlin.coroutines.EmptyCoroutineContext.f31215a
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p316te.C.D(kotlin.coroutines.CoroutineContext$a):kotlin.coroutines.CoroutineContext");
    }

    @Override // p174kotlin.coroutines.d
    @NotNull
    public final C3395h L0(@NotNull c cVar) {
        return new C3395h(this, cVar);
    }

    public abstract void U0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable);

    public void V0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        C3396i.b(this, coroutineContext, runnable);
    }

    public boolean Y0(@NotNull CoroutineContext coroutineContext) {
        return !(this instanceof W0);
    }

    @NotNull
    public C Z0(int i10, @Nullable String str) {
        h.m(i10);
        return new l(this, i10, str);
    }

    @Override // p174kotlin.coroutines.d
    public final void g0(@NotNull b<?> bVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Intrinsics.d(bVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        C3395h c3395h = (C3395h) bVar;
        do {
            atomicReferenceFieldUpdater = C3395h.f38088h;
        } while (atomicReferenceFieldUpdater.get(c3395h) == C3396i.f38094b);
        Object obj = atomicReferenceFieldUpdater.get(c3395h);
        C3289l c3289l = obj instanceof C3289l ? (C3289l) obj : null;
        if (c3289l != null) {
            c3289l.m();
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to te.C for r3v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p174kotlin.coroutines.AbstractCoroutineContextElement, p174kotlin.coroutines.CoroutineContext
    @org.jetbrains.annotations.Nullable
    public final <E extends kotlin.coroutines.CoroutineContext.Element> E j(@org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext.a<E> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r1 = r4 instanceof p174kotlin.coroutines.AbstractCoroutineContextKey
            r2 = 0
            if (r1 == 0) goto L2b
            kotlin.coroutines.b r4 = (p174kotlin.coroutines.AbstractCoroutineContextKey) r4
            r4.getClass()
            kotlin.coroutines.CoroutineContext$a<?> r1 = r3.f31208a
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            if (r1 == r4) goto L1a
            kotlin.coroutines.CoroutineContext$a<?> r0 = r4.f31210b
            if (r0 != r1) goto L30
        L1a:
            java.lang.String r0 = "element"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.jvm.functions.Function1<kotlin.coroutines.CoroutineContext$Element, E extends B> r4 = r4.f31209a
            java.lang.Object r4 = r4.invoke(r3)
            kotlin.coroutines.CoroutineContext$Element r4 = (kotlin.coroutines.CoroutineContext.Element) r4
            if (r4 == 0) goto L30
            r2 = r4
            goto L30
        L2b:
            kotlin.coroutines.d$a r0 = p174kotlin.coroutines.d.f31213f3
            if (r0 != r4) goto L30
            r2 = r3
        L30:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p316te.C.j(kotlin.coroutines.CoroutineContext$a):kotlin.coroutines.CoroutineContext$Element");
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '@' + J.d(this);
    }
}
