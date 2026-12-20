package com.google.mlkit.vision.barcode.internal;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_barcode.zzlt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzlu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzlv;
import com.google.android.gms.internal.mlkit_vision_barcode.zzlw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzlx;
import com.google.android.gms.internal.mlkit_vision_barcode.zzly;
import com.google.android.gms.internal.mlkit_vision_barcode.zzlz;
import com.google.android.gms.internal.mlkit_vision_barcode.zzma;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmc;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzme;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmf;
import com.google.mlkit.vision.barcode.Barcode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public final class zzk implements zzj {
    private final zzmf zza;

    public zzk(zzmf zzmfVar) {
        this.zza = zzmfVar;
    }

    private static Barcode.CalendarDateTime zzq(zzlu zzluVar) {
        if (zzluVar == null) {
            return null;
        }
        return new Barcode.CalendarDateTime(zzluVar.zza(), zzluVar.zzb(), zzluVar.zzc(), zzluVar.zzd(), zzluVar.zze(), zzluVar.zzf(), zzluVar.zzg(), zzluVar.zzh());
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Rect zza() {
        Point[] zze = this.zza.zze();
        if (zze == null) {
            return null;
        }
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MIN_VALUE;
        int i12 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        int i13 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        for (Point point : zze) {
            i12 = Math.min(i12, point.x);
            i10 = Math.max(i10, point.x);
            i13 = Math.min(i13, point.y);
            i11 = Math.max(i11, point.y);
        }
        return new Rect(i12, i13, i10, i11);
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Point[] zzb() {
        return this.zza.zze();
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final String zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final byte[] zzd() {
        return this.zza.zzd();
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final String zze() {
        return this.zza.zzb();
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final int zzf() {
        return this.zza.zza();
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final int zzg() {
        return this.zza.zzf();
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Barcode.Email zzh() {
        zzly zzg = this.zza.zzg();
        if (zzg == null) {
            return null;
        }
        return new Barcode.Email(zzg.zza(), zzg.zzb(), zzg.zzc(), zzg.zzd());
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Barcode.Phone zzi() {
        zzmb zzh = this.zza.zzh();
        if (zzh != null) {
            return new Barcode.Phone(zzh.zzb(), zzh.zza());
        }
        return null;
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Barcode.Sms zzj() {
        zzmc zzi = this.zza.zzi();
        if (zzi != null) {
            return new Barcode.Sms(zzi.zza(), zzi.zzb());
        }
        return null;
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Barcode.WiFi zzk() {
        zzme zzj = this.zza.zzj();
        if (zzj != null) {
            return new Barcode.WiFi(zzj.zza(), zzj.zzb(), zzj.zzc());
        }
        return null;
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Barcode.UrlBookmark zzl() {
        zzmd zzk = this.zza.zzk();
        if (zzk != null) {
            return new Barcode.UrlBookmark(zzk.zza(), zzk.zzb());
        }
        return null;
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Barcode.GeoPoint zzm() {
        zzlz zzl = this.zza.zzl();
        if (zzl != null) {
            return new Barcode.GeoPoint(zzl.zza(), zzl.zzb());
        }
        return null;
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Barcode.CalendarEvent zzn() {
        zzlv zzm = this.zza.zzm();
        if (zzm != null) {
            return new Barcode.CalendarEvent(zzm.zza(), zzm.zzb(), zzm.zzc(), zzm.zzd(), zzm.zze(), zzq(zzm.zzf()), zzq(zzm.zzg()));
        }
        return null;
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Barcode.ContactInfo zzo() {
        zzlw zzn = this.zza.zzn();
        if (zzn == null) {
            return null;
        }
        zzma zza = zzn.zza();
        Barcode.PersonName personName = zza != null ? new Barcode.PersonName(zza.zza(), zza.zzb(), zza.zzc(), zza.zzd(), zza.zze(), zza.zzf(), zza.zzg()) : null;
        String zzb = zzn.zzb();
        String zzc = zzn.zzc();
        zzmb[] zzd = zzn.zzd();
        ArrayList arrayList = new ArrayList();
        if (zzd != null) {
            for (zzmb zzmbVar : zzd) {
                if (zzmbVar != null) {
                    arrayList.add(new Barcode.Phone(zzmbVar.zzb(), zzmbVar.zza()));
                }
            }
        }
        zzly[] zze = zzn.zze();
        ArrayList arrayList2 = new ArrayList();
        if (zze != null) {
            for (zzly zzlyVar : zze) {
                if (zzlyVar != null) {
                    arrayList2.add(new Barcode.Email(zzlyVar.zza(), zzlyVar.zzb(), zzlyVar.zzc(), zzlyVar.zzd()));
                }
            }
        }
        List asList = zzn.zzf() != null ? Arrays.asList((String[]) Preconditions.checkNotNull(zzn.zzf())) : new ArrayList();
        zzlt[] zzg = zzn.zzg();
        ArrayList arrayList3 = new ArrayList();
        if (zzg != null) {
            for (zzlt zzltVar : zzg) {
                if (zzltVar != null) {
                    arrayList3.add(new Barcode.Address(zzltVar.zza(), zzltVar.zzb()));
                }
            }
        }
        return new Barcode.ContactInfo(personName, zzb, zzc, arrayList, arrayList2, asList, arrayList3);
    }

    @Override // com.google.mlkit.vision.barcode.internal.zzj
    public final Barcode.DriverLicense zzp() {
        zzlx zzo = this.zza.zzo();
        if (zzo != null) {
            return new Barcode.DriverLicense(zzo.zza(), zzo.zzb(), zzo.zzc(), zzo.zzd(), zzo.zze(), zzo.zzf(), zzo.zzg(), zzo.zzh(), zzo.zzi(), zzo.zzj(), zzo.zzk(), zzo.zzl(), zzo.zzm(), zzo.zzn());
        }
        return null;
    }
}
