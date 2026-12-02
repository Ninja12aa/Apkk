package io.sentry.android.core;

import android.os.Process;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import io.sentry.C1186w0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1120j implements io.sentry.G {

    /* renamed from: a, reason: collision with root package name */
    public long f9297a;

    /* renamed from: b, reason: collision with root package name */
    public long f9298b;

    /* renamed from: c, reason: collision with root package name */
    public long f9299c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9300d;

    @Override // io.sentry.G
    public final void a(C1186w0 c1186w0) {
        if (!this.f9300d) {
            return;
        }
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long j = elapsedRealtimeNanos - this.f9297a;
        this.f9297a = elapsedRealtimeNanos;
        long elapsedCpuTime = Process.getElapsedCpuTime() * 1000000;
        long j6 = elapsedCpuTime - this.f9298b;
        this.f9298b = elapsedCpuTime;
        c1186w0.f10454a = ((j6 / j) / this.f9299c) * 100.0d;
        c1186w0.f10455b = true;
    }

    @Override // io.sentry.G
    public final void b() {
        this.f9300d = true;
        this.f9299c = Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        this.f9297a = SystemClock.elapsedRealtimeNanos();
        this.f9298b = Process.getElapsedCpuTime() * 1000000;
    }
}
