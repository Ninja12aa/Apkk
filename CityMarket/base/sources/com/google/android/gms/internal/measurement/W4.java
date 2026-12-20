package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W4 extends AbstractC1589c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f17791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17793d;

    public final X4 a() {
        if (this.f17791b == 1 && this.f17790a != null && this.f17792c != 0 && this.f17793d != 0) {
            return new X4(this.f17790a, false, this.f17792c, null, this.f17793d, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f17790a == null) {
            sb2.append(" fileOwner");
        }
        if (this.f17791b == 0) {
            sb2.append(" hasDifferentDmaOwner");
        }
        if (this.f17792c == 0) {
            sb2.append(" fileChecks");
        }
        if (this.f17793d == 0) {
            sb2.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
