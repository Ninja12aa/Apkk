package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.e;
import g5.r;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f509a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.collections.f f510b = new kotlin.collections.f();

    /* renamed from: c, reason: collision with root package name */
    private Function0 f511c;

    /* renamed from: d, reason: collision with root package name */
    private OnBackInvokedCallback f512d;

    /* renamed from: e, reason: collision with root package name */
    private OnBackInvokedDispatcher f513e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f514f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    private final class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, Cancellable {

        /* renamed from: b, reason: collision with root package name */
        private final androidx.lifecycle.e f515b;

        /* renamed from: e, reason: collision with root package name */
        private final j f516e;

        /* renamed from: f, reason: collision with root package name */
        private Cancellable f517f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f518g;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.e eVar, j jVar) {
            s5.h.f(eVar, "lifecycle");
            s5.h.f(jVar, "onBackPressedCallback");
            this.f518g = onBackPressedDispatcher;
            this.f515b = eVar;
            this.f516e = jVar;
            eVar.a(this);
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
            s5.h.f(lifecycleOwner, "source");
            s5.h.f(aVar, "event");
            if (aVar == e.a.ON_START) {
                this.f517f = this.f518g.c(this.f516e);
                return;
            }
            if (aVar == e.a.ON_STOP) {
                Cancellable cancellable = this.f517f;
                if (cancellable != null) {
                    cancellable.cancel();
                    return;
                }
                return;
            }
            if (aVar == e.a.ON_DESTROY) {
                cancel();
            }
        }

        @Override // androidx.activity.Cancellable
        public void cancel() {
            this.f515b.c(this);
            this.f516e.removeCancellable(this);
            Cancellable cancellable = this.f517f;
            if (cancellable != null) {
                cancellable.cancel();
            }
            this.f517f = null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class a extends s5.i implements Function0 {
        a() {
            super(0);
        }

        public final void a() {
            OnBackPressedDispatcher.this.g();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return r.f11914a;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends s5.i implements Function0 {
        b() {
            super(0);
        }

        public final void a() {
            OnBackPressedDispatcher.this.e();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return r.f11914a;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f521a = new c();

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Function0 function0) {
            s5.h.f(function0, "$onBackInvoked");
            function0.invoke();
        }

        @DoNotInline
        @NotNull
        public final OnBackInvokedCallback b(@NotNull final Function0<r> function0) {
            s5.h.f(function0, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.l
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.c.c(Function0.this);
                }
            };
        }

        @DoNotInline
        public final void d(@NotNull Object obj, int i6, @NotNull Object obj2) {
            s5.h.f(obj, "dispatcher");
            s5.h.f(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i6, (OnBackInvokedCallback) obj2);
        }

        @DoNotInline
        public final void e(@NotNull Object obj, @NotNull Object obj2) {
            s5.h.f(obj, "dispatcher");
            s5.h.f(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class d implements Cancellable {

        /* renamed from: b, reason: collision with root package name */
        private final j f522b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f523e;

        public d(OnBackPressedDispatcher onBackPressedDispatcher, j jVar) {
            s5.h.f(jVar, "onBackPressedCallback");
            this.f523e = onBackPressedDispatcher;
            this.f522b = jVar;
        }

        @Override // androidx.activity.Cancellable
        public void cancel() {
            this.f523e.f510b.remove(this.f522b);
            this.f522b.removeCancellable(this);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f522b.setEnabledChangedCallback$activity_release(null);
                this.f523e.g();
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f509a = runnable;
        if (Build.VERSION.SDK_INT >= 33) {
            this.f511c = new a();
            this.f512d = c.f521a.b(new b());
        }
    }

    public final void b(LifecycleOwner lifecycleOwner, j jVar) {
        s5.h.f(lifecycleOwner, "owner");
        s5.h.f(jVar, "onBackPressedCallback");
        androidx.lifecycle.e lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.b() != e.b.DESTROYED) {
            jVar.addCancellable(new LifecycleOnBackPressedCancellable(this, lifecycle, jVar));
            if (Build.VERSION.SDK_INT >= 33) {
                g();
                jVar.setEnabledChangedCallback$activity_release(this.f511c);
            }
        }
    }

    public final Cancellable c(j jVar) {
        s5.h.f(jVar, "onBackPressedCallback");
        this.f510b.add(jVar);
        d dVar = new d(this, jVar);
        jVar.addCancellable(dVar);
        if (Build.VERSION.SDK_INT >= 33) {
            g();
            jVar.setEnabledChangedCallback$activity_release(this.f511c);
        }
        return dVar;
    }

    public final boolean d() {
        kotlin.collections.f fVar = this.f510b;
        if (k.a(fVar) && fVar.isEmpty()) {
            return false;
        }
        Iterator<E> it = fVar.iterator();
        while (it.hasNext()) {
            if (((j) it.next()).isEnabled()) {
                return true;
            }
        }
        return false;
    }

    public final void e() {
        Object obj;
        kotlin.collections.f fVar = this.f510b;
        ListIterator<E> listIterator = fVar.listIterator(fVar.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                obj = listIterator.previous();
                if (((j) obj).isEnabled()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        j jVar = (j) obj;
        if (jVar != null) {
            jVar.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.f509a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void f(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        s5.h.f(onBackInvokedDispatcher, "invoker");
        this.f513e = onBackInvokedDispatcher;
        g();
    }

    public final void g() {
        boolean d6 = d();
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f513e;
        OnBackInvokedCallback onBackInvokedCallback = this.f512d;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback != null) {
            if (d6 && !this.f514f) {
                c.f521a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f514f = true;
            } else if (!d6 && this.f514f) {
                c.f521a.e(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f514f = false;
            }
        }
    }
}
