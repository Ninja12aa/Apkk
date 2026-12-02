package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
final class zznf extends zzne<zznp> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzne
    public final int zza(Map.Entry<?, ?> entry) {
        return 202056002;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzne
    public final zzni<zznp> zzb(Object obj) {
        return ((zzno) obj).zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzne
    public final zzni<zznp> zzc(Object obj) {
        return ((zzno) obj).zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzne
    public final Object zzd(zznd zzndVar, zzov zzovVar, int i) {
        return zzndVar.zzc(zzovVar, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzne
    public final void zze(Object obj) {
        ((zzno) obj).zzb.zzh();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzne
    public final boolean zzf(zzov zzovVar) {
        return zzovVar instanceof zzno;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzne
    public final void zzg(zzmz zzmzVar, Map.Entry<?, ?> entry) throws IOException {
        zzql zzqlVar = zzql.DOUBLE;
        switch (r0.zzc) {
            case DOUBLE:
                zzpj.zzL(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case FLOAT:
                zzpj.zzP(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case INT64:
                zzpj.zzS(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case UINT64:
                zzpj.zzaa(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case INT32:
                zzpj.zzR(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case FIXED64:
                zzpj.zzO(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case FIXED32:
                zzpj.zzN(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case BOOL:
                zzpj.zzJ(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case STRING:
                zzpj.zzY(202056002, (List) entry.getValue(), zzmzVar);
                return;
            case GROUP:
                List list = (List) entry.getValue();
                if (list == null || list.isEmpty()) {
                    return;
                }
                zzpj.zzQ(202056002, (List) entry.getValue(), zzmzVar, zzpe.zza().zzb(list.get(0).getClass()));
                return;
            case MESSAGE:
                List list2 = (List) entry.getValue();
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                zzpj.zzT(202056002, (List) entry.getValue(), zzmzVar, zzpe.zza().zzb(list2.get(0).getClass()));
                return;
            case BYTES:
                zzpj.zzK(202056002, (List) entry.getValue(), zzmzVar);
                return;
            case UINT32:
                zzpj.zzZ(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case ENUM:
                zzpj.zzR(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case SFIXED32:
                zzpj.zzU(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case SFIXED64:
                zzpj.zzV(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case SINT32:
                zzpj.zzW(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            case SINT64:
                zzpj.zzX(202056002, (List) entry.getValue(), zzmzVar, false);
                return;
            default:
                return;
        }
    }
}
