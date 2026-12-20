package com.medallia.digital.mobilesdk;

/* loaded from: classes3.dex */
class t4 implements Runnable {
    t4() {
    }

    public void a() {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (AssertionError | Exception e10) {
            z3.c(e10.getMessage() != null ? e10.getMessage() : "Unknown error occurred");
        }
    }
}
