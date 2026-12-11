package com.google.android.gms.internal.measurement;

import com.facebook.hermes.intl.Constants;
import com.facebook.internal.ServerProtocol;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@23.2.0 */
/* loaded from: classes3.dex */
public final class zzrh implements zzrl {
    @Override // com.google.android.gms.internal.measurement.zzrl
    public final boolean zza(zzrg zzrgVar) {
        return zzrm.zza(zzrgVar.zza(), Constants.CASEFIRST_FALSE).equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
    }
}
