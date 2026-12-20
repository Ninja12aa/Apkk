package androidx.activity;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.i;
import androidx.lifecycle.o;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f897a;

    /* renamed from: c, reason: collision with root package name */
    private androidx.core.util.a f899c;

    /* renamed from: d, reason: collision with root package name */
    private OnBackInvokedCallback f900d;

    /* renamed from: e, reason: collision with root package name */
    private OnBackInvokedDispatcher f901e;

    /* renamed from: b, reason: collision with root package name */
    final ArrayDeque f898b = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private boolean f902f = false;

    private class LifecycleOnBackPressedCancellable implements androidx.lifecycle.m, androidx.activity.a {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.i f903a;

        /* renamed from: b, reason: collision with root package name */
        private final h f904b;

        /* renamed from: c, reason: collision with root package name */
        private androidx.activity.a f905c;

        LifecycleOnBackPressedCancellable(androidx.lifecycle.i iVar, h hVar) {
            this.f903a = iVar;
            this.f904b = hVar;
            iVar.a(this);
        }

        @Override // androidx.lifecycle.m
        public void c(o oVar, i.a aVar) {
            if (aVar == i.a.ON_START) {
                this.f905c = OnBackPressedDispatcher.this.c(this.f904b);
                return;
            }
            if (aVar != i.a.ON_STOP) {
                if (aVar == i.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.a aVar2 = this.f905c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f903a.c(this);
            this.f904b.removeCancellable(this);
            androidx.activity.a aVar = this.f905c;
            if (aVar != null) {
                aVar.cancel();
                this.f905c = null;
            }
        }
    }

    static class a {
        static OnBackInvokedCallback a(Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new k(runnable);
        }

        static void b(Object obj, int i10, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) obj2);
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class b implements androidx.activity.a {

        /* renamed from: a, reason: collision with root package name */
        private final h f907a;

        b(h hVar) {
            this.f907a = hVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f898b.remove(this.f907a);
            this.f907a.removeCancellable(this);
            if (androidx.core.os.a.d()) {
                this.f907a.setIsEnabledConsumer(null);
                OnBackPressedDispatcher.this.h();
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f897a = runnable;
        if (androidx.core.os.a.d()) {
            this.f899c = new androidx.core.util.a() { // from class: androidx.activity.i
                @Override // androidx.core.util.a
                public final void accept(Object obj) {
                    OnBackPressedDispatcher.this.e((Boolean) obj);
                }
            };
            this.f900d = a.a(new Runnable() { // from class: androidx.activity.j
                @Override // java.lang.Runnable
                public final void run() {
                    OnBackPressedDispatcher.this.f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Boolean bool) {
        if (androidx.core.os.a.d()) {
            h();
        }
    }

    public void b(o oVar, h hVar) {
        androidx.lifecycle.i lifecycle = oVar.getLifecycle();
        if (lifecycle.b() == i.b.DESTROYED) {
            return;
        }
        hVar.addCancellable(new LifecycleOnBackPressedCancellable(lifecycle, hVar));
        if (androidx.core.os.a.d()) {
            h();
            hVar.setIsEnabledConsumer(this.f899c);
        }
    }

    androidx.activity.a c(h hVar) {
        this.f898b.add(hVar);
        b bVar = new b(hVar);
        hVar.addCancellable(bVar);
        if (androidx.core.os.a.d()) {
            h();
            hVar.setIsEnabledConsumer(this.f899c);
        }
        return bVar;
    }

    public boolean d() {
        Iterator descendingIterator = this.f898b.descendingIterator();
        while (descendingIterator.hasNext()) {
            if (((h) descendingIterator.next()).isEnabled()) {
                return true;
            }
        }
        return false;
    }

    public void f() {
        Iterator descendingIterator = this.f898b.descendingIterator();
        while (descendingIterator.hasNext()) {
            h hVar = (h) descendingIterator.next();
            if (hVar.isEnabled()) {
                hVar.handleOnBackPressed();
                return;
            }
        }
        Runnable runnable = this.f897a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void g(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        this.f901e = onBackInvokedDispatcher;
        h();
    }

    void h() {
        boolean d10 = d();
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f901e;
        if (onBackInvokedDispatcher != null) {
            if (d10 && !this.f902f) {
                a.b(onBackInvokedDispatcher, 0, this.f900d);
                this.f902f = true;
            } else {
                if (d10 || !this.f902f) {
                    return;
                }
                a.c(onBackInvokedDispatcher, this.f900d);
                this.f902f = false;
            }
        }
    }
}
