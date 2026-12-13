package com.google.firebase.storage;

import H1.E;

/* loaded from: classes.dex */
public final /* synthetic */ class z implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11091a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f11092b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11093c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f11094d;

    public /* synthetic */ z(E e9, Object obj, s sVar, int i9) {
        this.f11091a = i9;
        this.f11092b = e9;
        this.f11093c = obj;
        this.f11094d = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11091a) {
            case 0:
                ((A) this.f11092b.f2523f).c(this.f11093c, this.f11094d);
                break;
            default:
                ((A) this.f11092b.f2523f).c(this.f11093c, this.f11094d);
                break;
        }
    }
}
