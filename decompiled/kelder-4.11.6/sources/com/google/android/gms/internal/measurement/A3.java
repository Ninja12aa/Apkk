package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class A3 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final long f6736S;

    /* renamed from: T, reason: collision with root package name */
    public final long f6737T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f6738U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ F3 f6739V;

    public A3(F3 f32, boolean z2) {
        Objects.requireNonNull(f32);
        this.f6739V = f32;
        this.f6736S = System.currentTimeMillis();
        this.f6737T = SystemClock.elapsedRealtime();
        this.f6738U = z2;
    }

    public abstract void a();

    public void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        F3 f32 = this.f6739V;
        if (f32.f6831e) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e6) {
            f32.d(e6, false, this.f6738U);
            b();
        }
    }
}
