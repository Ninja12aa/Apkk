package com.google.android.gms.internal.mlkit_common;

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
public final class zzjl implements zzja {
    private final Provider<Transport<byte[]>> zza;
    private final Provider<Transport<byte[]>> zzb;
    private final zziu zzc;

    public zzjl(Context context, zziu zziuVar) {
        this.zzc = zziuVar;
        TransportRuntime.initialize(context);
        final TransportFactory newFactory = TransportRuntime.getInstance().newFactory(CCTDestination.INSTANCE);
        this.zza = new Lazy(new Provider(newFactory) { // from class: com.google.android.gms.internal.mlkit_common.zzjg
            private final TransportFactory zza;

            {
                this.zza = newFactory;
            }

            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return this.zza.getTransport("FIREBASE_ML_SDK", byte[].class, Encoding.of("json"), zzjj.zza);
            }
        });
        this.zzb = new Lazy(new Provider(newFactory) { // from class: com.google.android.gms.internal.mlkit_common.zzjh
            private final TransportFactory zza;

            {
                this.zza = newFactory;
            }

            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return this.zza.getTransport("FIREBASE_ML_SDK", byte[].class, Encoding.of("proto"), zzji.zza);
            }
        });
    }

    static Event<byte[]> zzb(zziu zziuVar, zzis zzisVar) {
        int zze = zziuVar.zze();
        int i10 = zzjk.zza[zziuVar.zzd().ordinal()];
        return i10 != 1 ? i10 != 2 ? Event.ofData(zzisVar.zza(zze, false)) : Event.ofTelemetry(zzisVar.zza(zze, false)) : Event.ofUrgent(zzisVar.zza(zze, false));
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzja
    public final void zza(zzis zzisVar) {
        (this.zzc.zze() == 0 ? this.zza : this.zzb).get().send(zzb(this.zzc, zzisVar));
    }
}
