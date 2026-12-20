package E0;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1458a;

    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    public static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f1459a;

        public a(View view) {
            this.f1459a = view;
        }

        public void a() {
            View view = this.f1459a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }

        public void b() {
            View viewFindViewById;
            View view = this.f1459a;
            if (view == null) {
                return;
            }
            if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                view.requestFocus();
                viewFindViewById = view;
            } else {
                viewFindViewById = view.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = view.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new RunnableC0604z(viewFindViewById, 0));
        }
    }

    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    public static class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f1460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WindowInsetsController f1461c;

        public b(@NonNull View view) {
            super(view);
            this.f1460b = view;
        }

        public b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f1461c = windowInsetsController;
        }

        /* JADX WARN: Type inference failed for: r4v0, types: [E0.D] */
        @Override // E0.A.a
        public final void a() {
            WindowInsetsController windowInsetsController = this.f1461c;
            View view = this.f1460b;
            if (windowInsetsController == null) {
                windowInsetsController = view != null ? view.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ?? r10 = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: E0.D
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i10) {
                    atomicBoolean.set((i10 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(r10);
            if (!atomicBoolean.get() && view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(r10);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // E0.A.a
        public final void b() {
            View view = this.f1460b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f1461c;
            if (windowInsetsController == null) {
                windowInsetsController = view != null ? view.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.b();
        }
    }

    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    public static class c {
    }

    public A(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f1458a = new b(view);
        } else {
            this.f1458a = new a(view);
        }
    }

    @Deprecated
    public A(@NonNull WindowInsetsController windowInsetsController) {
        this.f1458a = new b(windowInsetsController);
    }
}
