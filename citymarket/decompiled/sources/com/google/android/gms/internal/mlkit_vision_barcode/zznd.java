package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zznc;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class zznd<MessageType extends zznd<MessageType, BuilderType>, BuilderType extends zznc<MessageType, BuilderType>> implements zzpr {
    protected int zza = 0;

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpr
    public final zzns zzc() {
        try {
            zzno zzl = zzns.zzl(zzg());
            zzf(zzl.zzb());
            return zzl.zza();
        } catch (IOException e10) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    int zzd() {
        throw null;
    }

    void zze(int i10) {
        throw null;
    }
}
