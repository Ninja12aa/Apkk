package com.google.mlkit.vision.common.internal;

import com.google.android.gms.tasks.OnFailureListener;

/* loaded from: classes2.dex */
final /* synthetic */ class zzb implements OnFailureListener {
    static final OnFailureListener zza = new zzb();

    private zzb() {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        MobileVisionBase.zzb.e("MobileVisionBase", "Error preloading model resource", exc);
    }
}
