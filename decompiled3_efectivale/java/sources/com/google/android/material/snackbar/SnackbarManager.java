package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class SnackbarManager {

    /* renamed from: c, reason: collision with root package name */
    private static SnackbarManager f9977c;

    /* renamed from: a, reason: collision with root package name */
    private final Object f9978a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final Handler f9979b = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    interface Callback {
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            SnackbarManager snackbarManager = SnackbarManager.this;
            android.support.v4.media.session.a.a(message.obj);
            snackbarManager.c(null);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class b {
    }

    private SnackbarManager() {
    }

    private boolean a(b bVar, int i6) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SnackbarManager b() {
        if (f9977c == null) {
            f9977c = new SnackbarManager();
        }
        return f9977c;
    }

    private boolean d(Callback callback) {
        return false;
    }

    void c(b bVar) {
        synchronized (this.f9978a) {
            a(bVar, 2);
        }
    }

    public void e(Callback callback) {
        synchronized (this.f9978a) {
            try {
                if (d(callback)) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(Callback callback) {
        synchronized (this.f9978a) {
            try {
                if (d(callback)) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
