package com.google.android.gms.common.internal;

import android.os.Bundle;
import u3.C1283b;

/* loaded from: classes.dex */
public final class K extends B {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC0571f f10118g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(AbstractC0571f abstractC0571f, int i9, Bundle bundle) {
        super(abstractC0571f, i9, bundle);
        this.f10118g = abstractC0571f;
    }

    @Override // com.google.android.gms.common.internal.B
    public final boolean a() {
        this.f10118g.zzc.a(C1283b.f16530e);
        return true;
    }

    @Override // com.google.android.gms.common.internal.B
    public final void b(C1283b c1283b) {
        AbstractC0571f abstractC0571f = this.f10118g;
        if (abstractC0571f.enableLocalFallback() && abstractC0571f.zzg()) {
            abstractC0571f.zzf(16);
        } else {
            abstractC0571f.zzc.a(c1283b);
            abstractC0571f.onConnectionFailed(c1283b);
        }
    }
}
