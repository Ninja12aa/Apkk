package io.sentry;

import j$.time.Instant;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.b1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1143b1 extends P0 {

    /* renamed from: H, reason: collision with root package name */
    public final Instant f9793H = Instant.now();

    @Override // io.sentry.P0
    public final long e() {
        return (this.f9793H.getEpochSecond() * 1000000000) + r0.getNano();
    }
}
