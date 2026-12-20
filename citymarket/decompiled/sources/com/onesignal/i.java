package com.onesignal;

/* loaded from: classes3.dex */
public abstract class i implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Thread currentThread = Thread.currentThread();
        aa.k.e(currentThread, "Thread.currentThread()");
        currentThread.setPriority(10);
    }
}
