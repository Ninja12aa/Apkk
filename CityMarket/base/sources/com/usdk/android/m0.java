package com.usdk.android;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class m0 implements C2655b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26242a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2669p.a f26243b;

    public m0(C2669p c2669p, C2669p.a aVar) {
        this.f26243b = aVar;
    }

    public final synchronized void a() {
        try {
            if (this.f26242a) {
                Log.d("p", "Second init image callback received");
                C2661h.d.a aVar = (C2661h.d.a) this.f26243b;
                aVar.getClass();
                Log.d("h", "Got images");
                C2661h.d.this.d(aVar.f26199a);
            } else {
                Log.d("p", "First init image callback received");
                this.f26242a = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
