package com.google.android.gms.tasks;

import java.util.concurrent.ExecutionException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i implements zzae {

    /* renamed from: a, reason: collision with root package name */
    private final Object f8956a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final int f8957b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f8958c;

    /* renamed from: d, reason: collision with root package name */
    private int f8959d;

    /* renamed from: e, reason: collision with root package name */
    private int f8960e;

    /* renamed from: f, reason: collision with root package name */
    private int f8961f;

    /* renamed from: g, reason: collision with root package name */
    private Exception f8962g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f8963h;

    public i(int i6, a0 a0Var) {
        this.f8957b = i6;
        this.f8958c = a0Var;
    }

    private final void a() {
        if (this.f8959d + this.f8960e + this.f8961f == this.f8957b) {
            if (this.f8962g != null) {
                this.f8958c.q(new ExecutionException(this.f8960e + " out of " + this.f8957b + " underlying tasks failed", this.f8962g));
                return;
            }
            if (this.f8963h) {
                this.f8958c.s();
            } else {
                this.f8958c.r(null);
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void b() {
        synchronized (this.f8956a) {
            this.f8961f++;
            this.f8963h = true;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void c(Exception exc) {
        synchronized (this.f8956a) {
            this.f8960e++;
            this.f8962g = exc;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        synchronized (this.f8956a) {
            this.f8959d++;
            a();
        }
    }
}
