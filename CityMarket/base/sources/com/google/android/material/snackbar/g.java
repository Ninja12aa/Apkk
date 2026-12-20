package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: SnackbarManager.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static g f20305c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Object f20306a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Handler f20307b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: SnackbarManager.java */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NonNull Message message) {
            if (message.what != 0) {
                return false;
            }
            g gVar = g.this;
            c cVar = (c) message.obj;
            synchronized (gVar.f20306a) {
                if (cVar == null || cVar == null) {
                    b bVar = cVar.f20309a.get();
                    if (bVar != null) {
                        gVar.f20307b.removeCallbacksAndMessages(cVar);
                        bVar.a(2);
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    public interface b {
        void a(int i10);
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<b> f20309a;

        public c(int i10, b bVar) {
            this.f20309a = new WeakReference<>(bVar);
        }
    }

    private g() {
    }

    public static g a() {
        if (f20305c == null) {
            f20305c = new g();
        }
        return f20305c;
    }

    public final void b(BaseTransientBottomBar.e eVar) {
        synchronized (this.f20306a) {
        }
    }

    public final void c(BaseTransientBottomBar.e eVar) {
        synchronized (this.f20306a) {
        }
    }
}
