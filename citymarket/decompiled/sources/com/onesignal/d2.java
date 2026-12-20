package com.onesignal;

import com.onesignal.w3;

/* loaded from: classes3.dex */
class d2 implements e2 {
    d2() {
    }

    @Override // com.onesignal.e2
    public void a(String str, Throwable th) {
        w3.b(w3.w.ERROR, str, th);
    }

    @Override // com.onesignal.e2
    public void b(String str) {
        w3.a(w3.w.DEBUG, str);
    }

    @Override // com.onesignal.e2
    public void c(String str) {
        w3.a(w3.w.ERROR, str);
    }

    @Override // com.onesignal.e2
    public void d(String str) {
        w3.a(w3.w.WARN, str);
    }

    @Override // com.onesignal.e2
    public void g(String str) {
        w3.a(w3.w.INFO, str);
    }

    @Override // com.onesignal.e2
    public void h(String str) {
        w3.a(w3.w.VERBOSE, str);
    }
}
