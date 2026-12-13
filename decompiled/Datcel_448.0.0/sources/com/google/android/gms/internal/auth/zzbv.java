package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;
import com.google.android.gms.common.internal.D;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class zzbv implements s {
    private final Status zza;
    private final String zzb;

    public zzbv(Status status) {
        D.g(status);
        this.zza = status;
        this.zzb = StringUtils.EMPTY;
    }

    public final String getSpatulaHeader() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        return this.zza;
    }

    public zzbv(String str) {
        D.g(str);
        this.zzb = str;
        this.zza = Status.f9974e;
    }
}
