package com.google.android.gms.internal.measurement;

import java.util.UUID;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.rf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1852rf extends Xf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.common.collect.V f18311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.common.collect.V f18312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public UUID f18313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f18315e;

    public final C1869sf a() {
        com.google.common.collect.V v10;
        com.google.common.collect.V v11;
        UUID uuid;
        if (this.f18315e == 1 && (v10 = this.f18311a) != null && (v11 = this.f18312b) != null && (uuid = this.f18313c) != null) {
            return new C1869sf(v10, v11, uuid, this.f18314d, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18311a == null) {
            sb2.append(" spansNames");
        }
        if (this.f18312b == null) {
            sb2.append(" extras");
        }
        if (this.f18313c == null) {
            sb2.append(" rootTraceId");
        }
        if (this.f18315e == 0) {
            sb2.append(" rootDurationMs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
