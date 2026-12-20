package p340v6;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import java.util.Objects;
import p079f.q;

/* JADX INFO: compiled from: MaterialBackOrchestrator.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f36663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final p340v6.b f36664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f36665c;

    /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
    public static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public OnBackInvokedCallback f36666a;

        private b() {
        }

        @Override // v6.c.d
        public void a(@NonNull View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f36666a);
            this.f36666a = null;
        }

        @Override // v6.c.d
        public void b(@NonNull p340v6.b bVar, @NonNull View view, boolean z10) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f36666a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackC = c(bVar);
                this.f36666a = onBackInvokedCallbackC;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z10 ? 1000000 : 0, onBackInvokedCallbackC);
            }
        }

        public OnBackInvokedCallback c(@NonNull p340v6.b bVar) {
            Objects.requireNonNull(bVar);
            return new q(bVar, 2);
        }
    }

    /* JADX INFO: renamed from: v6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
    public static class C0480c extends b {

        /* JADX INFO: renamed from: v6.c$c$a */
        /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
        public class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p340v6.b f36667a;

            public a(p340v6.b bVar) {
                this.f36667a = bVar;
            }

            public final void onBackCancelled() {
                if (C0480c.this.f36666a != null) {
                    this.f36667a.d();
                }
            }

            public final void onBackInvoked() {
                this.f36667a.b();
            }

            public final void onBackProgressed(@NonNull BackEvent backEvent) {
                if (C0480c.this.f36666a != null) {
                    this.f36667a.c(new p079f.b(backEvent));
                }
            }

            public final void onBackStarted(@NonNull BackEvent backEvent) {
                if (C0480c.this.f36666a != null) {
                    this.f36667a.a(new p079f.b(backEvent));
                }
            }
        }

        private C0480c() {
            super();
        }

        @Override // v6.c.b
        public final OnBackInvokedCallback c(@NonNull p340v6.b bVar) {
            return new a(bVar);
        }
    }

    /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
    public interface d {
        void a(@NonNull View view);

        void b(@NonNull p340v6.b bVar, @NonNull View view, boolean z10);
    }

    public <T extends View & p340v6.b> c(@NonNull T t10) {
        this(t10, t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NonNull p340v6.b bVar, @NonNull View view) {
        b bVar2;
        int i10 = Build.VERSION.SDK_INT;
        b bVar3 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i10 < 34) {
            bVar2 = i10 >= 33 ? new b() : bVar2;
            this.f36663a = bVar3;
            this.f36664b = bVar;
            this.f36665c = view;
        }
        bVar2 = new C0480c();
        bVar3 = bVar2;
        this.f36663a = bVar3;
        this.f36664b = bVar;
        this.f36665c = view;
    }
}
