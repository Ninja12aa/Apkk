package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC2395t;
import java.util.UUID;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.sf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1869sf extends Yf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2395t f18363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2395t f18364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UUID f18365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18366d;

    public /* synthetic */ C1869sf(AbstractC2395t abstractC2395t, AbstractC2395t abstractC2395t2, UUID uuid, long j10, byte[] bArr) {
        this.f18363a = abstractC2395t;
        this.f18364b = abstractC2395t2;
        this.f18365c = uuid;
        this.f18366d = j10;
    }

    @Override // com.google.android.gms.internal.measurement.Yf
    public final AbstractC2395t a() {
        return this.f18363a;
    }

    @Override // com.google.android.gms.internal.measurement.Yf
    public final AbstractC2395t b() {
        return this.f18364b;
    }

    @Override // com.google.android.gms.internal.measurement.Yf
    public final UUID c() {
        return this.f18365c;
    }

    @Override // com.google.android.gms.internal.measurement.Yf
    public final long d() {
        return this.f18366d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Yf) {
            Yf yf = (Yf) obj;
            if (this.f18363a.equals(yf.a()) && this.f18364b.equals(yf.b()) && this.f18365c.equals(yf.c()) && this.f18366d == yf.d()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f18363a.hashCode() ^ 1000003) * 1000003) ^ this.f18364b.hashCode()) * 1000003) ^ this.f18365c.hashCode();
        long j10 = this.f18366d;
        return (iHashCode * 1000003) ^ ((int) ((j10 >>> 32) ^ j10));
    }
}
