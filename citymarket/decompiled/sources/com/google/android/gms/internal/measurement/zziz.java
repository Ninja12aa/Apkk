package com.google.android.gms.internal.measurement;

import com.google.android.gms.location.places.Place;
import com.medallia.digital.mobilesdk.j3;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zziz<T> implements zzjh<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzkf.zzq();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zziw zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzik zzm;
    private final zzjv<?, ?> zzn;
    private final zzhe<?> zzo;
    private final zzjb zzp;
    private final zzir zzq;

    /* JADX WARN: Multi-variable type inference failed */
    private zziz(int[] iArr, int[] iArr2, Object[] objArr, int i10, int i11, zziw zziwVar, boolean z10, boolean z11, int[] iArr3, int i12, int i13, zzjb zzjbVar, zzik zzikVar, zzjv<?, ?> zzjvVar, zzhe<?> zzheVar, zzir zzirVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i10;
        this.zzi = zziwVar;
        boolean z12 = false;
        if (zzjvVar != 0 && zzjvVar.zza(i11)) {
            z12 = true;
        }
        this.zzh = z12;
        this.zzj = z11;
        this.zzk = iArr3;
        this.zzl = i12;
        this.zzp = i13;
        this.zzm = zzjbVar;
        this.zzn = zzikVar;
        this.zzo = zzjvVar;
        this.zzg = i11;
        this.zzq = zzheVar;
    }

    private final int zzA(int i10) {
        return this.zzc[i10 + 1];
    }

    private final int zzB(int i10) {
        return this.zzc[i10 + 2];
    }

    private static int zzC(int i10) {
        return (i10 >>> 20) & j3.f23711c;
    }

    private static <T> double zzD(T t10, long j10) {
        return ((Double) zzkf.zzn(t10, j10)).doubleValue();
    }

    private static <T> float zzE(T t10, long j10) {
        return ((Float) zzkf.zzn(t10, j10)).floatValue();
    }

    private static <T> int zzF(T t10, long j10) {
        return ((Integer) zzkf.zzn(t10, j10)).intValue();
    }

    private static <T> long zzG(T t10, long j10) {
        return ((Long) zzkf.zzn(t10, j10)).longValue();
    }

    private static <T> boolean zzH(T t10, long j10) {
        return ((Boolean) zzkf.zzn(t10, j10)).booleanValue();
    }

    private final boolean zzI(T t10, T t11, int i10) {
        return zzK(t10, i10) == zzK(t11, i10);
    }

    private final boolean zzJ(T t10, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? zzK(t10, i10) : (i12 & i13) != 0;
    }

    private final boolean zzK(T t10, int i10) {
        int zzB = zzB(i10);
        long j10 = zzB & 1048575;
        if (j10 != 1048575) {
            return (zzkf.zzd(t10, j10) & (1 << (zzB >>> 20))) != 0;
        }
        int zzA = zzA(i10);
        long j11 = zzA & 1048575;
        switch (zzC(zzA)) {
            case 0:
                return zzkf.zzl(t10, j11) != 0.0d;
            case 1:
                return zzkf.zzj(t10, j11) != 0.0f;
            case 2:
                return zzkf.zzf(t10, j11) != 0;
            case 3:
                return zzkf.zzf(t10, j11) != 0;
            case 4:
                return zzkf.zzd(t10, j11) != 0;
            case 5:
                return zzkf.zzf(t10, j11) != 0;
            case 6:
                return zzkf.zzd(t10, j11) != 0;
            case 7:
                return zzkf.zzh(t10, j11);
            case 8:
                Object zzn = zzkf.zzn(t10, j11);
                if (zzn instanceof String) {
                    return !((String) zzn).isEmpty();
                }
                if (zzn instanceof zzgr) {
                    return !zzgr.zzb.equals(zzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzkf.zzn(t10, j11) != null;
            case 10:
                return !zzgr.zzb.equals(zzkf.zzn(t10, j11));
            case 11:
                return zzkf.zzd(t10, j11) != 0;
            case 12:
                return zzkf.zzd(t10, j11) != 0;
            case 13:
                return zzkf.zzd(t10, j11) != 0;
            case 14:
                return zzkf.zzf(t10, j11) != 0;
            case 15:
                return zzkf.zzd(t10, j11) != 0;
            case 16:
                return zzkf.zzf(t10, j11) != 0;
            case 17:
                return zzkf.zzn(t10, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzL(T t10, int i10) {
        int zzB = zzB(i10);
        long j10 = 1048575 & zzB;
        if (j10 == 1048575) {
            return;
        }
        zzkf.zze(t10, j10, (1 << (zzB >>> 20)) | zzkf.zzd(t10, j10));
    }

    private final boolean zzM(T t10, int i10, int i11) {
        return zzkf.zzd(t10, (long) (zzB(i11) & 1048575)) == i10;
    }

    private final void zzN(T t10, int i10, int i11) {
        zzkf.zze(t10, zzB(i11) & 1048575, i10);
    }

    private final int zzO(int i10) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzQ(i10, 0);
    }

    private final int zzP(int i10, int i11) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzQ(i10, i11);
    }

    private final int zzQ(int i10, int i11) {
        int length = (this.zzc.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.zzc[i13];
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

    private final void zzR(T t10, zzgz zzgzVar) {
        int i10;
        if (this.zzh) {
            this.zzo.zzb(t10);
            throw null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i12 < length) {
            int zzA = zzA(i12);
            int i15 = this.zzc[i12];
            int zzC = zzC(zzA);
            if (zzC <= 17) {
                int i16 = this.zzc[i12 + 2];
                int i17 = i16 & i11;
                if (i17 != i14) {
                    i13 = unsafe.getInt(t10, i17);
                    i14 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = zzA & i11;
            switch (zzC) {
                case 0:
                    if ((i13 & i10) == 0) {
                        break;
                    } else {
                        zzgzVar.zzf(i15, zzkf.zzl(t10, j10));
                        continue;
                    }
                case 1:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zze(i15, zzkf.zzj(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzc(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzh(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzi(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzj(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzk(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzl(i15, zzkf.zzh(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if ((i13 & i10) != 0) {
                        zzT(i15, unsafe.getObject(t10, j10), zzgzVar);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzr(i15, unsafe.getObject(t10, j10), zzv(i12));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzn(i15, (zzgr) unsafe.getObject(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzo(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzg(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzb(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzd(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzp(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzq(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if ((i13 & i10) != 0) {
                        zzgzVar.zzs(i15, unsafe.getObject(t10, j10), zzv(i12));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    zzjj.zzJ(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    continue;
                case 19:
                    zzjj.zzK(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    continue;
                case 20:
                    zzjj.zzL(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    continue;
                case 21:
                    zzjj.zzM(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    continue;
                case 22:
                    zzjj.zzQ(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    continue;
                case 23:
                    zzjj.zzO(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    continue;
                case 24:
                    zzjj.zzT(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    continue;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzjj.zzW(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    continue;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzjj.zzX(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar);
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzjj.zzZ(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, zzv(i12));
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzjj.zzY(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar);
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzjj.zzR(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzjj.zzV(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    break;
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzjj.zzU(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    break;
                case 32:
                    zzjj.zzP(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    break;
                case 33:
                    zzjj.zzS(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    break;
                case 34:
                    zzjj.zzN(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, false);
                    break;
                case 35:
                    zzjj.zzJ(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzjj.zzK(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzjj.zzL(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzjj.zzM(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzjj.zzQ(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzjj.zzO(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzjj.zzT(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzjj.zzW(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzjj.zzR(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzjj.zzV(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzjj.zzU(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzjj.zzP(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzjj.zzS(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case 48:
                    zzjj.zzN(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, true);
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzjj.zzaa(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzgzVar, zzv(i12));
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzS(zzgzVar, i15, unsafe.getObject(t10, j10), i12);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzf(i15, zzD(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zze(i15, zzE(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzc(i15, zzG(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzh(i15, zzG(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzi(i15, zzF(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzj(i15, zzG(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzk(i15, zzF(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzl(i15, zzH(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzM(t10, i15, i12)) {
                        zzT(i15, unsafe.getObject(t10, j10), zzgzVar);
                        break;
                    }
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzr(i15, unsafe.getObject(t10, j10), zzv(i12));
                        break;
                    }
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzn(i15, (zzgr) unsafe.getObject(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzo(i15, zzF(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzg(i15, zzF(t10, j10));
                        break;
                    }
                    break;
                case 64:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzb(i15, zzF(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzd(i15, zzG(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzp(i15, zzF(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzq(i15, zzG(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    if (zzM(t10, i15, i12)) {
                        zzgzVar.zzs(i15, unsafe.getObject(t10, j10), zzv(i12));
                        break;
                    }
                    break;
            }
            i12 += 3;
            i11 = 1048575;
        }
        zzjv<?, ?> zzjvVar = this.zzn;
        zzjvVar.zzi(zzjvVar.zzd(t10), zzgzVar);
    }

    private final <K, V> void zzS(zzgz zzgzVar, int i10, Object obj, int i11) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzT(int i10, Object obj, zzgz zzgzVar) {
        if (obj instanceof String) {
            zzgzVar.zzm(i10, (String) obj);
        } else {
            zzgzVar.zzn(i10, (zzgr) obj);
        }
    }

    static zzjw zzf(Object obj) {
        zzhr zzhrVar = (zzhr) obj;
        zzjw zzjwVar = zzhrVar.zzc;
        if (zzjwVar != zzjw.zza()) {
            return zzjwVar;
        }
        zzjw zzb2 = zzjw.zzb();
        zzhrVar.zzc = zzb2;
        return zzb2;
    }

    static <T> zziz<T> zzk(Class<T> cls, zzit zzitVar, zzjb zzjbVar, zzik zzikVar, zzjv<?, ?> zzjvVar, zzhe<?> zzheVar, zzir zzirVar) {
        if (zzitVar instanceof zzjg) {
            return zzl((zzjg) zzitVar, zzjbVar, zzikVar, zzjvVar, zzheVar, zzirVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0264  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <T> zziz<T> zzl(zzjg zzjgVar, zzjb zzjbVar, zzik zzikVar, zzjv<?, ?> zzjvVar, zzhe<?> zzheVar, zzir zzirVar) {
        int i10;
        int charAt;
        int charAt2;
        int charAt3;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        char charAt4;
        int i16;
        char charAt5;
        int i17;
        char charAt6;
        int i18;
        char charAt7;
        int i19;
        char charAt8;
        int i20;
        char charAt9;
        int i21;
        char charAt10;
        int i22;
        char charAt11;
        int i23;
        int i24;
        int i25;
        int[] iArr2;
        int i26;
        int i27;
        int i28;
        int objectFieldOffset;
        int i29;
        Object[] objArr;
        String str;
        int i30;
        int i31;
        int i32;
        Field zzn;
        char charAt12;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field zzn2;
        Object obj2;
        Field zzn3;
        int i36;
        char charAt13;
        int i37;
        char charAt14;
        int i38;
        char charAt15;
        int i39;
        char charAt16;
        boolean z10 = zzjgVar.zzc() == 2;
        String zzd = zzjgVar.zzd();
        int length = zzd.length();
        char c10 = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (zzd.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int charAt17 = zzd.charAt(i10);
        if (charAt17 >= 55296) {
            int i42 = charAt17 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                charAt16 = zzd.charAt(i41);
                if (charAt16 < 55296) {
                    break;
                }
                i42 |= (charAt16 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            charAt17 = i42 | (charAt16 << i43);
            i41 = i39;
        }
        if (charAt17 == 0) {
            iArr = zza;
            i12 = 0;
            charAt = 0;
            i14 = 0;
            charAt2 = 0;
            i13 = 0;
            charAt3 = 0;
            i11 = 0;
        } else {
            int i44 = i41 + 1;
            int charAt18 = zzd.charAt(i41);
            if (charAt18 >= 55296) {
                int i45 = charAt18 & 8191;
                int i46 = 13;
                while (true) {
                    i22 = i44 + 1;
                    charAt11 = zzd.charAt(i44);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i45 |= (charAt11 & 8191) << i46;
                    i46 += 13;
                    i44 = i22;
                }
                charAt18 = i45 | (charAt11 << i46);
                i44 = i22;
            }
            int i47 = i44 + 1;
            int charAt19 = zzd.charAt(i44);
            if (charAt19 >= 55296) {
                int i48 = charAt19 & 8191;
                int i49 = 13;
                while (true) {
                    i21 = i47 + 1;
                    charAt10 = zzd.charAt(i47);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i48 |= (charAt10 & 8191) << i49;
                    i49 += 13;
                    i47 = i21;
                }
                charAt19 = i48 | (charAt10 << i49);
                i47 = i21;
            }
            int i50 = i47 + 1;
            charAt = zzd.charAt(i47);
            if (charAt >= 55296) {
                int i51 = charAt & 8191;
                int i52 = 13;
                while (true) {
                    i20 = i50 + 1;
                    charAt9 = zzd.charAt(i50);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i51 |= (charAt9 & 8191) << i52;
                    i52 += 13;
                    i50 = i20;
                }
                charAt = i51 | (charAt9 << i52);
                i50 = i20;
            }
            int i53 = i50 + 1;
            int charAt20 = zzd.charAt(i50);
            if (charAt20 >= 55296) {
                int i54 = charAt20 & 8191;
                int i55 = 13;
                while (true) {
                    i19 = i53 + 1;
                    charAt8 = zzd.charAt(i53);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i54 |= (charAt8 & 8191) << i55;
                    i55 += 13;
                    i53 = i19;
                }
                charAt20 = i54 | (charAt8 << i55);
                i53 = i19;
            }
            int i56 = i53 + 1;
            charAt2 = zzd.charAt(i53);
            if (charAt2 >= 55296) {
                int i57 = charAt2 & 8191;
                int i58 = 13;
                while (true) {
                    i18 = i56 + 1;
                    charAt7 = zzd.charAt(i56);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i57 |= (charAt7 & 8191) << i58;
                    i58 += 13;
                    i56 = i18;
                }
                charAt2 = i57 | (charAt7 << i58);
                i56 = i18;
            }
            int i59 = i56 + 1;
            int charAt21 = zzd.charAt(i56);
            if (charAt21 >= 55296) {
                int i60 = charAt21 & 8191;
                int i61 = 13;
                while (true) {
                    i17 = i59 + 1;
                    charAt6 = zzd.charAt(i59);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i60 |= (charAt6 & 8191) << i61;
                    i61 += 13;
                    i59 = i17;
                }
                charAt21 = i60 | (charAt6 << i61);
                i59 = i17;
            }
            int i62 = i59 + 1;
            int charAt22 = zzd.charAt(i59);
            if (charAt22 >= 55296) {
                int i63 = charAt22 & 8191;
                int i64 = 13;
                while (true) {
                    i16 = i62 + 1;
                    charAt5 = zzd.charAt(i62);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i63 |= (charAt5 & 8191) << i64;
                    i64 += 13;
                    i62 = i16;
                }
                charAt22 = i63 | (charAt5 << i64);
                i62 = i16;
            }
            int i65 = i62 + 1;
            charAt3 = zzd.charAt(i62);
            if (charAt3 >= 55296) {
                int i66 = charAt3 & 8191;
                int i67 = 13;
                while (true) {
                    i15 = i65 + 1;
                    charAt4 = zzd.charAt(i65);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i66 |= (charAt4 & 8191) << i67;
                    i67 += 13;
                    i65 = i15;
                }
                charAt3 = i66 | (charAt4 << i67);
                i65 = i15;
            }
            iArr = new int[charAt3 + charAt21 + charAt22];
            i11 = charAt18 + charAt18 + charAt19;
            i12 = charAt18;
            i41 = i65;
            int i68 = charAt21;
            i13 = charAt20;
            i14 = i68;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzjgVar.zze();
        Class<?> cls = zzjgVar.zzb().getClass();
        int[] iArr3 = new int[charAt2 * 3];
        Object[] objArr2 = new Object[charAt2 + charAt2];
        int i69 = charAt3 + i14;
        int i70 = charAt3;
        int i71 = i69;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int charAt23 = zzd.charAt(i41);
            if (charAt23 >= c10) {
                int i75 = charAt23 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    charAt15 = zzd.charAt(i76);
                    if (charAt15 < c10) {
                        break;
                    }
                    i75 |= (charAt15 & 8191) << i77;
                    i77 += 13;
                    i76 = i38;
                }
                charAt23 = i75 | (charAt15 << i77);
                i23 = i38;
            } else {
                i23 = i74;
            }
            int i78 = i23 + 1;
            int charAt24 = zzd.charAt(i23);
            if (charAt24 >= c10) {
                int i79 = charAt24 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    charAt14 = zzd.charAt(i80);
                    i24 = length;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i79 |= (charAt14 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                    length = i24;
                }
                charAt24 = i79 | (charAt14 << i81);
                i25 = i37;
            } else {
                i24 = length;
                i25 = i78;
            }
            int i82 = charAt24 & j3.f23711c;
            int i83 = charAt3;
            if ((charAt24 & 1024) != 0) {
                iArr[i73] = i72;
                i73++;
            }
            if (i82 >= 51) {
                int i84 = i25 + 1;
                int charAt25 = zzd.charAt(i25);
                if (charAt25 >= 55296) {
                    int i85 = charAt25 & 8191;
                    int i86 = i84;
                    int i87 = 13;
                    while (true) {
                        i36 = i86 + 1;
                        charAt13 = zzd.charAt(i86);
                        i27 = i13;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i85 |= (charAt13 & 8191) << i87;
                        i87 += 13;
                        i86 = i36;
                        i13 = i27;
                    }
                    charAt25 = i85 | (charAt13 << i87);
                    i34 = i36;
                } else {
                    i27 = i13;
                    i34 = i84;
                }
                int i88 = i82 - 51;
                int i89 = i34;
                if (i88 == 9 || i88 == 17) {
                    int i90 = i72 / 3;
                    i35 = i11 + 1;
                    objArr2[i90 + i90 + 1] = zze[i11];
                } else {
                    if (i88 == 12 && !z10) {
                        int i91 = i72 / 3;
                        i35 = i11 + 1;
                        objArr2[i91 + i91 + 1] = zze[i11];
                    }
                    int i92 = charAt25 + charAt25;
                    obj = zze[i92];
                    if (obj instanceof Field) {
                        zzn2 = zzn(cls, (String) obj);
                        zze[i92] = zzn2;
                    } else {
                        zzn2 = (Field) obj;
                    }
                    iArr2 = iArr3;
                    i26 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzn2);
                    int i93 = i92 + 1;
                    obj2 = zze[i93];
                    if (obj2 instanceof Field) {
                        zzn3 = zzn(cls, (String) obj2);
                        zze[i93] = zzn3;
                    } else {
                        zzn3 = (Field) obj2;
                    }
                    str = zzd;
                    i30 = i12;
                    objArr = objArr2;
                    i28 = i11;
                    i31 = i89;
                    i29 = (int) unsafe.objectFieldOffset(zzn3);
                    objectFieldOffset = objectFieldOffset2;
                    i32 = 0;
                }
                i11 = i35;
                int i922 = charAt25 + charAt25;
                obj = zze[i922];
                if (obj instanceof Field) {
                }
                iArr2 = iArr3;
                i26 = charAt;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzn2);
                int i932 = i922 + 1;
                obj2 = zze[i932];
                if (obj2 instanceof Field) {
                }
                str = zzd;
                i30 = i12;
                objArr = objArr2;
                i28 = i11;
                i31 = i89;
                i29 = (int) unsafe.objectFieldOffset(zzn3);
                objectFieldOffset = objectFieldOffset22;
                i32 = 0;
            } else {
                iArr2 = iArr3;
                i26 = charAt;
                i27 = i13;
                int i94 = i11 + 1;
                Field zzn4 = zzn(cls, (String) zze[i11]);
                if (i82 == 9 || i82 == 17) {
                    int i95 = i72 / 3;
                    objArr2[i95 + i95 + 1] = zzn4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        int i96 = i72 / 3;
                        i33 = i11 + 2;
                        objArr2[i96 + i96 + 1] = zze[i94];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        if (!z10) {
                            int i97 = i72 / 3;
                            i33 = i11 + 2;
                            objArr2[i97 + i97 + 1] = zze[i94];
                        }
                    } else if (i82 == 50) {
                        int i98 = i70 + 1;
                        iArr[i70] = i72;
                        int i99 = i72 / 3;
                        int i100 = i99 + i99;
                        int i101 = i11 + 2;
                        objArr2[i100] = zze[i94];
                        if ((charAt24 & 2048) != 0) {
                            i94 = i11 + 3;
                            objArr2[i100 + 1] = zze[i101];
                            i70 = i98;
                        } else {
                            i70 = i98;
                            i28 = i101;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzn4);
                            i29 = 1048575;
                            objArr = objArr2;
                            if ((charAt24 & 4096) == 4096 || i82 > 17) {
                                str = zzd;
                                i30 = i12;
                                i31 = i25;
                                i32 = 0;
                            } else {
                                int i102 = i25 + 1;
                                int charAt26 = zzd.charAt(i25);
                                if (charAt26 >= 55296) {
                                    int i103 = charAt26 & 8191;
                                    int i104 = 13;
                                    while (true) {
                                        i31 = i102 + 1;
                                        charAt12 = zzd.charAt(i102);
                                        if (charAt12 < 55296) {
                                            break;
                                        }
                                        i103 |= (charAt12 & 8191) << i104;
                                        i104 += 13;
                                        i102 = i31;
                                    }
                                    charAt26 = i103 | (charAt12 << i104);
                                } else {
                                    i31 = i102;
                                }
                                int i105 = i12 + i12 + (charAt26 / 32);
                                Object obj3 = zze[i105];
                                str = zzd;
                                if (obj3 instanceof Field) {
                                    zzn = (Field) obj3;
                                } else {
                                    zzn = zzn(cls, (String) obj3);
                                    zze[i105] = zzn;
                                }
                                i30 = i12;
                                i32 = charAt26 % 32;
                                i29 = (int) unsafe.objectFieldOffset(zzn);
                            }
                            if (i82 >= 18 && i82 <= 49) {
                                iArr[i71] = objectFieldOffset;
                                i71++;
                            }
                        }
                    }
                    i28 = i33;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzn4);
                    i29 = 1048575;
                    objArr = objArr2;
                    if ((charAt24 & 4096) == 4096) {
                    }
                    str = zzd;
                    i30 = i12;
                    i31 = i25;
                    i32 = 0;
                    if (i82 >= 18) {
                        iArr[i71] = objectFieldOffset;
                        i71++;
                    }
                }
                i28 = i94;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzn4);
                i29 = 1048575;
                objArr = objArr2;
                if ((charAt24 & 4096) == 4096) {
                }
                str = zzd;
                i30 = i12;
                i31 = i25;
                i32 = 0;
                if (i82 >= 18) {
                }
            }
            int i106 = i72 + 1;
            iArr2[i72] = charAt23;
            int i107 = i72 + 2;
            iArr2[i106] = ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 512) != 0 ? 536870912 : 0) | (i82 << 20) | objectFieldOffset;
            i72 += 3;
            iArr2[i107] = (i32 << 20) | i29;
            i12 = i30;
            i11 = i28;
            charAt = i26;
            charAt3 = i83;
            i41 = i31;
            length = i24;
            objArr2 = objArr;
            zzd = str;
            iArr3 = iArr2;
            i13 = i27;
            c10 = 55296;
        }
        return new zziz<>(iArr3, objArr2, charAt, i13, zzjgVar.zzb(), z10, false, iArr, charAt3, i69, zzjbVar, zzikVar, zzjvVar, zzheVar, zzirVar, null);
    }

    private static Field zzn(Class<?> cls, String str) {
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

    private final void zzo(T t10, T t11, int i10) {
        long zzA = zzA(i10) & 1048575;
        if (zzK(t11, i10)) {
            Object zzn = zzkf.zzn(t10, zzA);
            Object zzn2 = zzkf.zzn(t11, zzA);
            if (zzn != null && zzn2 != null) {
                zzn2 = zzhz.zzi(zzn, zzn2);
            } else if (zzn2 == null) {
                return;
            }
            zzkf.zzo(t10, zzA, zzn2);
            zzL(t10, i10);
        }
    }

    private final void zzp(T t10, T t11, int i10) {
        int zzA = zzA(i10);
        int i11 = this.zzc[i10];
        long j10 = zzA & 1048575;
        if (zzM(t11, i11, i10)) {
            Object zzn = zzM(t10, i11, i10) ? zzkf.zzn(t10, j10) : null;
            Object zzn2 = zzkf.zzn(t11, j10);
            if (zzn != null && zzn2 != null) {
                zzn2 = zzhz.zzi(zzn, zzn2);
            } else if (zzn2 == null) {
                return;
            }
            zzkf.zzo(t10, j10, zzn2);
            zzN(t10, i11, i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x0346, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.measurement.zzgr) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010f, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.measurement.zzgr) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0112, code lost:
    
        r8 = com.google.android.gms.internal.measurement.zzgy.zzw(r8 << 3);
        r7 = com.google.android.gms.internal.measurement.zzgy.zzy((java.lang.String) r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzq(T t10) {
        int i10;
        long j10;
        Object object;
        int i11;
        int i12;
        int i13;
        long j11;
        int zzc;
        int zzr;
        int zzu;
        int zzw;
        Unsafe unsafe = zzb;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        for (int i17 = 0; i17 < this.zzc.length; i17 += 3) {
            int zzA = zzA(i17);
            int i18 = this.zzc[i17];
            int zzC = zzC(zzA);
            if (zzC <= 17) {
                int i19 = this.zzc[i17 + 2];
                int i20 = i19 & 1048575;
                i10 = 1 << (i19 >>> 20);
                if (i20 != i16) {
                    i15 = unsafe.getInt(t10, i20);
                    i16 = i20;
                }
            } else {
                i10 = 0;
            }
            long j12 = zzA & 1048575;
            switch (zzC) {
                case 0:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 8;
                    i14 += zzc;
                    break;
                case 1:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 4;
                    i14 += zzc;
                    break;
                case 2:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    j10 = unsafe.getLong(t10, j12);
                    zzc = zzgy.zzw(i18 << 3) + zzgy.zzx(j10);
                    i14 += zzc;
                    break;
                case 3:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    j10 = unsafe.getLong(t10, j12);
                    zzc = zzgy.zzw(i18 << 3) + zzgy.zzx(j10);
                    i14 += zzc;
                    break;
                case 4:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    i12 = unsafe.getInt(t10, j12);
                    zzu = zzgy.zzw(i18 << 3);
                    zzr = zzgy.zzv(i12);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case 5:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 8;
                    i14 += zzc;
                    break;
                case 6:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 4;
                    i14 += zzc;
                    break;
                case 7:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 1;
                    i14 += zzc;
                    break;
                case 8:
                    if ((i15 & i10) != 0) {
                        object = unsafe.getObject(t10, j12);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zzjj.zzw(i18, unsafe.getObject(t10, j12), zzv(i17));
                    i14 += zzc;
                    break;
                case 10:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    object = unsafe.getObject(t10, j12);
                    int zzw2 = zzgy.zzw(i18 << 3);
                    int zzc2 = ((zzgr) object).zzc();
                    zzw = zzw2 + zzgy.zzw(zzc2) + zzc2;
                    i14 += zzw;
                    break;
                case 11:
                    if ((i15 & i10) != 0) {
                        i11 = unsafe.getInt(t10, j12);
                        zzu = zzgy.zzw(i18 << 3);
                        zzr = zzgy.zzw(i11);
                        zzw = zzu + zzr;
                        i14 += zzw;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    i12 = unsafe.getInt(t10, j12);
                    zzu = zzgy.zzw(i18 << 3);
                    zzr = zzgy.zzv(i12);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case 13:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 4;
                    i14 += zzc;
                    break;
                case 14:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 8;
                    i14 += zzc;
                    break;
                case 15:
                    if ((i15 & i10) != 0) {
                        i13 = unsafe.getInt(t10, j12);
                        zzu = zzgy.zzw(i18 << 3);
                        i11 = (i13 >> 31) ^ (i13 + i13);
                        zzr = zzgy.zzw(i11);
                        zzw = zzu + zzr;
                        i14 += zzw;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i15 & i10) != 0) {
                        j11 = unsafe.getLong(t10, j12);
                        zzu = zzgy.zzw(i18 << 3);
                        zzr = zzgy.zzx((j11 >> 63) ^ (j11 + j11));
                        zzw = zzu + zzr;
                        i14 += zzw;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zzgy.zzE(i18, (zziw) unsafe.getObject(t10, j12), zzv(i17));
                    i14 += zzc;
                    break;
                case 18:
                case 23:
                case 32:
                    zzc = zzjj.zzs(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 19:
                case 24:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzc = zzjj.zzq(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 20:
                    zzc = zzjj.zzc(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 21:
                    zzc = zzjj.zze(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 22:
                    zzc = zzjj.zzk(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzc = zzjj.zzu(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzc = zzjj.zzv(i18, (List) unsafe.getObject(t10, j12));
                    i14 += zzc;
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzc = zzjj.zzx(i18, (List) unsafe.getObject(t10, j12), zzv(i17));
                    i14 += zzc;
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzc = zzjj.zzy(i18, (List) unsafe.getObject(t10, j12));
                    i14 += zzc;
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzc = zzjj.zzm(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzc = zzjj.zzi(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 33:
                    zzc = zzjj.zzo(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 34:
                    zzc = zzjj.zzg(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 35:
                    zzr = zzjj.zzr((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzr = zzjj.zzp((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzr = zzjj.zzb((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzr = zzjj.zzd((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzr = zzjj.zzj((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzr = zzjj.zzr((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzr = zzjj.zzp((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzr = zzjj.zzt((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzr = zzjj.zzl((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzr = zzjj.zzh((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzr = zzjj.zzp((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzr = zzjj.zzr((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzr = zzjj.zzn((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case 48:
                    zzr = zzjj.zzf((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i18) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzc = zzjj.zzz(i18, (List) unsafe.getObject(t10, j12), zzv(i17));
                    i14 += zzc;
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzir.zza(i18, unsafe.getObject(t10, j12), zzw(i17));
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 8;
                    i14 += zzc;
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 4;
                    i14 += zzc;
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    j10 = zzG(t10, j12);
                    zzc = zzgy.zzw(i18 << 3) + zzgy.zzx(j10);
                    i14 += zzc;
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    j10 = zzG(t10, j12);
                    zzc = zzgy.zzw(i18 << 3) + zzgy.zzx(j10);
                    i14 += zzc;
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    i12 = zzF(t10, j12);
                    zzu = zzgy.zzw(i18 << 3);
                    zzr = zzgy.zzv(i12);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 8;
                    i14 += zzc;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 4;
                    i14 += zzc;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 1;
                    i14 += zzc;
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzM(t10, i18, i17)) {
                        object = unsafe.getObject(t10, j12);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzjj.zzw(i18, unsafe.getObject(t10, j12), zzv(i17));
                    i14 += zzc;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    object = unsafe.getObject(t10, j12);
                    int zzw22 = zzgy.zzw(i18 << 3);
                    int zzc22 = ((zzgr) object).zzc();
                    zzw = zzw22 + zzgy.zzw(zzc22) + zzc22;
                    i14 += zzw;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzM(t10, i18, i17)) {
                        i11 = zzF(t10, j12);
                        zzu = zzgy.zzw(i18 << 3);
                        zzr = zzgy.zzw(i11);
                        zzw = zzu + zzr;
                        i14 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    i12 = zzF(t10, j12);
                    zzu = zzgy.zzw(i18 << 3);
                    zzr = zzgy.zzv(i12);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case 64:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 4;
                    i14 += zzc;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzgy.zzw(i18 << 3) + 8;
                    i14 += zzc;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzM(t10, i18, i17)) {
                        i13 = zzF(t10, j12);
                        zzu = zzgy.zzw(i18 << 3);
                        i11 = (i13 >> 31) ^ (i13 + i13);
                        zzr = zzgy.zzw(i11);
                        zzw = zzu + zzr;
                        i14 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzM(t10, i18, i17)) {
                        j11 = zzG(t10, j12);
                        zzu = zzgy.zzw(i18 << 3);
                        zzr = zzgy.zzx((j11 >> 63) ^ (j11 + j11));
                        zzw = zzu + zzr;
                        i14 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzM(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzgy.zzE(i18, (zziw) unsafe.getObject(t10, j12), zzv(i17));
                    i14 += zzc;
                    break;
            }
        }
        zzjv<?, ?> zzjvVar = this.zzn;
        int zzh = i14 + zzjvVar.zzh(zzjvVar.zzd(t10));
        if (!this.zzh) {
            return zzh;
        }
        this.zzo.zzb(t10);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x0354, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.measurement.zzgr) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0107, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.measurement.zzgr) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010a, code lost:
    
        r5 = com.google.android.gms.internal.measurement.zzgy.zzw(r6 << 3);
        r4 = com.google.android.gms.internal.measurement.zzgy.zzy((java.lang.String) r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzr(T t10) {
        long zzf;
        Object zzn;
        int zzd;
        int zzd2;
        int zzd3;
        long zzf2;
        int zzc;
        int zzr;
        int zzu;
        int zzw;
        Unsafe unsafe = zzb;
        int i10 = 0;
        for (int i11 = 0; i11 < this.zzc.length; i11 += 3) {
            int zzA = zzA(i11);
            int zzC = zzC(zzA);
            int i12 = this.zzc[i11];
            long j10 = zzA & 1048575;
            if (zzC >= zzhj.zzJ.zza() && zzC <= zzhj.zzW.zza()) {
                int i13 = this.zzc[i11 + 2];
            }
            switch (zzC) {
                case 0:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 8;
                    i10 += zzc;
                    break;
                case 1:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 4;
                    i10 += zzc;
                    break;
                case 2:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzf = zzkf.zzf(t10, j10);
                    i10 += zzgy.zzw(i12 << 3) + zzgy.zzx(zzf);
                    break;
                case 3:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzf = zzkf.zzf(t10, j10);
                    i10 += zzgy.zzw(i12 << 3) + zzgy.zzx(zzf);
                    break;
                case 4:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzd2 = zzkf.zzd(t10, j10);
                    zzu = zzgy.zzw(i12 << 3);
                    zzr = zzgy.zzv(zzd2);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case 5:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 8;
                    i10 += zzc;
                    break;
                case 6:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 4;
                    i10 += zzc;
                    break;
                case 7:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 1;
                    i10 += zzc;
                    break;
                case 8:
                    if (zzK(t10, i11)) {
                        zzn = zzkf.zzn(t10, j10);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzc = zzjj.zzw(i12, zzkf.zzn(t10, j10), zzv(i11));
                    i10 += zzc;
                    break;
                case 10:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzn = zzkf.zzn(t10, j10);
                    int zzw2 = zzgy.zzw(i12 << 3);
                    int zzc2 = ((zzgr) zzn).zzc();
                    zzw = zzw2 + zzgy.zzw(zzc2) + zzc2;
                    i10 += zzw;
                    break;
                case 11:
                    if (zzK(t10, i11)) {
                        zzd = zzkf.zzd(t10, j10);
                        zzu = zzgy.zzw(i12 << 3);
                        zzr = zzgy.zzw(zzd);
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzd2 = zzkf.zzd(t10, j10);
                    zzu = zzgy.zzw(i12 << 3);
                    zzr = zzgy.zzv(zzd2);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case 13:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 4;
                    i10 += zzc;
                    break;
                case 14:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 8;
                    i10 += zzc;
                    break;
                case 15:
                    if (zzK(t10, i11)) {
                        zzd3 = zzkf.zzd(t10, j10);
                        zzu = zzgy.zzw(i12 << 3);
                        zzd = (zzd3 >> 31) ^ (zzd3 + zzd3);
                        zzr = zzgy.zzw(zzd);
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzK(t10, i11)) {
                        zzf2 = zzkf.zzf(t10, j10);
                        zzu = zzgy.zzw(i12 << 3);
                        zzr = zzgy.zzx((zzf2 >> 63) ^ (zzf2 + zzf2));
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (!zzK(t10, i11)) {
                        break;
                    }
                    zzc = zzgy.zzE(i12, (zziw) zzkf.zzn(t10, j10), zzv(i11));
                    i10 += zzc;
                    break;
                case 18:
                case 23:
                case 32:
                    zzc = zzjj.zzs(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 19:
                case 24:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzc = zzjj.zzq(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 20:
                    zzc = zzjj.zzc(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 21:
                    zzc = zzjj.zze(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 22:
                    zzc = zzjj.zzk(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzc = zzjj.zzu(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzc = zzjj.zzv(i12, (List) zzkf.zzn(t10, j10));
                    i10 += zzc;
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzc = zzjj.zzx(i12, (List) zzkf.zzn(t10, j10), zzv(i11));
                    i10 += zzc;
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzc = zzjj.zzy(i12, (List) zzkf.zzn(t10, j10));
                    i10 += zzc;
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzc = zzjj.zzm(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzc = zzjj.zzi(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 33:
                    zzc = zzjj.zzo(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 34:
                    zzc = zzjj.zzg(i12, (List) zzkf.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 35:
                    zzr = zzjj.zzr((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzr = zzjj.zzp((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzr = zzjj.zzb((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzr = zzjj.zzd((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzr = zzjj.zzj((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzr = zzjj.zzr((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzr = zzjj.zzp((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzr = zzjj.zzt((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzr = zzjj.zzl((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzr = zzjj.zzh((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzr = zzjj.zzp((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzr = zzjj.zzr((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzr = zzjj.zzn((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case 48:
                    zzr = zzjj.zzf((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zzgy.zzu(i12) + zzgy.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzc = zzjj.zzz(i12, (List) zzkf.zzn(t10, j10), zzv(i11));
                    i10 += zzc;
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzir.zza(i12, zzkf.zzn(t10, j10), zzw(i11));
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 8;
                    i10 += zzc;
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 4;
                    i10 += zzc;
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzf = zzG(t10, j10);
                    i10 += zzgy.zzw(i12 << 3) + zzgy.zzx(zzf);
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzf = zzG(t10, j10);
                    i10 += zzgy.zzw(i12 << 3) + zzgy.zzx(zzf);
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzd2 = zzF(t10, j10);
                    zzu = zzgy.zzw(i12 << 3);
                    zzr = zzgy.zzv(zzd2);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 8;
                    i10 += zzc;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 4;
                    i10 += zzc;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 1;
                    i10 += zzc;
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzM(t10, i12, i11)) {
                        zzn = zzkf.zzn(t10, j10);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzjj.zzw(i12, zzkf.zzn(t10, j10), zzv(i11));
                    i10 += zzc;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzn = zzkf.zzn(t10, j10);
                    int zzw22 = zzgy.zzw(i12 << 3);
                    int zzc22 = ((zzgr) zzn).zzc();
                    zzw = zzw22 + zzgy.zzw(zzc22) + zzc22;
                    i10 += zzw;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzM(t10, i12, i11)) {
                        zzd = zzF(t10, j10);
                        zzu = zzgy.zzw(i12 << 3);
                        zzr = zzgy.zzw(zzd);
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzd2 = zzF(t10, j10);
                    zzu = zzgy.zzw(i12 << 3);
                    zzr = zzgy.zzv(zzd2);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case 64:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 4;
                    i10 += zzc;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzgy.zzw(i12 << 3) + 8;
                    i10 += zzc;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzM(t10, i12, i11)) {
                        zzd3 = zzF(t10, j10);
                        zzu = zzgy.zzw(i12 << 3);
                        zzd = (zzd3 >> 31) ^ (zzd3 + zzd3);
                        zzr = zzgy.zzw(zzd);
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzM(t10, i12, i11)) {
                        zzf2 = zzG(t10, j10);
                        zzu = zzgy.zzw(i12 << 3);
                        zzr = zzgy.zzx((zzf2 >> 63) ^ (zzf2 + zzf2));
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzM(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzgy.zzE(i12, (zziw) zzkf.zzn(t10, j10), zzv(i11));
                    i10 += zzc;
                    break;
            }
        }
        zzjv<?, ?> zzjvVar = this.zzn;
        return i10 + zzjvVar.zzh(zzjvVar.zzd(t10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0172, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x014e, code lost:
    
        r12.add(com.google.android.gms.internal.measurement.zzgr.zzj(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0271, code lost:
    
        if (r29.zzb != 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0273, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0276, code lost:
    
        r12.zzd(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0279, code lost:
    
        if (r4 >= r19) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x027b, code lost:
    
        r6 = com.google.android.gms.internal.measurement.zzgg.zza(r17, r4, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0281, code lost:
    
        if (r20 == r29.zza) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0284, code lost:
    
        r4 = com.google.android.gms.internal.measurement.zzgg.zzc(r17, r6, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x028c, code lost:
    
        if (r29.zzb == 0) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0275, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x028f, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0276, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x013e, code lost:
    
        if (r4 == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0140, code lost:
    
        r12.add(com.google.android.gms.internal.measurement.zzgr.zzb);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014e, code lost:
    
        if (r1 >= r19) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0150, code lost:
    
        r4 = com.google.android.gms.internal.measurement.zzgg.zza(r17, r1, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0156, code lost:
    
        if (r20 == r29.zza) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0159, code lost:
    
        r1 = com.google.android.gms.internal.measurement.zzgg.zza(r17, r4, r29);
        r4 = r29.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x015f, code lost:
    
        if (r4 < 0) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0163, code lost:
    
        if (r4 > (r17.length - r1)) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0165, code lost:
    
        if (r4 != 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0146, code lost:
    
        r12.add(com.google.android.gms.internal.measurement.zzgr.zzj(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x016c, code lost:
    
        throw com.google.android.gms.internal.measurement.zzib.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0171, code lost:
    
        throw com.google.android.gms.internal.measurement.zzib.zzb();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0206  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x01cf -> B:96:0x01ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x0216 -> B:113:0x01ed). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:156:0x028c -> B:150:0x0273). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0165 -> B:68:0x0140). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzs(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, zzgf zzgfVar) {
        int i17;
        int i18;
        int i19;
        int zza2;
        int i20 = i10;
        Unsafe unsafe = zzb;
        zzhy zzhyVar = (zzhy) unsafe.getObject(t10, j11);
        if (!zzhyVar.zza()) {
            int size = zzhyVar.size();
            zzhyVar = zzhyVar.zze(size == 0 ? 10 : size + size);
            unsafe.putObject(t10, j11, zzhyVar);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    zzha zzhaVar = (zzha) zzhyVar;
                    int zza3 = zzgg.zza(bArr, i20, zzgfVar);
                    int i21 = zzgfVar.zza + zza3;
                    while (zza3 < i21) {
                        zzhaVar.zzd(Double.longBitsToDouble(zzgg.zze(bArr, zza3)));
                        zza3 += 8;
                    }
                    if (zza3 == i21) {
                        return zza3;
                    }
                    throw zzib.zza();
                }
                if (i14 == 1) {
                    zzha zzhaVar2 = (zzha) zzhyVar;
                    long zze = zzgg.zze(bArr, i10);
                    while (true) {
                        zzhaVar2.zzd(Double.longBitsToDouble(zze));
                        int i22 = i20 + 8;
                        if (i22 >= i11) {
                            return i22;
                        }
                        i20 = zzgg.zza(bArr, i22, zzgfVar);
                        if (i12 != zzgfVar.zza) {
                            return i22;
                        }
                        zze = zzgg.zze(bArr, i20);
                    }
                }
                return i20;
            case 19:
            case Place.TYPE_FIRE_STATION /* 36 */:
                if (i14 == 2) {
                    zzhk zzhkVar = (zzhk) zzhyVar;
                    int zza4 = zzgg.zza(bArr, i20, zzgfVar);
                    int i23 = zzgfVar.zza + zza4;
                    while (zza4 < i23) {
                        zzhkVar.zzd(Float.intBitsToFloat(zzgg.zzd(bArr, zza4)));
                        zza4 += 4;
                    }
                    if (zza4 == i23) {
                        return zza4;
                    }
                    throw zzib.zza();
                }
                if (i14 == 5) {
                    zzhk zzhkVar2 = (zzhk) zzhyVar;
                    int zzd = zzgg.zzd(bArr, i10);
                    while (true) {
                        zzhkVar2.zzd(Float.intBitsToFloat(zzd));
                        i17 = i20 + 4;
                        if (i17 < i11) {
                            i20 = zzgg.zza(bArr, i17, zzgfVar);
                            if (i12 == zzgfVar.zza) {
                                zzd = zzgg.zzd(bArr, i20);
                            }
                        }
                    }
                    return i17;
                }
                return i20;
            case 20:
            case 21:
            case Place.TYPE_FLORIST /* 37 */:
            case Place.TYPE_FOOD /* 38 */:
                if (i14 == 2) {
                    zzil zzilVar = (zzil) zzhyVar;
                    int zza5 = zzgg.zza(bArr, i20, zzgfVar);
                    int i24 = zzgfVar.zza + zza5;
                    while (zza5 < i24) {
                        zza5 = zzgg.zzc(bArr, zza5, zzgfVar);
                        zzilVar.zzg(zzgfVar.zzb);
                    }
                    if (zza5 == i24) {
                        return zza5;
                    }
                    throw zzib.zza();
                }
                if (i14 == 0) {
                    zzil zzilVar2 = (zzil) zzhyVar;
                    do {
                        int zzc = zzgg.zzc(bArr, i20, zzgfVar);
                        zzilVar2.zzg(zzgfVar.zzb);
                        if (zzc < i11) {
                            i20 = zzgg.zza(bArr, zzc, zzgfVar);
                        }
                        return zzc;
                    } while (i12 == zzgfVar.zza);
                    return zzc;
                }
                return i20;
            case 22:
            case Place.TYPE_DEPARTMENT_STORE /* 29 */:
            case Place.TYPE_FUNERAL_HOME /* 39 */:
            case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                if (i14 == 2) {
                    return zzgg.zzl(bArr, i20, zzhyVar, zzgfVar);
                }
                if (i14 == 0) {
                    return zzgg.zzk(i12, bArr, i10, i11, zzhyVar, zzgfVar);
                }
                return i20;
            case 23:
            case 32:
            case Place.TYPE_FURNITURE_STORE /* 40 */:
            case Place.TYPE_HARDWARE_STORE /* 46 */:
                if (i14 == 2) {
                    zzil zzilVar3 = (zzil) zzhyVar;
                    int zza6 = zzgg.zza(bArr, i20, zzgfVar);
                    int i25 = zzgfVar.zza + zza6;
                    while (zza6 < i25) {
                        zzilVar3.zzg(zzgg.zze(bArr, zza6));
                        zza6 += 8;
                    }
                    if (zza6 == i25) {
                        return zza6;
                    }
                    throw zzib.zza();
                }
                if (i14 == 1) {
                    zzil zzilVar4 = (zzil) zzhyVar;
                    long zze2 = zzgg.zze(bArr, i10);
                    while (true) {
                        zzilVar4.zzg(zze2);
                        i18 = i20 + 8;
                        if (i18 < i11) {
                            i20 = zzgg.zza(bArr, i18, zzgfVar);
                            if (i12 == zzgfVar.zza) {
                                zze2 = zzgg.zze(bArr, i20);
                            }
                        }
                    }
                    return i18;
                }
                return i20;
            case 24:
            case Place.TYPE_ELECTRICIAN /* 31 */:
            case Place.TYPE_GAS_STATION /* 41 */:
            case Place.TYPE_HAIR_CARE /* 45 */:
                if (i14 == 2) {
                    zzhs zzhsVar = (zzhs) zzhyVar;
                    int zza7 = zzgg.zza(bArr, i20, zzgfVar);
                    int i26 = zzgfVar.zza + zza7;
                    while (zza7 < i26) {
                        zzhsVar.zzh(zzgg.zzd(bArr, zza7));
                        zza7 += 4;
                    }
                    if (zza7 == i26) {
                        return zza7;
                    }
                    throw zzib.zza();
                }
                if (i14 == 5) {
                    zzhs zzhsVar2 = (zzhs) zzhyVar;
                    int zzd2 = zzgg.zzd(bArr, i10);
                    while (true) {
                        zzhsVar2.zzh(zzd2);
                        i19 = i20 + 4;
                        if (i19 < i11) {
                            i20 = zzgg.zza(bArr, i19, zzgfVar);
                            if (i12 == zzgfVar.zza) {
                                zzd2 = zzgg.zzd(bArr, i20);
                            }
                        }
                    }
                    return i19;
                }
                return i20;
            case Place.TYPE_CLOTHING_STORE /* 25 */:
            case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                if (i14 != 2) {
                    if (i14 == 0) {
                        zzgh zzghVar = (zzgh) zzhyVar;
                        int zzc2 = zzgg.zzc(bArr, i20, zzgfVar);
                        break;
                    }
                    return i20;
                }
                zzgh zzghVar2 = (zzgh) zzhyVar;
                zza2 = zzgg.zza(bArr, i20, zzgfVar);
                int i27 = zzgfVar.zza + zza2;
                while (zza2 < i27) {
                    zza2 = zzgg.zzc(bArr, zza2, zzgfVar);
                    zzghVar2.zzd(zzgfVar.zzb != 0);
                }
                if (zza2 != i27) {
                    throw zzib.zza();
                }
                return zza2;
            case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                if (i14 == 2) {
                    long j12 = j10 & 536870912;
                    i20 = zzgg.zza(bArr, i20, zzgfVar);
                    if (j12 == 0) {
                        int i28 = zzgfVar.zza;
                        if (i28 < 0) {
                            throw zzib.zzb();
                        }
                        if (i28 != 0) {
                            zzhyVar.add(new String(bArr, i20, i28, zzhz.zza));
                            i20 += i28;
                            while (i20 < i11) {
                                int zza8 = zzgg.zza(bArr, i20, zzgfVar);
                                if (i12 == zzgfVar.zza) {
                                    i20 = zzgg.zza(bArr, zza8, zzgfVar);
                                    int i29 = zzgfVar.zza;
                                    if (i29 < 0) {
                                        throw zzib.zzb();
                                    }
                                    if (i29 != 0) {
                                        zzhyVar.add(new String(bArr, i20, i29, zzhz.zza));
                                        i20 += i29;
                                    }
                                }
                            }
                        }
                        zzhyVar.add("");
                        while (i20 < i11) {
                        }
                    } else {
                        int i30 = zzgfVar.zza;
                        if (i30 < 0) {
                            throw zzib.zzb();
                        }
                        if (i30 != 0) {
                            int i31 = i20 + i30;
                            if (!zzkk.zzb(bArr, i20, i31)) {
                                throw zzib.zzf();
                            }
                            zzhyVar.add(new String(bArr, i20, i30, zzhz.zza));
                            i20 = i31;
                            while (i20 < i11) {
                                int zza9 = zzgg.zza(bArr, i20, zzgfVar);
                                if (i12 == zzgfVar.zza) {
                                    i20 = zzgg.zza(bArr, zza9, zzgfVar);
                                    int i32 = zzgfVar.zza;
                                    if (i32 < 0) {
                                        throw zzib.zzb();
                                    }
                                    if (i32 != 0) {
                                        int i33 = i20 + i32;
                                        if (!zzkk.zzb(bArr, i20, i33)) {
                                            throw zzib.zzf();
                                        }
                                        zzhyVar.add(new String(bArr, i20, i32, zzhz.zza));
                                        i20 = i33;
                                    }
                                }
                            }
                        }
                        zzhyVar.add("");
                        while (i20 < i11) {
                        }
                    }
                }
                return i20;
            case Place.TYPE_COURTHOUSE /* 27 */:
                if (i14 == 2) {
                    return zzgg.zzm(zzv(i15), i12, bArr, i10, i11, zzhyVar, zzgfVar);
                }
                return i20;
            case Place.TYPE_DENTIST /* 28 */:
                if (i14 == 2) {
                    int zza10 = zzgg.zza(bArr, i20, zzgfVar);
                    int i34 = zzgfVar.zza;
                    if (i34 < 0) {
                        throw zzib.zzb();
                    }
                    if (i34 > bArr.length - zza10) {
                        throw zzib.zza();
                    }
                }
                return i20;
            case Place.TYPE_DOCTOR /* 30 */:
            case Place.TYPE_GYM /* 44 */:
                if (i14 != 2) {
                    if (i14 == 0) {
                        zza2 = zzgg.zzk(i12, bArr, i10, i11, zzhyVar, zzgfVar);
                    }
                    return i20;
                }
                zza2 = zzgg.zzl(bArr, i20, zzhyVar, zzgfVar);
                zzhr zzhrVar = (zzhr) t10;
                zzjw zzjwVar = zzhrVar.zzc;
                if (zzjwVar == zzjw.zza()) {
                    zzjwVar = null;
                }
                Object zzG = zzjj.zzG(i13, zzhyVar, zzx(i15), zzjwVar, this.zzn);
                if (zzG != null) {
                    zzhrVar.zzc = (zzjw) zzG;
                    return zza2;
                }
                return zza2;
            case 33:
            case Place.TYPE_HEALTH /* 47 */:
                if (i14 == 2) {
                    zzhs zzhsVar3 = (zzhs) zzhyVar;
                    int zza11 = zzgg.zza(bArr, i20, zzgfVar);
                    int i35 = zzgfVar.zza + zza11;
                    while (zza11 < i35) {
                        zza11 = zzgg.zza(bArr, zza11, zzgfVar);
                        zzhsVar3.zzh(zzgu.zzb(zzgfVar.zza));
                    }
                    if (zza11 == i35) {
                        return zza11;
                    }
                    throw zzib.zza();
                }
                if (i14 == 0) {
                    zzhs zzhsVar4 = (zzhs) zzhyVar;
                    do {
                        int zza12 = zzgg.zza(bArr, i20, zzgfVar);
                        zzhsVar4.zzh(zzgu.zzb(zzgfVar.zza));
                        if (zza12 < i11) {
                            i20 = zzgg.zza(bArr, zza12, zzgfVar);
                        }
                        return zza12;
                    } while (i12 == zzgfVar.zza);
                    return zza12;
                }
                return i20;
            case 34:
            case 48:
                if (i14 == 2) {
                    zzil zzilVar5 = (zzil) zzhyVar;
                    int zza13 = zzgg.zza(bArr, i20, zzgfVar);
                    int i36 = zzgfVar.zza + zza13;
                    while (zza13 < i36) {
                        zza13 = zzgg.zzc(bArr, zza13, zzgfVar);
                        zzilVar5.zzg(zzgu.zzc(zzgfVar.zzb));
                    }
                    if (zza13 == i36) {
                        return zza13;
                    }
                    throw zzib.zza();
                }
                if (i14 == 0) {
                    zzil zzilVar6 = (zzil) zzhyVar;
                    do {
                        int zzc3 = zzgg.zzc(bArr, i20, zzgfVar);
                        zzilVar6.zzg(zzgu.zzc(zzgfVar.zzb));
                        if (zzc3 < i11) {
                            i20 = zzgg.zza(bArr, zzc3, zzgfVar);
                        }
                        return zzc3;
                    } while (i12 == zzgfVar.zza);
                    return zzc3;
                }
                return i20;
            default:
                if (i14 == 3) {
                    zzjh zzv = zzv(i15);
                    int i37 = (i12 & (-8)) | 4;
                    int zzj = zzgg.zzj(zzv, bArr, i10, i11, i37, zzgfVar);
                    while (true) {
                        zzhyVar.add(zzgfVar.zzc);
                        if (zzj < i11) {
                            int zza14 = zzgg.zza(bArr, zzj, zzgfVar);
                            if (i12 == zzgfVar.zza) {
                                zzj = zzgg.zzj(zzv, bArr, zza14, i11, i37, zzgfVar);
                            }
                        }
                    }
                    return zzj;
                }
                return i20;
        }
    }

    private final <K, V> int zzt(T t10, byte[] bArr, int i10, int i11, int i12, long j10, zzgf zzgfVar) {
        Unsafe unsafe = zzb;
        Object zzw = zzw(i12);
        Object object = unsafe.getObject(t10, j10);
        if (!((zziq) object).zze()) {
            zziq<K, V> zzc = zziq.zza().zzc();
            zzir.zzb(zzc, object);
            unsafe.putObject(t10, j10, zzc);
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzu(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzgf zzgfVar) {
        int zzc;
        long j11;
        int i18;
        Object valueOf;
        int zza2;
        Object obj;
        Unsafe unsafe = zzb;
        long j12 = this.zzc[i17 + 2] & 1048575;
        switch (i16) {
            case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                if (i14 == 1) {
                    unsafe.putObject(t10, j10, Double.valueOf(Double.longBitsToDouble(zzgg.zze(bArr, i10))));
                    unsafe.putInt(t10, j12, i13);
                    return i10 + 8;
                }
                return i10;
            case Place.TYPE_JEWELRY_STORE /* 52 */:
                if (i14 == 5) {
                    unsafe.putObject(t10, j10, Float.valueOf(Float.intBitsToFloat(zzgg.zzd(bArr, i10))));
                    unsafe.putInt(t10, j12, i13);
                    return i10 + 4;
                }
                return i10;
            case Place.TYPE_LAUNDRY /* 53 */:
            case Place.TYPE_LAWYER /* 54 */:
                if (i14 == 0) {
                    zzc = zzgg.zzc(bArr, i10, zzgfVar);
                    j11 = zzgfVar.zzb;
                    valueOf = Long.valueOf(j11);
                    unsafe.putObject(t10, j10, valueOf);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_LIBRARY /* 55 */:
            case Place.TYPE_MOSQUE /* 62 */:
                if (i14 == 0) {
                    zzc = zzgg.zza(bArr, i10, zzgfVar);
                    i18 = zzgfVar.zza;
                    valueOf = Integer.valueOf(i18);
                    unsafe.putObject(t10, j10, valueOf);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_LIQUOR_STORE /* 56 */:
            case Place.TYPE_MOVING_COMPANY /* 65 */:
                if (i14 == 1) {
                    unsafe.putObject(t10, j10, Long.valueOf(zzgg.zze(bArr, i10)));
                    unsafe.putInt(t10, j12, i13);
                    return i10 + 8;
                }
                return i10;
            case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
            case 64:
                if (i14 == 5) {
                    unsafe.putObject(t10, j10, Integer.valueOf(zzgg.zzd(bArr, i10)));
                    unsafe.putInt(t10, j12, i13);
                    return i10 + 4;
                }
                return i10;
            case Place.TYPE_LOCKSMITH /* 58 */:
                if (i14 == 0) {
                    zzc = zzgg.zzc(bArr, i10, zzgfVar);
                    valueOf = Boolean.valueOf(zzgfVar.zzb != 0);
                    unsafe.putObject(t10, j10, valueOf);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_LODGING /* 59 */:
                if (i14 == 2) {
                    zza2 = zzgg.zza(bArr, i10, zzgfVar);
                    int i19 = zzgfVar.zza;
                    if (i19 == 0) {
                        obj = "";
                        unsafe.putObject(t10, j10, obj);
                        unsafe.putInt(t10, j12, i13);
                        return zza2;
                    }
                    if ((i15 & 536870912) != 0 && !zzkk.zzb(bArr, zza2, zza2 + i19)) {
                        throw zzib.zzf();
                    }
                    unsafe.putObject(t10, j10, new String(bArr, zza2, i19, zzhz.zza));
                    zza2 += i19;
                    unsafe.putInt(t10, j12, i13);
                    return zza2;
                }
                return i10;
            case Place.TYPE_MEAL_DELIVERY /* 60 */:
                if (i14 == 2) {
                    zza2 = zzgg.zzi(zzv(i17), bArr, i10, i11, zzgfVar);
                    Object object = unsafe.getInt(t10, j12) == i13 ? unsafe.getObject(t10, j10) : null;
                    obj = zzgfVar.zzc;
                    if (object != null) {
                        obj = zzhz.zzi(object, obj);
                    }
                    unsafe.putObject(t10, j10, obj);
                    unsafe.putInt(t10, j12, i13);
                    return zza2;
                }
                return i10;
            case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                if (i14 == 2) {
                    zzc = zzgg.zzh(bArr, i10, zzgfVar);
                    valueOf = zzgfVar.zzc;
                    unsafe.putObject(t10, j10, valueOf);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_MOVIE_RENTAL /* 63 */:
                if (i14 == 0) {
                    int zza3 = zzgg.zza(bArr, i10, zzgfVar);
                    int i20 = zzgfVar.zza;
                    zzhv zzx = zzx(i17);
                    if (zzx == null || zzx.zza(i20)) {
                        unsafe.putObject(t10, j10, Integer.valueOf(i20));
                        unsafe.putInt(t10, j12, i13);
                    } else {
                        zzf(t10).zzh(i12, Long.valueOf(i20));
                    }
                    return zza3;
                }
                return i10;
            case Place.TYPE_MUSEUM /* 66 */:
                if (i14 == 0) {
                    zzc = zzgg.zza(bArr, i10, zzgfVar);
                    i18 = zzgu.zzb(zzgfVar.zza);
                    valueOf = Integer.valueOf(i18);
                    unsafe.putObject(t10, j10, valueOf);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_NIGHT_CLUB /* 67 */:
                if (i14 == 0) {
                    zzc = zzgg.zzc(bArr, i10, zzgfVar);
                    j11 = zzgu.zzc(zzgfVar.zzb);
                    valueOf = Long.valueOf(j11);
                    unsafe.putObject(t10, j10, valueOf);
                    unsafe.putInt(t10, j12, i13);
                    return zzc;
                }
                return i10;
            case Place.TYPE_PAINTER /* 68 */:
                if (i14 == 3) {
                    zza2 = zzgg.zzj(zzv(i17), bArr, i10, i11, (i12 & (-8)) | 4, zzgfVar);
                    Object object2 = unsafe.getInt(t10, j12) == i13 ? unsafe.getObject(t10, j10) : null;
                    obj = zzgfVar.zzc;
                    if (object2 != null) {
                        obj = zzhz.zzi(object2, obj);
                    }
                    unsafe.putObject(t10, j10, obj);
                    unsafe.putInt(t10, j12, i13);
                    return zza2;
                }
                return i10;
            default:
                return i10;
        }
    }

    private final zzjh zzv(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzjh zzjhVar = (zzjh) this.zzd[i12];
        if (zzjhVar != null) {
            return zzjhVar;
        }
        zzjh<T> zzb2 = zzje.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final Object zzw(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private final zzhv zzx(int i10) {
        int i11 = i10 / 3;
        return (zzhv) this.zzd[i11 + i11 + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0298, code lost:
    
        if (r0 != r15) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x029a, code lost:
    
        r15 = r29;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r1 = r19;
        r6 = r23;
        r7 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x02b4, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x02e9, code lost:
    
        if (r0 != r15) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0306, code lost:
    
        if (r0 != r15) goto L102;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:60:0x0087. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v15, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzy(T t10, byte[] bArr, int i10, int i11, zzgf zzgfVar) {
        byte b10;
        int i12;
        int i13;
        int i14;
        Unsafe unsafe;
        int i15;
        int i16;
        int i17;
        int zzc;
        long j10;
        int zzi;
        Object zzi2;
        int i18;
        int i19;
        int i20;
        zziz<T> zzizVar = this;
        T t11 = t10;
        byte[] bArr2 = bArr;
        int i21 = i11;
        zzgf zzgfVar2 = zzgfVar;
        Unsafe unsafe2 = zzb;
        int i22 = 1048575;
        int i23 = -1;
        int i24 = i10;
        int i25 = -1;
        int i26 = 0;
        int i27 = 0;
        int i28 = 1048575;
        while (i24 < i21) {
            int i29 = i24 + 1;
            byte b11 = bArr2[i24];
            if (b11 < 0) {
                i12 = zzgg.zzb(b11, bArr2, i29, zzgfVar2);
                b10 = zzgfVar2.zza;
            } else {
                b10 = b11;
                i12 = i29;
            }
            int i30 = b10 >>> 3;
            int i31 = b10 & 7;
            int zzP = i30 > i25 ? zzizVar.zzP(i30, i26 / 3) : zzizVar.zzO(i30);
            if (zzP == i23) {
                i13 = i12;
                i14 = i30;
                unsafe = unsafe2;
                i15 = 0;
            } else {
                int i32 = zzizVar.zzc[zzP + 1];
                int zzC = zzC(i32);
                long j11 = i32 & i22;
                if (zzC <= 17) {
                    int i33 = zzizVar.zzc[zzP + 2];
                    int i34 = 1 << (i33 >>> 20);
                    i22 = 1048575;
                    int i35 = i33 & 1048575;
                    if (i35 != i28) {
                        if (i28 != 1048575) {
                            unsafe2.putInt(t11, i28, i27);
                            i22 = 1048575;
                        }
                        if (i35 != i22) {
                            i27 = unsafe2.getInt(t11, i35);
                        }
                        i28 = i35;
                    }
                    switch (zzC) {
                        case 0:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            i17 = i27;
                            if (i31 != 1) {
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                zzkf.zzm(t11, j11, Double.longBitsToDouble(zzgg.zze(bArr2, i12)));
                                i24 = i12 + 8;
                                i27 = i17 | i34;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 1:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            i17 = i27;
                            if (i31 != 5) {
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                zzkf.zzk(t11, j11, Float.intBitsToFloat(zzgg.zzd(bArr2, i12)));
                                i24 = i12 + 4;
                                i27 = i17 | i34;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            i17 = i27;
                            if (i31 != 0) {
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                zzc = zzgg.zzc(bArr2, i12, zzgfVar2);
                                unsafe2.putLong(t10, j11, zzgfVar2.zzb);
                                i27 = i17 | i34;
                                i26 = i16;
                                i24 = zzc;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 4:
                        case 11:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            i17 = i27;
                            if (i31 != 0) {
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                i24 = zzgg.zza(bArr2, i12, zzgfVar2);
                                unsafe2.putInt(t11, j11, zzgfVar2.zza);
                                i27 = i17 | i34;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            i17 = i27;
                            if (i31 != 1) {
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                unsafe2.putLong(t10, j11, zzgg.zze(bArr2, i12));
                                i24 = i12 + 8;
                                i27 = i17 | i34;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            i17 = i27;
                            if (i31 != 5) {
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                unsafe2.putInt(t11, j11, zzgg.zzd(bArr2, i12));
                                i24 = i12 + 4;
                                i27 = i17 | i34;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 7:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            i17 = i27;
                            if (i31 != 0) {
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                int zzc2 = zzgg.zzc(bArr2, i12, zzgfVar2);
                                zzkf.zzi(t11, j11, zzgfVar2.zzb != 0);
                                i27 = i17 | i34;
                                i24 = zzc2;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 8:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            i17 = i27;
                            if (i31 != 2) {
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                i24 = (536870912 & i32) == 0 ? zzgg.zzf(bArr2, i12, zzgfVar2) : zzgg.zzg(bArr2, i12, zzgfVar2);
                                unsafe2.putObject(t11, j11, zzgfVar2.zzc);
                                i27 = i17 | i34;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 9:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            j10 = j11;
                            if (i31 != 2) {
                                i17 = i27;
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                zzi = zzgg.zzi(zzizVar.zzv(i16), bArr2, i12, i21, zzgfVar2);
                                Object object = unsafe2.getObject(t11, j10);
                                zzi2 = object == null ? zzgfVar2.zzc : zzhz.zzi(object, zzgfVar2.zzc);
                                unsafe2.putObject(t11, j10, zzi2);
                                i27 |= i34;
                                i24 = zzi;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 10:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            j10 = j11;
                            if (i31 != 2) {
                                i17 = i27;
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                zzi = zzgg.zzh(bArr2, i12, zzgfVar2);
                                zzi2 = zzgfVar2.zzc;
                                unsafe2.putObject(t11, j10, zzi2);
                                i27 |= i34;
                                i24 = zzi;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 12:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            if (i31 != 0) {
                                i17 = i27;
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                zzi = zzgg.zza(bArr2, i12, zzgfVar2);
                                unsafe2.putInt(t11, j11, zzgfVar2.zza);
                                i27 |= i34;
                                i24 = zzi;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 15:
                            i14 = i30;
                            zzgfVar2 = zzgfVar;
                            i16 = zzP;
                            if (i31 != 0) {
                                i17 = i27;
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                i24 = zzgg.zza(bArr2, i12, zzgfVar2);
                                unsafe2.putInt(t11, j11, zzgu.zzb(zzgfVar2.zza));
                                i27 |= i34;
                                i26 = i16;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        case 16:
                            if (i31 != 0) {
                                i14 = i30;
                                i16 = zzP;
                                i17 = i27;
                                i27 = i17;
                                i13 = i12;
                                i15 = i16;
                                unsafe = unsafe2;
                                break;
                            } else {
                                zzgfVar2 = zzgfVar;
                                zzc = zzgg.zzc(bArr2, i12, zzgfVar2);
                                i16 = zzP;
                                i14 = i30;
                                unsafe2.putLong(t10, j11, zzgu.zzc(zzgfVar2.zzb));
                                i27 |= i34;
                                i26 = i16;
                                i24 = zzc;
                                i25 = i14;
                                i23 = -1;
                                break;
                            }
                        default:
                            i14 = i30;
                            i16 = zzP;
                            i17 = i27;
                            i27 = i17;
                            i13 = i12;
                            i15 = i16;
                            unsafe = unsafe2;
                            break;
                    }
                } else {
                    i14 = i30;
                    int i36 = i27;
                    i22 = 1048575;
                    zzgfVar2 = zzgfVar;
                    if (zzC == 27) {
                        if (i31 == 2) {
                            zzhy zzhyVar = (zzhy) unsafe2.getObject(t11, j11);
                            if (!zzhyVar.zza()) {
                                int size = zzhyVar.size();
                                zzhyVar = zzhyVar.zze(size == 0 ? 10 : size + size);
                                unsafe2.putObject(t11, j11, zzhyVar);
                            }
                            i24 = zzgg.zzm(zzizVar.zzv(zzP), b10, bArr, i12, i11, zzhyVar, zzgfVar);
                            i26 = zzP;
                            i27 = i36;
                            i25 = i14;
                            i23 = -1;
                            zzizVar = this;
                        } else {
                            i20 = i12;
                            i18 = i28;
                            i15 = zzP;
                            unsafe = unsafe2;
                            i19 = i36;
                        }
                    } else if (zzC <= 49) {
                        i19 = i36;
                        int i37 = i12;
                        i18 = i28;
                        i15 = zzP;
                        unsafe = unsafe2;
                        i24 = zzs(t10, bArr, i12, i11, b10, i14, i31, zzP, i32, zzC, j11, zzgfVar);
                    } else {
                        i18 = i28;
                        i15 = zzP;
                        unsafe = unsafe2;
                        i19 = i36;
                        i20 = i12;
                        if (zzC != 50) {
                            i24 = zzu(t10, bArr, i20, i11, b10, i14, i31, i32, zzC, j11, i15, zzgfVar);
                        } else if (i31 == 2) {
                            i24 = zzt(t10, bArr, i20, i11, i15, j11, zzgfVar);
                        }
                    }
                    i13 = i20;
                    i27 = i19;
                    i28 = i18;
                }
                i26 = i15;
                unsafe2 = unsafe;
                i23 = -1;
                i22 = 1048575;
            }
            i24 = zzgg.zzn(b10, bArr, i13, i11, zzf(t10), zzgfVar);
            zzizVar = this;
            t11 = t10;
            bArr2 = bArr;
            i21 = i11;
            zzgfVar2 = zzgfVar;
            i25 = i14;
            i26 = i15;
            unsafe2 = unsafe;
            i23 = -1;
            i22 = 1048575;
        }
        int i38 = i27;
        Unsafe unsafe3 = unsafe2;
        if (i28 != 1048575) {
            unsafe3.putInt(t10, i28, i38);
        }
        if (i24 == i11) {
            return i24;
        }
        throw zzib.zze();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzz(Object obj, int i10, zzjh zzjhVar) {
        return zzjhVar.zzj(zzkf.zzn(obj, i10 & 1048575));
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final T zza() {
        return (T) ((zzhr) this.zzg).zzl(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final boolean zzb(T t10, T t11) {
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzA = zzA(i10);
            long j10 = zzA & 1048575;
            switch (zzC(zzA)) {
                case 0:
                    if (zzI(t10, t11, i10) && Double.doubleToLongBits(zzkf.zzl(t10, j10)) == Double.doubleToLongBits(zzkf.zzl(t11, j10))) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzI(t10, t11, i10) && Float.floatToIntBits(zzkf.zzj(t10, j10)) == Float.floatToIntBits(zzkf.zzj(t11, j10))) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzI(t10, t11, i10) && zzkf.zzf(t10, j10) == zzkf.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzI(t10, t11, i10) && zzkf.zzf(t10, j10) == zzkf.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzI(t10, t11, i10) && zzkf.zzd(t10, j10) == zzkf.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzI(t10, t11, i10) && zzkf.zzf(t10, j10) == zzkf.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzI(t10, t11, i10) && zzkf.zzd(t10, j10) == zzkf.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzI(t10, t11, i10) && zzkf.zzh(t10, j10) == zzkf.zzh(t11, j10)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzI(t10, t11, i10) && zzjj.zzD(zzkf.zzn(t10, j10), zzkf.zzn(t11, j10))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzI(t10, t11, i10) && zzjj.zzD(zzkf.zzn(t10, j10), zzkf.zzn(t11, j10))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzI(t10, t11, i10) && zzjj.zzD(zzkf.zzn(t10, j10), zzkf.zzn(t11, j10))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzI(t10, t11, i10) && zzkf.zzd(t10, j10) == zzkf.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzI(t10, t11, i10) && zzkf.zzd(t10, j10) == zzkf.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzI(t10, t11, i10) && zzkf.zzd(t10, j10) == zzkf.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzI(t10, t11, i10) && zzkf.zzf(t10, j10) == zzkf.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzI(t10, t11, i10) && zzkf.zzd(t10, j10) == zzkf.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzI(t10, t11, i10) && zzkf.zzf(t10, j10) == zzkf.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzI(t10, t11, i10) && zzjj.zzD(zzkf.zzn(t10, j10), zzkf.zzn(t11, j10))) {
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
                    if (!zzjj.zzD(zzkf.zzn(t10, j10), zzkf.zzn(t11, j10))) {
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
                    long zzB = zzB(i10) & 1048575;
                    if (zzkf.zzd(t10, zzB) == zzkf.zzd(t11, zzB) && zzjj.zzD(zzkf.zzn(t10, j10), zzkf.zzn(t11, j10))) {
                        break;
                    }
                    return false;
            }
        }
        if (!this.zzn.zzd(t10).equals(this.zzn.zzd(t11))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zzb(t10);
        this.zzo.zzb(t11);
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00eb, code lost:
    
        if (r3 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ed, code lost:
    
        r7 = r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f1, code lost:
    
        r2 = (r2 * 53) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0109, code lost:
    
        if (r3 != null) goto L68;
     */
    @Override // com.google.android.gms.internal.measurement.zzjh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzc(T t10) {
        int i10;
        double zzl;
        float zzj;
        boolean zzh;
        Object zzn;
        int zzd;
        long zzf;
        int length = this.zzc.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int zzA = zzA(i12);
            int i13 = this.zzc[i12];
            long j10 = 1048575 & zzA;
            int i14 = 37;
            switch (zzC(zzA)) {
                case 0:
                    i10 = i11 * 53;
                    zzl = zzkf.zzl(t10, j10);
                    zzf = Double.doubleToLongBits(zzl);
                    zzd = zzhz.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case 1:
                    i10 = i11 * 53;
                    zzj = zzkf.zzj(t10, j10);
                    zzd = Float.floatToIntBits(zzj);
                    i11 = i10 + zzd;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i11 * 53;
                    zzf = zzkf.zzf(t10, j10);
                    zzd = zzhz.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i10 = i11 * 53;
                    zzd = zzkf.zzd(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case 7:
                    i10 = i11 * 53;
                    zzh = zzkf.zzh(t10, j10);
                    zzd = zzhz.zzf(zzh);
                    i11 = i10 + zzd;
                    break;
                case 8:
                    i10 = i11 * 53;
                    zzd = ((String) zzkf.zzn(t10, j10)).hashCode();
                    i11 = i10 + zzd;
                    break;
                case 9:
                    zzn = zzkf.zzn(t10, j10);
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
                    zzd = zzkf.zzn(t10, j10).hashCode();
                    i11 = i10 + zzd;
                    break;
                case 17:
                    zzn = zzkf.zzn(t10, j10);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzM(t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzl = zzD(t10, j10);
                        zzf = Double.doubleToLongBits(zzl);
                        zzd = zzhz.zze(zzf);
                        i11 = i10 + zzd;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzM(t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzj = zzE(t10, j10);
                        zzd = Float.floatToIntBits(zzj);
                        i11 = i10 + zzd;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzG(t10, j10);
                    zzd = zzhz.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzG(t10, j10);
                    zzd = zzhz.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzF(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzG(t10, j10);
                    zzd = zzhz.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzF(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzM(t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzh = zzH(t10, j10);
                        zzd = zzhz.zzf(zzh);
                        i11 = i10 + zzd;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LODGING /* 59 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = ((String) zzkf.zzn(t10, j10)).hashCode();
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzkf.zzn(t10, j10).hashCode();
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzkf.zzn(t10, j10).hashCode();
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzF(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzF(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case 64:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzF(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzG(t10, j10);
                    zzd = zzhz.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzF(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzG(t10, j10);
                    zzd = zzhz.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzM(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzkf.zzn(t10, j10).hashCode();
                    i11 = i10 + zzd;
                    break;
            }
        }
        int hashCode = (i11 * 53) + this.zzn.zzd(t10).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzo.zzb(t10);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzd(T t10, T t11) {
        t11.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzA = zzA(i10);
            long j10 = 1048575 & zzA;
            int i11 = this.zzc[i10];
            switch (zzC(zzA)) {
                case 0:
                    if (zzK(t11, i10)) {
                        zzkf.zzm(t10, j10, zzkf.zzl(t11, j10));
                        zzL(t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzK(t11, i10)) {
                        zzkf.zzk(t10, j10, zzkf.zzj(t11, j10));
                        zzL(t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zzg(t10, j10, zzkf.zzf(t11, j10));
                    zzL(t10, i10);
                    break;
                case 3:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zzg(t10, j10, zzkf.zzf(t11, j10));
                    zzL(t10, i10);
                    break;
                case 4:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zze(t10, j10, zzkf.zzd(t11, j10));
                    zzL(t10, i10);
                    break;
                case 5:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zzg(t10, j10, zzkf.zzf(t11, j10));
                    zzL(t10, i10);
                    break;
                case 6:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zze(t10, j10, zzkf.zzd(t11, j10));
                    zzL(t10, i10);
                    break;
                case 7:
                    if (zzK(t11, i10)) {
                        zzkf.zzi(t10, j10, zzkf.zzh(t11, j10));
                        zzL(t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zzo(t10, j10, zzkf.zzn(t11, j10));
                    zzL(t10, i10);
                    break;
                case 9:
                case 17:
                    zzo(t10, t11, i10);
                    break;
                case 10:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zzo(t10, j10, zzkf.zzn(t11, j10));
                    zzL(t10, i10);
                    break;
                case 11:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zze(t10, j10, zzkf.zzd(t11, j10));
                    zzL(t10, i10);
                    break;
                case 12:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zze(t10, j10, zzkf.zzd(t11, j10));
                    zzL(t10, i10);
                    break;
                case 13:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zze(t10, j10, zzkf.zzd(t11, j10));
                    zzL(t10, i10);
                    break;
                case 14:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zzg(t10, j10, zzkf.zzf(t11, j10));
                    zzL(t10, i10);
                    break;
                case 15:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zze(t10, j10, zzkf.zzd(t11, j10));
                    zzL(t10, i10);
                    break;
                case 16:
                    if (!zzK(t11, i10)) {
                        break;
                    }
                    zzkf.zzg(t10, j10, zzkf.zzf(t11, j10));
                    zzL(t10, i10);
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
                    this.zzm.zzb(t10, t11, j10);
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzjj.zzI(this.zzq, t10, t11, j10);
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
                    if (!zzM(t11, i11, i10)) {
                        break;
                    }
                    zzkf.zzo(t10, j10, zzkf.zzn(t11, j10));
                    zzN(t10, i11, i10);
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                case Place.TYPE_PAINTER /* 68 */:
                    zzp(t10, t11, i10);
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                case Place.TYPE_MOSQUE /* 62 */:
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                case 64:
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                case Place.TYPE_MUSEUM /* 66 */:
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zzM(t11, i11, i10)) {
                        break;
                    }
                    zzkf.zzo(t10, j10, zzkf.zzn(t11, j10));
                    zzN(t10, i11, i10);
                    break;
            }
        }
        zzjj.zzF(this.zzn, t10, t11);
        if (this.zzh) {
            zzjj.zzE(this.zzo, t10, t11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final int zze(T t10) {
        return this.zzi ? zzr(t10) : zzq(t10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x04b6, code lost:
    
        if (r6 == 1048575) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x04b8, code lost:
    
        r26.putInt(r12, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x04be, code lost:
    
        r3 = r9.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x04c2, code lost:
    
        if (r3 >= r9.zzl) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x04c4, code lost:
    
        r4 = r9.zzj[r3];
        r5 = r9.zzc[r4];
        r5 = com.google.android.gms.internal.measurement.zzkf.zzn(r12, r9.zzA(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x04d6, code lost:
    
        if (r5 != null) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x04dd, code lost:
    
        if (r9.zzx(r4) != null) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x04e2, code lost:
    
        r5 = (com.google.android.gms.internal.measurement.zziq) r5;
        r0 = (com.google.android.gms.internal.measurement.zzip) r9.zzw(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x04ea, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x04df, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x04ed, code lost:
    
        if (r7 != 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x04ef, code lost:
    
        if (r0 != r34) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x04f6, code lost:
    
        throw com.google.android.gms.internal.measurement.zzib.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x04fb, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x04f7, code lost:
    
        if (r0 > r34) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x04f9, code lost:
    
        if (r1 != r7) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0500, code lost:
    
        throw com.google.android.gms.internal.measurement.zzib.zze();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zzg(T t10, byte[] bArr, int i10, int i11, int i12, zzgf zzgfVar) {
        Unsafe unsafe;
        int i13;
        Object obj;
        zziz<T> zzizVar;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        Object obj2;
        zzgf zzgfVar2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        long j10;
        Object zzi;
        byte[] bArr2;
        int i27;
        byte[] bArr3;
        long j11;
        int zzc;
        Unsafe unsafe2;
        Object obj3;
        byte[] bArr4;
        long j12;
        byte[] bArr5;
        int i28;
        long j13;
        int i29;
        int i30;
        int i31;
        zziz<T> zzizVar2 = this;
        Object obj4 = t10;
        byte[] bArr6 = bArr;
        int i32 = i11;
        int i33 = i12;
        zzgf zzgfVar3 = zzgfVar;
        Unsafe unsafe3 = zzb;
        int i34 = i10;
        int i35 = 0;
        int i36 = -1;
        int i37 = 0;
        int i38 = 0;
        int i39 = 1048575;
        while (true) {
            if (i34 < i32) {
                int i40 = i34 + 1;
                byte b10 = bArr6[i34];
                if (b10 < 0) {
                    int zzb2 = zzgg.zzb(b10, bArr6, i40, zzgfVar3);
                    i14 = zzgfVar3.zza;
                    i40 = zzb2;
                } else {
                    i14 = b10;
                }
                int i41 = i14 >>> 3;
                int i42 = i14 & 7;
                int zzP = i41 > i36 ? zzizVar2.zzP(i41, i37 / 3) : zzizVar2.zzO(i41);
                if (zzP == -1) {
                    i15 = i41;
                    i16 = i40;
                    i17 = i14;
                    i18 = i38;
                    unsafe = unsafe3;
                    i13 = i33;
                    i19 = 0;
                } else {
                    int i43 = zzizVar2.zzc[zzP + 1];
                    int zzC = zzC(i43);
                    int i44 = i40;
                    long j14 = i43 & 1048575;
                    int i45 = i14;
                    if (zzC <= 17) {
                        int i46 = zzizVar2.zzc[zzP + 2];
                        int i47 = 1 << (i46 >>> 20);
                        int i48 = i46 & 1048575;
                        if (i48 != i39) {
                            if (i39 != 1048575) {
                                unsafe3.putInt(obj4, i39, i38);
                            }
                            i38 = unsafe3.getInt(obj4, i48);
                            i21 = i48;
                        } else {
                            i21 = i39;
                        }
                        int i49 = i38;
                        switch (zzC) {
                            case 0:
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                bArr2 = bArr;
                                i25 = i21;
                                i26 = zzP;
                                if (i42 != 1) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i50 = i25;
                                    i18 = i49;
                                    i39 = i50;
                                    break;
                                } else {
                                    zzkf.zzm(obj4, j14, Double.longBitsToDouble(zzgg.zze(bArr2, i23)));
                                    i27 = i23 + 8;
                                    i38 = i49 | i47;
                                    i37 = i26;
                                    i36 = i22;
                                    i39 = i25;
                                    i33 = i12;
                                    bArr6 = bArr2;
                                    i34 = i27;
                                    i35 = i24;
                                    i32 = i11;
                                }
                            case 1:
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                bArr2 = bArr;
                                i25 = i21;
                                i26 = zzP;
                                if (i42 != 5) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i502 = i25;
                                    i18 = i49;
                                    i39 = i502;
                                    break;
                                } else {
                                    zzkf.zzk(obj4, j14, Float.intBitsToFloat(zzgg.zzd(bArr2, i23)));
                                    i27 = i23 + 4;
                                    i38 = i49 | i47;
                                    i37 = i26;
                                    i36 = i22;
                                    i39 = i25;
                                    i33 = i12;
                                    bArr6 = bArr2;
                                    i34 = i27;
                                    i35 = i24;
                                    i32 = i11;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                j11 = j14;
                                if (i42 != 0) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i5022 = i25;
                                    i18 = i49;
                                    i39 = i5022;
                                    break;
                                } else {
                                    zzc = zzgg.zzc(bArr3, i23, zzgfVar3);
                                    unsafe2 = unsafe3;
                                    obj3 = t10;
                                    bArr4 = bArr3;
                                    j12 = zzgfVar3.zzb;
                                    unsafe2.putLong(obj3, j11, j12);
                                    i38 = i49 | i47;
                                    i34 = zzc;
                                    i37 = i26;
                                    i36 = i22;
                                    i35 = i24;
                                    i39 = i25;
                                    i32 = i11;
                                    i33 = i12;
                                    bArr6 = bArr4;
                                }
                            case 4:
                            case 11:
                                bArr3 = bArr;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                if (i42 != 0) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i50222 = i25;
                                    i18 = i49;
                                    i39 = i50222;
                                    break;
                                } else {
                                    i34 = zzgg.zza(bArr3, i23, zzgfVar3);
                                    unsafe3.putInt(obj4, j14, zzgfVar3.zza);
                                    i38 = i49 | i47;
                                    i37 = i26;
                                    i36 = i22;
                                    i35 = i24;
                                    i39 = i25;
                                    i32 = i11;
                                    i33 = i12;
                                    bArr6 = bArr3;
                                }
                            case 5:
                            case 14:
                                bArr5 = bArr;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                if (i42 != 1) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i502222 = i25;
                                    i18 = i49;
                                    i39 = i502222;
                                    break;
                                } else {
                                    bArr4 = bArr5;
                                    unsafe3.putLong(t10, j14, zzgg.zze(bArr5, i23));
                                    i34 = i23 + 8;
                                    i38 = i49 | i47;
                                    i37 = i26;
                                    i36 = i22;
                                    i35 = i24;
                                    i39 = i25;
                                    i32 = i11;
                                    i33 = i12;
                                    bArr6 = bArr4;
                                }
                            case 6:
                            case 13:
                                bArr5 = bArr;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                if (i42 != 5) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i5022222 = i25;
                                    i18 = i49;
                                    i39 = i5022222;
                                    break;
                                } else {
                                    unsafe3.putInt(obj4, j14, zzgg.zzd(bArr5, i23));
                                    i34 = i23 + 4;
                                    int i51 = i49 | i47;
                                    i37 = i26;
                                    i36 = i22;
                                    i39 = i25;
                                    i33 = i12;
                                    bArr6 = bArr5;
                                    i38 = i51;
                                    i35 = i24;
                                    i32 = i11;
                                }
                            case 7:
                                bArr5 = bArr;
                                i28 = i11;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                if (i42 != 0) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i50222222 = i25;
                                    i18 = i49;
                                    i39 = i50222222;
                                    break;
                                } else {
                                    i34 = zzgg.zzc(bArr5, i23, zzgfVar3);
                                    zzkf.zzi(obj4, j14, zzgfVar3.zzb != 0);
                                    int i52 = i49 | i47;
                                    i37 = i26;
                                    i39 = i25;
                                    i33 = i12;
                                    int i53 = i24;
                                    i32 = i28;
                                    i35 = i53;
                                    byte[] bArr7 = bArr5;
                                    i38 = i52;
                                    i36 = i22;
                                    bArr6 = bArr7;
                                }
                            case 8:
                                bArr5 = bArr;
                                i28 = i11;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                if (i42 != 2) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i502222222 = i25;
                                    i18 = i49;
                                    i39 = i502222222;
                                    break;
                                } else {
                                    i34 = (536870912 & i43) == 0 ? zzgg.zzf(bArr5, i23, zzgfVar3) : zzgg.zzg(bArr5, i23, zzgfVar3);
                                    unsafe3.putObject(obj4, j14, zzgfVar3.zzc);
                                    int i522 = i49 | i47;
                                    i37 = i26;
                                    i39 = i25;
                                    i33 = i12;
                                    int i532 = i24;
                                    i32 = i28;
                                    i35 = i532;
                                    byte[] bArr72 = bArr5;
                                    i38 = i522;
                                    i36 = i22;
                                    bArr6 = bArr72;
                                }
                            case 9:
                                bArr5 = bArr;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                if (i42 != 2) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i5022222222 = i25;
                                    i18 = i49;
                                    i39 = i5022222222;
                                    break;
                                } else {
                                    i28 = i11;
                                    i34 = zzgg.zzi(zzizVar2.zzv(i26), bArr5, i23, i28, zzgfVar3);
                                    unsafe3.putObject(obj4, j14, (i49 & i47) == 0 ? zzgfVar3.zzc : zzhz.zzi(unsafe3.getObject(obj4, j14), zzgfVar3.zzc));
                                    int i5222 = i49 | i47;
                                    i37 = i26;
                                    i39 = i25;
                                    i33 = i12;
                                    int i5322 = i24;
                                    i32 = i28;
                                    i35 = i5322;
                                    byte[] bArr722 = bArr5;
                                    i38 = i5222;
                                    i36 = i22;
                                    bArr6 = bArr722;
                                }
                            case 10:
                                bArr5 = bArr;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                if (i42 != 2) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i50222222222 = i25;
                                    i18 = i49;
                                    i39 = i50222222222;
                                    break;
                                } else {
                                    i34 = zzgg.zzh(bArr5, i23, zzgfVar3);
                                    unsafe3.putObject(obj4, j14, zzgfVar3.zzc);
                                    int i512 = i49 | i47;
                                    i37 = i26;
                                    i36 = i22;
                                    i39 = i25;
                                    i33 = i12;
                                    bArr6 = bArr5;
                                    i38 = i512;
                                    i35 = i24;
                                    i32 = i11;
                                }
                            case 12:
                                bArr5 = bArr;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                j13 = j14;
                                if (i42 != 0) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i502222222222 = i25;
                                    i18 = i49;
                                    i39 = i502222222222;
                                    break;
                                } else {
                                    i34 = zzgg.zza(bArr5, i23, zzgfVar3);
                                    i29 = zzgfVar3.zza;
                                    zzhv zzx = zzizVar2.zzx(i26);
                                    if (zzx != null && !zzx.zza(i29)) {
                                        zzf(t10).zzh(i24, Long.valueOf(i29));
                                        i37 = i26;
                                        i36 = i22;
                                        i35 = i24;
                                        i32 = i11;
                                        i33 = i12;
                                        bArr6 = bArr5;
                                        i38 = i49;
                                        i39 = i25;
                                    }
                                    unsafe3.putInt(obj4, j13, i29);
                                    int i5122 = i49 | i47;
                                    i37 = i26;
                                    i36 = i22;
                                    i39 = i25;
                                    i33 = i12;
                                    bArr6 = bArr5;
                                    i38 = i5122;
                                    i35 = i24;
                                    i32 = i11;
                                }
                                break;
                            case 15:
                                bArr5 = bArr;
                                i22 = i41;
                                i23 = i44;
                                i24 = i45;
                                i25 = i21;
                                i26 = zzP;
                                j13 = j14;
                                if (i42 != 0) {
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i5022222222222 = i25;
                                    i18 = i49;
                                    i39 = i5022222222222;
                                    break;
                                } else {
                                    i34 = zzgg.zza(bArr5, i23, zzgfVar3);
                                    i29 = zzgu.zzb(zzgfVar3.zza);
                                    unsafe3.putInt(obj4, j13, i29);
                                    int i51222 = i49 | i47;
                                    i37 = i26;
                                    i36 = i22;
                                    i39 = i25;
                                    i33 = i12;
                                    bArr6 = bArr5;
                                    i38 = i51222;
                                    i35 = i24;
                                    i32 = i11;
                                }
                            case 16:
                                i22 = i41;
                                i23 = i44;
                                j11 = j14;
                                if (i42 != 0) {
                                    i24 = i45;
                                    i25 = i21;
                                    i26 = zzP;
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i50222222222222 = i25;
                                    i18 = i49;
                                    i39 = i50222222222222;
                                    break;
                                } else {
                                    bArr4 = bArr;
                                    zzc = zzgg.zzc(bArr4, i23, zzgfVar3);
                                    unsafe2 = unsafe3;
                                    obj3 = t10;
                                    i24 = i45;
                                    i25 = i21;
                                    i26 = zzP;
                                    j12 = zzgu.zzc(zzgfVar3.zzb);
                                    unsafe2.putLong(obj3, j11, j12);
                                    i38 = i49 | i47;
                                    i34 = zzc;
                                    i37 = i26;
                                    i36 = i22;
                                    i35 = i24;
                                    i39 = i25;
                                    i32 = i11;
                                    i33 = i12;
                                    bArr6 = bArr4;
                                }
                            default:
                                if (i42 != 3) {
                                    i22 = i41;
                                    i23 = i44;
                                    i24 = i45;
                                    i25 = i21;
                                    i26 = zzP;
                                    i16 = i23;
                                    unsafe = unsafe3;
                                    i19 = i26;
                                    i15 = i22;
                                    i17 = i24;
                                    i13 = i12;
                                    int i502222222222222 = i25;
                                    i18 = i49;
                                    i39 = i502222222222222;
                                    break;
                                } else {
                                    i34 = zzgg.zzj(zzizVar2.zzv(zzP), bArr, i44, i11, (i41 << 3) | 4, zzgfVar);
                                    if ((i49 & i47) == 0) {
                                        zzi = zzgfVar3.zzc;
                                        j10 = j14;
                                    } else {
                                        j10 = j14;
                                        zzi = zzhz.zzi(unsafe3.getObject(obj4, j10), zzgfVar3.zzc);
                                    }
                                    unsafe3.putObject(obj4, j10, zzi);
                                    i38 = i49 | i47;
                                    i32 = i11;
                                    i35 = i45;
                                    i37 = zzP;
                                    i39 = i21;
                                    i36 = i41;
                                    bArr6 = bArr;
                                    i33 = i12;
                                }
                        }
                    } else {
                        i18 = i38;
                        int i54 = i39;
                        if (zzC == 27) {
                            if (i42 == 2) {
                                zzhy zzhyVar = (zzhy) unsafe3.getObject(obj4, j14);
                                if (!zzhyVar.zza()) {
                                    int size = zzhyVar.size();
                                    zzhyVar = zzhyVar.zze(size == 0 ? 10 : size + size);
                                    unsafe3.putObject(obj4, j14, zzhyVar);
                                }
                                zzhy zzhyVar2 = zzhyVar;
                                i35 = i45;
                                i34 = zzgg.zzm(zzizVar2.zzv(zzP), i35, bArr, i44, i11, zzhyVar2, zzgfVar);
                                i37 = zzP;
                                i36 = i41;
                                i39 = i54;
                                i38 = i18;
                                bArr6 = bArr;
                                i32 = i11;
                                i33 = i12;
                            } else {
                                i30 = i44;
                                unsafe = unsafe3;
                                i19 = zzP;
                                i15 = i41;
                                i31 = i45;
                            }
                        } else if (zzC <= 49) {
                            unsafe = unsafe3;
                            i19 = zzP;
                            i15 = i41;
                            i31 = i45;
                            i34 = zzs(t10, bArr, i44, i11, i45, i41, i42, zzP, i43, zzC, j14, zzgfVar);
                            if (i34 != i44) {
                                zzizVar2 = this;
                                obj4 = t10;
                                bArr6 = bArr;
                                i32 = i11;
                                i33 = i12;
                                zzgfVar3 = zzgfVar;
                                i37 = i19;
                                i39 = i54;
                                i38 = i18;
                                i35 = i31;
                                unsafe3 = unsafe;
                                i36 = i15;
                            } else {
                                i13 = i12;
                                i16 = i34;
                                i39 = i54;
                                i17 = i31;
                            }
                        } else {
                            i30 = i44;
                            unsafe = unsafe3;
                            i19 = zzP;
                            i15 = i41;
                            i31 = i45;
                            if (zzC != 50) {
                                i34 = zzu(t10, bArr, i30, i11, i31, i15, i42, i43, zzC, j14, i19, zzgfVar);
                                if (i34 != i30) {
                                    zzizVar2 = this;
                                    obj4 = t10;
                                    bArr6 = bArr;
                                    i32 = i11;
                                    i33 = i12;
                                    zzgfVar3 = zzgfVar;
                                    i37 = i19;
                                    i39 = i54;
                                    i38 = i18;
                                    i35 = i31;
                                    unsafe3 = unsafe;
                                    i36 = i15;
                                } else {
                                    i13 = i12;
                                    i16 = i34;
                                    i39 = i54;
                                    i17 = i31;
                                }
                            } else if (i42 == 2) {
                                i34 = zzt(t10, bArr, i30, i11, i19, j14, zzgfVar);
                                if (i34 != i30) {
                                    zzizVar2 = this;
                                    obj4 = t10;
                                    bArr6 = bArr;
                                    i32 = i11;
                                    i33 = i12;
                                    zzgfVar3 = zzgfVar;
                                    i37 = i19;
                                    i39 = i54;
                                    i38 = i18;
                                    i35 = i31;
                                    unsafe3 = unsafe;
                                    i36 = i15;
                                } else {
                                    i13 = i12;
                                    i16 = i34;
                                    i39 = i54;
                                    i17 = i31;
                                }
                            }
                        }
                        i13 = i12;
                        i16 = i30;
                        i39 = i54;
                        i17 = i31;
                    }
                }
                if (i17 != i13 || i13 == 0) {
                    if (this.zzh) {
                        zzgfVar2 = zzgfVar;
                        if (zzgfVar2.zzd != zzhd.zza()) {
                            i20 = i15;
                            if (zzgfVar2.zzd.zzc(this.zzg, i20) != null) {
                                throw null;
                            }
                            i34 = zzgg.zzn(i17, bArr, i16, i11, zzf(t10), zzgfVar);
                            obj2 = t10;
                            i32 = i11;
                            i35 = i17;
                            zzizVar2 = this;
                            zzgfVar3 = zzgfVar2;
                            i36 = i20;
                            obj4 = obj2;
                            i37 = i19;
                            i38 = i18;
                            unsafe3 = unsafe;
                            bArr6 = bArr;
                            i33 = i13;
                        } else {
                            obj2 = t10;
                        }
                    } else {
                        obj2 = t10;
                        zzgfVar2 = zzgfVar;
                    }
                    i20 = i15;
                    i34 = zzgg.zzn(i17, bArr, i16, i11, zzf(t10), zzgfVar);
                    i32 = i11;
                    i35 = i17;
                    zzizVar2 = this;
                    zzgfVar3 = zzgfVar2;
                    i36 = i20;
                    obj4 = obj2;
                    i37 = i19;
                    i38 = i18;
                    unsafe3 = unsafe;
                    bArr6 = bArr;
                    i33 = i13;
                } else {
                    zzizVar = this;
                    obj = t10;
                    i34 = i16;
                    i35 = i17;
                    i38 = i18;
                }
            } else {
                unsafe = unsafe3;
                i13 = i33;
                obj = obj4;
                zzizVar = zzizVar2;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzh(T t10, byte[] bArr, int i10, int i11, zzgf zzgfVar) {
        if (this.zzi) {
            zzy(t10, bArr, i10, i11, zzgfVar);
        } else {
            zzg(t10, bArr, i10, i11, 0, zzgfVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzi(T t10) {
        int i10;
        int i11 = this.zzk;
        while (true) {
            i10 = this.zzl;
            if (i11 >= i10) {
                break;
            }
            long zzA = zzA(this.zzj[i11]) & 1048575;
            Object zzn = zzkf.zzn(t10, zzA);
            if (zzn != null) {
                ((zziq) zzn).zzd();
                zzkf.zzo(t10, zzA, zzn);
            }
            i11++;
        }
        int length = this.zzj.length;
        while (i10 < length) {
            this.zzm.zza(t10, this.zzj[i10]);
            i10++;
        }
        this.zzn.zze(t10);
        if (this.zzh) {
            this.zzo.zzc(t10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzjh
    public final boolean zzj(T t10) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.zzk) {
            int i15 = this.zzj[i14];
            int i16 = this.zzc[i15];
            int zzA = zzA(i15);
            int i17 = this.zzc[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = zzb.getInt(t10, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                i10 = i12;
                i11 = i13;
            }
            if ((268435456 & zzA) != 0 && !zzJ(t10, i15, i10, i11, i19)) {
                return false;
            }
            int zzC = zzC(zzA);
            if (zzC != 9 && zzC != 17) {
                if (zzC != 27) {
                    if (zzC == 60 || zzC == 68) {
                        if (zzM(t10, i16, i15) && !zzz(t10, zzA, zzv(i15))) {
                            return false;
                        }
                    } else if (zzC != 49) {
                        if (zzC == 50 && !((zziq) zzkf.zzn(t10, zzA & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzkf.zzn(t10, zzA & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzjh zzv = zzv(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zzv.zzj(list.get(i20))) {
                            return false;
                        }
                    }
                }
            } else if (zzJ(t10, i15, i10, i11, i19) && !zzz(t10, zzA, zzv(i15))) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zzb(t10);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzm(T t10, zzgz zzgzVar) {
        double zzl;
        float zzj;
        long zzf;
        long zzf2;
        int zzd;
        long zzf3;
        int zzd2;
        boolean zzh;
        int zzd3;
        int zzd4;
        int zzd5;
        long zzf4;
        int zzd6;
        long zzf5;
        if (!this.zzi) {
            zzR(t10, zzgzVar);
            return;
        }
        if (this.zzh) {
            this.zzo.zzb(t10);
            throw null;
        }
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzA = zzA(i10);
            int i11 = this.zzc[i10];
            switch (zzC(zzA)) {
                case 0:
                    if (zzK(t10, i10)) {
                        zzl = zzkf.zzl(t10, zzA & 1048575);
                        zzgzVar.zzf(i11, zzl);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzK(t10, i10)) {
                        zzj = zzkf.zzj(t10, zzA & 1048575);
                        zzgzVar.zze(i11, zzj);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzK(t10, i10)) {
                        zzf = zzkf.zzf(t10, zzA & 1048575);
                        zzgzVar.zzc(i11, zzf);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzK(t10, i10)) {
                        zzf2 = zzkf.zzf(t10, zzA & 1048575);
                        zzgzVar.zzh(i11, zzf2);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzK(t10, i10)) {
                        zzd = zzkf.zzd(t10, zzA & 1048575);
                        zzgzVar.zzi(i11, zzd);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzK(t10, i10)) {
                        zzf3 = zzkf.zzf(t10, zzA & 1048575);
                        zzgzVar.zzj(i11, zzf3);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzK(t10, i10)) {
                        zzd2 = zzkf.zzd(t10, zzA & 1048575);
                        zzgzVar.zzk(i11, zzd2);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzK(t10, i10)) {
                        zzh = zzkf.zzh(t10, zzA & 1048575);
                        zzgzVar.zzl(i11, zzh);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzK(t10, i10)) {
                        break;
                    }
                    zzT(i11, zzkf.zzn(t10, zzA & 1048575), zzgzVar);
                    break;
                case 9:
                    if (!zzK(t10, i10)) {
                        break;
                    }
                    zzgzVar.zzr(i11, zzkf.zzn(t10, zzA & 1048575), zzv(i10));
                    break;
                case 10:
                    if (!zzK(t10, i10)) {
                        break;
                    }
                    zzgzVar.zzn(i11, (zzgr) zzkf.zzn(t10, zzA & 1048575));
                    break;
                case 11:
                    if (zzK(t10, i10)) {
                        zzd3 = zzkf.zzd(t10, zzA & 1048575);
                        zzgzVar.zzo(i11, zzd3);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzK(t10, i10)) {
                        zzd4 = zzkf.zzd(t10, zzA & 1048575);
                        zzgzVar.zzg(i11, zzd4);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzK(t10, i10)) {
                        zzd5 = zzkf.zzd(t10, zzA & 1048575);
                        zzgzVar.zzb(i11, zzd5);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzK(t10, i10)) {
                        zzf4 = zzkf.zzf(t10, zzA & 1048575);
                        zzgzVar.zzd(i11, zzf4);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzK(t10, i10)) {
                        zzd6 = zzkf.zzd(t10, zzA & 1048575);
                        zzgzVar.zzp(i11, zzd6);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzK(t10, i10)) {
                        zzf5 = zzkf.zzf(t10, zzA & 1048575);
                        zzgzVar.zzq(i11, zzf5);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (!zzK(t10, i10)) {
                        break;
                    }
                    zzgzVar.zzs(i11, zzkf.zzn(t10, zzA & 1048575), zzv(i10));
                    break;
                case 18:
                    zzjj.zzJ(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 19:
                    zzjj.zzK(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 20:
                    zzjj.zzL(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 21:
                    zzjj.zzM(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 22:
                    zzjj.zzQ(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 23:
                    zzjj.zzO(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 24:
                    zzjj.zzT(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzjj.zzW(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzjj.zzX(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar);
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzjj.zzZ(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, zzv(i10));
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzjj.zzY(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar);
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzjj.zzR(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzjj.zzV(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzjj.zzU(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 32:
                    zzjj.zzP(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 33:
                    zzjj.zzS(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 34:
                    zzjj.zzN(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, false);
                    break;
                case 35:
                    zzjj.zzJ(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzjj.zzK(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzjj.zzL(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzjj.zzM(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzjj.zzQ(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzjj.zzO(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzjj.zzT(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzjj.zzW(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzjj.zzR(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzjj.zzV(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzjj.zzU(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzjj.zzP(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzjj.zzS(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case 48:
                    zzjj.zzN(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, true);
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzjj.zzaa(this.zzc[i10], (List) zzkf.zzn(t10, zzA & 1048575), zzgzVar, zzv(i10));
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzS(zzgzVar, i11, zzkf.zzn(t10, zzA & 1048575), i10);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzM(t10, i11, i10)) {
                        zzl = zzD(t10, zzA & 1048575);
                        zzgzVar.zzf(i11, zzl);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzM(t10, i11, i10)) {
                        zzj = zzE(t10, zzA & 1048575);
                        zzgzVar.zze(i11, zzj);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (zzM(t10, i11, i10)) {
                        zzf = zzG(t10, zzA & 1048575);
                        zzgzVar.zzc(i11, zzf);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAWYER /* 54 */:
                    if (zzM(t10, i11, i10)) {
                        zzf2 = zzG(t10, zzA & 1048575);
                        zzgzVar.zzh(i11, zzf2);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LIBRARY /* 55 */:
                    if (zzM(t10, i11, i10)) {
                        zzd = zzF(t10, zzA & 1048575);
                        zzgzVar.zzi(i11, zzd);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (zzM(t10, i11, i10)) {
                        zzf3 = zzG(t10, zzA & 1048575);
                        zzgzVar.zzj(i11, zzf3);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (zzM(t10, i11, i10)) {
                        zzd2 = zzF(t10, zzA & 1048575);
                        zzgzVar.zzk(i11, zzd2);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzM(t10, i11, i10)) {
                        zzh = zzH(t10, zzA & 1048575);
                        zzgzVar.zzl(i11, zzh);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LODGING /* 59 */:
                    if (!zzM(t10, i11, i10)) {
                        break;
                    }
                    zzT(i11, zzkf.zzn(t10, zzA & 1048575), zzgzVar);
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzM(t10, i11, i10)) {
                        break;
                    }
                    zzgzVar.zzr(i11, zzkf.zzn(t10, zzA & 1048575), zzv(i10));
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzM(t10, i11, i10)) {
                        break;
                    }
                    zzgzVar.zzn(i11, (zzgr) zzkf.zzn(t10, zzA & 1048575));
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzM(t10, i11, i10)) {
                        zzd3 = zzF(t10, zzA & 1048575);
                        zzgzVar.zzo(i11, zzd3);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (zzM(t10, i11, i10)) {
                        zzd4 = zzF(t10, zzA & 1048575);
                        zzgzVar.zzg(i11, zzd4);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzM(t10, i11, i10)) {
                        zzd5 = zzF(t10, zzA & 1048575);
                        zzgzVar.zzb(i11, zzd5);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (zzM(t10, i11, i10)) {
                        zzf4 = zzG(t10, zzA & 1048575);
                        zzgzVar.zzd(i11, zzf4);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzM(t10, i11, i10)) {
                        zzd6 = zzF(t10, zzA & 1048575);
                        zzgzVar.zzp(i11, zzd6);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzM(t10, i11, i10)) {
                        zzf5 = zzG(t10, zzA & 1048575);
                        zzgzVar.zzq(i11, zzf5);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzM(t10, i11, i10)) {
                        break;
                    }
                    zzgzVar.zzs(i11, zzkf.zzn(t10, zzA & 1048575), zzv(i10));
                    break;
            }
        }
        zzjv<?, ?> zzjvVar = this.zzn;
        zzjvVar.zzi(zzjvVar.zzd(t10), zzgzVar);
    }
}
