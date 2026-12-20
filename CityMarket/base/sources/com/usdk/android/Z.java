package com.usdk.android;

/* JADX INFO: loaded from: classes3.dex */
public class Z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2661h f26124a;

    public Z(C2661h c2661h) {
        this.f26124a = c2661h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2661h c2661h = this.f26124a;
        D dA = D.a(c2661h.f26185b);
        c2661h.f26187d = dA;
        dA.show();
    }
}
