package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.google.android.gms.internal.mlkit_vision_face_bundled.zznn;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzno;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public abstract class zzno<MessageType extends zzno<MessageType, BuilderType>, BuilderType extends zznn<MessageType, BuilderType>> extends zzns<MessageType, BuilderType> implements zzow {
    protected zzni<zznp> zzb = zzni.zzd();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzni<zznp> zzc() {
        if (this.zzb.zzk()) {
            this.zzb = this.zzb.clone();
        }
        return this.zzb;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List, Type, java.util.ArrayList] */
    public final <Type> Type zze(zznb<MessageType, Type> zznbVar) {
        zznq zznqVar = (zznq) zznbVar;
        if (zznqVar.zza == ((zzns) zzh(6, null, null))) {
            Type type = (Type) this.zzb.zze(zznqVar.zzd);
            if (type == null) {
                return zznqVar.zzb;
            }
            if (zznqVar.zzd.zzc.zza() != zzqm.ENUM) {
                return type;
            }
            ?? r1 = (Type) new ArrayList();
            for (Object obj : (List) type) {
                if (zznqVar.zzd.zzc.zza() != zzqm.ENUM) {
                    r1.add(obj);
                } else {
                    zznv<?> zznvVar = zznqVar.zzd.zza;
                    ((Integer) obj).intValue();
                    throw null;
                }
            }
            return r1;
        }
        throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
    }
}
