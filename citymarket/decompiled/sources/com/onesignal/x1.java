package com.onesignal;

import com.onesignal.w3;

/* loaded from: classes3.dex */
public abstract class x1 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f25709a = false;

    x1() {
    }

    abstract String a();

    abstract void b(w3.z zVar);

    boolean c() {
        return this.f25709a;
    }

    void d(boolean z10) {
        this.f25709a = z10;
    }

    public String toString() {
        return "OSInAppMessagePrompt{key=" + a() + " prompted=" + this.f25709a + '}';
    }
}
