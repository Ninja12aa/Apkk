package com.google.android.gms.internal.p002firebaseauthapi;

import B2.v;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzqh {
    private final Map<zzqm, zznw<?, ?>> zza;
    private final Map<zzqj, zzns<?>> zzb;
    private final Map<zzqm, zzpk<?, ?>> zzc;
    private final Map<zzqj, zzpg<?>> zzd;

    private zzqh(zzqk zzqkVar) {
        this.zza = new HashMap(zzqkVar.zza);
        this.zzb = new HashMap(zzqkVar.zzb);
        this.zzc = new HashMap(zzqkVar.zzc);
        this.zzd = new HashMap(zzqkVar.zzd);
    }

    public final <SerializationT extends zzqi> zzbm zza(SerializationT serializationt, zzck zzckVar) {
        zzqj zzqjVar = new zzqj(serializationt.getClass(), serializationt.zzb());
        if (this.zzb.containsKey(zzqjVar)) {
            return this.zzb.get(zzqjVar).zza(serializationt, zzckVar);
        }
        throw new GeneralSecurityException(v.k("No Key Parser for requested key type ", String.valueOf(zzqjVar), " available"));
    }

    public final <SerializationT extends zzqi> boolean zzb(SerializationT serializationt) {
        return this.zzb.containsKey(new zzqj(serializationt.getClass(), serializationt.zzb()));
    }

    public final <SerializationT extends zzqi> boolean zzc(SerializationT serializationt) {
        return this.zzd.containsKey(new zzqj(serializationt.getClass(), serializationt.zzb()));
    }

    public final <SerializationT extends zzqi> zzce zza(SerializationT serializationt) {
        zzqj zzqjVar = new zzqj(serializationt.getClass(), serializationt.zzb());
        if (this.zzd.containsKey(zzqjVar)) {
            return this.zzd.get(zzqjVar).zza(serializationt);
        }
        throw new GeneralSecurityException(v.k("No Parameters Parser for requested key type ", String.valueOf(zzqjVar), " available"));
    }

    public final <KeyT extends zzbm, SerializationT extends zzqi> SerializationT zza(KeyT keyt, Class<SerializationT> cls, zzck zzckVar) {
        zzqm zzqmVar = new zzqm(keyt.getClass(), cls);
        if (this.zza.containsKey(zzqmVar)) {
            return (SerializationT) this.zza.get(zzqmVar).zza(keyt, zzckVar);
        }
        throw new GeneralSecurityException(v.k("No Key serializer for ", String.valueOf(zzqmVar), " available"));
    }

    public final <ParametersT extends zzce, SerializationT extends zzqi> SerializationT zza(ParametersT parameterst, Class<SerializationT> cls) {
        zzqm zzqmVar = new zzqm(parameterst.getClass(), cls);
        if (this.zzc.containsKey(zzqmVar)) {
            return (SerializationT) this.zzc.get(zzqmVar).zza(parameterst);
        }
        throw new GeneralSecurityException(v.k("No Key Format serializer for ", String.valueOf(zzqmVar), " available"));
    }
}
