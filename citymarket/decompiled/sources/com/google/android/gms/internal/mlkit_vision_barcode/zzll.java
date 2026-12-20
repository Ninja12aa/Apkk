package com.google.android.gms.internal.mlkit_vision_barcode;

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
public final class zzll implements zzlc {
    private final Provider<Transport<byte[]>> zza;
    private final Provider<Transport<byte[]>> zzb;
    private final zzkv zzc;

    public zzll(Context context, zzkv zzkvVar) {
        this.zzc = zzkvVar;
        TransportRuntime.initialize(context);
        final TransportFactory newFactory = TransportRuntime.getInstance().newFactory(CCTDestination.INSTANCE);
        this.zza = new Lazy(new Provider(newFactory) { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzlg
            private final TransportFactory zza;

            {
                this.zza = newFactory;
            }

            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return this.zza.getTransport("FIREBASE_ML_SDK", byte[].class, Encoding.of("json"), zzlj.zza);
            }
        });
        this.zzb = new Lazy(new Provider(newFactory) { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzlh
            private final TransportFactory zza;

            {
                this.zza = newFactory;
            }

            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return this.zza.getTransport("FIREBASE_ML_SDK", byte[].class, Encoding.of("proto"), zzli.zza);
            }
        });
    }

    static Event<byte[]> zzb(zzkv zzkvVar, zzle zzleVar) {
        int zze = zzkvVar.zze();
        int i10 = zzlk.zza[zzkvVar.zzd().ordinal()];
        return i10 != 1 ? i10 != 2 ? Event.ofData(zzleVar.zza(zze, false)) : Event.ofTelemetry(zzleVar.zza(zze, false)) : Event.ofUrgent(zzleVar.zza(zze, false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzlc
    public final void zza(zzle zzleVar) {
        (this.zzc.zze() == 0 ? this.zza : this.zzb).get().send(zzb(this.zzc, zzleVar));
    }
}
