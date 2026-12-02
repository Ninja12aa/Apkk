package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzuf extends zzpv implements Api.ApiOptions.HasOptions {
    private final String zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzuf(String str, zzud zzudVar) {
        this.zzb = Preconditions.checkNotEmpty(str, "A valid API key must be provided");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzuf)) {
            return false;
        }
        zzuf zzufVar = (zzuf) obj;
        return Objects.equal(this.zzb, zzufVar.zzb) && this.zza == zzufVar.zza;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zzb) + (1 ^ (this.zza ? 1 : 0));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpv
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzuf clone() {
        return new zzuf(Preconditions.checkNotEmpty(this.zzb), null);
    }

    public final String zzc() {
        return this.zzb;
    }
}
