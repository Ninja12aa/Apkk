package com.huawei.agconnect;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class AGCRoutePolicy {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AGCRoutePolicy f22452b = new AGCRoutePolicy(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AGCRoutePolicy f22453c = new AGCRoutePolicy(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AGCRoutePolicy f22454d = new AGCRoutePolicy(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AGCRoutePolicy f22455e = new AGCRoutePolicy(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AGCRoutePolicy f22456f = new AGCRoutePolicy(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22457a;

    private AGCRoutePolicy(int i10) {
        this.f22457a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && AGCRoutePolicy.class == obj.getClass() && this.f22457a == ((AGCRoutePolicy) obj).f22457a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22457a)});
    }
}
