package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzah implements zzay {
    private final OutputStream zza;

    private zzah(OutputStream outputStream) {
        this.zza = outputStream;
    }

    public static zzay zza(OutputStream outputStream) {
        return new zzah(outputStream);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzay
    public final void zzb(zzho zzhoVar) throws IOException {
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzay
    public final void zzc(zzir zzirVar) throws IOException {
        try {
            zzirVar.zzq(this.zza);
        } finally {
            this.zza.close();
        }
    }
}
