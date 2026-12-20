package com.onesignal;

/* loaded from: classes3.dex */
class OSPermissionChangedInternalObserver {
    OSPermissionChangedInternalObserver() {
    }

    static void a(t2 t2Var) {
        if (w3.k0().c(new u2(w3.Y, (t2) t2Var.clone()))) {
            t2 t2Var2 = (t2) t2Var.clone();
            w3.Y = t2Var2;
            t2Var2.c();
        }
    }

    static void b(t2 t2Var) {
        if (!t2Var.a()) {
            j.d(0, w3.f25638b);
        }
        m4.t(w3.B());
    }

    void changed(t2 t2Var) {
        b(t2Var);
        a(t2Var);
    }
}
