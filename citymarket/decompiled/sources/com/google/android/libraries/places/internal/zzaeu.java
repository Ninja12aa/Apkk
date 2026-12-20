package com.google.android.libraries.places.internal;

import com.google.android.gms.location.places.Place;
import com.medallia.digital.mobilesdk.j3;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
final class zzaeu<T> implements zzafc<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzagd.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final zzaer zze;
    private final boolean zzf;
    private final boolean zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzaef zzk;
    private final zzaft zzl;
    private final zzada zzm;
    private final zzaew zzn;
    private final zzaem zzo;

    private zzaeu(int[] iArr, Object[] objArr, int i10, int i11, zzaer zzaerVar, boolean z10, boolean z11, int[] iArr2, int i12, int i13, zzaew zzaewVar, zzaef zzaefVar, zzaft zzaftVar, zzada zzadaVar, zzaem zzaemVar, byte[] bArr) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzg = z10;
        boolean z12 = false;
        if (zzadaVar != null && zzadaVar.zzc(zzaerVar)) {
            z12 = true;
        }
        this.zzf = z12;
        this.zzh = iArr2;
        this.zzi = i12;
        this.zzj = i13;
        this.zzn = zzaewVar;
        this.zzk = zzaefVar;
        this.zzl = zzaftVar;
        this.zzm = zzadaVar;
        this.zze = zzaerVar;
        this.zzo = zzaemVar;
    }

    private final boolean zzA(Object obj, int i10) {
        int zzo = zzo(i10);
        long j10 = zzo & 1048575;
        if (j10 != 1048575) {
            return (zzagd.zzc(obj, j10) & (1 << (zzo >>> 20))) != 0;
        }
        int zzq = zzq(i10);
        long j11 = zzq & 1048575;
        switch (zzp(zzq)) {
            case 0:
                return Double.doubleToRawLongBits(zzagd.zza(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzagd.zzb(obj, j11)) != 0;
            case 2:
                return zzagd.zzd(obj, j11) != 0;
            case 3:
                return zzagd.zzd(obj, j11) != 0;
            case 4:
                return zzagd.zzc(obj, j11) != 0;
            case 5:
                return zzagd.zzd(obj, j11) != 0;
            case 6:
                return zzagd.zzc(obj, j11) != 0;
            case 7:
                return zzagd.zzw(obj, j11);
            case 8:
                Object zzf = zzagd.zzf(obj, j11);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzacp) {
                    return !zzacp.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzagd.zzf(obj, j11) != null;
            case 10:
                return !zzacp.zzb.equals(zzagd.zzf(obj, j11));
            case 11:
                return zzagd.zzc(obj, j11) != 0;
            case 12:
                return zzagd.zzc(obj, j11) != 0;
            case 13:
                return zzagd.zzc(obj, j11) != 0;
            case 14:
                return zzagd.zzd(obj, j11) != 0;
            case 15:
                return zzagd.zzc(obj, j11) != 0;
            case 16:
                return zzagd.zzd(obj, j11) != 0;
            case 17:
                return zzagd.zzf(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzB(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? zzA(obj, i10) : (i12 & i13) != 0;
    }

    private static boolean zzC(Object obj, int i10, zzafc zzafcVar) {
        return zzafcVar.zzf(zzagd.zzf(obj, i10 & 1048575));
    }

    private final boolean zzD(Object obj, int i10, int i11) {
        return zzagd.zzc(obj, (long) (zzo(i11) & 1048575)) == i10;
    }

    private static boolean zzE(Object obj, long j10) {
        return ((Boolean) zzagd.zzf(obj, j10)).booleanValue();
    }

    private final void zzF(Object obj, zzacy zzacyVar) {
        int i10;
        if (this.zzf) {
            this.zzm.zza(obj);
            throw null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i12 < length) {
            int zzq = zzq(i12);
            int[] iArr = this.zzc;
            int i15 = iArr[i12];
            int zzp = zzp(zzq);
            if (zzp <= 17) {
                int i16 = iArr[i12 + 2];
                int i17 = i16 & i11;
                if (i17 != i14) {
                    i13 = unsafe.getInt(obj, i17);
                    i14 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = zzq & i11;
            switch (zzp) {
                case 0:
                    if ((i13 & i10) == 0) {
                        break;
                    } else {
                        zzacyVar.zzf(i15, zzagd.zza(obj, j10));
                        continue;
                    }
                case 1:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzn(i15, zzagd.zzb(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzs(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzH(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzq(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzl(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzj(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzb(i15, zzagd.zzw(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if ((i13 & i10) != 0) {
                        zzH(i15, unsafe.getObject(obj, j10), zzacyVar);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzu(i15, unsafe.getObject(obj, j10), zzs(i12));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzd(i15, (zzacp) unsafe.getObject(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzF(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzh(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzv(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzx(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzz(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzB(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if ((i13 & i10) != 0) {
                        zzacyVar.zzp(i15, unsafe.getObject(obj, j10), zzs(i12));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    zzafe.zzJ(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    continue;
                case 19:
                    zzafe.zzN(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    continue;
                case 20:
                    zzafe.zzQ(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    continue;
                case 21:
                    zzafe.zzY(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    continue;
                case 22:
                    zzafe.zzP(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    continue;
                case 23:
                    zzafe.zzM(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    continue;
                case 24:
                    zzafe.zzL(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    continue;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzafe.zzH(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    continue;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzafe.zzW(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar);
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzafe.zzR(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, zzs(i12));
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzafe.zzI(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar);
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzafe.zzX(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzafe.zzK(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    break;
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzafe.zzS(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    break;
                case 32:
                    zzafe.zzT(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    break;
                case 33:
                    zzafe.zzU(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    break;
                case 34:
                    zzafe.zzV(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, false);
                    break;
                case 35:
                    zzafe.zzJ(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzafe.zzN(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzafe.zzQ(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzafe.zzY(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzafe.zzP(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzafe.zzM(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzafe.zzL(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzafe.zzH(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzafe.zzX(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzafe.zzK(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzafe.zzS(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzafe.zzT(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzafe.zzU(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case 48:
                    zzafe.zzV(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, true);
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzafe.zzO(this.zzc[i12], (List) unsafe.getObject(obj, j10), zzacyVar, zzs(i12));
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzG(zzacyVar, i15, unsafe.getObject(obj, j10), i12);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzf(i15, zzj(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzn(i15, zzk(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzs(i15, zzr(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzH(i15, zzr(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzq(i15, zzn(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzl(i15, zzr(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzj(i15, zzn(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzb(i15, zzE(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzD(obj, i15, i12)) {
                        zzH(i15, unsafe.getObject(obj, j10), zzacyVar);
                        break;
                    }
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzu(i15, unsafe.getObject(obj, j10), zzs(i12));
                        break;
                    }
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzd(i15, (zzacp) unsafe.getObject(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzF(i15, zzn(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzh(i15, zzn(obj, j10));
                        break;
                    }
                    break;
                case 64:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzv(i15, zzn(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzx(i15, zzr(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzz(i15, zzn(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzB(i15, zzr(obj, j10));
                        break;
                    }
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    if (zzD(obj, i15, i12)) {
                        zzacyVar.zzp(i15, unsafe.getObject(obj, j10), zzs(i12));
                        break;
                    }
                    break;
            }
            i12 += 3;
            i11 = 1048575;
        }
        zzaft zzaftVar = this.zzl;
        zzaftVar.zzg(zzaftVar.zzc(obj), zzacyVar);
    }

    private final void zzG(zzacy zzacyVar, int i10, Object obj, int i11) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzH(int i10, Object obj, zzacy zzacyVar) {
        if (obj instanceof String) {
            zzacyVar.zzD(i10, (String) obj);
        } else {
            zzacyVar.zzd(i10, (zzacp) obj);
        }
    }

    static zzaeu zzg(Class cls, zzaeo zzaeoVar, zzaew zzaewVar, zzaef zzaefVar, zzaft zzaftVar, zzada zzadaVar, zzaem zzaemVar) {
        if (zzaeoVar instanceof zzafb) {
            return zzh((zzafb) zzaeoVar, zzaewVar, zzaefVar, zzaftVar, zzadaVar, zzaemVar);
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
    static zzaeu zzh(zzafb zzafbVar, zzaew zzaewVar, zzaef zzaefVar, zzaft zzaftVar, zzada zzadaVar, zzaem zzaemVar) {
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
        Field zzu;
        char charAt12;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field zzu2;
        Object obj2;
        Field zzu3;
        int i36;
        char charAt13;
        int i37;
        char charAt14;
        int i38;
        char charAt15;
        int i39;
        char charAt16;
        boolean z10 = zzafbVar.zzc() == 2;
        String zzd = zzafbVar.zzd();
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
        Object[] zze = zzafbVar.zze();
        Class<?> cls = zzafbVar.zza().getClass();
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
                        zzu2 = zzu(cls, (String) obj);
                        zze[i92] = zzu2;
                    } else {
                        zzu2 = (Field) obj;
                    }
                    iArr2 = iArr3;
                    i26 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzu2);
                    int i93 = i92 + 1;
                    obj2 = zze[i93];
                    if (obj2 instanceof Field) {
                        zzu3 = zzu(cls, (String) obj2);
                        zze[i93] = zzu3;
                    } else {
                        zzu3 = (Field) obj2;
                    }
                    str = zzd;
                    i30 = i12;
                    objArr = objArr2;
                    i28 = i11;
                    i31 = i89;
                    i29 = (int) unsafe.objectFieldOffset(zzu3);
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
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzu2);
                int i932 = i922 + 1;
                obj2 = zze[i932];
                if (obj2 instanceof Field) {
                }
                str = zzd;
                i30 = i12;
                objArr = objArr2;
                i28 = i11;
                i31 = i89;
                i29 = (int) unsafe.objectFieldOffset(zzu3);
                objectFieldOffset = objectFieldOffset22;
                i32 = 0;
            } else {
                iArr2 = iArr3;
                i26 = charAt;
                i27 = i13;
                int i94 = i11 + 1;
                Field zzu4 = zzu(cls, (String) zze[i11]);
                if (i82 == 9 || i82 == 17) {
                    int i95 = i72 / 3;
                    objArr2[i95 + i95 + 1] = zzu4.getType();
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
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzu4);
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
                                    zzu = (Field) obj3;
                                } else {
                                    zzu = zzu(cls, (String) obj3);
                                    zze[i105] = zzu;
                                }
                                i30 = i12;
                                i32 = charAt26 % 32;
                                i29 = (int) unsafe.objectFieldOffset(zzu);
                            }
                            if (i82 >= 18 && i82 <= 49) {
                                iArr[i71] = objectFieldOffset;
                                i71++;
                            }
                        }
                    }
                    i28 = i33;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzu4);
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
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzu4);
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
        return new zzaeu(iArr3, objArr2, charAt, i13, zzafbVar.zza(), z10, false, iArr, charAt3, i69, zzaewVar, zzaefVar, zzaftVar, zzadaVar, zzaemVar, null);
    }

    private static double zzj(Object obj, long j10) {
        return ((Double) zzagd.zzf(obj, j10)).doubleValue();
    }

    private static float zzk(Object obj, long j10) {
        return ((Float) zzagd.zzf(obj, j10)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0093, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
    
        r3 = com.google.android.libraries.places.internal.zzacx.zzA(r11 << 3) + 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a2, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a4, code lost:
    
        r3 = com.google.android.libraries.places.internal.zzacx.zzA(r11 << 3) + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b1, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b3, code lost:
    
        r3 = zzn(r16, r3);
        r4 = com.google.android.libraries.places.internal.zzacx.zzA(r11 << 3);
        r3 = com.google.android.libraries.places.internal.zzacx.zzv(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0134, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013c, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0144, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x014c, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014e, code lost:
    
        r6 = r6 + (com.google.android.libraries.places.internal.zzacx.zzA(r11 << 3) + com.google.android.libraries.places.internal.zzacx.zzB(zzr(r16, r3)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0164, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x016b, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0173, code lost:
    
        if (zzD(r16, r11, r5) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x019e, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01a0, code lost:
    
        r4 = com.google.android.libraries.places.internal.zzacx.zzz(r11) + com.google.android.libraries.places.internal.zzacx.zzA(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b5, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01c2, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01cf, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01dc, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e9, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01f6, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0203, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0210, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x021d, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x022a, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0238, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0246, code lost:
    
        if (r3 > 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0254, code lost:
    
        if (r3 > 0) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzl(Object obj) {
        int i10;
        int zzA;
        Object object;
        int zzA2;
        int zzy;
        int zzA3;
        int i11;
        int zzu;
        int zzi;
        int zzz;
        Object object2;
        int zzA4;
        int zzn;
        Unsafe unsafe = zzb;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        while (i13 < this.zzc.length) {
            int zzq = zzq(i13);
            int[] iArr = this.zzc;
            int i17 = iArr[i13];
            int zzp = zzp(zzq);
            if (zzp <= 17) {
                int i18 = iArr[i13 + 2];
                int i19 = i18 & i12;
                i10 = 1 << (i18 >>> 20);
                if (i19 != i16) {
                    i15 = unsafe.getInt(obj, i19);
                    i16 = i19;
                }
            } else {
                i10 = 0;
            }
            long j10 = zzq & i12;
            switch (zzp) {
                case 0:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzA = zzacx.zzA(i17 << 3) + 8;
                    i14 += zzA;
                    break;
                case 1:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzA = zzacx.zzA(i17 << 3) + 4;
                    i14 += zzA;
                    break;
                case 2:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    i14 += zzacx.zzA(i17 << 3) + zzacx.zzB(unsafe.getLong(obj, j10));
                    break;
                case 3:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    i14 += zzacx.zzA(i17 << 3) + zzacx.zzB(unsafe.getLong(obj, j10));
                    break;
                case 4:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    int i20 = unsafe.getInt(obj, j10);
                    zzA2 = zzacx.zzA(i17 << 3);
                    zzy = zzacx.zzv(i20);
                    zzA3 = zzA2 + zzy;
                    i14 += zzA3;
                    break;
                case 5:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzA = zzacx.zzA(i17 << 3) + 8;
                    i14 += zzA;
                    break;
                case 6:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzA = zzacx.zzA(i17 << 3) + 4;
                    i14 += zzA;
                    break;
                case 7:
                    if ((i15 & i10) == 0) {
                        break;
                    } else {
                        zzA = zzacx.zzA(i17 << 3) + 1;
                        i14 += zzA;
                        break;
                    }
                case 8:
                    if ((i15 & i10) == 0) {
                        break;
                    } else {
                        object = unsafe.getObject(obj, j10);
                        if (!(object instanceof zzacp)) {
                            zzA2 = zzacx.zzA(i17 << 3);
                            zzy = zzacx.zzy((String) object);
                            zzA3 = zzA2 + zzy;
                            i14 += zzA3;
                            break;
                        }
                        int zzA5 = zzacx.zzA(i17 << 3);
                        int zzd = ((zzacp) object).zzd();
                        zzA3 = zzA5 + zzacx.zzA(zzd) + zzd;
                        i14 += zzA3;
                    }
                case 9:
                    if ((i15 & i10) == 0) {
                        break;
                    } else {
                        zzA = zzafe.zzo(i17, unsafe.getObject(obj, j10), zzs(i13));
                        i14 += zzA;
                        break;
                    }
                case 10:
                    if ((i15 & i10) == 0) {
                        break;
                    } else {
                        object = unsafe.getObject(obj, j10);
                        int zzA52 = zzacx.zzA(i17 << 3);
                        int zzd2 = ((zzacp) object).zzd();
                        zzA3 = zzA52 + zzacx.zzA(zzd2) + zzd2;
                        i14 += zzA3;
                        break;
                    }
                case 11:
                    if ((i15 & i10) == 0) {
                        break;
                    } else {
                        i11 = unsafe.getInt(obj, j10);
                        zzA2 = zzacx.zzA(i17 << 3);
                        zzy = zzacx.zzA(i11);
                        zzA3 = zzA2 + zzy;
                        i14 += zzA3;
                        break;
                    }
                case 12:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    int i202 = unsafe.getInt(obj, j10);
                    zzA2 = zzacx.zzA(i17 << 3);
                    zzy = zzacx.zzv(i202);
                    zzA3 = zzA2 + zzy;
                    i14 += zzA3;
                    break;
                case 13:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzA = zzacx.zzA(i17 << 3) + 4;
                    i14 += zzA;
                    break;
                case 14:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzA = zzacx.zzA(i17 << 3) + 8;
                    i14 += zzA;
                    break;
                case 15:
                    if ((i15 & i10) == 0) {
                        break;
                    } else {
                        int i21 = unsafe.getInt(obj, j10);
                        zzA2 = zzacx.zzA(i17 << 3);
                        i11 = (i21 >> 31) ^ (i21 + i21);
                        zzy = zzacx.zzA(i11);
                        zzA3 = zzA2 + zzy;
                        i14 += zzA3;
                        break;
                    }
                case 16:
                    if ((i10 & i15) == 0) {
                        break;
                    } else {
                        long j11 = unsafe.getLong(obj, j10);
                        i14 += zzacx.zzA(i17 << 3) + zzacx.zzB((j11 >> 63) ^ (j11 + j11));
                        break;
                    }
                case 17:
                    if ((i15 & i10) == 0) {
                        break;
                    } else {
                        zzA = zzacx.zzu(i17, (zzaer) unsafe.getObject(obj, j10), zzs(i13));
                        i14 += zzA;
                        break;
                    }
                case 18:
                case 23:
                    zzA = zzafe.zzh(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzA;
                    break;
                case 19:
                case 24:
                    zzA = zzafe.zzf(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzA;
                    break;
                case 20:
                    zzA = zzafe.zzm(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzA;
                    break;
                case 21:
                    zzA = zzafe.zzx(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzA;
                    break;
                case 22:
                    zzA = zzafe.zzk(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzA;
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzA = zzafe.zza(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzA;
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzu = zzafe.zzu(i17, (List) unsafe.getObject(obj, j10));
                    i14 += zzu;
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzu = zzafe.zzp(i17, (List) unsafe.getObject(obj, j10), zzs(i13));
                    i14 += zzu;
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzu = zzafe.zzc(i17, (List) unsafe.getObject(obj, j10));
                    i14 += zzu;
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzu = zzafe.zzv(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzu;
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzu = zzafe.zzd(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzu;
                    break;
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzu = zzafe.zzf(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzu;
                    break;
                case 32:
                    zzu = zzafe.zzh(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzu;
                    break;
                case 33:
                    zzu = zzafe.zzq(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzu;
                    break;
                case 34:
                    zzu = zzafe.zzs(i17, (List) unsafe.getObject(obj, j10), false);
                    i14 += zzu;
                    break;
                case 35:
                    zzi = zzafe.zzi((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzi = zzafe.zzg((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzi = zzafe.zzn((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzi = zzafe.zzy((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzi = zzafe.zzl((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzi = zzafe.zzi((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzi = zzafe.zzg((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzi = zzafe.zzb((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzi = zzafe.zzw((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzi = zzafe.zze((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzi = zzafe.zzg((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzi = zzafe.zzi((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzi = zzafe.zzr((List) unsafe.getObject(obj, j10));
                    break;
                case 48:
                    zzi = zzafe.zzt((List) unsafe.getObject(obj, j10));
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzu = zzafe.zzj(i17, (List) unsafe.getObject(obj, j10), zzs(i13));
                    i14 += zzu;
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzaem.zza(i17, unsafe.getObject(obj, j10), zzt(i13));
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzD(obj, i17, i13)) {
                        zzu = zzacx.zzA(i17 << 3) + 1;
                        i14 += zzu;
                    }
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzD(obj, i17, i13)) {
                        object2 = unsafe.getObject(obj, j10);
                        if (!(object2 instanceof zzacp)) {
                            zzz = zzacx.zzA(i17 << 3);
                            zzi = zzacx.zzy((String) object2);
                            zzA4 = zzz + zzi;
                            i14 += zzA4;
                        }
                        int zzA6 = zzacx.zzA(i17 << 3);
                        int zzd3 = ((zzacp) object2).zzd();
                        zzA4 = zzA6 + zzacx.zzA(zzd3) + zzd3;
                        i14 += zzA4;
                    }
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (zzD(obj, i17, i13)) {
                        zzu = zzafe.zzo(i17, unsafe.getObject(obj, j10), zzs(i13));
                        i14 += zzu;
                    }
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (zzD(obj, i17, i13)) {
                        object2 = unsafe.getObject(obj, j10);
                        int zzA62 = zzacx.zzA(i17 << 3);
                        int zzd32 = ((zzacp) object2).zzd();
                        zzA4 = zzA62 + zzacx.zzA(zzd32) + zzd32;
                        i14 += zzA4;
                    }
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzD(obj, i17, i13)) {
                        zzn = zzn(obj, j10);
                        zzz = zzacx.zzA(i17 << 3);
                        zzi = zzacx.zzA(zzn);
                        zzA4 = zzz + zzi;
                        i14 += zzA4;
                    }
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzD(obj, i17, i13)) {
                        int zzn2 = zzn(obj, j10);
                        zzz = zzacx.zzA(i17 << 3);
                        zzn = (zzn2 >> 31) ^ (zzn2 + zzn2);
                        zzi = zzacx.zzA(zzn);
                        zzA4 = zzz + zzi;
                        i14 += zzA4;
                    }
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzD(obj, i17, i13)) {
                        long zzr = zzr(obj, j10);
                        i14 += zzacx.zzA(i17 << 3) + zzacx.zzB((zzr >> 63) ^ (zzr + zzr));
                    }
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    if (zzD(obj, i17, i13)) {
                        zzu = zzacx.zzu(i17, (zzaer) unsafe.getObject(obj, j10), zzs(i13));
                        i14 += zzu;
                    }
                    break;
            }
            i13 += 3;
            i12 = 1048575;
        }
        zzaft zzaftVar = this.zzl;
        int zza2 = i14 + zzaftVar.zza(zzaftVar.zzc(obj));
        if (!this.zzf) {
            return zza2;
        }
        this.zzm.zza(obj);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x0354, code lost:
    
        if ((r4 instanceof com.google.android.libraries.places.internal.zzacp) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0107, code lost:
    
        if ((r4 instanceof com.google.android.libraries.places.internal.zzacp) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010a, code lost:
    
        r5 = com.google.android.libraries.places.internal.zzacx.zzA(r6 << 3);
        r4 = com.google.android.libraries.places.internal.zzacx.zzy((java.lang.String) r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzm(Object obj) {
        long zzd;
        Object zzf;
        int zzc;
        int zzc2;
        int zzc3;
        long zzd2;
        int zzm;
        int zzi;
        int zzz;
        int zzA;
        Unsafe unsafe = zzb;
        int i10 = 0;
        for (int i11 = 0; i11 < this.zzc.length; i11 += 3) {
            int zzq = zzq(i11);
            int zzp = zzp(zzq);
            int i12 = this.zzc[i11];
            long j10 = zzq & 1048575;
            if (zzp >= zzadf.zzJ.zza() && zzp <= zzadf.zzW.zza()) {
                int i13 = this.zzc[i11 + 2];
            }
            switch (zzp) {
                case 0:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 8;
                    i10 += zzm;
                    break;
                case 1:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 4;
                    i10 += zzm;
                    break;
                case 2:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzd = zzagd.zzd(obj, j10);
                    i10 += zzacx.zzA(i12 << 3) + zzacx.zzB(zzd);
                    break;
                case 3:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzd = zzagd.zzd(obj, j10);
                    i10 += zzacx.zzA(i12 << 3) + zzacx.zzB(zzd);
                    break;
                case 4:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzc2 = zzagd.zzc(obj, j10);
                    zzz = zzacx.zzA(i12 << 3);
                    zzi = zzacx.zzv(zzc2);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case 5:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 8;
                    i10 += zzm;
                    break;
                case 6:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 4;
                    i10 += zzm;
                    break;
                case 7:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 1;
                    i10 += zzm;
                    break;
                case 8:
                    if (zzA(obj, i11)) {
                        zzf = zzagd.zzf(obj, j10);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzm = zzafe.zzo(i12, zzagd.zzf(obj, j10), zzs(i11));
                    i10 += zzm;
                    break;
                case 10:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzf = zzagd.zzf(obj, j10);
                    int zzA2 = zzacx.zzA(i12 << 3);
                    int zzd3 = ((zzacp) zzf).zzd();
                    zzA = zzA2 + zzacx.zzA(zzd3) + zzd3;
                    i10 += zzA;
                    break;
                case 11:
                    if (zzA(obj, i11)) {
                        zzc = zzagd.zzc(obj, j10);
                        zzz = zzacx.zzA(i12 << 3);
                        zzi = zzacx.zzA(zzc);
                        zzA = zzz + zzi;
                        i10 += zzA;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzc2 = zzagd.zzc(obj, j10);
                    zzz = zzacx.zzA(i12 << 3);
                    zzi = zzacx.zzv(zzc2);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case 13:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 4;
                    i10 += zzm;
                    break;
                case 14:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 8;
                    i10 += zzm;
                    break;
                case 15:
                    if (zzA(obj, i11)) {
                        zzc3 = zzagd.zzc(obj, j10);
                        zzz = zzacx.zzA(i12 << 3);
                        zzc = (zzc3 >> 31) ^ (zzc3 + zzc3);
                        zzi = zzacx.zzA(zzc);
                        zzA = zzz + zzi;
                        i10 += zzA;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzA(obj, i11)) {
                        zzd2 = zzagd.zzd(obj, j10);
                        zzz = zzacx.zzA(i12 << 3);
                        zzi = zzacx.zzB((zzd2 >> 63) ^ (zzd2 + zzd2));
                        zzA = zzz + zzi;
                        i10 += zzA;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (!zzA(obj, i11)) {
                        break;
                    }
                    zzm = zzacx.zzu(i12, (zzaer) zzagd.zzf(obj, j10), zzs(i11));
                    i10 += zzm;
                    break;
                case 18:
                case 23:
                case 32:
                    zzm = zzafe.zzh(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case 19:
                case 24:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzm = zzafe.zzf(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case 20:
                    zzm = zzafe.zzm(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case 21:
                    zzm = zzafe.zzx(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case 22:
                    zzm = zzafe.zzk(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzm = zzafe.zza(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzm = zzafe.zzu(i12, (List) zzagd.zzf(obj, j10));
                    i10 += zzm;
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzm = zzafe.zzp(i12, (List) zzagd.zzf(obj, j10), zzs(i11));
                    i10 += zzm;
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzm = zzafe.zzc(i12, (List) zzagd.zzf(obj, j10));
                    i10 += zzm;
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzm = zzafe.zzv(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzm = zzafe.zzd(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case 33:
                    zzm = zzafe.zzq(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case 34:
                    zzm = zzafe.zzs(i12, (List) zzagd.zzf(obj, j10), false);
                    i10 += zzm;
                    break;
                case 35:
                    zzi = zzafe.zzi((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzi = zzafe.zzg((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzi = zzafe.zzn((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzi = zzafe.zzy((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzi = zzafe.zzl((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzi = zzafe.zzi((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzi = zzafe.zzg((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzi = zzafe.zzb((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzi = zzafe.zzw((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzi = zzafe.zze((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzi = zzafe.zzg((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzi = zzafe.zzi((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzi = zzafe.zzr((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case 48:
                    zzi = zzafe.zzt((List) unsafe.getObject(obj, j10));
                    if (zzi <= 0) {
                        break;
                    }
                    zzz = zzacx.zzz(i12) + zzacx.zzA(zzi);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzm = zzafe.zzj(i12, (List) zzagd.zzf(obj, j10), zzs(i11));
                    i10 += zzm;
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzaem.zza(i12, zzagd.zzf(obj, j10), zzt(i11));
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 8;
                    i10 += zzm;
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 4;
                    i10 += zzm;
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzd = zzr(obj, j10);
                    i10 += zzacx.zzA(i12 << 3) + zzacx.zzB(zzd);
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzd = zzr(obj, j10);
                    i10 += zzacx.zzA(i12 << 3) + zzacx.zzB(zzd);
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzc2 = zzn(obj, j10);
                    zzz = zzacx.zzA(i12 << 3);
                    zzi = zzacx.zzv(zzc2);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 8;
                    i10 += zzm;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 4;
                    i10 += zzm;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 1;
                    i10 += zzm;
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzD(obj, i12, i11)) {
                        zzf = zzagd.zzf(obj, j10);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzm = zzafe.zzo(i12, zzagd.zzf(obj, j10), zzs(i11));
                    i10 += zzm;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzf = zzagd.zzf(obj, j10);
                    int zzA22 = zzacx.zzA(i12 << 3);
                    int zzd32 = ((zzacp) zzf).zzd();
                    zzA = zzA22 + zzacx.zzA(zzd32) + zzd32;
                    i10 += zzA;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzD(obj, i12, i11)) {
                        zzc = zzn(obj, j10);
                        zzz = zzacx.zzA(i12 << 3);
                        zzi = zzacx.zzA(zzc);
                        zzA = zzz + zzi;
                        i10 += zzA;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzc2 = zzn(obj, j10);
                    zzz = zzacx.zzA(i12 << 3);
                    zzi = zzacx.zzv(zzc2);
                    zzA = zzz + zzi;
                    i10 += zzA;
                    break;
                case 64:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 4;
                    i10 += zzm;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzm = zzacx.zzA(i12 << 3) + 8;
                    i10 += zzm;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzD(obj, i12, i11)) {
                        zzc3 = zzn(obj, j10);
                        zzz = zzacx.zzA(i12 << 3);
                        zzc = (zzc3 >> 31) ^ (zzc3 + zzc3);
                        zzi = zzacx.zzA(zzc);
                        zzA = zzz + zzi;
                        i10 += zzA;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzD(obj, i12, i11)) {
                        zzd2 = zzr(obj, j10);
                        zzz = zzacx.zzA(i12 << 3);
                        zzi = zzacx.zzB((zzd2 >> 63) ^ (zzd2 + zzd2));
                        zzA = zzz + zzi;
                        i10 += zzA;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzD(obj, i12, i11)) {
                        break;
                    }
                    zzm = zzacx.zzu(i12, (zzaer) zzagd.zzf(obj, j10), zzs(i11));
                    i10 += zzm;
                    break;
            }
        }
        zzaft zzaftVar = this.zzl;
        return i10 + zzaftVar.zza(zzaftVar.zzc(obj));
    }

    private static int zzn(Object obj, long j10) {
        return ((Integer) zzagd.zzf(obj, j10)).intValue();
    }

    private final int zzo(int i10) {
        return this.zzc[i10 + 2];
    }

    private static int zzp(int i10) {
        return (i10 >>> 20) & j3.f23711c;
    }

    private final int zzq(int i10) {
        return this.zzc[i10 + 1];
    }

    private static long zzr(Object obj, long j10) {
        return ((Long) zzagd.zzf(obj, j10)).longValue();
    }

    private final zzafc zzs(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzafc zzafcVar = (zzafc) this.zzd[i12];
        if (zzafcVar != null) {
            return zzafcVar;
        }
        zzafc zzb2 = zzaez.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final Object zzt(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private static Field zzu(Class cls, String str) {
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

    private final void zzv(Object obj, Object obj2, int i10) {
        long zzq = zzq(i10) & 1048575;
        if (zzA(obj2, i10)) {
            Object zzf = zzagd.zzf(obj, zzq);
            Object zzf2 = zzagd.zzf(obj2, zzq);
            if (zzf != null && zzf2 != null) {
                zzf2 = zzads.zzg(zzf, zzf2);
            } else if (zzf2 == null) {
                return;
            }
            zzagd.zzs(obj, zzq, zzf2);
            zzx(obj, i10);
        }
    }

    private final void zzw(Object obj, Object obj2, int i10) {
        int zzq = zzq(i10);
        int i11 = this.zzc[i10];
        long j10 = zzq & 1048575;
        if (zzD(obj2, i11, i10)) {
            Object zzf = zzD(obj, i11, i10) ? zzagd.zzf(obj, j10) : null;
            Object zzf2 = zzagd.zzf(obj2, j10);
            if (zzf != null && zzf2 != null) {
                zzf2 = zzads.zzg(zzf, zzf2);
            } else if (zzf2 == null) {
                return;
            }
            zzagd.zzs(obj, j10, zzf2);
            zzy(obj, i11, i10);
        }
    }

    private final void zzx(Object obj, int i10) {
        int zzo = zzo(i10);
        long j10 = 1048575 & zzo;
        if (j10 == 1048575) {
            return;
        }
        zzagd.zzq(obj, j10, (1 << (zzo >>> 20)) | zzagd.zzc(obj, j10));
    }

    private final void zzy(Object obj, int i10, int i11) {
        zzagd.zzq(obj, zzo(i11) & 1048575, i10);
    }

    private final boolean zzz(Object obj, Object obj2, int i10) {
        return zzA(obj, i10) == zzA(obj2, i10);
    }

    @Override // com.google.android.libraries.places.internal.zzafc
    public final int zza(Object obj) {
        return this.zzg ? zzm(obj) : zzl(obj);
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
    @Override // com.google.android.libraries.places.internal.zzafc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzb(Object obj) {
        int i10;
        double zza2;
        float zzb2;
        boolean zzw;
        Object zzf;
        int zzc;
        long zzd;
        int length = this.zzc.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int zzq = zzq(i12);
            int i13 = this.zzc[i12];
            long j10 = 1048575 & zzq;
            int i14 = 37;
            switch (zzp(zzq)) {
                case 0:
                    i10 = i11 * 53;
                    zza2 = zzagd.zza(obj, j10);
                    zzd = Double.doubleToLongBits(zza2);
                    zzc = zzads.zzc(zzd);
                    i11 = i10 + zzc;
                    break;
                case 1:
                    i10 = i11 * 53;
                    zzb2 = zzagd.zzb(obj, j10);
                    zzc = Float.floatToIntBits(zzb2);
                    i11 = i10 + zzc;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i11 * 53;
                    zzd = zzagd.zzd(obj, j10);
                    zzc = zzads.zzc(zzd);
                    i11 = i10 + zzc;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i10 = i11 * 53;
                    zzc = zzagd.zzc(obj, j10);
                    i11 = i10 + zzc;
                    break;
                case 7:
                    i10 = i11 * 53;
                    zzw = zzagd.zzw(obj, j10);
                    zzc = zzads.zza(zzw);
                    i11 = i10 + zzc;
                    break;
                case 8:
                    i10 = i11 * 53;
                    zzc = ((String) zzagd.zzf(obj, j10)).hashCode();
                    i11 = i10 + zzc;
                    break;
                case 9:
                    zzf = zzagd.zzf(obj, j10);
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
                    zzc = zzagd.zzf(obj, j10).hashCode();
                    i11 = i10 + zzc;
                    break;
                case 17:
                    zzf = zzagd.zzf(obj, j10);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzD(obj, i13, i12)) {
                        i10 = i11 * 53;
                        zza2 = zzj(obj, j10);
                        zzd = Double.doubleToLongBits(zza2);
                        zzc = zzads.zzc(zzd);
                        i11 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzD(obj, i13, i12)) {
                        i10 = i11 * 53;
                        zzb2 = zzk(obj, j10);
                        zzc = Float.floatToIntBits(zzb2);
                        i11 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzr(obj, j10);
                    zzc = zzads.zzc(zzd);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzr(obj, j10);
                    zzc = zzads.zzc(zzd);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = zzn(obj, j10);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzr(obj, j10);
                    zzc = zzads.zzc(zzd);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = zzn(obj, j10);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzD(obj, i13, i12)) {
                        i10 = i11 * 53;
                        zzw = zzE(obj, j10);
                        zzc = zzads.zza(zzw);
                        i11 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LODGING /* 59 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = ((String) zzagd.zzf(obj, j10)).hashCode();
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = zzagd.zzf(obj, j10).hashCode();
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = zzagd.zzf(obj, j10).hashCode();
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = zzn(obj, j10);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = zzn(obj, j10);
                    i11 = i10 + zzc;
                    break;
                case 64:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = zzn(obj, j10);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzr(obj, j10);
                    zzc = zzads.zzc(zzd);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = zzn(obj, j10);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzr(obj, j10);
                    zzc = zzads.zzc(zzd);
                    i11 = i10 + zzc;
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzD(obj, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzc = zzagd.zzf(obj, j10).hashCode();
                    i11 = i10 + zzc;
                    break;
            }
        }
        int hashCode = (i11 * 53) + this.zzl.zzc(obj).hashCode();
        if (!this.zzf) {
            return hashCode;
        }
        this.zzm.zza(obj);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzafc
    public final void zzc(Object obj) {
        int i10;
        int i11 = this.zzi;
        while (true) {
            i10 = this.zzj;
            if (i11 >= i10) {
                break;
            }
            long zzq = zzq(this.zzh[i11]) & 1048575;
            Object zzf = zzagd.zzf(obj, zzq);
            if (zzf != null) {
                ((zzael) zzf).zzb();
                zzagd.zzs(obj, zzq, zzf);
            }
            i11++;
        }
        int length = this.zzh.length;
        while (i10 < length) {
            this.zzk.zza(obj, this.zzh[i10]);
            i10++;
        }
        this.zzl.zze(obj);
        if (this.zzf) {
            this.zzm.zzb(obj);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzafc
    public final void zzd(Object obj, Object obj2) {
        obj2.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzq = zzq(i10);
            long j10 = 1048575 & zzq;
            int i11 = this.zzc[i10];
            switch (zzp(zzq)) {
                case 0:
                    if (zzA(obj2, i10)) {
                        zzagd.zzo(obj, j10, zzagd.zza(obj2, j10));
                        zzx(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzA(obj2, i10)) {
                        zzagd.zzp(obj, j10, zzagd.zzb(obj2, j10));
                        zzx(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzr(obj, j10, zzagd.zzd(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 3:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzr(obj, j10, zzagd.zzd(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 4:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzq(obj, j10, zzagd.zzc(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 5:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzr(obj, j10, zzagd.zzd(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 6:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzq(obj, j10, zzagd.zzc(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 7:
                    if (zzA(obj2, i10)) {
                        zzagd.zzm(obj, j10, zzagd.zzw(obj2, j10));
                        zzx(obj, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzs(obj, j10, zzagd.zzf(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 9:
                case 17:
                    zzv(obj, obj2, i10);
                    break;
                case 10:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzs(obj, j10, zzagd.zzf(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 11:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzq(obj, j10, zzagd.zzc(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 12:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzq(obj, j10, zzagd.zzc(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 13:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzq(obj, j10, zzagd.zzc(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 14:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzr(obj, j10, zzagd.zzd(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 15:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzq(obj, j10, zzagd.zzc(obj2, j10));
                    zzx(obj, i10);
                    break;
                case 16:
                    if (!zzA(obj2, i10)) {
                        break;
                    }
                    zzagd.zzr(obj, j10, zzagd.zzd(obj2, j10));
                    zzx(obj, i10);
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
                    this.zzk.zzb(obj, obj2, j10);
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzafe.zzG(this.zzo, obj, obj2, j10);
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
                    if (!zzD(obj2, i11, i10)) {
                        break;
                    }
                    zzagd.zzs(obj, j10, zzagd.zzf(obj2, j10));
                    zzy(obj, i11, i10);
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                case Place.TYPE_PAINTER /* 68 */:
                    zzw(obj, obj2, i10);
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                case Place.TYPE_MOSQUE /* 62 */:
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                case 64:
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                case Place.TYPE_MUSEUM /* 66 */:
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zzD(obj2, i11, i10)) {
                        break;
                    }
                    zzagd.zzs(obj, j10, zzagd.zzf(obj2, j10));
                    zzy(obj, i11, i10);
                    break;
            }
        }
        zzafe.zzD(this.zzl, obj, obj2);
        if (this.zzf) {
            zzafe.zzC(this.zzm, obj, obj2);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzafc
    public final boolean zze(Object obj, Object obj2) {
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzq = zzq(i10);
            long j10 = zzq & 1048575;
            switch (zzp(zzq)) {
                case 0:
                    if (zzz(obj, obj2, i10) && Double.doubleToLongBits(zzagd.zza(obj, j10)) == Double.doubleToLongBits(zzagd.zza(obj2, j10))) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzz(obj, obj2, i10) && Float.floatToIntBits(zzagd.zzb(obj, j10)) == Float.floatToIntBits(zzagd.zzb(obj2, j10))) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzz(obj, obj2, i10) && zzagd.zzd(obj, j10) == zzagd.zzd(obj2, j10)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzz(obj, obj2, i10) && zzagd.zzd(obj, j10) == zzagd.zzd(obj2, j10)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzz(obj, obj2, i10) && zzagd.zzc(obj, j10) == zzagd.zzc(obj2, j10)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzz(obj, obj2, i10) && zzagd.zzd(obj, j10) == zzagd.zzd(obj2, j10)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzz(obj, obj2, i10) && zzagd.zzc(obj, j10) == zzagd.zzc(obj2, j10)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzz(obj, obj2, i10) && zzagd.zzw(obj, j10) == zzagd.zzw(obj2, j10)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzz(obj, obj2, i10) && zzafe.zzF(zzagd.zzf(obj, j10), zzagd.zzf(obj2, j10))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzz(obj, obj2, i10) && zzafe.zzF(zzagd.zzf(obj, j10), zzagd.zzf(obj2, j10))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzz(obj, obj2, i10) && zzafe.zzF(zzagd.zzf(obj, j10), zzagd.zzf(obj2, j10))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzz(obj, obj2, i10) && zzagd.zzc(obj, j10) == zzagd.zzc(obj2, j10)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzz(obj, obj2, i10) && zzagd.zzc(obj, j10) == zzagd.zzc(obj2, j10)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzz(obj, obj2, i10) && zzagd.zzc(obj, j10) == zzagd.zzc(obj2, j10)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzz(obj, obj2, i10) && zzagd.zzd(obj, j10) == zzagd.zzd(obj2, j10)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzz(obj, obj2, i10) && zzagd.zzc(obj, j10) == zzagd.zzc(obj2, j10)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzz(obj, obj2, i10) && zzagd.zzd(obj, j10) == zzagd.zzd(obj2, j10)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzz(obj, obj2, i10) && zzafe.zzF(zzagd.zzf(obj, j10), zzagd.zzf(obj2, j10))) {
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
                    if (!zzafe.zzF(zzagd.zzf(obj, j10), zzagd.zzf(obj2, j10))) {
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
                    long zzo = zzo(i10) & 1048575;
                    if (zzagd.zzc(obj, zzo) == zzagd.zzc(obj2, zzo) && zzafe.zzF(zzagd.zzf(obj, j10), zzagd.zzf(obj2, j10))) {
                        break;
                    }
                    return false;
            }
        }
        if (!this.zzl.zzc(obj).equals(this.zzl.zzc(obj2))) {
            return false;
        }
        if (!this.zzf) {
            return true;
        }
        this.zzm.zza(obj);
        this.zzm.zza(obj2);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzafc
    public final boolean zzf(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.zzi) {
            int i15 = this.zzh[i14];
            int i16 = this.zzc[i15];
            int zzq = zzq(i15);
            int i17 = this.zzc[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = zzb.getInt(obj, i18);
                }
                i11 = i13;
                i10 = i18;
            } else {
                i10 = i12;
                i11 = i13;
            }
            if ((268435456 & zzq) != 0 && !zzB(obj, i15, i10, i11, i19)) {
                return false;
            }
            int zzp = zzp(zzq);
            if (zzp != 9 && zzp != 17) {
                if (zzp != 27) {
                    if (zzp == 60 || zzp == 68) {
                        if (zzD(obj, i16, i15) && !zzC(obj, zzq, zzs(i15))) {
                            return false;
                        }
                    } else if (zzp != 49) {
                        if (zzp == 50 && !((zzael) zzagd.zzf(obj, zzq & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzagd.zzf(obj, zzq & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzafc zzs = zzs(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zzs.zzf(list.get(i20))) {
                            return false;
                        }
                    }
                }
            } else if (zzB(obj, i15, i10, i11, i19) && !zzC(obj, zzq, zzs(i15))) {
                return false;
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
        if (!this.zzf) {
            return true;
        }
        this.zzm.zza(obj);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzafc
    public final void zzi(Object obj, zzacy zzacyVar) {
        double zza2;
        float zzb2;
        long zzd;
        long zzd2;
        int zzc;
        long zzd3;
        int zzc2;
        boolean zzw;
        int zzc3;
        int zzc4;
        int zzc5;
        long zzd4;
        int zzc6;
        long zzd5;
        if (!this.zzg) {
            zzF(obj, zzacyVar);
            return;
        }
        if (this.zzf) {
            this.zzm.zza(obj);
            throw null;
        }
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzq = zzq(i10);
            int i11 = this.zzc[i10];
            switch (zzp(zzq)) {
                case 0:
                    if (zzA(obj, i10)) {
                        zza2 = zzagd.zza(obj, zzq & 1048575);
                        zzacyVar.zzf(i11, zza2);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzA(obj, i10)) {
                        zzb2 = zzagd.zzb(obj, zzq & 1048575);
                        zzacyVar.zzn(i11, zzb2);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzA(obj, i10)) {
                        zzd = zzagd.zzd(obj, zzq & 1048575);
                        zzacyVar.zzs(i11, zzd);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzA(obj, i10)) {
                        zzd2 = zzagd.zzd(obj, zzq & 1048575);
                        zzacyVar.zzH(i11, zzd2);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzA(obj, i10)) {
                        zzc = zzagd.zzc(obj, zzq & 1048575);
                        zzacyVar.zzq(i11, zzc);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzA(obj, i10)) {
                        zzd3 = zzagd.zzd(obj, zzq & 1048575);
                        zzacyVar.zzl(i11, zzd3);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzA(obj, i10)) {
                        zzc2 = zzagd.zzc(obj, zzq & 1048575);
                        zzacyVar.zzj(i11, zzc2);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzA(obj, i10)) {
                        zzw = zzagd.zzw(obj, zzq & 1048575);
                        zzacyVar.zzb(i11, zzw);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzA(obj, i10)) {
                        break;
                    }
                    zzH(i11, zzagd.zzf(obj, zzq & 1048575), zzacyVar);
                    break;
                case 9:
                    if (!zzA(obj, i10)) {
                        break;
                    }
                    zzacyVar.zzu(i11, zzagd.zzf(obj, zzq & 1048575), zzs(i10));
                    break;
                case 10:
                    if (!zzA(obj, i10)) {
                        break;
                    }
                    zzacyVar.zzd(i11, (zzacp) zzagd.zzf(obj, zzq & 1048575));
                    break;
                case 11:
                    if (zzA(obj, i10)) {
                        zzc3 = zzagd.zzc(obj, zzq & 1048575);
                        zzacyVar.zzF(i11, zzc3);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzA(obj, i10)) {
                        zzc4 = zzagd.zzc(obj, zzq & 1048575);
                        zzacyVar.zzh(i11, zzc4);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzA(obj, i10)) {
                        zzc5 = zzagd.zzc(obj, zzq & 1048575);
                        zzacyVar.zzv(i11, zzc5);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzA(obj, i10)) {
                        zzd4 = zzagd.zzd(obj, zzq & 1048575);
                        zzacyVar.zzx(i11, zzd4);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzA(obj, i10)) {
                        zzc6 = zzagd.zzc(obj, zzq & 1048575);
                        zzacyVar.zzz(i11, zzc6);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzA(obj, i10)) {
                        zzd5 = zzagd.zzd(obj, zzq & 1048575);
                        zzacyVar.zzB(i11, zzd5);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (!zzA(obj, i10)) {
                        break;
                    }
                    zzacyVar.zzp(i11, zzagd.zzf(obj, zzq & 1048575), zzs(i10));
                    break;
                case 18:
                    zzafe.zzJ(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 19:
                    zzafe.zzN(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 20:
                    zzafe.zzQ(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 21:
                    zzafe.zzY(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 22:
                    zzafe.zzP(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 23:
                    zzafe.zzM(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 24:
                    zzafe.zzL(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzafe.zzH(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzafe.zzW(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar);
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzafe.zzR(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, zzs(i10));
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzafe.zzI(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar);
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzafe.zzX(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzafe.zzK(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzafe.zzS(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 32:
                    zzafe.zzT(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 33:
                    zzafe.zzU(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 34:
                    zzafe.zzV(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, false);
                    break;
                case 35:
                    zzafe.zzJ(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzafe.zzN(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzafe.zzQ(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzafe.zzY(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzafe.zzP(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzafe.zzM(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzafe.zzL(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzafe.zzH(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzafe.zzX(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzafe.zzK(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzafe.zzS(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzafe.zzT(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzafe.zzU(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case 48:
                    zzafe.zzV(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, true);
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzafe.zzO(i11, (List) zzagd.zzf(obj, zzq & 1048575), zzacyVar, zzs(i10));
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzG(zzacyVar, i11, zzagd.zzf(obj, zzq & 1048575), i10);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzD(obj, i11, i10)) {
                        zza2 = zzj(obj, zzq & 1048575);
                        zzacyVar.zzf(i11, zza2);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzD(obj, i11, i10)) {
                        zzb2 = zzk(obj, zzq & 1048575);
                        zzacyVar.zzn(i11, zzb2);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (zzD(obj, i11, i10)) {
                        zzd = zzr(obj, zzq & 1048575);
                        zzacyVar.zzs(i11, zzd);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAWYER /* 54 */:
                    if (zzD(obj, i11, i10)) {
                        zzd2 = zzr(obj, zzq & 1048575);
                        zzacyVar.zzH(i11, zzd2);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LIBRARY /* 55 */:
                    if (zzD(obj, i11, i10)) {
                        zzc = zzn(obj, zzq & 1048575);
                        zzacyVar.zzq(i11, zzc);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (zzD(obj, i11, i10)) {
                        zzd3 = zzr(obj, zzq & 1048575);
                        zzacyVar.zzl(i11, zzd3);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (zzD(obj, i11, i10)) {
                        zzc2 = zzn(obj, zzq & 1048575);
                        zzacyVar.zzj(i11, zzc2);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzD(obj, i11, i10)) {
                        zzw = zzE(obj, zzq & 1048575);
                        zzacyVar.zzb(i11, zzw);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LODGING /* 59 */:
                    if (!zzD(obj, i11, i10)) {
                        break;
                    }
                    zzH(i11, zzagd.zzf(obj, zzq & 1048575), zzacyVar);
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzD(obj, i11, i10)) {
                        break;
                    }
                    zzacyVar.zzu(i11, zzagd.zzf(obj, zzq & 1048575), zzs(i10));
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzD(obj, i11, i10)) {
                        break;
                    }
                    zzacyVar.zzd(i11, (zzacp) zzagd.zzf(obj, zzq & 1048575));
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzD(obj, i11, i10)) {
                        zzc3 = zzn(obj, zzq & 1048575);
                        zzacyVar.zzF(i11, zzc3);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (zzD(obj, i11, i10)) {
                        zzc4 = zzn(obj, zzq & 1048575);
                        zzacyVar.zzh(i11, zzc4);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzD(obj, i11, i10)) {
                        zzc5 = zzn(obj, zzq & 1048575);
                        zzacyVar.zzv(i11, zzc5);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (zzD(obj, i11, i10)) {
                        zzd4 = zzr(obj, zzq & 1048575);
                        zzacyVar.zzx(i11, zzd4);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzD(obj, i11, i10)) {
                        zzc6 = zzn(obj, zzq & 1048575);
                        zzacyVar.zzz(i11, zzc6);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzD(obj, i11, i10)) {
                        zzd5 = zzr(obj, zzq & 1048575);
                        zzacyVar.zzB(i11, zzd5);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzD(obj, i11, i10)) {
                        break;
                    }
                    zzacyVar.zzp(i11, zzagd.zzf(obj, zzq & 1048575), zzs(i10));
                    break;
            }
        }
        zzaft zzaftVar = this.zzl;
        zzaftVar.zzg(zzaftVar.zzc(obj), zzacyVar);
    }
}
