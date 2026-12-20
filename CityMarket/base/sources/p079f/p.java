package p079f;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.InterfaceC1492o;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import java.util.ListIterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rB!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\t¨\u0006\u000e"}, d2 = {"Lf/p;", "", "Ljava/lang/Runnable;", "fallbackOnBackPressed", "LD0/a;", "", "onHasEnabledCallbacksChanged", "<init>", "(Ljava/lang/Runnable;LD0/a;)V", "(Ljava/lang/Runnable;)V", "f", "g", "h", "i", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Runnable f27155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final D0.a<Boolean> f27156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<o> f27157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public o f27158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final OnBackInvokedCallback f27159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public OnBackInvokedDispatcher f27160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f27162h;

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf/b;", "backEvent", "", "invoke", "(Lf/b;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function1<p079f.b, Unit> {
        public a() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p079f.b bVar) {
            o oVarPrevious;
            p079f.b backEvent = bVar;
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            p pVar = p.this;
            ArrayDeque<o> arrayDeque = pVar.f27157c;
            ListIterator<o> listIterator = arrayDeque.listIterator(arrayDeque.size());
            do {
                if (!listIterator.hasPrevious()) {
                    oVarPrevious = null;
                    break;
                }
                oVarPrevious = listIterator.previous();
            } while (!oVarPrevious.getIsEnabled());
            o oVar = oVarPrevious;
            if (pVar.f27158d != null) {
                pVar.b();
            }
            pVar.f27158d = oVar;
            if (oVar != null) {
                oVar.handleOnBackStarted(backEvent);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf/b;", "backEvent", "", "invoke", "(Lf/b;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<p079f.b, Unit> {
        public b() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p079f.b bVar) {
            o oVarPrevious;
            p079f.b backEvent = bVar;
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            p pVar = p.this;
            o oVar = pVar.f27158d;
            if (oVar == null) {
                ArrayDeque<o> arrayDeque = pVar.f27157c;
                ListIterator<o> listIterator = arrayDeque.listIterator(arrayDeque.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        oVarPrevious = null;
                        break;
                    }
                    oVarPrevious = listIterator.previous();
                } while (!oVarPrevious.getIsEnabled());
                oVar = oVarPrevious;
            }
            if (oVar != null) {
                oVar.handleOnBackProgressed(backEvent);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            p.this.c();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class d extends Lambda implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            p.this.b();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class e extends Lambda implements Function0<Unit> {
        public e() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            p.this.c();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lf/p$f;", "", "<init>", "()V", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final f f27168a = new f();

        private f() {
        }

        public static void a(@NotNull Object dispatcher, @NotNull Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(0, (OnBackInvokedCallback) callback);
        }

        public static void b(@NotNull Object dispatcher, @NotNull Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lf/p$g;", "", "<init>", "()V", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final g f27169a = new g();

        private g() {
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lf/p$h;", "Landroidx/lifecycle/o;", "Lf/c;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lf/o;", "onBackPressedCallback", "<init>", "(Lf/p;Landroidx/lifecycle/Lifecycle;Lf/o;)V", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class h implements InterfaceC1492o, p079f.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Lifecycle f27170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final o f27171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public i f27172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p f27173d;

        public h(@NotNull p pVar, @NotNull Lifecycle lifecycle, o onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f27173d = pVar;
            this.f27170a = lifecycle;
            this.f27171b = onBackPressedCallback;
            lifecycle.a(this);
        }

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
        @Override // androidx.lifecycle.InterfaceC1492o
        public final void b(@NotNull InterfaceC1494q source, @NotNull Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event != Lifecycle.Event.ON_START) {
                if (event != Lifecycle.Event.ON_STOP) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        cancel();
                        return;
                    }
                    return;
                } else {
                    i iVar = this.f27172c;
                    if (iVar != null) {
                        iVar.cancel();
                        return;
                    }
                    return;
                }
            }
            p pVar = this.f27173d;
            pVar.getClass();
            o onBackPressedCallback = this.f27171b;
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            pVar.f27157c.addLast(onBackPressedCallback);
            i iVar2 = new i(pVar, onBackPressedCallback);
            onBackPressedCallback.addCancellable(iVar2);
            pVar.e();
            onBackPressedCallback.setEnabledChangedCallback$activity_release(new s(pVar));
            this.f27172c = iVar2;
        }

        @Override // p079f.c
        public final void cancel() {
            this.f27170a.c(this);
            this.f27171b.removeCancellable(this);
            i iVar = this.f27172c;
            if (iVar != null) {
                iVar.cancel();
            }
            this.f27172c = null;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lf/p$i;", "Lf/c;", "Lf/o;", "onBackPressedCallback", "<init>", "(Lf/p;Lf/o;)V", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class i implements p079f.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final o f27174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p f27175b;

        public i(@NotNull p pVar, o onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f27175b = pVar;
            this.f27174a = onBackPressedCallback;
        }

        @Override // p079f.c
        public final void cancel() {
            p pVar = this.f27175b;
            ArrayDeque<o> arrayDeque = pVar.f27157c;
            o oVar = this.f27174a;
            arrayDeque.remove(oVar);
            if (Intrinsics.a(pVar.f27158d, oVar)) {
                oVar.handleOnBackCancelled();
                pVar.f27158d = null;
            }
            oVar.removeCancellable(this);
            Function0<Unit> enabledChangedCallback$activity_release = oVar.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.invoke();
            }
            oVar.setEnabledChangedCallback$activity_release(null);
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class j extends C2986p implements Function0<Unit> {
        public j(Object obj) {
            super(0, obj, p.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            ((p) this.receiver).e();
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public p(@Nullable Runnable runnable) {
        this(runnable, null);
    }

    public /* synthetic */ p(Runnable runnable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : runnable);
    }

    public p(@Nullable Runnable runnable, @Nullable D0.a<Boolean> aVar) {
        OnBackInvokedCallback qVar;
        this.f27155a = runnable;
        this.f27156b = aVar;
        this.f27157c = new ArrayDeque<>();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            if (i10 >= 34) {
                g gVar = g.f27169a;
                a onBackStarted = new a();
                b onBackProgressed = new b();
                c onBackInvoked = new c();
                d onBackCancelled = new d();
                gVar.getClass();
                Intrinsics.checkNotNullParameter(onBackStarted, "onBackStarted");
                Intrinsics.checkNotNullParameter(onBackProgressed, "onBackProgressed");
                Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
                Intrinsics.checkNotNullParameter(onBackCancelled, "onBackCancelled");
                qVar = new r(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
            } else {
                f fVar = f.f27168a;
                e onBackInvoked2 = new e();
                fVar.getClass();
                Intrinsics.checkNotNullParameter(onBackInvoked2, "onBackInvoked");
                qVar = new q(onBackInvoked2, 0);
            }
            this.f27159e = qVar;
        }
    }

    public final void a(@NotNull InterfaceC1494q owner, @NotNull o onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        Lifecycle lifecycle = owner.getLifecycle();
        if (lifecycle.getF15315d() == Lifecycle.State.DESTROYED) {
            return;
        }
        onBackPressedCallback.addCancellable(new h(this, lifecycle, onBackPressedCallback));
        e();
        onBackPressedCallback.setEnabledChangedCallback$activity_release(new j(this));
    }

    public final void b() {
        o oVarPrevious;
        o oVar = this.f27158d;
        if (oVar == null) {
            ArrayDeque<o> arrayDeque = this.f27157c;
            ListIterator<o> listIterator = arrayDeque.listIterator(arrayDeque.size());
            do {
                if (!listIterator.hasPrevious()) {
                    oVarPrevious = null;
                    break;
                }
                oVarPrevious = listIterator.previous();
            } while (!oVarPrevious.getIsEnabled());
            oVar = oVarPrevious;
        }
        this.f27158d = null;
        if (oVar != null) {
            oVar.handleOnBackCancelled();
        }
    }

    public final void c() {
        o oVarPrevious;
        o oVar = this.f27158d;
        if (oVar == null) {
            ArrayDeque<o> arrayDeque = this.f27157c;
            ListIterator<o> listIterator = arrayDeque.listIterator(arrayDeque.size());
            do {
                if (!listIterator.hasPrevious()) {
                    oVarPrevious = null;
                    break;
                }
                oVarPrevious = listIterator.previous();
            } while (!oVarPrevious.getIsEnabled());
            oVar = oVarPrevious;
        }
        this.f27158d = null;
        if (oVar != null) {
            oVar.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.f27155a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void d(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f27160f;
        OnBackInvokedCallback onBackInvokedCallback = this.f27159e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f27161g) {
            f.f27168a.getClass();
            f.a(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f27161g = true;
        } else {
            if (z10 || !this.f27161g) {
                return;
            }
            f.f27168a.getClass();
            f.b(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f27161g = false;
        }
    }

    public final void e() {
        boolean z10 = this.f27162h;
        boolean z11 = false;
        ArrayDeque<o> arrayDeque = this.f27157c;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator<o> it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (it.next().getIsEnabled()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f27162h = z11;
        if (z11 != z10) {
            D0.a<Boolean> aVar = this.f27156b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                d(z11);
            }
        }
    }
}
