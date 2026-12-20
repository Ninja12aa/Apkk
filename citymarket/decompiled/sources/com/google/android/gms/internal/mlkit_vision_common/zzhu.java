package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;

/* loaded from: classes.dex */
public final class zzhu implements zzhl {
    private final Provider<Transport<byte[]>> zza;
    private final Provider<Transport<byte[]>> zzb;
    private final zzhf zzc;

    public zzhu(Context context, zzhf zzhfVar) {
        this.zzc = zzhfVar;
        TransportRuntime.initialize(context);
        final TransportFactory newFactory = TransportRuntime.getInstance().newFactory(CCTDestination.INSTANCE);
        this.zza = new Lazy(new Provider(newFactory) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzhp
            private final TransportFactory zza;

            {
                this.zza = newFactory;
            }

            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return this.zza.getTransport("FIREBASE_ML_SDK", byte[].class, Encoding.of("json"), zzhs.zza);
            }
        });
        this.zzb = new Lazy(new Provider(newFactory) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzhq
            private final TransportFactory zza;

            {
                this.zza = newFactory;
            }

            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return this.zza.getTransport("FIREBASE_ML_SDK", byte[].class, Encoding.of("proto"), zzhr.zza);
            }
        });
    }

    static Event<byte[]> zzb(zzhf zzhfVar, zzhn zzhnVar) {
        int zze = zzhfVar.zze();
        int i10 = zzht.zza[zzhfVar.zzd().ordinal()];
        return i10 != 1 ? i10 != 2 ? Event.ofData(zzhnVar.zza(zze, false)) : Event.ofTelemetry(zzhnVar.zza(zze, false)) : Event.ofUrgent(zzhnVar.zza(zze, false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhl
    public final void zza(zzhn zzhnVar) {
        (this.zzc.zze() == 0 ? this.zza : this.zzb).get().send(zzb(this.zzc, zzhnVar));
    }
}
