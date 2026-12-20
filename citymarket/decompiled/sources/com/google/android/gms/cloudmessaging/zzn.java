package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import com.google.firebase.iid.MessengerIpcClient;

/* loaded from: classes.dex */
final class zzn extends zzq<Void> {
    zzn(int i10, int i11, Bundle bundle) {
        super(i10, 2, bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.zzq
    final void zza(Bundle bundle) {
        if (bundle.getBoolean(MessengerIpcClient.KEY_ACK, false)) {
            zza((zzn) null);
        } else {
            zza(new zzp(4, "Invalid response to one way request"));
        }
    }

    @Override // com.google.android.gms.cloudmessaging.zzq
    final boolean zza() {
        return true;
    }
}
