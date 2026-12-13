package com.google.android.recaptcha.internal;

import I7.p;
import kotlin.jvm.internal.l;
import x7.C1502k;

/* loaded from: classes.dex */
final class zzgr extends l implements p {
    final /* synthetic */ zzgd zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgr(zzgd zzgdVar, String str, int i9) {
        super(2);
        this.zza = zzgdVar;
        this.zzb = str;
        this.zzc = i9;
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Object[] objArr = (Object[]) obj;
        this.zza.zzi().zzb(this.zzb, (String) obj2);
        int i9 = this.zzc;
        if (i9 != -1) {
            this.zza.zzc().zze(i9, objArr);
        }
        return C1502k.f17666a;
    }
}
