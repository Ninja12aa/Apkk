package com.google.android.gms.internal.p002firebaseauthapi;

import B2.v;
import com.google.android.gms.internal.p002firebaseauthapi.zzaje;
import com.google.android.gms.internal.p002firebaseauthapi.zzajf;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public abstract class zzajf<MessageType extends zzajf<MessageType, BuilderType>, BuilderType extends zzaje<MessageType, BuilderType>> implements zzamc {
    protected int zza = 0;

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    public final zzajp a_() {
        try {
            zzaju zzc = zzajp.zzc(zzl());
            zza(zzc.zzb());
            return zzc.zza();
        } catch (IOException e9) {
            throw new RuntimeException(v.k("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e9);
        }
    }

    public int zza(zzamv zzamvVar) {
        int zzi = zzi();
        if (zzi != -1) {
            return zzi;
        }
        int zza = zzamvVar.zza(this);
        zzb(zza);
        return zza;
    }

    public void zzb(int i9) {
        throw new UnsupportedOperationException();
    }

    public int zzi() {
        throw new UnsupportedOperationException();
    }

    public final byte[] zzk() {
        try {
            byte[] bArr = new byte[zzl()];
            zzakg zzb = zzakg.zzb(bArr);
            zza(zzb);
            zzb.zzb();
            return bArr;
        } catch (IOException e9) {
            throw new RuntimeException(v.k("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e9);
        }
    }

    public final void zza(OutputStream outputStream) {
        zzakg zza = zzakg.zza(outputStream, zzakg.zzf(zzl()));
        zza(zza);
        zza.zzc();
    }
}
