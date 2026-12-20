package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class RunnableC2573n2 implements Runnable {
    public void a() {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (AssertionError | Exception e10) {
            if (e10.getMessage() != null) {
                J1.c(e10.getMessage());
            } else {
                J1.c("Unknown error occurred");
            }
        }
    }
}
