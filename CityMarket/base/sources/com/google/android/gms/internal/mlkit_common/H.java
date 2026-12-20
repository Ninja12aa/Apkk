package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H implements G7.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18649a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18650b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G7.c f18651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D f18652d;

    public H(D d10) {
        this.f18652d = d10;
    }

    @Override // G7.g
    @NonNull
    public final G7.g add(String str) {
        if (this.f18649a) {
            throw new G7.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f18649a = true;
        this.f18652d.b(this.f18651c, str, this.f18650b);
        return this;
    }

    @Override // G7.g
    @NonNull
    public final G7.g add(boolean z10) {
        if (this.f18649a) {
            throw new G7.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f18649a = true;
        this.f18652d.c(this.f18651c, z10 ? 1 : 0, this.f18650b);
        return this;
    }
}
