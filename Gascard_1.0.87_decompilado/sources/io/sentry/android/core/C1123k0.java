package io.sentry.android.core;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.SentryDateProvider;
import io.sentry.SentryLevel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1123k0 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final IScopes f9308a;

    /* renamed from: b, reason: collision with root package name */
    public final Q f9309b;

    /* renamed from: c, reason: collision with root package name */
    public NetworkCapabilities f9310c = null;

    /* renamed from: d, reason: collision with root package name */
    public long f9311d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final SentryDateProvider f9312e;

    public C1123k0(IScopes iScopes, Q q6, SentryDateProvider sentryDateProvider) {
        io.sentry.util.a.s("Scopes are required", iScopes);
        this.f9308a = iScopes;
        io.sentry.util.a.s("BuildInfoProvider is required", q6);
        this.f9309b = q6;
        io.sentry.util.a.s("SentryDateProvider is required", sentryDateProvider);
        this.f9312e = sentryDateProvider;
    }

    public static Breadcrumb a(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("system");
        breadcrumb.setCategory("network.event");
        breadcrumb.setData("action", str);
        breadcrumb.setLevel(SentryLevel.INFO);
        return breadcrumb;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.f9308a.addBreadcrumb(a("NETWORK_AVAILABLE"));
        this.f9310c = null;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        C1121j0 c1121j0;
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        long e5 = this.f9312e.a().e();
        NetworkCapabilities networkCapabilities2 = this.f9310c;
        long j = this.f9311d;
        Q q6 = this.f9309b;
        if (networkCapabilities2 == null) {
            c1121j0 = new C1121j0(networkCapabilities, q6, e5);
        } else {
            C1121j0 c1121j02 = new C1121j0(networkCapabilities2, q6, j);
            c1121j0 = new C1121j0(networkCapabilities, q6, e5);
            int abs = Math.abs(c1121j02.f9303c - c1121j0.f9303c);
            int i6 = c1121j0.f9301a;
            int abs2 = Math.abs(c1121j02.f9301a - i6);
            int i7 = c1121j0.f9302b;
            int abs3 = Math.abs(c1121j02.f9302b - i7);
            if (Math.abs(c1121j02.f9304d - c1121j0.f9304d) / 1000000.0d < 5000.0d) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3 && abs > 5) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z3 && abs2 > Math.max(1000.0d, Math.abs(r7) * 0.1d)) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (!z3 && abs3 > Math.max(1000.0d, Math.abs(r10) * 0.1d)) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (c1121j02.f9305e == c1121j0.f9305e && c1121j02.f9306f.equals(c1121j0.f9306f) && z4 && z6 && z7) {
                c1121j0 = null;
            }
        }
        if (c1121j0 == null) {
            return;
        }
        this.f9310c = networkCapabilities;
        this.f9311d = e5;
        Breadcrumb a6 = a("NETWORK_CAPABILITIES_CHANGED");
        a6.setData("download_bandwidth", Integer.valueOf(c1121j0.f9301a));
        a6.setData("upload_bandwidth", Integer.valueOf(c1121j0.f9302b));
        a6.setData("vpn_active", Boolean.valueOf(c1121j0.f9305e));
        a6.setData("network_type", c1121j0.f9306f);
        int i8 = c1121j0.f9303c;
        if (i8 != 0) {
            a6.setData("signal_strength", Integer.valueOf(i8));
        }
        Hint hint = new Hint();
        hint.set("android:networkCapabilities", c1121j0);
        this.f9308a.addBreadcrumb(a6, hint);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        this.f9308a.addBreadcrumb(a("NETWORK_LOST"));
        this.f9310c = null;
    }
}
