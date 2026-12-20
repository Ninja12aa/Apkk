package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import com.google.android.gms.location.places.Place;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzds<T> implements zzef<T> {
    private static final Unsafe zzmh = zzfd.zzef();
    private final int[] zzmi;
    private final Object[] zzmj;
    private final int zzmk;
    private final int zzml;
    private final int zzmm;
    private final zzdo zzmn;
    private final boolean zzmo;
    private final boolean zzmp;
    private final boolean zzmq;
    private final boolean zzmr;
    private final int[] zzms;
    private final int[] zzmt;
    private final int[] zzmu;
    private final zzdw zzmv;
    private final zzcy zzmw;
    private final zzex<?, ?> zzmx;
    private final zzbu<?> zzmy;
    private final zzdj zzmz;

    private zzds(int[] iArr, Object[] objArr, int i10, int i11, int i12, zzdo zzdoVar, boolean z10, boolean z11, int[] iArr2, int[] iArr3, int[] iArr4, zzdw zzdwVar, zzcy zzcyVar, zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdj zzdjVar) {
        this.zzmi = iArr;
        this.zzmj = objArr;
        this.zzmk = i10;
        this.zzml = i11;
        this.zzmm = i12;
        this.zzmp = zzdoVar instanceof zzcg;
        this.zzmq = z10;
        this.zzmo = zzbuVar != null && zzbuVar.zze(zzdoVar);
        this.zzmr = false;
        this.zzms = iArr2;
        this.zzmt = iArr3;
        this.zzmu = iArr4;
        this.zzmv = zzdwVar;
        this.zzmw = zzcyVar;
        this.zzmx = zzexVar;
        this.zzmy = zzbuVar;
        this.zzmn = zzdoVar;
        this.zzmz = zzdjVar;
    }

    private static int zza(int i10, byte[] bArr, int i11, int i12, Object obj, zzay zzayVar) {
        return zzax.zza(i10, bArr, i11, i12, zzn(obj), zzayVar);
    }

    private final zzef zzad(int i10) {
        int i11 = (i10 / 4) << 1;
        zzef zzefVar = (zzef) this.zzmj[i11];
        if (zzefVar != null) {
            return zzefVar;
        }
        zzef<T> zze = zzea.zzcm().zze((Class) this.zzmj[i11 + 1]);
        this.zzmj[i11] = zze;
        return zze;
    }

    private final Object zzae(int i10) {
        return this.zzmj[(i10 / 4) << 1];
    }

    private final zzck<?> zzaf(int i10) {
        return (zzck) this.zzmj[((i10 / 4) << 1) + 1];
    }

    private final int zzag(int i10) {
        return this.zzmi[i10 + 1];
    }

    private final int zzah(int i10) {
        return this.zzmi[i10 + 2];
    }

    private final int zzai(int i10) {
        int i11 = this.zzmk;
        if (i10 >= i11) {
            int i12 = this.zzmm;
            if (i10 < i12) {
                int i13 = (i10 - i11) << 2;
                if (this.zzmi[i13] == i10) {
                    return i13;
                }
                return -1;
            }
            if (i10 <= this.zzml) {
                int i14 = i12 - i11;
                int length = (this.zzmi.length / 4) - 1;
                while (i14 <= length) {
                    int i15 = (length + i14) >>> 1;
                    int i16 = i15 << 2;
                    int i17 = this.zzmi[i16];
                    if (i10 == i17) {
                        return i16;
                    }
                    if (i10 < i17) {
                        length = i15 - 1;
                    } else {
                        i14 = i15 + 1;
                    }
                }
            }
        }
        return -1;
    }

    private final void zzb(T t10, int i10) {
        if (this.zzmq) {
            return;
        }
        int zzah = zzah(i10);
        long j10 = zzah & 1048575;
        zzfd.zza((Object) t10, j10, zzfd.zzj(t10, j10) | (1 << (zzah >>> 20)));
    }

    private static <E> List<E> zzd(Object obj, long j10) {
        return (List) zzfd.zzo(obj, j10);
    }

    private static <T> double zze(T t10, long j10) {
        return ((Double) zzfd.zzo(t10, j10)).doubleValue();
    }

    private static <T> float zzf(T t10, long j10) {
        return ((Float) zzfd.zzo(t10, j10)).floatValue();
    }

    private static <T> int zzg(T t10, long j10) {
        return ((Integer) zzfd.zzo(t10, j10)).intValue();
    }

    private static <T> long zzh(T t10, long j10) {
        return ((Long) zzfd.zzo(t10, j10)).longValue();
    }

    private static <T> boolean zzi(T t10, long j10) {
        return ((Boolean) zzfd.zzo(t10, j10)).booleanValue();
    }

    private static zzey zzn(Object obj) {
        zzcg zzcgVar = (zzcg) obj;
        zzey zzeyVar = zzcgVar.zzjp;
        if (zzeyVar != zzey.zzea()) {
            return zzeyVar;
        }
        zzey zzeb = zzey.zzeb();
        zzcgVar.zzjp = zzeb;
        return zzeb;
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final boolean equals(T t10, T t11) {
        int length = this.zzmi.length;
        for (int i10 = 0; i10 < length; i10 += 4) {
            int zzag = zzag(i10);
            long j10 = zzag & 1048575;
            switch ((zzag & 267386880) >>> 20) {
                case 0:
                    if (zzc(t10, t11, i10) && zzfd.zzk(t10, j10) == zzfd.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzc(t10, t11, i10) && zzfd.zzj(t10, j10) == zzfd.zzj(t11, j10)) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzc(t10, t11, i10) && zzfd.zzk(t10, j10) == zzfd.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzc(t10, t11, i10) && zzfd.zzk(t10, j10) == zzfd.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzc(t10, t11, i10) && zzfd.zzj(t10, j10) == zzfd.zzj(t11, j10)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzc(t10, t11, i10) && zzfd.zzk(t10, j10) == zzfd.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzc(t10, t11, i10) && zzfd.zzj(t10, j10) == zzfd.zzj(t11, j10)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzc(t10, t11, i10) && zzfd.zzl(t10, j10) == zzfd.zzl(t11, j10)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzc(t10, t11, i10) && zzeh.zzd(zzfd.zzo(t10, j10), zzfd.zzo(t11, j10))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzc(t10, t11, i10) && zzeh.zzd(zzfd.zzo(t10, j10), zzfd.zzo(t11, j10))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzc(t10, t11, i10) && zzeh.zzd(zzfd.zzo(t10, j10), zzfd.zzo(t11, j10))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzc(t10, t11, i10) && zzfd.zzj(t10, j10) == zzfd.zzj(t11, j10)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzc(t10, t11, i10) && zzfd.zzj(t10, j10) == zzfd.zzj(t11, j10)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzc(t10, t11, i10) && zzfd.zzj(t10, j10) == zzfd.zzj(t11, j10)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzc(t10, t11, i10) && zzfd.zzk(t10, j10) == zzfd.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzc(t10, t11, i10) && zzfd.zzj(t10, j10) == zzfd.zzj(t11, j10)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzc(t10, t11, i10) && zzfd.zzk(t10, j10) == zzfd.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzc(t10, t11, i10) && zzeh.zzd(zzfd.zzo(t10, j10), zzfd.zzo(t11, j10))) {
                        break;
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                case Place.TYPE_COURTHOUSE /* 27 */:
                case Place.TYPE_DENTIST /* 28 */:
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                case Place.TYPE_DOCTOR /* 30 */:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                case 32:
                case 33:
                case 34:
                case 35:
                case Place.TYPE_FIRE_STATION /* 36 */:
                case Place.TYPE_FLORIST /* 37 */:
                case Place.TYPE_FOOD /* 38 */:
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                case Place.TYPE_GAS_STATION /* 41 */:
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                case Place.TYPE_GYM /* 44 */:
                case Place.TYPE_HAIR_CARE /* 45 */:
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                case Place.TYPE_HEALTH /* 47 */:
                case 48:
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                case Place.TYPE_HOSPITAL /* 50 */:
                    if (!zzeh.zzd(zzfd.zzo(t10, j10), zzfd.zzo(t11, j10))) {
                        return false;
                    }
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                case Place.TYPE_LAUNDRY /* 53 */:
                case Place.TYPE_LAWYER /* 54 */:
                case Place.TYPE_LIBRARY /* 55 */:
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                case Place.TYPE_LOCKSMITH /* 58 */:
                case Place.TYPE_LODGING /* 59 */:
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                case Place.TYPE_MOSQUE /* 62 */:
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                case 64:
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                case Place.TYPE_MUSEUM /* 66 */:
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                case Place.TYPE_PAINTER /* 68 */:
                    long zzah = zzah(i10) & 1048575;
                    if (zzfd.zzj(t10, zzah) == zzfd.zzj(t11, zzah) && zzeh.zzd(zzfd.zzo(t10, j10), zzfd.zzo(t11, j10))) {
                        break;
                    }
                    return false;
            }
        }
        if (!this.zzmx.zzq(t10).equals(this.zzmx.zzq(t11))) {
            return false;
        }
        if (this.zzmo) {
            return this.zzmy.zza(t10).equals(this.zzmy.zza(t11));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f2, code lost:
    
        if (r3 != null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f4, code lost:
    
        r7 = r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00f8, code lost:
    
        r2 = (r2 * 53) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0110, code lost:
    
        if (r3 != null) goto L69;
     */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int hashCode(T t10) {
        int i10;
        double zzn;
        float zzm;
        boolean zzl;
        Object zzo;
        int zzj;
        long zzk;
        Object zzo2;
        int length = this.zzmi.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 4) {
            int zzag = zzag(i12);
            int i13 = this.zzmi[i12];
            long j10 = 1048575 & zzag;
            int i14 = 37;
            switch ((zzag & 267386880) >>> 20) {
                case 0:
                    i10 = i11 * 53;
                    zzn = zzfd.zzn(t10, j10);
                    zzk = Double.doubleToLongBits(zzn);
                    zzj = zzci.zzl(zzk);
                    i11 = i10 + zzj;
                    break;
                case 1:
                    i10 = i11 * 53;
                    zzm = zzfd.zzm(t10, j10);
                    zzj = Float.floatToIntBits(zzm);
                    i11 = i10 + zzj;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i11 * 53;
                    zzk = zzfd.zzk(t10, j10);
                    zzj = zzci.zzl(zzk);
                    i11 = i10 + zzj;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i10 = i11 * 53;
                    zzj = zzfd.zzj(t10, j10);
                    i11 = i10 + zzj;
                    break;
                case 7:
                    i10 = i11 * 53;
                    zzl = zzfd.zzl(t10, j10);
                    zzj = zzci.zzc(zzl);
                    i11 = i10 + zzj;
                    break;
                case 8:
                    i10 = i11 * 53;
                    zzj = ((String) zzfd.zzo(t10, j10)).hashCode();
                    i11 = i10 + zzj;
                    break;
                case 9:
                    zzo = zzfd.zzo(t10, j10);
                    break;
                case 10:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                case Place.TYPE_COURTHOUSE /* 27 */:
                case Place.TYPE_DENTIST /* 28 */:
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                case Place.TYPE_DOCTOR /* 30 */:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                case 32:
                case 33:
                case 34:
                case 35:
                case Place.TYPE_FIRE_STATION /* 36 */:
                case Place.TYPE_FLORIST /* 37 */:
                case Place.TYPE_FOOD /* 38 */:
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                case Place.TYPE_GAS_STATION /* 41 */:
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                case Place.TYPE_GYM /* 44 */:
                case Place.TYPE_HAIR_CARE /* 45 */:
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                case Place.TYPE_HEALTH /* 47 */:
                case 48:
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                case Place.TYPE_HOSPITAL /* 50 */:
                    i10 = i11 * 53;
                    zzo2 = zzfd.zzo(t10, j10);
                    zzj = zzo2.hashCode();
                    i11 = i10 + zzj;
                    break;
                case 17:
                    zzo = zzfd.zzo(t10, j10);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zza((zzds<T>) t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzn = zze(t10, j10);
                        zzk = Double.doubleToLongBits(zzn);
                        zzj = zzci.zzl(zzk);
                        i11 = i10 + zzj;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zza((zzds<T>) t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzm = zzf(t10, j10);
                        zzj = Float.floatToIntBits(zzm);
                        i11 = i10 + zzj;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    zzj = zzci.zzl(zzk);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    zzj = zzci.zzl(zzk);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzj = zzg(t10, j10);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    zzj = zzci.zzl(zzk);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzj = zzg(t10, j10);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zza((zzds<T>) t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzl = zzi(t10, j10);
                        zzj = zzci.zzc(zzl);
                        i11 = i10 + zzj;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LODGING /* 59 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzj = ((String) zzfd.zzo(t10, j10)).hashCode();
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    zzo2 = zzfd.zzo(t10, j10);
                    i10 = i11 * 53;
                    zzj = zzo2.hashCode();
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzo2 = zzfd.zzo(t10, j10);
                    zzj = zzo2.hashCode();
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzj = zzg(t10, j10);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzj = zzg(t10, j10);
                    i11 = i10 + zzj;
                    break;
                case 64:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzj = zzg(t10, j10);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    zzj = zzci.zzl(zzk);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzj = zzg(t10, j10);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    zzj = zzci.zzl(zzk);
                    i11 = i10 + zzj;
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zza((zzds<T>) t10, i13, i12)) {
                        break;
                    }
                    zzo2 = zzfd.zzo(t10, j10);
                    i10 = i11 * 53;
                    zzj = zzo2.hashCode();
                    i11 = i10 + zzj;
                    break;
            }
        }
        int hashCode = (i11 * 53) + this.zzmx.zzq(t10).hashCode();
        return this.zzmo ? (hashCode * 53) + this.zzmy.zza(t10).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final T newInstance() {
        return (T) this.zzmv.newInstance(this.zzmn);
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zzc(T t10) {
        int[] iArr = this.zzmt;
        if (iArr != null) {
            for (int i10 : iArr) {
                long zzag = zzag(i10) & 1048575;
                Object zzo = zzfd.zzo(t10, zzag);
                if (zzo != null) {
                    zzfd.zza(t10, zzag, this.zzmz.zzj(zzo));
                }
            }
        }
        int[] iArr2 = this.zzmu;
        if (iArr2 != null) {
            for (int i11 : iArr2) {
                this.zzmw.zza(t10, i11);
            }
        }
        this.zzmx.zzc(t10);
        if (this.zzmo) {
            this.zzmy.zzc(t10);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0185, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0187, code lost:
    
        r2.putInt(r20, r14, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x018b, code lost:
    
        r3 = (com.google.android.gms.internal.clearcut.zzbn.zzr(r3) + com.google.android.gms.internal.clearcut.zzbn.zzt(r4)) + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01a5, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01b6, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01c7, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01d8, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01e9, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01fa, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x020b, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x021d, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x022f, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0241, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0253, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0265, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0277, code lost:
    
        if (r19.zzmr != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0365, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.clearcut.zzbb) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x041f, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r20, r15, r4) != false) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0421, code lost:
    
        r6 = com.google.android.gms.internal.clearcut.zzbn.zzc(r15, (com.google.android.gms.internal.clearcut.zzdo) r2.getObject(r20, r10), zzad(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x045a, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r20, r15, r4) != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x045c, code lost:
    
        r6 = com.google.android.gms.internal.clearcut.zzbn.zzh(r15, 0L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0467, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r20, r15, r4) != false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0469, code lost:
    
        r9 = com.google.android.gms.internal.clearcut.zzbn.zzk(r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0492, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r20, r15, r4) != false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0494, code lost:
    
        r6 = r2.getObject(r20, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0498, code lost:
    
        r6 = com.google.android.gms.internal.clearcut.zzbn.zzc(r15, (com.google.android.gms.internal.clearcut.zzbb) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x04a3, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r20, r15, r4) != false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x04a5, code lost:
    
        r6 = com.google.android.gms.internal.clearcut.zzeh.zzc(r15, r2.getObject(r20, r10), zzad(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x04bf, code lost:
    
        if ((r6 instanceof com.google.android.gms.internal.clearcut.zzbb) != false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x04c2, code lost:
    
        r6 = com.google.android.gms.internal.clearcut.zzbn.zzb(r15, (java.lang.String) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x04ce, code lost:
    
        if (zza((com.google.android.gms.internal.clearcut.zzds<T>) r20, r15, r4) != false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x04d0, code lost:
    
        r6 = com.google.android.gms.internal.clearcut.zzbn.zzc(r15, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0569, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x056b, code lost:
    
        r2.putInt(r20, r9, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x056f, code lost:
    
        r9 = (com.google.android.gms.internal.clearcut.zzbn.zzr(r15) + com.google.android.gms.internal.clearcut.zzbn.zzt(r6)) + r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0589, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x059a, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x05ab, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x05bc, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x05cd, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x05de, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x05ef, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0601, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0613, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0625, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0637, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0649, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x065b, code lost:
    
        if (r19.zzmr != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x070b, code lost:
    
        if ((r12 & r18) != 0) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0725, code lost:
    
        if ((r12 & r18) != 0) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x072b, code lost:
    
        if ((r12 & r18) != 0) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0745, code lost:
    
        if ((r12 & r18) != 0) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x074b, code lost:
    
        if ((r12 & r18) != 0) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0759, code lost:
    
        if ((r6 instanceof com.google.android.gms.internal.clearcut.zzbb) != false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x075f, code lost:
    
        if ((r12 & r18) != 0) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.clearcut.zzbb) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e3, code lost:
    
        r3 = com.google.android.gms.internal.clearcut.zzbn.zzb(r3, (java.lang.String) r4);
     */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzm(T t10) {
        int i10;
        int i11;
        long j10;
        int zzd;
        Object object;
        int i12;
        int i13;
        int i14;
        long j11;
        int zzo;
        int zzi;
        int zzr;
        long zzk;
        long zzk2;
        int zzj;
        Object zzo2;
        int zzj2;
        int zzj3;
        int zzj4;
        long zzk3;
        int zzo3;
        int zzi2;
        int i15 = 267386880;
        if (!this.zzmq) {
            Unsafe unsafe = zzmh;
            int i16 = -1;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i17 < this.zzmi.length) {
                int zzag = zzag(i17);
                int[] iArr = this.zzmi;
                int i20 = iArr[i17];
                int i21 = (zzag & 267386880) >>> 20;
                if (i21 <= 17) {
                    int i22 = iArr[i17 + 2];
                    int i23 = i22 & 1048575;
                    i11 = 1 << (i22 >>> 20);
                    if (i23 != i16) {
                        i19 = unsafe.getInt(t10, i23);
                        i16 = i23;
                    }
                    i10 = i22;
                } else {
                    i10 = (!this.zzmr || i21 < zzcb.zzih.id() || i21 > zzcb.zziu.id()) ? 0 : this.zzmi[i17 + 2] & 1048575;
                    i11 = 0;
                }
                long j12 = zzag & 1048575;
                switch (i21) {
                    case 0:
                        j10 = 0;
                        if ((i19 & i11) != 0) {
                            i18 += zzbn.zzb(i20, 0.0d);
                            break;
                        }
                        break;
                    case 1:
                        j10 = 0;
                        if ((i19 & i11) != 0) {
                            i18 += zzbn.zzb(i20, 0.0f);
                            break;
                        }
                    case 2:
                        j10 = 0;
                        if ((i19 & i11) != 0) {
                            zzd = zzbn.zzd(i20, unsafe.getLong(t10, j12));
                            i18 += zzd;
                        }
                        break;
                    case 3:
                        j10 = 0;
                        if ((i19 & i11) != 0) {
                            zzd = zzbn.zze(i20, unsafe.getLong(t10, j12));
                            i18 += zzd;
                        }
                        break;
                    case 4:
                        j10 = 0;
                        if ((i19 & i11) != 0) {
                            zzd = zzbn.zzg(i20, unsafe.getInt(t10, j12));
                            i18 += zzd;
                        }
                        break;
                    case 5:
                        j10 = 0;
                        if ((i19 & i11) != 0) {
                            zzd = zzbn.zzg(i20, 0L);
                            i18 += zzd;
                        }
                        break;
                    case 6:
                        if ((i19 & i11) != 0) {
                            i18 += zzbn.zzj(i20, 0);
                            j10 = 0;
                            break;
                        }
                        j10 = 0;
                    case 7:
                        break;
                    case 8:
                        if ((i19 & i11) != 0) {
                            object = unsafe.getObject(t10, j12);
                            break;
                        }
                        j10 = 0;
                        break;
                    case 9:
                        break;
                    case 10:
                        break;
                    case 11:
                        if ((i19 & i11) != 0) {
                            i12 = unsafe.getInt(t10, j12);
                            zzo = zzbn.zzh(i20, i12);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case 12:
                        if ((i19 & i11) != 0) {
                            i13 = unsafe.getInt(t10, j12);
                            zzo = zzbn.zzl(i20, i13);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case 13:
                        break;
                    case 14:
                        break;
                    case 15:
                        if ((i19 & i11) != 0) {
                            i14 = unsafe.getInt(t10, j12);
                            zzo = zzbn.zzi(i20, i14);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case 16:
                        if ((i19 & i11) != 0) {
                            j11 = unsafe.getLong(t10, j12);
                            zzo = zzbn.zzf(i20, j11);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case 17:
                        break;
                    case 18:
                    case 23:
                    case 32:
                        zzo = zzeh.zzw(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case 19:
                    case 24:
                    case Place.TYPE_ELECTRICIAN /* 31 */:
                        zzo = zzeh.zzv(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case 20:
                        zzo = zzeh.zzo(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case 21:
                        zzo = zzeh.zzp(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case 22:
                        zzo = zzeh.zzs(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case Place.TYPE_CLOTHING_STORE /* 25 */:
                        zzo = zzeh.zzx(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                        zzo = zzeh.zzc(i20, (List) unsafe.getObject(t10, j12));
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case Place.TYPE_COURTHOUSE /* 27 */:
                        zzo = zzeh.zzc(i20, (List<?>) unsafe.getObject(t10, j12), zzad(i17));
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case Place.TYPE_DENTIST /* 28 */:
                        zzo = zzeh.zzd(i20, (List<zzbb>) unsafe.getObject(t10, j12));
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                        zzo = zzeh.zzt(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case Place.TYPE_DOCTOR /* 30 */:
                        zzo = zzeh.zzr(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case 33:
                        zzo = zzeh.zzu(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case 34:
                        zzo = zzeh.zzq(i20, (List) unsafe.getObject(t10, j12), false);
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case 35:
                        zzi = zzeh.zzi((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_FIRE_STATION /* 36 */:
                        zzi = zzeh.zzh((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_FLORIST /* 37 */:
                        zzi = zzeh.zza((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_FOOD /* 38 */:
                        zzi = zzeh.zzb((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_FUNERAL_HOME /* 39 */:
                        zzi = zzeh.zze((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_FURNITURE_STORE /* 40 */:
                        zzi = zzeh.zzi((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_GAS_STATION /* 41 */:
                        zzi = zzeh.zzh((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                        zzi = zzeh.zzj((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                        zzi = zzeh.zzf((List<Integer>) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_GYM /* 44 */:
                        zzi = zzeh.zzd((List<Integer>) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_HAIR_CARE /* 45 */:
                        zzi = zzeh.zzh((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_HARDWARE_STORE /* 46 */:
                        zzi = zzeh.zzi((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_HEALTH /* 47 */:
                        zzi = zzeh.zzg((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case 48:
                        zzi = zzeh.zzc((List) unsafe.getObject(t10, j12));
                        if (zzi > 0) {
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                        zzo = zzeh.zzd(i20, (List) unsafe.getObject(t10, j12), zzad(i17));
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case Place.TYPE_HOSPITAL /* 50 */:
                        zzo = this.zzmz.zzb(i20, unsafe.getObject(t10, j12), zzae(i17));
                        i18 += zzo;
                        j10 = 0;
                        break;
                    case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            zzo = zzbn.zzb(i20, 0.0d);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_JEWELRY_STORE /* 52 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            zzr = zzbn.zzb(i20, 0.0f);
                            i18 += zzr;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_LAUNDRY /* 53 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            zzo = zzbn.zzd(i20, zzh(t10, j12));
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_LAWYER /* 54 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            zzo = zzbn.zze(i20, zzh(t10, j12));
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_LIBRARY /* 55 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            zzo = zzbn.zzg(i20, zzg(t10, j12));
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_LIQUOR_STORE /* 56 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            zzo = zzbn.zzg(i20, 0L);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            zzr = zzbn.zzj(i20, 0);
                            i18 += zzr;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_LOCKSMITH /* 58 */:
                        break;
                    case Place.TYPE_LODGING /* 59 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            object = unsafe.getObject(t10, j12);
                            break;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_MEAL_DELIVERY /* 60 */:
                        break;
                    case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                        break;
                    case Place.TYPE_MOSQUE /* 62 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            i12 = zzg(t10, j12);
                            zzo = zzbn.zzh(i20, i12);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_MOVIE_RENTAL /* 63 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            i13 = zzg(t10, j12);
                            zzo = zzbn.zzl(i20, i13);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case 64:
                        break;
                    case Place.TYPE_MOVING_COMPANY /* 65 */:
                        break;
                    case Place.TYPE_MUSEUM /* 66 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            i14 = zzg(t10, j12);
                            zzo = zzbn.zzi(i20, i14);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_NIGHT_CLUB /* 67 */:
                        if (zza((zzds<T>) t10, i20, i17)) {
                            j11 = zzh(t10, j12);
                            zzo = zzbn.zzf(i20, j11);
                            i18 += zzo;
                        }
                        j10 = 0;
                        break;
                    case Place.TYPE_PAINTER /* 68 */:
                        break;
                    default:
                        j10 = 0;
                        break;
                }
                i17 += 4;
            }
            int zza = i18 + zza(this.zzmx, t10);
            return this.zzmo ? zza + this.zzmy.zza(t10).zzas() : zza;
        }
        Unsafe unsafe2 = zzmh;
        int i24 = 0;
        int i25 = 0;
        while (i24 < this.zzmi.length) {
            int zzag2 = zzag(i24);
            int i26 = (zzag2 & i15) >>> 20;
            int i27 = this.zzmi[i24];
            long j13 = zzag2 & 1048575;
            int i28 = (i26 < zzcb.zzih.id() || i26 > zzcb.zziu.id()) ? 0 : this.zzmi[i24 + 2] & 1048575;
            switch (i26) {
                case 0:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzb(i27, 0.0d);
                    i25 += zzo3;
                    break;
                case 1:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzb(i27, 0.0f);
                    i25 += zzo3;
                    break;
                case 2:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    } else {
                        zzk = zzfd.zzk(t10, j13);
                        zzo3 = zzbn.zzd(i27, zzk);
                        i25 += zzo3;
                        break;
                    }
                case 3:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    } else {
                        zzk2 = zzfd.zzk(t10, j13);
                        zzo3 = zzbn.zze(i27, zzk2);
                        i25 += zzo3;
                        break;
                    }
                case 4:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    } else {
                        zzj = zzfd.zzj(t10, j13);
                        zzo3 = zzbn.zzg(i27, zzj);
                        i25 += zzo3;
                        break;
                    }
                case 5:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzg(i27, 0L);
                    i25 += zzo3;
                    break;
                case 6:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzj(i27, 0);
                    i25 += zzo3;
                    break;
                case 7:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzc(i27, true);
                    i25 += zzo3;
                    break;
                case 8:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    } else {
                        zzo2 = zzfd.zzo(t10, j13);
                        break;
                    }
                case 9:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo3 = zzeh.zzc(i27, zzfd.zzo(t10, j13), zzad(i24));
                    i25 += zzo3;
                    break;
                case 10:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo2 = zzfd.zzo(t10, j13);
                    zzo3 = zzbn.zzc(i27, (zzbb) zzo2);
                    i25 += zzo3;
                    break;
                case 11:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    } else {
                        zzj2 = zzfd.zzj(t10, j13);
                        zzo3 = zzbn.zzh(i27, zzj2);
                        i25 += zzo3;
                        break;
                    }
                case 12:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    } else {
                        zzj3 = zzfd.zzj(t10, j13);
                        zzo3 = zzbn.zzl(i27, zzj3);
                        i25 += zzo3;
                        break;
                    }
                case 13:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzk(i27, 0);
                    i25 += zzo3;
                    break;
                case 14:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzh(i27, 0L);
                    i25 += zzo3;
                    break;
                case 15:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    } else {
                        zzj4 = zzfd.zzj(t10, j13);
                        zzo3 = zzbn.zzi(i27, zzj4);
                        i25 += zzo3;
                        break;
                    }
                case 16:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    } else {
                        zzk3 = zzfd.zzk(t10, j13);
                        zzo3 = zzbn.zzf(i27, zzk3);
                        i25 += zzo3;
                        break;
                    }
                case 17:
                    if (!zza((zzds<T>) t10, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzc(i27, (zzdo) zzfd.zzo(t10, j13), zzad(i24));
                    i25 += zzo3;
                    break;
                case 18:
                case 23:
                case 32:
                    zzo3 = zzeh.zzw(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case 19:
                case 24:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzo3 = zzeh.zzv(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case 20:
                    zzo3 = zzeh.zzo(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case 21:
                    zzo3 = zzeh.zzp(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case 22:
                    zzo3 = zzeh.zzs(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzo3 = zzeh.zzx(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzo3 = zzeh.zzc(i27, zzd(t10, j13));
                    i25 += zzo3;
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzo3 = zzeh.zzc(i27, (List<?>) zzd(t10, j13), zzad(i24));
                    i25 += zzo3;
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzo3 = zzeh.zzd(i27, (List<zzbb>) zzd(t10, j13));
                    i25 += zzo3;
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzo3 = zzeh.zzt(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzo3 = zzeh.zzr(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case 33:
                    zzo3 = zzeh.zzu(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case 34:
                    zzo3 = zzeh.zzq(i27, zzd(t10, j13), false);
                    i25 += zzo3;
                    break;
                case 35:
                    zzi2 = zzeh.zzi((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzi2 = zzeh.zzh((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_FLORIST /* 37 */:
                    zzi2 = zzeh.zza((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_FOOD /* 38 */:
                    zzi2 = zzeh.zzb((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzi2 = zzeh.zze((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzi2 = zzeh.zzi((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzi2 = zzeh.zzh((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzi2 = zzeh.zzj((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzi2 = zzeh.zzf((List<Integer>) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_GYM /* 44 */:
                    zzi2 = zzeh.zzd((List<Integer>) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzi2 = zzeh.zzh((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzi2 = zzeh.zzi((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_HEALTH /* 47 */:
                    zzi2 = zzeh.zzg((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzi2 = zzeh.zzc((List) unsafe2.getObject(t10, j13));
                    if (zzi2 > 0) {
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzo3 = zzeh.zzd(i27, zzd(t10, j13), zzad(i24));
                    i25 += zzo3;
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzo3 = this.zzmz.zzb(i27, zzfd.zzo(t10, j13), zzae(i24));
                    i25 += zzo3;
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzb(i27, 0.0d);
                    i25 += zzo3;
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzb(i27, 0.0f);
                    i25 += zzo3;
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    } else {
                        zzk = zzh(t10, j13);
                        zzo3 = zzbn.zzd(i27, zzk);
                        i25 += zzo3;
                        break;
                    }
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    } else {
                        zzk2 = zzh(t10, j13);
                        zzo3 = zzbn.zze(i27, zzk2);
                        i25 += zzo3;
                        break;
                    }
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    } else {
                        zzj = zzg(t10, j13);
                        zzo3 = zzbn.zzg(i27, zzj);
                        i25 += zzo3;
                        break;
                    }
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzg(i27, 0L);
                    i25 += zzo3;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzj(i27, 0);
                    i25 += zzo3;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzc(i27, true);
                    i25 += zzo3;
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    } else {
                        zzo2 = zzfd.zzo(t10, j13);
                        break;
                    }
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo3 = zzeh.zzc(i27, zzfd.zzo(t10, j13), zzad(i24));
                    i25 += zzo3;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo2 = zzfd.zzo(t10, j13);
                    zzo3 = zzbn.zzc(i27, (zzbb) zzo2);
                    i25 += zzo3;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    } else {
                        zzj2 = zzg(t10, j13);
                        zzo3 = zzbn.zzh(i27, zzj2);
                        i25 += zzo3;
                        break;
                    }
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    } else {
                        zzj3 = zzg(t10, j13);
                        zzo3 = zzbn.zzl(i27, zzj3);
                        i25 += zzo3;
                        break;
                    }
                case 64:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzk(i27, 0);
                    i25 += zzo3;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzh(i27, 0L);
                    i25 += zzo3;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    } else {
                        zzj4 = zzg(t10, j13);
                        zzo3 = zzbn.zzi(i27, zzj4);
                        i25 += zzo3;
                        break;
                    }
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    } else {
                        zzk3 = zzh(t10, j13);
                        zzo3 = zzbn.zzf(i27, zzk3);
                        i25 += zzo3;
                        break;
                    }
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zza((zzds<T>) t10, i27, i24)) {
                        break;
                    }
                    zzo3 = zzbn.zzc(i27, (zzdo) zzfd.zzo(t10, j13), zzad(i24));
                    i25 += zzo3;
                    break;
            }
            i24 += 4;
            i15 = 267386880;
        }
        return i25 + zza(this.zzmx, t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [com.google.android.gms.internal.clearcut.zzef] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.google.android.gms.internal.clearcut.zzef] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    public final boolean zzo(T t10) {
        int i10;
        int i11;
        int[] iArr = this.zzms;
        int i12 = 1;
        if (iArr == null || iArr.length == 0) {
            return true;
        }
        int length = iArr.length;
        int i13 = -1;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int i16 = iArr[i14];
            int zzai = zzai(i16);
            int zzag = zzag(zzai);
            if (this.zzmq) {
                i10 = length;
                i11 = 0;
            } else {
                int i17 = this.zzmi[zzai + 2];
                int i18 = i17 & 1048575;
                i11 = i12 << (i17 >>> 20);
                if (i18 != i13) {
                    i10 = length;
                    i15 = zzmh.getInt(t10, i18);
                    i13 = i18;
                } else {
                    i10 = length;
                }
            }
            if ((268435456 & zzag) != 0 && !zza((zzds<T>) t10, zzai, i15, i11)) {
                return false;
            }
            int i19 = (267386880 & zzag) >>> 20;
            if (i19 != 9 && i19 != 17) {
                if (i19 != 27) {
                    if (i19 == 60 || i19 == 68) {
                        if (zza((zzds<T>) t10, i16, zzai) && !zza(t10, zzag, zzad(zzai))) {
                            return false;
                        }
                    } else if (i19 != 49) {
                        if (i19 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzh = this.zzmz.zzh(zzfd.zzo(t10, zzag & 1048575));
                            if (zzh.isEmpty()) {
                                continue;
                            } else if (this.zzmz.zzl(zzae(zzai)).zzmd.zzek() == zzfq.MESSAGE) {
                                ?? r42 = 0;
                                for (Object obj : zzh.values()) {
                                    r42 = r42;
                                    if (r42 == 0) {
                                        r42 = zzea.zzcm().zze(obj.getClass());
                                    }
                                    if (!r42.zzo(obj)) {
                                        return false;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                List list = (List) zzfd.zzo(t10, zzag & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    ?? zzad = zzad(zzai);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zzad.zzo(list.get(i20))) {
                            return false;
                        }
                    }
                }
            } else if (zza((zzds<T>) t10, zzai, i15, i11) && !zza(t10, zzag, zzad(zzai))) {
                return false;
            }
            i14++;
            length = i10;
            i12 = 1;
        }
        return !this.zzmo || this.zzmy.zza(t10).isInitialized();
    }

    private static int zza(zzef<?> zzefVar, int i10, byte[] bArr, int i11, int i12, zzcn<?> zzcnVar, zzay zzayVar) {
        int zza = zza((zzef) zzefVar, bArr, i11, i12, zzayVar);
        while (true) {
            zzcnVar.add(zzayVar.zzff);
            if (zza >= i12) {
                break;
            }
            int zza2 = zzax.zza(bArr, zza, zzayVar);
            if (i10 != zzayVar.zzfd) {
                break;
            }
            zza = zza((zzef) zzefVar, bArr, zza2, i12, zzayVar);
        }
        return zza;
    }

    private final void zzb(T t10, int i10, int i11) {
        zzfd.zza((Object) t10, zzah(i11) & 1048575, i10);
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zzc(T t10, T t11) {
        t11.getClass();
        for (int i10 = 0; i10 < this.zzmi.length; i10 += 4) {
            int zzag = zzag(i10);
            long j10 = 1048575 & zzag;
            int i11 = this.zzmi[i10];
            switch ((zzag & 267386880) >>> 20) {
                case 0:
                    if (zza((zzds<T>) t11, i10)) {
                        zzfd.zza(t10, j10, zzfd.zzn(t11, j10));
                        zzb((zzds<T>) t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zza((zzds<T>) t11, i10)) {
                        zzfd.zza((Object) t10, j10, zzfd.zzm(t11, j10));
                        zzb((zzds<T>) t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzk(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 3:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzk(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 4:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzj(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 5:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzk(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 6:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzj(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 7:
                    if (zza((zzds<T>) t11, i10)) {
                        zzfd.zza(t10, j10, zzfd.zzl(t11, j10));
                        zzb((zzds<T>) t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza(t10, j10, zzfd.zzo(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 9:
                case 17:
                    zza(t10, t11, i10);
                    break;
                case 10:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza(t10, j10, zzfd.zzo(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 11:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzj(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 12:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzj(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 13:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzj(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 14:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzk(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 15:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzj(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 16:
                    if (!zza((zzds<T>) t11, i10)) {
                        break;
                    }
                    zzfd.zza((Object) t10, j10, zzfd.zzk(t11, j10));
                    zzb((zzds<T>) t10, i10);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                case Place.TYPE_COURTHOUSE /* 27 */:
                case Place.TYPE_DENTIST /* 28 */:
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                case Place.TYPE_DOCTOR /* 30 */:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                case 32:
                case 33:
                case 34:
                case 35:
                case Place.TYPE_FIRE_STATION /* 36 */:
                case Place.TYPE_FLORIST /* 37 */:
                case Place.TYPE_FOOD /* 38 */:
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                case Place.TYPE_GAS_STATION /* 41 */:
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                case Place.TYPE_GYM /* 44 */:
                case Place.TYPE_HAIR_CARE /* 45 */:
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                case Place.TYPE_HEALTH /* 47 */:
                case 48:
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    this.zzmw.zza(t10, t11, j10);
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzeh.zza(this.zzmz, t10, t11, j10);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                case Place.TYPE_LAUNDRY /* 53 */:
                case Place.TYPE_LAWYER /* 54 */:
                case Place.TYPE_LIBRARY /* 55 */:
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                case Place.TYPE_LOCKSMITH /* 58 */:
                case Place.TYPE_LODGING /* 59 */:
                    if (!zza((zzds<T>) t11, i11, i10)) {
                        break;
                    }
                    zzfd.zza(t10, j10, zzfd.zzo(t11, j10));
                    zzb((zzds<T>) t10, i11, i10);
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                case Place.TYPE_PAINTER /* 68 */:
                    zzb(t10, t11, i10);
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                case Place.TYPE_MOSQUE /* 62 */:
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                case 64:
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                case Place.TYPE_MUSEUM /* 66 */:
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zza((zzds<T>) t11, i11, i10)) {
                        break;
                    }
                    zzfd.zza(t10, j10, zzfd.zzo(t11, j10));
                    zzb((zzds<T>) t10, i11, i10);
                    break;
            }
        }
        if (this.zzmq) {
            return;
        }
        zzeh.zza(this.zzmx, t10, t11);
        if (this.zzmo) {
            zzeh.zza(this.zzmy, t10, t11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zza(zzef zzefVar, byte[] bArr, int i10, int i11, int i12, zzay zzayVar) {
        zzds zzdsVar = (zzds) zzefVar;
        Object newInstance = zzdsVar.newInstance();
        int zza = zzdsVar.zza((zzds) newInstance, bArr, i10, i11, i12, zzayVar);
        zzdsVar.zzc(newInstance);
        zzayVar.zzff = newInstance;
        return zza;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:230:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzb(T t10, zzfr zzfrVar) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, ?> entry;
        int length;
        int i10;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        int i15;
        boolean z14;
        int i16;
        int i17;
        List list;
        boolean z15;
        if (this.zzmo) {
            zzby<?> zza = this.zzmy.zza(t10);
            if (!zza.isEmpty()) {
                it = zza.iterator();
                entry = (Map.Entry) it.next();
                length = this.zzmi.length;
                Unsafe unsafe = zzmh;
                int i18 = -1;
                int i19 = 0;
                for (i10 = 0; i10 < length; i10 += 4) {
                    int zzag = zzag(i10);
                    int[] iArr = this.zzmi;
                    int i20 = iArr[i10];
                    int i21 = (267386880 & zzag) >>> 20;
                    if (this.zzmq || i21 > 17) {
                        i11 = 0;
                    } else {
                        int i22 = iArr[i10 + 2];
                        int i23 = i22 & 1048575;
                        if (i23 != i18) {
                            i19 = unsafe.getInt(t10, i23);
                            i18 = i23;
                        }
                        i11 = 1 << (i22 >>> 20);
                    }
                    while (entry != null && this.zzmy.zza(entry) <= i20) {
                        this.zzmy.zza(zzfrVar, entry);
                        entry = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    long j10 = zzag & 1048575;
                    switch (i21) {
                        case 0:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zza(i20, zzfd.zzn(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zza(i20, zzfd.zzm(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzi(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zza(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzc(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzc(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzf(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzb(i20, zzfd.zzl(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if ((i11 & i19) != 0) {
                                zza(i20, unsafe.getObject(t10, j10), zzfrVar);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zza(i20, unsafe.getObject(t10, j10), zzad(i10));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zza(i20, (zzbb) unsafe.getObject(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzd(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzn(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzm(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzj(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zze(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzb(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if ((i11 & i19) != 0) {
                                zzfrVar.zzb(i20, unsafe.getObject(t10, j10), zzad(i10));
                                break;
                            } else {
                                break;
                            }
                        case 18:
                            zzeh.zza(this.zzmi[i10], (List<Double>) unsafe.getObject(t10, j10), zzfrVar, false);
                            break;
                        case 19:
                            zzeh.zzb(this.zzmi[i10], (List<Float>) unsafe.getObject(t10, j10), zzfrVar, false);
                            break;
                        case 20:
                            zzeh.zzc(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, false);
                            break;
                        case 21:
                            zzeh.zzd(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, false);
                            break;
                        case 22:
                            zzeh.zzh(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, false);
                            break;
                        case 23:
                            zzeh.zzf(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, false);
                            break;
                        case 24:
                            zzeh.zzk(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, false);
                            break;
                        case Place.TYPE_CLOTHING_STORE /* 25 */:
                            zzeh.zzn(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, false);
                            break;
                        case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                            zzeh.zza(this.zzmi[i10], (List<String>) unsafe.getObject(t10, j10), zzfrVar);
                            break;
                        case Place.TYPE_COURTHOUSE /* 27 */:
                            zzeh.zza(this.zzmi[i10], (List<?>) unsafe.getObject(t10, j10), zzfrVar, zzad(i10));
                            break;
                        case Place.TYPE_DENTIST /* 28 */:
                            zzeh.zzb(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar);
                            break;
                        case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                            z10 = false;
                            i12 = this.zzmi[i10];
                            zzeh.zzi(i12, (List) unsafe.getObject(t10, j10), zzfrVar, z10);
                            break;
                        case Place.TYPE_DOCTOR /* 30 */:
                            z11 = false;
                            i13 = this.zzmi[i10];
                            zzeh.zzm(i13, (List) unsafe.getObject(t10, j10), zzfrVar, z11);
                            break;
                        case Place.TYPE_ELECTRICIAN /* 31 */:
                            z12 = false;
                            i14 = this.zzmi[i10];
                            zzeh.zzl(i14, (List) unsafe.getObject(t10, j10), zzfrVar, z12);
                            break;
                        case 32:
                            z13 = false;
                            i15 = this.zzmi[i10];
                            zzeh.zzg(i15, (List) unsafe.getObject(t10, j10), zzfrVar, z13);
                            break;
                        case 33:
                            z14 = false;
                            i16 = this.zzmi[i10];
                            zzeh.zzj(i16, (List) unsafe.getObject(t10, j10), zzfrVar, z14);
                            break;
                        case 34:
                            i17 = this.zzmi[i10];
                            list = (List) unsafe.getObject(t10, j10);
                            z15 = false;
                            zzeh.zze(i17, list, zzfrVar, z15);
                            break;
                        case 35:
                            zzeh.zza(this.zzmi[i10], (List<Double>) unsafe.getObject(t10, j10), zzfrVar, true);
                            break;
                        case Place.TYPE_FIRE_STATION /* 36 */:
                            zzeh.zzb(this.zzmi[i10], (List<Float>) unsafe.getObject(t10, j10), zzfrVar, true);
                            break;
                        case Place.TYPE_FLORIST /* 37 */:
                            zzeh.zzc(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, true);
                            break;
                        case Place.TYPE_FOOD /* 38 */:
                            zzeh.zzd(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, true);
                            break;
                        case Place.TYPE_FUNERAL_HOME /* 39 */:
                            zzeh.zzh(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, true);
                            break;
                        case Place.TYPE_FURNITURE_STORE /* 40 */:
                            zzeh.zzf(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, true);
                            break;
                        case Place.TYPE_GAS_STATION /* 41 */:
                            zzeh.zzk(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, true);
                            break;
                        case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                            zzeh.zzn(this.zzmi[i10], (List) unsafe.getObject(t10, j10), zzfrVar, true);
                            break;
                        case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                            z10 = true;
                            i12 = this.zzmi[i10];
                            zzeh.zzi(i12, (List) unsafe.getObject(t10, j10), zzfrVar, z10);
                            break;
                        case Place.TYPE_GYM /* 44 */:
                            z11 = true;
                            i13 = this.zzmi[i10];
                            zzeh.zzm(i13, (List) unsafe.getObject(t10, j10), zzfrVar, z11);
                            break;
                        case Place.TYPE_HAIR_CARE /* 45 */:
                            z12 = true;
                            i14 = this.zzmi[i10];
                            zzeh.zzl(i14, (List) unsafe.getObject(t10, j10), zzfrVar, z12);
                            break;
                        case Place.TYPE_HARDWARE_STORE /* 46 */:
                            z13 = true;
                            i15 = this.zzmi[i10];
                            zzeh.zzg(i15, (List) unsafe.getObject(t10, j10), zzfrVar, z13);
                            break;
                        case Place.TYPE_HEALTH /* 47 */:
                            z14 = true;
                            i16 = this.zzmi[i10];
                            zzeh.zzj(i16, (List) unsafe.getObject(t10, j10), zzfrVar, z14);
                            break;
                        case 48:
                            i17 = this.zzmi[i10];
                            list = (List) unsafe.getObject(t10, j10);
                            z15 = true;
                            zzeh.zze(i17, list, zzfrVar, z15);
                            break;
                        case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                            zzeh.zzb(this.zzmi[i10], (List<?>) unsafe.getObject(t10, j10), zzfrVar, zzad(i10));
                            break;
                        case Place.TYPE_HOSPITAL /* 50 */:
                            zza(zzfrVar, i20, unsafe.getObject(t10, j10), i10);
                            break;
                        case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zza(i20, zze(t10, j10));
                            }
                            break;
                        case Place.TYPE_JEWELRY_STORE /* 52 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zza(i20, zzf(t10, j10));
                            }
                            break;
                        case Place.TYPE_LAUNDRY /* 53 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzi(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_LAWYER /* 54 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zza(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_LIBRARY /* 55 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzc(i20, zzg(t10, j10));
                            }
                            break;
                        case Place.TYPE_LIQUOR_STORE /* 56 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzc(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzf(i20, zzg(t10, j10));
                            }
                            break;
                        case Place.TYPE_LOCKSMITH /* 58 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzb(i20, zzi(t10, j10));
                            }
                            break;
                        case Place.TYPE_LODGING /* 59 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zza(i20, unsafe.getObject(t10, j10), zzfrVar);
                            }
                            break;
                        case Place.TYPE_MEAL_DELIVERY /* 60 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zza(i20, unsafe.getObject(t10, j10), zzad(i10));
                            }
                            break;
                        case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zza(i20, (zzbb) unsafe.getObject(t10, j10));
                            }
                            break;
                        case Place.TYPE_MOSQUE /* 62 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzd(i20, zzg(t10, j10));
                            }
                            break;
                        case Place.TYPE_MOVIE_RENTAL /* 63 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzn(i20, zzg(t10, j10));
                            }
                            break;
                        case 64:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzm(i20, zzg(t10, j10));
                            }
                            break;
                        case Place.TYPE_MOVING_COMPANY /* 65 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzj(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_MUSEUM /* 66 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zze(i20, zzg(t10, j10));
                            }
                            break;
                        case Place.TYPE_NIGHT_CLUB /* 67 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzb(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_PAINTER /* 68 */:
                            if (zza((zzds<T>) t10, i20, i10)) {
                                zzfrVar.zzb(i20, unsafe.getObject(t10, j10), zzad(i10));
                            }
                            break;
                    }
                }
                while (entry != null) {
                    this.zzmy.zza(zzfrVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                zza(this.zzmx, t10, zzfrVar);
            }
        }
        it = null;
        entry = null;
        length = this.zzmi.length;
        Unsafe unsafe2 = zzmh;
        int i182 = -1;
        int i192 = 0;
        while (i10 < length) {
        }
        while (entry != null) {
        }
        zza(this.zzmx, t10, zzfrVar);
    }

    private final boolean zzc(T t10, T t11, int i10) {
        return zza((zzds<T>) t10, i10) == zza((zzds<T>) t11, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zza(zzef zzefVar, byte[] bArr, int i10, int i11, zzay zzayVar) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = zzax.zza(i13, bArr, i12, zzayVar);
            i13 = zzayVar.zzfd;
        }
        int i14 = i12;
        if (i13 < 0 || i13 > i11 - i14) {
            throw zzco.zzbl();
        }
        Object newInstance = zzefVar.newInstance();
        int i15 = i13 + i14;
        zzefVar.zza(newInstance, bArr, i14, i15, zzayVar);
        zzefVar.zzc(newInstance);
        zzayVar.zzff = newInstance;
        return i15;
    }

    private final void zzb(T t10, T t11, int i10) {
        int zzag = zzag(i10);
        int i11 = this.zzmi[i10];
        long j10 = zzag & 1048575;
        if (zza((zzds<T>) t11, i11, i10)) {
            Object zzo = zzfd.zzo(t10, j10);
            Object zzo2 = zzfd.zzo(t11, j10);
            if (zzo != null && zzo2 != null) {
                zzfd.zza(t10, j10, zzci.zza(zzo, zzo2));
                zzb((zzds<T>) t10, i11, i10);
            } else if (zzo2 != null) {
                zzfd.zza(t10, j10, zzo2);
                zzb((zzds<T>) t10, i11, i10);
            }
        }
    }

    private static <UT, UB> int zza(zzex<UT, UB> zzexVar, T t10) {
        return zzexVar.zzm(zzexVar.zzq(t10));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zza(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzay zzayVar) {
        Object valueOf;
        Object valueOf2;
        int zzb;
        long j11;
        int i18;
        Object valueOf3;
        int i19;
        Unsafe unsafe = zzmh;
        long j12 = this.zzmi[i17 + 2] & 1048575;
        switch (i16) {
            case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                if (i14 == 1) {
                    valueOf = Double.valueOf(zzax.zze(bArr, i10));
                    unsafe.putObject(t10, j10, valueOf);
                    zzb = i10 + 8;
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_JEWELRY_STORE /* 52 */:
                if (i14 == 5) {
                    valueOf2 = Float.valueOf(zzax.zzf(bArr, i10));
                    unsafe.putObject(t10, j10, valueOf2);
                    zzb = i10 + 4;
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_LAUNDRY /* 53 */:
            case Place.TYPE_LAWYER /* 54 */:
                if (i14 == 0) {
                    zzb = zzax.zzb(bArr, i10, zzayVar);
                    j11 = zzayVar.zzfe;
                    valueOf3 = Long.valueOf(j11);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_LIBRARY /* 55 */:
            case Place.TYPE_MOSQUE /* 62 */:
                if (i14 == 0) {
                    zzb = zzax.zza(bArr, i10, zzayVar);
                    i18 = zzayVar.zzfd;
                    valueOf3 = Integer.valueOf(i18);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_LIQUOR_STORE /* 56 */:
            case Place.TYPE_MOVING_COMPANY /* 65 */:
                if (i14 == 1) {
                    valueOf = Long.valueOf(zzax.zzd(bArr, i10));
                    unsafe.putObject(t10, j10, valueOf);
                    zzb = i10 + 8;
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
            case 64:
                if (i14 == 5) {
                    valueOf2 = Integer.valueOf(zzax.zzc(bArr, i10));
                    unsafe.putObject(t10, j10, valueOf2);
                    zzb = i10 + 4;
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_LOCKSMITH /* 58 */:
                if (i14 == 0) {
                    zzb = zzax.zzb(bArr, i10, zzayVar);
                    valueOf3 = Boolean.valueOf(zzayVar.zzfe != 0);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_LODGING /* 59 */:
                if (i14 == 2) {
                    zzb = zzax.zza(bArr, i10, zzayVar);
                    i19 = zzayVar.zzfd;
                    if (i19 == 0) {
                        valueOf3 = "";
                        unsafe.putObject(t10, j10, valueOf3);
                        unsafe.putInt(t10, j12, i13);
                        return zzb;
                    }
                    if ((i15 & 536870912) != 0 && !zzff.zze(bArr, zzb, zzb + i19)) {
                        throw zzco.zzbp();
                    }
                    unsafe.putObject(t10, j10, new String(bArr, zzb, i19, zzci.UTF_8));
                    zzb += i19;
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_MEAL_DELIVERY /* 60 */:
                if (i14 == 2) {
                    zzb = zza(zzad(i17), bArr, i10, i11, zzayVar);
                    Object object = unsafe.getInt(t10, j12) == i13 ? unsafe.getObject(t10, j10) : null;
                    valueOf3 = zzayVar.zzff;
                    if (object != null) {
                        valueOf3 = zzci.zza(object, valueOf3);
                    }
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                if (i14 == 2) {
                    zzb = zzax.zza(bArr, i10, zzayVar);
                    i19 = zzayVar.zzfd;
                    if (i19 == 0) {
                        valueOf3 = zzbb.zzfi;
                        unsafe.putObject(t10, j10, valueOf3);
                        unsafe.putInt(t10, j12, i13);
                        return zzb;
                    }
                    unsafe.putObject(t10, j10, zzbb.zzb(bArr, zzb, i19));
                    zzb += i19;
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_MOVIE_RENTAL /* 63 */:
                if (i14 == 0) {
                    int zza = zzax.zza(bArr, i10, zzayVar);
                    int i20 = zzayVar.zzfd;
                    zzck<?> zzaf = zzaf(i17);
                    if (zzaf != null && zzaf.zzb(i20) == null) {
                        zzn(t10).zzb(i12, Long.valueOf(i20));
                        return zza;
                    }
                    unsafe.putObject(t10, j10, Integer.valueOf(i20));
                    zzb = zza;
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_MUSEUM /* 66 */:
                if (i14 == 0) {
                    zzb = zzax.zza(bArr, i10, zzayVar);
                    i18 = zzbk.zzm(zzayVar.zzfd);
                    valueOf3 = Integer.valueOf(i18);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_NIGHT_CLUB /* 67 */:
                if (i14 == 0) {
                    zzb = zzax.zzb(bArr, i10, zzayVar);
                    j11 = zzbk.zza(zzayVar.zzfe);
                    valueOf3 = Long.valueOf(j11);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            case Place.TYPE_PAINTER /* 68 */:
                if (i14 == 3) {
                    zzb = zza(zzad(i17), bArr, i10, i11, (i12 & (-8)) | 4, zzayVar);
                    Object object2 = unsafe.getInt(t10, j12) == i13 ? unsafe.getObject(t10, j10) : null;
                    valueOf3 = zzayVar.zzff;
                    if (object2 != null) {
                        valueOf3 = zzci.zza(object2, valueOf3);
                    }
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzb;
                }
                return i10;
            default:
                return i10;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0231, code lost:
    
        if (r29.zzfe != 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0233, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0236, code lost:
    
        r12.addBoolean(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0239, code lost:
    
        if (r4 >= r19) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x023b, code lost:
    
        r6 = com.google.android.gms.internal.clearcut.zzax.zza(r17, r4, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0241, code lost:
    
        if (r20 != r29.zzfd) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0243, code lost:
    
        r4 = com.google.android.gms.internal.clearcut.zzax.zzb(r17, r6, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x024b, code lost:
    
        if (r29.zzfe == 0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0235, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0236, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0139, code lost:
    
        if (r4 == 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x013b, code lost:
    
        r12.add(com.google.android.gms.internal.clearcut.zzbb.zzfi);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0149, code lost:
    
        if (r1 >= r19) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014b, code lost:
    
        r4 = com.google.android.gms.internal.clearcut.zzax.zza(r17, r1, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0151, code lost:
    
        if (r20 != r29.zzfd) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0153, code lost:
    
        r1 = com.google.android.gms.internal.clearcut.zzax.zza(r17, r4, r29);
        r4 = r29.zzfd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0159, code lost:
    
        if (r4 != 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0141, code lost:
    
        r12.add(com.google.android.gms.internal.clearcut.zzbb.zzb(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0149, code lost:
    
        r12.add(com.google.android.gms.internal.clearcut.zzbb.zzb(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x024b -> B:117:0x0233). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0159 -> B:60:0x013b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x01aa -> B:74:0x018b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x01e0 -> B:85:0x01b9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zza(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, zzay zzayVar) {
        int zzb;
        int zza;
        int zza2;
        int zzb2;
        int i17 = i10;
        Unsafe unsafe = zzmh;
        zzcn zzcnVar = (zzcn) unsafe.getObject(t10, j11);
        if (!zzcnVar.zzu()) {
            int size = zzcnVar.size();
            zzcnVar = zzcnVar.zzi(size == 0 ? 10 : size << 1);
            unsafe.putObject(t10, j11, zzcnVar);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    zzbq zzbqVar = (zzbq) zzcnVar;
                    int zza3 = zzax.zza(bArr, i17, zzayVar);
                    int i18 = zzayVar.zzfd + zza3;
                    while (zza3 < i18) {
                        zzbqVar.zzc(zzax.zze(bArr, zza3));
                        zza3 += 8;
                    }
                    if (zza3 == i18) {
                        return zza3;
                    }
                    throw zzco.zzbl();
                }
                if (i14 == 1) {
                    zzbq zzbqVar2 = (zzbq) zzcnVar;
                    zzbqVar2.zzc(zzax.zze(bArr, i10));
                    while (true) {
                        int i19 = i17 + 8;
                        if (i19 >= i11) {
                            return i19;
                        }
                        i17 = zzax.zza(bArr, i19, zzayVar);
                        if (i12 != zzayVar.zzfd) {
                            return i19;
                        }
                        zzbqVar2.zzc(zzax.zze(bArr, i17));
                    }
                }
                return i17;
            case 19:
            case Place.TYPE_FIRE_STATION /* 36 */:
                if (i14 == 2) {
                    zzce zzceVar = (zzce) zzcnVar;
                    int zza4 = zzax.zza(bArr, i17, zzayVar);
                    int i20 = zzayVar.zzfd + zza4;
                    while (zza4 < i20) {
                        zzceVar.zzc(zzax.zzf(bArr, zza4));
                        zza4 += 4;
                    }
                    if (zza4 == i20) {
                        return zza4;
                    }
                    throw zzco.zzbl();
                }
                if (i14 == 5) {
                    zzce zzceVar2 = (zzce) zzcnVar;
                    zzceVar2.zzc(zzax.zzf(bArr, i10));
                    while (true) {
                        int i21 = i17 + 4;
                        if (i21 >= i11) {
                            return i21;
                        }
                        i17 = zzax.zza(bArr, i21, zzayVar);
                        if (i12 != zzayVar.zzfd) {
                            return i21;
                        }
                        zzceVar2.zzc(zzax.zzf(bArr, i17));
                    }
                }
                return i17;
            case 20:
            case 21:
            case Place.TYPE_FLORIST /* 37 */:
            case Place.TYPE_FOOD /* 38 */:
                if (i14 == 2) {
                    zzdc zzdcVar = (zzdc) zzcnVar;
                    int zza5 = zzax.zza(bArr, i17, zzayVar);
                    int i22 = zzayVar.zzfd + zza5;
                    while (zza5 < i22) {
                        zza5 = zzax.zzb(bArr, zza5, zzayVar);
                        zzdcVar.zzm(zzayVar.zzfe);
                    }
                    if (zza5 == i22) {
                        return zza5;
                    }
                    throw zzco.zzbl();
                }
                if (i14 == 0) {
                    zzdc zzdcVar2 = (zzdc) zzcnVar;
                    do {
                        zzb = zzax.zzb(bArr, i17, zzayVar);
                        zzdcVar2.zzm(zzayVar.zzfe);
                        if (zzb >= i11) {
                            return zzb;
                        }
                        i17 = zzax.zza(bArr, zzb, zzayVar);
                    } while (i12 == zzayVar.zzfd);
                    return zzb;
                }
                return i17;
            case 22:
            case Place.TYPE_DEPARTMENT_STORE /* 29 */:
            case Place.TYPE_FUNERAL_HOME /* 39 */:
            case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                if (i14 == 2) {
                    return zzax.zza(bArr, i17, (zzcn<?>) zzcnVar, zzayVar);
                }
                if (i14 == 0) {
                    return zzax.zza(i12, bArr, i10, i11, (zzcn<?>) zzcnVar, zzayVar);
                }
                return i17;
            case 23:
            case 32:
            case Place.TYPE_FURNITURE_STORE /* 40 */:
            case Place.TYPE_HARDWARE_STORE /* 46 */:
                if (i14 == 2) {
                    zzdc zzdcVar3 = (zzdc) zzcnVar;
                    int zza6 = zzax.zza(bArr, i17, zzayVar);
                    int i23 = zzayVar.zzfd + zza6;
                    while (zza6 < i23) {
                        zzdcVar3.zzm(zzax.zzd(bArr, zza6));
                        zza6 += 8;
                    }
                    if (zza6 == i23) {
                        return zza6;
                    }
                    throw zzco.zzbl();
                }
                if (i14 == 1) {
                    zzdc zzdcVar4 = (zzdc) zzcnVar;
                    zzdcVar4.zzm(zzax.zzd(bArr, i10));
                    while (true) {
                        int i24 = i17 + 8;
                        if (i24 >= i11) {
                            return i24;
                        }
                        i17 = zzax.zza(bArr, i24, zzayVar);
                        if (i12 != zzayVar.zzfd) {
                            return i24;
                        }
                        zzdcVar4.zzm(zzax.zzd(bArr, i17));
                    }
                }
                return i17;
            case 24:
            case Place.TYPE_ELECTRICIAN /* 31 */:
            case Place.TYPE_GAS_STATION /* 41 */:
            case Place.TYPE_HAIR_CARE /* 45 */:
                if (i14 == 2) {
                    zzch zzchVar = (zzch) zzcnVar;
                    int zza7 = zzax.zza(bArr, i17, zzayVar);
                    int i25 = zzayVar.zzfd + zza7;
                    while (zza7 < i25) {
                        zzchVar.zzac(zzax.zzc(bArr, zza7));
                        zza7 += 4;
                    }
                    if (zza7 == i25) {
                        return zza7;
                    }
                    throw zzco.zzbl();
                }
                if (i14 == 5) {
                    zzch zzchVar2 = (zzch) zzcnVar;
                    zzchVar2.zzac(zzax.zzc(bArr, i10));
                    while (true) {
                        int i26 = i17 + 4;
                        if (i26 >= i11) {
                            return i26;
                        }
                        i17 = zzax.zza(bArr, i26, zzayVar);
                        if (i12 != zzayVar.zzfd) {
                            return i26;
                        }
                        zzchVar2.zzac(zzax.zzc(bArr, i17));
                    }
                }
                return i17;
            case Place.TYPE_CLOTHING_STORE /* 25 */:
            case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                if (i14 != 2) {
                    if (i14 == 0) {
                        zzaz zzazVar = (zzaz) zzcnVar;
                        i17 = zzax.zzb(bArr, i17, zzayVar);
                        break;
                    }
                    return i17;
                }
                zzaz zzazVar2 = (zzaz) zzcnVar;
                zza = zzax.zza(bArr, i17, zzayVar);
                int i27 = zzayVar.zzfd + zza;
                while (zza < i27) {
                    zza = zzax.zzb(bArr, zza, zzayVar);
                    zzazVar2.addBoolean(zzayVar.zzfe != 0);
                }
                if (zza != i27) {
                    throw zzco.zzbl();
                }
                return zza;
            case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                if (i14 == 2) {
                    long j12 = j10 & 536870912;
                    i17 = zzax.zza(bArr, i17, zzayVar);
                    if (j12 == 0) {
                        int i28 = zzayVar.zzfd;
                        if (i28 != 0) {
                            zzcnVar.add(new String(bArr, i17, i28, zzci.UTF_8));
                            i17 += i28;
                            while (i17 < i11) {
                                int zza8 = zzax.zza(bArr, i17, zzayVar);
                                if (i12 == zzayVar.zzfd) {
                                    i17 = zzax.zza(bArr, zza8, zzayVar);
                                    int i29 = zzayVar.zzfd;
                                    if (i29 != 0) {
                                        zzcnVar.add(new String(bArr, i17, i29, zzci.UTF_8));
                                        i17 += i29;
                                    }
                                }
                            }
                        }
                        zzcnVar.add("");
                        while (i17 < i11) {
                        }
                    } else {
                        int i30 = zzayVar.zzfd;
                        if (i30 != 0) {
                            int i31 = i17 + i30;
                            if (!zzff.zze(bArr, i17, i31)) {
                                throw zzco.zzbp();
                            }
                            zzcnVar.add(new String(bArr, i17, i30, zzci.UTF_8));
                            i17 = i31;
                            while (i17 < i11) {
                                int zza9 = zzax.zza(bArr, i17, zzayVar);
                                if (i12 == zzayVar.zzfd) {
                                    i17 = zzax.zza(bArr, zza9, zzayVar);
                                    int i32 = zzayVar.zzfd;
                                    if (i32 != 0) {
                                        int i33 = i17 + i32;
                                        if (!zzff.zze(bArr, i17, i33)) {
                                            throw zzco.zzbp();
                                        }
                                        zzcnVar.add(new String(bArr, i17, i32, zzci.UTF_8));
                                        i17 = i33;
                                    }
                                }
                            }
                        }
                        zzcnVar.add("");
                        while (i17 < i11) {
                        }
                    }
                }
                return i17;
            case Place.TYPE_COURTHOUSE /* 27 */:
                if (i14 == 2) {
                    return zza((zzef<?>) zzad(i15), i12, bArr, i10, i11, (zzcn<?>) zzcnVar, zzayVar);
                }
                return i17;
            case Place.TYPE_DENTIST /* 28 */:
                if (i14 == 2) {
                    int zza10 = zzax.zza(bArr, i17, zzayVar);
                    int i34 = zzayVar.zzfd;
                    break;
                }
                return i17;
            case Place.TYPE_DOCTOR /* 30 */:
            case Place.TYPE_GYM /* 44 */:
                if (i14 != 2) {
                    if (i14 == 0) {
                        zza = zzax.zza(i12, bArr, i10, i11, (zzcn<?>) zzcnVar, zzayVar);
                    }
                    return i17;
                }
                zza = zzax.zza(bArr, i17, (zzcn<?>) zzcnVar, zzayVar);
                zzcg zzcgVar = (zzcg) t10;
                zzey zzeyVar = zzcgVar.zzjp;
                if (zzeyVar == zzey.zzea()) {
                    zzeyVar = null;
                }
                zzey zzeyVar2 = (zzey) zzeh.zza(i13, zzcnVar, zzaf(i15), zzeyVar, this.zzmx);
                if (zzeyVar2 != null) {
                    zzcgVar.zzjp = zzeyVar2;
                }
                return zza;
            case 33:
            case Place.TYPE_HEALTH /* 47 */:
                if (i14 == 2) {
                    zzch zzchVar3 = (zzch) zzcnVar;
                    int zza11 = zzax.zza(bArr, i17, zzayVar);
                    int i35 = zzayVar.zzfd + zza11;
                    while (zza11 < i35) {
                        zza11 = zzax.zza(bArr, zza11, zzayVar);
                        zzchVar3.zzac(zzbk.zzm(zzayVar.zzfd));
                    }
                    if (zza11 == i35) {
                        return zza11;
                    }
                    throw zzco.zzbl();
                }
                if (i14 == 0) {
                    zzch zzchVar4 = (zzch) zzcnVar;
                    do {
                        zza2 = zzax.zza(bArr, i17, zzayVar);
                        zzchVar4.zzac(zzbk.zzm(zzayVar.zzfd));
                        if (zza2 >= i11) {
                            return zza2;
                        }
                        i17 = zzax.zza(bArr, zza2, zzayVar);
                    } while (i12 == zzayVar.zzfd);
                    return zza2;
                }
                return i17;
            case 34:
            case 48:
                if (i14 == 2) {
                    zzdc zzdcVar5 = (zzdc) zzcnVar;
                    int zza12 = zzax.zza(bArr, i17, zzayVar);
                    int i36 = zzayVar.zzfd + zza12;
                    while (zza12 < i36) {
                        zza12 = zzax.zzb(bArr, zza12, zzayVar);
                        zzdcVar5.zzm(zzbk.zza(zzayVar.zzfe));
                    }
                    if (zza12 == i36) {
                        return zza12;
                    }
                    throw zzco.zzbl();
                }
                if (i14 == 0) {
                    zzdc zzdcVar6 = (zzdc) zzcnVar;
                    do {
                        zzb2 = zzax.zzb(bArr, i17, zzayVar);
                        zzdcVar6.zzm(zzbk.zza(zzayVar.zzfe));
                        if (zzb2 >= i11) {
                            return zzb2;
                        }
                        i17 = zzax.zza(bArr, zzb2, zzayVar);
                    } while (i12 == zzayVar.zzfd);
                    return zzb2;
                }
                return i17;
            case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                if (i14 == 3) {
                    zzef zzad = zzad(i15);
                    int i37 = (i12 & (-8)) | 4;
                    i17 = zza(zzad, bArr, i10, i11, i37, zzayVar);
                    while (true) {
                        zzcnVar.add(zzayVar.zzff);
                        if (i17 < i11) {
                            int zza13 = zzax.zza(bArr, i17, zzayVar);
                            if (i12 == zzayVar.zzfd) {
                                i17 = zza(zzad, bArr, zza13, i11, i37, zzayVar);
                            }
                        }
                    }
                }
                return i17;
            default:
                return i17;
        }
    }

    private final <K, V> int zza(T t10, byte[] bArr, int i10, int i11, int i12, int i13, long j10, zzay zzayVar) {
        Unsafe unsafe = zzmh;
        Object zzae = zzae(i12);
        Object object = unsafe.getObject(t10, j10);
        if (this.zzmz.zzi(object)) {
            Object zzk = this.zzmz.zzk(zzae);
            this.zzmz.zzb(zzk, object);
            unsafe.putObject(t10, j10, zzk);
            object = zzk;
        }
        zzdh<?, ?> zzl = this.zzmz.zzl(zzae);
        Map<?, ?> zzg = this.zzmz.zzg(object);
        int zza = zzax.zza(bArr, i10, zzayVar);
        int i14 = zzayVar.zzfd;
        if (i14 < 0 || i14 > i11 - zza) {
            throw zzco.zzbl();
        }
        int i15 = i14 + zza;
        K k10 = zzl.zzmc;
        V v10 = zzl.zzdu;
        while (zza < i15) {
            int i16 = zza + 1;
            int i17 = bArr[zza];
            if (i17 < 0) {
                i16 = zzax.zza(i17, bArr, i16, zzayVar);
                i17 = zzayVar.zzfd;
            }
            int i18 = i16;
            int i19 = i17 >>> 3;
            int i20 = i17 & 7;
            if (i19 != 1) {
                if (i19 == 2 && i20 == zzl.zzmd.zzel()) {
                    zza = zza(bArr, i18, i11, zzl.zzmd, zzl.zzdu.getClass(), zzayVar);
                    v10 = zzayVar.zzff;
                }
                zza = zzax.zza(i17, bArr, i18, i11, zzayVar);
            } else if (i20 == zzl.zzmb.zzel()) {
                zza = zza(bArr, i18, i11, zzl.zzmb, (Class<?>) null, zzayVar);
                k10 = (K) zzayVar.zzff;
            } else {
                zza = zzax.zza(i17, bArr, i18, i11, zzayVar);
            }
        }
        if (zza != i15) {
            throw zzco.zzbo();
        }
        zzg.put(k10, v10);
        return i15;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:97:0x0068. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0374 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zza(T t10, byte[] bArr, int i10, int i11, int i12, zzay zzayVar) {
        Unsafe unsafe;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        T t11;
        zzck<?> zzaf;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        zzay zzayVar2;
        int i25;
        int i26;
        int i27;
        long j10;
        Object obj;
        zzay zzayVar3;
        int zze;
        zzds<T> zzdsVar = this;
        T t12 = t10;
        byte[] bArr2 = bArr;
        int i28 = i11;
        int i29 = i12;
        zzay zzayVar4 = zzayVar;
        Unsafe unsafe2 = zzmh;
        int i30 = -1;
        int i31 = i10;
        int i32 = 0;
        int i33 = 0;
        int i34 = -1;
        while (true) {
            if (i31 < i28) {
                int i35 = i31 + 1;
                byte b10 = bArr2[i31];
                if (b10 < 0) {
                    i19 = zzax.zza(b10, bArr2, i35, zzayVar4);
                    i18 = zzayVar4.zzfd;
                } else {
                    i18 = b10;
                    i19 = i35;
                }
                int i36 = i18 >>> 3;
                int i37 = i18 & 7;
                int zzai = zzdsVar.zzai(i36);
                if (zzai != i30) {
                    int[] iArr = zzdsVar.zzmi;
                    int i38 = iArr[zzai + 1];
                    int i39 = (i38 & 267386880) >>> 20;
                    int i40 = i18;
                    long j11 = i38 & 1048575;
                    if (i39 <= 17) {
                        int i41 = iArr[zzai + 2];
                        int i42 = 1 << (i41 >>> 20);
                        int i43 = i41 & 1048575;
                        if (i43 != i34) {
                            if (i34 != -1) {
                                unsafe2.putInt(t12, i34, i33);
                            }
                            i33 = unsafe2.getInt(t12, i43);
                            i34 = i43;
                        }
                        switch (i39) {
                            case 0:
                                i15 = i40;
                                zzayVar2 = zzayVar;
                                i25 = i19;
                                i26 = i34;
                                bArr2 = bArr;
                                if (i37 == 1) {
                                    zzfd.zza(t12, j11, zzax.zze(bArr2, i25));
                                    i31 = i25 + 8;
                                    i33 |= i42;
                                    i34 = i26;
                                    i28 = i11;
                                    i32 = i15;
                                    zzayVar4 = zzayVar2;
                                    i30 = -1;
                                    i29 = i12;
                                    break;
                                } else {
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13 && i13 != 0) {
                                        i16 = i34;
                                        i17 = -1;
                                        i14 = i24;
                                        break;
                                    } else {
                                        i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                        zzdsVar = this;
                                        t12 = t10;
                                        bArr2 = bArr;
                                        i28 = i11;
                                        i29 = i13;
                                        i32 = i15;
                                        unsafe2 = unsafe;
                                        i30 = -1;
                                        zzayVar4 = zzayVar;
                                        break;
                                    }
                                }
                            case 1:
                                i15 = i40;
                                zzayVar2 = zzayVar;
                                i25 = i19;
                                i26 = i34;
                                bArr2 = bArr;
                                if (i37 == 5) {
                                    zzfd.zza((Object) t12, j11, zzax.zzf(bArr2, i25));
                                    i31 = i25 + 4;
                                    i33 |= i42;
                                    i34 = i26;
                                    i28 = i11;
                                    i32 = i15;
                                    zzayVar4 = zzayVar2;
                                    i30 = -1;
                                    i29 = i12;
                                    break;
                                } else {
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                i15 = i40;
                                i25 = i19;
                                i26 = i34;
                                bArr2 = bArr;
                                if (i37 == 0) {
                                    int zzb = zzax.zzb(bArr2, i25, zzayVar);
                                    unsafe2.putLong(t10, j11, zzayVar.zzfe);
                                    i33 |= i42;
                                    i34 = i26;
                                    i28 = i11;
                                    i32 = i15;
                                    zzayVar4 = zzayVar;
                                    i31 = zzb;
                                    i30 = -1;
                                    i29 = i12;
                                    break;
                                } else {
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 4:
                            case 11:
                                i15 = i40;
                                zzayVar2 = zzayVar;
                                i25 = i19;
                                i26 = i34;
                                bArr2 = bArr;
                                if (i37 == 0) {
                                    i31 = zzax.zza(bArr2, i25, zzayVar2);
                                    unsafe2.putInt(t12, j11, zzayVar2.zzfd);
                                    i33 |= i42;
                                    i34 = i26;
                                    i28 = i11;
                                    i32 = i15;
                                    zzayVar4 = zzayVar2;
                                    i30 = -1;
                                    i29 = i12;
                                    break;
                                } else {
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 5:
                            case 14:
                                i15 = i40;
                                zzayVar2 = zzayVar;
                                i26 = i34;
                                bArr2 = bArr;
                                if (i37 == 1) {
                                    unsafe2.putLong(t10, j11, zzax.zzd(bArr2, i19));
                                    i31 = i19 + 8;
                                    i33 |= i42;
                                    i34 = i26;
                                    i28 = i11;
                                    i32 = i15;
                                    zzayVar4 = zzayVar2;
                                    i30 = -1;
                                    i29 = i12;
                                    break;
                                } else {
                                    i25 = i19;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 6:
                            case 13:
                                i15 = i40;
                                i27 = i11;
                                zzayVar2 = zzayVar;
                                i26 = i34;
                                bArr2 = bArr;
                                if (i37 == 5) {
                                    unsafe2.putInt(t12, j11, zzax.zzc(bArr2, i19));
                                    i31 = i19 + 4;
                                    i33 |= i42;
                                    i34 = i26;
                                    i28 = i27;
                                    i32 = i15;
                                    zzayVar4 = zzayVar2;
                                    i30 = -1;
                                    i29 = i12;
                                    break;
                                } else {
                                    i25 = i19;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 7:
                                i15 = i40;
                                i27 = i11;
                                zzayVar2 = zzayVar;
                                i26 = i34;
                                bArr2 = bArr;
                                if (i37 == 0) {
                                    i31 = zzax.zzb(bArr2, i19, zzayVar2);
                                    zzfd.zza(t12, j11, zzayVar2.zzfe != 0);
                                    i33 |= i42;
                                    i34 = i26;
                                    i28 = i27;
                                    i32 = i15;
                                    zzayVar4 = zzayVar2;
                                    i30 = -1;
                                    i29 = i12;
                                    break;
                                } else {
                                    i25 = i19;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 8:
                                i15 = i40;
                                i27 = i11;
                                zzayVar2 = zzayVar;
                                i26 = i34;
                                j10 = j11;
                                bArr2 = bArr;
                                if (i37 == 2) {
                                    i31 = (i38 & 536870912) == 0 ? zzax.zzc(bArr2, i19, zzayVar2) : zzax.zzd(bArr2, i19, zzayVar2);
                                    obj = zzayVar2.zzff;
                                    unsafe2.putObject(t12, j10, obj);
                                    i33 |= i42;
                                    i34 = i26;
                                    i28 = i27;
                                    i32 = i15;
                                    zzayVar4 = zzayVar2;
                                    i30 = -1;
                                    i29 = i12;
                                    break;
                                } else {
                                    i25 = i19;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 9:
                                i15 = i40;
                                zzayVar2 = zzayVar;
                                i26 = i34;
                                j10 = j11;
                                bArr2 = bArr;
                                if (i37 == 2) {
                                    i27 = i11;
                                    i31 = zza(zzdsVar.zzad(zzai), bArr2, i19, i27, zzayVar2);
                                    obj = (i33 & i42) == 0 ? zzayVar2.zzff : zzci.zza(unsafe2.getObject(t12, j10), zzayVar2.zzff);
                                    unsafe2.putObject(t12, j10, obj);
                                    i33 |= i42;
                                    i34 = i26;
                                    i28 = i27;
                                    i32 = i15;
                                    zzayVar4 = zzayVar2;
                                    i30 = -1;
                                    i29 = i12;
                                    break;
                                } else {
                                    i25 = i19;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 10:
                                i15 = i40;
                                zzayVar3 = zzayVar;
                                i30 = -1;
                                bArr2 = bArr;
                                if (i37 == 2) {
                                    zze = zzax.zze(bArr2, i19, zzayVar3);
                                    unsafe2.putObject(t12, j11, zzayVar3.zzff);
                                    i33 |= i42;
                                    i28 = i11;
                                    i31 = zze;
                                    i32 = i15;
                                    zzayVar4 = zzayVar3;
                                    i29 = i12;
                                    break;
                                } else {
                                    i25 = i19;
                                    i26 = i34;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 12:
                                i15 = i40;
                                zzayVar3 = zzayVar;
                                i30 = -1;
                                bArr2 = bArr;
                                if (i37 == 0) {
                                    i31 = zzax.zza(bArr2, i19, zzayVar3);
                                    int i44 = zzayVar3.zzfd;
                                    zzck<?> zzaf2 = zzdsVar.zzaf(zzai);
                                    if (zzaf2 == null || zzaf2.zzb(i44) != null) {
                                        unsafe2.putInt(t12, j11, i44);
                                        i33 |= i42;
                                    } else {
                                        zzn(t10).zzb(i15, Long.valueOf(i44));
                                    }
                                    i28 = i11;
                                    i32 = i15;
                                    zzayVar4 = zzayVar3;
                                    i29 = i12;
                                    break;
                                } else {
                                    i25 = i19;
                                    i26 = i34;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 15:
                                i15 = i40;
                                zzayVar3 = zzayVar;
                                i30 = -1;
                                bArr2 = bArr;
                                if (i37 == 0) {
                                    zze = zzax.zza(bArr2, i19, zzayVar3);
                                    unsafe2.putInt(t12, j11, zzbk.zzm(zzayVar3.zzfd));
                                    i33 |= i42;
                                    i28 = i11;
                                    i31 = zze;
                                    i32 = i15;
                                    zzayVar4 = zzayVar3;
                                    i29 = i12;
                                    break;
                                } else {
                                    i25 = i19;
                                    i26 = i34;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 16:
                                i15 = i40;
                                i30 = -1;
                                if (i37 == 0) {
                                    bArr2 = bArr;
                                    int zzb2 = zzax.zzb(bArr2, i19, zzayVar);
                                    unsafe2.putLong(t10, j11, zzbk.zza(zzayVar.zzfe));
                                    i33 |= i42;
                                    i32 = i15;
                                    zzayVar4 = zzayVar;
                                    i31 = zzb2;
                                    i28 = i11;
                                    i29 = i12;
                                    break;
                                } else {
                                    i25 = i19;
                                    i26 = i34;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            case 17:
                                if (i37 == 3) {
                                    i15 = i40;
                                    i30 = -1;
                                    i31 = zza(zzdsVar.zzad(zzai), bArr, i19, i11, (i36 << 3) | 4, zzayVar);
                                    zzayVar3 = zzayVar;
                                    unsafe2.putObject(t12, j11, (i33 & i42) == 0 ? zzayVar3.zzff : zzci.zza(unsafe2.getObject(t12, j11), zzayVar3.zzff));
                                    i33 |= i42;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i32 = i15;
                                    zzayVar4 = zzayVar3;
                                    i29 = i12;
                                    break;
                                } else {
                                    i15 = i40;
                                    i25 = i19;
                                    i26 = i34;
                                    i34 = i26;
                                    i13 = i12;
                                    i24 = i25;
                                    unsafe = unsafe2;
                                    if (i15 != i13) {
                                    }
                                    i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i28 = i11;
                                    i29 = i13;
                                    i32 = i15;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                    zzayVar4 = zzayVar;
                                    break;
                                }
                                break;
                            default:
                                i15 = i40;
                                i25 = i19;
                                i26 = i34;
                                i34 = i26;
                                i13 = i12;
                                i24 = i25;
                                unsafe = unsafe2;
                                if (i15 != i13) {
                                }
                                i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                                zzdsVar = this;
                                t12 = t10;
                                bArr2 = bArr;
                                i28 = i11;
                                i29 = i13;
                                i32 = i15;
                                unsafe2 = unsafe;
                                i30 = -1;
                                zzayVar4 = zzayVar;
                                break;
                        }
                    } else {
                        int i45 = i19;
                        i23 = i34;
                        bArr2 = bArr;
                        if (i39 != 27) {
                            i22 = i33;
                            if (i39 <= 49) {
                                i21 = i40;
                                unsafe = unsafe2;
                                i31 = zza((zzds<T>) t10, bArr, i45, i11, i40, i36, i37, zzai, i38, i39, j11, zzayVar);
                                if (i31 == i45) {
                                    i15 = i21;
                                    i13 = i12;
                                    i24 = i31;
                                    i34 = i23;
                                    i33 = i22;
                                } else {
                                    zzdsVar = this;
                                    t12 = t10;
                                    bArr2 = bArr;
                                    i32 = i21;
                                    i28 = i11;
                                    i29 = i12;
                                    zzayVar4 = zzayVar;
                                    i34 = i23;
                                    i33 = i22;
                                    unsafe2 = unsafe;
                                    i30 = -1;
                                }
                            } else {
                                i20 = i45;
                                i21 = i40;
                                unsafe = unsafe2;
                                if (i39 != 50) {
                                    i31 = zza((zzds<T>) t10, bArr, i20, i11, i21, i36, i37, i38, i39, j11, zzai, zzayVar);
                                    if (i31 == i20) {
                                        i15 = i21;
                                        i13 = i12;
                                        i24 = i31;
                                        i34 = i23;
                                        i33 = i22;
                                    } else {
                                        zzdsVar = this;
                                        t12 = t10;
                                        bArr2 = bArr;
                                        i32 = i21;
                                        i28 = i11;
                                        i29 = i12;
                                        zzayVar4 = zzayVar;
                                        i34 = i23;
                                        i33 = i22;
                                        unsafe2 = unsafe;
                                        i30 = -1;
                                    }
                                } else if (i37 == 2) {
                                    i31 = zza(t10, bArr, i20, i11, zzai, i36, j11, zzayVar);
                                    if (i31 == i20) {
                                        i15 = i21;
                                        i13 = i12;
                                        i24 = i31;
                                        i34 = i23;
                                        i33 = i22;
                                    } else {
                                        zzdsVar = this;
                                        t12 = t10;
                                        bArr2 = bArr;
                                        i32 = i21;
                                        i28 = i11;
                                        i29 = i12;
                                        zzayVar4 = zzayVar;
                                        i34 = i23;
                                        i33 = i22;
                                        unsafe2 = unsafe;
                                        i30 = -1;
                                    }
                                } else {
                                    i15 = i21;
                                    i13 = i12;
                                    i24 = i20;
                                    i34 = i23;
                                    i33 = i22;
                                }
                            }
                            if (i15 != i13) {
                            }
                            i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                            zzdsVar = this;
                            t12 = t10;
                            bArr2 = bArr;
                            i28 = i11;
                            i29 = i13;
                            i32 = i15;
                            unsafe2 = unsafe;
                            i30 = -1;
                            zzayVar4 = zzayVar;
                        } else if (i37 == 2) {
                            zzcn zzcnVar = (zzcn) unsafe2.getObject(t12, j11);
                            if (!zzcnVar.zzu()) {
                                int size = zzcnVar.size();
                                zzcnVar = zzcnVar.zzi(size == 0 ? 10 : size << 1);
                                unsafe2.putObject(t12, j11, zzcnVar);
                            }
                            zzcn zzcnVar2 = zzcnVar;
                            zzef zzad = zzdsVar.zzad(zzai);
                            i32 = i40;
                            i31 = zza((zzef<?>) zzad, i32, bArr, i45, i11, (zzcn<?>) zzcnVar2, zzayVar);
                            i28 = i11;
                            i29 = i12;
                            i34 = i23;
                            i33 = i33;
                            i30 = -1;
                            zzayVar4 = zzayVar;
                        } else {
                            i22 = i33;
                            i20 = i45;
                            i21 = i40;
                        }
                    }
                } else {
                    i20 = i19;
                    i21 = i18;
                    i22 = i33;
                    i23 = i34;
                }
                unsafe = unsafe2;
                i15 = i21;
                i13 = i12;
                i24 = i20;
                i34 = i23;
                i33 = i22;
                if (i15 != i13) {
                }
                i31 = zza(i15, bArr, i24, i11, t10, zzayVar);
                zzdsVar = this;
                t12 = t10;
                bArr2 = bArr;
                i28 = i11;
                i29 = i13;
                i32 = i15;
                unsafe2 = unsafe;
                i30 = -1;
                zzayVar4 = zzayVar;
            } else {
                int i46 = i34;
                unsafe = unsafe2;
                i13 = i29;
                i14 = i31;
                i15 = i32;
                i16 = i46;
                i17 = -1;
            }
        }
        if (i16 != i17) {
            t11 = t10;
            unsafe.putInt(t11, i16, i33);
        } else {
            t11 = t10;
        }
        int[] iArr2 = this.zzmt;
        if (iArr2 != null) {
            Object obj2 = null;
            for (int i47 : iArr2) {
                zzex zzexVar = this.zzmx;
                int i48 = this.zzmi[i47];
                Object zzo = zzfd.zzo(t11, zzag(i47) & 1048575);
                if (zzo != null && (zzaf = zzaf(i47)) != null) {
                    obj2 = zza(i47, i48, this.zzmz.zzg(zzo), zzaf, (zzck<?>) obj2, (zzex<UT, zzck<?>>) zzexVar);
                }
                obj2 = (zzey) obj2;
            }
            if (obj2 != null) {
                this.zzmx.zzf(t11, obj2);
            }
        }
        if (i13 == 0) {
            if (i14 != i11) {
                throw zzco.zzbo();
            }
        } else if (i14 > i11 || i15 != i13) {
            throw zzco.zzbo();
        }
        return i14;
    }

    private static int zza(byte[] bArr, int i10, int i11, zzfl zzflVar, Class<?> cls, zzay zzayVar) {
        int zzb;
        Object valueOf;
        Object valueOf2;
        Object valueOf3;
        int i12;
        long j10;
        switch (zzdt.zzgq[zzflVar.ordinal()]) {
            case 1:
                zzb = zzax.zzb(bArr, i10, zzayVar);
                valueOf = Boolean.valueOf(zzayVar.zzfe != 0);
                zzayVar.zzff = valueOf;
                return zzb;
            case 2:
                return zzax.zze(bArr, i10, zzayVar);
            case 3:
                valueOf2 = Double.valueOf(zzax.zze(bArr, i10));
                zzayVar.zzff = valueOf2;
                return i10 + 8;
            case 4:
            case 5:
                valueOf3 = Integer.valueOf(zzax.zzc(bArr, i10));
                zzayVar.zzff = valueOf3;
                return i10 + 4;
            case 6:
            case 7:
                valueOf2 = Long.valueOf(zzax.zzd(bArr, i10));
                zzayVar.zzff = valueOf2;
                return i10 + 8;
            case 8:
                valueOf3 = Float.valueOf(zzax.zzf(bArr, i10));
                zzayVar.zzff = valueOf3;
                return i10 + 4;
            case 9:
            case 10:
            case 11:
                zzb = zzax.zza(bArr, i10, zzayVar);
                i12 = zzayVar.zzfd;
                valueOf = Integer.valueOf(i12);
                zzayVar.zzff = valueOf;
                return zzb;
            case 12:
            case 13:
                zzb = zzax.zzb(bArr, i10, zzayVar);
                j10 = zzayVar.zzfe;
                valueOf = Long.valueOf(j10);
                zzayVar.zzff = valueOf;
                return zzb;
            case 14:
                return zza((zzef) zzea.zzcm().zze(cls), bArr, i10, i11, zzayVar);
            case 15:
                zzb = zzax.zza(bArr, i10, zzayVar);
                i12 = zzbk.zzm(zzayVar.zzfd);
                valueOf = Integer.valueOf(i12);
                zzayVar.zzff = valueOf;
                return zzb;
            case 16:
                zzb = zzax.zzb(bArr, i10, zzayVar);
                j10 = zzbk.zza(zzayVar.zzfe);
                valueOf = Long.valueOf(j10);
                zzayVar.zzff = valueOf;
                return zzb;
            case 17:
                return zzax.zzd(bArr, i10, zzayVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    static <T> zzds<T> zza(Class<T> cls, zzdm zzdmVar, zzdw zzdwVar, zzcy zzcyVar, zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdj zzdjVar) {
        int zzcu;
        int i10;
        int i11;
        int zza;
        int i12;
        int i13;
        if (zzdmVar instanceof zzec) {
            zzec zzecVar = (zzec) zzdmVar;
            boolean z10 = zzecVar.zzcf() == zzcg.zzg.zzkm;
            if (zzecVar.getFieldCount() == 0) {
                zzcu = 0;
                i10 = 0;
                i11 = 0;
            } else {
                int zzcp = zzecVar.zzcp();
                int zzcq = zzecVar.zzcq();
                zzcu = zzecVar.zzcu();
                i10 = zzcp;
                i11 = zzcq;
            }
            int[] iArr = new int[zzcu << 2];
            Object[] objArr = new Object[zzcu << 1];
            int[] iArr2 = zzecVar.zzcr() > 0 ? new int[zzecVar.zzcr()] : null;
            int[] iArr3 = zzecVar.zzcs() > 0 ? new int[zzecVar.zzcs()] : null;
            zzed zzco = zzecVar.zzco();
            if (zzco.next()) {
                int zzcx = zzco.zzcx();
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (true) {
                    if (zzcx >= zzecVar.zzcv() || i14 >= ((zzcx - i10) << 2)) {
                        if (zzco.zzda()) {
                            zza = (int) zzfd.zza(zzco.zzdb());
                            i13 = (int) zzfd.zza(zzco.zzdc());
                            i12 = 0;
                        } else {
                            zza = (int) zzfd.zza(zzco.zzdd());
                            if (zzco.zzde()) {
                                i13 = (int) zzfd.zza(zzco.zzdf());
                                i12 = zzco.zzdg();
                            } else {
                                i12 = 0;
                                i13 = 0;
                            }
                        }
                        iArr[i14] = zzco.zzcx();
                        int i17 = i14 + 1;
                        iArr[i17] = (zzco.zzdi() ? 536870912 : 0) | (zzco.zzdh() ? 268435456 : 0) | (zzco.zzcy() << 20) | zza;
                        iArr[i14 + 2] = (i12 << 20) | i13;
                        if (zzco.zzdl() != null) {
                            int i18 = (i14 / 4) << 1;
                            objArr[i18] = zzco.zzdl();
                            if (zzco.zzdj() != null) {
                                objArr[i18 + 1] = zzco.zzdj();
                            } else if (zzco.zzdk() != null) {
                                objArr[i18 + 1] = zzco.zzdk();
                            }
                        } else if (zzco.zzdj() != null) {
                            objArr[((i14 / 4) << 1) + 1] = zzco.zzdj();
                        } else if (zzco.zzdk() != null) {
                            objArr[((i14 / 4) << 1) + 1] = zzco.zzdk();
                        }
                        int zzcy = zzco.zzcy();
                        if (zzcy == zzcb.zziw.ordinal()) {
                            iArr2[i15] = i14;
                            i15++;
                        } else if (zzcy >= 18 && zzcy <= 49) {
                            iArr3[i16] = iArr[i17] & 1048575;
                            i16++;
                        }
                        if (!zzco.next()) {
                            break;
                        }
                        zzcx = zzco.zzcx();
                    } else {
                        for (int i19 = 0; i19 < 4; i19++) {
                            iArr[i14 + i19] = -1;
                        }
                    }
                    i14 += 4;
                }
            }
            return new zzds<>(iArr, objArr, i10, i11, zzecVar.zzcv(), zzecVar.zzch(), z10, false, zzecVar.zzct(), iArr2, iArr3, zzdwVar, zzcyVar, zzexVar, zzbuVar, zzdjVar);
        }
        ((zzes) zzdmVar).zzcf();
        throw new NoSuchMethodError();
    }

    private final <K, V, UT, UB> UB zza(int i10, int i11, Map<K, V> map, zzck<?> zzckVar, UB ub2, zzex<UT, UB> zzexVar) {
        zzdh<?, ?> zzl = this.zzmz.zzl(zzae(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (zzckVar.zzb(((Integer) next.getValue()).intValue()) == null) {
                if (ub2 == null) {
                    ub2 = zzexVar.zzdz();
                }
                zzbg zzk = zzbb.zzk(zzdg.zza(zzl, next.getKey(), next.getValue()));
                try {
                    zzdg.zza(zzk.zzae(), zzl, next.getKey(), next.getValue());
                    zzexVar.zza((zzex<UT, UB>) ub2, i11, zzk.zzad());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    private static void zza(int i10, Object obj, zzfr zzfrVar) {
        if (obj instanceof String) {
            zzfrVar.zza(i10, (String) obj);
        } else {
            zzfrVar.zza(i10, (zzbb) obj);
        }
    }

    private static <UT, UB> void zza(zzex<UT, UB> zzexVar, T t10, zzfr zzfrVar) {
        zzexVar.zza(zzexVar.zzq(t10), zzfrVar);
    }

    private final <K, V> void zza(zzfr zzfrVar, int i10, Object obj, int i11) {
        if (obj != null) {
            zzfrVar.zza(i10, this.zzmz.zzl(zzae(i11)), this.zzmz.zzh(obj));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0986  */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t10, zzfr zzfrVar) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, ?> entry;
        int length;
        int i10;
        double zzn;
        float zzm;
        long zzk;
        long zzk2;
        int zzj;
        long zzk3;
        int zzj2;
        boolean zzl;
        int zzj3;
        int zzj4;
        int zzj5;
        long zzk4;
        int zzj6;
        long zzk5;
        Iterator<Map.Entry<?, Object>> it2;
        Map.Entry<?, ?> entry2;
        int length2;
        double zzn2;
        float zzm2;
        long zzk6;
        long zzk7;
        int zzj7;
        long zzk8;
        int zzj8;
        boolean zzl2;
        int zzj9;
        int zzj10;
        int zzj11;
        long zzk9;
        int zzj12;
        long zzk10;
        if (zzfrVar.zzaj() == zzcg.zzg.zzkp) {
            zza(this.zzmx, t10, zzfrVar);
            if (this.zzmo) {
                zzby<?> zza = this.zzmy.zza(t10);
                if (!zza.isEmpty()) {
                    it2 = zza.descendingIterator();
                    entry2 = (Map.Entry) it2.next();
                    for (length2 = this.zzmi.length - 4; length2 >= 0; length2 -= 4) {
                        int zzag = zzag(length2);
                        int i11 = this.zzmi[length2];
                        while (entry2 != null && this.zzmy.zza(entry2) > i11) {
                            this.zzmy.zza(zzfrVar, entry2);
                            entry2 = it2.hasNext() ? (Map.Entry) it2.next() : null;
                        }
                        switch ((zzag & 267386880) >>> 20) {
                            case 0:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzn2 = zzfd.zzn(t10, zzag & 1048575);
                                    zzfrVar.zza(i11, zzn2);
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzm2 = zzfd.zzm(t10, zzag & 1048575);
                                    zzfrVar.zza(i11, zzm2);
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzk6 = zzfd.zzk(t10, zzag & 1048575);
                                    zzfrVar.zzi(i11, zzk6);
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzk7 = zzfd.zzk(t10, zzag & 1048575);
                                    zzfrVar.zza(i11, zzk7);
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzj7 = zzfd.zzj(t10, zzag & 1048575);
                                    zzfrVar.zzc(i11, zzj7);
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzk8 = zzfd.zzk(t10, zzag & 1048575);
                                    zzfrVar.zzc(i11, zzk8);
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzj8 = zzfd.zzj(t10, zzag & 1048575);
                                    zzfrVar.zzf(i11, zzj8);
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzl2 = zzfd.zzl(t10, zzag & 1048575);
                                    zzfrVar.zzb(i11, zzl2);
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (!zza((zzds<T>) t10, length2)) {
                                    break;
                                }
                                zza(i11, zzfd.zzo(t10, zzag & 1048575), zzfrVar);
                                break;
                            case 9:
                                if (!zza((zzds<T>) t10, length2)) {
                                    break;
                                }
                                zzfrVar.zza(i11, zzfd.zzo(t10, zzag & 1048575), zzad(length2));
                                break;
                            case 10:
                                if (!zza((zzds<T>) t10, length2)) {
                                    break;
                                }
                                zzfrVar.zza(i11, (zzbb) zzfd.zzo(t10, zzag & 1048575));
                                break;
                            case 11:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzj9 = zzfd.zzj(t10, zzag & 1048575);
                                    zzfrVar.zzd(i11, zzj9);
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzj10 = zzfd.zzj(t10, zzag & 1048575);
                                    zzfrVar.zzn(i11, zzj10);
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzj11 = zzfd.zzj(t10, zzag & 1048575);
                                    zzfrVar.zzm(i11, zzj11);
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzk9 = zzfd.zzk(t10, zzag & 1048575);
                                    zzfrVar.zzj(i11, zzk9);
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzj12 = zzfd.zzj(t10, zzag & 1048575);
                                    zzfrVar.zze(i11, zzj12);
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zza((zzds<T>) t10, length2)) {
                                    zzk10 = zzfd.zzk(t10, zzag & 1048575);
                                    zzfrVar.zzb(i11, zzk10);
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (!zza((zzds<T>) t10, length2)) {
                                    break;
                                }
                                zzfrVar.zzb(i11, zzfd.zzo(t10, zzag & 1048575), zzad(length2));
                                break;
                            case 18:
                                zzeh.zza(this.zzmi[length2], (List<Double>) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 19:
                                zzeh.zzb(this.zzmi[length2], (List<Float>) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 20:
                                zzeh.zzc(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 21:
                                zzeh.zzd(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 22:
                                zzeh.zzh(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 23:
                                zzeh.zzf(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 24:
                                zzeh.zzk(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case Place.TYPE_CLOTHING_STORE /* 25 */:
                                zzeh.zzn(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                                zzeh.zza(this.zzmi[length2], (List<String>) zzfd.zzo(t10, zzag & 1048575), zzfrVar);
                                break;
                            case Place.TYPE_COURTHOUSE /* 27 */:
                                zzeh.zza(this.zzmi[length2], (List<?>) zzfd.zzo(t10, zzag & 1048575), zzfrVar, zzad(length2));
                                break;
                            case Place.TYPE_DENTIST /* 28 */:
                                zzeh.zzb(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar);
                                break;
                            case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                                zzeh.zzi(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case Place.TYPE_DOCTOR /* 30 */:
                                zzeh.zzm(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case Place.TYPE_ELECTRICIAN /* 31 */:
                                zzeh.zzl(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 32:
                                zzeh.zzg(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 33:
                                zzeh.zzj(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 34:
                                zzeh.zze(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, false);
                                break;
                            case 35:
                                zzeh.zza(this.zzmi[length2], (List<Double>) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_FIRE_STATION /* 36 */:
                                zzeh.zzb(this.zzmi[length2], (List<Float>) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_FLORIST /* 37 */:
                                zzeh.zzc(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_FOOD /* 38 */:
                                zzeh.zzd(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_FUNERAL_HOME /* 39 */:
                                zzeh.zzh(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_FURNITURE_STORE /* 40 */:
                                zzeh.zzf(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_GAS_STATION /* 41 */:
                                zzeh.zzk(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                                zzeh.zzn(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                                zzeh.zzi(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_GYM /* 44 */:
                                zzeh.zzm(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_HAIR_CARE /* 45 */:
                                zzeh.zzl(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_HARDWARE_STORE /* 46 */:
                                zzeh.zzg(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_HEALTH /* 47 */:
                                zzeh.zzj(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case 48:
                                zzeh.zze(this.zzmi[length2], (List) zzfd.zzo(t10, zzag & 1048575), zzfrVar, true);
                                break;
                            case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                                zzeh.zzb(this.zzmi[length2], (List<?>) zzfd.zzo(t10, zzag & 1048575), zzfrVar, zzad(length2));
                                break;
                            case Place.TYPE_HOSPITAL /* 50 */:
                                zza(zzfrVar, i11, zzfd.zzo(t10, zzag & 1048575), length2);
                                break;
                            case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzn2 = zze(t10, zzag & 1048575);
                                    zzfrVar.zza(i11, zzn2);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_JEWELRY_STORE /* 52 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzm2 = zzf(t10, zzag & 1048575);
                                    zzfrVar.zza(i11, zzm2);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LAUNDRY /* 53 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzk6 = zzh(t10, zzag & 1048575);
                                    zzfrVar.zzi(i11, zzk6);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LAWYER /* 54 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzk7 = zzh(t10, zzag & 1048575);
                                    zzfrVar.zza(i11, zzk7);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LIBRARY /* 55 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzj7 = zzg(t10, zzag & 1048575);
                                    zzfrVar.zzc(i11, zzj7);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LIQUOR_STORE /* 56 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzk8 = zzh(t10, zzag & 1048575);
                                    zzfrVar.zzc(i11, zzk8);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzj8 = zzg(t10, zzag & 1048575);
                                    zzfrVar.zzf(i11, zzj8);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LOCKSMITH /* 58 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzl2 = zzi(t10, zzag & 1048575);
                                    zzfrVar.zzb(i11, zzl2);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LODGING /* 59 */:
                                if (!zza((zzds<T>) t10, i11, length2)) {
                                    break;
                                }
                                zza(i11, zzfd.zzo(t10, zzag & 1048575), zzfrVar);
                                break;
                            case Place.TYPE_MEAL_DELIVERY /* 60 */:
                                if (!zza((zzds<T>) t10, i11, length2)) {
                                    break;
                                }
                                zzfrVar.zza(i11, zzfd.zzo(t10, zzag & 1048575), zzad(length2));
                                break;
                            case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                                if (!zza((zzds<T>) t10, i11, length2)) {
                                    break;
                                }
                                zzfrVar.zza(i11, (zzbb) zzfd.zzo(t10, zzag & 1048575));
                                break;
                            case Place.TYPE_MOSQUE /* 62 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzj9 = zzg(t10, zzag & 1048575);
                                    zzfrVar.zzd(i11, zzj9);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_MOVIE_RENTAL /* 63 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzj10 = zzg(t10, zzag & 1048575);
                                    zzfrVar.zzn(i11, zzj10);
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzj11 = zzg(t10, zzag & 1048575);
                                    zzfrVar.zzm(i11, zzj11);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_MOVING_COMPANY /* 65 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzk9 = zzh(t10, zzag & 1048575);
                                    zzfrVar.zzj(i11, zzk9);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_MUSEUM /* 66 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzj12 = zzg(t10, zzag & 1048575);
                                    zzfrVar.zze(i11, zzj12);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_NIGHT_CLUB /* 67 */:
                                if (zza((zzds<T>) t10, i11, length2)) {
                                    zzk10 = zzh(t10, zzag & 1048575);
                                    zzfrVar.zzb(i11, zzk10);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_PAINTER /* 68 */:
                                if (!zza((zzds<T>) t10, i11, length2)) {
                                    break;
                                }
                                zzfrVar.zzb(i11, zzfd.zzo(t10, zzag & 1048575), zzad(length2));
                                break;
                        }
                    }
                    while (entry2 != null) {
                        this.zzmy.zza(zzfrVar, entry2);
                        entry2 = it2.hasNext() ? (Map.Entry) it2.next() : null;
                    }
                    return;
                }
            }
            it2 = null;
            entry2 = null;
            while (length2 >= 0) {
            }
            while (entry2 != null) {
            }
            return;
        }
        if (!this.zzmq) {
            zzb((zzds<T>) t10, zzfrVar);
            return;
        }
        if (this.zzmo) {
            zzby<?> zza2 = this.zzmy.zza(t10);
            if (!zza2.isEmpty()) {
                it = zza2.iterator();
                entry = (Map.Entry) it.next();
                length = this.zzmi.length;
                for (i10 = 0; i10 < length; i10 += 4) {
                    int zzag2 = zzag(i10);
                    int i12 = this.zzmi[i10];
                    while (entry != null && this.zzmy.zza(entry) <= i12) {
                        this.zzmy.zza(zzfrVar, entry);
                        entry = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    switch ((zzag2 & 267386880) >>> 20) {
                        case 0:
                            if (zza((zzds<T>) t10, i10)) {
                                zzn = zzfd.zzn(t10, zzag2 & 1048575);
                                zzfrVar.zza(i12, zzn);
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if (zza((zzds<T>) t10, i10)) {
                                zzm = zzfd.zzm(t10, zzag2 & 1048575);
                                zzfrVar.zza(i12, zzm);
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if (zza((zzds<T>) t10, i10)) {
                                zzk = zzfd.zzk(t10, zzag2 & 1048575);
                                zzfrVar.zzi(i12, zzk);
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if (zza((zzds<T>) t10, i10)) {
                                zzk2 = zzfd.zzk(t10, zzag2 & 1048575);
                                zzfrVar.zza(i12, zzk2);
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if (zza((zzds<T>) t10, i10)) {
                                zzj = zzfd.zzj(t10, zzag2 & 1048575);
                                zzfrVar.zzc(i12, zzj);
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if (zza((zzds<T>) t10, i10)) {
                                zzk3 = zzfd.zzk(t10, zzag2 & 1048575);
                                zzfrVar.zzc(i12, zzk3);
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if (zza((zzds<T>) t10, i10)) {
                                zzj2 = zzfd.zzj(t10, zzag2 & 1048575);
                                zzfrVar.zzf(i12, zzj2);
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if (zza((zzds<T>) t10, i10)) {
                                zzl = zzfd.zzl(t10, zzag2 & 1048575);
                                zzfrVar.zzb(i12, zzl);
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if (!zza((zzds<T>) t10, i10)) {
                                break;
                            }
                            zza(i12, zzfd.zzo(t10, zzag2 & 1048575), zzfrVar);
                            break;
                        case 9:
                            if (!zza((zzds<T>) t10, i10)) {
                                break;
                            }
                            zzfrVar.zza(i12, zzfd.zzo(t10, zzag2 & 1048575), zzad(i10));
                            break;
                        case 10:
                            if (!zza((zzds<T>) t10, i10)) {
                                break;
                            }
                            zzfrVar.zza(i12, (zzbb) zzfd.zzo(t10, zzag2 & 1048575));
                            break;
                        case 11:
                            if (zza((zzds<T>) t10, i10)) {
                                zzj3 = zzfd.zzj(t10, zzag2 & 1048575);
                                zzfrVar.zzd(i12, zzj3);
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if (zza((zzds<T>) t10, i10)) {
                                zzj4 = zzfd.zzj(t10, zzag2 & 1048575);
                                zzfrVar.zzn(i12, zzj4);
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if (zza((zzds<T>) t10, i10)) {
                                zzj5 = zzfd.zzj(t10, zzag2 & 1048575);
                                zzfrVar.zzm(i12, zzj5);
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if (zza((zzds<T>) t10, i10)) {
                                zzk4 = zzfd.zzk(t10, zzag2 & 1048575);
                                zzfrVar.zzj(i12, zzk4);
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if (zza((zzds<T>) t10, i10)) {
                                zzj6 = zzfd.zzj(t10, zzag2 & 1048575);
                                zzfrVar.zze(i12, zzj6);
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if (zza((zzds<T>) t10, i10)) {
                                zzk5 = zzfd.zzk(t10, zzag2 & 1048575);
                                zzfrVar.zzb(i12, zzk5);
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if (!zza((zzds<T>) t10, i10)) {
                                break;
                            }
                            zzfrVar.zzb(i12, zzfd.zzo(t10, zzag2 & 1048575), zzad(i10));
                            break;
                        case 18:
                            zzeh.zza(this.zzmi[i10], (List<Double>) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 19:
                            zzeh.zzb(this.zzmi[i10], (List<Float>) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 20:
                            zzeh.zzc(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 21:
                            zzeh.zzd(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 22:
                            zzeh.zzh(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 23:
                            zzeh.zzf(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 24:
                            zzeh.zzk(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case Place.TYPE_CLOTHING_STORE /* 25 */:
                            zzeh.zzn(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                            zzeh.zza(this.zzmi[i10], (List<String>) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar);
                            break;
                        case Place.TYPE_COURTHOUSE /* 27 */:
                            zzeh.zza(this.zzmi[i10], (List<?>) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, zzad(i10));
                            break;
                        case Place.TYPE_DENTIST /* 28 */:
                            zzeh.zzb(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar);
                            break;
                        case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                            zzeh.zzi(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case Place.TYPE_DOCTOR /* 30 */:
                            zzeh.zzm(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case Place.TYPE_ELECTRICIAN /* 31 */:
                            zzeh.zzl(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 32:
                            zzeh.zzg(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 33:
                            zzeh.zzj(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 34:
                            zzeh.zze(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, false);
                            break;
                        case 35:
                            zzeh.zza(this.zzmi[i10], (List<Double>) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_FIRE_STATION /* 36 */:
                            zzeh.zzb(this.zzmi[i10], (List<Float>) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_FLORIST /* 37 */:
                            zzeh.zzc(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_FOOD /* 38 */:
                            zzeh.zzd(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_FUNERAL_HOME /* 39 */:
                            zzeh.zzh(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_FURNITURE_STORE /* 40 */:
                            zzeh.zzf(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_GAS_STATION /* 41 */:
                            zzeh.zzk(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                            zzeh.zzn(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                            zzeh.zzi(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_GYM /* 44 */:
                            zzeh.zzm(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_HAIR_CARE /* 45 */:
                            zzeh.zzl(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_HARDWARE_STORE /* 46 */:
                            zzeh.zzg(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_HEALTH /* 47 */:
                            zzeh.zzj(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case 48:
                            zzeh.zze(this.zzmi[i10], (List) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, true);
                            break;
                        case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                            zzeh.zzb(this.zzmi[i10], (List<?>) zzfd.zzo(t10, zzag2 & 1048575), zzfrVar, zzad(i10));
                            break;
                        case Place.TYPE_HOSPITAL /* 50 */:
                            zza(zzfrVar, i12, zzfd.zzo(t10, zzag2 & 1048575), i10);
                            break;
                        case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzn = zze(t10, zzag2 & 1048575);
                                zzfrVar.zza(i12, zzn);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_JEWELRY_STORE /* 52 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzm = zzf(t10, zzag2 & 1048575);
                                zzfrVar.zza(i12, zzm);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LAUNDRY /* 53 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzk = zzh(t10, zzag2 & 1048575);
                                zzfrVar.zzi(i12, zzk);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LAWYER /* 54 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzk2 = zzh(t10, zzag2 & 1048575);
                                zzfrVar.zza(i12, zzk2);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LIBRARY /* 55 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzj = zzg(t10, zzag2 & 1048575);
                                zzfrVar.zzc(i12, zzj);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LIQUOR_STORE /* 56 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzk3 = zzh(t10, zzag2 & 1048575);
                                zzfrVar.zzc(i12, zzk3);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzj2 = zzg(t10, zzag2 & 1048575);
                                zzfrVar.zzf(i12, zzj2);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LOCKSMITH /* 58 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzl = zzi(t10, zzag2 & 1048575);
                                zzfrVar.zzb(i12, zzl);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LODGING /* 59 */:
                            if (!zza((zzds<T>) t10, i12, i10)) {
                                break;
                            }
                            zza(i12, zzfd.zzo(t10, zzag2 & 1048575), zzfrVar);
                            break;
                        case Place.TYPE_MEAL_DELIVERY /* 60 */:
                            if (!zza((zzds<T>) t10, i12, i10)) {
                                break;
                            }
                            zzfrVar.zza(i12, zzfd.zzo(t10, zzag2 & 1048575), zzad(i10));
                            break;
                        case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                            if (!zza((zzds<T>) t10, i12, i10)) {
                                break;
                            }
                            zzfrVar.zza(i12, (zzbb) zzfd.zzo(t10, zzag2 & 1048575));
                            break;
                        case Place.TYPE_MOSQUE /* 62 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzj3 = zzg(t10, zzag2 & 1048575);
                                zzfrVar.zzd(i12, zzj3);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_MOVIE_RENTAL /* 63 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzj4 = zzg(t10, zzag2 & 1048575);
                                zzfrVar.zzn(i12, zzj4);
                                break;
                            } else {
                                break;
                            }
                        case 64:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzj5 = zzg(t10, zzag2 & 1048575);
                                zzfrVar.zzm(i12, zzj5);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_MOVING_COMPANY /* 65 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzk4 = zzh(t10, zzag2 & 1048575);
                                zzfrVar.zzj(i12, zzk4);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_MUSEUM /* 66 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzj6 = zzg(t10, zzag2 & 1048575);
                                zzfrVar.zze(i12, zzj6);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_NIGHT_CLUB /* 67 */:
                            if (zza((zzds<T>) t10, i12, i10)) {
                                zzk5 = zzh(t10, zzag2 & 1048575);
                                zzfrVar.zzb(i12, zzk5);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_PAINTER /* 68 */:
                            if (!zza((zzds<T>) t10, i12, i10)) {
                                break;
                            }
                            zzfrVar.zzb(i12, zzfd.zzo(t10, zzag2 & 1048575), zzad(i10));
                            break;
                    }
                }
                while (entry != null) {
                    this.zzmy.zza(zzfrVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                zza(this.zzmx, t10, zzfrVar);
            }
        }
        it = null;
        entry = null;
        length = this.zzmi.length;
        while (i10 < length) {
        }
        while (entry != null) {
        }
        zza(this.zzmx, t10, zzfrVar);
    }

    private final void zza(T t10, T t11, int i10) {
        long zzag = zzag(i10) & 1048575;
        if (zza((zzds<T>) t11, i10)) {
            Object zzo = zzfd.zzo(t10, zzag);
            Object zzo2 = zzfd.zzo(t11, zzag);
            if (zzo != null && zzo2 != null) {
                zzfd.zza(t10, zzag, zzci.zza(zzo, zzo2));
                zzb((zzds<T>) t10, i10);
            } else if (zzo2 != null) {
                zzfd.zza(t10, zzag, zzo2);
                zzb((zzds<T>) t10, i10);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0163, code lost:
    
        if (r0 == r15) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0165, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0196, code lost:
    
        if (r0 == r15) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01af, code lost:
    
        if (r0 == r15) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25, types: [int] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t10, byte[] bArr, int i10, int i11, zzay zzayVar) {
        byte b10;
        int i12;
        Unsafe unsafe;
        int i13;
        int zzb;
        long j10;
        Object zza;
        int i14;
        zzds<T> zzdsVar = this;
        T t11 = t10;
        byte[] bArr2 = bArr;
        int i15 = i11;
        zzay zzayVar2 = zzayVar;
        if (!zzdsVar.zzmq) {
            zza((zzds<T>) t10, bArr, i10, i11, 0, zzayVar);
            return;
        }
        Unsafe unsafe2 = zzmh;
        int i16 = i10;
        while (i16 < i15) {
            int i17 = i16 + 1;
            byte b11 = bArr2[i16];
            if (b11 < 0) {
                i12 = zzax.zza(b11, bArr2, i17, zzayVar2);
                b10 = zzayVar2.zzfd;
            } else {
                b10 = b11;
                i12 = i17;
            }
            int i18 = b10 >>> 3;
            int i19 = b10 & 7;
            int zzai = zzdsVar.zzai(i18);
            if (zzai >= 0) {
                int i20 = zzdsVar.zzmi[zzai + 1];
                int i21 = (267386880 & i20) >>> 20;
                long j11 = 1048575 & i20;
                if (i21 <= 17) {
                    switch (i21) {
                        case 0:
                            if (i19 != 1) {
                                break;
                            } else {
                                zzfd.zza(t11, j11, zzax.zze(bArr2, i12));
                                i16 = i12 + 8;
                                break;
                            }
                        case 1:
                            if (i19 != 5) {
                                break;
                            } else {
                                zzfd.zza((Object) t11, j11, zzax.zzf(bArr2, i12));
                                i16 = i12 + 4;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i19 != 0) {
                                break;
                            } else {
                                zzb = zzax.zzb(bArr2, i12, zzayVar2);
                                j10 = zzayVar2.zzfe;
                                unsafe2.putLong(t10, j11, j10);
                                i16 = zzb;
                                break;
                            }
                        case 4:
                        case 11:
                            if (i19 != 0) {
                                break;
                            } else {
                                i16 = zzax.zza(bArr2, i12, zzayVar2);
                                i14 = zzayVar2.zzfd;
                                unsafe2.putInt(t11, j11, i14);
                                break;
                            }
                        case 5:
                        case 14:
                            if (i19 != 1) {
                                break;
                            } else {
                                unsafe2.putLong(t10, j11, zzax.zzd(bArr2, i12));
                                i16 = i12 + 8;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i19 != 5) {
                                break;
                            } else {
                                unsafe2.putInt(t11, j11, zzax.zzc(bArr2, i12));
                                i16 = i12 + 4;
                                break;
                            }
                        case 7:
                            if (i19 != 0) {
                                break;
                            } else {
                                i16 = zzax.zzb(bArr2, i12, zzayVar2);
                                zzfd.zza(t11, j11, zzayVar2.zzfe != 0);
                                break;
                            }
                        case 8:
                            if (i19 != 2) {
                                break;
                            } else {
                                i16 = (536870912 & i20) == 0 ? zzax.zzc(bArr2, i12, zzayVar2) : zzax.zzd(bArr2, i12, zzayVar2);
                                zza = zzayVar2.zzff;
                                unsafe2.putObject(t11, j11, zza);
                                break;
                            }
                        case 9:
                            if (i19 != 2) {
                                break;
                            } else {
                                i16 = zza(zzdsVar.zzad(zzai), bArr2, i12, i15, zzayVar2);
                                Object object = unsafe2.getObject(t11, j11);
                                if (object != null) {
                                    zza = zzci.zza(object, zzayVar2.zzff);
                                    unsafe2.putObject(t11, j11, zza);
                                    break;
                                }
                                zza = zzayVar2.zzff;
                                unsafe2.putObject(t11, j11, zza);
                            }
                        case 10:
                            if (i19 != 2) {
                                break;
                            } else {
                                i16 = zzax.zze(bArr2, i12, zzayVar2);
                                zza = zzayVar2.zzff;
                                unsafe2.putObject(t11, j11, zza);
                                break;
                            }
                        case 12:
                            if (i19 != 0) {
                                break;
                            } else {
                                i16 = zzax.zza(bArr2, i12, zzayVar2);
                                i14 = zzayVar2.zzfd;
                                unsafe2.putInt(t11, j11, i14);
                                break;
                            }
                        case 15:
                            if (i19 != 0) {
                                break;
                            } else {
                                i16 = zzax.zza(bArr2, i12, zzayVar2);
                                i14 = zzbk.zzm(zzayVar2.zzfd);
                                unsafe2.putInt(t11, j11, i14);
                                break;
                            }
                        case 16:
                            if (i19 != 0) {
                                break;
                            } else {
                                zzb = zzax.zzb(bArr2, i12, zzayVar2);
                                j10 = zzbk.zza(zzayVar2.zzfe);
                                unsafe2.putLong(t10, j11, j10);
                                i16 = zzb;
                                break;
                            }
                    }
                } else if (i21 != 27) {
                    if (i21 <= 49) {
                        unsafe = unsafe2;
                        int i22 = i12;
                        i16 = zza((zzds<T>) t10, bArr, i12, i11, b10, i18, i19, zzai, i20, i21, j11, zzayVar);
                    } else {
                        unsafe = unsafe2;
                        i13 = i12;
                        if (i21 != 50) {
                            i16 = zza((zzds<T>) t10, bArr, i13, i11, b10, i18, i19, i20, i21, j11, zzai, zzayVar);
                        } else if (i19 == 2) {
                            i16 = zza(t10, bArr, i13, i11, zzai, i18, j11, zzayVar);
                        }
                    }
                    zzdsVar = this;
                    t11 = t10;
                    bArr2 = bArr;
                    i15 = i11;
                    zzayVar2 = zzayVar;
                    unsafe2 = unsafe;
                } else if (i19 == 2) {
                    zzcn zzcnVar = (zzcn) unsafe2.getObject(t11, j11);
                    if (!zzcnVar.zzu()) {
                        int size = zzcnVar.size();
                        zzcnVar = zzcnVar.zzi(size == 0 ? 10 : size << 1);
                        unsafe2.putObject(t11, j11, zzcnVar);
                    }
                    i16 = zza((zzef<?>) zzdsVar.zzad(zzai), b10, bArr, i12, i11, (zzcn<?>) zzcnVar, zzayVar);
                }
                int i23 = i13;
                i16 = zza(b10, bArr, i23, i11, t10, zzayVar);
                zzdsVar = this;
                t11 = t10;
                bArr2 = bArr;
                i15 = i11;
                zzayVar2 = zzayVar;
                unsafe2 = unsafe;
            }
            unsafe = unsafe2;
            i13 = i12;
            int i232 = i13;
            i16 = zza(b10, bArr, i232, i11, t10, zzayVar);
            zzdsVar = this;
            t11 = t10;
            bArr2 = bArr;
            i15 = i11;
            zzayVar2 = zzayVar;
            unsafe2 = unsafe;
        }
        if (i16 != i15) {
            throw zzco.zzbo();
        }
    }

    private final boolean zza(T t10, int i10) {
        if (!this.zzmq) {
            int zzah = zzah(i10);
            return (zzfd.zzj(t10, (long) (zzah & 1048575)) & (1 << (zzah >>> 20))) != 0;
        }
        int zzag = zzag(i10);
        long j10 = zzag & 1048575;
        switch ((zzag & 267386880) >>> 20) {
            case 0:
                return zzfd.zzn(t10, j10) != 0.0d;
            case 1:
                return zzfd.zzm(t10, j10) != 0.0f;
            case 2:
                return zzfd.zzk(t10, j10) != 0;
            case 3:
                return zzfd.zzk(t10, j10) != 0;
            case 4:
                return zzfd.zzj(t10, j10) != 0;
            case 5:
                return zzfd.zzk(t10, j10) != 0;
            case 6:
                return zzfd.zzj(t10, j10) != 0;
            case 7:
                return zzfd.zzl(t10, j10);
            case 8:
                Object zzo = zzfd.zzo(t10, j10);
                if (zzo instanceof String) {
                    return !((String) zzo).isEmpty();
                }
                if (zzo instanceof zzbb) {
                    return !zzbb.zzfi.equals(zzo);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzfd.zzo(t10, j10) != null;
            case 10:
                return !zzbb.zzfi.equals(zzfd.zzo(t10, j10));
            case 11:
                return zzfd.zzj(t10, j10) != 0;
            case 12:
                return zzfd.zzj(t10, j10) != 0;
            case 13:
                return zzfd.zzj(t10, j10) != 0;
            case 14:
                return zzfd.zzk(t10, j10) != 0;
            case 15:
                return zzfd.zzj(t10, j10) != 0;
            case 16:
                return zzfd.zzk(t10, j10) != 0;
            case 17:
                return zzfd.zzo(t10, j10) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t10, int i10, int i11) {
        return zzfd.zzj(t10, (long) (zzah(i11) & 1048575)) == i10;
    }

    private final boolean zza(T t10, int i10, int i11, int i12) {
        return this.zzmq ? zza((zzds<T>) t10, i10) : (i11 & i12) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i10, zzef zzefVar) {
        return zzefVar.zzo(zzfd.zzo(obj, i10 & 1048575));
    }
}
