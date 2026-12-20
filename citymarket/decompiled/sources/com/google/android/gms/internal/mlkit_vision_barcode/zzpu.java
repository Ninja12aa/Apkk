package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.location.places.Place;
import com.medallia.digital.mobilesdk.j3;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzpu<T> implements zzqc<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzra.zzr();
    private final int[] zzc;
    private final Object[] zzd;
    private final zzpr zze;
    private final boolean zzf;
    private final boolean zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzpf zzk;
    private final zzqp<?, ?> zzl;
    private final zzoc<?> zzm;
    private final zzpw zzn;
    private final zzpm zzo;

    /* JADX WARN: Multi-variable type inference failed */
    private zzpu(int[] iArr, int[] iArr2, Object[] objArr, int i10, int i11, zzpr zzprVar, boolean z10, boolean z11, int[] iArr3, int i12, int i13, zzpw zzpwVar, zzpf zzpfVar, zzqp<?, ?> zzqpVar, zzoc<?> zzocVar, zzpm zzpmVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zzg = zzprVar;
        boolean z12 = false;
        if (zzqpVar != 0 && zzqpVar.zza(i11)) {
            z12 = true;
        }
        this.zzf = z12;
        this.zzh = z11;
        this.zzi = iArr3;
        this.zzj = i12;
        this.zzn = i13;
        this.zzk = zzpwVar;
        this.zzl = zzpfVar;
        this.zzm = zzqpVar;
        this.zze = i11;
        this.zzo = zzocVar;
    }

    private final boolean zzA(T t10, int i10, int i11) {
        return zzra.zzd(t10, (long) (zzq(i11) & 1048575)) == i10;
    }

    private final void zzB(T t10, int i10, int i11) {
        zzra.zze(t10, zzq(i11) & 1048575, i10);
    }

    private final void zzC(T t10, zzoa zzoaVar) {
        int i10;
        if (this.zzf) {
            this.zzm.zzb(t10);
            throw null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i12 < length) {
            int zzp = zzp(i12);
            int i15 = this.zzc[i12];
            int zzr = zzr(zzp);
            if (zzr <= 17) {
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
            long j10 = zzp & i11;
            switch (zzr) {
                case 0:
                    if ((i13 & i10) == 0) {
                        break;
                    } else {
                        zzoaVar.zzf(i15, zzra.zzl(t10, j10));
                        continue;
                    }
                case 1:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zze(i15, zzra.zzj(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzc(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzh(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzi(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzj(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzk(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzl(i15, zzra.zzh(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if ((i13 & i10) != 0) {
                        zzE(i15, unsafe.getObject(t10, j10), zzoaVar);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzr(i15, unsafe.getObject(t10, j10), zzn(i12));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzn(i15, (zzns) unsafe.getObject(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzo(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzg(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzb(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzd(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzp(i15, unsafe.getInt(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzq(i15, unsafe.getLong(t10, j10));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if ((i13 & i10) != 0) {
                        zzoaVar.zzs(i15, unsafe.getObject(t10, j10), zzn(i12));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    zzqe.zzH(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    continue;
                case 19:
                    zzqe.zzI(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    continue;
                case 20:
                    zzqe.zzJ(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    continue;
                case 21:
                    zzqe.zzK(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    continue;
                case 22:
                    zzqe.zzO(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    continue;
                case 23:
                    zzqe.zzM(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    continue;
                case 24:
                    zzqe.zzR(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    continue;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzqe.zzU(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    continue;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzqe.zzV(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar);
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzqe.zzX(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, zzn(i12));
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzqe.zzW(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar);
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzqe.zzP(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzqe.zzT(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    break;
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzqe.zzS(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    break;
                case 32:
                    zzqe.zzN(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    break;
                case 33:
                    zzqe.zzQ(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    break;
                case 34:
                    zzqe.zzL(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, false);
                    break;
                case 35:
                    zzqe.zzH(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzqe.zzI(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzqe.zzJ(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzqe.zzK(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzqe.zzO(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzqe.zzM(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzqe.zzR(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzqe.zzU(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzqe.zzP(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzqe.zzT(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzqe.zzS(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzqe.zzN(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzqe.zzQ(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case 48:
                    zzqe.zzL(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, true);
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzqe.zzY(this.zzc[i12], (List) unsafe.getObject(t10, j10), zzoaVar, zzn(i12));
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzD(zzoaVar, i15, unsafe.getObject(t10, j10), i12);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzf(i15, zzs(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zze(i15, zzt(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzc(i15, zzv(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzh(i15, zzv(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzi(i15, zzu(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzj(i15, zzv(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzk(i15, zzu(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzl(i15, zzw(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzA(t10, i15, i12)) {
                        zzE(i15, unsafe.getObject(t10, j10), zzoaVar);
                        break;
                    }
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzr(i15, unsafe.getObject(t10, j10), zzn(i12));
                        break;
                    }
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzn(i15, (zzns) unsafe.getObject(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzo(i15, zzu(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzg(i15, zzu(t10, j10));
                        break;
                    }
                    break;
                case 64:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzb(i15, zzu(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzd(i15, zzv(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzp(i15, zzu(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzq(i15, zzv(t10, j10));
                        break;
                    }
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    if (zzA(t10, i15, i12)) {
                        zzoaVar.zzs(i15, unsafe.getObject(t10, j10), zzn(i12));
                        break;
                    }
                    break;
            }
            i12 += 3;
            i11 = 1048575;
        }
        zzqp<?, ?> zzqpVar = this.zzl;
        zzqpVar.zzg(zzqpVar.zzb(t10), zzoaVar);
    }

    private final <K, V> void zzD(zzoa zzoaVar, int i10, Object obj, int i11) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzE(int i10, Object obj, zzoa zzoaVar) {
        if (obj instanceof String) {
            zzoaVar.zzm(i10, (String) obj);
        } else {
            zzoaVar.zzn(i10, (zzns) obj);
        }
    }

    static <T> zzpu<T> zzf(Class<T> cls, zzpo zzpoVar, zzpw zzpwVar, zzpf zzpfVar, zzqp<?, ?> zzqpVar, zzoc<?> zzocVar, zzpm zzpmVar) {
        if (zzpoVar instanceof zzqb) {
            return zzg((zzqb) zzpoVar, zzpwVar, zzpfVar, zzqpVar, zzocVar, zzpmVar);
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
    static <T> zzpu<T> zzg(zzqb zzqbVar, zzpw zzpwVar, zzpf zzpfVar, zzqp<?, ?> zzqpVar, zzoc<?> zzocVar, zzpm zzpmVar) {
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
        Field zzi;
        char charAt12;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field zzi2;
        Object obj2;
        Field zzi3;
        int i36;
        char charAt13;
        int i37;
        char charAt14;
        int i38;
        char charAt15;
        int i39;
        char charAt16;
        boolean z10 = zzqbVar.zzc() == 2;
        String zzd = zzqbVar.zzd();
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
        Object[] zze = zzqbVar.zze();
        Class<?> cls = zzqbVar.zzb().getClass();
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
                        zzi2 = zzi(cls, (String) obj);
                        zze[i92] = zzi2;
                    } else {
                        zzi2 = (Field) obj;
                    }
                    iArr2 = iArr3;
                    i26 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzi2);
                    int i93 = i92 + 1;
                    obj2 = zze[i93];
                    if (obj2 instanceof Field) {
                        zzi3 = zzi(cls, (String) obj2);
                        zze[i93] = zzi3;
                    } else {
                        zzi3 = (Field) obj2;
                    }
                    str = zzd;
                    i30 = i12;
                    objArr = objArr2;
                    i28 = i11;
                    i31 = i89;
                    i29 = (int) unsafe.objectFieldOffset(zzi3);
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
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzi2);
                int i932 = i922 + 1;
                obj2 = zze[i932];
                if (obj2 instanceof Field) {
                }
                str = zzd;
                i30 = i12;
                objArr = objArr2;
                i28 = i11;
                i31 = i89;
                i29 = (int) unsafe.objectFieldOffset(zzi3);
                objectFieldOffset = objectFieldOffset22;
                i32 = 0;
            } else {
                iArr2 = iArr3;
                i26 = charAt;
                i27 = i13;
                int i94 = i11 + 1;
                Field zzi4 = zzi(cls, (String) zze[i11]);
                if (i82 == 9 || i82 == 17) {
                    int i95 = i72 / 3;
                    objArr2[i95 + i95 + 1] = zzi4.getType();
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
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzi4);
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
                                    zzi = (Field) obj3;
                                } else {
                                    zzi = zzi(cls, (String) obj3);
                                    zze[i105] = zzi;
                                }
                                i30 = i12;
                                i32 = charAt26 % 32;
                                i29 = (int) unsafe.objectFieldOffset(zzi);
                            }
                            if (i82 >= 18 && i82 <= 49) {
                                iArr[i71] = objectFieldOffset;
                                i71++;
                            }
                        }
                    }
                    i28 = i33;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzi4);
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
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzi4);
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
        return new zzpu<>(iArr3, objArr2, charAt, i13, zzqbVar.zzb(), z10, false, iArr, charAt3, i69, zzpwVar, zzpfVar, zzqpVar, zzocVar, zzpmVar, null);
    }

    private static Field zzi(Class<?> cls, String str) {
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

    private final void zzj(T t10, T t11, int i10) {
        long zzp = zzp(i10) & 1048575;
        if (zzy(t11, i10)) {
            Object zzn = zzra.zzn(t10, zzp);
            Object zzn2 = zzra.zzn(t11, zzp);
            if (zzn != null && zzn2 != null) {
                zzn2 = zzou.zzi(zzn, zzn2);
            } else if (zzn2 == null) {
                return;
            }
            zzra.zzo(t10, zzp, zzn2);
            zzz(t10, i10);
        }
    }

    private final void zzk(T t10, T t11, int i10) {
        int zzp = zzp(i10);
        int i11 = this.zzc[i10];
        long j10 = zzp & 1048575;
        if (zzA(t11, i11, i10)) {
            Object zzn = zzA(t10, i11, i10) ? zzra.zzn(t10, j10) : null;
            Object zzn2 = zzra.zzn(t11, j10);
            if (zzn != null && zzn2 != null) {
                zzn2 = zzou.zzi(zzn, zzn2);
            } else if (zzn2 == null) {
                return;
            }
            zzra.zzo(t10, j10, zzn2);
            zzB(t10, i11, i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x032f, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode.zzns) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ff, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode.zzns) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0102, code lost:
    
        r8 = com.google.android.gms.internal.mlkit_vision_barcode.zznz.zzu(r8);
        r7 = com.google.android.gms.internal.mlkit_vision_barcode.zznz.zzy((java.lang.String) r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzl(T t10) {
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
        int zzu2;
        int zzx;
        int zzw;
        Unsafe unsafe = zzb;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        for (int i17 = 0; i17 < this.zzc.length; i17 += 3) {
            int zzp = zzp(i17);
            int i18 = this.zzc[i17];
            int zzr2 = zzr(zzp);
            if (zzr2 <= 17) {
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
            long j12 = zzp & 1048575;
            switch (zzr2) {
                case 0:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 8;
                    i14 += zzc;
                    break;
                case 1:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 4;
                    i14 += zzc;
                    break;
                case 2:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    j10 = unsafe.getLong(t10, j12);
                    zzu2 = zznz.zzu(i18);
                    zzx = zznz.zzx(j10);
                    zzc = zzu2 + zzx;
                    i14 += zzc;
                    break;
                case 3:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    j10 = unsafe.getLong(t10, j12);
                    zzu2 = zznz.zzu(i18);
                    zzx = zznz.zzx(j10);
                    zzc = zzu2 + zzx;
                    i14 += zzc;
                    break;
                case 4:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    i12 = unsafe.getInt(t10, j12);
                    zzu = zznz.zzu(i18);
                    zzr = zznz.zzv(i12);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case 5:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 8;
                    i14 += zzc;
                    break;
                case 6:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 4;
                    i14 += zzc;
                    break;
                case 7:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 1;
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
                    zzc = zzqe.zzw(i18, unsafe.getObject(t10, j12), zzn(i17));
                    i14 += zzc;
                    break;
                case 10:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    object = unsafe.getObject(t10, j12);
                    int zzu3 = zznz.zzu(i18);
                    int zzc2 = ((zzns) object).zzc();
                    zzw = zzu3 + zznz.zzw(zzc2) + zzc2;
                    i14 += zzw;
                    break;
                case 11:
                    if ((i15 & i10) != 0) {
                        i11 = unsafe.getInt(t10, j12);
                        zzu = zznz.zzu(i18);
                        zzr = zznz.zzw(i11);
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
                    zzu = zznz.zzu(i18);
                    zzr = zznz.zzv(i12);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case 13:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 4;
                    i14 += zzc;
                    break;
                case 14:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 8;
                    i14 += zzc;
                    break;
                case 15:
                    if ((i15 & i10) != 0) {
                        i13 = unsafe.getInt(t10, j12);
                        zzu = zznz.zzu(i18);
                        i11 = zznz.zzC(i13);
                        zzr = zznz.zzw(i11);
                        zzw = zzu + zzr;
                        i14 += zzw;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i15 & i10) != 0) {
                        j11 = unsafe.getLong(t10, j12);
                        zzu2 = zznz.zzu(i18);
                        zzx = zznz.zzx(zznz.zzD(j11));
                        zzc = zzu2 + zzx;
                        i14 += zzc;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i15 & i10) == 0) {
                        break;
                    }
                    zzc = zznz.zzG(i18, (zzpr) unsafe.getObject(t10, j12), zzn(i17));
                    i14 += zzc;
                    break;
                case 18:
                case 23:
                case 32:
                    zzc = zzqe.zzs(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 19:
                case 24:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzc = zzqe.zzq(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 20:
                    zzc = zzqe.zzc(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 21:
                    zzc = zzqe.zze(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 22:
                    zzc = zzqe.zzk(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzc = zzqe.zzu(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzc = zzqe.zzv(i18, (List) unsafe.getObject(t10, j12));
                    i14 += zzc;
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzc = zzqe.zzx(i18, (List) unsafe.getObject(t10, j12), zzn(i17));
                    i14 += zzc;
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzc = zzqe.zzy(i18, (List) unsafe.getObject(t10, j12));
                    i14 += zzc;
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzc = zzqe.zzm(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzc = zzqe.zzi(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 33:
                    zzc = zzqe.zzo(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 34:
                    zzc = zzqe.zzg(i18, (List) unsafe.getObject(t10, j12), false);
                    i14 += zzc;
                    break;
                case 35:
                    zzr = zzqe.zzr((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzr = zzqe.zzp((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzr = zzqe.zzb((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzr = zzqe.zzd((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzr = zzqe.zzj((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzr = zzqe.zzr((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzr = zzqe.zzp((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzr = zzqe.zzt((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzr = zzqe.zzl((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzr = zzqe.zzh((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzr = zzqe.zzp((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzr = zzqe.zzr((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzr = zzqe.zzn((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case 48:
                    zzr = zzqe.zzf((List) unsafe.getObject(t10, j12));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i18) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzc = zzqe.zzz(i18, (List) unsafe.getObject(t10, j12), zzn(i17));
                    i14 += zzc;
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzpm.zza(i18, unsafe.getObject(t10, j12), zzo(i17));
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 8;
                    i14 += zzc;
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 4;
                    i14 += zzc;
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    j10 = zzv(t10, j12);
                    zzu2 = zznz.zzu(i18);
                    zzx = zznz.zzx(j10);
                    zzc = zzu2 + zzx;
                    i14 += zzc;
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    j10 = zzv(t10, j12);
                    zzu2 = zznz.zzu(i18);
                    zzx = zznz.zzx(j10);
                    zzc = zzu2 + zzx;
                    i14 += zzc;
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    i12 = zzu(t10, j12);
                    zzu = zznz.zzu(i18);
                    zzr = zznz.zzv(i12);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 8;
                    i14 += zzc;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 4;
                    i14 += zzc;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 1;
                    i14 += zzc;
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzA(t10, i18, i17)) {
                        object = unsafe.getObject(t10, j12);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    zzc = zzqe.zzw(i18, unsafe.getObject(t10, j12), zzn(i17));
                    i14 += zzc;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    object = unsafe.getObject(t10, j12);
                    int zzu32 = zznz.zzu(i18);
                    int zzc22 = ((zzns) object).zzc();
                    zzw = zzu32 + zznz.zzw(zzc22) + zzc22;
                    i14 += zzw;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzA(t10, i18, i17)) {
                        i11 = zzu(t10, j12);
                        zzu = zznz.zzu(i18);
                        zzr = zznz.zzw(i11);
                        zzw = zzu + zzr;
                        i14 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    i12 = zzu(t10, j12);
                    zzu = zznz.zzu(i18);
                    zzr = zznz.zzv(i12);
                    zzw = zzu + zzr;
                    i14 += zzw;
                    break;
                case 64:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 4;
                    i14 += zzc;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    zzc = zznz.zzu(i18) + 8;
                    i14 += zzc;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzA(t10, i18, i17)) {
                        i13 = zzu(t10, j12);
                        zzu = zznz.zzu(i18);
                        i11 = zznz.zzC(i13);
                        zzr = zznz.zzw(i11);
                        zzw = zzu + zzr;
                        i14 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzA(t10, i18, i17)) {
                        j11 = zzv(t10, j12);
                        zzu2 = zznz.zzu(i18);
                        zzx = zznz.zzx(zznz.zzD(j11));
                        zzc = zzu2 + zzx;
                        i14 += zzc;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzA(t10, i18, i17)) {
                        break;
                    }
                    zzc = zznz.zzG(i18, (zzpr) unsafe.getObject(t10, j12), zzn(i17));
                    i14 += zzc;
                    break;
            }
        }
        zzqp<?, ?> zzqpVar = this.zzl;
        int zzf = i14 + zzqpVar.zzf(zzqpVar.zzb(t10));
        if (!this.zzf) {
            return zzf;
        }
        this.zzm.zzb(t10);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x0339, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode.zzns) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f8, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode.zzns) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00fb, code lost:
    
        r5 = com.google.android.gms.internal.mlkit_vision_barcode.zznz.zzu(r6);
        r4 = com.google.android.gms.internal.mlkit_vision_barcode.zznz.zzy((java.lang.String) r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzm(T t10) {
        long zzf;
        Object zzn;
        int zzd;
        int zzd2;
        int zzd3;
        long zzf2;
        int zzc;
        int zzr;
        int zzu;
        int zzu2;
        int zzw;
        Unsafe unsafe = zzb;
        int i10 = 0;
        for (int i11 = 0; i11 < this.zzc.length; i11 += 3) {
            int zzp = zzp(i11);
            int zzr2 = zzr(zzp);
            int i12 = this.zzc[i11];
            long j10 = zzp & 1048575;
            if (zzr2 >= zzoh.zzJ.zza() && zzr2 <= zzoh.zzW.zza()) {
                int i13 = this.zzc[i11 + 2];
            }
            switch (zzr2) {
                case 0:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 8;
                    i10 += zzc;
                    break;
                case 1:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 4;
                    i10 += zzc;
                    break;
                case 2:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzf = zzra.zzf(t10, j10);
                    zzu2 = zznz.zzu(i12);
                    i10 += zzu2 + zznz.zzx(zzf);
                    break;
                case 3:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzf = zzra.zzf(t10, j10);
                    zzu2 = zznz.zzu(i12);
                    i10 += zzu2 + zznz.zzx(zzf);
                    break;
                case 4:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzd2 = zzra.zzd(t10, j10);
                    zzu = zznz.zzu(i12);
                    zzr = zznz.zzv(zzd2);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case 5:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 8;
                    i10 += zzc;
                    break;
                case 6:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 4;
                    i10 += zzc;
                    break;
                case 7:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 1;
                    i10 += zzc;
                    break;
                case 8:
                    if (zzy(t10, i11)) {
                        zzn = zzra.zzn(t10, j10);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzc = zzqe.zzw(i12, zzra.zzn(t10, j10), zzn(i11));
                    i10 += zzc;
                    break;
                case 10:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzn = zzra.zzn(t10, j10);
                    int zzu3 = zznz.zzu(i12);
                    int zzc2 = ((zzns) zzn).zzc();
                    zzw = zzu3 + zznz.zzw(zzc2) + zzc2;
                    i10 += zzw;
                    break;
                case 11:
                    if (zzy(t10, i11)) {
                        zzd = zzra.zzd(t10, j10);
                        zzu = zznz.zzu(i12);
                        zzr = zznz.zzw(zzd);
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzd2 = zzra.zzd(t10, j10);
                    zzu = zznz.zzu(i12);
                    zzr = zznz.zzv(zzd2);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case 13:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 4;
                    i10 += zzc;
                    break;
                case 14:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 8;
                    i10 += zzc;
                    break;
                case 15:
                    if (zzy(t10, i11)) {
                        zzd3 = zzra.zzd(t10, j10);
                        zzu = zznz.zzu(i12);
                        zzd = zznz.zzC(zzd3);
                        zzr = zznz.zzw(zzd);
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzy(t10, i11)) {
                        zzf2 = zzra.zzf(t10, j10);
                        zzu2 = zznz.zzu(i12);
                        zzf = zznz.zzD(zzf2);
                        i10 += zzu2 + zznz.zzx(zzf);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (!zzy(t10, i11)) {
                        break;
                    }
                    zzc = zznz.zzG(i12, (zzpr) zzra.zzn(t10, j10), zzn(i11));
                    i10 += zzc;
                    break;
                case 18:
                case 23:
                case 32:
                    zzc = zzqe.zzs(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 19:
                case 24:
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzc = zzqe.zzq(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 20:
                    zzc = zzqe.zzc(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 21:
                    zzc = zzqe.zze(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 22:
                    zzc = zzqe.zzk(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzc = zzqe.zzu(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzc = zzqe.zzv(i12, (List) zzra.zzn(t10, j10));
                    i10 += zzc;
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzc = zzqe.zzx(i12, (List) zzra.zzn(t10, j10), zzn(i11));
                    i10 += zzc;
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzc = zzqe.zzy(i12, (List) zzra.zzn(t10, j10));
                    i10 += zzc;
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzc = zzqe.zzm(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzc = zzqe.zzi(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 33:
                    zzc = zzqe.zzo(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 34:
                    zzc = zzqe.zzg(i12, (List) zzra.zzn(t10, j10), false);
                    i10 += zzc;
                    break;
                case 35:
                    zzr = zzqe.zzr((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzr = zzqe.zzp((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzr = zzqe.zzb((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzr = zzqe.zzd((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzr = zzqe.zzj((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzr = zzqe.zzr((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzr = zzqe.zzp((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzr = zzqe.zzt((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzr = zzqe.zzl((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzr = zzqe.zzh((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzr = zzqe.zzp((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzr = zzqe.zzr((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzr = zzqe.zzn((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case 48:
                    zzr = zzqe.zzf((List) unsafe.getObject(t10, j10));
                    if (zzr <= 0) {
                        break;
                    }
                    zzu = zznz.zzu(i12) + zznz.zzw(zzr);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzc = zzqe.zzz(i12, (List) zzra.zzn(t10, j10), zzn(i11));
                    i10 += zzc;
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzpm.zza(i12, zzra.zzn(t10, j10), zzo(i11));
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 8;
                    i10 += zzc;
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 4;
                    i10 += zzc;
                    break;
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzf = zzv(t10, j10);
                    zzu2 = zznz.zzu(i12);
                    i10 += zzu2 + zznz.zzx(zzf);
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzf = zzv(t10, j10);
                    zzu2 = zznz.zzu(i12);
                    i10 += zzu2 + zznz.zzx(zzf);
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzd2 = zzu(t10, j10);
                    zzu = zznz.zzu(i12);
                    zzr = zznz.zzv(zzd2);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 8;
                    i10 += zzc;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 4;
                    i10 += zzc;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 1;
                    i10 += zzc;
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (zzA(t10, i12, i11)) {
                        zzn = zzra.zzn(t10, j10);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzc = zzqe.zzw(i12, zzra.zzn(t10, j10), zzn(i11));
                    i10 += zzc;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzn = zzra.zzn(t10, j10);
                    int zzu32 = zznz.zzu(i12);
                    int zzc22 = ((zzns) zzn).zzc();
                    zzw = zzu32 + zznz.zzw(zzc22) + zzc22;
                    i10 += zzw;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzA(t10, i12, i11)) {
                        zzd = zzu(t10, j10);
                        zzu = zznz.zzu(i12);
                        zzr = zznz.zzw(zzd);
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzd2 = zzu(t10, j10);
                    zzu = zznz.zzu(i12);
                    zzr = zznz.zzv(zzd2);
                    zzw = zzu + zzr;
                    i10 += zzw;
                    break;
                case 64:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 4;
                    i10 += zzc;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzc = zznz.zzu(i12) + 8;
                    i10 += zzc;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzA(t10, i12, i11)) {
                        zzd3 = zzu(t10, j10);
                        zzu = zznz.zzu(i12);
                        zzd = zznz.zzC(zzd3);
                        zzr = zznz.zzw(zzd);
                        zzw = zzu + zzr;
                        i10 += zzw;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzA(t10, i12, i11)) {
                        zzf2 = zzv(t10, j10);
                        zzu2 = zznz.zzu(i12);
                        zzf = zznz.zzD(zzf2);
                        i10 += zzu2 + zznz.zzx(zzf);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzA(t10, i12, i11)) {
                        break;
                    }
                    zzc = zznz.zzG(i12, (zzpr) zzra.zzn(t10, j10), zzn(i11));
                    i10 += zzc;
                    break;
            }
        }
        zzqp<?, ?> zzqpVar = this.zzl;
        return i10 + zzqpVar.zzf(zzqpVar.zzb(t10));
    }

    private final zzqc zzn(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzqc zzqcVar = (zzqc) this.zzd[i12];
        if (zzqcVar != null) {
            return zzqcVar;
        }
        zzqc<T> zzb2 = zzpz.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final Object zzo(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private final int zzp(int i10) {
        return this.zzc[i10 + 1];
    }

    private final int zzq(int i10) {
        return this.zzc[i10 + 2];
    }

    private static int zzr(int i10) {
        return (i10 >>> 20) & j3.f23711c;
    }

    private static <T> double zzs(T t10, long j10) {
        return ((Double) zzra.zzn(t10, j10)).doubleValue();
    }

    private static <T> float zzt(T t10, long j10) {
        return ((Float) zzra.zzn(t10, j10)).floatValue();
    }

    private static <T> int zzu(T t10, long j10) {
        return ((Integer) zzra.zzn(t10, j10)).intValue();
    }

    private static <T> long zzv(T t10, long j10) {
        return ((Long) zzra.zzn(t10, j10)).longValue();
    }

    private static <T> boolean zzw(T t10, long j10) {
        return ((Boolean) zzra.zzn(t10, j10)).booleanValue();
    }

    private final boolean zzx(T t10, T t11, int i10) {
        return zzy(t10, i10) == zzy(t11, i10);
    }

    private final boolean zzy(T t10, int i10) {
        int zzq = zzq(i10);
        long j10 = zzq & 1048575;
        if (j10 != 1048575) {
            return (zzra.zzd(t10, j10) & (1 << (zzq >>> 20))) != 0;
        }
        int zzp = zzp(i10);
        long j11 = zzp & 1048575;
        switch (zzr(zzp)) {
            case 0:
                return zzra.zzl(t10, j11) != 0.0d;
            case 1:
                return zzra.zzj(t10, j11) != 0.0f;
            case 2:
                return zzra.zzf(t10, j11) != 0;
            case 3:
                return zzra.zzf(t10, j11) != 0;
            case 4:
                return zzra.zzd(t10, j11) != 0;
            case 5:
                return zzra.zzf(t10, j11) != 0;
            case 6:
                return zzra.zzd(t10, j11) != 0;
            case 7:
                return zzra.zzh(t10, j11);
            case 8:
                Object zzn = zzra.zzn(t10, j11);
                if (zzn instanceof String) {
                    return !((String) zzn).isEmpty();
                }
                if (zzn instanceof zzns) {
                    return !zzns.zzb.equals(zzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzra.zzn(t10, j11) != null;
            case 10:
                return !zzns.zzb.equals(zzra.zzn(t10, j11));
            case 11:
                return zzra.zzd(t10, j11) != 0;
            case 12:
                return zzra.zzd(t10, j11) != 0;
            case 13:
                return zzra.zzd(t10, j11) != 0;
            case 14:
                return zzra.zzf(t10, j11) != 0;
            case 15:
                return zzra.zzd(t10, j11) != 0;
            case 16:
                return zzra.zzf(t10, j11) != 0;
            case 17:
                return zzra.zzn(t10, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzz(T t10, int i10) {
        int zzq = zzq(i10);
        long j10 = 1048575 & zzq;
        if (j10 == 1048575) {
            return;
        }
        zzra.zze(t10, j10, (1 << (zzq >>> 20)) | zzra.zzd(t10, j10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final boolean zza(T t10, T t11) {
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzp = zzp(i10);
            long j10 = zzp & 1048575;
            switch (zzr(zzp)) {
                case 0:
                    if (zzx(t10, t11, i10) && Double.doubleToLongBits(zzra.zzl(t10, j10)) == Double.doubleToLongBits(zzra.zzl(t11, j10))) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzx(t10, t11, i10) && Float.floatToIntBits(zzra.zzj(t10, j10)) == Float.floatToIntBits(zzra.zzj(t11, j10))) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzx(t10, t11, i10) && zzra.zzf(t10, j10) == zzra.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzx(t10, t11, i10) && zzra.zzf(t10, j10) == zzra.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzx(t10, t11, i10) && zzra.zzd(t10, j10) == zzra.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzx(t10, t11, i10) && zzra.zzf(t10, j10) == zzra.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzx(t10, t11, i10) && zzra.zzd(t10, j10) == zzra.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzx(t10, t11, i10) && zzra.zzh(t10, j10) == zzra.zzh(t11, j10)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzx(t10, t11, i10) && zzqe.zzD(zzra.zzn(t10, j10), zzra.zzn(t11, j10))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzx(t10, t11, i10) && zzqe.zzD(zzra.zzn(t10, j10), zzra.zzn(t11, j10))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzx(t10, t11, i10) && zzqe.zzD(zzra.zzn(t10, j10), zzra.zzn(t11, j10))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzx(t10, t11, i10) && zzra.zzd(t10, j10) == zzra.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzx(t10, t11, i10) && zzra.zzd(t10, j10) == zzra.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzx(t10, t11, i10) && zzra.zzd(t10, j10) == zzra.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzx(t10, t11, i10) && zzra.zzf(t10, j10) == zzra.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzx(t10, t11, i10) && zzra.zzd(t10, j10) == zzra.zzd(t11, j10)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzx(t10, t11, i10) && zzra.zzf(t10, j10) == zzra.zzf(t11, j10)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzx(t10, t11, i10) && zzqe.zzD(zzra.zzn(t10, j10), zzra.zzn(t11, j10))) {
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
                    if (!zzqe.zzD(zzra.zzn(t10, j10), zzra.zzn(t11, j10))) {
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
                    long zzq = zzq(i10) & 1048575;
                    if (zzra.zzd(t10, zzq) == zzra.zzd(t11, zzq) && zzqe.zzD(zzra.zzn(t10, j10), zzra.zzn(t11, j10))) {
                        break;
                    }
                    return false;
            }
        }
        if (!this.zzl.zzb(t10).equals(this.zzl.zzb(t11))) {
            return false;
        }
        if (!this.zzf) {
            return true;
        }
        this.zzm.zzb(t10);
        this.zzm.zzb(t11);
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
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzb(T t10) {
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
            int zzp = zzp(i12);
            int i13 = this.zzc[i12];
            long j10 = 1048575 & zzp;
            int i14 = 37;
            switch (zzr(zzp)) {
                case 0:
                    i10 = i11 * 53;
                    zzl = zzra.zzl(t10, j10);
                    zzf = Double.doubleToLongBits(zzl);
                    zzd = zzou.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case 1:
                    i10 = i11 * 53;
                    zzj = zzra.zzj(t10, j10);
                    zzd = Float.floatToIntBits(zzj);
                    i11 = i10 + zzd;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i11 * 53;
                    zzf = zzra.zzf(t10, j10);
                    zzd = zzou.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i10 = i11 * 53;
                    zzd = zzra.zzd(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case 7:
                    i10 = i11 * 53;
                    zzh = zzra.zzh(t10, j10);
                    zzd = zzou.zzf(zzh);
                    i11 = i10 + zzd;
                    break;
                case 8:
                    i10 = i11 * 53;
                    zzd = ((String) zzra.zzn(t10, j10)).hashCode();
                    i11 = i10 + zzd;
                    break;
                case 9:
                    zzn = zzra.zzn(t10, j10);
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
                    zzd = zzra.zzn(t10, j10).hashCode();
                    i11 = i10 + zzd;
                    break;
                case 17:
                    zzn = zzra.zzn(t10, j10);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzA(t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzl = zzs(t10, j10);
                        zzf = Double.doubleToLongBits(zzl);
                        zzd = zzou.zze(zzf);
                        i11 = i10 + zzd;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzA(t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzj = zzt(t10, j10);
                        zzd = Float.floatToIntBits(zzj);
                        i11 = i10 + zzd;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzv(t10, j10);
                    zzd = zzou.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LAWYER /* 54 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzv(t10, j10);
                    zzd = zzou.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LIBRARY /* 55 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzu(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzv(t10, j10);
                    zzd = zzou.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzu(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzA(t10, i13, i12)) {
                        i10 = i11 * 53;
                        zzh = zzw(t10, j10);
                        zzd = zzou.zzf(zzh);
                        i11 = i10 + zzd;
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LODGING /* 59 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = ((String) zzra.zzn(t10, j10)).hashCode();
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzra.zzn(t10, j10).hashCode();
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzra.zzn(t10, j10).hashCode();
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzu(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzu(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case 64:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzu(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzv(t10, j10);
                    zzd = zzou.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzu(t10, j10);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzf = zzv(t10, j10);
                    zzd = zzou.zze(zzf);
                    i11 = i10 + zzd;
                    break;
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzA(t10, i13, i12)) {
                        break;
                    }
                    i10 = i11 * 53;
                    zzd = zzra.zzn(t10, j10).hashCode();
                    i11 = i10 + zzd;
                    break;
            }
        }
        int hashCode = (i11 * 53) + this.zzl.zzb(t10).hashCode();
        if (!this.zzf) {
            return hashCode;
        }
        this.zzm.zzb(t10);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final void zzc(T t10, T t11) {
        t11.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzp = zzp(i10);
            long j10 = 1048575 & zzp;
            int i11 = this.zzc[i10];
            switch (zzr(zzp)) {
                case 0:
                    if (zzy(t11, i10)) {
                        zzra.zzm(t10, j10, zzra.zzl(t11, j10));
                        zzz(t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzy(t11, i10)) {
                        zzra.zzk(t10, j10, zzra.zzj(t11, j10));
                        zzz(t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zzg(t10, j10, zzra.zzf(t11, j10));
                    zzz(t10, i10);
                    break;
                case 3:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zzg(t10, j10, zzra.zzf(t11, j10));
                    zzz(t10, i10);
                    break;
                case 4:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zze(t10, j10, zzra.zzd(t11, j10));
                    zzz(t10, i10);
                    break;
                case 5:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zzg(t10, j10, zzra.zzf(t11, j10));
                    zzz(t10, i10);
                    break;
                case 6:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zze(t10, j10, zzra.zzd(t11, j10));
                    zzz(t10, i10);
                    break;
                case 7:
                    if (zzy(t11, i10)) {
                        zzra.zzi(t10, j10, zzra.zzh(t11, j10));
                        zzz(t10, i10);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zzo(t10, j10, zzra.zzn(t11, j10));
                    zzz(t10, i10);
                    break;
                case 9:
                case 17:
                    zzj(t10, t11, i10);
                    break;
                case 10:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zzo(t10, j10, zzra.zzn(t11, j10));
                    zzz(t10, i10);
                    break;
                case 11:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zze(t10, j10, zzra.zzd(t11, j10));
                    zzz(t10, i10);
                    break;
                case 12:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zze(t10, j10, zzra.zzd(t11, j10));
                    zzz(t10, i10);
                    break;
                case 13:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zze(t10, j10, zzra.zzd(t11, j10));
                    zzz(t10, i10);
                    break;
                case 14:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zzg(t10, j10, zzra.zzf(t11, j10));
                    zzz(t10, i10);
                    break;
                case 15:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zze(t10, j10, zzra.zzd(t11, j10));
                    zzz(t10, i10);
                    break;
                case 16:
                    if (!zzy(t11, i10)) {
                        break;
                    }
                    zzra.zzg(t10, j10, zzra.zzf(t11, j10));
                    zzz(t10, i10);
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
                    this.zzk.zzb(t10, t11, j10);
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzqe.zzG(this.zzo, t10, t11, j10);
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
                    if (!zzA(t11, i11, i10)) {
                        break;
                    }
                    zzra.zzo(t10, j10, zzra.zzn(t11, j10));
                    zzB(t10, i11, i10);
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                case Place.TYPE_PAINTER /* 68 */:
                    zzk(t10, t11, i10);
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                case Place.TYPE_MOSQUE /* 62 */:
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                case 64:
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                case Place.TYPE_MUSEUM /* 66 */:
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (!zzA(t11, i11, i10)) {
                        break;
                    }
                    zzra.zzo(t10, j10, zzra.zzn(t11, j10));
                    zzB(t10, i11, i10);
                    break;
            }
        }
        zzqe.zzF(this.zzl, t10, t11);
        if (this.zzf) {
            zzqe.zzE(this.zzm, t10, t11);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final int zzd(T t10) {
        return this.zzg ? zzm(t10) : zzl(t10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final void zze(T t10) {
        int i10;
        int i11 = this.zzi;
        while (true) {
            i10 = this.zzj;
            if (i11 >= i10) {
                break;
            }
            long zzp = zzp(this.zzh[i11]) & 1048575;
            Object zzn = zzra.zzn(t10, zzp);
            if (zzn != null) {
                ((zzpl) zzn).zzc();
                zzra.zzo(t10, zzp, zzn);
            }
            i11++;
        }
        int length = this.zzh.length;
        while (i10 < length) {
            this.zzk.zza(t10, this.zzh[i10]);
            i10++;
        }
        this.zzl.zzc(t10);
        if (this.zzf) {
            this.zzm.zzc(t10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqc
    public final void zzh(T t10, zzoa zzoaVar) {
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
        if (!this.zzg) {
            zzC(t10, zzoaVar);
            return;
        }
        if (this.zzf) {
            this.zzm.zzb(t10);
            throw null;
        }
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzp = zzp(i10);
            int i11 = this.zzc[i10];
            switch (zzr(zzp)) {
                case 0:
                    if (zzy(t10, i10)) {
                        zzl = zzra.zzl(t10, zzp & 1048575);
                        zzoaVar.zzf(i11, zzl);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzy(t10, i10)) {
                        zzj = zzra.zzj(t10, zzp & 1048575);
                        zzoaVar.zze(i11, zzj);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzy(t10, i10)) {
                        zzf = zzra.zzf(t10, zzp & 1048575);
                        zzoaVar.zzc(i11, zzf);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzy(t10, i10)) {
                        zzf2 = zzra.zzf(t10, zzp & 1048575);
                        zzoaVar.zzh(i11, zzf2);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzy(t10, i10)) {
                        zzd = zzra.zzd(t10, zzp & 1048575);
                        zzoaVar.zzi(i11, zzd);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzy(t10, i10)) {
                        zzf3 = zzra.zzf(t10, zzp & 1048575);
                        zzoaVar.zzj(i11, zzf3);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzy(t10, i10)) {
                        zzd2 = zzra.zzd(t10, zzp & 1048575);
                        zzoaVar.zzk(i11, zzd2);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzy(t10, i10)) {
                        zzh = zzra.zzh(t10, zzp & 1048575);
                        zzoaVar.zzl(i11, zzh);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzy(t10, i10)) {
                        break;
                    }
                    zzE(i11, zzra.zzn(t10, zzp & 1048575), zzoaVar);
                    break;
                case 9:
                    if (!zzy(t10, i10)) {
                        break;
                    }
                    zzoaVar.zzr(i11, zzra.zzn(t10, zzp & 1048575), zzn(i10));
                    break;
                case 10:
                    if (!zzy(t10, i10)) {
                        break;
                    }
                    zzoaVar.zzn(i11, (zzns) zzra.zzn(t10, zzp & 1048575));
                    break;
                case 11:
                    if (zzy(t10, i10)) {
                        zzd3 = zzra.zzd(t10, zzp & 1048575);
                        zzoaVar.zzo(i11, zzd3);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzy(t10, i10)) {
                        zzd4 = zzra.zzd(t10, zzp & 1048575);
                        zzoaVar.zzg(i11, zzd4);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzy(t10, i10)) {
                        zzd5 = zzra.zzd(t10, zzp & 1048575);
                        zzoaVar.zzb(i11, zzd5);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzy(t10, i10)) {
                        zzf4 = zzra.zzf(t10, zzp & 1048575);
                        zzoaVar.zzd(i11, zzf4);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzy(t10, i10)) {
                        zzd6 = zzra.zzd(t10, zzp & 1048575);
                        zzoaVar.zzp(i11, zzd6);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzy(t10, i10)) {
                        zzf5 = zzra.zzf(t10, zzp & 1048575);
                        zzoaVar.zzq(i11, zzf5);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (!zzy(t10, i10)) {
                        break;
                    }
                    zzoaVar.zzs(i11, zzra.zzn(t10, zzp & 1048575), zzn(i10));
                    break;
                case 18:
                    zzqe.zzH(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 19:
                    zzqe.zzI(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 20:
                    zzqe.zzJ(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 21:
                    zzqe.zzK(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 22:
                    zzqe.zzO(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 23:
                    zzqe.zzM(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 24:
                    zzqe.zzR(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    zzqe.zzU(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    zzqe.zzV(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar);
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    zzqe.zzX(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, zzn(i10));
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    zzqe.zzW(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar);
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    zzqe.zzP(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    zzqe.zzT(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    zzqe.zzS(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 32:
                    zzqe.zzN(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 33:
                    zzqe.zzQ(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 34:
                    zzqe.zzL(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, false);
                    break;
                case 35:
                    zzqe.zzH(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_FIRE_STATION /* 36 */:
                    zzqe.zzI(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    zzqe.zzJ(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    zzqe.zzK(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_FUNERAL_HOME /* 39 */:
                    zzqe.zzO(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_FURNITURE_STORE /* 40 */:
                    zzqe.zzM(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_GAS_STATION /* 41 */:
                    zzqe.zzR(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                    zzqe.zzU(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                    zzqe.zzP(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_GYM /* 44 */:
                    zzqe.zzT(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_HAIR_CARE /* 45 */:
                    zzqe.zzS(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_HARDWARE_STORE /* 46 */:
                    zzqe.zzN(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    zzqe.zzQ(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case 48:
                    zzqe.zzL(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, true);
                    break;
                case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    zzqe.zzY(this.zzc[i10], (List) zzra.zzn(t10, zzp & 1048575), zzoaVar, zzn(i10));
                    break;
                case Place.TYPE_HOSPITAL /* 50 */:
                    zzD(zzoaVar, i11, zzra.zzn(t10, zzp & 1048575), i10);
                    break;
                case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    if (zzA(t10, i11, i10)) {
                        zzl = zzs(t10, zzp & 1048575);
                        zzoaVar.zzf(i11, zzl);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (zzA(t10, i11, i10)) {
                        zzj = zzt(t10, zzp & 1048575);
                        zzoaVar.zze(i11, zzj);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAUNDRY /* 53 */:
                    if (zzA(t10, i11, i10)) {
                        zzf = zzv(t10, zzp & 1048575);
                        zzoaVar.zzc(i11, zzf);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LAWYER /* 54 */:
                    if (zzA(t10, i11, i10)) {
                        zzf2 = zzv(t10, zzp & 1048575);
                        zzoaVar.zzh(i11, zzf2);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LIBRARY /* 55 */:
                    if (zzA(t10, i11, i10)) {
                        zzd = zzu(t10, zzp & 1048575);
                        zzoaVar.zzi(i11, zzd);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LIQUOR_STORE /* 56 */:
                    if (zzA(t10, i11, i10)) {
                        zzf3 = zzv(t10, zzp & 1048575);
                        zzoaVar.zzj(i11, zzf3);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                    if (zzA(t10, i11, i10)) {
                        zzd2 = zzu(t10, zzp & 1048575);
                        zzoaVar.zzk(i11, zzd2);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LOCKSMITH /* 58 */:
                    if (zzA(t10, i11, i10)) {
                        zzh = zzw(t10, zzp & 1048575);
                        zzoaVar.zzl(i11, zzh);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_LODGING /* 59 */:
                    if (!zzA(t10, i11, i10)) {
                        break;
                    }
                    zzE(i11, zzra.zzn(t10, zzp & 1048575), zzoaVar);
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (!zzA(t10, i11, i10)) {
                        break;
                    }
                    zzoaVar.zzr(i11, zzra.zzn(t10, zzp & 1048575), zzn(i10));
                    break;
                case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                    if (!zzA(t10, i11, i10)) {
                        break;
                    }
                    zzoaVar.zzn(i11, (zzns) zzra.zzn(t10, zzp & 1048575));
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (zzA(t10, i11, i10)) {
                        zzd3 = zzu(t10, zzp & 1048575);
                        zzoaVar.zzo(i11, zzd3);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (zzA(t10, i11, i10)) {
                        zzd4 = zzu(t10, zzp & 1048575);
                        zzoaVar.zzg(i11, zzd4);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzA(t10, i11, i10)) {
                        zzd5 = zzu(t10, zzp & 1048575);
                        zzoaVar.zzb(i11, zzd5);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (zzA(t10, i11, i10)) {
                        zzf4 = zzv(t10, zzp & 1048575);
                        zzoaVar.zzd(i11, zzf4);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_MUSEUM /* 66 */:
                    if (zzA(t10, i11, i10)) {
                        zzd6 = zzu(t10, zzp & 1048575);
                        zzoaVar.zzp(i11, zzd6);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                    if (zzA(t10, i11, i10)) {
                        zzf5 = zzv(t10, zzp & 1048575);
                        zzoaVar.zzq(i11, zzf5);
                        break;
                    } else {
                        break;
                    }
                case Place.TYPE_PAINTER /* 68 */:
                    if (!zzA(t10, i11, i10)) {
                        break;
                    }
                    zzoaVar.zzs(i11, zzra.zzn(t10, zzp & 1048575), zzn(i10));
                    break;
            }
        }
        zzqp<?, ?> zzqpVar = this.zzl;
        zzqpVar.zzg(zzqpVar.zzb(t10), zzoaVar);
    }
}
