package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class rg extends pg implements qg {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ tg f18316i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg(tg tgVar, Level level, boolean z10) {
        super(level, false);
        Objects.requireNonNull(tgVar);
        this.f18316i = tgVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1583c
    public final /* synthetic */ tg e() {
        return this.f18316i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1583c
    public final /* bridge */ /* synthetic */ rg g() {
        return this;
    }
}
