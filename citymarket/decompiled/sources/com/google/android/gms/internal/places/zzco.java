package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzbc;
import com.google.android.gms.location.places.Place;
import com.medallia.digital.mobilesdk.j3;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzco<T> implements zzda<T> {
    private static final int[] zzkq = new int[0];
    private static final Unsafe zzkr = zzdy.zzdn();
    private final int[] zzks;
    private final Object[] zzkt;
    private final int zzku;
    private final int zzkv;
    private final zzck zzkw;
    private final boolean zzkx;
    private final boolean zzky;
    private final boolean zzkz;
    private final boolean zzla;
    private final int[] zzlb;
    private final int zzlc;
    private final int zzld;
    private final zzcs zzle;
    private final zzbu zzlf;
    private final zzds<?, ?> zzlg;
    private final zzar<?> zzlh;
    private final zzcd zzli;

    private zzco(int[] iArr, Object[] objArr, int i10, int i11, zzck zzckVar, boolean z10, boolean z11, int[] iArr2, int i12, int i13, zzcs zzcsVar, zzbu zzbuVar, zzds<?, ?> zzdsVar, zzar<?> zzarVar, zzcd zzcdVar) {
        this.zzks = iArr;
        this.zzkt = objArr;
        this.zzku = i10;
        this.zzkv = i11;
        this.zzky = zzckVar instanceof zzbc;
        this.zzkz = z10;
        this.zzkx = zzarVar != null && zzarVar.zzf(zzckVar);
        this.zzla = false;
        this.zzlb = iArr2;
        this.zzlc = i12;
        this.zzld = i13;
        this.zzle = zzcsVar;
        this.zzlf = zzbuVar;
        this.zzlg = zzdsVar;
        this.zzlh = zzarVar;
        this.zzkw = zzckVar;
        this.zzli = zzcdVar;
    }

    private final zzda zzaf(int i10) {
        int i11 = (i10 / 3) << 1;
        zzda zzdaVar = (zzda) this.zzkt[i11];
        if (zzdaVar != null) {
            return zzdaVar;
        }
        zzda<T> zzf = zzcv.zzcq().zzf((Class) this.zzkt[i11 + 1]);
        this.zzkt[i11] = zzf;
        return zzf;
    }

    private final Object zzag(int i10) {
        return this.zzkt[(i10 / 3) << 1];
    }

    private final zzbf zzah(int i10) {
        return (zzbf) this.zzkt[((i10 / 3) << 1) + 1];
    }

    private final int zzai(int i10) {
        return this.zzks[i10 + 1];
    }

    private final int zzaj(int i10) {
        return this.zzks[i10 + 2];
    }

    private final int zzak(int i10) {
        if (i10 < this.zzku || i10 > this.zzkv) {
            return -1;
        }
        return zzr(i10, 0);
    }

    private static <UT, UB> int zzb(zzds<UT, UB> zzdsVar, T t10) {
        return zzdsVar.zzn(zzdsVar.zzr(t10));
    }

    private final void zzc(T t10, int i10) {
        if (this.zzkz) {
            return;
        }
        int zzaj = zzaj(i10);
        long j10 = zzaj & 1048575;
        zzdy.zzb((Object) t10, j10, zzdy.zzk(t10, j10) | (1 << (zzaj >>> 20)));
    }

    private static List<?> zze(Object obj, long j10) {
        return (List) zzdy.zzp(obj, j10);
    }

    private static <T> double zzf(T t10, long j10) {
        return ((Double) zzdy.zzp(t10, j10)).doubleValue();
    }

    private static <T> float zzg(T t10, long j10) {
        return ((Float) zzdy.zzp(t10, j10)).floatValue();
    }

    private static <T> int zzh(T t10, long j10) {
        return ((Integer) zzdy.zzp(t10, j10)).intValue();
    }

    private static <T> long zzi(T t10, long j10) {
        return ((Long) zzdy.zzp(t10, j10)).longValue();
    }

    private static <T> boolean zzj(T t10, long j10) {
        return ((Boolean) zzdy.zzp(t10, j10)).booleanValue();
    }

    private static zzdr zzo(Object obj) {
        zzbc zzbcVar = (zzbc) obj;
        zzdr zzdrVar = zzbcVar.zzih;
        if (zzdrVar != zzdr.zzdh()) {
            return zzdrVar;
        }
        zzdr zzdi = zzdr.zzdi();
        zzbcVar.zzih = zzdi;
        return zzdi;
    }

    private final int zzq(int i10, int i11) {
        if (i10 < this.zzku || i10 > this.zzkv) {
            return -1;
        }
        return zzr(i10, i11);
    }

    private final int zzr(int i10, int i11) {
        int length = (this.zzks.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.zzks[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final boolean equals(T t10, T t11) {
        int length = this.zzks.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzai = zzai(i10);
            long j10 = zzai & 1048575;
            switch ((zzai & 267386880) >>> 20) {
                case 0:
                    if (zzd(t10, t11, i10) && Double.doubleToLongBits(zzdy.zzo(t10, j10)) == Double.doubleToLongBits(zzdy.zzo(t11, j10))) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzd(t10, t11, i10) && Float.floatToIntBits(zzdy.zzn(t10, j10)) == Float.floatToIntBits(zzdy.zzn(t11, j10))) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzd(t10, t11, i10) && zzdy.zzl(t10, j10) == zzdy.zzl(t11, j10)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzd(t10, t11, i10) && zzdy.zzl(t10, j10) == zzdy.zzl(t11, j10)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzd(t10, t11, i10) && zzdy.zzk(t10, j10) == zzdy.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzd(t10, t11, i10) && zzdy.zzl(t10, j10) == zzdy.zzl(t11, j10)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzd(t10, t11, i10) && zzdy.zzk(t10, j10) == zzdy.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzd(t10, t11, i10) && zzdy.zzm(t10, j10) == zzdy.zzm(t11, j10)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzd(t10, t11, i10) && zzdc.zze(zzdy.zzp(t10, j10), zzdy.zzp(t11, j10))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzd(t10, t11, i10) && zzdc.zze(zzdy.zzp(t10, j10), zzdy.zzp(t11, j10))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzd(t10, t11, i10) && zzdc.zze(zzdy.zzp(t10, j10), zzdy.zzp(t11, j10))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzd(t10, t11, i10) && zzdy.zzk(t10, j10) == zzdy.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzd(t10, t11, i10) && zzdy.zzk(t10, j10) == zzdy.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzd(t10, t11, i10) && zzdy.zzk(t10, j10) == zzdy.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzd(t10, t11, i10) && zzdy.zzl(t10, j10) == zzdy.zzl(t11, j10)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzd(t10, t11, i10) && zzdy.zzk(t10, j10) == zzdy.zzk(t11, j10)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzd(t10, t11, i10) && zzdy.zzl(t10, j10) == zzdy.zzl(t11, j10)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzd(t10, t11, i10) && zzdc.zze(zzdy.zzp(t10, j10), zzdy.zzp(t11, j10))) {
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
                    if (!zzdc.zze(zzdy.zzp(t10, j10), zzdy.zzp(t11, j10))) {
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
                    long zzaj = zzaj(i10) & 1048575;
                    if (zzdy.zzk(t10, zzaj) == zzdy.zzk(t11, zzaj) && zzdc.zze(zzdy.zzp(t10, j10), zzdy.zzp(t11, j10))) {
                        break;
                    }
                    return false;
            }
        }
        if (!this.zzlg.zzr(t10).equals(this.zzlg.zzr(t11))) {
            return false;
        }
        if (this.zzkx) {
            return this.zzlh.zzb(t10).equals(this.zzlh.zzb(t11));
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
    @Override // com.google.android.gms.internal.places.zzda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int hashCode(T t10) {
        int i10;
        double zzo;
        float zzn;
        boolean zzm;
        Object zzp;
        int zzk;
        long zzl;
        Object zzp2;
        int length = this.zzks.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int zzai = zzai(i12);
            int i13 = this.zzks[i12];
            long j10 = 1048575 & zzai;
            int i14 = 37;
            switch ((zzai & 267386880) >>> 20) {
                case 0:
                    i10 = i11 * 53;
                    zzo = zzdy.zzo(t10, j10);
                    zzl = Double.doubleToLongBits(zzo);
                    zzk = zzbd.zzl(zzl);
                    i11 = i10 + zzk;
                    break;
                case 1:
                    i10 = i11 * 53;
                    zzn = zzdy.zzn(t10, j10);
                    zzk = Float.floatToIntBits(zzn);
                    i11 = i10 + zzk;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i11 * 53;
                    zzl = zzdy.zzl(t10, j10);
                    zzk = zzbd.zzl(zzl);
                    i11 = i10 + zzk;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i10 = i11 * 53;
                    zzk = zzdy.zzk(t10, j10);
                    i11 = i10 + zzk;
                    break;
                case 7:
                    i10 = i11 * 53;
                    zzm = zzdy.zzm(t10, j10);
                    zzk = zzbd.zze(zzm);
                    i11 = i10 + zzk;
                    break;
                case 8:
                    i10 = i11 * 53;
                    zzk = ((String) zzdy.zzp(t10, j10)).hashCode();
                    i11 = i10 + zzk;
                    break;
                case 9:
                    zzp = zzdy.zzp(t10, j10);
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
                    zzp2 = zzdy.zzp(t10, j10);
                    zzk = zzp2.hashCode();
                    i11 = i10 + zzk;
                    break;
                case 17:
                    zzp = zzdy.zzp(t10, j10);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzb((zzco<T>) t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzo = zzf(t10, j10);
                        zzl = Double.doubleToLongBits(zzo);
                        zzk = zzbd.zzl(zzl);
                        i11 = i10 + zzk;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzb((zzco<T>) t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzn = zzg(t10, j10);
                        zzk = Float.floatToIntBits(zzn);
                        i11 = i10 + zzk;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzl = zzi(t10, j10);
                    zzk = zzbd.zzl(zzl);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzl = zzi(t10, j10);
                    zzk = zzbd.zzl(zzl);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzl = zzi(t10, j10);
                    zzk = zzbd.zzl(zzl);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzb((zzco<T>) t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzm = zzj(t10, j10);
                        zzk = zzbd.zze(zzm);
                        i11 = i10 + zzk;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LODGING /* 59 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = ((String) zzdy.zzp(t10, j10)).hashCode();
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    zzp2 = zzdy.zzp(t10, j10);
                    i10 = i11 * 53;
                    zzk = zzp2.hashCode();
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzp2 = zzdy.zzp(t10, j10);
                    zzk = zzp2.hashCode();
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    i11 = i10 + zzk;
                    break;
                case 64:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzl = zzi(t10, j10);
                    zzk = zzbd.zzl(zzl);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzk = zzh(t10, j10);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzl = zzi(t10, j10);
                    zzk = zzbd.zzl(zzl);
                    i11 = i10 + zzk;
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzb((zzco<T>) t10, i13, i12)) {
                        break;
                    }
                    zzp2 = zzdy.zzp(t10, j10);
                    i10 = i11 * 53;
                    zzk = zzp2.hashCode();
                    i11 = i10 + zzk;
                    break;
            }
        }
        int hashCode = (i11 * 53) + this.zzlg.zzr(t10).hashCode();
        return this.zzkx ? (hashCode * 53) + this.zzlh.zzb(t10).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final T newInstance() {
        return (T) this.zzle.newInstance(this.zzkw);
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final void zzd(T t10) {
        int i10;
        int i11 = this.zzlc;
        while (true) {
            i10 = this.zzld;
            if (i11 >= i10) {
                break;
            }
            long zzai = zzai(this.zzlb[i11]) & 1048575;
            Object zzp = zzdy.zzp(t10, zzai);
            if (zzp != null) {
                zzdy.zzb(t10, zzai, this.zzli.zzj(zzp));
            }
            i11++;
        }
        int length = this.zzlb.length;
        while (i10 < length) {
            this.zzlf.zzb(t10, this.zzlb[i10]);
            i10++;
        }
        this.zzlg.zzd(t10);
        if (this.zzkx) {
            this.zzlh.zzd(t10);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0185, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0187, code lost:
    
        r2.putInt(r20, r14, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x018b, code lost:
    
        r3 = (com.google.android.gms.internal.places.zzaj.zzr(r3) + com.google.android.gms.internal.places.zzaj.zzt(r4)) + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01a5, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01b6, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01c7, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01d8, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01e9, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01fa, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x020b, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x021d, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x022f, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0241, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0253, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0265, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0277, code lost:
    
        if (r19.zzla != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0365, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.places.zzw) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x041f, code lost:
    
        if (zzb((com.google.android.gms.internal.places.zzco<T>) r20, r15, r4) != false) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0421, code lost:
    
        r6 = com.google.android.gms.internal.places.zzaj.zzd(r15, (com.google.android.gms.internal.places.zzck) r2.getObject(r20, r9), zzaf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x045b, code lost:
    
        if (zzb((com.google.android.gms.internal.places.zzco<T>) r20, r15, r4) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x045d, code lost:
    
        r6 = com.google.android.gms.internal.places.zzaj.zzi(r15, 0L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0468, code lost:
    
        if (zzb((com.google.android.gms.internal.places.zzco<T>) r20, r15, r4) != false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x046a, code lost:
    
        r8 = com.google.android.gms.internal.places.zzaj.zzl(r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0493, code lost:
    
        if (zzb((com.google.android.gms.internal.places.zzco<T>) r20, r15, r4) != false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0495, code lost:
    
        r6 = r2.getObject(r20, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0499, code lost:
    
        r6 = com.google.android.gms.internal.places.zzaj.zzd(r15, (com.google.android.gms.internal.places.zzw) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x04a4, code lost:
    
        if (zzb((com.google.android.gms.internal.places.zzco<T>) r20, r15, r4) != false) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x04a6, code lost:
    
        r6 = com.google.android.gms.internal.places.zzdc.zzd(r15, r2.getObject(r20, r9), zzaf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x04c0, code lost:
    
        if ((r6 instanceof com.google.android.gms.internal.places.zzw) != false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x04c3, code lost:
    
        r6 = com.google.android.gms.internal.places.zzaj.zzc(r15, (java.lang.String) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x056a, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x056c, code lost:
    
        r2.putInt(r20, r8, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0570, code lost:
    
        r8 = (com.google.android.gms.internal.places.zzaj.zzr(r15) + com.google.android.gms.internal.places.zzaj.zzt(r6)) + r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x058a, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x059b, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x05ac, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x05bd, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x05ce, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x05df, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x05f0, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0602, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0614, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0626, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0638, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x064a, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x065c, code lost:
    
        if (r19.zzla != false) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x0716, code lost:
    
        if ((r12 & r18) != 0) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0730, code lost:
    
        if ((r12 & r18) != 0) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0736, code lost:
    
        if ((r12 & r18) != 0) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0750, code lost:
    
        if ((r12 & r18) != 0) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0756, code lost:
    
        if ((r12 & r18) != 0) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0764, code lost:
    
        if ((r6 instanceof com.google.android.gms.internal.places.zzw) != false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.places.zzw) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e3, code lost:
    
        r3 = com.google.android.gms.internal.places.zzaj.zzc(r3, (java.lang.String) r4);
     */
    @Override // com.google.android.gms.internal.places.zzda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzn(T t10) {
        int i10;
        int i11;
        long j10;
        int zze;
        Object object;
        int i12;
        int i13;
        int i14;
        long j11;
        int zzx;
        int zzp;
        int zzm;
        int zzr;
        long zzl;
        long zzl2;
        int zzk;
        Object zzp2;
        int zzk2;
        int zzk3;
        int zzk4;
        long zzl3;
        int zzp3;
        int zzm2;
        int i15 = 267386880;
        int i16 = 1;
        if (this.zzkz) {
            Unsafe unsafe = zzkr;
            int i17 = 0;
            int i18 = 0;
            while (i17 < this.zzks.length) {
                int zzai = zzai(i17);
                int i19 = (zzai & i15) >>> 20;
                int i20 = this.zzks[i17];
                long j12 = zzai & 1048575;
                int i21 = (i19 < zzaw.zzgw.id() || i19 > zzaw.zzhj.id()) ? 0 : this.zzks[i17 + 2] & 1048575;
                switch (i19) {
                    case 0:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzc(i20, 0.0d);
                        i18 += zzp3;
                        break;
                    case 1:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzc(i20, 0.0f);
                        i18 += zzp3;
                        break;
                    case 2:
                        if (zzb((zzco<T>) t10, i17)) {
                            zzl = zzdy.zzl(t10, j12);
                            zzp3 = zzaj.zze(i20, zzl);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzb((zzco<T>) t10, i17)) {
                            zzl2 = zzdy.zzl(t10, j12);
                            zzp3 = zzaj.zzf(i20, zzl2);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzb((zzco<T>) t10, i17)) {
                            zzk = zzdy.zzk(t10, j12);
                            zzp3 = zzaj.zzh(i20, zzk);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzh(i20, 0L);
                        i18 += zzp3;
                        break;
                    case 6:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzk(i20, 0);
                        i18 += zzp3;
                        break;
                    case 7:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzd(i20, true);
                        i18 += zzp3;
                        break;
                    case 8:
                        if (zzb((zzco<T>) t10, i17)) {
                            zzp2 = zzdy.zzp(t10, j12);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp3 = zzdc.zzd(i20, zzdy.zzp(t10, j12), zzaf(i17));
                        i18 += zzp3;
                        break;
                    case 10:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp2 = zzdy.zzp(t10, j12);
                        zzp3 = zzaj.zzd(i20, (zzw) zzp2);
                        i18 += zzp3;
                        break;
                    case 11:
                        if (zzb((zzco<T>) t10, i17)) {
                            zzk2 = zzdy.zzk(t10, j12);
                            zzp3 = zzaj.zzi(i20, zzk2);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzb((zzco<T>) t10, i17)) {
                            zzk3 = zzdy.zzk(t10, j12);
                            zzp3 = zzaj.zzm(i20, zzk3);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzl(i20, 0);
                        i18 += zzp3;
                        break;
                    case 14:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzi(i20, 0L);
                        i18 += zzp3;
                        break;
                    case 15:
                        if (zzb((zzco<T>) t10, i17)) {
                            zzk4 = zzdy.zzk(t10, j12);
                            zzp3 = zzaj.zzj(i20, zzk4);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzb((zzco<T>) t10, i17)) {
                            zzl3 = zzdy.zzl(t10, j12);
                            zzp3 = zzaj.zzg(i20, zzl3);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (!zzb((zzco<T>) t10, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzd(i20, (zzck) zzdy.zzp(t10, j12), zzaf(i17));
                        i18 += zzp3;
                        break;
                    case 18:
                    case 23:
                    case 32:
                        zzp3 = zzdc.zzx(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case 19:
                    case 24:
                    case Place.TYPE_ELECTRICIAN /* 31 */:
                        zzp3 = zzdc.zzw(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case 20:
                        zzp3 = zzdc.zzp(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case 21:
                        zzp3 = zzdc.zzq(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case 22:
                        zzp3 = zzdc.zzt(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_CLOTHING_STORE /* 25 */:
                        zzp3 = zzdc.zzy(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                        zzp3 = zzdc.zzd(i20, zze(t10, j12));
                        i18 += zzp3;
                        break;
                    case Place.TYPE_COURTHOUSE /* 27 */:
                        zzp3 = zzdc.zzd(i20, zze(t10, j12), zzaf(i17));
                        i18 += zzp3;
                        break;
                    case Place.TYPE_DENTIST /* 28 */:
                        zzp3 = zzdc.zze(i20, (List<zzw>) zze(t10, j12));
                        i18 += zzp3;
                        break;
                    case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                        zzp3 = zzdc.zzu(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_DOCTOR /* 30 */:
                        zzp3 = zzdc.zzs(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case 33:
                        zzp3 = zzdc.zzv(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case 34:
                        zzp3 = zzdc.zzr(i20, zze(t10, j12), false);
                        i18 += zzp3;
                        break;
                    case 35:
                        zzm2 = zzdc.zzm((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_FIRE_STATION /* 36 */:
                        zzm2 = zzdc.zzl((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_FLORIST /* 37 */:
                        zzm2 = zzdc.zze((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_FOOD /* 38 */:
                        zzm2 = zzdc.zzf((List<Long>) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_FUNERAL_HOME /* 39 */:
                        zzm2 = zzdc.zzi((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_FURNITURE_STORE /* 40 */:
                        zzm2 = zzdc.zzm((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_GAS_STATION /* 41 */:
                        zzm2 = zzdc.zzl((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                        zzm2 = zzdc.zzn((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                        zzm2 = zzdc.zzj((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_GYM /* 44 */:
                        zzm2 = zzdc.zzh((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_HAIR_CARE /* 45 */:
                        zzm2 = zzdc.zzl((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_HARDWARE_STORE /* 46 */:
                        zzm2 = zzdc.zzm((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_HEALTH /* 47 */:
                        zzm2 = zzdc.zzk((List) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        zzm2 = zzdc.zzg((List<Long>) unsafe.getObject(t10, j12));
                        if (zzm2 <= 0) {
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                        zzp3 = zzdc.zze(i20, zze(t10, j12), zzaf(i17));
                        i18 += zzp3;
                        break;
                    case Place.TYPE_HOSPITAL /* 50 */:
                        zzp3 = this.zzli.zzc(i20, zzdy.zzp(t10, j12), zzag(i17));
                        i18 += zzp3;
                        break;
                    case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzc(i20, 0.0d);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_JEWELRY_STORE /* 52 */:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzc(i20, 0.0f);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_LAUNDRY /* 53 */:
                        if (zzb((zzco<T>) t10, i20, i17)) {
                            zzl = zzi(t10, j12);
                            zzp3 = zzaj.zze(i20, zzl);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_LAWYER /* 54 */:
                        if (zzb((zzco<T>) t10, i20, i17)) {
                            zzl2 = zzi(t10, j12);
                            zzp3 = zzaj.zzf(i20, zzl2);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_LIBRARY /* 55 */:
                        if (zzb((zzco<T>) t10, i20, i17)) {
                            zzk = zzh(t10, j12);
                            zzp3 = zzaj.zzh(i20, zzk);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_LIQUOR_STORE /* 56 */:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzh(i20, 0L);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzk(i20, 0);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_LOCKSMITH /* 58 */:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzd(i20, true);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_LODGING /* 59 */:
                        if (zzb((zzco<T>) t10, i20, i17)) {
                            zzp2 = zzdy.zzp(t10, j12);
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_MEAL_DELIVERY /* 60 */:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp3 = zzdc.zzd(i20, zzdy.zzp(t10, j12), zzaf(i17));
                        i18 += zzp3;
                        break;
                    case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp2 = zzdy.zzp(t10, j12);
                        zzp3 = zzaj.zzd(i20, (zzw) zzp2);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_MOSQUE /* 62 */:
                        if (zzb((zzco<T>) t10, i20, i17)) {
                            zzk2 = zzh(t10, j12);
                            zzp3 = zzaj.zzi(i20, zzk2);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_MOVIE_RENTAL /* 63 */:
                        if (zzb((zzco<T>) t10, i20, i17)) {
                            zzk3 = zzh(t10, j12);
                            zzp3 = zzaj.zzm(i20, zzk3);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzl(i20, 0);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_MOVING_COMPANY /* 65 */:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzi(i20, 0L);
                        i18 += zzp3;
                        break;
                    case Place.TYPE_MUSEUM /* 66 */:
                        if (zzb((zzco<T>) t10, i20, i17)) {
                            zzk4 = zzh(t10, j12);
                            zzp3 = zzaj.zzj(i20, zzk4);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_NIGHT_CLUB /* 67 */:
                        if (zzb((zzco<T>) t10, i20, i17)) {
                            zzl3 = zzi(t10, j12);
                            zzp3 = zzaj.zzg(i20, zzl3);
                            i18 += zzp3;
                            break;
                        } else {
                            break;
                        }
                    case Place.TYPE_PAINTER /* 68 */:
                        if (!zzb((zzco<T>) t10, i20, i17)) {
                            break;
                        }
                        zzp3 = zzaj.zzd(i20, (zzck) zzdy.zzp(t10, j12), zzaf(i17));
                        i18 += zzp3;
                        break;
                }
                i17 += 3;
                i15 = 267386880;
            }
            return i18 + zzb(this.zzlg, t10);
        }
        Unsafe unsafe2 = zzkr;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        while (i23 < this.zzks.length) {
            int zzai2 = zzai(i23);
            int[] iArr = this.zzks;
            int i26 = iArr[i23];
            int i27 = (zzai2 & 267386880) >>> 20;
            if (i27 <= 17) {
                int i28 = iArr[i23 + 2];
                int i29 = i28 & 1048575;
                i11 = i16 << (i28 >>> 20);
                if (i29 != i22) {
                    i25 = unsafe2.getInt(t10, i29);
                    i22 = i29;
                }
                i10 = i28;
            } else {
                i10 = (!this.zzla || i27 < zzaw.zzgw.id() || i27 > zzaw.zzhj.id()) ? 0 : this.zzks[i23 + 2] & 1048575;
                i11 = 0;
            }
            long j13 = zzai2 & 1048575;
            switch (i27) {
                case 0:
                    j10 = 0;
                    if ((i25 & i11) != 0) {
                        i24 += zzaj.zzc(i26, 0.0d);
                        break;
                    }
                    break;
                case 1:
                    j10 = 0;
                    if ((i25 & i11) != 0) {
                        i24 += zzaj.zzc(i26, 0.0f);
                        break;
                    }
                case 2:
                    j10 = 0;
                    if ((i25 & i11) != 0) {
                        zze = zzaj.zze(i26, unsafe2.getLong(t10, j13));
                        i24 += zze;
                    }
                    break;
                case 3:
                    j10 = 0;
                    if ((i25 & i11) != 0) {
                        zze = zzaj.zzf(i26, unsafe2.getLong(t10, j13));
                        i24 += zze;
                    }
                    break;
                case 4:
                    j10 = 0;
                    if ((i25 & i11) != 0) {
                        zze = zzaj.zzh(i26, unsafe2.getInt(t10, j13));
                        i24 += zze;
                    }
                    break;
                case 5:
                    j10 = 0;
                    if ((i25 & i11) != 0) {
                        zze = zzaj.zzh(i26, 0L);
                        i24 += zze;
                    }
                    break;
                case 6:
                    if ((i25 & i11) != 0) {
                        i24 += zzaj.zzk(i26, 0);
                        j10 = 0;
                        break;
                    }
                    j10 = 0;
                case 7:
                    if ((i25 & i11) != 0) {
                        i24 += zzaj.zzd(i26, true);
                        j10 = 0;
                        break;
                    }
                    j10 = 0;
                case 8:
                    if ((i25 & i11) != 0) {
                        object = unsafe2.getObject(t10, j13);
                        break;
                    }
                    j10 = 0;
                    break;
                case 9:
                    break;
                case 10:
                    break;
                case 11:
                    if ((i25 & i11) != 0) {
                        i12 = unsafe2.getInt(t10, j13);
                        zzx = zzaj.zzi(i26, i12);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case 12:
                    if ((i25 & i11) != 0) {
                        i13 = unsafe2.getInt(t10, j13);
                        zzx = zzaj.zzm(i26, i13);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    if ((i25 & i11) != 0) {
                        i14 = unsafe2.getInt(t10, j13);
                        zzx = zzaj.zzj(i26, i14);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case 16:
                    if ((i25 & i11) != 0) {
                        j11 = unsafe2.getLong(t10, j13);
                        zzx = zzaj.zzg(i26, j11);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case 17:
                    break;
                case 18:
                    zzx = zzdc.zzx(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzx;
                    j10 = 0;
                    break;
                case 19:
                case 24:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzp = zzdc.zzw(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzp;
                    j10 = 0;
                    break;
                case 20:
                    zzp = zzdc.zzp(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzp;
                    j10 = 0;
                    break;
                case 21:
                    zzp = zzdc.zzq(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzp;
                    j10 = 0;
                    break;
                case 22:
                    zzp = zzdc.zzt(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzp;
                    j10 = 0;
                    break;
                case 23:
                case 32:
                    zzp = zzdc.zzx(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzp;
                    j10 = 0;
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzp = zzdc.zzy(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzp;
                    j10 = 0;
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzx = zzdc.zzd(i26, (List) unsafe2.getObject(t10, j13));
                    i24 += zzx;
                    j10 = 0;
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzx = zzdc.zzd(i26, (List<?>) unsafe2.getObject(t10, j13), zzaf(i23));
                    i24 += zzx;
                    j10 = 0;
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzx = zzdc.zze(i26, (List<zzw>) unsafe2.getObject(t10, j13));
                    i24 += zzx;
                    j10 = 0;
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzx = zzdc.zzu(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzx;
                    j10 = 0;
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzp = zzdc.zzs(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzp;
                    j10 = 0;
                    break;
                case 33:
                    zzp = zzdc.zzv(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzp;
                    j10 = 0;
                    break;
                case 34:
                    zzp = zzdc.zzr(i26, (List) unsafe2.getObject(t10, j13), false);
                    i24 += zzp;
                    j10 = 0;
                    break;
                case 35:
                    zzm = zzdc.zzm((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzm = zzdc.zzl((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzm = zzdc.zze((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzm = zzdc.zzf((List<Long>) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzm = zzdc.zzi((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzm = zzdc.zzm((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzm = zzdc.zzl((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzm = zzdc.zzn((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzm = zzdc.zzj((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzm = zzdc.zzh((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzm = zzdc.zzl((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzm = zzdc.zzm((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzm = zzdc.zzk((List) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case 48:
                    zzm = zzdc.zzg((List<Long>) unsafe2.getObject(t10, j13));
                    if (zzm > 0) {
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzx = zzdc.zze(i26, (List) unsafe2.getObject(t10, j13), zzaf(i23));
                    i24 += zzx;
                    j10 = 0;
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzx = this.zzli.zzc(i26, unsafe2.getObject(t10, j13), zzag(i23));
                    i24 += zzx;
                    j10 = 0;
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        zzx = zzaj.zzc(i26, 0.0d);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        zzr = zzaj.zzc(i26, 0.0f);
                        i24 += zzr;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        zzx = zzaj.zze(i26, zzi(t10, j13));
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        zzx = zzaj.zzf(i26, zzi(t10, j13));
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        zzx = zzaj.zzh(i26, zzh(t10, j13));
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        zzx = zzaj.zzh(i26, 0L);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        zzr = zzaj.zzk(i26, 0);
                        i24 += zzr;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        zzr = zzaj.zzd(i26, true);
                        i24 += zzr;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        object = unsafe2.getObject(t10, j13);
                        break;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        i12 = zzh(t10, j13);
                        zzx = zzaj.zzi(i26, i12);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        i13 = zzh(t10, j13);
                        zzx = zzaj.zzm(i26, i13);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case 64:
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        i14 = zzh(t10, j13);
                        zzx = zzaj.zzj(i26, i14);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzb((zzco<T>) t10, i26, i23)) {
                        j11 = zzi(t10, j13);
                        zzx = zzaj.zzg(i26, j11);
                        i24 += zzx;
                    }
                    j10 = 0;
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    break;
                default:
                    j10 = 0;
                    break;
            }
            i23 += 3;
            i16 = 1;
        }
        int i30 = 0;
        int zzb = i24 + zzb(this.zzlg, t10);
        if (!this.zzkx) {
            return zzb;
        }
        zzav<?> zzb2 = this.zzlh.zzb(t10);
        for (int i31 = 0; i31 < zzb2.zzfj.zzcu(); i31++) {
            Map.Entry<?, Object> zzam = zzb2.zzfj.zzam(i31);
            i30 += zzav.zzc((zzax<?>) zzam.getKey(), zzam.getValue());
        }
        for (Map.Entry<?, Object> entry : zzb2.zzfj.zzcv()) {
            i30 += zzav.zzc((zzax<?>) entry.getKey(), entry.getValue());
        }
        return zzb + i30;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.internal.places.zzda] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.google.android.gms.internal.places.zzda] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    @Override // com.google.android.gms.internal.places.zzda
    public final boolean zzp(T t10) {
        int i10;
        int i11 = -1;
        int i12 = 0;
        for (int i13 = 0; i13 < this.zzlc; i13++) {
            int i14 = this.zzlb[i13];
            int i15 = this.zzks[i14];
            int zzai = zzai(i14);
            if (this.zzkz) {
                i10 = 0;
            } else {
                int i16 = this.zzks[i14 + 2];
                int i17 = i16 & 1048575;
                i10 = 1 << (i16 >>> 20);
                if (i17 != i11) {
                    i12 = zzkr.getInt(t10, i17);
                    i11 = i17;
                }
            }
            if ((268435456 & zzai) != 0 && !zzb((zzco<T>) t10, i14, i12, i10)) {
                return false;
            }
            int i18 = (267386880 & zzai) >>> 20;
            if (i18 != 9 && i18 != 17) {
                if (i18 != 27) {
                    if (i18 == 60 || i18 == 68) {
                        if (zzb((zzco<T>) t10, i15, i14) && !zzb(t10, zzai, zzaf(i14))) {
                            return false;
                        }
                    } else if (i18 != 49) {
                        if (i18 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzh = this.zzli.zzh(zzdy.zzp(t10, zzai & 1048575));
                            if (zzh.isEmpty()) {
                                continue;
                            } else if (this.zzli.zzl(zzag(i14)).zzkl.zzdr() == zzem.MESSAGE) {
                                ?? r52 = 0;
                                for (Object obj : zzh.values()) {
                                    r52 = r52;
                                    if (r52 == 0) {
                                        r52 = zzcv.zzcq().zzf(obj.getClass());
                                    }
                                    if (!r52.zzp(obj)) {
                                        return false;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                List list = (List) zzdy.zzp(t10, zzai & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    ?? zzaf = zzaf(i14);
                    for (int i19 = 0; i19 < list.size(); i19++) {
                        if (!zzaf.zzp(list.get(i19))) {
                            return false;
                        }
                    }
                }
            } else if (zzb((zzco<T>) t10, i14, i12, i10) && !zzb(t10, zzai, zzaf(i14))) {
                return false;
            }
        }
        return !this.zzkx || this.zzlh.zzb(t10).isInitialized();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzb(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzr zzrVar) {
        Object valueOf;
        Object valueOf2;
        int zzc;
        long j11;
        int i18;
        Object valueOf3;
        Unsafe unsafe = zzkr;
        long j12 = this.zzks[i17 + 2] & 1048575;
        switch (i16) {
            case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                if (i14 == 1) {
                    valueOf = Double.valueOf(zzs.zzd(bArr, i10));
                    unsafe.putObject(t10, j10, valueOf);
                    zzc = i10 + 8;
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_JEWELRY_STORE /* 52 */:
                if (i14 == 5) {
                    valueOf2 = Float.valueOf(zzs.zze(bArr, i10));
                    unsafe.putObject(t10, j10, valueOf2);
                    zzc = i10 + 4;
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_LAUNDRY /* 53 */:
            case Place.TYPE_LAWYER /* 54 */:
                if (i14 == 0) {
                    zzc = zzs.zzc(bArr, i10, zzrVar);
                    j11 = zzrVar.zzea;
                    valueOf3 = Long.valueOf(j11);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_LIBRARY /* 55 */:
            case Place.TYPE_MOSQUE /* 62 */:
                if (i14 == 0) {
                    zzc = zzs.zzb(bArr, i10, zzrVar);
                    i18 = zzrVar.zzdz;
                    valueOf3 = Integer.valueOf(i18);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_LIQUOR_STORE /* 56 */:
            case Place.TYPE_MOVING_COMPANY /* 65 */:
                if (i14 == 1) {
                    valueOf = Long.valueOf(zzs.zzc(bArr, i10));
                    unsafe.putObject(t10, j10, valueOf);
                    zzc = i10 + 8;
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
            case 64:
                if (i14 == 5) {
                    valueOf2 = Integer.valueOf(zzs.zzb(bArr, i10));
                    unsafe.putObject(t10, j10, valueOf2);
                    zzc = i10 + 4;
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_LOCKSMITH /* 58 */:
                if (i14 == 0) {
                    zzc = zzs.zzc(bArr, i10, zzrVar);
                    valueOf3 = Boolean.valueOf(zzrVar.zzea != 0);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_LODGING /* 59 */:
                if (i14 == 2) {
                    zzc = zzs.zzb(bArr, i10, zzrVar);
                    int i19 = zzrVar.zzdz;
                    if (i19 == 0) {
                        valueOf3 = "";
                        unsafe.putObject(t10, j10, valueOf3);
                        unsafe.putInt(t10, j12, i13);
                        return zzc;
                    }
                    if ((i15 & 536870912) != 0 && !zzea.zzf(bArr, zzc, zzc + i19)) {
                        throw zzbk.zzbu();
                    }
                    unsafe.putObject(t10, j10, new String(bArr, zzc, i19, zzbd.UTF_8));
                    zzc += i19;
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_MEAL_DELIVERY /* 60 */:
                if (i14 == 2) {
                    zzc = zzs.zzb(zzaf(i17), bArr, i10, i11, zzrVar);
                    Object object = unsafe.getInt(t10, j12) == i13 ? unsafe.getObject(t10, j10) : null;
                    valueOf3 = zzrVar.zzeb;
                    if (object != null) {
                        valueOf3 = zzbd.zzb(object, valueOf3);
                    }
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                if (i14 == 2) {
                    zzc = zzs.zzf(bArr, i10, zzrVar);
                    valueOf3 = zzrVar.zzeb;
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_MOVIE_RENTAL /* 63 */:
                if (i14 == 0) {
                    int zzb = zzs.zzb(bArr, i10, zzrVar);
                    int i20 = zzrVar.zzdz;
                    zzbf zzah = zzah(i17);
                    if (zzah != null && !zzah.zzad(i20)) {
                        zzo(t10).zzc(i12, Long.valueOf(i20));
                        return zzb;
                    }
                    unsafe.putObject(t10, j10, Integer.valueOf(i20));
                    zzc = zzb;
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_MUSEUM /* 66 */:
                if (i14 == 0) {
                    zzc = zzs.zzb(bArr, i10, zzrVar);
                    i18 = zzai.zzm(zzrVar.zzdz);
                    valueOf3 = Integer.valueOf(i18);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_NIGHT_CLUB /* 67 */:
                if (i14 == 0) {
                    zzc = zzs.zzc(bArr, i10, zzrVar);
                    j11 = zzai.zzb(zzrVar.zzea);
                    valueOf3 = Long.valueOf(j11);
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_PAINTER /* 68 */:
                if (i14 == 3) {
                    zzc = zzs.zzb(zzaf(i17), bArr, i10, i11, (i12 & (-8)) | 4, zzrVar);
                    Object object2 = unsafe.getInt(t10, j12) == i13 ? unsafe.getObject(t10, j10) : null;
                    valueOf3 = zzrVar.zzeb;
                    if (object2 != null) {
                        valueOf3 = zzbd.zzb(object2, valueOf3);
                    }
                    unsafe.putObject(t10, j10, valueOf3);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            default:
                return i10;
        }
    }

    private final void zzc(T t10, int i10, int i11) {
        zzdy.zzb((Object) t10, zzaj(i11) & 1048575, i10);
    }

    @Override // com.google.android.gms.internal.places.zzda
    public final void zzd(T t10, T t11) {
        t11.getClass();
        for (int i10 = 0; i10 < this.zzks.length; i10 += 3) {
            int zzai = zzai(i10);
            long j10 = 1048575 & zzai;
            int i11 = this.zzks[i10];
            switch ((zzai & 267386880) >>> 20) {
                case 0:
                    if (zzb((zzco<T>) t11, i10)) {
                        zzdy.zzb(t10, j10, zzdy.zzo(t11, j10));
                        zzc((zzco<T>) t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzb((zzco<T>) t11, i10)) {
                        zzdy.zzb((Object) t10, j10, zzdy.zzn(t11, j10));
                        zzc((zzco<T>) t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzl(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 3:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzl(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 4:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzk(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 5:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzl(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 6:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzk(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 7:
                    if (zzb((zzco<T>) t11, i10)) {
                        zzdy.zzb(t10, j10, zzdy.zzm(t11, j10));
                        zzc((zzco<T>) t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb(t10, j10, zzdy.zzp(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 9:
                case 17:
                    zzb(t10, t11, i10);
                    break;
                case 10:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb(t10, j10, zzdy.zzp(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 11:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzk(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 12:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzk(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 13:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzk(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 14:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzl(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 15:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzk(t11, j10));
                    zzc((zzco<T>) t10, i10);
                    break;
                case 16:
                    if (!zzb((zzco<T>) t11, i10)) {
                        break;
                    }
                    zzdy.zzb((Object) t10, j10, zzdy.zzl(t11, j10));
                    zzc((zzco<T>) t10, i10);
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
                    this.zzlf.zzb(t10, t11, j10);
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzdc.zzb(this.zzli, t10, t11, j10);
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
                    if (!zzb((zzco<T>) t11, i11, i10)) {
                        break;
                    }
                    zzdy.zzb(t10, j10, zzdy.zzp(t11, j10));
                    zzc((zzco<T>) t10, i11, i10);
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                case Place.TYPE_PAINTER /* 68 */:
                    zzc(t10, t11, i10);
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                case Place.TYPE_MOSQUE /* 62 */:
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                case 64:
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                case Place.TYPE_MUSEUM /* 66 */:
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zzb((zzco<T>) t11, i11, i10)) {
                        break;
                    }
                    zzdy.zzb(t10, j10, zzdy.zzp(t11, j10));
                    zzc((zzco<T>) t10, i11, i10);
                    break;
            }
        }
        if (this.zzkz) {
            return;
        }
        zzdc.zzb(this.zzlg, t10, t11);
        if (this.zzkx) {
            zzdc.zzb(this.zzlh, t10, t11);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x014f, code lost:
    
        r12.add(com.google.android.gms.internal.places.zzw.zzc(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x026d, code lost:
    
        if (r29.zzea != 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x026f, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0272, code lost:
    
        r12.addBoolean(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0275, code lost:
    
        if (r4 >= r19) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0277, code lost:
    
        r6 = com.google.android.gms.internal.places.zzs.zzb(r17, r4, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x027d, code lost:
    
        if (r20 != r29.zzdz) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x027f, code lost:
    
        r4 = com.google.android.gms.internal.places.zzs.zzc(r17, r6, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0287, code lost:
    
        if (r29.zzea == 0) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0271, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0272, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x013f, code lost:
    
        if (r4 == 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0141, code lost:
    
        r12.add(com.google.android.gms.internal.places.zzw.zzeg);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014f, code lost:
    
        if (r1 >= r19) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0151, code lost:
    
        r4 = com.google.android.gms.internal.places.zzs.zzb(r17, r1, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0157, code lost:
    
        if (r20 != r29.zzdz) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0159, code lost:
    
        r1 = com.google.android.gms.internal.places.zzs.zzb(r17, r4, r29);
        r4 = r29.zzdz;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x015f, code lost:
    
        if (r4 < 0) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0163, code lost:
    
        if (r4 > (r17.length - r1)) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0165, code lost:
    
        if (r4 != 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0147, code lost:
    
        r12.add(com.google.android.gms.internal.places.zzw.zzc(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x016c, code lost:
    
        throw com.google.android.gms.internal.places.zzbk.zzbp();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0171, code lost:
    
        throw com.google.android.gms.internal.places.zzbk.zzbq();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0202  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0212 -> B:106:0x01e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x0287 -> B:143:0x026f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0165 -> B:63:0x0141). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01ce -> B:89:0x01ad). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzb(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, zzr zzrVar) {
        int zzc;
        int zzb;
        int zzb2;
        int zzc2;
        int i17 = i10;
        Unsafe unsafe = zzkr;
        zzbh zzbhVar = (zzbh) unsafe.getObject(t10, j11);
        if (!zzbhVar.zzaa()) {
            int size = zzbhVar.size();
            zzbhVar = zzbhVar.zzh(size == 0 ? 10 : size << 1);
            unsafe.putObject(t10, j11, zzbhVar);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    zzao zzaoVar = (zzao) zzbhVar;
                    int zzb3 = zzs.zzb(bArr, i17, zzrVar);
                    int i18 = zzrVar.zzdz + zzb3;
                    while (zzb3 < i18) {
                        zzaoVar.zzd(zzs.zzd(bArr, zzb3));
                        zzb3 += 8;
                    }
                    if (zzb3 == i18) {
                        return zzb3;
                    }
                    throw zzbk.zzbp();
                }
                if (i14 == 1) {
                    zzao zzaoVar2 = (zzao) zzbhVar;
                    zzaoVar2.zzd(zzs.zzd(bArr, i10));
                    while (true) {
                        int i19 = i17 + 8;
                        if (i19 >= i11) {
                            return i19;
                        }
                        i17 = zzs.zzb(bArr, i19, zzrVar);
                        if (i12 != zzrVar.zzdz) {
                            return i19;
                        }
                        zzaoVar2.zzd(zzs.zzd(bArr, i17));
                    }
                }
                return i17;
            case 19:
            case Place.TYPE_FIRE_STATION /* 36 */:
                if (i14 == 2) {
                    zzbb zzbbVar = (zzbb) zzbhVar;
                    int zzb4 = zzs.zzb(bArr, i17, zzrVar);
                    int i20 = zzrVar.zzdz + zzb4;
                    while (zzb4 < i20) {
                        zzbbVar.zzf(zzs.zze(bArr, zzb4));
                        zzb4 += 4;
                    }
                    if (zzb4 == i20) {
                        return zzb4;
                    }
                    throw zzbk.zzbp();
                }
                if (i14 == 5) {
                    zzbb zzbbVar2 = (zzbb) zzbhVar;
                    zzbbVar2.zzf(zzs.zze(bArr, i10));
                    while (true) {
                        int i21 = i17 + 4;
                        if (i21 >= i11) {
                            return i21;
                        }
                        i17 = zzs.zzb(bArr, i21, zzrVar);
                        if (i12 != zzrVar.zzdz) {
                            return i21;
                        }
                        zzbbVar2.zzf(zzs.zze(bArr, i17));
                    }
                }
                return i17;
            case 20:
            case 21:
            case Place.TYPE_FLORIST /* 37 */:
            case Place.TYPE_FOOD /* 38 */:
                if (i14 == 2) {
                    zzby zzbyVar = (zzby) zzbhVar;
                    int zzb5 = zzs.zzb(bArr, i17, zzrVar);
                    int i22 = zzrVar.zzdz + zzb5;
                    while (zzb5 < i22) {
                        zzb5 = zzs.zzc(bArr, zzb5, zzrVar);
                        zzbyVar.zzm(zzrVar.zzea);
                    }
                    if (zzb5 == i22) {
                        return zzb5;
                    }
                    throw zzbk.zzbp();
                }
                if (i14 == 0) {
                    zzby zzbyVar2 = (zzby) zzbhVar;
                    do {
                        zzc = zzs.zzc(bArr, i17, zzrVar);
                        zzbyVar2.zzm(zzrVar.zzea);
                        if (zzc >= i11) {
                            return zzc;
                        }
                        i17 = zzs.zzb(bArr, zzc, zzrVar);
                    } while (i12 == zzrVar.zzdz);
                    return zzc;
                }
                return i17;
            case 22:
            case Place.TYPE_DEPARTMENT_STORE /* 29 */:
            case Place.TYPE_FUNERAL_HOME /* 39 */:
            case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                if (i14 == 2) {
                    return zzs.zzb(bArr, i17, (zzbh<?>) zzbhVar, zzrVar);
                }
                if (i14 == 0) {
                    return zzs.zzb(i12, bArr, i10, i11, (zzbh<?>) zzbhVar, zzrVar);
                }
                return i17;
            case 23:
            case 32:
            case Place.TYPE_FURNITURE_STORE /* 40 */:
            case Place.TYPE_HARDWARE_STORE /* 46 */:
                if (i14 == 2) {
                    zzby zzbyVar3 = (zzby) zzbhVar;
                    int zzb6 = zzs.zzb(bArr, i17, zzrVar);
                    int i23 = zzrVar.zzdz + zzb6;
                    while (zzb6 < i23) {
                        zzbyVar3.zzm(zzs.zzc(bArr, zzb6));
                        zzb6 += 8;
                    }
                    if (zzb6 == i23) {
                        return zzb6;
                    }
                    throw zzbk.zzbp();
                }
                if (i14 == 1) {
                    zzby zzbyVar4 = (zzby) zzbhVar;
                    zzbyVar4.zzm(zzs.zzc(bArr, i10));
                    while (true) {
                        int i24 = i17 + 8;
                        if (i24 >= i11) {
                            return i24;
                        }
                        i17 = zzs.zzb(bArr, i24, zzrVar);
                        if (i12 != zzrVar.zzdz) {
                            return i24;
                        }
                        zzbyVar4.zzm(zzs.zzc(bArr, i17));
                    }
                }
                return i17;
            case 24:
            case Place.TYPE_ELECTRICIAN /* 31 */:
            case Place.TYPE_GAS_STATION /* 41 */:
            case Place.TYPE_HAIR_CARE /* 45 */:
                if (i14 == 2) {
                    zzbe zzbeVar = (zzbe) zzbhVar;
                    int zzb7 = zzs.zzb(bArr, i17, zzrVar);
                    int i25 = zzrVar.zzdz + zzb7;
                    while (zzb7 < i25) {
                        zzbeVar.zzac(zzs.zzb(bArr, zzb7));
                        zzb7 += 4;
                    }
                    if (zzb7 == i25) {
                        return zzb7;
                    }
                    throw zzbk.zzbp();
                }
                if (i14 == 5) {
                    zzbe zzbeVar2 = (zzbe) zzbhVar;
                    zzbeVar2.zzac(zzs.zzb(bArr, i10));
                    while (true) {
                        int i26 = i17 + 4;
                        if (i26 >= i11) {
                            return i26;
                        }
                        i17 = zzs.zzb(bArr, i26, zzrVar);
                        if (i12 != zzrVar.zzdz) {
                            return i26;
                        }
                        zzbeVar2.zzac(zzs.zzb(bArr, i17));
                    }
                }
                return i17;
            case Place.TYPE_CLOTHING_STORE /* 25 */:
            case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                if (i14 != 2) {
                    if (i14 == 0) {
                        zzu zzuVar = (zzu) zzbhVar;
                        i17 = zzs.zzc(bArr, i17, zzrVar);
                        break;
                    }
                    return i17;
                }
                zzu zzuVar2 = (zzu) zzbhVar;
                zzb = zzs.zzb(bArr, i17, zzrVar);
                int i27 = zzrVar.zzdz + zzb;
                while (zzb < i27) {
                    zzb = zzs.zzc(bArr, zzb, zzrVar);
                    zzuVar2.addBoolean(zzrVar.zzea != 0);
                }
                if (zzb != i27) {
                    throw zzbk.zzbp();
                }
                return zzb;
            case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                if (i14 == 2) {
                    long j12 = j10 & 536870912;
                    i17 = zzs.zzb(bArr, i17, zzrVar);
                    if (j12 == 0) {
                        int i28 = zzrVar.zzdz;
                        if (i28 < 0) {
                            throw zzbk.zzbq();
                        }
                        if (i28 != 0) {
                            zzbhVar.add(new String(bArr, i17, i28, zzbd.UTF_8));
                            i17 += i28;
                            while (i17 < i11) {
                                int zzb8 = zzs.zzb(bArr, i17, zzrVar);
                                if (i12 == zzrVar.zzdz) {
                                    i17 = zzs.zzb(bArr, zzb8, zzrVar);
                                    int i29 = zzrVar.zzdz;
                                    if (i29 < 0) {
                                        throw zzbk.zzbq();
                                    }
                                    if (i29 != 0) {
                                        zzbhVar.add(new String(bArr, i17, i29, zzbd.UTF_8));
                                        i17 += i29;
                                    }
                                }
                            }
                        }
                        zzbhVar.add("");
                        while (i17 < i11) {
                        }
                    } else {
                        int i30 = zzrVar.zzdz;
                        if (i30 < 0) {
                            throw zzbk.zzbq();
                        }
                        if (i30 != 0) {
                            int i31 = i17 + i30;
                            if (!zzea.zzf(bArr, i17, i31)) {
                                throw zzbk.zzbu();
                            }
                            zzbhVar.add(new String(bArr, i17, i30, zzbd.UTF_8));
                            i17 = i31;
                            while (i17 < i11) {
                                int zzb9 = zzs.zzb(bArr, i17, zzrVar);
                                if (i12 == zzrVar.zzdz) {
                                    i17 = zzs.zzb(bArr, zzb9, zzrVar);
                                    int i32 = zzrVar.zzdz;
                                    if (i32 < 0) {
                                        throw zzbk.zzbq();
                                    }
                                    if (i32 != 0) {
                                        int i33 = i17 + i32;
                                        if (!zzea.zzf(bArr, i17, i33)) {
                                            throw zzbk.zzbu();
                                        }
                                        zzbhVar.add(new String(bArr, i17, i32, zzbd.UTF_8));
                                        i17 = i33;
                                    }
                                }
                            }
                        }
                        zzbhVar.add("");
                        while (i17 < i11) {
                        }
                    }
                }
                return i17;
            case Place.TYPE_COURTHOUSE /* 27 */:
                if (i14 == 2) {
                    return zzs.zzb(zzaf(i15), i12, bArr, i10, i11, zzbhVar, zzrVar);
                }
                return i17;
            case Place.TYPE_DENTIST /* 28 */:
                if (i14 == 2) {
                    int zzb10 = zzs.zzb(bArr, i17, zzrVar);
                    int i34 = zzrVar.zzdz;
                    if (i34 < 0) {
                        throw zzbk.zzbq();
                    }
                    if (i34 > bArr.length - zzb10) {
                        throw zzbk.zzbp();
                    }
                }
                return i17;
            case Place.TYPE_DOCTOR /* 30 */:
            case Place.TYPE_GYM /* 44 */:
                if (i14 != 2) {
                    if (i14 == 0) {
                        zzb = zzs.zzb(i12, bArr, i10, i11, (zzbh<?>) zzbhVar, zzrVar);
                    }
                    return i17;
                }
                zzb = zzs.zzb(bArr, i17, (zzbh<?>) zzbhVar, zzrVar);
                zzbc zzbcVar = (zzbc) t10;
                zzdr zzdrVar = zzbcVar.zzih;
                if (zzdrVar == zzdr.zzdh()) {
                    zzdrVar = null;
                }
                zzdr zzdrVar2 = (zzdr) zzdc.zzb(i13, zzbhVar, zzah(i15), zzdrVar, this.zzlg);
                if (zzdrVar2 != null) {
                    zzbcVar.zzih = zzdrVar2;
                }
                return zzb;
            case 33:
            case Place.TYPE_HEALTH /* 47 */:
                if (i14 == 2) {
                    zzbe zzbeVar3 = (zzbe) zzbhVar;
                    int zzb11 = zzs.zzb(bArr, i17, zzrVar);
                    int i35 = zzrVar.zzdz + zzb11;
                    while (zzb11 < i35) {
                        zzb11 = zzs.zzb(bArr, zzb11, zzrVar);
                        zzbeVar3.zzac(zzai.zzm(zzrVar.zzdz));
                    }
                    if (zzb11 == i35) {
                        return zzb11;
                    }
                    throw zzbk.zzbp();
                }
                if (i14 == 0) {
                    zzbe zzbeVar4 = (zzbe) zzbhVar;
                    do {
                        zzb2 = zzs.zzb(bArr, i17, zzrVar);
                        zzbeVar4.zzac(zzai.zzm(zzrVar.zzdz));
                        if (zzb2 >= i11) {
                            return zzb2;
                        }
                        i17 = zzs.zzb(bArr, zzb2, zzrVar);
                    } while (i12 == zzrVar.zzdz);
                    return zzb2;
                }
                return i17;
            case 34:
            case 48:
                if (i14 == 2) {
                    zzby zzbyVar5 = (zzby) zzbhVar;
                    int zzb12 = zzs.zzb(bArr, i17, zzrVar);
                    int i36 = zzrVar.zzdz + zzb12;
                    while (zzb12 < i36) {
                        zzb12 = zzs.zzc(bArr, zzb12, zzrVar);
                        zzbyVar5.zzm(zzai.zzb(zzrVar.zzea));
                    }
                    if (zzb12 == i36) {
                        return zzb12;
                    }
                    throw zzbk.zzbp();
                }
                if (i14 == 0) {
                    zzby zzbyVar6 = (zzby) zzbhVar;
                    do {
                        zzc2 = zzs.zzc(bArr, i17, zzrVar);
                        zzbyVar6.zzm(zzai.zzb(zzrVar.zzea));
                        if (zzc2 >= i11) {
                            return zzc2;
                        }
                        i17 = zzs.zzb(bArr, zzc2, zzrVar);
                    } while (i12 == zzrVar.zzdz);
                    return zzc2;
                }
                return i17;
            case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                if (i14 == 3) {
                    zzda zzaf = zzaf(i15);
                    int i37 = (i12 & (-8)) | 4;
                    i17 = zzs.zzb(zzaf, bArr, i10, i11, i37, zzrVar);
                    while (true) {
                        zzbhVar.add(zzrVar.zzeb);
                        if (i17 < i11) {
                            int zzb13 = zzs.zzb(bArr, i17, zzrVar);
                            if (i12 == zzrVar.zzdz) {
                                i17 = zzs.zzb(zzaf, bArr, zzb13, i11, i37, zzrVar);
                            }
                        }
                    }
                }
                return i17;
            default:
                return i17;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzc(T t10, zzel zzelVar) {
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
        if (this.zzkx) {
            zzav<?> zzb = this.zzlh.zzb(t10);
            if (!zzb.zzfj.isEmpty()) {
                it = zzb.iterator();
                entry = (Map.Entry) it.next();
                length = this.zzks.length;
                Unsafe unsafe = zzkr;
                int i18 = -1;
                int i19 = 0;
                for (i10 = 0; i10 < length; i10 += 3) {
                    int zzai = zzai(i10);
                    int[] iArr = this.zzks;
                    int i20 = iArr[i10];
                    int i21 = (267386880 & zzai) >>> 20;
                    if (this.zzkz || i21 > 17) {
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
                    while (entry != null && this.zzlh.zzb(entry) <= i20) {
                        this.zzlh.zzb(zzelVar, entry);
                        entry = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    long j10 = zzai & 1048575;
                    switch (i21) {
                        case 0:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzb(i20, zzdy.zzo(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzb(i20, zzdy.zzn(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzj(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzb(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzd(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzd(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzg(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzc(i20, zzdy.zzm(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if ((i11 & i19) != 0) {
                                zzb(i20, unsafe.getObject(t10, j10), zzelVar);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzb(i20, unsafe.getObject(t10, j10), zzaf(i10));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzb(i20, (zzw) unsafe.getObject(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            if ((i11 & i19) != 0) {
                                zzelVar.zze(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzo(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzn(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzk(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzf(i20, unsafe.getInt(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzc(i20, unsafe.getLong(t10, j10));
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if ((i11 & i19) != 0) {
                                zzelVar.zzc(i20, unsafe.getObject(t10, j10), zzaf(i10));
                                break;
                            } else {
                                break;
                            }
                        case 18:
                            zzdc.zzb(this.zzks[i10], (List<Double>) unsafe.getObject(t10, j10), zzelVar, false);
                            break;
                        case 19:
                            zzdc.zzc(this.zzks[i10], (List<Float>) unsafe.getObject(t10, j10), zzelVar, false);
                            break;
                        case 20:
                            zzdc.zzd(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, false);
                            break;
                        case 21:
                            zzdc.zze(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, false);
                            break;
                        case 22:
                            zzdc.zzi(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, false);
                            break;
                        case 23:
                            zzdc.zzg(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, false);
                            break;
                        case 24:
                            zzdc.zzl(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, false);
                            break;
                        case Place.TYPE_CLOTHING_STORE /* 25 */:
                            zzdc.zzo(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, false);
                            break;
                        case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                            zzdc.zzb(this.zzks[i10], (List<String>) unsafe.getObject(t10, j10), zzelVar);
                            break;
                        case Place.TYPE_COURTHOUSE /* 27 */:
                            zzdc.zzb(this.zzks[i10], (List<?>) unsafe.getObject(t10, j10), zzelVar, zzaf(i10));
                            break;
                        case Place.TYPE_DENTIST /* 28 */:
                            zzdc.zzc(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar);
                            break;
                        case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                            z10 = false;
                            i12 = this.zzks[i10];
                            zzdc.zzj(i12, (List) unsafe.getObject(t10, j10), zzelVar, z10);
                            break;
                        case Place.TYPE_DOCTOR /* 30 */:
                            z11 = false;
                            i13 = this.zzks[i10];
                            zzdc.zzn(i13, (List) unsafe.getObject(t10, j10), zzelVar, z11);
                            break;
                        case Place.TYPE_ELECTRICIAN /* 31 */:
                            z12 = false;
                            i14 = this.zzks[i10];
                            zzdc.zzm(i14, (List) unsafe.getObject(t10, j10), zzelVar, z12);
                            break;
                        case 32:
                            z13 = false;
                            i15 = this.zzks[i10];
                            zzdc.zzh(i15, (List) unsafe.getObject(t10, j10), zzelVar, z13);
                            break;
                        case 33:
                            z14 = false;
                            i16 = this.zzks[i10];
                            zzdc.zzk(i16, (List) unsafe.getObject(t10, j10), zzelVar, z14);
                            break;
                        case 34:
                            i17 = this.zzks[i10];
                            list = (List) unsafe.getObject(t10, j10);
                            z15 = false;
                            zzdc.zzf(i17, list, zzelVar, z15);
                            break;
                        case 35:
                            zzdc.zzb(this.zzks[i10], (List<Double>) unsafe.getObject(t10, j10), zzelVar, true);
                            break;
                        case Place.TYPE_FIRE_STATION /* 36 */:
                            zzdc.zzc(this.zzks[i10], (List<Float>) unsafe.getObject(t10, j10), zzelVar, true);
                            break;
                        case Place.TYPE_FLORIST /* 37 */:
                            zzdc.zzd(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, true);
                            break;
                        case Place.TYPE_FOOD /* 38 */:
                            zzdc.zze(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, true);
                            break;
                        case Place.TYPE_FUNERAL_HOME /* 39 */:
                            zzdc.zzi(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, true);
                            break;
                        case Place.TYPE_FURNITURE_STORE /* 40 */:
                            zzdc.zzg(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, true);
                            break;
                        case Place.TYPE_GAS_STATION /* 41 */:
                            zzdc.zzl(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, true);
                            break;
                        case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                            zzdc.zzo(this.zzks[i10], (List) unsafe.getObject(t10, j10), zzelVar, true);
                            break;
                        case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                            z10 = true;
                            i12 = this.zzks[i10];
                            zzdc.zzj(i12, (List) unsafe.getObject(t10, j10), zzelVar, z10);
                            break;
                        case Place.TYPE_GYM /* 44 */:
                            z11 = true;
                            i13 = this.zzks[i10];
                            zzdc.zzn(i13, (List) unsafe.getObject(t10, j10), zzelVar, z11);
                            break;
                        case Place.TYPE_HAIR_CARE /* 45 */:
                            z12 = true;
                            i14 = this.zzks[i10];
                            zzdc.zzm(i14, (List) unsafe.getObject(t10, j10), zzelVar, z12);
                            break;
                        case Place.TYPE_HARDWARE_STORE /* 46 */:
                            z13 = true;
                            i15 = this.zzks[i10];
                            zzdc.zzh(i15, (List) unsafe.getObject(t10, j10), zzelVar, z13);
                            break;
                        case Place.TYPE_HEALTH /* 47 */:
                            z14 = true;
                            i16 = this.zzks[i10];
                            zzdc.zzk(i16, (List) unsafe.getObject(t10, j10), zzelVar, z14);
                            break;
                        case 48:
                            i17 = this.zzks[i10];
                            list = (List) unsafe.getObject(t10, j10);
                            z15 = true;
                            zzdc.zzf(i17, list, zzelVar, z15);
                            break;
                        case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                            zzdc.zzc(this.zzks[i10], (List<?>) unsafe.getObject(t10, j10), zzelVar, zzaf(i10));
                            break;
                        case Place.TYPE_HOSPITAL /* 50 */:
                            zzb(zzelVar, i20, unsafe.getObject(t10, j10), i10);
                            break;
                        case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzb(i20, zzf(t10, j10));
                            }
                            break;
                        case Place.TYPE_JEWELRY_STORE /* 52 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzb(i20, zzg(t10, j10));
                            }
                            break;
                        case Place.TYPE_LAUNDRY /* 53 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzj(i20, zzi(t10, j10));
                            }
                            break;
                        case Place.TYPE_LAWYER /* 54 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzb(i20, zzi(t10, j10));
                            }
                            break;
                        case Place.TYPE_LIBRARY /* 55 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzd(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_LIQUOR_STORE /* 56 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzd(i20, zzi(t10, j10));
                            }
                            break;
                        case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzg(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_LOCKSMITH /* 58 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzc(i20, zzj(t10, j10));
                            }
                            break;
                        case Place.TYPE_LODGING /* 59 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzb(i20, unsafe.getObject(t10, j10), zzelVar);
                            }
                            break;
                        case Place.TYPE_MEAL_DELIVERY /* 60 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzb(i20, unsafe.getObject(t10, j10), zzaf(i10));
                            }
                            break;
                        case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzb(i20, (zzw) unsafe.getObject(t10, j10));
                            }
                            break;
                        case Place.TYPE_MOSQUE /* 62 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zze(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_MOVIE_RENTAL /* 63 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzo(i20, zzh(t10, j10));
                            }
                            break;
                        case 64:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzn(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_MOVING_COMPANY /* 65 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzk(i20, zzi(t10, j10));
                            }
                            break;
                        case Place.TYPE_MUSEUM /* 66 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzf(i20, zzh(t10, j10));
                            }
                            break;
                        case Place.TYPE_NIGHT_CLUB /* 67 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzc(i20, zzi(t10, j10));
                            }
                            break;
                        case Place.TYPE_PAINTER /* 68 */:
                            if (zzb((zzco<T>) t10, i20, i10)) {
                                zzelVar.zzc(i20, unsafe.getObject(t10, j10), zzaf(i10));
                            }
                            break;
                    }
                }
                while (entry != null) {
                    this.zzlh.zzb(zzelVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                zzb(this.zzlg, t10, zzelVar);
            }
        }
        it = null;
        entry = null;
        length = this.zzks.length;
        Unsafe unsafe2 = zzkr;
        int i182 = -1;
        int i192 = 0;
        while (i10 < length) {
        }
        while (entry != null) {
        }
        zzb(this.zzlg, t10, zzelVar);
    }

    private final boolean zzd(T t10, T t11, int i10) {
        return zzb((zzco<T>) t10, i10) == zzb((zzco<T>) t11, i10);
    }

    private final <K, V> int zzb(T t10, byte[] bArr, int i10, int i11, int i12, long j10, zzr zzrVar) {
        Unsafe unsafe = zzkr;
        Object zzag = zzag(i12);
        Object object = unsafe.getObject(t10, j10);
        if (this.zzli.zzi(object)) {
            Object zzk = this.zzli.zzk(zzag);
            this.zzli.zzc(zzk, object);
            unsafe.putObject(t10, j10, zzk);
            object = zzk;
        }
        zzcb<?, ?> zzl = this.zzli.zzl(zzag);
        Map<?, ?> zzg = this.zzli.zzg(object);
        int zzb = zzs.zzb(bArr, i10, zzrVar);
        int i13 = zzrVar.zzdz;
        if (i13 < 0 || i13 > i11 - zzb) {
            throw zzbk.zzbp();
        }
        int i14 = i13 + zzb;
        K k10 = zzl.zzkk;
        V v10 = zzl.zzkm;
        while (zzb < i14) {
            int i15 = zzb + 1;
            int i16 = bArr[zzb];
            if (i16 < 0) {
                i15 = zzs.zzb(i16, bArr, i15, zzrVar);
                i16 = zzrVar.zzdz;
            }
            int i17 = i15;
            int i18 = i16 >>> 3;
            int i19 = i16 & 7;
            if (i18 != 1) {
                if (i18 == 2 && i19 == zzl.zzkl.zzds()) {
                    zzb = zzb(bArr, i17, i11, zzl.zzkl, zzl.zzkm.getClass(), zzrVar);
                    v10 = zzrVar.zzeb;
                }
                zzb = zzs.zzb(i16, bArr, i17, i11, zzrVar);
            } else if (i19 == zzl.zzkj.zzds()) {
                zzb = zzb(bArr, i17, i11, zzl.zzkj, (Class<?>) null, zzrVar);
                k10 = (K) zzrVar.zzeb;
            } else {
                zzb = zzs.zzb(i16, bArr, i17, i11, zzrVar);
            }
        }
        if (zzb != i14) {
            throw zzbk.zzbt();
        }
        zzg.put(k10, v10);
        return i14;
    }

    private final void zzc(T t10, T t11, int i10) {
        int zzai = zzai(i10);
        int i11 = this.zzks[i10];
        long j10 = zzai & 1048575;
        if (zzb((zzco<T>) t11, i11, i10)) {
            Object zzp = zzdy.zzp(t10, j10);
            Object zzp2 = zzdy.zzp(t11, j10);
            if (zzp != null && zzp2 != null) {
                zzdy.zzb(t10, j10, zzbd.zzb(zzp, zzp2));
                zzc((zzco<T>) t10, i11, i10);
            } else if (zzp2 != null) {
                zzdy.zzb(t10, j10, zzp2);
                zzc((zzco<T>) t10, i11, i10);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0474, code lost:
    
        if (r0 == r1) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0476, code lost:
    
        r25.putInt(r13, r0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x047c, code lost:
    
        r11 = r10.zzlc;
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0483, code lost:
    
        if (r11 >= r10.zzld) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0485, code lost:
    
        r1 = r10.zzlb[r11];
        r6 = r10.zzlg;
        r2 = r10.zzks[r1];
        r0 = com.google.android.gms.internal.places.zzdy.zzp(r13, r10.zzai(r1) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x049a, code lost:
    
        if (r0 != null) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x049d, code lost:
    
        r4 = r10.zzah(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x04a1, code lost:
    
        if (r4 != null) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x04a4, code lost:
    
        r5 = zzb(r1, r2, r10.zzli.zzg(r0), r4, (com.google.android.gms.internal.places.zzbf) r5, (com.google.android.gms.internal.places.zzds<UT, com.google.android.gms.internal.places.zzbf>) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x04b0, code lost:
    
        r5 = (com.google.android.gms.internal.places.zzdr) r5;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x04b5, code lost:
    
        if (r5 == null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x04b7, code lost:
    
        r10.zzlg.zzg(r13, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x04be, code lost:
    
        if (r8 != 0) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x04c0, code lost:
    
        if (r7 != r33) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x04c7, code lost:
    
        throw com.google.android.gms.internal.places.zzbk.zzbt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x04cc, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x04c8, code lost:
    
        if (r7 > r33) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x04ca, code lost:
    
        if (r9 != r8) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x04d1, code lost:
    
        throw com.google.android.gms.internal.places.zzbk.zzbt();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zzb(T t10, byte[] bArr, int i10, int i11, int i12, zzr zzrVar) {
        Unsafe unsafe;
        int i13;
        Object obj;
        zzco<T> zzcoVar;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        Object obj2;
        int i23;
        zzr zzrVar2;
        int i24;
        int i25;
        int i26;
        int i27;
        zzr zzrVar3;
        int i28;
        int i29;
        zzr zzrVar4;
        long j10;
        Object obj3;
        long j11;
        int i30;
        int i31;
        int i32;
        int i33;
        zzco<T> zzcoVar2 = this;
        Object obj4 = t10;
        byte[] bArr2 = bArr;
        int i34 = i11;
        int i35 = i12;
        zzr zzrVar5 = zzrVar;
        Unsafe unsafe2 = zzkr;
        int i36 = i10;
        int i37 = -1;
        int i38 = 0;
        int i39 = 0;
        int i40 = 0;
        int i41 = -1;
        while (true) {
            if (i36 < i34) {
                int i42 = i36 + 1;
                byte b10 = bArr2[i36];
                if (b10 < 0) {
                    i19 = zzs.zzb(b10, bArr2, i42, zzrVar5);
                    i18 = zzrVar5.zzdz;
                } else {
                    i18 = b10;
                    i19 = i42;
                }
                int i43 = i18 >>> 3;
                int i44 = i18 & 7;
                int zzq = i43 > i37 ? zzcoVar2.zzq(i43, i38 / 3) : zzcoVar2.zzak(i43);
                if (zzq == -1) {
                    i20 = i43;
                    i21 = i19;
                    i15 = i18;
                    unsafe = unsafe2;
                    i13 = i35;
                    i22 = 0;
                } else {
                    int[] iArr = zzcoVar2.zzks;
                    int i45 = iArr[zzq + 1];
                    int i46 = (i45 & 267386880) >>> 20;
                    int i47 = i18;
                    long j12 = i45 & 1048575;
                    if (i46 <= 17) {
                        int i48 = iArr[zzq + 2];
                        int i49 = 1 << (i48 >>> 20);
                        int i50 = i48 & 1048575;
                        if (i50 != i41) {
                            if (i41 != -1) {
                                unsafe2.putInt(obj4, i41, i40);
                            }
                            i40 = unsafe2.getInt(obj4, i50);
                            i41 = i50;
                        }
                        switch (i46) {
                            case 0:
                                i24 = zzq;
                                i25 = i43;
                                i27 = i41;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar3 = zzrVar;
                                i28 = i19;
                                if (i44 != 1) {
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    zzdy.zzb(obj4, j12, zzs.zzd(bArr2, i28));
                                    i36 = i28 + 8;
                                    i40 |= i49;
                                    i41 = i27;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar3;
                                    i34 = i11;
                                    i35 = i12;
                                }
                            case 1:
                                i24 = zzq;
                                i25 = i43;
                                i27 = i41;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar3 = zzrVar;
                                i28 = i19;
                                if (i44 != 5) {
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    zzdy.zzb(obj4, j12, zzs.zze(bArr2, i28));
                                    i36 = i28 + 4;
                                    i40 |= i49;
                                    i41 = i27;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar3;
                                    i34 = i11;
                                    i35 = i12;
                                }
                            case 2:
                            case 3:
                                i24 = zzq;
                                i25 = i43;
                                i27 = i41;
                                i26 = i47;
                                bArr2 = bArr;
                                i28 = i19;
                                if (i44 != 0) {
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    int zzc = zzs.zzc(bArr2, i28, zzrVar);
                                    unsafe2.putLong(t10, j12, zzrVar.zzea);
                                    i40 |= i49;
                                    i36 = zzc;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar;
                                    i41 = i27;
                                    i34 = i11;
                                    i35 = i12;
                                }
                            case 4:
                            case 11:
                                i24 = zzq;
                                i25 = i43;
                                i27 = i41;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar3 = zzrVar;
                                i28 = i19;
                                if (i44 != 0) {
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    i36 = zzs.zzb(bArr2, i28, zzrVar3);
                                    unsafe2.putInt(obj4, j12, zzrVar3.zzdz);
                                    i40 |= i49;
                                    i41 = i27;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar3;
                                    i34 = i11;
                                    i35 = i12;
                                }
                            case 5:
                            case 14:
                                i24 = zzq;
                                i25 = i43;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar3 = zzrVar;
                                if (i44 != 1) {
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    i27 = i41;
                                    i28 = i19;
                                    unsafe2.putLong(t10, j12, zzs.zzc(bArr2, i19));
                                    i36 = i28 + 8;
                                    i40 |= i49;
                                    i41 = i27;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar3;
                                    i34 = i11;
                                    i35 = i12;
                                }
                            case 6:
                            case 13:
                                i29 = i11;
                                i24 = zzq;
                                i25 = i43;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar4 = zzrVar;
                                if (i44 != 5) {
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    unsafe2.putInt(obj4, j12, zzs.zzb(bArr2, i19));
                                    i36 = i19 + 4;
                                    i40 |= i49;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar4;
                                    i35 = i12;
                                    i34 = i29;
                                }
                            case 7:
                                i29 = i11;
                                i24 = zzq;
                                i25 = i43;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar4 = zzrVar;
                                if (i44 != 0) {
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    int zzc2 = zzs.zzc(bArr2, i19, zzrVar4);
                                    zzdy.zzb(obj4, j12, zzrVar4.zzea != 0);
                                    i40 |= i49;
                                    i36 = zzc2;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar4;
                                    i35 = i12;
                                    i34 = i29;
                                }
                            case 8:
                                i29 = i11;
                                i24 = zzq;
                                i25 = i43;
                                j10 = j12;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar4 = zzrVar;
                                if (i44 != 2) {
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    i36 = (i45 & 536870912) == 0 ? zzs.zzd(bArr2, i19, zzrVar4) : zzs.zze(bArr2, i19, zzrVar4);
                                    obj3 = zzrVar4.zzeb;
                                    unsafe2.putObject(obj4, j10, obj3);
                                    i40 |= i49;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar4;
                                    i35 = i12;
                                    i34 = i29;
                                }
                            case 9:
                                i24 = zzq;
                                i25 = i43;
                                j10 = j12;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar4 = zzrVar;
                                if (i44 != 2) {
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    i29 = i11;
                                    i36 = zzs.zzb(zzcoVar2.zzaf(i24), bArr2, i19, i29, zzrVar4);
                                    obj3 = (i40 & i49) == 0 ? zzrVar4.zzeb : zzbd.zzb(unsafe2.getObject(obj4, j10), zzrVar4.zzeb);
                                    unsafe2.putObject(obj4, j10, obj3);
                                    i40 |= i49;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar4;
                                    i35 = i12;
                                    i34 = i29;
                                }
                            case 10:
                                i24 = zzq;
                                i25 = i43;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar3 = zzrVar;
                                if (i44 != 2) {
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    i36 = zzs.zzf(bArr2, i19, zzrVar3);
                                    unsafe2.putObject(obj4, j12, zzrVar3.zzeb);
                                    i40 |= i49;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar3;
                                    i34 = i11;
                                    i35 = i12;
                                }
                            case 12:
                                i24 = zzq;
                                i25 = i43;
                                j11 = j12;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar3 = zzrVar;
                                if (i44 != 0) {
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    i36 = zzs.zzb(bArr2, i19, zzrVar3);
                                    i30 = zzrVar3.zzdz;
                                    zzbf zzah = zzcoVar2.zzah(i24);
                                    if (zzah != null && !zzah.zzad(i30)) {
                                        zzo(t10).zzc(i26, Long.valueOf(i30));
                                        i39 = i26;
                                        i38 = i24;
                                        i37 = i25;
                                        zzrVar5 = zzrVar3;
                                        i34 = i11;
                                        i35 = i12;
                                    }
                                    unsafe2.putInt(obj4, j11, i30);
                                    i40 |= i49;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar3;
                                    i34 = i11;
                                    i35 = i12;
                                }
                                break;
                            case 15:
                                i24 = zzq;
                                i25 = i43;
                                j11 = j12;
                                i26 = i47;
                                bArr2 = bArr;
                                zzrVar3 = zzrVar;
                                if (i44 != 0) {
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    i36 = zzs.zzb(bArr2, i19, zzrVar3);
                                    i30 = zzai.zzm(zzrVar3.zzdz);
                                    unsafe2.putInt(obj4, j11, i30);
                                    i40 |= i49;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar3;
                                    i34 = i11;
                                    i35 = i12;
                                }
                            case 16:
                                i24 = zzq;
                                i25 = i43;
                                i26 = i47;
                                if (i44 != 0) {
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    bArr2 = bArr;
                                    int zzc3 = zzs.zzc(bArr2, i19, zzrVar);
                                    zzrVar3 = zzrVar;
                                    unsafe2.putLong(t10, j12, zzai.zzb(zzrVar.zzea));
                                    i40 |= i49;
                                    i36 = zzc3;
                                    i39 = i26;
                                    i38 = i24;
                                    i37 = i25;
                                    zzrVar5 = zzrVar3;
                                    i34 = i11;
                                    i35 = i12;
                                }
                            case 17:
                                if (i44 != 3) {
                                    i24 = zzq;
                                    i25 = i43;
                                    i26 = i47;
                                    i27 = i41;
                                    i28 = i19;
                                    i21 = i28;
                                    i22 = i24;
                                    unsafe = unsafe2;
                                    i41 = i27;
                                    i15 = i26;
                                    i20 = i25;
                                    i13 = i12;
                                    break;
                                } else {
                                    i36 = zzs.zzb(zzcoVar2.zzaf(zzq), bArr, i19, i11, (i43 << 3) | 4, zzrVar);
                                    unsafe2.putObject(obj4, j12, (i40 & i49) == 0 ? zzrVar.zzeb : zzbd.zzb(unsafe2.getObject(obj4, j12), zzrVar.zzeb));
                                    i40 |= i49;
                                    bArr2 = bArr;
                                    i34 = i11;
                                    i39 = i47;
                                    i38 = zzq;
                                    i37 = i43;
                                    i35 = i12;
                                    zzrVar5 = zzrVar;
                                }
                            default:
                                i24 = zzq;
                                i25 = i43;
                                i27 = i41;
                                i26 = i47;
                                i28 = i19;
                                i21 = i28;
                                i22 = i24;
                                unsafe = unsafe2;
                                i41 = i27;
                                i15 = i26;
                                i20 = i25;
                                i13 = i12;
                                break;
                        }
                    } else {
                        int i51 = i41;
                        int i52 = i19;
                        bArr2 = bArr;
                        zzr zzrVar6 = zzrVar5;
                        if (i46 != 27) {
                            i31 = i40;
                            if (i46 <= 49) {
                                i20 = i43;
                                i33 = i47;
                                i22 = zzq;
                                unsafe = unsafe2;
                                i36 = zzb((zzco<T>) t10, bArr, i52, i11, i47, i20, i44, zzq, i45, i46, j12, zzrVar);
                                if (i36 == i52) {
                                    i13 = i12;
                                    i21 = i36;
                                } else {
                                    zzcoVar2 = this;
                                    obj4 = t10;
                                    bArr2 = bArr;
                                    i37 = i20;
                                    i34 = i11;
                                    i35 = i12;
                                    zzrVar5 = zzrVar;
                                    i41 = i51;
                                    i39 = i33;
                                    i40 = i31;
                                    unsafe2 = unsafe;
                                    i38 = i22;
                                }
                            } else {
                                i20 = i43;
                                i32 = i52;
                                i33 = i47;
                                i22 = zzq;
                                unsafe = unsafe2;
                                if (i46 != 50) {
                                    i36 = zzb((zzco<T>) t10, bArr, i32, i11, i33, i20, i44, i45, i46, j12, i22, zzrVar);
                                    if (i36 != i32) {
                                        zzcoVar2 = this;
                                        obj4 = t10;
                                        i34 = i11;
                                        i35 = i12;
                                        i39 = i33;
                                        i37 = i20;
                                        i41 = i51;
                                        i40 = i31;
                                        unsafe2 = unsafe;
                                        i38 = i22;
                                        bArr2 = bArr;
                                        zzrVar5 = zzrVar;
                                    }
                                } else if (i44 == 2) {
                                    i36 = zzb((zzco<T>) t10, bArr, i32, i11, i22, j12, zzrVar);
                                    if (i36 != i32) {
                                        zzcoVar2 = this;
                                        obj4 = t10;
                                        bArr2 = bArr;
                                        i37 = i20;
                                        i34 = i11;
                                        i35 = i12;
                                        zzrVar5 = zzrVar;
                                        i41 = i51;
                                        i39 = i33;
                                        i40 = i31;
                                        unsafe2 = unsafe;
                                        i38 = i22;
                                    }
                                } else {
                                    i13 = i12;
                                    i21 = i32;
                                }
                                i13 = i12;
                                i21 = i36;
                            }
                        } else if (i44 == 2) {
                            zzbh zzbhVar = (zzbh) unsafe2.getObject(obj4, j12);
                            if (!zzbhVar.zzaa()) {
                                int size = zzbhVar.size();
                                zzbhVar = zzbhVar.zzh(size == 0 ? 10 : size << 1);
                                unsafe2.putObject(obj4, j12, zzbhVar);
                            }
                            i36 = zzs.zzb(zzcoVar2.zzaf(zzq), i47, bArr, i52, i11, zzbhVar, zzrVar);
                            i35 = i12;
                            i37 = i43;
                            i39 = i47;
                            i38 = zzq;
                            zzrVar5 = zzrVar6;
                            i41 = i51;
                            i40 = i40;
                            i34 = i11;
                        } else {
                            i31 = i40;
                            i20 = i43;
                            i32 = i52;
                            i33 = i47;
                            i22 = zzq;
                            unsafe = unsafe2;
                            i13 = i12;
                            i21 = i32;
                        }
                        i41 = i51;
                        i15 = i33;
                        i40 = i31;
                    }
                }
                if (i15 != i13 || i13 == 0) {
                    if (this.zzkx) {
                        zzrVar2 = zzrVar;
                        if (zzrVar2.zzec != zzap.zzao()) {
                            int i53 = i20;
                            if (zzrVar2.zzec.zzb(this.zzkw, i53) != null) {
                                zzbc.zzc zzcVar = (zzbc.zzc) t10;
                                zzcVar.zzbm();
                                zzav<Object> zzavVar = zzcVar.zzik;
                                throw new NoSuchMethodError();
                            }
                            i36 = zzs.zzb(i15, bArr, i21, i11, zzo(t10), zzrVar);
                            obj4 = t10;
                            i34 = i11;
                            i39 = i15;
                            zzcoVar2 = this;
                            zzrVar5 = zzrVar2;
                            i37 = i53;
                            unsafe2 = unsafe;
                            i38 = i22;
                            bArr2 = bArr;
                            i35 = i13;
                        } else {
                            obj2 = t10;
                            i23 = i20;
                        }
                    } else {
                        obj2 = t10;
                        i23 = i20;
                        zzrVar2 = zzrVar;
                    }
                    i36 = zzs.zzb(i15, bArr, i21, i11, zzo(t10), zzrVar);
                    i39 = i15;
                    zzcoVar2 = this;
                    zzrVar5 = zzrVar2;
                    i37 = i23;
                    obj4 = obj2;
                    unsafe2 = unsafe;
                    i38 = i22;
                    bArr2 = bArr;
                    i34 = i11;
                    i35 = i13;
                } else {
                    zzcoVar = this;
                    obj = t10;
                    i16 = i41;
                    i17 = -1;
                    i14 = i21;
                }
            } else {
                int i54 = i41;
                unsafe = unsafe2;
                i13 = i35;
                obj = obj4;
                zzcoVar = zzcoVar2;
                i14 = i36;
                i15 = i39;
                i16 = i54;
                i17 = -1;
            }
        }
    }

    private static int zzb(byte[] bArr, int i10, int i11, zzef zzefVar, Class<?> cls, zzr zzrVar) {
        int zzc;
        Object valueOf;
        Object valueOf2;
        Object valueOf3;
        int i12;
        long j10;
        switch (zzcn.zzfi[zzefVar.ordinal()]) {
            case 1:
                zzc = zzs.zzc(bArr, i10, zzrVar);
                valueOf = Boolean.valueOf(zzrVar.zzea != 0);
                zzrVar.zzeb = valueOf;
                return zzc;
            case 2:
                return zzs.zzf(bArr, i10, zzrVar);
            case 3:
                valueOf2 = Double.valueOf(zzs.zzd(bArr, i10));
                zzrVar.zzeb = valueOf2;
                return i10 + 8;
            case 4:
            case 5:
                valueOf3 = Integer.valueOf(zzs.zzb(bArr, i10));
                zzrVar.zzeb = valueOf3;
                return i10 + 4;
            case 6:
            case 7:
                valueOf2 = Long.valueOf(zzs.zzc(bArr, i10));
                zzrVar.zzeb = valueOf2;
                return i10 + 8;
            case 8:
                valueOf3 = Float.valueOf(zzs.zze(bArr, i10));
                zzrVar.zzeb = valueOf3;
                return i10 + 4;
            case 9:
            case 10:
            case 11:
                zzc = zzs.zzb(bArr, i10, zzrVar);
                i12 = zzrVar.zzdz;
                valueOf = Integer.valueOf(i12);
                zzrVar.zzeb = valueOf;
                return zzc;
            case 12:
            case 13:
                zzc = zzs.zzc(bArr, i10, zzrVar);
                j10 = zzrVar.zzea;
                valueOf = Long.valueOf(j10);
                zzrVar.zzeb = valueOf;
                return zzc;
            case 14:
                return zzs.zzb(zzcv.zzcq().zzf(cls), bArr, i10, i11, zzrVar);
            case 15:
                zzc = zzs.zzb(bArr, i10, zzrVar);
                i12 = zzai.zzm(zzrVar.zzdz);
                valueOf = Integer.valueOf(i12);
                zzrVar.zzeb = valueOf;
                return zzc;
            case 16:
                zzc = zzs.zzc(bArr, i10, zzrVar);
                j10 = zzai.zzb(zzrVar.zzea);
                valueOf = Long.valueOf(j10);
                zzrVar.zzeb = valueOf;
                return zzc;
            case 17:
                return zzs.zze(bArr, i10, zzrVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    static <T> zzco<T> zzb(Class<T> cls, zzci zzciVar, zzcs zzcsVar, zzbu zzbuVar, zzds<?, ?> zzdsVar, zzar<?> zzarVar, zzcd zzcdVar) {
        int i10;
        int charAt;
        int charAt2;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        char charAt3;
        int i17;
        char charAt4;
        int i18;
        char charAt5;
        int i19;
        char charAt6;
        int i20;
        char charAt7;
        int i21;
        char charAt8;
        int i22;
        char charAt9;
        int i23;
        char charAt10;
        int i24;
        int i25;
        boolean z10;
        int i26;
        zzcx zzcxVar;
        int objectFieldOffset;
        int i27;
        int i28;
        Class<?> cls2;
        String str;
        int i29;
        int i30;
        Field zzb;
        int i31;
        char charAt11;
        int i32;
        Field zzb2;
        Field zzb3;
        int i33;
        char charAt12;
        int i34;
        char charAt13;
        int i35;
        char charAt14;
        int i36;
        char charAt15;
        char charAt16;
        if (zzciVar instanceof zzcx) {
            zzcx zzcxVar2 = (zzcx) zzciVar;
            int i37 = 0;
            boolean z11 = zzcxVar2.zzcj() == zzbc.zze.zziu;
            String zzcr = zzcxVar2.zzcr();
            int length = zzcr.length();
            int charAt17 = zzcr.charAt(0);
            if (charAt17 >= 55296) {
                int i38 = charAt17 & 8191;
                int i39 = 1;
                int i40 = 13;
                while (true) {
                    i10 = i39 + 1;
                    charAt16 = zzcr.charAt(i39);
                    if (charAt16 < 55296) {
                        break;
                    }
                    i38 |= (charAt16 & 8191) << i40;
                    i40 += 13;
                    i39 = i10;
                }
                charAt17 = i38 | (charAt16 << i40);
            } else {
                i10 = 1;
            }
            int i41 = i10 + 1;
            int charAt18 = zzcr.charAt(i10);
            if (charAt18 >= 55296) {
                int i42 = charAt18 & 8191;
                int i43 = 13;
                while (true) {
                    i36 = i41 + 1;
                    charAt15 = zzcr.charAt(i41);
                    if (charAt15 < 55296) {
                        break;
                    }
                    i42 |= (charAt15 & 8191) << i43;
                    i43 += 13;
                    i41 = i36;
                }
                charAt18 = i42 | (charAt15 << i43);
                i41 = i36;
            }
            if (charAt18 == 0) {
                iArr = zzkq;
                i15 = 0;
                i12 = 0;
                charAt = 0;
                i13 = 0;
                charAt2 = 0;
                i14 = 0;
            } else {
                int i44 = i41 + 1;
                int charAt19 = zzcr.charAt(i41);
                if (charAt19 >= 55296) {
                    int i45 = charAt19 & 8191;
                    int i46 = 13;
                    while (true) {
                        i23 = i44 + 1;
                        charAt10 = zzcr.charAt(i44);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i45 |= (charAt10 & 8191) << i46;
                        i46 += 13;
                        i44 = i23;
                    }
                    charAt19 = i45 | (charAt10 << i46);
                    i44 = i23;
                }
                int i47 = i44 + 1;
                int charAt20 = zzcr.charAt(i44);
                if (charAt20 >= 55296) {
                    int i48 = charAt20 & 8191;
                    int i49 = 13;
                    while (true) {
                        i22 = i47 + 1;
                        charAt9 = zzcr.charAt(i47);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i48 |= (charAt9 & 8191) << i49;
                        i49 += 13;
                        i47 = i22;
                    }
                    charAt20 = i48 | (charAt9 << i49);
                    i47 = i22;
                }
                int i50 = i47 + 1;
                charAt = zzcr.charAt(i47);
                if (charAt >= 55296) {
                    int i51 = charAt & 8191;
                    int i52 = 13;
                    while (true) {
                        i21 = i50 + 1;
                        charAt8 = zzcr.charAt(i50);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i51 |= (charAt8 & 8191) << i52;
                        i52 += 13;
                        i50 = i21;
                    }
                    charAt = i51 | (charAt8 << i52);
                    i50 = i21;
                }
                int i53 = i50 + 1;
                int charAt21 = zzcr.charAt(i50);
                if (charAt21 >= 55296) {
                    int i54 = charAt21 & 8191;
                    int i55 = 13;
                    while (true) {
                        i20 = i53 + 1;
                        charAt7 = zzcr.charAt(i53);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i54 |= (charAt7 & 8191) << i55;
                        i55 += 13;
                        i53 = i20;
                    }
                    charAt21 = i54 | (charAt7 << i55);
                    i53 = i20;
                }
                int i56 = i53 + 1;
                charAt2 = zzcr.charAt(i53);
                if (charAt2 >= 55296) {
                    int i57 = charAt2 & 8191;
                    int i58 = 13;
                    while (true) {
                        i19 = i56 + 1;
                        charAt6 = zzcr.charAt(i56);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i57 |= (charAt6 & 8191) << i58;
                        i58 += 13;
                        i56 = i19;
                    }
                    charAt2 = i57 | (charAt6 << i58);
                    i56 = i19;
                }
                int i59 = i56 + 1;
                int charAt22 = zzcr.charAt(i56);
                if (charAt22 >= 55296) {
                    int i60 = charAt22 & 8191;
                    int i61 = 13;
                    while (true) {
                        i18 = i59 + 1;
                        charAt5 = zzcr.charAt(i59);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i60 |= (charAt5 & 8191) << i61;
                        i61 += 13;
                        i59 = i18;
                    }
                    charAt22 = i60 | (charAt5 << i61);
                    i59 = i18;
                }
                int i62 = i59 + 1;
                int charAt23 = zzcr.charAt(i59);
                if (charAt23 >= 55296) {
                    int i63 = charAt23 & 8191;
                    int i64 = i62;
                    int i65 = 13;
                    while (true) {
                        i17 = i64 + 1;
                        charAt4 = zzcr.charAt(i64);
                        if (charAt4 < 55296) {
                            break;
                        }
                        i63 |= (charAt4 & 8191) << i65;
                        i65 += 13;
                        i64 = i17;
                    }
                    charAt23 = i63 | (charAt4 << i65);
                    i11 = i17;
                } else {
                    i11 = i62;
                }
                int i66 = i11 + 1;
                int charAt24 = zzcr.charAt(i11);
                if (charAt24 >= 55296) {
                    int i67 = charAt24 & 8191;
                    int i68 = i66;
                    int i69 = 13;
                    while (true) {
                        i16 = i68 + 1;
                        charAt3 = zzcr.charAt(i68);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i67 |= (charAt3 & 8191) << i69;
                        i69 += 13;
                        i68 = i16;
                    }
                    charAt24 = i67 | (charAt3 << i69);
                    i66 = i16;
                }
                int[] iArr2 = new int[charAt24 + charAt22 + charAt23];
                int i70 = (charAt19 << 1) + charAt20;
                i12 = charAt21;
                i13 = i70;
                i14 = charAt24;
                i37 = charAt19;
                i41 = i66;
                int i71 = charAt22;
                iArr = iArr2;
                i15 = i71;
            }
            Unsafe unsafe = zzkr;
            Object[] zzcs = zzcxVar2.zzcs();
            Class<?> cls3 = zzcxVar2.zzcl().getClass();
            int i72 = i41;
            int[] iArr3 = new int[charAt2 * 3];
            Object[] objArr = new Object[charAt2 << 1];
            int i73 = i14 + i15;
            int i74 = i14;
            int i75 = i72;
            int i76 = i73;
            int i77 = 0;
            int i78 = 0;
            while (i75 < length) {
                int i79 = i75 + 1;
                int charAt25 = zzcr.charAt(i75);
                int i80 = length;
                if (charAt25 >= 55296) {
                    int i81 = charAt25 & 8191;
                    int i82 = i79;
                    int i83 = 13;
                    while (true) {
                        i35 = i82 + 1;
                        charAt14 = zzcr.charAt(i82);
                        i24 = i14;
                        if (charAt14 < 55296) {
                            break;
                        }
                        i81 |= (charAt14 & 8191) << i83;
                        i83 += 13;
                        i82 = i35;
                        i14 = i24;
                    }
                    charAt25 = i81 | (charAt14 << i83);
                    i25 = i35;
                } else {
                    i24 = i14;
                    i25 = i79;
                }
                int i84 = i25 + 1;
                int charAt26 = zzcr.charAt(i25);
                if (charAt26 >= 55296) {
                    int i85 = charAt26 & 8191;
                    int i86 = i84;
                    int i87 = 13;
                    while (true) {
                        i34 = i86 + 1;
                        charAt13 = zzcr.charAt(i86);
                        z10 = z11;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i85 |= (charAt13 & 8191) << i87;
                        i87 += 13;
                        i86 = i34;
                        z11 = z10;
                    }
                    charAt26 = i85 | (charAt13 << i87);
                    i26 = i34;
                } else {
                    z10 = z11;
                    i26 = i84;
                }
                int i88 = charAt26 & j3.f23711c;
                int i89 = i12;
                if ((charAt26 & 1024) != 0) {
                    iArr[i77] = i78;
                    i77++;
                }
                int i90 = charAt;
                if (i88 >= 51) {
                    int i91 = i26 + 1;
                    int charAt27 = zzcr.charAt(i26);
                    char c10 = 55296;
                    if (charAt27 >= 55296) {
                        int i92 = charAt27 & 8191;
                        int i93 = 13;
                        while (true) {
                            i33 = i91 + 1;
                            charAt12 = zzcr.charAt(i91);
                            if (charAt12 < c10) {
                                break;
                            }
                            i92 |= (charAt12 & 8191) << i93;
                            i93 += 13;
                            i91 = i33;
                            c10 = 55296;
                        }
                        charAt27 = i92 | (charAt12 << i93);
                        i91 = i33;
                    }
                    int i94 = i88 - 51;
                    int i95 = i91;
                    if (i94 == 9 || i94 == 17) {
                        objArr[((i78 / 3) << 1) + 1] = zzcs[i13];
                        i13++;
                    } else if (i94 == 12 && (charAt17 & 1) == 1) {
                        objArr[((i78 / 3) << 1) + 1] = zzcs[i13];
                        i13++;
                    }
                    int i96 = charAt27 << 1;
                    Object obj = zzcs[i96];
                    if (obj instanceof Field) {
                        zzb2 = (Field) obj;
                    } else {
                        zzb2 = zzb(cls3, (String) obj);
                        zzcs[i96] = zzb2;
                    }
                    zzcxVar = zzcxVar2;
                    String str2 = zzcr;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzb2);
                    int i97 = i96 + 1;
                    Object obj2 = zzcs[i97];
                    if (obj2 instanceof Field) {
                        zzb3 = (Field) obj2;
                    } else {
                        zzb3 = zzb(cls3, (String) obj2);
                        zzcs[i97] = zzb3;
                    }
                    cls2 = cls3;
                    i27 = i13;
                    i26 = i95;
                    str = str2;
                    i30 = 0;
                    i29 = (int) unsafe.objectFieldOffset(zzb3);
                    i28 = i37;
                } else {
                    zzcxVar = zzcxVar2;
                    String str3 = zzcr;
                    int i98 = i13 + 1;
                    Field zzb4 = zzb(cls3, (String) zzcs[i13]);
                    if (i88 == 9 || i88 == 17) {
                        objArr[((i78 / 3) << 1) + 1] = zzb4.getType();
                    } else {
                        if (i88 == 27 || i88 == 49) {
                            i32 = i13 + 2;
                            objArr[((i78 / 3) << 1) + 1] = zzcs[i98];
                        } else if (i88 == 12 || i88 == 30 || i88 == 44) {
                            if ((charAt17 & 1) == 1) {
                                i32 = i13 + 2;
                                objArr[((i78 / 3) << 1) + 1] = zzcs[i98];
                            }
                        } else if (i88 == 50) {
                            int i99 = i74 + 1;
                            iArr[i74] = i78;
                            int i100 = (i78 / 3) << 1;
                            int i101 = i13 + 2;
                            objArr[i100] = zzcs[i98];
                            if ((charAt26 & 2048) != 0) {
                                i98 = i13 + 3;
                                objArr[i100 + 1] = zzcs[i101];
                                i74 = i99;
                            } else {
                                i74 = i99;
                                i98 = i101;
                            }
                        }
                        i98 = i32;
                    }
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzb4);
                    if ((charAt17 & 1) != 1 || i88 > 17) {
                        i27 = i98;
                        i28 = i37;
                        cls2 = cls3;
                        str = str3;
                        i29 = 0;
                        i30 = 0;
                    } else {
                        int i102 = i26 + 1;
                        str = str3;
                        int charAt28 = str.charAt(i26);
                        if (charAt28 >= 55296) {
                            int i103 = charAt28 & 8191;
                            int i104 = 13;
                            while (true) {
                                i31 = i102 + 1;
                                charAt11 = str.charAt(i102);
                                if (charAt11 < 55296) {
                                    break;
                                }
                                i103 |= (charAt11 & 8191) << i104;
                                i104 += 13;
                                i102 = i31;
                            }
                            charAt28 = i103 | (charAt11 << i104);
                            i102 = i31;
                        }
                        int i105 = (i37 << 1) + (charAt28 / 32);
                        Object obj3 = zzcs[i105];
                        i27 = i98;
                        if (obj3 instanceof Field) {
                            zzb = (Field) obj3;
                        } else {
                            zzb = zzb(cls3, (String) obj3);
                            zzcs[i105] = zzb;
                        }
                        i28 = i37;
                        cls2 = cls3;
                        i29 = (int) unsafe.objectFieldOffset(zzb);
                        i30 = charAt28 % 32;
                        i26 = i102;
                    }
                    if (i88 >= 18 && i88 <= 49) {
                        iArr[i76] = objectFieldOffset;
                        i76++;
                    }
                }
                int i106 = i78 + 1;
                iArr3[i78] = charAt25;
                int i107 = i78 + 2;
                iArr3[i106] = objectFieldOffset | ((charAt26 & 256) != 0 ? 268435456 : 0) | ((charAt26 & 512) != 0 ? 536870912 : 0) | (i88 << 20);
                i78 += 3;
                iArr3[i107] = (i30 << 20) | i29;
                i37 = i28;
                zzcr = str;
                i75 = i26;
                cls3 = cls2;
                i12 = i89;
                length = i80;
                i14 = i24;
                z11 = z10;
                charAt = i90;
                i13 = i27;
                zzcxVar2 = zzcxVar;
            }
            return new zzco<>(iArr3, objArr, charAt, i12, zzcxVar2.zzcl(), z11, false, iArr, i14, i73, zzcsVar, zzbuVar, zzdsVar, zzarVar, zzcdVar);
        }
        ((zzdl) zzciVar).zzcj();
        int i108 = zzbc.zze.zzil;
        throw new NoSuchMethodError();
    }

    private final <K, V, UT, UB> UB zzb(int i10, int i11, Map<K, V> map, zzbf zzbfVar, UB ub2, zzds<UT, UB> zzdsVar) {
        zzcb<?, ?> zzl = this.zzli.zzl(zzag(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzbfVar.zzad(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = zzdsVar.zzdk();
                }
                zzae zzk = zzw.zzk(zzcc.zzb(zzl, next.getKey(), next.getValue()));
                try {
                    zzcc.zzb(zzk.zzai(), zzl, next.getKey(), next.getValue());
                    zzdsVar.zzb((zzds<UT, UB>) ub2, i11, zzk.zzah());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    private static Field zzb(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(arrays).length());
            sb2.append("Field ");
            sb2.append(str);
            sb2.append(" for ");
            sb2.append(name);
            sb2.append(" not found. Known fields are ");
            sb2.append(arrays);
            throw new RuntimeException(sb2.toString());
        }
    }

    private static void zzb(int i10, Object obj, zzel zzelVar) {
        if (obj instanceof String) {
            zzelVar.zzb(i10, (String) obj);
        } else {
            zzelVar.zzb(i10, (zzw) obj);
        }
    }

    private static <UT, UB> void zzb(zzds<UT, UB> zzdsVar, T t10, zzel zzelVar) {
        zzdsVar.zzb(zzdsVar.zzr(t10), zzelVar);
    }

    private final <K, V> void zzb(zzel zzelVar, int i10, Object obj, int i11) {
        if (obj != null) {
            zzelVar.zzb(i10, this.zzli.zzl(zzag(i11)), this.zzli.zzh(obj));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x098a  */
    @Override // com.google.android.gms.internal.places.zzda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzb(T t10, zzel zzelVar) {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, ?> entry;
        int length;
        int i10;
        double zzo;
        float zzn;
        long zzl;
        long zzl2;
        int zzk;
        long zzl3;
        int zzk2;
        boolean zzm;
        int zzk3;
        int zzk4;
        int zzk5;
        long zzl4;
        int zzk6;
        long zzl5;
        Iterator<Map.Entry<?, Object>> it2;
        Map.Entry<?, ?> entry2;
        int length2;
        double zzo2;
        float zzn2;
        long zzl6;
        long zzl7;
        int zzk7;
        long zzl8;
        int zzk8;
        boolean zzm2;
        int zzk9;
        int zzk10;
        int zzk11;
        long zzl9;
        int zzk12;
        long zzl10;
        if (zzelVar.zzam() == zzbc.zze.zzix) {
            zzb(this.zzlg, t10, zzelVar);
            if (this.zzkx) {
                zzav<?> zzb = this.zzlh.zzb(t10);
                if (!zzb.zzfj.isEmpty()) {
                    it2 = zzb.descendingIterator();
                    entry2 = (Map.Entry) it2.next();
                    for (length2 = this.zzks.length - 3; length2 >= 0; length2 -= 3) {
                        int zzai = zzai(length2);
                        int i11 = this.zzks[length2];
                        while (entry2 != null && this.zzlh.zzb(entry2) > i11) {
                            this.zzlh.zzb(zzelVar, entry2);
                            entry2 = it2.hasNext() ? (Map.Entry) it2.next() : null;
                        }
                        switch ((zzai & 267386880) >>> 20) {
                            case 0:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzo2 = zzdy.zzo(t10, zzai & 1048575);
                                    zzelVar.zzb(i11, zzo2);
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzn2 = zzdy.zzn(t10, zzai & 1048575);
                                    zzelVar.zzb(i11, zzn2);
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzl6 = zzdy.zzl(t10, zzai & 1048575);
                                    zzelVar.zzj(i11, zzl6);
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzl7 = zzdy.zzl(t10, zzai & 1048575);
                                    zzelVar.zzb(i11, zzl7);
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzk7 = zzdy.zzk(t10, zzai & 1048575);
                                    zzelVar.zzd(i11, zzk7);
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzl8 = zzdy.zzl(t10, zzai & 1048575);
                                    zzelVar.zzd(i11, zzl8);
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzk8 = zzdy.zzk(t10, zzai & 1048575);
                                    zzelVar.zzg(i11, zzk8);
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzm2 = zzdy.zzm(t10, zzai & 1048575);
                                    zzelVar.zzc(i11, zzm2);
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (!zzb((zzco<T>) t10, length2)) {
                                    break;
                                }
                                zzb(i11, zzdy.zzp(t10, zzai & 1048575), zzelVar);
                                break;
                            case 9:
                                if (!zzb((zzco<T>) t10, length2)) {
                                    break;
                                }
                                zzelVar.zzb(i11, zzdy.zzp(t10, zzai & 1048575), zzaf(length2));
                                break;
                            case 10:
                                if (!zzb((zzco<T>) t10, length2)) {
                                    break;
                                }
                                zzelVar.zzb(i11, (zzw) zzdy.zzp(t10, zzai & 1048575));
                                break;
                            case 11:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzk9 = zzdy.zzk(t10, zzai & 1048575);
                                    zzelVar.zze(i11, zzk9);
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzk10 = zzdy.zzk(t10, zzai & 1048575);
                                    zzelVar.zzo(i11, zzk10);
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzk11 = zzdy.zzk(t10, zzai & 1048575);
                                    zzelVar.zzn(i11, zzk11);
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzl9 = zzdy.zzl(t10, zzai & 1048575);
                                    zzelVar.zzk(i11, zzl9);
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzk12 = zzdy.zzk(t10, zzai & 1048575);
                                    zzelVar.zzf(i11, zzk12);
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zzb((zzco<T>) t10, length2)) {
                                    zzl10 = zzdy.zzl(t10, zzai & 1048575);
                                    zzelVar.zzc(i11, zzl10);
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (!zzb((zzco<T>) t10, length2)) {
                                    break;
                                }
                                zzelVar.zzc(i11, zzdy.zzp(t10, zzai & 1048575), zzaf(length2));
                                break;
                            case 18:
                                zzdc.zzb(this.zzks[length2], (List<Double>) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 19:
                                zzdc.zzc(this.zzks[length2], (List<Float>) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 20:
                                zzdc.zzd(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 21:
                                zzdc.zze(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 22:
                                zzdc.zzi(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 23:
                                zzdc.zzg(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 24:
                                zzdc.zzl(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case Place.TYPE_CLOTHING_STORE /* 25 */:
                                zzdc.zzo(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                                zzdc.zzb(this.zzks[length2], (List<String>) zzdy.zzp(t10, zzai & 1048575), zzelVar);
                                break;
                            case Place.TYPE_COURTHOUSE /* 27 */:
                                zzdc.zzb(this.zzks[length2], (List<?>) zzdy.zzp(t10, zzai & 1048575), zzelVar, zzaf(length2));
                                break;
                            case Place.TYPE_DENTIST /* 28 */:
                                zzdc.zzc(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar);
                                break;
                            case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                                zzdc.zzj(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case Place.TYPE_DOCTOR /* 30 */:
                                zzdc.zzn(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case Place.TYPE_ELECTRICIAN /* 31 */:
                                zzdc.zzm(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 32:
                                zzdc.zzh(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 33:
                                zzdc.zzk(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 34:
                                zzdc.zzf(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, false);
                                break;
                            case 35:
                                zzdc.zzb(this.zzks[length2], (List<Double>) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_FIRE_STATION /* 36 */:
                                zzdc.zzc(this.zzks[length2], (List<Float>) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_FLORIST /* 37 */:
                                zzdc.zzd(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_FOOD /* 38 */:
                                zzdc.zze(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_FUNERAL_HOME /* 39 */:
                                zzdc.zzi(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_FURNITURE_STORE /* 40 */:
                                zzdc.zzg(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_GAS_STATION /* 41 */:
                                zzdc.zzl(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                                zzdc.zzo(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                                zzdc.zzj(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_GYM /* 44 */:
                                zzdc.zzn(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_HAIR_CARE /* 45 */:
                                zzdc.zzm(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_HARDWARE_STORE /* 46 */:
                                zzdc.zzh(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_HEALTH /* 47 */:
                                zzdc.zzk(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case 48:
                                zzdc.zzf(this.zzks[length2], (List) zzdy.zzp(t10, zzai & 1048575), zzelVar, true);
                                break;
                            case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                                zzdc.zzc(this.zzks[length2], (List<?>) zzdy.zzp(t10, zzai & 1048575), zzelVar, zzaf(length2));
                                break;
                            case Place.TYPE_HOSPITAL /* 50 */:
                                zzb(zzelVar, i11, zzdy.zzp(t10, zzai & 1048575), length2);
                                break;
                            case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzo2 = zzf(t10, zzai & 1048575);
                                    zzelVar.zzb(i11, zzo2);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_JEWELRY_STORE /* 52 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzn2 = zzg(t10, zzai & 1048575);
                                    zzelVar.zzb(i11, zzn2);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LAUNDRY /* 53 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzl6 = zzi(t10, zzai & 1048575);
                                    zzelVar.zzj(i11, zzl6);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LAWYER /* 54 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzl7 = zzi(t10, zzai & 1048575);
                                    zzelVar.zzb(i11, zzl7);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LIBRARY /* 55 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzk7 = zzh(t10, zzai & 1048575);
                                    zzelVar.zzd(i11, zzk7);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LIQUOR_STORE /* 56 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzl8 = zzi(t10, zzai & 1048575);
                                    zzelVar.zzd(i11, zzl8);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzk8 = zzh(t10, zzai & 1048575);
                                    zzelVar.zzg(i11, zzk8);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LOCKSMITH /* 58 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzm2 = zzj(t10, zzai & 1048575);
                                    zzelVar.zzc(i11, zzm2);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_LODGING /* 59 */:
                                if (!zzb((zzco<T>) t10, i11, length2)) {
                                    break;
                                }
                                zzb(i11, zzdy.zzp(t10, zzai & 1048575), zzelVar);
                                break;
                            case Place.TYPE_MEAL_DELIVERY /* 60 */:
                                if (!zzb((zzco<T>) t10, i11, length2)) {
                                    break;
                                }
                                zzelVar.zzb(i11, zzdy.zzp(t10, zzai & 1048575), zzaf(length2));
                                break;
                            case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                                if (!zzb((zzco<T>) t10, i11, length2)) {
                                    break;
                                }
                                zzelVar.zzb(i11, (zzw) zzdy.zzp(t10, zzai & 1048575));
                                break;
                            case Place.TYPE_MOSQUE /* 62 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzk9 = zzh(t10, zzai & 1048575);
                                    zzelVar.zze(i11, zzk9);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_MOVIE_RENTAL /* 63 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzk10 = zzh(t10, zzai & 1048575);
                                    zzelVar.zzo(i11, zzk10);
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzk11 = zzh(t10, zzai & 1048575);
                                    zzelVar.zzn(i11, zzk11);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_MOVING_COMPANY /* 65 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzl9 = zzi(t10, zzai & 1048575);
                                    zzelVar.zzk(i11, zzl9);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_MUSEUM /* 66 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzk12 = zzh(t10, zzai & 1048575);
                                    zzelVar.zzf(i11, zzk12);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_NIGHT_CLUB /* 67 */:
                                if (zzb((zzco<T>) t10, i11, length2)) {
                                    zzl10 = zzi(t10, zzai & 1048575);
                                    zzelVar.zzc(i11, zzl10);
                                    break;
                                } else {
                                    break;
                                }
                            case Place.TYPE_PAINTER /* 68 */:
                                if (!zzb((zzco<T>) t10, i11, length2)) {
                                    break;
                                }
                                zzelVar.zzc(i11, zzdy.zzp(t10, zzai & 1048575), zzaf(length2));
                                break;
                        }
                    }
                    while (entry2 != null) {
                        this.zzlh.zzb(zzelVar, entry2);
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
        if (!this.zzkz) {
            zzc((zzco<T>) t10, zzelVar);
            return;
        }
        if (this.zzkx) {
            zzav<?> zzb2 = this.zzlh.zzb(t10);
            if (!zzb2.zzfj.isEmpty()) {
                it = zzb2.iterator();
                entry = (Map.Entry) it.next();
                length = this.zzks.length;
                for (i10 = 0; i10 < length; i10 += 3) {
                    int zzai2 = zzai(i10);
                    int i12 = this.zzks[i10];
                    while (entry != null && this.zzlh.zzb(entry) <= i12) {
                        this.zzlh.zzb(zzelVar, entry);
                        entry = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    switch ((zzai2 & 267386880) >>> 20) {
                        case 0:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzo = zzdy.zzo(t10, zzai2 & 1048575);
                                zzelVar.zzb(i12, zzo);
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzn = zzdy.zzn(t10, zzai2 & 1048575);
                                zzelVar.zzb(i12, zzn);
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzl = zzdy.zzl(t10, zzai2 & 1048575);
                                zzelVar.zzj(i12, zzl);
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzl2 = zzdy.zzl(t10, zzai2 & 1048575);
                                zzelVar.zzb(i12, zzl2);
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzk = zzdy.zzk(t10, zzai2 & 1048575);
                                zzelVar.zzd(i12, zzk);
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzl3 = zzdy.zzl(t10, zzai2 & 1048575);
                                zzelVar.zzd(i12, zzl3);
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzk2 = zzdy.zzk(t10, zzai2 & 1048575);
                                zzelVar.zzg(i12, zzk2);
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzm = zzdy.zzm(t10, zzai2 & 1048575);
                                zzelVar.zzc(i12, zzm);
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if (!zzb((zzco<T>) t10, i10)) {
                                break;
                            }
                            zzb(i12, zzdy.zzp(t10, zzai2 & 1048575), zzelVar);
                            break;
                        case 9:
                            if (!zzb((zzco<T>) t10, i10)) {
                                break;
                            }
                            zzelVar.zzb(i12, zzdy.zzp(t10, zzai2 & 1048575), zzaf(i10));
                            break;
                        case 10:
                            if (!zzb((zzco<T>) t10, i10)) {
                                break;
                            }
                            zzelVar.zzb(i12, (zzw) zzdy.zzp(t10, zzai2 & 1048575));
                            break;
                        case 11:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzk3 = zzdy.zzk(t10, zzai2 & 1048575);
                                zzelVar.zze(i12, zzk3);
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzk4 = zzdy.zzk(t10, zzai2 & 1048575);
                                zzelVar.zzo(i12, zzk4);
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzk5 = zzdy.zzk(t10, zzai2 & 1048575);
                                zzelVar.zzn(i12, zzk5);
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzl4 = zzdy.zzl(t10, zzai2 & 1048575);
                                zzelVar.zzk(i12, zzl4);
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzk6 = zzdy.zzk(t10, zzai2 & 1048575);
                                zzelVar.zzf(i12, zzk6);
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if (zzb((zzco<T>) t10, i10)) {
                                zzl5 = zzdy.zzl(t10, zzai2 & 1048575);
                                zzelVar.zzc(i12, zzl5);
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if (!zzb((zzco<T>) t10, i10)) {
                                break;
                            }
                            zzelVar.zzc(i12, zzdy.zzp(t10, zzai2 & 1048575), zzaf(i10));
                            break;
                        case 18:
                            zzdc.zzb(this.zzks[i10], (List<Double>) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 19:
                            zzdc.zzc(this.zzks[i10], (List<Float>) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 20:
                            zzdc.zzd(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 21:
                            zzdc.zze(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 22:
                            zzdc.zzi(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 23:
                            zzdc.zzg(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 24:
                            zzdc.zzl(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case Place.TYPE_CLOTHING_STORE /* 25 */:
                            zzdc.zzo(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                            zzdc.zzb(this.zzks[i10], (List<String>) zzdy.zzp(t10, zzai2 & 1048575), zzelVar);
                            break;
                        case Place.TYPE_COURTHOUSE /* 27 */:
                            zzdc.zzb(this.zzks[i10], (List<?>) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, zzaf(i10));
                            break;
                        case Place.TYPE_DENTIST /* 28 */:
                            zzdc.zzc(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar);
                            break;
                        case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                            zzdc.zzj(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case Place.TYPE_DOCTOR /* 30 */:
                            zzdc.zzn(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case Place.TYPE_ELECTRICIAN /* 31 */:
                            zzdc.zzm(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 32:
                            zzdc.zzh(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 33:
                            zzdc.zzk(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 34:
                            zzdc.zzf(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, false);
                            break;
                        case 35:
                            zzdc.zzb(this.zzks[i10], (List<Double>) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_FIRE_STATION /* 36 */:
                            zzdc.zzc(this.zzks[i10], (List<Float>) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_FLORIST /* 37 */:
                            zzdc.zzd(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_FOOD /* 38 */:
                            zzdc.zze(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_FUNERAL_HOME /* 39 */:
                            zzdc.zzi(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_FURNITURE_STORE /* 40 */:
                            zzdc.zzg(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_GAS_STATION /* 41 */:
                            zzdc.zzl(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                            zzdc.zzo(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                            zzdc.zzj(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_GYM /* 44 */:
                            zzdc.zzn(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_HAIR_CARE /* 45 */:
                            zzdc.zzm(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_HARDWARE_STORE /* 46 */:
                            zzdc.zzh(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_HEALTH /* 47 */:
                            zzdc.zzk(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case 48:
                            zzdc.zzf(this.zzks[i10], (List) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, true);
                            break;
                        case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                            zzdc.zzc(this.zzks[i10], (List<?>) zzdy.zzp(t10, zzai2 & 1048575), zzelVar, zzaf(i10));
                            break;
                        case Place.TYPE_HOSPITAL /* 50 */:
                            zzb(zzelVar, i12, zzdy.zzp(t10, zzai2 & 1048575), i10);
                            break;
                        case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzo = zzf(t10, zzai2 & 1048575);
                                zzelVar.zzb(i12, zzo);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_JEWELRY_STORE /* 52 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzn = zzg(t10, zzai2 & 1048575);
                                zzelVar.zzb(i12, zzn);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LAUNDRY /* 53 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzl = zzi(t10, zzai2 & 1048575);
                                zzelVar.zzj(i12, zzl);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LAWYER /* 54 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzl2 = zzi(t10, zzai2 & 1048575);
                                zzelVar.zzb(i12, zzl2);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LIBRARY /* 55 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzk = zzh(t10, zzai2 & 1048575);
                                zzelVar.zzd(i12, zzk);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LIQUOR_STORE /* 56 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzl3 = zzi(t10, zzai2 & 1048575);
                                zzelVar.zzd(i12, zzl3);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzk2 = zzh(t10, zzai2 & 1048575);
                                zzelVar.zzg(i12, zzk2);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LOCKSMITH /* 58 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzm = zzj(t10, zzai2 & 1048575);
                                zzelVar.zzc(i12, zzm);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_LODGING /* 59 */:
                            if (!zzb((zzco<T>) t10, i12, i10)) {
                                break;
                            }
                            zzb(i12, zzdy.zzp(t10, zzai2 & 1048575), zzelVar);
                            break;
                        case Place.TYPE_MEAL_DELIVERY /* 60 */:
                            if (!zzb((zzco<T>) t10, i12, i10)) {
                                break;
                            }
                            zzelVar.zzb(i12, zzdy.zzp(t10, zzai2 & 1048575), zzaf(i10));
                            break;
                        case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                            if (!zzb((zzco<T>) t10, i12, i10)) {
                                break;
                            }
                            zzelVar.zzb(i12, (zzw) zzdy.zzp(t10, zzai2 & 1048575));
                            break;
                        case Place.TYPE_MOSQUE /* 62 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzk3 = zzh(t10, zzai2 & 1048575);
                                zzelVar.zze(i12, zzk3);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_MOVIE_RENTAL /* 63 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzk4 = zzh(t10, zzai2 & 1048575);
                                zzelVar.zzo(i12, zzk4);
                                break;
                            } else {
                                break;
                            }
                        case 64:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzk5 = zzh(t10, zzai2 & 1048575);
                                zzelVar.zzn(i12, zzk5);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_MOVING_COMPANY /* 65 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzl4 = zzi(t10, zzai2 & 1048575);
                                zzelVar.zzk(i12, zzl4);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_MUSEUM /* 66 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzk6 = zzh(t10, zzai2 & 1048575);
                                zzelVar.zzf(i12, zzk6);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_NIGHT_CLUB /* 67 */:
                            if (zzb((zzco<T>) t10, i12, i10)) {
                                zzl5 = zzi(t10, zzai2 & 1048575);
                                zzelVar.zzc(i12, zzl5);
                                break;
                            } else {
                                break;
                            }
                        case Place.TYPE_PAINTER /* 68 */:
                            if (!zzb((zzco<T>) t10, i12, i10)) {
                                break;
                            }
                            zzelVar.zzc(i12, zzdy.zzp(t10, zzai2 & 1048575), zzaf(i10));
                            break;
                    }
                }
                while (entry != null) {
                    this.zzlh.zzb(zzelVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                zzb(this.zzlg, t10, zzelVar);
            }
        }
        it = null;
        entry = null;
        length = this.zzks.length;
        while (i10 < length) {
        }
        while (entry != null) {
        }
        zzb(this.zzlg, t10, zzelVar);
    }

    private final void zzb(T t10, T t11, int i10) {
        long zzai = zzai(i10) & 1048575;
        if (zzb((zzco<T>) t11, i10)) {
            Object zzp = zzdy.zzp(t10, zzai);
            Object zzp2 = zzdy.zzp(t11, zzai);
            if (zzp != null && zzp2 != null) {
                zzdy.zzb(t10, zzai, zzbd.zzb(zzp, zzp2));
                zzc((zzco<T>) t10, i10);
            } else if (zzp2 != null) {
                zzdy.zzb(t10, zzai, zzp2);
                zzc((zzco<T>) t10, i10);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0207, code lost:
    
        if (r0 == r15) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0224, code lost:
    
        if (r0 == r15) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00aa, code lost:
    
        if (r6 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ac, code lost:
    
        r0 = com.google.android.gms.internal.places.zzs.zzb(r12, r8, r11);
        r1 = r11.zzdz;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0128, code lost:
    
        if (r6 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01c6, code lost:
    
        if (r0 == r15) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c8, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0062. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    @Override // com.google.android.gms.internal.places.zzda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzb(T t10, byte[] bArr, int i10, int i11, zzr zzrVar) {
        byte b10;
        int i12;
        int i13;
        int i14;
        int i15;
        Unsafe unsafe;
        int i16;
        int i17;
        long j10;
        int zzc;
        long j11;
        Unsafe unsafe2;
        T t11;
        long j12;
        long j13;
        Object zzb;
        zzco<T> zzcoVar = this;
        T t12 = t10;
        byte[] bArr2 = bArr;
        int i18 = i11;
        zzr zzrVar2 = zzrVar;
        if (!zzcoVar.zzkz) {
            zzb((zzco<T>) t10, bArr, i10, i11, 0, zzrVar);
            return;
        }
        Unsafe unsafe3 = zzkr;
        int i19 = -1;
        int i20 = i10;
        int i21 = -1;
        int i22 = 0;
        while (i20 < i18) {
            int i23 = i20 + 1;
            byte b11 = bArr2[i20];
            if (b11 < 0) {
                i12 = zzs.zzb(b11, bArr2, i23, zzrVar2);
                b10 = zzrVar2.zzdz;
            } else {
                b10 = b11;
                i12 = i23;
            }
            int i24 = b10 >>> 3;
            int i25 = b10 & 7;
            int zzq = i24 > i21 ? zzcoVar.zzq(i24, i22 / 3) : zzcoVar.zzak(i24);
            if (zzq == i19) {
                i14 = i24;
                i16 = i12;
                unsafe = unsafe3;
                i13 = 0;
            } else {
                int i26 = zzcoVar.zzks[zzq + 1];
                int i27 = (267386880 & i26) >>> 20;
                long j14 = 1048575 & i26;
                if (i27 <= 17) {
                    switch (i27) {
                        case 0:
                            i17 = zzq;
                            if (i25 == 1) {
                                zzdy.zzb(t12, j14, zzs.zzd(bArr2, i12));
                                i20 = i12 + 8;
                                i21 = i24;
                                i22 = i17;
                                break;
                            }
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            i13 = i17;
                            break;
                        case 1:
                            i17 = zzq;
                            if (i25 == 5) {
                                zzdy.zzb((Object) t12, j14, zzs.zze(bArr2, i12));
                                i20 = i12 + 4;
                                i21 = i24;
                                i22 = i17;
                                break;
                            }
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            i13 = i17;
                            break;
                        case 2:
                        case 3:
                            j10 = j14;
                            i17 = zzq;
                            if (i25 == 0) {
                                zzc = zzs.zzc(bArr2, i12, zzrVar2);
                                j11 = zzrVar2.zzea;
                                unsafe2 = unsafe3;
                                t11 = t10;
                                unsafe2.putLong(t11, j10, j11);
                                i20 = zzc;
                                i21 = i24;
                                i22 = i17;
                                break;
                            }
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            i13 = i17;
                            break;
                        case 4:
                        case 11:
                            j12 = j14;
                            i17 = zzq;
                            break;
                        case 5:
                        case 14:
                            if (i25 == 1) {
                                i17 = zzq;
                                unsafe3.putLong(t10, j14, zzs.zzc(bArr2, i12));
                                i20 = i12 + 8;
                                i21 = i24;
                                i22 = i17;
                                break;
                            }
                            i13 = zzq;
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            break;
                        case 6:
                        case 13:
                            if (i25 == 5) {
                                unsafe3.putInt(t12, j14, zzs.zzb(bArr2, i12));
                                i20 = i12 + 4;
                                i22 = zzq;
                                i21 = i24;
                                break;
                            }
                            i13 = zzq;
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            break;
                        case 7:
                            if (i25 == 0) {
                                int zzc2 = zzs.zzc(bArr2, i12, zzrVar2);
                                zzdy.zzb(t12, j14, zzrVar2.zzea != 0);
                                i20 = zzc2;
                                i22 = zzq;
                                i21 = i24;
                                break;
                            }
                            i13 = zzq;
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            break;
                        case 8:
                            j13 = j14;
                            if (i25 == 2) {
                                i20 = (536870912 & i26) == 0 ? zzs.zzd(bArr2, i12, zzrVar2) : zzs.zze(bArr2, i12, zzrVar2);
                                zzb = zzrVar2.zzeb;
                                unsafe3.putObject(t12, j13, zzb);
                                i22 = zzq;
                                i21 = i24;
                                break;
                            }
                            i13 = zzq;
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            break;
                        case 9:
                            j13 = j14;
                            if (i25 == 2) {
                                i20 = zzs.zzb(zzcoVar.zzaf(zzq), bArr2, i12, i18, zzrVar2);
                                Object object = unsafe3.getObject(t12, j13);
                                zzb = object == null ? zzrVar2.zzeb : zzbd.zzb(object, zzrVar2.zzeb);
                                unsafe3.putObject(t12, j13, zzb);
                                i22 = zzq;
                                i21 = i24;
                                break;
                            }
                            i13 = zzq;
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            break;
                        case 10:
                            j13 = j14;
                            if (i25 == 2) {
                                i20 = zzs.zzf(bArr2, i12, zzrVar2);
                                zzb = zzrVar2.zzeb;
                                unsafe3.putObject(t12, j13, zzb);
                                i22 = zzq;
                                i21 = i24;
                                break;
                            }
                            i13 = zzq;
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            break;
                        case 12:
                            j12 = j14;
                            i17 = zzq;
                            break;
                        case 15:
                            j12 = j14;
                            i17 = zzq;
                            if (i25 == 0) {
                                i20 = zzs.zzb(bArr2, i12, zzrVar2);
                                int i28 = zzai.zzm(zzrVar2.zzdz);
                                unsafe3.putInt(t12, j12, i28);
                                i21 = i24;
                                i22 = i17;
                                break;
                            }
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            i13 = i17;
                            break;
                        case 16:
                            if (i25 == 0) {
                                zzc = zzs.zzc(bArr2, i12, zzrVar2);
                                unsafe2 = unsafe3;
                                j10 = j14;
                                t11 = t10;
                                i17 = zzq;
                                j11 = zzai.zzb(zzrVar2.zzea);
                                unsafe2.putLong(t11, j10, j11);
                                i20 = zzc;
                                i21 = i24;
                                i22 = i17;
                                break;
                            }
                            i13 = zzq;
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            break;
                        default:
                            i13 = zzq;
                            i14 = i24;
                            i15 = i12;
                            unsafe = unsafe3;
                            break;
                    }
                    i19 = -1;
                } else if (i27 == 27) {
                    if (i25 == 2) {
                        zzbh zzbhVar = (zzbh) unsafe3.getObject(t12, j14);
                        if (!zzbhVar.zzaa()) {
                            int size = zzbhVar.size();
                            zzbhVar = zzbhVar.zzh(size == 0 ? 10 : size << 1);
                            unsafe3.putObject(t12, j14, zzbhVar);
                        }
                        i20 = zzs.zzb(zzcoVar.zzaf(zzq), b10, bArr, i12, i11, zzbhVar, zzrVar);
                        i21 = i24;
                        i22 = zzq;
                        i19 = -1;
                    }
                    i13 = zzq;
                    i14 = i24;
                    i15 = i12;
                    unsafe = unsafe3;
                } else {
                    i13 = zzq;
                    if (i27 <= 49) {
                        i14 = i24;
                        int i29 = i12;
                        unsafe = unsafe3;
                        i20 = zzb((zzco<T>) t10, bArr, i12, i11, b10, i24, i25, i13, i26, i27, j14, zzrVar);
                    } else {
                        i14 = i24;
                        i15 = i12;
                        unsafe = unsafe3;
                        if (i27 == 50) {
                            if (i25 == 2) {
                                i20 = zzb((zzco<T>) t10, bArr, i15, i11, i13, j14, zzrVar);
                            }
                            i16 = i15;
                        } else {
                            i20 = zzb((zzco<T>) t10, bArr, i15, i11, b10, i14, i25, i26, i27, j14, i13, zzrVar);
                        }
                    }
                    zzcoVar = this;
                    t12 = t10;
                    bArr2 = bArr;
                    i18 = i11;
                    zzrVar2 = zzrVar;
                    unsafe3 = unsafe;
                    i22 = i13;
                    i21 = i14;
                    i19 = -1;
                }
                i16 = i15;
            }
            i20 = zzs.zzb(b10, bArr, i16, i11, zzo(t10), zzrVar);
            zzcoVar = this;
            t12 = t10;
            bArr2 = bArr;
            i18 = i11;
            zzrVar2 = zzrVar;
            unsafe3 = unsafe;
            i22 = i13;
            i21 = i14;
            i19 = -1;
        }
        if (i20 != i18) {
            throw zzbk.zzbt();
        }
    }

    private final boolean zzb(T t10, int i10) {
        if (!this.zzkz) {
            int zzaj = zzaj(i10);
            return (zzdy.zzk(t10, (long) (zzaj & 1048575)) & (1 << (zzaj >>> 20))) != 0;
        }
        int zzai = zzai(i10);
        long j10 = zzai & 1048575;
        switch ((zzai & 267386880) >>> 20) {
            case 0:
                return zzdy.zzo(t10, j10) != 0.0d;
            case 1:
                return zzdy.zzn(t10, j10) != 0.0f;
            case 2:
                return zzdy.zzl(t10, j10) != 0;
            case 3:
                return zzdy.zzl(t10, j10) != 0;
            case 4:
                return zzdy.zzk(t10, j10) != 0;
            case 5:
                return zzdy.zzl(t10, j10) != 0;
            case 6:
                return zzdy.zzk(t10, j10) != 0;
            case 7:
                return zzdy.zzm(t10, j10);
            case 8:
                Object zzp = zzdy.zzp(t10, j10);
                if (zzp instanceof String) {
                    return !((String) zzp).isEmpty();
                }
                if (zzp instanceof zzw) {
                    return !zzw.zzeg.equals(zzp);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzdy.zzp(t10, j10) != null;
            case 10:
                return !zzw.zzeg.equals(zzdy.zzp(t10, j10));
            case 11:
                return zzdy.zzk(t10, j10) != 0;
            case 12:
                return zzdy.zzk(t10, j10) != 0;
            case 13:
                return zzdy.zzk(t10, j10) != 0;
            case 14:
                return zzdy.zzl(t10, j10) != 0;
            case 15:
                return zzdy.zzk(t10, j10) != 0;
            case 16:
                return zzdy.zzl(t10, j10) != 0;
            case 17:
                return zzdy.zzp(t10, j10) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzb(T t10, int i10, int i11) {
        return zzdy.zzk(t10, (long) (zzaj(i11) & 1048575)) == i10;
    }

    private final boolean zzb(T t10, int i10, int i11, int i12) {
        return this.zzkz ? zzb((zzco<T>) t10, i10) : (i11 & i12) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzb(Object obj, int i10, zzda zzdaVar) {
        return zzdaVar.zzp(zzdy.zzp(obj, i10 & 1048575));
    }
}
