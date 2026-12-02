package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.adobe.xmp.options.PropertyOptions;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import sun.misc.Unsafe;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
final class zzdc<T> implements zzdk<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzeh.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final zzcz zze;
    private final boolean zzf;
    private final boolean zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzcn zzk;
    private final zzdx<?, ?> zzl;
    private final zzbk<?> zzm;
    private final zzde zzn;
    private final zzcu zzo;

    /* JADX WARN: Multi-variable type inference failed */
    private zzdc(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzcz zzczVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzde zzdeVar, zzcn zzcnVar, zzdx<?, ?> zzdxVar, zzbk<?> zzbkVar, zzcu zzcuVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zzg = zzczVar;
        boolean z3 = false;
        if (zzdxVar != 0 && zzdxVar.zzc((zzcz) i2)) {
            z3 = true;
        }
        this.zzf = z3;
        this.zzh = z2;
        this.zzi = iArr3;
        this.zzj = i3;
        this.zzn = i4;
        this.zzk = zzdeVar;
        this.zzl = zzcnVar;
        this.zzm = zzdxVar;
        this.zze = i2;
        this.zzo = zzbkVar;
    }

    private final boolean zzA(T t, int i, int i2) {
        return zzeh.zzc(t, (long) (zzn(i2) & 1048575)) == i;
    }

    private static <T> boolean zzB(T t, long j) {
        return ((Boolean) zzeh.zzf(t, j)).booleanValue();
    }

    private final void zzC(T t, zzbi zzbiVar) throws IOException {
        int i;
        if (!this.zzf) {
            int length = this.zzc.length;
            Unsafe unsafe = zzb;
            int i2 = 1048575;
            int i3 = 0;
            int i4 = 0;
            int i5 = 1048575;
            while (i3 < length) {
                int zzp = zzp(i3);
                int i6 = this.zzc[i3];
                int zzo = zzo(zzp);
                if (zzo <= 17) {
                    int i7 = this.zzc[i3 + 2];
                    int i8 = i7 & i2;
                    if (i8 != i5) {
                        i4 = unsafe.getInt(t, i8);
                        i5 = i8;
                    }
                    i = 1 << (i7 >>> 20);
                } else {
                    i = 0;
                }
                long j = zzp & i2;
                switch (zzo) {
                    case 0:
                        if ((i4 & i) == 0) {
                            break;
                        } else {
                            zzbiVar.zzf(i6, zzeh.zza(t, j));
                            continue;
                        }
                    case 1:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzn(i6, zzeh.zzb(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 2:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzs(i6, unsafe.getLong(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 3:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzH(i6, unsafe.getLong(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 4:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzq(i6, unsafe.getInt(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 5:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzl(i6, unsafe.getLong(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 6:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzj(i6, unsafe.getInt(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 7:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzb(i6, zzeh.zzw(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 8:
                        if ((i4 & i) != 0) {
                            zzE(i6, unsafe.getObject(t, j), zzbiVar);
                            break;
                        } else {
                            continue;
                        }
                    case 9:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzu(i6, unsafe.getObject(t, j), zzr(i3));
                            break;
                        } else {
                            continue;
                        }
                    case 10:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzd(i6, (zzba) unsafe.getObject(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 11:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzF(i6, unsafe.getInt(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 12:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzh(i6, unsafe.getInt(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 13:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzv(i6, unsafe.getInt(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 14:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzx(i6, unsafe.getLong(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 15:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzz(i6, unsafe.getInt(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 16:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzB(i6, unsafe.getLong(t, j));
                            break;
                        } else {
                            continue;
                        }
                    case 17:
                        if ((i4 & i) != 0) {
                            zzbiVar.zzp(i6, unsafe.getObject(t, j), zzr(i3));
                            break;
                        } else {
                            continue;
                        }
                    case 18:
                        zzdm.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        continue;
                    case 19:
                        zzdm.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        continue;
                    case 20:
                        zzdm.zzQ(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        continue;
                    case 21:
                        zzdm.zzY(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        continue;
                    case 22:
                        zzdm.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        continue;
                    case 23:
                        zzdm.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        continue;
                    case 24:
                        zzdm.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        continue;
                    case 25:
                        zzdm.zzH(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        continue;
                    case 26:
                        zzdm.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar);
                        break;
                    case 27:
                        zzdm.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, zzr(i3));
                        break;
                    case 28:
                        zzdm.zzI(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar);
                        break;
                    case 29:
                        zzdm.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        break;
                    case 30:
                        zzdm.zzK(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        break;
                    case 31:
                        zzdm.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        break;
                    case 32:
                        zzdm.zzT(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        break;
                    case 33:
                        zzdm.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        break;
                    case 34:
                        zzdm.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, false);
                        break;
                    case 35:
                        zzdm.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 36:
                        zzdm.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 37:
                        zzdm.zzQ(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 38:
                        zzdm.zzY(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 39:
                        zzdm.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 40:
                        zzdm.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 41:
                        zzdm.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 42:
                        zzdm.zzH(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 43:
                        zzdm.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 44:
                        zzdm.zzK(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 45:
                        zzdm.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 46:
                        zzdm.zzT(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 47:
                        zzdm.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 48:
                        zzdm.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, true);
                        break;
                    case 49:
                        zzdm.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzbiVar, zzr(i3));
                        break;
                    case 50:
                        zzD(zzbiVar, i6, unsafe.getObject(t, j), i3);
                        break;
                    case 51:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzf(i6, zzi(t, j));
                            break;
                        }
                        break;
                    case 52:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzn(i6, zzj(t, j));
                            break;
                        }
                        break;
                    case 53:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzs(i6, zzq(t, j));
                            break;
                        }
                        break;
                    case 54:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzH(i6, zzq(t, j));
                            break;
                        }
                        break;
                    case 55:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzq(i6, zzm(t, j));
                            break;
                        }
                        break;
                    case 56:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzl(i6, zzq(t, j));
                            break;
                        }
                        break;
                    case 57:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzj(i6, zzm(t, j));
                            break;
                        }
                        break;
                    case 58:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzb(i6, zzB(t, j));
                            break;
                        }
                        break;
                    case 59:
                        if (zzA(t, i6, i3)) {
                            zzE(i6, unsafe.getObject(t, j), zzbiVar);
                            break;
                        }
                        break;
                    case 60:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzu(i6, unsafe.getObject(t, j), zzr(i3));
                            break;
                        }
                        break;
                    case 61:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzd(i6, (zzba) unsafe.getObject(t, j));
                            break;
                        }
                        break;
                    case 62:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzF(i6, zzm(t, j));
                            break;
                        }
                        break;
                    case 63:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzh(i6, zzm(t, j));
                            break;
                        }
                        break;
                    case 64:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzv(i6, zzm(t, j));
                            break;
                        }
                        break;
                    case 65:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzx(i6, zzq(t, j));
                            break;
                        }
                        break;
                    case 66:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzz(i6, zzm(t, j));
                            break;
                        }
                        break;
                    case 67:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzB(i6, zzq(t, j));
                            break;
                        }
                        break;
                    case 68:
                        if (zzA(t, i6, i3)) {
                            zzbiVar.zzp(i6, unsafe.getObject(t, j), zzr(i3));
                            break;
                        }
                        break;
                }
                i3 += 3;
                i2 = 1048575;
            }
            zzdx<?, ?> zzdxVar = this.zzl;
            zzdxVar.zzg(zzdxVar.zzc(t), zzbiVar);
            return;
        }
        this.zzm.zza(t);
        throw null;
    }

    private final <K, V> void zzD(zzbi zzbiVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzE(int i, Object obj, zzbi zzbiVar) throws IOException {
        if (obj instanceof String) {
            zzbiVar.zzD(i, (String) obj);
        } else {
            zzbiVar.zzd(i, (zzba) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzdc<T> zzf(Class<T> cls, zzcw zzcwVar, zzde zzdeVar, zzcn zzcnVar, zzdx<?, ?> zzdxVar, zzbk<?> zzbkVar, zzcu zzcuVar) {
        if (zzcwVar instanceof zzdj) {
            return zzg((zzdj) zzcwVar, zzdeVar, zzcnVar, zzdxVar, zzbkVar, zzcuVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0260  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <T> zzdc<T> zzg(zzdj zzdjVar, zzde zzdeVar, zzcn zzcnVar, zzdx<?, ?> zzdxVar, zzbk<?> zzbkVar, zzcu zzcuVar) {
        int i;
        int charAt;
        int charAt2;
        int charAt3;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        char charAt4;
        int i7;
        char charAt5;
        int i8;
        char charAt6;
        int i9;
        char charAt7;
        int i10;
        char charAt8;
        int i11;
        char charAt9;
        int i12;
        char charAt10;
        int i13;
        char charAt11;
        int i14;
        int i15;
        int i16;
        int[] iArr2;
        int i17;
        int i18;
        int i19;
        int objectFieldOffset;
        Object[] objArr;
        String str;
        Class<?> cls;
        int i20;
        int i21;
        int i22;
        Field zzt;
        char charAt12;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field zzt2;
        Object obj2;
        Field zzt3;
        int i26;
        char charAt13;
        int i27;
        char charAt14;
        int i28;
        char charAt15;
        int i29;
        char charAt16;
        boolean z = zzdjVar.zzc() == 2;
        String zzd = zzdjVar.zzd();
        int length = zzd.length();
        char c = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (zzd.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int charAt17 = zzd.charAt(i);
        if (charAt17 >= 55296) {
            int i32 = charAt17 & 8191;
            int i33 = 13;
            while (true) {
                i29 = i31 + 1;
                charAt16 = zzd.charAt(i31);
                if (charAt16 < 55296) {
                    break;
                }
                i32 |= (charAt16 & 8191) << i33;
                i33 += 13;
                i31 = i29;
            }
            charAt17 = i32 | (charAt16 << i33);
            i31 = i29;
        }
        if (charAt17 == 0) {
            iArr = zza;
            i3 = 0;
            charAt = 0;
            i5 = 0;
            charAt2 = 0;
            i4 = 0;
            charAt3 = 0;
            i2 = 0;
        } else {
            int i34 = i31 + 1;
            int charAt18 = zzd.charAt(i31);
            if (charAt18 >= 55296) {
                int i35 = charAt18 & 8191;
                int i36 = 13;
                while (true) {
                    i13 = i34 + 1;
                    charAt11 = zzd.charAt(i34);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i35 |= (charAt11 & 8191) << i36;
                    i36 += 13;
                    i34 = i13;
                }
                charAt18 = i35 | (charAt11 << i36);
                i34 = i13;
            }
            int i37 = i34 + 1;
            int charAt19 = zzd.charAt(i34);
            if (charAt19 >= 55296) {
                int i38 = charAt19 & 8191;
                int i39 = 13;
                while (true) {
                    i12 = i37 + 1;
                    charAt10 = zzd.charAt(i37);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i38 |= (charAt10 & 8191) << i39;
                    i39 += 13;
                    i37 = i12;
                }
                charAt19 = i38 | (charAt10 << i39);
                i37 = i12;
            }
            int i40 = i37 + 1;
            charAt = zzd.charAt(i37);
            if (charAt >= 55296) {
                int i41 = charAt & 8191;
                int i42 = 13;
                while (true) {
                    i11 = i40 + 1;
                    charAt9 = zzd.charAt(i40);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i41 |= (charAt9 & 8191) << i42;
                    i42 += 13;
                    i40 = i11;
                }
                charAt = i41 | (charAt9 << i42);
                i40 = i11;
            }
            int i43 = i40 + 1;
            int charAt20 = zzd.charAt(i40);
            if (charAt20 >= 55296) {
                int i44 = charAt20 & 8191;
                int i45 = 13;
                while (true) {
                    i10 = i43 + 1;
                    charAt8 = zzd.charAt(i43);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i44 |= (charAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i10;
                }
                charAt20 = i44 | (charAt8 << i45);
                i43 = i10;
            }
            int i46 = i43 + 1;
            charAt2 = zzd.charAt(i43);
            if (charAt2 >= 55296) {
                int i47 = charAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i9 = i46 + 1;
                    charAt7 = zzd.charAt(i46);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i47 |= (charAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i9;
                }
                charAt2 = i47 | (charAt7 << i48);
                i46 = i9;
            }
            int i49 = i46 + 1;
            int charAt21 = zzd.charAt(i46);
            if (charAt21 >= 55296) {
                int i50 = charAt21 & 8191;
                int i51 = 13;
                while (true) {
                    i8 = i49 + 1;
                    charAt6 = zzd.charAt(i49);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i50 |= (charAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i8;
                }
                charAt21 = i50 | (charAt6 << i51);
                i49 = i8;
            }
            int i52 = i49 + 1;
            int charAt22 = zzd.charAt(i49);
            if (charAt22 >= 55296) {
                int i53 = charAt22 & 8191;
                int i54 = 13;
                while (true) {
                    i7 = i52 + 1;
                    charAt5 = zzd.charAt(i52);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i53 |= (charAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i7;
                }
                charAt22 = i53 | (charAt5 << i54);
                i52 = i7;
            }
            int i55 = i52 + 1;
            charAt3 = zzd.charAt(i52);
            if (charAt3 >= 55296) {
                int i56 = charAt3 & 8191;
                int i57 = 13;
                while (true) {
                    i6 = i55 + 1;
                    charAt4 = zzd.charAt(i55);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i56 |= (charAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i6;
                }
                charAt3 = i56 | (charAt4 << i57);
                i55 = i6;
            }
            iArr = new int[charAt3 + charAt21 + charAt22];
            i2 = charAt18 + charAt18 + charAt19;
            i3 = charAt18;
            i31 = i55;
            int i58 = charAt21;
            i4 = charAt20;
            i5 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzdjVar.zze();
        Class<?> cls2 = zzdjVar.zza().getClass();
        int[] iArr3 = new int[charAt2 * 3];
        Object[] objArr2 = new Object[charAt2 + charAt2];
        int i59 = charAt3 + i5;
        int i60 = charAt3;
        int i61 = i59;
        int i62 = 0;
        int i63 = 0;
        while (i31 < length) {
            int i64 = i31 + 1;
            int charAt23 = zzd.charAt(i31);
            if (charAt23 >= c) {
                int i65 = charAt23 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i28 = i66 + 1;
                    charAt15 = zzd.charAt(i66);
                    if (charAt15 < c) {
                        break;
                    }
                    i65 |= (charAt15 & 8191) << i67;
                    i67 += 13;
                    i66 = i28;
                }
                charAt23 = i65 | (charAt15 << i67);
                i14 = i28;
            } else {
                i14 = i64;
            }
            int i68 = i14 + 1;
            int charAt24 = zzd.charAt(i14);
            if (charAt24 >= c) {
                int i69 = charAt24 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i27 = i70 + 1;
                    charAt14 = zzd.charAt(i70);
                    i15 = length;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i69 |= (charAt14 & 8191) << i71;
                    i71 += 13;
                    i70 = i27;
                    length = i15;
                }
                charAt24 = i69 | (charAt14 << i71);
                i16 = i27;
            } else {
                i15 = length;
                i16 = i68;
            }
            int i72 = charAt24 & 255;
            int i73 = charAt3;
            if ((charAt24 & 1024) != 0) {
                iArr[i63] = i62;
                i63++;
            }
            if (i72 >= 51) {
                int i74 = i16 + 1;
                int charAt25 = zzd.charAt(i16);
                if (charAt25 >= 55296) {
                    int i75 = charAt25 & 8191;
                    int i76 = i74;
                    int i77 = 13;
                    while (true) {
                        i26 = i76 + 1;
                        charAt13 = zzd.charAt(i76);
                        i18 = i4;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i75 |= (charAt13 & 8191) << i77;
                        i77 += 13;
                        i76 = i26;
                        i4 = i18;
                    }
                    charAt25 = i75 | (charAt13 << i77);
                    i24 = i26;
                } else {
                    i18 = i4;
                    i24 = i74;
                }
                int i78 = i72 - 51;
                i20 = i24;
                if (i78 == 9 || i78 == 17) {
                    int i79 = i62 / 3;
                    i25 = i2 + 1;
                    objArr2[i79 + i79 + 1] = zze[i2];
                } else {
                    if (i78 == 12 && !z) {
                        int i80 = i62 / 3;
                        i25 = i2 + 1;
                        objArr2[i80 + i80 + 1] = zze[i2];
                    }
                    int i81 = charAt25 + charAt25;
                    obj = zze[i81];
                    if (!(obj instanceof Field)) {
                        zzt2 = (Field) obj;
                    } else {
                        zzt2 = zzt(cls2, (String) obj);
                        zze[i81] = zzt2;
                    }
                    iArr2 = iArr3;
                    i17 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzt2);
                    int i82 = i81 + 1;
                    obj2 = zze[i82];
                    if (!(obj2 instanceof Field)) {
                        zzt3 = (Field) obj2;
                    } else {
                        zzt3 = zzt(cls2, (String) obj2);
                        zze[i82] = zzt3;
                    }
                    int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzt3);
                    str = zzd;
                    cls = cls2;
                    i21 = objectFieldOffset3;
                    objArr = objArr2;
                    objectFieldOffset = objectFieldOffset2;
                    i22 = 0;
                }
                i2 = i25;
                int i812 = charAt25 + charAt25;
                obj = zze[i812];
                if (!(obj instanceof Field)) {
                }
                iArr2 = iArr3;
                i17 = charAt;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzt2);
                int i822 = i812 + 1;
                obj2 = zze[i822];
                if (!(obj2 instanceof Field)) {
                }
                int objectFieldOffset32 = (int) unsafe.objectFieldOffset(zzt3);
                str = zzd;
                cls = cls2;
                i21 = objectFieldOffset32;
                objArr = objArr2;
                objectFieldOffset = objectFieldOffset22;
                i22 = 0;
            } else {
                iArr2 = iArr3;
                i17 = charAt;
                i18 = i4;
                int i83 = i2 + 1;
                Field zzt4 = zzt(cls2, (String) zze[i2]);
                if (i72 == 9 || i72 == 17) {
                    int i84 = i62 / 3;
                    objArr2[i84 + i84 + 1] = zzt4.getType();
                } else {
                    if (i72 == 27 || i72 == 49) {
                        int i85 = i62 / 3;
                        i23 = i83 + 1;
                        objArr2[i85 + i85 + 1] = zze[i83];
                    } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                        if (!z) {
                            int i86 = i62 / 3;
                            i23 = i83 + 1;
                            objArr2[i86 + i86 + 1] = zze[i83];
                        }
                    } else if (i72 == 50) {
                        int i87 = i60 + 1;
                        iArr[i60] = i62;
                        int i88 = i62 / 3;
                        int i89 = i88 + i88;
                        int i90 = i83 + 1;
                        objArr2[i89] = zze[i83];
                        if ((charAt24 & 2048) != 0) {
                            i83 = i90 + 1;
                            objArr2[i89 + 1] = zze[i90];
                            i60 = i87;
                        } else {
                            i60 = i87;
                            i19 = i90;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzt4);
                            objArr = objArr2;
                            if ((charAt24 & 4096) == 4096 || i72 > 17) {
                                str = zzd;
                                cls = cls2;
                                i20 = i16;
                                i21 = 1048575;
                                i22 = 0;
                            } else {
                                int i91 = i16 + 1;
                                int charAt26 = zzd.charAt(i16);
                                if (charAt26 >= 55296) {
                                    int i92 = charAt26 & 8191;
                                    int i93 = 13;
                                    while (true) {
                                        i20 = i91 + 1;
                                        charAt12 = zzd.charAt(i91);
                                        if (charAt12 < 55296) {
                                            break;
                                        }
                                        i92 |= (charAt12 & 8191) << i93;
                                        i93 += 13;
                                        i91 = i20;
                                    }
                                    charAt26 = i92 | (charAt12 << i93);
                                } else {
                                    i20 = i91;
                                }
                                int i94 = i3 + i3 + (charAt26 / 32);
                                Object obj3 = zze[i94];
                                str = zzd;
                                if (obj3 instanceof Field) {
                                    zzt = (Field) obj3;
                                } else {
                                    zzt = zzt(cls2, (String) obj3);
                                    zze[i94] = zzt;
                                }
                                cls = cls2;
                                i21 = (int) unsafe.objectFieldOffset(zzt);
                                i22 = charAt26 % 32;
                            }
                            if (i72 >= 18 && i72 <= 49) {
                                iArr[i61] = objectFieldOffset;
                                i61++;
                            }
                            i2 = i19;
                        }
                    }
                    i19 = i23;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzt4);
                    objArr = objArr2;
                    if ((charAt24 & 4096) == 4096) {
                    }
                    str = zzd;
                    cls = cls2;
                    i20 = i16;
                    i21 = 1048575;
                    i22 = 0;
                    if (i72 >= 18) {
                        iArr[i61] = objectFieldOffset;
                        i61++;
                    }
                    i2 = i19;
                }
                i19 = i83;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzt4);
                objArr = objArr2;
                if ((charAt24 & 4096) == 4096) {
                }
                str = zzd;
                cls = cls2;
                i20 = i16;
                i21 = 1048575;
                i22 = 0;
                if (i72 >= 18) {
                }
                i2 = i19;
            }
            int i95 = i62 + 1;
            iArr2[i62] = charAt23;
            int i96 = i95 + 1;
            iArr2[i95] = ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 512) != 0 ? PropertyOptions.DELETE_EXISTING : 0) | (i72 << 20) | objectFieldOffset;
            i62 = i96 + 1;
            iArr2[i96] = (i22 << 20) | i21;
            cls2 = cls;
            charAt = i17;
            charAt3 = i73;
            i31 = i20;
            length = i15;
            objArr2 = objArr;
            zzd = str;
            iArr3 = iArr2;
            i4 = i18;
            c = 55296;
        }
        return new zzdc<>(iArr3, objArr2, charAt, i4, zzdjVar.zza(), z, false, iArr, charAt3, i59, zzdeVar, zzcnVar, zzdxVar, zzbkVar, zzcuVar, null);
    }

    private static <T> double zzi(T t, long j) {
        return ((Double) zzeh.zzf(t, j)).doubleValue();
    }

    private static <T> float zzj(T t, long j) {
        return ((Float) zzeh.zzf(t, j)).floatValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003c. Please report as an issue. */
    private final int zzk(T t) {
        int i;
        int zzA;
        int zzA2;
        int zzA3;
        int zzB;
        int zzA4;
        int zzv;
        int zzA5;
        int zzA6;
        int zzd;
        int zzA7;
        int zzo;
        int zzz;
        int zzA8;
        int i2;
        Unsafe unsafe = zzb;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int zzp = zzp(i6);
            int i7 = this.zzc[i6];
            int zzo2 = zzo(zzp);
            if (zzo2 <= 17) {
                int i8 = this.zzc[i6 + 2];
                int i9 = i8 & 1048575;
                i = 1 << (i8 >>> 20);
                if (i9 != i5) {
                    i4 = unsafe.getInt(t, i9);
                    i5 = i9;
                }
            } else {
                i = 0;
            }
            long j = zzp & 1048575;
            switch (zzo2) {
                case 0:
                    if ((i4 & i) != 0) {
                        zzA = zzbh.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i4 & i) != 0) {
                        zzA2 = zzbh.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i4 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        zzA3 = zzbh.zzA(i7 << 3);
                        zzB = zzbh.zzB(j2);
                        zzo = zzA3 + zzB;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        zzA3 = zzbh.zzA(i7 << 3);
                        zzB = zzbh.zzB(j3);
                        zzo = zzA3 + zzB;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i4 & i) != 0) {
                        int i10 = unsafe.getInt(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzv(i10);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i4 & i) != 0) {
                        zzA = zzbh.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i4 & i) != 0) {
                        zzA2 = zzbh.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i4 & i) != 0) {
                        zzA5 = zzbh.zzA(i7 << 3);
                        zzo = zzA5 + 1;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i4 & i) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zzba) {
                            zzA6 = zzbh.zzA(i7 << 3);
                            zzd = ((zzba) object).zzd();
                            zzA7 = zzbh.zzA(zzd);
                            i2 = zzA6 + zzA7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzA4 = zzbh.zzA(i7 << 3);
                            zzv = zzbh.zzy((String) object);
                            i2 = zzA4 + zzv;
                            i3 += i2;
                        }
                    }
                case 9:
                    if ((i4 & i) != 0) {
                        zzo = zzdm.zzo(i7, unsafe.getObject(t, j), zzr(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i4 & i) != 0) {
                        zzba zzbaVar = (zzba) unsafe.getObject(t, j);
                        zzA6 = zzbh.zzA(i7 << 3);
                        zzd = zzbaVar.zzd();
                        zzA7 = zzbh.zzA(zzd);
                        i2 = zzA6 + zzA7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzA(i11);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzv(i12);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i4 & i) != 0) {
                        zzA2 = zzbh.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i4 & i) != 0) {
                        zzA = zzbh.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzA((i13 >> 31) ^ (i13 + i13));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i4 & i) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzB((j4 >> 63) ^ (j4 + j4));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i4 & i) != 0) {
                        zzo = zzbh.zzu(i7, (zzcz) unsafe.getObject(t, j), zzr(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzdm.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 19:
                    zzo = zzdm.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 20:
                    zzo = zzdm.zzm(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 21:
                    zzo = zzdm.zzx(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 22:
                    zzo = zzdm.zzk(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 23:
                    zzo = zzdm.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 24:
                    zzo = zzdm.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 25:
                    zzo = zzdm.zza(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 26:
                    zzo = zzdm.zzu(i7, (List) unsafe.getObject(t, j));
                    i3 += zzo;
                    break;
                case 27:
                    zzo = zzdm.zzp(i7, (List) unsafe.getObject(t, j), zzr(i6));
                    i3 += zzo;
                    break;
                case 28:
                    zzo = zzdm.zzc(i7, (List) unsafe.getObject(t, j));
                    i3 += zzo;
                    break;
                case 29:
                    zzo = zzdm.zzv(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 30:
                    zzo = zzdm.zzd(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 31:
                    zzo = zzdm.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 32:
                    zzo = zzdm.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 33:
                    zzo = zzdm.zzq(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 34:
                    zzo = zzdm.zzs(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 35:
                    zzv = zzdm.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzv = zzdm.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzv = zzdm.zzn((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzv = zzdm.zzy((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzv = zzdm.zzl((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzv = zzdm.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzv = zzdm.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzv = zzdm.zzb((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzv = zzdm.zzw((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzv = zzdm.zze((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzv = zzdm.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzv = zzdm.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzv = zzdm.zzr((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzv = zzdm.zzt((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i7);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzdm.zzj(i7, (List) unsafe.getObject(t, j), zzr(i6));
                    i3 += zzo;
                    break;
                case 50:
                    zzcu.zza(i7, unsafe.getObject(t, j), zzs(i6));
                    break;
                case 51:
                    if (zzA(t, i7, i6)) {
                        zzA = zzbh.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzA(t, i7, i6)) {
                        zzA2 = zzbh.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzA(t, i7, i6)) {
                        long zzq = zzq(t, j);
                        zzA3 = zzbh.zzA(i7 << 3);
                        zzB = zzbh.zzB(zzq);
                        zzo = zzA3 + zzB;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzA(t, i7, i6)) {
                        long zzq2 = zzq(t, j);
                        zzA3 = zzbh.zzA(i7 << 3);
                        zzB = zzbh.zzB(zzq2);
                        zzo = zzA3 + zzB;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzA(t, i7, i6)) {
                        int zzm = zzm(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzv(zzm);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzA(t, i7, i6)) {
                        zzA = zzbh.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzA(t, i7, i6)) {
                        zzA2 = zzbh.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzA(t, i7, i6)) {
                        zzA5 = zzbh.zzA(i7 << 3);
                        zzo = zzA5 + 1;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzA(t, i7, i6)) {
                        break;
                    } else {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzba) {
                            zzA6 = zzbh.zzA(i7 << 3);
                            zzd = ((zzba) object2).zzd();
                            zzA7 = zzbh.zzA(zzd);
                            i2 = zzA6 + zzA7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzA4 = zzbh.zzA(i7 << 3);
                            zzv = zzbh.zzy((String) object2);
                            i2 = zzA4 + zzv;
                            i3 += i2;
                        }
                    }
                case 60:
                    if (zzA(t, i7, i6)) {
                        zzo = zzdm.zzo(i7, unsafe.getObject(t, j), zzr(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzA(t, i7, i6)) {
                        zzba zzbaVar2 = (zzba) unsafe.getObject(t, j);
                        zzA6 = zzbh.zzA(i7 << 3);
                        zzd = zzbaVar2.zzd();
                        zzA7 = zzbh.zzA(zzd);
                        i2 = zzA6 + zzA7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzA(t, i7, i6)) {
                        int zzm2 = zzm(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzA(zzm2);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzA(t, i7, i6)) {
                        int zzm3 = zzm(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzv(zzm3);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzA(t, i7, i6)) {
                        zzA2 = zzbh.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzA(t, i7, i6)) {
                        zzA = zzbh.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzA(t, i7, i6)) {
                        int zzm4 = zzm(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzA((zzm4 >> 31) ^ (zzm4 + zzm4));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzA(t, i7, i6)) {
                        long zzq3 = zzq(t, j);
                        zzA4 = zzbh.zzA(i7 << 3);
                        zzv = zzbh.zzB((zzq3 >> 63) ^ (zzq3 + zzq3));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzA(t, i7, i6)) {
                        zzo = zzbh.zzu(i7, (zzcz) unsafe.getObject(t, j), zzr(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzdx<?, ?> zzdxVar = this.zzl;
        int zza2 = i3 + zzdxVar.zza(zzdxVar.zzc(t));
        if (!this.zzf) {
            return zza2;
        }
        this.zzm.zza(t);
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0033. Please report as an issue. */
    private final int zzl(T t) {
        int zzA;
        int zzA2;
        int zzA3;
        int zzB;
        int zzA4;
        int zzv;
        int zzA5;
        int zzA6;
        int zzd;
        int zzA7;
        int zzo;
        int zzz;
        int zzA8;
        int i;
        Unsafe unsafe = zzb;
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int zzp = zzp(i3);
            int zzo2 = zzo(zzp);
            int i4 = this.zzc[i3];
            long j = zzp & 1048575;
            if (zzo2 >= zzbp.DOUBLE_LIST_PACKED.zza() && zzo2 <= zzbp.SINT64_LIST_PACKED.zza()) {
                int i5 = this.zzc[i3 + 2];
            }
            switch (zzo2) {
                case 0:
                    if (zzz(t, i3)) {
                        zzA = zzbh.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzz(t, i3)) {
                        zzA2 = zzbh.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzz(t, i3)) {
                        long zzd2 = zzeh.zzd(t, j);
                        zzA3 = zzbh.zzA(i4 << 3);
                        zzB = zzbh.zzB(zzd2);
                        i2 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzz(t, i3)) {
                        long zzd3 = zzeh.zzd(t, j);
                        zzA3 = zzbh.zzA(i4 << 3);
                        zzB = zzbh.zzB(zzd3);
                        i2 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzz(t, i3)) {
                        int zzc = zzeh.zzc(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzv(zzc);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzz(t, i3)) {
                        zzA = zzbh.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzz(t, i3)) {
                        zzA2 = zzbh.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzz(t, i3)) {
                        zzA5 = zzbh.zzA(i4 << 3);
                        zzo = zzA5 + 1;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzz(t, i3)) {
                        break;
                    } else {
                        Object zzf = zzeh.zzf(t, j);
                        if (zzf instanceof zzba) {
                            zzA6 = zzbh.zzA(i4 << 3);
                            zzd = ((zzba) zzf).zzd();
                            zzA7 = zzbh.zzA(zzd);
                            i = zzA6 + zzA7 + zzd;
                            i2 += i;
                            break;
                        } else {
                            zzA4 = zzbh.zzA(i4 << 3);
                            zzv = zzbh.zzy((String) zzf);
                            i = zzA4 + zzv;
                            i2 += i;
                        }
                    }
                case 9:
                    if (zzz(t, i3)) {
                        zzo = zzdm.zzo(i4, zzeh.zzf(t, j), zzr(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzz(t, i3)) {
                        zzba zzbaVar = (zzba) zzeh.zzf(t, j);
                        zzA6 = zzbh.zzA(i4 << 3);
                        zzd = zzbaVar.zzd();
                        zzA7 = zzbh.zzA(zzd);
                        i = zzA6 + zzA7 + zzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzz(t, i3)) {
                        int zzc2 = zzeh.zzc(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzA(zzc2);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzz(t, i3)) {
                        int zzc3 = zzeh.zzc(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzv(zzc3);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzz(t, i3)) {
                        zzA2 = zzbh.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzz(t, i3)) {
                        zzA = zzbh.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzz(t, i3)) {
                        int zzc4 = zzeh.zzc(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzA((zzc4 >> 31) ^ (zzc4 + zzc4));
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzz(t, i3)) {
                        long zzd4 = zzeh.zzd(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzB((zzd4 >> 63) ^ (zzd4 + zzd4));
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzz(t, i3)) {
                        zzo = zzbh.zzu(i4, (zzcz) zzeh.zzf(t, j), zzr(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzdm.zzh(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 19:
                    zzo = zzdm.zzf(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 20:
                    zzo = zzdm.zzm(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 21:
                    zzo = zzdm.zzx(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 22:
                    zzo = zzdm.zzk(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 23:
                    zzo = zzdm.zzh(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 24:
                    zzo = zzdm.zzf(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 25:
                    zzo = zzdm.zza(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 26:
                    zzo = zzdm.zzu(i4, (List) zzeh.zzf(t, j));
                    i2 += zzo;
                    break;
                case 27:
                    zzo = zzdm.zzp(i4, (List) zzeh.zzf(t, j), zzr(i3));
                    i2 += zzo;
                    break;
                case 28:
                    zzo = zzdm.zzc(i4, (List) zzeh.zzf(t, j));
                    i2 += zzo;
                    break;
                case 29:
                    zzo = zzdm.zzv(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 30:
                    zzo = zzdm.zzd(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 31:
                    zzo = zzdm.zzf(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 32:
                    zzo = zzdm.zzh(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 33:
                    zzo = zzdm.zzq(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 34:
                    zzo = zzdm.zzs(i4, (List) zzeh.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 35:
                    zzv = zzdm.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzv = zzdm.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzv = zzdm.zzn((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzv = zzdm.zzy((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzv = zzdm.zzl((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzv = zzdm.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzv = zzdm.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzv = zzdm.zzb((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzv = zzdm.zzw((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzv = zzdm.zze((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzv = zzdm.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzv = zzdm.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzv = zzdm.zzr((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzv = zzdm.zzt((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzbh.zzz(i4);
                        zzA8 = zzbh.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzdm.zzj(i4, (List) zzeh.zzf(t, j), zzr(i3));
                    i2 += zzo;
                    break;
                case 50:
                    zzcu.zza(i4, zzeh.zzf(t, j), zzs(i3));
                    break;
                case 51:
                    if (zzA(t, i4, i3)) {
                        zzA = zzbh.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzA(t, i4, i3)) {
                        zzA2 = zzbh.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzA(t, i4, i3)) {
                        long zzq = zzq(t, j);
                        zzA3 = zzbh.zzA(i4 << 3);
                        zzB = zzbh.zzB(zzq);
                        i2 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzA(t, i4, i3)) {
                        long zzq2 = zzq(t, j);
                        zzA3 = zzbh.zzA(i4 << 3);
                        zzB = zzbh.zzB(zzq2);
                        i2 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzA(t, i4, i3)) {
                        int zzm = zzm(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzv(zzm);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzA(t, i4, i3)) {
                        zzA = zzbh.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzA(t, i4, i3)) {
                        zzA2 = zzbh.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzA(t, i4, i3)) {
                        zzA5 = zzbh.zzA(i4 << 3);
                        zzo = zzA5 + 1;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzA(t, i4, i3)) {
                        break;
                    } else {
                        Object zzf2 = zzeh.zzf(t, j);
                        if (zzf2 instanceof zzba) {
                            zzA6 = zzbh.zzA(i4 << 3);
                            zzd = ((zzba) zzf2).zzd();
                            zzA7 = zzbh.zzA(zzd);
                            i = zzA6 + zzA7 + zzd;
                            i2 += i;
                            break;
                        } else {
                            zzA4 = zzbh.zzA(i4 << 3);
                            zzv = zzbh.zzy((String) zzf2);
                            i = zzA4 + zzv;
                            i2 += i;
                        }
                    }
                case 60:
                    if (zzA(t, i4, i3)) {
                        zzo = zzdm.zzo(i4, zzeh.zzf(t, j), zzr(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzA(t, i4, i3)) {
                        zzba zzbaVar2 = (zzba) zzeh.zzf(t, j);
                        zzA6 = zzbh.zzA(i4 << 3);
                        zzd = zzbaVar2.zzd();
                        zzA7 = zzbh.zzA(zzd);
                        i = zzA6 + zzA7 + zzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzA(t, i4, i3)) {
                        int zzm2 = zzm(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzA(zzm2);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzA(t, i4, i3)) {
                        int zzm3 = zzm(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzv(zzm3);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzA(t, i4, i3)) {
                        zzA2 = zzbh.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzA(t, i4, i3)) {
                        zzA = zzbh.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzA(t, i4, i3)) {
                        int zzm4 = zzm(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzA((zzm4 >> 31) ^ (zzm4 + zzm4));
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzA(t, i4, i3)) {
                        long zzq3 = zzq(t, j);
                        zzA4 = zzbh.zzA(i4 << 3);
                        zzv = zzbh.zzB((zzq3 >> 63) ^ (zzq3 + zzq3));
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzA(t, i4, i3)) {
                        zzo = zzbh.zzu(i4, (zzcz) zzeh.zzf(t, j), zzr(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzdx<?, ?> zzdxVar = this.zzl;
        return i2 + zzdxVar.zza(zzdxVar.zzc(t));
    }

    private static <T> int zzm(T t, long j) {
        return ((Integer) zzeh.zzf(t, j)).intValue();
    }

    private final int zzn(int i) {
        return this.zzc[i + 2];
    }

    private static int zzo(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzp(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzq(T t, long j) {
        return ((Long) zzeh.zzf(t, j)).longValue();
    }

    private final zzdk zzr(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzdk zzdkVar = (zzdk) this.zzd[i3];
        if (zzdkVar != null) {
            return zzdkVar;
        }
        zzdk<T> zzb2 = zzdh.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzs(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzt(Class<?> cls, String str) {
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
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(arrays).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(arrays);
            throw new RuntimeException(sb.toString());
        }
    }

    private final void zzu(T t, T t2, int i) {
        long zzp = zzp(i) & 1048575;
        if (zzz(t2, i)) {
            Object zzf = zzeh.zzf(t, zzp);
            Object zzf2 = zzeh.zzf(t2, zzp);
            if (zzf != null && zzf2 != null) {
                zzeh.zzs(t, zzp, zzcc.zzg(zzf, zzf2));
                zzw(t, i);
            } else if (zzf2 != null) {
                zzeh.zzs(t, zzp, zzf2);
                zzw(t, i);
            }
        }
    }

    private final void zzv(T t, T t2, int i) {
        int zzp = zzp(i);
        int i2 = this.zzc[i];
        long j = zzp & 1048575;
        if (zzA(t2, i2, i)) {
            Object zzf = zzA(t, i2, i) ? zzeh.zzf(t, j) : null;
            Object zzf2 = zzeh.zzf(t2, j);
            if (zzf != null && zzf2 != null) {
                zzeh.zzs(t, j, zzcc.zzg(zzf, zzf2));
                zzx(t, i2, i);
            } else if (zzf2 != null) {
                zzeh.zzs(t, j, zzf2);
                zzx(t, i2, i);
            }
        }
    }

    private final void zzw(T t, int i) {
        int zzn = zzn(i);
        long j = 1048575 & zzn;
        if (j == 1048575) {
            return;
        }
        zzeh.zzq(t, j, (1 << (zzn >>> 20)) | zzeh.zzc(t, j));
    }

    private final void zzx(T t, int i, int i2) {
        zzeh.zzq(t, zzn(i2) & 1048575, i);
    }

    private final boolean zzy(T t, T t2, int i) {
        return zzz(t, i) == zzz(t2, i);
    }

    private final boolean zzz(T t, int i) {
        int zzn = zzn(i);
        long j = zzn & 1048575;
        if (j != 1048575) {
            return (zzeh.zzc(t, j) & (1 << (zzn >>> 20))) != 0;
        }
        int zzp = zzp(i);
        long j2 = zzp & 1048575;
        switch (zzo(zzp)) {
            case 0:
                return zzeh.zza(t, j2) != 0.0d;
            case 1:
                return zzeh.zzb(t, j2) != 0.0f;
            case 2:
                return zzeh.zzd(t, j2) != 0;
            case 3:
                return zzeh.zzd(t, j2) != 0;
            case 4:
                return zzeh.zzc(t, j2) != 0;
            case 5:
                return zzeh.zzd(t, j2) != 0;
            case 6:
                return zzeh.zzc(t, j2) != 0;
            case 7:
                return zzeh.zzw(t, j2);
            case 8:
                Object zzf = zzeh.zzf(t, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzba) {
                    return !zzba.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzeh.zzf(t, j2) != null;
            case 10:
                return !zzba.zzb.equals(zzeh.zzf(t, j2));
            case 11:
                return zzeh.zzc(t, j2) != 0;
            case 12:
                return zzeh.zzc(t, j2) != 0;
            case 13:
                return zzeh.zzc(t, j2) != 0;
            case 14:
                return zzeh.zzd(t, j2) != 0;
            case 15:
                return zzeh.zzc(t, j2) != 0;
            case 16:
                return zzeh.zzd(t, j2) != 0;
            case 17:
                return zzeh.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final int zza(T t) {
        return this.zzg ? zzl(t) : zzk(t);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001a. Please report as an issue. */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final int zzb(T t) {
        int i;
        int zzc;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int zzp = zzp(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & zzp;
            int i5 = 37;
            switch (zzo(zzp)) {
                case 0:
                    i = i2 * 53;
                    zzc = zzcc.zzc(Double.doubleToLongBits(zzeh.zza(t, j)));
                    i2 = i + zzc;
                    break;
                case 1:
                    i = i2 * 53;
                    zzc = Float.floatToIntBits(zzeh.zzb(t, j));
                    i2 = i + zzc;
                    break;
                case 2:
                    i = i2 * 53;
                    zzc = zzcc.zzc(zzeh.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 3:
                    i = i2 * 53;
                    zzc = zzcc.zzc(zzeh.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 4:
                    i = i2 * 53;
                    zzc = zzeh.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 5:
                    i = i2 * 53;
                    zzc = zzcc.zzc(zzeh.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 6:
                    i = i2 * 53;
                    zzc = zzeh.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 7:
                    i = i2 * 53;
                    zzc = zzcc.zza(zzeh.zzw(t, j));
                    i2 = i + zzc;
                    break;
                case 8:
                    i = i2 * 53;
                    zzc = ((String) zzeh.zzf(t, j)).hashCode();
                    i2 = i + zzc;
                    break;
                case 9:
                    Object zzf = zzeh.zzf(t, j);
                    if (zzf != null) {
                        i5 = zzf.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    zzc = zzeh.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 11:
                    i = i2 * 53;
                    zzc = zzeh.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 12:
                    i = i2 * 53;
                    zzc = zzeh.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 13:
                    i = i2 * 53;
                    zzc = zzeh.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 14:
                    i = i2 * 53;
                    zzc = zzcc.zzc(zzeh.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 15:
                    i = i2 * 53;
                    zzc = zzeh.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 16:
                    i = i2 * 53;
                    zzc = zzcc.zzc(zzeh.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 17:
                    Object zzf2 = zzeh.zzf(t, j);
                    if (zzf2 != null) {
                        i5 = zzf2.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    zzc = zzeh.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 50:
                    i = i2 * 53;
                    zzc = zzeh.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 51:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzcc.zzc(Double.doubleToLongBits(zzi(t, j)));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = Float.floatToIntBits(zzj(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzcc.zzc(zzq(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzcc.zzc(zzq(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzm(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzcc.zzc(zzq(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzm(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzcc.zza(zzB(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = ((String) zzeh.zzf(t, j)).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzeh.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzeh.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzm(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzm(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzm(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzcc.zzc(zzq(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzm(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzcc.zzc(zzq(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzA(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzeh.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.zzl.zzc(t).hashCode();
        if (!this.zzf) {
            return hashCode;
        }
        this.zzm.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final void zzc(T t) {
        int i;
        int i2 = this.zzi;
        while (true) {
            i = this.zzj;
            if (i2 >= i) {
                break;
            }
            long zzp = zzp(this.zzh[i2]) & 1048575;
            Object zzf = zzeh.zzf(t, zzp);
            if (zzf != null) {
                ((zzct) zzf).zzb();
                zzeh.zzs(t, zzp, zzf);
            }
            i2++;
        }
        int length = this.zzh.length;
        while (i < length) {
            this.zzk.zza(t, this.zzh[i]);
            i++;
        }
        this.zzl.zze(t);
        if (this.zzf) {
            this.zzm.zzb(t);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zze(T t, T t2) {
        int i;
        boolean zzF;
        int length = this.zzc.length;
        while (i < length) {
            int zzp = zzp(i);
            long j = zzp & 1048575;
            switch (zzo(zzp)) {
                case 0:
                    i = (zzy(t, t2, i) && Double.doubleToLongBits(zzeh.zza(t, j)) == Double.doubleToLongBits(zzeh.zza(t2, j))) ? i + 3 : 0;
                    return false;
                case 1:
                    if (zzy(t, t2, i) && Float.floatToIntBits(zzeh.zzb(t, j)) == Float.floatToIntBits(zzeh.zzb(t2, j))) {
                    }
                    return false;
                case 2:
                    if (zzy(t, t2, i) && zzeh.zzd(t, j) == zzeh.zzd(t2, j)) {
                    }
                    return false;
                case 3:
                    if (zzy(t, t2, i) && zzeh.zzd(t, j) == zzeh.zzd(t2, j)) {
                    }
                    return false;
                case 4:
                    if (zzy(t, t2, i) && zzeh.zzc(t, j) == zzeh.zzc(t2, j)) {
                    }
                    return false;
                case 5:
                    if (zzy(t, t2, i) && zzeh.zzd(t, j) == zzeh.zzd(t2, j)) {
                    }
                    return false;
                case 6:
                    if (zzy(t, t2, i) && zzeh.zzc(t, j) == zzeh.zzc(t2, j)) {
                    }
                    return false;
                case 7:
                    if (zzy(t, t2, i) && zzeh.zzw(t, j) == zzeh.zzw(t2, j)) {
                    }
                    return false;
                case 8:
                    if (zzy(t, t2, i) && zzdm.zzF(zzeh.zzf(t, j), zzeh.zzf(t2, j))) {
                    }
                    return false;
                case 9:
                    if (zzy(t, t2, i) && zzdm.zzF(zzeh.zzf(t, j), zzeh.zzf(t2, j))) {
                    }
                    return false;
                case 10:
                    if (zzy(t, t2, i) && zzdm.zzF(zzeh.zzf(t, j), zzeh.zzf(t2, j))) {
                    }
                    return false;
                case 11:
                    if (zzy(t, t2, i) && zzeh.zzc(t, j) == zzeh.zzc(t2, j)) {
                    }
                    return false;
                case 12:
                    if (zzy(t, t2, i) && zzeh.zzc(t, j) == zzeh.zzc(t2, j)) {
                    }
                    return false;
                case 13:
                    if (zzy(t, t2, i) && zzeh.zzc(t, j) == zzeh.zzc(t2, j)) {
                    }
                    return false;
                case 14:
                    if (zzy(t, t2, i) && zzeh.zzd(t, j) == zzeh.zzd(t2, j)) {
                    }
                    return false;
                case 15:
                    if (zzy(t, t2, i) && zzeh.zzc(t, j) == zzeh.zzc(t2, j)) {
                    }
                    return false;
                case 16:
                    if (zzy(t, t2, i) && zzeh.zzd(t, j) == zzeh.zzd(t2, j)) {
                    }
                    return false;
                case 17:
                    if (zzy(t, t2, i) && zzdm.zzF(zzeh.zzf(t, j), zzeh.zzf(t2, j))) {
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzF = zzdm.zzF(zzeh.zzf(t, j), zzeh.zzf(t2, j));
                    if (zzF) {
                        return false;
                    }
                case 50:
                    zzF = zzdm.zzF(zzeh.zzf(t, j), zzeh.zzf(t2, j));
                    if (zzF) {
                    }
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzn = zzn(i) & 1048575;
                    if (zzeh.zzc(t, zzn) == zzeh.zzc(t2, zzn) && zzdm.zzF(zzeh.zzf(t, j), zzeh.zzf(t2, j))) {
                    }
                    return false;
                default:
            }
        }
        if (!this.zzl.zzc(t).equals(this.zzl.zzc(t2))) {
            return false;
        }
        if (!this.zzf) {
            return true;
        }
        this.zzm.zza(t);
        this.zzm.zza(t2);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final void zzh(T t, zzbi zzbiVar) throws IOException {
        if (!this.zzg) {
            zzC(t, zzbiVar);
            return;
        }
        if (!this.zzf) {
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int zzp = zzp(i);
                int i2 = this.zzc[i];
                switch (zzo(zzp)) {
                    case 0:
                        if (zzz(t, i)) {
                            zzbiVar.zzf(i2, zzeh.zza(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzz(t, i)) {
                            zzbiVar.zzn(i2, zzeh.zzb(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzz(t, i)) {
                            zzbiVar.zzs(i2, zzeh.zzd(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzz(t, i)) {
                            zzbiVar.zzH(i2, zzeh.zzd(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzz(t, i)) {
                            zzbiVar.zzq(i2, zzeh.zzc(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzz(t, i)) {
                            zzbiVar.zzl(i2, zzeh.zzd(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzz(t, i)) {
                            zzbiVar.zzj(i2, zzeh.zzc(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzz(t, i)) {
                            zzbiVar.zzb(i2, zzeh.zzw(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzz(t, i)) {
                            zzE(i2, zzeh.zzf(t, zzp & 1048575), zzbiVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (zzz(t, i)) {
                            zzbiVar.zzu(i2, zzeh.zzf(t, zzp & 1048575), zzr(i));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (zzz(t, i)) {
                            zzbiVar.zzd(i2, (zzba) zzeh.zzf(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzz(t, i)) {
                            zzbiVar.zzF(i2, zzeh.zzc(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzz(t, i)) {
                            zzbiVar.zzh(i2, zzeh.zzc(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzz(t, i)) {
                            zzbiVar.zzv(i2, zzeh.zzc(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzz(t, i)) {
                            zzbiVar.zzx(i2, zzeh.zzd(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzz(t, i)) {
                            zzbiVar.zzz(i2, zzeh.zzc(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzz(t, i)) {
                            zzbiVar.zzB(i2, zzeh.zzd(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (zzz(t, i)) {
                            zzbiVar.zzp(i2, zzeh.zzf(t, zzp & 1048575), zzr(i));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        zzdm.zzJ(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 19:
                        zzdm.zzN(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 20:
                        zzdm.zzQ(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 21:
                        zzdm.zzY(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 22:
                        zzdm.zzP(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 23:
                        zzdm.zzM(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 24:
                        zzdm.zzL(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 25:
                        zzdm.zzH(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 26:
                        zzdm.zzW(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar);
                        break;
                    case 27:
                        zzdm.zzR(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, zzr(i));
                        break;
                    case 28:
                        zzdm.zzI(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar);
                        break;
                    case 29:
                        zzdm.zzX(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 30:
                        zzdm.zzK(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 31:
                        zzdm.zzS(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 32:
                        zzdm.zzT(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 33:
                        zzdm.zzU(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 34:
                        zzdm.zzV(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, false);
                        break;
                    case 35:
                        zzdm.zzJ(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 36:
                        zzdm.zzN(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 37:
                        zzdm.zzQ(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 38:
                        zzdm.zzY(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 39:
                        zzdm.zzP(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 40:
                        zzdm.zzM(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 41:
                        zzdm.zzL(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 42:
                        zzdm.zzH(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 43:
                        zzdm.zzX(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 44:
                        zzdm.zzK(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 45:
                        zzdm.zzS(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 46:
                        zzdm.zzT(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 47:
                        zzdm.zzU(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 48:
                        zzdm.zzV(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, true);
                        break;
                    case 49:
                        zzdm.zzO(this.zzc[i], (List) zzeh.zzf(t, zzp & 1048575), zzbiVar, zzr(i));
                        break;
                    case 50:
                        zzD(zzbiVar, i2, zzeh.zzf(t, zzp & 1048575), i);
                        break;
                    case 51:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzf(i2, zzi(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzn(i2, zzj(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzs(i2, zzq(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzH(i2, zzq(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzq(i2, zzm(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzl(i2, zzq(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzj(i2, zzm(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzb(i2, zzB(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (zzA(t, i2, i)) {
                            zzE(i2, zzeh.zzf(t, zzp & 1048575), zzbiVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzu(i2, zzeh.zzf(t, zzp & 1048575), zzr(i));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzd(i2, (zzba) zzeh.zzf(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzF(i2, zzm(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzh(i2, zzm(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzv(i2, zzm(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzx(i2, zzq(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzz(i2, zzm(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzB(i2, zzq(t, zzp & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (zzA(t, i2, i)) {
                            zzbiVar.zzp(i2, zzeh.zzf(t, zzp & 1048575), zzr(i));
                            break;
                        } else {
                            break;
                        }
                }
            }
            zzdx<?, ?> zzdxVar = this.zzl;
            zzdxVar.zzg(zzdxVar.zzc(t), zzbiVar);
            return;
        }
        this.zzm.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdk
    public final void zzd(T t, T t2) {
        Objects.requireNonNull(t2);
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzp = zzp(i);
            long j = 1048575 & zzp;
            int i2 = this.zzc[i];
            switch (zzo(zzp)) {
                case 0:
                    if (zzz(t2, i)) {
                        zzeh.zzo(t, j, zzeh.zza(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzz(t2, i)) {
                        zzeh.zzp(t, j, zzeh.zzb(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzz(t2, i)) {
                        zzeh.zzr(t, j, zzeh.zzd(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzz(t2, i)) {
                        zzeh.zzr(t, j, zzeh.zzd(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzz(t2, i)) {
                        zzeh.zzq(t, j, zzeh.zzc(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzz(t2, i)) {
                        zzeh.zzr(t, j, zzeh.zzd(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzz(t2, i)) {
                        zzeh.zzq(t, j, zzeh.zzc(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzz(t2, i)) {
                        zzeh.zzm(t, j, zzeh.zzw(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzz(t2, i)) {
                        zzeh.zzs(t, j, zzeh.zzf(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzu(t, t2, i);
                    break;
                case 10:
                    if (zzz(t2, i)) {
                        zzeh.zzs(t, j, zzeh.zzf(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzz(t2, i)) {
                        zzeh.zzq(t, j, zzeh.zzc(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzz(t2, i)) {
                        zzeh.zzq(t, j, zzeh.zzc(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzz(t2, i)) {
                        zzeh.zzq(t, j, zzeh.zzc(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzz(t2, i)) {
                        zzeh.zzr(t, j, zzeh.zzd(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzz(t2, i)) {
                        zzeh.zzq(t, j, zzeh.zzc(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzz(t2, i)) {
                        zzeh.zzr(t, j, zzeh.zzd(t2, j));
                        zzw(t, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzu(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzk.zzb(t, t2, j);
                    break;
                case 50:
                    zzdm.zzG(this.zzo, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzA(t2, i2, i)) {
                        zzeh.zzs(t, j, zzeh.zzf(t2, j));
                        zzx(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzv(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzA(t2, i2, i)) {
                        zzeh.zzs(t, j, zzeh.zzf(t2, j));
                        zzx(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzv(t, t2, i);
                    break;
            }
        }
        zzdm.zzD(this.zzl, t, t2);
        if (this.zzf) {
            zzdm.zzC(this.zzm, t, t2);
        }
    }
}
