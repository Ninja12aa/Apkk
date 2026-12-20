package com.google.android.gms.internal.mlkit_vision_barcode;

import N7.b;
import U4.c;
import U4.d;
import U4.h;
import U4.i;
import X4.o;
import X4.r;
import android.content.Context;
import com.google.android.datatransport.Priority;
import p261q7.n;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwx implements zzwf {
    private b zza;
    private final b zzb;
    private final zzwh zzc;

    public zzwx(Context context, zzwh zzwhVar) {
        this.zzc = zzwhVar;
        V4.a aVar = V4.a.f8501e;
        r.b(context);
        final o oVarC = r.a().c(aVar);
        if (V4.a.f8500d.contains(c.a("json"))) {
            this.zza = new n(new b() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzwu
                @Override // N7.b
                public final Object get() {
                    return oVarC.a("FIREBASE_ML_SDK", c.a("json"), new h() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzww
                        @Override // U4.h
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.zzb = new n(new b() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzwv
            @Override // N7.b
            public final Object get() {
                return oVarC.a("FIREBASE_ML_SDK", c.a("proto"), new h() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzwt
                    @Override // U4.h
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    public static d zzb(zzwh zzwhVar, zzwe zzweVar) {
        int iZza = zzwhVar.zza();
        return zzweVar.zza() != 0 ? new U4.a(null, zzweVar.zze(iZza, false), Priority.DEFAULT, null, null) : new U4.a(null, zzweVar.zze(iZza, false), Priority.VERY_LOW, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzwf
    public final void zza(zzwe zzweVar) {
        if (this.zzc.zza() != 0) {
            ((i) this.zzb.get()).b(zzb(this.zzc, zzweVar));
            return;
        }
        b bVar = this.zza;
        if (bVar != null) {
            ((i) bVar.get()).b(zzb(this.zzc, zzweVar));
        }
    }
}
