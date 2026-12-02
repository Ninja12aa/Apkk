package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzel;
import com.google.android.gms.internal.measurement.zzes;
import com.google.android.gms.internal.measurement.zzgl;
import com.google.android.gms.internal.measurement.zzny;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class oa extends na {

    /* renamed from: g, reason: collision with root package name */
    private final zzes f8528g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ b f8529h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa(b bVar, String str, int i6, zzes zzesVar) {
        super(str, i6);
        this.f8529h = bVar;
        this.f8528g = zzesVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.na
    public final int a() {
        return this.f8528g.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.na
    public final boolean b() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.na
    public final boolean c() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k(Long l6, Long l7, zzgl zzglVar, boolean z6) {
        Object[] objArr;
        Object obj;
        zzny.zzc();
        boolean B = this.f8529h.f8546a.z().B(this.f8497a, b3.W);
        boolean zzg = this.f8528g.zzg();
        boolean zzh = this.f8528g.zzh();
        boolean zzi = this.f8528g.zzi();
        if (zzg || zzh || zzi) {
            objArr = true;
        } else {
            objArr = false;
        }
        Boolean bool = null;
        Integer num = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (z6 && objArr == false) {
            k3 v6 = this.f8529h.f8546a.b().v();
            Integer valueOf = Integer.valueOf(this.f8498b);
            if (this.f8528g.zzj()) {
                num = Integer.valueOf(this.f8528g.zza());
            }
            v6.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", valueOf, num);
            return true;
        }
        zzel zzb = this.f8528g.zzb();
        boolean zzg2 = zzb.zzg();
        if (zzglVar.zzr()) {
            if (!zzb.zzi()) {
                this.f8529h.f8546a.b().w().b("No number filter for long property. property", this.f8529h.f8546a.D().f(zzglVar.zzf()));
            } else {
                bool = na.j(na.h(zzglVar.zzb(), zzb.zzc()), zzg2);
            }
        } else if (zzglVar.zzq()) {
            if (!zzb.zzi()) {
                this.f8529h.f8546a.b().w().b("No number filter for double property. property", this.f8529h.f8546a.D().f(zzglVar.zzf()));
            } else {
                bool = na.j(na.g(zzglVar.zza(), zzb.zzc()), zzg2);
            }
        } else if (zzglVar.zzt()) {
            if (!zzb.zzk()) {
                if (!zzb.zzi()) {
                    this.f8529h.f8546a.b().w().b("No string or number filter defined. property", this.f8529h.f8546a.D().f(zzglVar.zzf()));
                } else if (x9.N(zzglVar.zzg())) {
                    bool = na.j(na.i(zzglVar.zzg(), zzb.zzc()), zzg2);
                } else {
                    this.f8529h.f8546a.b().w().c("Invalid user property value for Numeric number filter. property, value", this.f8529h.f8546a.D().f(zzglVar.zzf()), zzglVar.zzg());
                }
            } else {
                bool = na.j(na.f(zzglVar.zzg(), zzb.zzd(), this.f8529h.f8546a.b()), zzg2);
            }
        } else {
            this.f8529h.f8546a.b().w().b("User property has no value, property", this.f8529h.f8546a.D().f(zzglVar.zzf()));
        }
        k3 v7 = this.f8529h.f8546a.b().v();
        if (bool == null) {
            obj = "null";
        } else {
            obj = bool;
        }
        v7.b("Property filter result", obj);
        if (bool == null) {
            return false;
        }
        this.f8499c = Boolean.TRUE;
        if (zzi && !bool.booleanValue()) {
            return true;
        }
        if (!z6 || this.f8528g.zzg()) {
            this.f8500d = bool;
        }
        if (bool.booleanValue() && objArr != false && zzglVar.zzs()) {
            long zzc = zzglVar.zzc();
            if (l6 != null) {
                zzc = l6.longValue();
            }
            if (B && this.f8528g.zzg() && !this.f8528g.zzh() && l7 != null) {
                zzc = l7.longValue();
            }
            if (this.f8528g.zzh()) {
                this.f8502f = Long.valueOf(zzc);
            } else {
                this.f8501e = Long.valueOf(zzc);
            }
        }
        return true;
    }
}
