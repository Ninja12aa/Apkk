package io.sentry.android.core;

import android.net.NetworkCapabilities;
import android.os.Build;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1121j0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f9301a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9302b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9303c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9304d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9305e;

    /* renamed from: f, reason: collision with root package name */
    public final String f9306f;

    public C1121j0(NetworkCapabilities networkCapabilities, Q q6, long j) {
        int i6;
        io.sentry.util.a.s("NetworkCapabilities is required", networkCapabilities);
        io.sentry.util.a.s("BuildInfoProvider is required", q6);
        this.f9301a = networkCapabilities.getLinkDownstreamBandwidthKbps();
        this.f9302b = networkCapabilities.getLinkUpstreamBandwidthKbps();
        if (Build.VERSION.SDK_INT >= 29) {
            i6 = networkCapabilities.getSignalStrength();
        } else {
            i6 = 0;
        }
        this.f9303c = i6 > -100 ? i6 : 0;
        this.f9305e = networkCapabilities.hasTransport(4);
        String t6 = io.sentry.android.core.internal.util.c.t(networkCapabilities);
        this.f9306f = t6 == null ? "" : t6;
        this.f9304d = j;
    }
}
