package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzlo<T> implements zzlw<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmx.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzll zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzkz zzm;
    private final zzmn zzn;
    private final zzjr zzo;
    private final zzlq zzp;
    private final zzlg zzq;

    private zzlo(int[] iArr, Object[] objArr, int i6, int i7, zzll zzllVar, boolean z6, boolean z7, int[] iArr2, int i8, int i9, zzlq zzlqVar, zzkz zzkzVar, zzmn zzmnVar, zzjr zzjrVar, zzlg zzlgVar, byte[] bArr) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i6;
        this.zzf = i7;
        this.zzi = z6;
        boolean z8 = false;
        if (zzjrVar != null && zzjrVar.zzc(zzllVar)) {
            z8 = true;
        }
        this.zzh = z8;
        this.zzj = iArr2;
        this.zzk = i8;
        this.zzl = i9;
        this.zzp = zzlqVar;
        this.zzm = zzkzVar;
        this.zzn = zzmnVar;
        this.zzo = zzjrVar;
        this.zzg = zzllVar;
        this.zzq = zzlgVar;
    }

    private static int zzA(int i6) {
        return (i6 >>> 20) & 255;
    }

    private final int zzB(int i6) {
        return this.zzc[i6 + 1];
    }

    private static long zzC(Object obj, long j6) {
        return ((Long) zzmx.zzf(obj, j6)).longValue();
    }

    private final zzki zzD(int i6) {
        int i7 = i6 / 3;
        return (zzki) this.zzd[i7 + i7 + 1];
    }

    private final zzlw zzE(int i6) {
        int i7 = i6 / 3;
        int i8 = i7 + i7;
        zzlw zzlwVar = (zzlw) this.zzd[i8];
        if (zzlwVar != null) {
            return zzlwVar;
        }
        zzlw zzb2 = zzlt.zza().zzb((Class) this.zzd[i8 + 1]);
        this.zzd[i8] = zzb2;
        return zzb2;
    }

    private final Object zzF(int i6) {
        int i7 = i6 / 3;
        return this.zzd[i7 + i7];
    }

    private static Field zzG(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private final void zzH(Object obj, Object obj2, int i6) {
        long zzB = zzB(i6) & 1048575;
        if (zzO(obj2, i6)) {
            Object zzf = zzmx.zzf(obj, zzB);
            Object zzf2 = zzmx.zzf(obj2, zzB);
            if (zzf != null && zzf2 != null) {
                zzmx.zzs(obj, zzB, zzkm.zzg(zzf, zzf2));
                zzJ(obj, i6);
            } else if (zzf2 != null) {
                zzmx.zzs(obj, zzB, zzf2);
                zzJ(obj, i6);
            }
        }
    }

    private final void zzI(Object obj, Object obj2, int i6) {
        Object obj3;
        int zzB = zzB(i6);
        int i7 = this.zzc[i6];
        long j6 = zzB & 1048575;
        if (zzR(obj2, i7, i6)) {
            if (zzR(obj, i7, i6)) {
                obj3 = zzmx.zzf(obj, j6);
            } else {
                obj3 = null;
            }
            Object zzf = zzmx.zzf(obj2, j6);
            if (obj3 != null && zzf != null) {
                zzmx.zzs(obj, j6, zzkm.zzg(obj3, zzf));
                zzK(obj, i7, i6);
            } else if (zzf != null) {
                zzmx.zzs(obj, j6, zzf);
                zzK(obj, i7, i6);
            }
        }
    }

    private final void zzJ(Object obj, int i6) {
        int zzy = zzy(i6);
        long j6 = 1048575 & zzy;
        if (j6 == 1048575) {
            return;
        }
        zzmx.zzq(obj, j6, (1 << (zzy >>> 20)) | zzmx.zzc(obj, j6));
    }

    private final void zzK(Object obj, int i6, int i7) {
        zzmx.zzq(obj, zzy(i7) & 1048575, i6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x003e. Please report as an issue. */
    private final void zzL(Object obj, zznf zznfVar) {
        int i6;
        boolean z6;
        if (!this.zzh) {
            int length = this.zzc.length;
            Unsafe unsafe = zzb;
            int i7 = 1048575;
            int i8 = 1048575;
            int i9 = 0;
            int i10 = 0;
            while (i9 < length) {
                int zzB = zzB(i9);
                int[] iArr = this.zzc;
                int i11 = iArr[i9];
                int zzA = zzA(zzB);
                if (zzA <= 17) {
                    int i12 = iArr[i9 + 2];
                    int i13 = i12 & i7;
                    if (i13 != i8) {
                        i10 = unsafe.getInt(obj, i13);
                        i8 = i13;
                    }
                    i6 = 1 << (i12 >>> 20);
                } else {
                    i6 = 0;
                }
                long j6 = zzB & i7;
                switch (zzA) {
                    case 0:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzf(i11, zzmx.zza(obj, j6));
                            break;
                        }
                    case 1:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzo(i11, zzmx.zzb(obj, j6));
                            break;
                        }
                    case 2:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzt(i11, unsafe.getLong(obj, j6));
                            break;
                        }
                    case 3:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzJ(i11, unsafe.getLong(obj, j6));
                            break;
                        }
                    case 4:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzr(i11, unsafe.getInt(obj, j6));
                            break;
                        }
                    case 5:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzm(i11, unsafe.getLong(obj, j6));
                            break;
                        }
                    case 6:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzk(i11, unsafe.getInt(obj, j6));
                            break;
                        }
                    case 7:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzb(i11, zzmx.zzw(obj, j6));
                            break;
                        }
                    case 8:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zzT(i11, unsafe.getObject(obj, j6), zznfVar);
                            break;
                        }
                    case 9:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzv(i11, unsafe.getObject(obj, j6), zzE(i9));
                            break;
                        }
                    case 10:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzd(i11, (zzjd) unsafe.getObject(obj, j6));
                            break;
                        }
                    case 11:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzH(i11, unsafe.getInt(obj, j6));
                            break;
                        }
                    case 12:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzi(i11, unsafe.getInt(obj, j6));
                            break;
                        }
                    case 13:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzw(i11, unsafe.getInt(obj, j6));
                            break;
                        }
                    case 14:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzy(i11, unsafe.getLong(obj, j6));
                            break;
                        }
                    case 15:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzA(i11, unsafe.getInt(obj, j6));
                            break;
                        }
                    case 16:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzC(i11, unsafe.getLong(obj, j6));
                            break;
                        }
                    case 17:
                        if ((i10 & i6) == 0) {
                            break;
                        } else {
                            zznfVar.zzq(i11, unsafe.getObject(obj, j6), zzE(i9));
                            break;
                        }
                    case 18:
                        zzly.zzJ(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 19:
                        zzly.zzN(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 20:
                        zzly.zzQ(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 21:
                        zzly.zzY(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 22:
                        zzly.zzP(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 23:
                        zzly.zzM(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 24:
                        zzly.zzL(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 25:
                        zzly.zzH(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 26:
                        zzly.zzW(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar);
                        break;
                    case 27:
                        zzly.zzR(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, zzE(i9));
                        break;
                    case 28:
                        zzly.zzI(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar);
                        break;
                    case 29:
                        z6 = false;
                        zzly.zzX(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 30:
                        z6 = false;
                        zzly.zzK(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 31:
                        z6 = false;
                        zzly.zzS(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 32:
                        z6 = false;
                        zzly.zzT(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 33:
                        z6 = false;
                        zzly.zzU(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 34:
                        z6 = false;
                        zzly.zzV(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, false);
                        break;
                    case 35:
                        zzly.zzJ(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 36:
                        zzly.zzN(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 37:
                        zzly.zzQ(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 38:
                        zzly.zzY(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 39:
                        zzly.zzP(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 40:
                        zzly.zzM(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 41:
                        zzly.zzL(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 42:
                        zzly.zzH(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 43:
                        zzly.zzX(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 44:
                        zzly.zzK(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 45:
                        zzly.zzS(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 46:
                        zzly.zzT(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 47:
                        zzly.zzU(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 48:
                        zzly.zzV(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, true);
                        break;
                    case 49:
                        zzly.zzO(this.zzc[i9], (List) unsafe.getObject(obj, j6), zznfVar, zzE(i9));
                        break;
                    case 50:
                        zzM(zznfVar, i11, unsafe.getObject(obj, j6), i9);
                        break;
                    case 51:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzf(i11, zzn(obj, j6));
                        }
                        break;
                    case 52:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzo(i11, zzo(obj, j6));
                        }
                        break;
                    case 53:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzt(i11, zzC(obj, j6));
                        }
                        break;
                    case 54:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzJ(i11, zzC(obj, j6));
                        }
                        break;
                    case 55:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzr(i11, zzr(obj, j6));
                        }
                        break;
                    case 56:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzm(i11, zzC(obj, j6));
                        }
                        break;
                    case 57:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzk(i11, zzr(obj, j6));
                        }
                        break;
                    case 58:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzb(i11, zzS(obj, j6));
                        }
                        break;
                    case 59:
                        if (zzR(obj, i11, i9)) {
                            zzT(i11, unsafe.getObject(obj, j6), zznfVar);
                        }
                        break;
                    case 60:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzv(i11, unsafe.getObject(obj, j6), zzE(i9));
                        }
                        break;
                    case 61:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzd(i11, (zzjd) unsafe.getObject(obj, j6));
                        }
                        break;
                    case 62:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzH(i11, zzr(obj, j6));
                        }
                        break;
                    case 63:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzi(i11, zzr(obj, j6));
                        }
                        break;
                    case 64:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzw(i11, zzr(obj, j6));
                        }
                        break;
                    case 65:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzy(i11, zzC(obj, j6));
                        }
                        break;
                    case 66:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzA(i11, zzr(obj, j6));
                        }
                        break;
                    case 67:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzC(i11, zzC(obj, j6));
                        }
                        break;
                    case 68:
                        if (zzR(obj, i11, i9)) {
                            zznfVar.zzq(i11, unsafe.getObject(obj, j6), zzE(i9));
                        }
                        break;
                }
                i9 += 3;
                i7 = 1048575;
            }
            zzmn zzmnVar = this.zzn;
            zzmnVar.zzi(zzmnVar.zzc(obj), zznfVar);
            return;
        }
        this.zzo.zza(obj);
        throw null;
    }

    private final void zzM(zznf zznfVar, int i6, Object obj, int i7) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean zzN(Object obj, Object obj2, int i6) {
        if (zzO(obj, i6) == zzO(obj2, i6)) {
            return true;
        }
        return false;
    }

    private final boolean zzO(Object obj, int i6) {
        int zzy = zzy(i6);
        long j6 = zzy & 1048575;
        if (j6 == 1048575) {
            int zzB = zzB(i6);
            long j7 = zzB & 1048575;
            switch (zzA(zzB)) {
                case 0:
                    if (Double.doubleToRawLongBits(zzmx.zza(obj, j7)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(zzmx.zzb(obj, j7)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (zzmx.zzd(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (zzmx.zzd(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (zzmx.zzc(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (zzmx.zzd(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (zzmx.zzc(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return zzmx.zzw(obj, j7);
                case 8:
                    Object zzf = zzmx.zzf(obj, j7);
                    if (zzf instanceof String) {
                        if (((String) zzf).isEmpty()) {
                            return false;
                        }
                        return true;
                    }
                    if (zzf instanceof zzjd) {
                        if (zzjd.zzb.equals(zzf)) {
                            return false;
                        }
                        return true;
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (zzmx.zzf(obj, j7) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    if (zzjd.zzb.equals(zzmx.zzf(obj, j7))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (zzmx.zzc(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (zzmx.zzc(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (zzmx.zzc(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (zzmx.zzd(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (zzmx.zzc(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (zzmx.zzd(obj, j7) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (zzmx.zzf(obj, j7) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        }
        if ((zzmx.zzc(obj, j6) & (1 << (zzy >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    private final boolean zzP(Object obj, int i6, int i7, int i8, int i9) {
        if (i7 == 1048575) {
            return zzO(obj, i6);
        }
        if ((i8 & i9) != 0) {
            return true;
        }
        return false;
    }

    private static boolean zzQ(Object obj, int i6, zzlw zzlwVar) {
        return zzlwVar.zzk(zzmx.zzf(obj, i6 & 1048575));
    }

    private final boolean zzR(Object obj, int i6, int i7) {
        if (zzmx.zzc(obj, zzy(i7) & 1048575) == i6) {
            return true;
        }
        return false;
    }

    private static boolean zzS(Object obj, long j6) {
        return ((Boolean) zzmx.zzf(obj, j6)).booleanValue();
    }

    private static final void zzT(int i6, Object obj, zznf zznfVar) {
        if (obj instanceof String) {
            zznfVar.zzF(i6, (String) obj);
        } else {
            zznfVar.zzd(i6, (zzjd) obj);
        }
    }

    static zzmo zzd(Object obj) {
        zzke zzkeVar = (zzke) obj;
        zzmo zzmoVar = zzkeVar.zzc;
        if (zzmoVar == zzmo.zzc()) {
            zzmo zze = zzmo.zze();
            zzkeVar.zzc = zze;
            return zze;
        }
        return zzmoVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzlo zzl(Class cls, zzli zzliVar, zzlq zzlqVar, zzkz zzkzVar, zzmn zzmnVar, zzjr zzjrVar, zzlg zzlgVar) {
        if (zzliVar instanceof zzlv) {
            return zzm((zzlv) zzliVar, zzlqVar, zzkzVar, zzmnVar, zzjrVar, zzlgVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static zzlo zzm(zzlv zzlvVar, zzlq zzlqVar, zzkz zzkzVar, zzmn zzmnVar, zzjr zzjrVar, zzlg zzlgVar) {
        boolean z6;
        int i6;
        int charAt;
        int charAt2;
        int charAt3;
        int charAt4;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        char charAt5;
        int i11;
        char charAt6;
        int i12;
        char charAt7;
        int i13;
        char charAt8;
        int i14;
        char charAt9;
        int i15;
        char charAt10;
        int i16;
        char charAt11;
        int i17;
        char charAt12;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        String str;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Field zzG;
        char charAt13;
        int i28;
        int i29;
        int i30;
        int i31;
        Object obj;
        Field zzG2;
        Object obj2;
        Field zzG3;
        int i32;
        char charAt14;
        int i33;
        int i34;
        char charAt15;
        int i35;
        char charAt16;
        int i36;
        char charAt17;
        if (zzlvVar.zzc() == 2) {
            z6 = true;
        } else {
            z6 = false;
        }
        String zzd = zzlvVar.zzd();
        int length = zzd.length();
        char c7 = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i6 = i37 + 1;
                if (zzd.charAt(i37) < 55296) {
                    break;
                }
                i37 = i6;
            }
        } else {
            i6 = 1;
        }
        int i38 = i6 + 1;
        int charAt18 = zzd.charAt(i6);
        if (charAt18 >= 55296) {
            int i39 = charAt18 & 8191;
            int i40 = 13;
            while (true) {
                i36 = i38 + 1;
                charAt17 = zzd.charAt(i38);
                if (charAt17 < 55296) {
                    break;
                }
                i39 |= (charAt17 & 8191) << i40;
                i40 += 13;
                i38 = i36;
            }
            charAt18 = i39 | (charAt17 << i40);
            i38 = i36;
        }
        if (charAt18 == 0) {
            charAt = 0;
            charAt2 = 0;
            charAt3 = 0;
            i8 = 0;
            charAt4 = 0;
            i7 = 0;
            iArr = zza;
            i9 = 0;
        } else {
            int i41 = i38 + 1;
            int charAt19 = zzd.charAt(i38);
            if (charAt19 >= 55296) {
                int i42 = charAt19 & 8191;
                int i43 = 13;
                while (true) {
                    i17 = i41 + 1;
                    charAt12 = zzd.charAt(i41);
                    if (charAt12 < 55296) {
                        break;
                    }
                    i42 |= (charAt12 & 8191) << i43;
                    i43 += 13;
                    i41 = i17;
                }
                charAt19 = i42 | (charAt12 << i43);
                i41 = i17;
            }
            int i44 = i41 + 1;
            int charAt20 = zzd.charAt(i41);
            if (charAt20 >= 55296) {
                int i45 = charAt20 & 8191;
                int i46 = 13;
                while (true) {
                    i16 = i44 + 1;
                    charAt11 = zzd.charAt(i44);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i45 |= (charAt11 & 8191) << i46;
                    i46 += 13;
                    i44 = i16;
                }
                charAt20 = i45 | (charAt11 << i46);
                i44 = i16;
            }
            int i47 = i44 + 1;
            charAt = zzd.charAt(i44);
            if (charAt >= 55296) {
                int i48 = charAt & 8191;
                int i49 = 13;
                while (true) {
                    i15 = i47 + 1;
                    charAt10 = zzd.charAt(i47);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i48 |= (charAt10 & 8191) << i49;
                    i49 += 13;
                    i47 = i15;
                }
                charAt = i48 | (charAt10 << i49);
                i47 = i15;
            }
            int i50 = i47 + 1;
            charAt2 = zzd.charAt(i47);
            if (charAt2 >= 55296) {
                int i51 = charAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i14 = i50 + 1;
                    charAt9 = zzd.charAt(i50);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i51 |= (charAt9 & 8191) << i52;
                    i52 += 13;
                    i50 = i14;
                }
                charAt2 = i51 | (charAt9 << i52);
                i50 = i14;
            }
            int i53 = i50 + 1;
            charAt3 = zzd.charAt(i50);
            if (charAt3 >= 55296) {
                int i54 = charAt3 & 8191;
                int i55 = 13;
                while (true) {
                    i13 = i53 + 1;
                    charAt8 = zzd.charAt(i53);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i54 |= (charAt8 & 8191) << i55;
                    i55 += 13;
                    i53 = i13;
                }
                charAt3 = i54 | (charAt8 << i55);
                i53 = i13;
            }
            int i56 = i53 + 1;
            int charAt21 = zzd.charAt(i53);
            if (charAt21 >= 55296) {
                int i57 = charAt21 & 8191;
                int i58 = 13;
                while (true) {
                    i12 = i56 + 1;
                    charAt7 = zzd.charAt(i56);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i57 |= (charAt7 & 8191) << i58;
                    i58 += 13;
                    i56 = i12;
                }
                charAt21 = i57 | (charAt7 << i58);
                i56 = i12;
            }
            int i59 = i56 + 1;
            int charAt22 = zzd.charAt(i56);
            if (charAt22 >= 55296) {
                int i60 = charAt22 & 8191;
                int i61 = 13;
                while (true) {
                    i11 = i59 + 1;
                    charAt6 = zzd.charAt(i59);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i60 |= (charAt6 & 8191) << i61;
                    i61 += 13;
                    i59 = i11;
                }
                charAt22 = i60 | (charAt6 << i61);
                i59 = i11;
            }
            int i62 = i59 + 1;
            charAt4 = zzd.charAt(i59);
            if (charAt4 >= 55296) {
                int i63 = charAt4 & 8191;
                int i64 = 13;
                while (true) {
                    i10 = i62 + 1;
                    charAt5 = zzd.charAt(i62);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i63 |= (charAt5 & 8191) << i64;
                    i64 += 13;
                    i62 = i10;
                }
                charAt4 = i63 | (charAt5 << i64);
                i62 = i10;
            }
            int[] iArr2 = new int[charAt4 + charAt21 + charAt22];
            i7 = charAt19 + charAt19 + charAt20;
            i8 = charAt21;
            iArr = iArr2;
            i9 = charAt19;
            i38 = i62;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzlvVar.zze();
        Class<?> cls = zzlvVar.zza().getClass();
        int[] iArr3 = new int[charAt3 * 3];
        Object[] objArr = new Object[charAt3 + charAt3];
        int i65 = i8 + charAt4;
        int i66 = i65;
        int i67 = charAt4;
        int i68 = 0;
        int i69 = 0;
        while (i38 < length) {
            int i70 = i38 + 1;
            int charAt23 = zzd.charAt(i38);
            if (charAt23 >= c7) {
                int i71 = charAt23 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i35 = i72 + 1;
                    charAt16 = zzd.charAt(i72);
                    if (charAt16 < c7) {
                        break;
                    }
                    i71 |= (charAt16 & 8191) << i73;
                    i73 += 13;
                    i72 = i35;
                }
                charAt23 = i71 | (charAt16 << i73);
                i18 = i35;
            } else {
                i18 = i70;
            }
            int i74 = i18 + 1;
            int charAt24 = zzd.charAt(i18);
            if (charAt24 >= c7) {
                int i75 = charAt24 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i34 = i76 + 1;
                    charAt15 = zzd.charAt(i76);
                    i19 = length;
                    if (charAt15 < 55296) {
                        break;
                    }
                    i75 |= (charAt15 & 8191) << i77;
                    i77 += 13;
                    i76 = i34;
                    length = i19;
                }
                charAt24 = i75 | (charAt15 << i77);
                i20 = i34;
            } else {
                i19 = length;
                i20 = i74;
            }
            int i78 = charAt24 & 255;
            int[] iArr4 = iArr3;
            if ((charAt24 & 1024) != 0) {
                iArr[i69] = i68;
                i69++;
            }
            if (i78 >= 51) {
                int i79 = i20 + 1;
                int charAt25 = zzd.charAt(i20);
                if (charAt25 >= 55296) {
                    int i80 = charAt25 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i32 = i81 + 1;
                        charAt14 = zzd.charAt(i81);
                        i33 = i80;
                        if (charAt14 < 55296) {
                            break;
                        }
                        i80 = i33 | ((charAt14 & 8191) << i82);
                        i82 += 13;
                        i81 = i32;
                    }
                    charAt25 = i33 | (charAt14 << i82);
                    i30 = i32;
                } else {
                    i30 = i79;
                }
                int i83 = charAt25;
                int i84 = i78 - 51;
                int i85 = i30;
                if (i84 != 9 && i84 != 17) {
                    if (i84 == 12 && !z6) {
                        int i86 = i68 / 3;
                        i31 = i7 + 1;
                        objArr[i86 + i86 + 1] = zze[i7];
                    }
                    int i87 = i83 + i83;
                    obj = zze[i87];
                    if (!(obj instanceof Field)) {
                        zzG2 = (Field) obj;
                    } else {
                        zzG2 = zzG(cls, (String) obj);
                        zze[i87] = zzG2;
                    }
                    i21 = charAt23;
                    int objectFieldOffset = (int) unsafe.objectFieldOffset(zzG2);
                    int i88 = i87 + 1;
                    obj2 = zze[i88];
                    if (!(obj2 instanceof Field)) {
                        zzG3 = (Field) obj2;
                    } else {
                        zzG3 = zzG(cls, (String) obj2);
                        zze[i88] = zzG3;
                    }
                    i22 = (int) unsafe.objectFieldOffset(zzG3);
                    i26 = objectFieldOffset;
                    str = zzd;
                    i38 = i85;
                    i25 = 0;
                } else {
                    int i89 = i68 / 3;
                    i31 = i7 + 1;
                    objArr[i89 + i89 + 1] = zze[i7];
                }
                i7 = i31;
                int i872 = i83 + i83;
                obj = zze[i872];
                if (!(obj instanceof Field)) {
                }
                i21 = charAt23;
                int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzG2);
                int i882 = i872 + 1;
                obj2 = zze[i882];
                if (!(obj2 instanceof Field)) {
                }
                i22 = (int) unsafe.objectFieldOffset(zzG3);
                i26 = objectFieldOffset2;
                str = zzd;
                i38 = i85;
                i25 = 0;
            } else {
                i21 = charAt23;
                int i90 = i7 + 1;
                Field zzG4 = zzG(cls, (String) zze[i7]);
                if (i78 != 9 && i78 != 17) {
                    if (i78 != 27 && i78 != 49) {
                        if (i78 != 12 && i78 != 30 && i78 != 44) {
                            if (i78 == 50) {
                                int i91 = i67 + 1;
                                iArr[i67] = i68;
                                int i92 = i68 / 3;
                                int i93 = i92 + i92;
                                int i94 = i7 + 2;
                                objArr[i93] = zze[i90];
                                if ((charAt24 & 2048) != 0) {
                                    objArr[i93 + 1] = zze[i94];
                                    i7 += 3;
                                } else {
                                    i7 = i94;
                                }
                                i67 = i91;
                            }
                        } else if (!z6) {
                            int i95 = i68 / 3;
                            i7 += 2;
                            objArr[i95 + i95 + 1] = zze[i90];
                        }
                    } else {
                        int i96 = i68 / 3;
                        i7 += 2;
                        objArr[i96 + i96 + 1] = zze[i90];
                    }
                    int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzG4);
                    i22 = 1048575;
                    if ((charAt24 & 4096) != 4096 && i78 <= 17) {
                        int i97 = i20 + 1;
                        int charAt26 = zzd.charAt(i20);
                        if (charAt26 >= 55296) {
                            int i98 = charAt26 & 8191;
                            int i99 = 13;
                            while (true) {
                                i27 = i97 + 1;
                                charAt13 = zzd.charAt(i97);
                                if (charAt13 < 55296) {
                                    break;
                                }
                                i98 |= (charAt13 & 8191) << i99;
                                i99 += 13;
                                i97 = i27;
                            }
                            charAt26 = i98 | (charAt13 << i99);
                        } else {
                            i27 = i97;
                        }
                        int i100 = i9 + i9 + (charAt26 / 32);
                        Object obj3 = zze[i100];
                        str = zzd;
                        if (obj3 instanceof Field) {
                            zzG = (Field) obj3;
                        } else {
                            zzG = zzG(cls, (String) obj3);
                            zze[i100] = zzG;
                        }
                        i24 = charAt26 % 32;
                        int i101 = i27;
                        i22 = (int) unsafe.objectFieldOffset(zzG);
                        i23 = i101;
                    } else {
                        str = zzd;
                        i23 = i20;
                        i24 = 0;
                    }
                    if (i78 < 18 && i78 <= 49) {
                        iArr[i66] = objectFieldOffset3;
                        i38 = i23;
                        i25 = i24;
                        i66++;
                    } else {
                        i38 = i23;
                        i25 = i24;
                    }
                    i26 = objectFieldOffset3;
                } else {
                    int i102 = i68 / 3;
                    objArr[i102 + i102 + 1] = zzG4.getType();
                }
                i7 = i90;
                int objectFieldOffset32 = (int) unsafe.objectFieldOffset(zzG4);
                i22 = 1048575;
                if ((charAt24 & 4096) != 4096) {
                }
                str = zzd;
                i23 = i20;
                i24 = 0;
                if (i78 < 18) {
                }
                i38 = i23;
                i25 = i24;
                i26 = objectFieldOffset32;
            }
            int i103 = i68 + 1;
            iArr4[i68] = i21;
            int i104 = i68 + 2;
            int i105 = i25;
            if ((charAt24 & 512) != 0) {
                i28 = 536870912;
            } else {
                i28 = 0;
            }
            if ((charAt24 & 256) != 0) {
                i29 = 268435456;
            } else {
                i29 = 0;
            }
            iArr4[i103] = i28 | i29 | (i78 << 20) | i26;
            i68 += 3;
            iArr4[i104] = (i105 << 20) | i22;
            iArr3 = iArr4;
            length = i19;
            zzd = str;
            c7 = 55296;
        }
        return new zzlo(iArr3, objArr, charAt, charAt2, zzlvVar.zza(), z6, false, iArr, charAt4, i65, zzlqVar, zzkzVar, zzmnVar, zzjrVar, zzlgVar, null);
    }

    private static double zzn(Object obj, long j6) {
        return ((Double) zzmx.zzf(obj, j6)).doubleValue();
    }

    private static float zzo(Object obj, long j6) {
        return ((Float) zzmx.zzf(obj, j6)).floatValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003d. Please report as an issue. */
    private final int zzp(Object obj) {
        int i6;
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
        int i7;
        Unsafe unsafe = zzb;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1048575;
        for (int i11 = 0; i11 < this.zzc.length; i11 += 3) {
            int zzB2 = zzB(i11);
            int[] iArr = this.zzc;
            int i12 = iArr[i11];
            int zzA9 = zzA(zzB2);
            if (zzA9 <= 17) {
                int i13 = iArr[i11 + 2];
                int i14 = i13 & 1048575;
                i6 = 1 << (i13 >>> 20);
                if (i14 != i10) {
                    i9 = unsafe.getInt(obj, i14);
                    i10 = i14;
                }
            } else {
                i6 = 0;
            }
            long j6 = zzB2 & 1048575;
            switch (zzA9) {
                case 0:
                    if ((i9 & i6) != 0) {
                        zzA = zzjl.zzA(i12 << 3);
                        zzo = zzA + 8;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i9 & i6) != 0) {
                        zzA2 = zzjl.zzA(i12 << 3);
                        zzo = zzA2 + 4;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i9 & i6) != 0) {
                        long j7 = unsafe.getLong(obj, j6);
                        zzA3 = zzjl.zzA(i12 << 3);
                        zzB = zzjl.zzB(j7);
                        i8 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i9 & i6) != 0) {
                        long j8 = unsafe.getLong(obj, j6);
                        zzA3 = zzjl.zzA(i12 << 3);
                        zzB = zzjl.zzB(j8);
                        i8 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i9 & i6) != 0) {
                        int i15 = unsafe.getInt(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzv(i15);
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i9 & i6) != 0) {
                        zzA = zzjl.zzA(i12 << 3);
                        zzo = zzA + 8;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i9 & i6) != 0) {
                        zzA2 = zzjl.zzA(i12 << 3);
                        zzo = zzA2 + 4;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i9 & i6) != 0) {
                        zzA5 = zzjl.zzA(i12 << 3);
                        zzo = zzA5 + 1;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i9 & i6) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(obj, j6);
                        if (object instanceof zzjd) {
                            zzA6 = zzjl.zzA(i12 << 3);
                            zzd = ((zzjd) object).zzd();
                            zzA7 = zzjl.zzA(zzd);
                            i7 = zzA6 + zzA7 + zzd;
                            i8 += i7;
                            break;
                        } else {
                            zzA4 = zzjl.zzA(i12 << 3);
                            zzv = zzjl.zzy((String) object);
                            i7 = zzA4 + zzv;
                            i8 += i7;
                        }
                    }
                case 9:
                    if ((i9 & i6) != 0) {
                        zzo = zzly.zzo(i12, unsafe.getObject(obj, j6), zzE(i11));
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i9 & i6) != 0) {
                        zzjd zzjdVar = (zzjd) unsafe.getObject(obj, j6);
                        zzA6 = zzjl.zzA(i12 << 3);
                        zzd = zzjdVar.zzd();
                        zzA7 = zzjl.zzA(zzd);
                        i7 = zzA6 + zzA7 + zzd;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i9 & i6) != 0) {
                        int i16 = unsafe.getInt(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzA(i16);
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i9 & i6) != 0) {
                        int i17 = unsafe.getInt(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzv(i17);
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i9 & i6) != 0) {
                        zzA2 = zzjl.zzA(i12 << 3);
                        zzo = zzA2 + 4;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i9 & i6) != 0) {
                        zzA = zzjl.zzA(i12 << 3);
                        zzo = zzA + 8;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i9 & i6) != 0) {
                        int i18 = unsafe.getInt(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzA((i18 >> 31) ^ (i18 + i18));
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i6 & i9) != 0) {
                        long j9 = unsafe.getLong(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzB((j9 >> 63) ^ (j9 + j9));
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i9 & i6) != 0) {
                        zzo = zzjl.zzu(i12, (zzll) unsafe.getObject(obj, j6), zzE(i11));
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzly.zzh(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 19:
                    zzo = zzly.zzf(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 20:
                    zzo = zzly.zzm(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 21:
                    zzo = zzly.zzx(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 22:
                    zzo = zzly.zzk(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 23:
                    zzo = zzly.zzh(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 24:
                    zzo = zzly.zzf(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 25:
                    zzo = zzly.zza(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 26:
                    zzo = zzly.zzu(i12, (List) unsafe.getObject(obj, j6));
                    i8 += zzo;
                    break;
                case 27:
                    zzo = zzly.zzp(i12, (List) unsafe.getObject(obj, j6), zzE(i11));
                    i8 += zzo;
                    break;
                case 28:
                    zzo = zzly.zzc(i12, (List) unsafe.getObject(obj, j6));
                    i8 += zzo;
                    break;
                case 29:
                    zzo = zzly.zzv(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 30:
                    zzo = zzly.zzd(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 31:
                    zzo = zzly.zzf(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 32:
                    zzo = zzly.zzh(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 33:
                    zzo = zzly.zzq(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 34:
                    zzo = zzly.zzs(i12, (List) unsafe.getObject(obj, j6), false);
                    i8 += zzo;
                    break;
                case 35:
                    zzv = zzly.zzi((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzv = zzly.zzg((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzv = zzly.zzn((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzv = zzly.zzy((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzv = zzly.zzl((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzv = zzly.zzi((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzv = zzly.zzg((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzv = zzly.zzb((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzv = zzly.zzw((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzv = zzly.zze((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzv = zzly.zzg((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzv = zzly.zzi((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzv = zzly.zzr((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzv = zzly.zzt((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i12);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzly.zzj(i12, (List) unsafe.getObject(obj, j6), zzE(i11));
                    i8 += zzo;
                    break;
                case 50:
                    zzlg.zza(i12, unsafe.getObject(obj, j6), zzF(i11));
                    break;
                case 51:
                    if (zzR(obj, i12, i11)) {
                        zzA = zzjl.zzA(i12 << 3);
                        zzo = zzA + 8;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i12, i11)) {
                        zzA2 = zzjl.zzA(i12 << 3);
                        zzo = zzA2 + 4;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i12, i11)) {
                        long zzC = zzC(obj, j6);
                        zzA3 = zzjl.zzA(i12 << 3);
                        zzB = zzjl.zzB(zzC);
                        i8 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i12, i11)) {
                        long zzC2 = zzC(obj, j6);
                        zzA3 = zzjl.zzA(i12 << 3);
                        zzB = zzjl.zzB(zzC2);
                        i8 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i12, i11)) {
                        int zzr = zzr(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzv(zzr);
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i12, i11)) {
                        zzA = zzjl.zzA(i12 << 3);
                        zzo = zzA + 8;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i12, i11)) {
                        zzA2 = zzjl.zzA(i12 << 3);
                        zzo = zzA2 + 4;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i12, i11)) {
                        zzA5 = zzjl.zzA(i12 << 3);
                        zzo = zzA5 + 1;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzR(obj, i12, i11)) {
                        break;
                    } else {
                        Object object2 = unsafe.getObject(obj, j6);
                        if (object2 instanceof zzjd) {
                            zzA6 = zzjl.zzA(i12 << 3);
                            zzd = ((zzjd) object2).zzd();
                            zzA7 = zzjl.zzA(zzd);
                            i7 = zzA6 + zzA7 + zzd;
                            i8 += i7;
                            break;
                        } else {
                            zzA4 = zzjl.zzA(i12 << 3);
                            zzv = zzjl.zzy((String) object2);
                            i7 = zzA4 + zzv;
                            i8 += i7;
                        }
                    }
                case 60:
                    if (zzR(obj, i12, i11)) {
                        zzo = zzly.zzo(i12, unsafe.getObject(obj, j6), zzE(i11));
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i12, i11)) {
                        zzjd zzjdVar2 = (zzjd) unsafe.getObject(obj, j6);
                        zzA6 = zzjl.zzA(i12 << 3);
                        zzd = zzjdVar2.zzd();
                        zzA7 = zzjl.zzA(zzd);
                        i7 = zzA6 + zzA7 + zzd;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i12, i11)) {
                        int zzr2 = zzr(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzA(zzr2);
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i12, i11)) {
                        int zzr3 = zzr(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzv(zzr3);
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i12, i11)) {
                        zzA2 = zzjl.zzA(i12 << 3);
                        zzo = zzA2 + 4;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i12, i11)) {
                        zzA = zzjl.zzA(i12 << 3);
                        zzo = zzA + 8;
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i12, i11)) {
                        int zzr4 = zzr(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzA((zzr4 >> 31) ^ (zzr4 + zzr4));
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i12, i11)) {
                        long zzC3 = zzC(obj, j6);
                        zzA4 = zzjl.zzA(i12 << 3);
                        zzv = zzjl.zzB((zzC3 >> 63) ^ (zzC3 + zzC3));
                        i7 = zzA4 + zzv;
                        i8 += i7;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i12, i11)) {
                        zzo = zzjl.zzu(i12, (zzll) unsafe.getObject(obj, j6), zzE(i11));
                        i8 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzmn zzmnVar = this.zzn;
        int zza2 = i8 + zzmnVar.zza(zzmnVar.zzc(obj));
        if (!this.zzh) {
            return zza2;
        }
        this.zzo.zza(obj);
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0033. Please report as an issue. */
    private final int zzq(Object obj) {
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
        int i6;
        Unsafe unsafe = zzb;
        int i7 = 0;
        for (int i8 = 0; i8 < this.zzc.length; i8 += 3) {
            int zzB2 = zzB(i8);
            int zzA9 = zzA(zzB2);
            int i9 = this.zzc[i8];
            long j6 = zzB2 & 1048575;
            if (zzA9 >= zzjw.zzJ.zza() && zzA9 <= zzjw.zzW.zza()) {
                int i10 = this.zzc[i8 + 2];
            }
            switch (zzA9) {
                case 0:
                    if (zzO(obj, i8)) {
                        zzA = zzjl.zzA(i9 << 3);
                        zzo = zzA + 8;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj, i8)) {
                        zzA2 = zzjl.zzA(i9 << 3);
                        zzo = zzA2 + 4;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj, i8)) {
                        long zzd2 = zzmx.zzd(obj, j6);
                        zzA3 = zzjl.zzA(i9 << 3);
                        zzB = zzjl.zzB(zzd2);
                        i7 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj, i8)) {
                        long zzd3 = zzmx.zzd(obj, j6);
                        zzA3 = zzjl.zzA(i9 << 3);
                        zzB = zzjl.zzB(zzd3);
                        i7 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj, i8)) {
                        int zzc = zzmx.zzc(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzv(zzc);
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj, i8)) {
                        zzA = zzjl.zzA(i9 << 3);
                        zzo = zzA + 8;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj, i8)) {
                        zzA2 = zzjl.zzA(i9 << 3);
                        zzo = zzA2 + 4;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj, i8)) {
                        zzA5 = zzjl.zzA(i9 << 3);
                        zzo = zzA5 + 1;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzO(obj, i8)) {
                        break;
                    } else {
                        Object zzf = zzmx.zzf(obj, j6);
                        if (zzf instanceof zzjd) {
                            zzA6 = zzjl.zzA(i9 << 3);
                            zzd = ((zzjd) zzf).zzd();
                            zzA7 = zzjl.zzA(zzd);
                            i6 = zzA6 + zzA7 + zzd;
                            i7 += i6;
                            break;
                        } else {
                            zzA4 = zzjl.zzA(i9 << 3);
                            zzv = zzjl.zzy((String) zzf);
                            i6 = zzA4 + zzv;
                            i7 += i6;
                        }
                    }
                case 9:
                    if (zzO(obj, i8)) {
                        zzo = zzly.zzo(i9, zzmx.zzf(obj, j6), zzE(i8));
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzO(obj, i8)) {
                        zzjd zzjdVar = (zzjd) zzmx.zzf(obj, j6);
                        zzA6 = zzjl.zzA(i9 << 3);
                        zzd = zzjdVar.zzd();
                        zzA7 = zzjl.zzA(zzd);
                        i6 = zzA6 + zzA7 + zzd;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj, i8)) {
                        int zzc2 = zzmx.zzc(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzA(zzc2);
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzO(obj, i8)) {
                        int zzc3 = zzmx.zzc(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzv(zzc3);
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj, i8)) {
                        zzA2 = zzjl.zzA(i9 << 3);
                        zzo = zzA2 + 4;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj, i8)) {
                        zzA = zzjl.zzA(i9 << 3);
                        zzo = zzA + 8;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj, i8)) {
                        int zzc4 = zzmx.zzc(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzA((zzc4 >> 31) ^ (zzc4 + zzc4));
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj, i8)) {
                        long zzd4 = zzmx.zzd(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzB((zzd4 >> 63) ^ (zzd4 + zzd4));
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzO(obj, i8)) {
                        zzo = zzjl.zzu(i9, (zzll) zzmx.zzf(obj, j6), zzE(i8));
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzly.zzh(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 19:
                    zzo = zzly.zzf(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 20:
                    zzo = zzly.zzm(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 21:
                    zzo = zzly.zzx(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 22:
                    zzo = zzly.zzk(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 23:
                    zzo = zzly.zzh(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 24:
                    zzo = zzly.zzf(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 25:
                    zzo = zzly.zza(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 26:
                    zzo = zzly.zzu(i9, (List) zzmx.zzf(obj, j6));
                    i7 += zzo;
                    break;
                case 27:
                    zzo = zzly.zzp(i9, (List) zzmx.zzf(obj, j6), zzE(i8));
                    i7 += zzo;
                    break;
                case 28:
                    zzo = zzly.zzc(i9, (List) zzmx.zzf(obj, j6));
                    i7 += zzo;
                    break;
                case 29:
                    zzo = zzly.zzv(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 30:
                    zzo = zzly.zzd(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 31:
                    zzo = zzly.zzf(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 32:
                    zzo = zzly.zzh(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 33:
                    zzo = zzly.zzq(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 34:
                    zzo = zzly.zzs(i9, (List) zzmx.zzf(obj, j6), false);
                    i7 += zzo;
                    break;
                case 35:
                    zzv = zzly.zzi((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzv = zzly.zzg((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzv = zzly.zzn((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzv = zzly.zzy((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzv = zzly.zzl((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzv = zzly.zzi((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzv = zzly.zzg((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzv = zzly.zzb((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzv = zzly.zzw((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzv = zzly.zze((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzv = zzly.zzg((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzv = zzly.zzi((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzv = zzly.zzr((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzv = zzly.zzt((List) unsafe.getObject(obj, j6));
                    if (zzv > 0) {
                        zzz = zzjl.zzz(i9);
                        zzA8 = zzjl.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzly.zzj(i9, (List) zzmx.zzf(obj, j6), zzE(i8));
                    i7 += zzo;
                    break;
                case 50:
                    zzlg.zza(i9, zzmx.zzf(obj, j6), zzF(i8));
                    break;
                case 51:
                    if (zzR(obj, i9, i8)) {
                        zzA = zzjl.zzA(i9 << 3);
                        zzo = zzA + 8;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i9, i8)) {
                        zzA2 = zzjl.zzA(i9 << 3);
                        zzo = zzA2 + 4;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i9, i8)) {
                        long zzC = zzC(obj, j6);
                        zzA3 = zzjl.zzA(i9 << 3);
                        zzB = zzjl.zzB(zzC);
                        i7 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i9, i8)) {
                        long zzC2 = zzC(obj, j6);
                        zzA3 = zzjl.zzA(i9 << 3);
                        zzB = zzjl.zzB(zzC2);
                        i7 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i9, i8)) {
                        int zzr = zzr(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzv(zzr);
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i9, i8)) {
                        zzA = zzjl.zzA(i9 << 3);
                        zzo = zzA + 8;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i9, i8)) {
                        zzA2 = zzjl.zzA(i9 << 3);
                        zzo = zzA2 + 4;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i9, i8)) {
                        zzA5 = zzjl.zzA(i9 << 3);
                        zzo = zzA5 + 1;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzR(obj, i9, i8)) {
                        break;
                    } else {
                        Object zzf2 = zzmx.zzf(obj, j6);
                        if (zzf2 instanceof zzjd) {
                            zzA6 = zzjl.zzA(i9 << 3);
                            zzd = ((zzjd) zzf2).zzd();
                            zzA7 = zzjl.zzA(zzd);
                            i6 = zzA6 + zzA7 + zzd;
                            i7 += i6;
                            break;
                        } else {
                            zzA4 = zzjl.zzA(i9 << 3);
                            zzv = zzjl.zzy((String) zzf2);
                            i6 = zzA4 + zzv;
                            i7 += i6;
                        }
                    }
                case 60:
                    if (zzR(obj, i9, i8)) {
                        zzo = zzly.zzo(i9, zzmx.zzf(obj, j6), zzE(i8));
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i9, i8)) {
                        zzjd zzjdVar2 = (zzjd) zzmx.zzf(obj, j6);
                        zzA6 = zzjl.zzA(i9 << 3);
                        zzd = zzjdVar2.zzd();
                        zzA7 = zzjl.zzA(zzd);
                        i6 = zzA6 + zzA7 + zzd;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i9, i8)) {
                        int zzr2 = zzr(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzA(zzr2);
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i9, i8)) {
                        int zzr3 = zzr(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzv(zzr3);
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i9, i8)) {
                        zzA2 = zzjl.zzA(i9 << 3);
                        zzo = zzA2 + 4;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i9, i8)) {
                        zzA = zzjl.zzA(i9 << 3);
                        zzo = zzA + 8;
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i9, i8)) {
                        int zzr4 = zzr(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzA((zzr4 >> 31) ^ (zzr4 + zzr4));
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i9, i8)) {
                        long zzC3 = zzC(obj, j6);
                        zzA4 = zzjl.zzA(i9 << 3);
                        zzv = zzjl.zzB((zzC3 >> 63) ^ (zzC3 + zzC3));
                        i6 = zzA4 + zzv;
                        i7 += i6;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i9, i8)) {
                        zzo = zzjl.zzu(i9, (zzll) zzmx.zzf(obj, j6), zzE(i8));
                        i7 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzmn zzmnVar = this.zzn;
        return i7 + zzmnVar.zza(zzmnVar.zzc(obj));
    }

    private static int zzr(Object obj, long j6) {
        return ((Integer) zzmx.zzf(obj, j6)).intValue();
    }

    private final int zzs(Object obj, byte[] bArr, int i6, int i7, int i8, long j6, zziq zziqVar) {
        Unsafe unsafe = zzb;
        Object zzF = zzF(i8);
        Object object = unsafe.getObject(obj, j6);
        if (!((zzlf) object).zze()) {
            zzlf zzb2 = zzlf.zza().zzb();
            zzlg.zzb(zzb2, object);
            unsafe.putObject(obj, j6, zzb2);
        }
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x001d. Please report as an issue. */
    private final int zzt(Object obj, byte[] bArr, int i6, int i7, int i8, int i9, int i10, int i11, int i12, long j6, int i13, zziq zziqVar) {
        Object object;
        Unsafe unsafe = zzb;
        long j7 = this.zzc[i13 + 2] & 1048575;
        switch (i12) {
            case 51:
                if (i10 != 1) {
                    return i6;
                }
                unsafe.putObject(obj, j6, Double.valueOf(Double.longBitsToDouble(zzir.zzn(bArr, i6))));
                unsafe.putInt(obj, j7, i9);
                return i6 + 8;
            case 52:
                if (i10 != 5) {
                    return i6;
                }
                unsafe.putObject(obj, j6, Float.valueOf(Float.intBitsToFloat(zzir.zzb(bArr, i6))));
                unsafe.putInt(obj, j7, i9);
                return i6 + 4;
            case 53:
            case 54:
                if (i10 != 0) {
                    return i6;
                }
                int zzm = zzir.zzm(bArr, i6, zziqVar);
                unsafe.putObject(obj, j6, Long.valueOf(zziqVar.zzb));
                unsafe.putInt(obj, j7, i9);
                return zzm;
            case 55:
            case 62:
                if (i10 != 0) {
                    return i6;
                }
                int zzj = zzir.zzj(bArr, i6, zziqVar);
                unsafe.putObject(obj, j6, Integer.valueOf(zziqVar.zza));
                unsafe.putInt(obj, j7, i9);
                return zzj;
            case 56:
            case 65:
                if (i10 != 1) {
                    return i6;
                }
                unsafe.putObject(obj, j6, Long.valueOf(zzir.zzn(bArr, i6)));
                unsafe.putInt(obj, j7, i9);
                return i6 + 8;
            case 57:
            case 64:
                if (i10 != 5) {
                    return i6;
                }
                unsafe.putObject(obj, j6, Integer.valueOf(zzir.zzb(bArr, i6)));
                unsafe.putInt(obj, j7, i9);
                return i6 + 4;
            case 58:
                if (i10 != 0) {
                    return i6;
                }
                int zzm2 = zzir.zzm(bArr, i6, zziqVar);
                unsafe.putObject(obj, j6, Boolean.valueOf(zziqVar.zzb != 0));
                unsafe.putInt(obj, j7, i9);
                return zzm2;
            case 59:
                if (i10 != 2) {
                    return i6;
                }
                int zzj2 = zzir.zzj(bArr, i6, zziqVar);
                int i14 = zziqVar.zza;
                if (i14 == 0) {
                    unsafe.putObject(obj, j6, "");
                } else {
                    if ((i11 & 536870912) != 0 && !zznc.zzf(bArr, zzj2, zzj2 + i14)) {
                        throw zzko.zzc();
                    }
                    unsafe.putObject(obj, j6, new String(bArr, zzj2, i14, zzkm.zzb));
                    zzj2 += i14;
                }
                unsafe.putInt(obj, j7, i9);
                return zzj2;
            case 60:
                if (i10 != 2) {
                    return i6;
                }
                int zzd = zzir.zzd(zzE(i13), bArr, i6, i7, zziqVar);
                object = unsafe.getInt(obj, j7) == i9 ? unsafe.getObject(obj, j6) : null;
                if (object == null) {
                    unsafe.putObject(obj, j6, zziqVar.zzc);
                } else {
                    unsafe.putObject(obj, j6, zzkm.zzg(object, zziqVar.zzc));
                }
                unsafe.putInt(obj, j7, i9);
                return zzd;
            case 61:
                if (i10 != 2) {
                    return i6;
                }
                int zza2 = zzir.zza(bArr, i6, zziqVar);
                unsafe.putObject(obj, j6, zziqVar.zzc);
                unsafe.putInt(obj, j7, i9);
                return zza2;
            case 63:
                if (i10 != 0) {
                    return i6;
                }
                int zzj3 = zzir.zzj(bArr, i6, zziqVar);
                int i15 = zziqVar.zza;
                zzki zzD = zzD(i13);
                if (zzD != null && !zzD.zza(i15)) {
                    zzd(obj).zzh(i8, Long.valueOf(i15));
                    return zzj3;
                }
                unsafe.putObject(obj, j6, Integer.valueOf(i15));
                unsafe.putInt(obj, j7, i9);
                return zzj3;
            case 66:
                if (i10 != 0) {
                    return i6;
                }
                int zzj4 = zzir.zzj(bArr, i6, zziqVar);
                unsafe.putObject(obj, j6, Integer.valueOf(zzjh.zzb(zziqVar.zza)));
                unsafe.putInt(obj, j7, i9);
                return zzj4;
            case 67:
                if (i10 != 0) {
                    return i6;
                }
                int zzm3 = zzir.zzm(bArr, i6, zziqVar);
                unsafe.putObject(obj, j6, Long.valueOf(zzjh.zzc(zziqVar.zzb)));
                unsafe.putInt(obj, j7, i9);
                return zzm3;
            case 68:
                if (i10 == 3) {
                    int zzc = zzir.zzc(zzE(i13), bArr, i6, i7, (i8 & (-8)) | 4, zziqVar);
                    object = unsafe.getInt(obj, j7) == i9 ? unsafe.getObject(obj, j6) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j6, zziqVar.zzc);
                    } else {
                        unsafe.putObject(obj, j6, zzkm.zzg(object, zziqVar.zzc));
                    }
                    unsafe.putInt(obj, j7, i9);
                    return zzc;
                }
            default:
                return i6;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0080. Please report as an issue. */
    private final int zzu(Object obj, byte[] bArr, int i6, int i7, zziq zziqVar) {
        int zzw;
        Unsafe unsafe;
        int i8;
        int i9;
        int i10;
        int i11;
        Object obj2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z6;
        zzlo<T> zzloVar = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i19 = i7;
        zziq zziqVar2 = zziqVar;
        Unsafe unsafe2 = zzb;
        int i20 = -1;
        int i21 = i6;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        while (i21 < i19) {
            int i26 = i21 + 1;
            int i27 = bArr2[i21];
            if (i27 < 0) {
                i26 = zzir.zzk(i27, bArr2, i26, zziqVar2);
                i27 = zziqVar2.zza;
            }
            int i28 = i26;
            int i29 = i27 >>> 3;
            int i30 = i27 & 7;
            if (i29 > i22) {
                zzw = zzloVar.zzx(i29, i23 / 3);
            } else {
                zzw = zzloVar.zzw(i29);
            }
            if (zzw == i20) {
                unsafe = unsafe2;
                i8 = i27;
                i9 = i20;
                i10 = i29;
                i11 = 0;
                obj2 = obj3;
            } else {
                int[] iArr = zzloVar.zzc;
                int i31 = iArr[zzw + 1];
                int zzA = zzA(i31);
                int i32 = i27;
                int i33 = zzw;
                long j6 = i31 & 1048575;
                if (zzA <= 17) {
                    int i34 = iArr[i33 + 2];
                    int i35 = 1 << (i34 >>> 20);
                    int i36 = i34 & 1048575;
                    if (i36 != i25) {
                        int i37 = 1048575;
                        if (i25 != 1048575) {
                            unsafe2.putInt(obj3, i25, i24);
                            i37 = 1048575;
                        }
                        if (i36 != i37) {
                            i24 = unsafe2.getInt(obj3, i36);
                        }
                        i25 = i36;
                    }
                    switch (zzA) {
                        case 0:
                            i18 = i33;
                            if (i30 == 1) {
                                zzmx.zzo(obj3, j6, Double.longBitsToDouble(zzir.zzn(bArr2, i28)));
                                i21 = i28 + 8;
                                i24 |= i35;
                                i19 = i7;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 1:
                            i18 = i33;
                            if (i30 == 5) {
                                zzmx.zzp(obj3, j6, Float.intBitsToFloat(zzir.zzb(bArr2, i28)));
                                i21 = i28 + 4;
                                i24 |= i35;
                                i19 = i7;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 2:
                        case 3:
                            i18 = i33;
                            if (i30 == 0) {
                                int zzm = zzir.zzm(bArr2, i28, zziqVar2);
                                Unsafe unsafe3 = unsafe2;
                                Object obj4 = obj3;
                                unsafe3.putLong(obj4, j6, zziqVar2.zzb);
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i24 |= i35;
                                i21 = zzm;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                i19 = i7;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 4:
                        case 11:
                            i18 = i33;
                            if (i30 == 0) {
                                int zzj = zzir.zzj(bArr2, i28, zziqVar2);
                                unsafe2.putInt(obj3, j6, zziqVar2.zza);
                                i24 |= i35;
                                i19 = i7;
                                i21 = zzj;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 5:
                        case 14:
                            i18 = i33;
                            if (i30 == 1) {
                                Unsafe unsafe4 = unsafe2;
                                Object obj5 = obj3;
                                unsafe4.putLong(obj5, j6, zzir.zzn(bArr2, i28));
                                unsafe2 = unsafe4;
                                obj3 = obj5;
                                i21 = i28 + 8;
                                i24 |= i35;
                                i19 = i7;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 6:
                        case 13:
                            i18 = i33;
                            if (i30 == 5) {
                                unsafe2.putInt(obj3, j6, zzir.zzb(bArr2, i28));
                                i21 = i28 + 4;
                                i24 |= i35;
                                i19 = i7;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 7:
                            i18 = i33;
                            if (i30 == 0) {
                                i21 = zzir.zzm(bArr2, i28, zziqVar2);
                                if (zziqVar2.zzb != 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                zzmx.zzm(obj3, j6, z6);
                                i24 |= i35;
                                i19 = i7;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 8:
                            i18 = i33;
                            if (i30 == 2) {
                                if ((536870912 & i31) == 0) {
                                    i21 = zzir.zzg(bArr2, i28, zziqVar2);
                                } else {
                                    i21 = zzir.zzh(bArr2, i28, zziqVar2);
                                }
                                unsafe2.putObject(obj3, j6, zziqVar2.zzc);
                                i24 |= i35;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 9:
                            i18 = i33;
                            if (i30 == 2) {
                                i21 = zzir.zzd(zzloVar.zzE(i18), bArr2, i28, i19, zziqVar2);
                                Object object = unsafe2.getObject(obj3, j6);
                                if (object == null) {
                                    unsafe2.putObject(obj3, j6, zziqVar2.zzc);
                                } else {
                                    unsafe2.putObject(obj3, j6, zzkm.zzg(object, zziqVar2.zzc));
                                }
                                i24 |= i35;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 10:
                            i18 = i33;
                            if (i30 == 2) {
                                i21 = zzir.zza(bArr2, i28, zziqVar2);
                                unsafe2.putObject(obj3, j6, zziqVar2.zzc);
                                i24 |= i35;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 12:
                            i18 = i33;
                            if (i30 == 0) {
                                i21 = zzir.zzj(bArr2, i28, zziqVar2);
                                unsafe2.putInt(obj3, j6, zziqVar2.zza);
                                i24 |= i35;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 15:
                            i18 = i33;
                            if (i30 == 0) {
                                i21 = zzir.zzj(bArr2, i28, zziqVar2);
                                unsafe2.putInt(obj3, j6, zzjh.zzb(zziqVar2.zza));
                                i24 |= i35;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            } else {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            }
                        case 16:
                            if (i30 != 0) {
                                i18 = i33;
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i10 = i29;
                                i11 = i18;
                                i9 = -1;
                                i8 = i32;
                                break;
                            } else {
                                int zzm2 = zzir.zzm(bArr2, i28, zziqVar2);
                                Unsafe unsafe5 = unsafe2;
                                Object obj6 = obj3;
                                i18 = i33;
                                unsafe5.putLong(obj6, j6, zzjh.zzc(zziqVar2.zzb));
                                unsafe2 = unsafe5;
                                obj3 = obj6;
                                i24 |= i35;
                                i21 = zzm2;
                                i22 = i29;
                                i23 = i18;
                                i20 = -1;
                                break;
                            }
                        default:
                            i18 = i33;
                            obj2 = obj3;
                            unsafe = unsafe2;
                            i10 = i29;
                            i11 = i18;
                            i9 = -1;
                            i8 = i32;
                            break;
                    }
                } else {
                    i11 = i33;
                    if (zzA == 27) {
                        if (i30 == 2) {
                            zzkl zzklVar = (zzkl) unsafe2.getObject(obj3, j6);
                            if (!zzklVar.zzc()) {
                                int size = zzklVar.size();
                                if (size == 0) {
                                    i17 = 10;
                                } else {
                                    i17 = size + size;
                                }
                                zzklVar = zzklVar.zzd(i17);
                                unsafe2.putObject(obj3, j6, zzklVar);
                            }
                            int zze = zzir.zze(zzloVar.zzE(i11), i32, bArr2, i28, i7, zzklVar, zziqVar2);
                            bArr2 = bArr;
                            zziqVar2 = zziqVar;
                            i21 = zze;
                            i23 = i11;
                            unsafe2 = unsafe2;
                            i22 = i29;
                            i20 = -1;
                            obj3 = obj;
                            i19 = i7;
                        } else {
                            i12 = i28;
                            i15 = i25;
                            i13 = i24;
                            unsafe = unsafe2;
                            i16 = i29;
                            i9 = -1;
                            i14 = i32;
                            obj2 = obj;
                            i28 = i12;
                            i10 = i16;
                            i8 = i14;
                        }
                    } else {
                        i12 = i28;
                        Unsafe unsafe6 = unsafe2;
                        if (zzA <= 49) {
                            i13 = i24;
                            unsafe = unsafe6;
                            i9 = -1;
                            i15 = i25;
                            int zzv = zzloVar.zzv(obj, bArr, i12, i7, i32, i29, i30, i11, i31, zzA, j6, zziqVar);
                            i14 = i32;
                            i16 = i29;
                            if (zzv != i12) {
                                zzloVar = this;
                                obj3 = obj;
                                zziqVar2 = zziqVar;
                                i21 = zzv;
                                i23 = i11;
                                i22 = i16;
                                i25 = i15;
                                i20 = i9;
                                i24 = i13;
                                unsafe2 = unsafe;
                                bArr2 = bArr;
                                i19 = i7;
                            } else {
                                obj2 = obj;
                                i28 = zzv;
                                i10 = i16;
                                i8 = i14;
                            }
                        } else {
                            i13 = i24;
                            unsafe = unsafe6;
                            i9 = -1;
                            i14 = i32;
                            i15 = i25;
                            i16 = i29;
                            if (zzA == 50) {
                                if (i30 == 2) {
                                    int zzs = zzs(obj, bArr, i12, i7, i11, j6, zziqVar);
                                    i11 = i11;
                                    if (zzs != i12) {
                                        zzloVar = this;
                                        obj3 = obj;
                                        bArr2 = bArr;
                                        zziqVar2 = zziqVar;
                                        i21 = zzs;
                                        i23 = i11;
                                        i22 = i16;
                                        i25 = i15;
                                        i20 = -1;
                                        i24 = i13;
                                        unsafe2 = unsafe;
                                        i19 = i7;
                                    } else {
                                        obj2 = obj;
                                        i28 = zzs;
                                        i10 = i16;
                                        i8 = i14;
                                    }
                                } else {
                                    i11 = i11;
                                    obj2 = obj;
                                    i28 = i12;
                                    i10 = i16;
                                    i8 = i14;
                                }
                            } else {
                                i10 = i16;
                                int zzt = zzt(obj, bArr, i12, i7, i14, i10, i30, i31, zzA, j6, i11, zziqVar);
                                obj2 = obj;
                                i8 = i14;
                                i11 = i11;
                                if (zzt != i12) {
                                    zzloVar = this;
                                    zziqVar2 = zziqVar;
                                    i22 = i10;
                                    i21 = zzt;
                                    i23 = i11;
                                    obj3 = obj2;
                                    i25 = i15;
                                    i20 = i9;
                                    i24 = i13;
                                    unsafe2 = unsafe;
                                    bArr2 = bArr;
                                    i19 = i7;
                                } else {
                                    i28 = zzt;
                                }
                            }
                        }
                    }
                    i25 = i15;
                    i24 = i13;
                }
            }
            int zzi = zzir.zzi(i8, bArr, i28, i7, zzd(obj2), zziqVar);
            bArr2 = bArr;
            zziqVar2 = zziqVar;
            i22 = i10;
            i23 = i11;
            obj3 = obj2;
            i20 = i9;
            unsafe2 = unsafe;
            i19 = i7;
            i21 = zzi;
            zzloVar = this;
        }
        Object obj7 = obj3;
        Unsafe unsafe7 = unsafe2;
        int i38 = i19;
        int i39 = i25;
        int i40 = i24;
        if (i39 != 1048575) {
            unsafe7.putInt(obj7, i39, i40);
        }
        if (i21 == i38) {
            return i21;
        }
        throw zzko.zze();
    }

    private final int zzv(Object obj, byte[] bArr, int i6, int i7, int i8, int i9, int i10, int i11, long j6, int i12, long j7, zziq zziqVar) {
        int zzl;
        Unsafe unsafe = zzb;
        zzkl zzklVar = (zzkl) unsafe.getObject(obj, j7);
        if (!zzklVar.zzc()) {
            int size = zzklVar.size();
            zzklVar = zzklVar.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j7, zzklVar);
        }
        zzkl zzklVar2 = zzklVar;
        switch (i12) {
            case 18:
            case 35:
                if (i10 == 2) {
                    zzjn zzjnVar = (zzjn) zzklVar2;
                    int zzj = zzir.zzj(bArr, i6, zziqVar);
                    int i13 = zziqVar.zza + zzj;
                    while (zzj < i13) {
                        zzjnVar.zze(Double.longBitsToDouble(zzir.zzn(bArr, zzj)));
                        zzj += 8;
                    }
                    if (zzj == i13) {
                        return zzj;
                    }
                    throw zzko.zzf();
                }
                if (i10 == 1) {
                    zzjn zzjnVar2 = (zzjn) zzklVar2;
                    zzjnVar2.zze(Double.longBitsToDouble(zzir.zzn(bArr, i6)));
                    int i14 = i6 + 8;
                    while (i14 < i7) {
                        int zzj2 = zzir.zzj(bArr, i14, zziqVar);
                        if (i8 != zziqVar.zza) {
                            return i14;
                        }
                        zzjnVar2.zze(Double.longBitsToDouble(zzir.zzn(bArr, zzj2)));
                        i14 = zzj2 + 8;
                    }
                    return i14;
                }
                return i6;
            case 19:
            case 36:
                if (i10 == 2) {
                    zzjx zzjxVar = (zzjx) zzklVar2;
                    int zzj3 = zzir.zzj(bArr, i6, zziqVar);
                    int i15 = zziqVar.zza + zzj3;
                    while (zzj3 < i15) {
                        zzjxVar.zze(Float.intBitsToFloat(zzir.zzb(bArr, zzj3)));
                        zzj3 += 4;
                    }
                    if (zzj3 == i15) {
                        return zzj3;
                    }
                    throw zzko.zzf();
                }
                if (i10 == 5) {
                    zzjx zzjxVar2 = (zzjx) zzklVar2;
                    zzjxVar2.zze(Float.intBitsToFloat(zzir.zzb(bArr, i6)));
                    int i16 = i6 + 4;
                    while (i16 < i7) {
                        int zzj4 = zzir.zzj(bArr, i16, zziqVar);
                        if (i8 != zziqVar.zza) {
                            return i16;
                        }
                        zzjxVar2.zze(Float.intBitsToFloat(zzir.zzb(bArr, zzj4)));
                        i16 = zzj4 + 4;
                    }
                    return i16;
                }
                return i6;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i10 == 2) {
                    zzla zzlaVar = (zzla) zzklVar2;
                    int zzj5 = zzir.zzj(bArr, i6, zziqVar);
                    int i17 = zziqVar.zza + zzj5;
                    while (zzj5 < i17) {
                        zzj5 = zzir.zzm(bArr, zzj5, zziqVar);
                        zzlaVar.zzg(zziqVar.zzb);
                    }
                    if (zzj5 == i17) {
                        return zzj5;
                    }
                    throw zzko.zzf();
                }
                if (i10 == 0) {
                    zzla zzlaVar2 = (zzla) zzklVar2;
                    int zzm = zzir.zzm(bArr, i6, zziqVar);
                    zzlaVar2.zzg(zziqVar.zzb);
                    while (zzm < i7) {
                        int zzj6 = zzir.zzj(bArr, zzm, zziqVar);
                        if (i8 != zziqVar.zza) {
                            return zzm;
                        }
                        zzm = zzir.zzm(bArr, zzj6, zziqVar);
                        zzlaVar2.zzg(zziqVar.zzb);
                    }
                    return zzm;
                }
                return i6;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i10 == 2) {
                    return zzir.zzf(bArr, i6, zzklVar2, zziqVar);
                }
                if (i10 == 0) {
                    return zzir.zzl(i8, bArr, i6, i7, zzklVar2, zziqVar);
                }
                return i6;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i10 == 2) {
                    zzla zzlaVar3 = (zzla) zzklVar2;
                    int zzj7 = zzir.zzj(bArr, i6, zziqVar);
                    int i18 = zziqVar.zza + zzj7;
                    while (zzj7 < i18) {
                        zzlaVar3.zzg(zzir.zzn(bArr, zzj7));
                        zzj7 += 8;
                    }
                    if (zzj7 == i18) {
                        return zzj7;
                    }
                    throw zzko.zzf();
                }
                if (i10 == 1) {
                    zzla zzlaVar4 = (zzla) zzklVar2;
                    zzlaVar4.zzg(zzir.zzn(bArr, i6));
                    int i19 = i6 + 8;
                    while (i19 < i7) {
                        int zzj8 = zzir.zzj(bArr, i19, zziqVar);
                        if (i8 != zziqVar.zza) {
                            return i19;
                        }
                        zzlaVar4.zzg(zzir.zzn(bArr, zzj8));
                        i19 = zzj8 + 8;
                    }
                    return i19;
                }
                return i6;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i10 == 2) {
                    zzkf zzkfVar = (zzkf) zzklVar2;
                    int zzj9 = zzir.zzj(bArr, i6, zziqVar);
                    int i20 = zziqVar.zza + zzj9;
                    while (zzj9 < i20) {
                        zzkfVar.zzh(zzir.zzb(bArr, zzj9));
                        zzj9 += 4;
                    }
                    if (zzj9 == i20) {
                        return zzj9;
                    }
                    throw zzko.zzf();
                }
                if (i10 == 5) {
                    zzkf zzkfVar2 = (zzkf) zzklVar2;
                    zzkfVar2.zzh(zzir.zzb(bArr, i6));
                    int i21 = i6 + 4;
                    while (i21 < i7) {
                        int zzj10 = zzir.zzj(bArr, i21, zziqVar);
                        if (i8 != zziqVar.zza) {
                            return i21;
                        }
                        zzkfVar2.zzh(zzir.zzb(bArr, zzj10));
                        i21 = zzj10 + 4;
                    }
                    return i21;
                }
                return i6;
            case 25:
            case 42:
                if (i10 == 2) {
                    zzis zzisVar = (zzis) zzklVar2;
                    int zzj11 = zzir.zzj(bArr, i6, zziqVar);
                    int i22 = zziqVar.zza + zzj11;
                    while (zzj11 < i22) {
                        zzj11 = zzir.zzm(bArr, zzj11, zziqVar);
                        zzisVar.zze(zziqVar.zzb != 0);
                    }
                    if (zzj11 == i22) {
                        return zzj11;
                    }
                    throw zzko.zzf();
                }
                if (i10 == 0) {
                    zzis zzisVar2 = (zzis) zzklVar2;
                    int zzm2 = zzir.zzm(bArr, i6, zziqVar);
                    zzisVar2.zze(zziqVar.zzb != 0);
                    while (zzm2 < i7) {
                        int zzj12 = zzir.zzj(bArr, zzm2, zziqVar);
                        if (i8 != zziqVar.zza) {
                            return zzm2;
                        }
                        zzm2 = zzir.zzm(bArr, zzj12, zziqVar);
                        zzisVar2.zze(zziqVar.zzb != 0);
                    }
                    return zzm2;
                }
                return i6;
            case 26:
                if (i10 == 2) {
                    if ((j6 & 536870912) == 0) {
                        int zzj13 = zzir.zzj(bArr, i6, zziqVar);
                        int i23 = zziqVar.zza;
                        if (i23 < 0) {
                            throw zzko.zzd();
                        }
                        if (i23 == 0) {
                            zzklVar2.add("");
                        } else {
                            zzklVar2.add(new String(bArr, zzj13, i23, zzkm.zzb));
                            zzj13 += i23;
                        }
                        while (zzj13 < i7) {
                            int zzj14 = zzir.zzj(bArr, zzj13, zziqVar);
                            if (i8 != zziqVar.zza) {
                                return zzj13;
                            }
                            zzj13 = zzir.zzj(bArr, zzj14, zziqVar);
                            int i24 = zziqVar.zza;
                            if (i24 < 0) {
                                throw zzko.zzd();
                            }
                            if (i24 == 0) {
                                zzklVar2.add("");
                            } else {
                                zzklVar2.add(new String(bArr, zzj13, i24, zzkm.zzb));
                                zzj13 += i24;
                            }
                        }
                        return zzj13;
                    }
                    int zzj15 = zzir.zzj(bArr, i6, zziqVar);
                    int i25 = zziqVar.zza;
                    if (i25 < 0) {
                        throw zzko.zzd();
                    }
                    if (i25 == 0) {
                        zzklVar2.add("");
                    } else {
                        int i26 = zzj15 + i25;
                        if (zznc.zzf(bArr, zzj15, i26)) {
                            zzklVar2.add(new String(bArr, zzj15, i25, zzkm.zzb));
                            zzj15 = i26;
                        } else {
                            throw zzko.zzc();
                        }
                    }
                    while (zzj15 < i7) {
                        int zzj16 = zzir.zzj(bArr, zzj15, zziqVar);
                        if (i8 != zziqVar.zza) {
                            return zzj15;
                        }
                        zzj15 = zzir.zzj(bArr, zzj16, zziqVar);
                        int i27 = zziqVar.zza;
                        if (i27 < 0) {
                            throw zzko.zzd();
                        }
                        if (i27 == 0) {
                            zzklVar2.add("");
                        } else {
                            int i28 = zzj15 + i27;
                            if (zznc.zzf(bArr, zzj15, i28)) {
                                zzklVar2.add(new String(bArr, zzj15, i27, zzkm.zzb));
                                zzj15 = i28;
                            } else {
                                throw zzko.zzc();
                            }
                        }
                    }
                    return zzj15;
                }
                return i6;
            case 27:
                if (i10 == 2) {
                    return zzir.zze(zzE(i11), i8, bArr, i6, i7, zzklVar2, zziqVar);
                }
                return i6;
            case 28:
                if (i10 == 2) {
                    int zzj17 = zzir.zzj(bArr, i6, zziqVar);
                    int i29 = zziqVar.zza;
                    if (i29 >= 0) {
                        if (i29 > bArr.length - zzj17) {
                            throw zzko.zzf();
                        }
                        if (i29 == 0) {
                            zzklVar2.add(zzjd.zzb);
                        } else {
                            zzklVar2.add(zzjd.zzl(bArr, zzj17, i29));
                            zzj17 += i29;
                        }
                        while (zzj17 < i7) {
                            int zzj18 = zzir.zzj(bArr, zzj17, zziqVar);
                            if (i8 != zziqVar.zza) {
                                return zzj17;
                            }
                            zzj17 = zzir.zzj(bArr, zzj18, zziqVar);
                            int i30 = zziqVar.zza;
                            if (i30 >= 0) {
                                if (i30 > bArr.length - zzj17) {
                                    throw zzko.zzf();
                                }
                                if (i30 == 0) {
                                    zzklVar2.add(zzjd.zzb);
                                } else {
                                    zzklVar2.add(zzjd.zzl(bArr, zzj17, i30));
                                    zzj17 += i30;
                                }
                            } else {
                                throw zzko.zzd();
                            }
                        }
                        return zzj17;
                    }
                    throw zzko.zzd();
                }
                return i6;
            case 30:
            case 44:
                if (i10 != 2) {
                    if (i10 == 0) {
                        zzl = zzir.zzl(i8, bArr, i6, i7, zzklVar2, zziqVar);
                    }
                    return i6;
                }
                zzl = zzir.zzf(bArr, i6, zzklVar2, zziqVar);
                zzke zzkeVar = (zzke) obj;
                zzmo zzmoVar = zzkeVar.zzc;
                if (zzmoVar == zzmo.zzc()) {
                    zzmoVar = null;
                }
                Object zzC = zzly.zzC(i9, zzklVar2, zzD(i11), zzmoVar, this.zzn);
                if (zzC == null) {
                    return zzl;
                }
                zzkeVar.zzc = (zzmo) zzC;
                return zzl;
            case 33:
            case 47:
                if (i10 == 2) {
                    zzkf zzkfVar3 = (zzkf) zzklVar2;
                    int zzj19 = zzir.zzj(bArr, i6, zziqVar);
                    int i31 = zziqVar.zza + zzj19;
                    while (zzj19 < i31) {
                        zzj19 = zzir.zzj(bArr, zzj19, zziqVar);
                        zzkfVar3.zzh(zzjh.zzb(zziqVar.zza));
                    }
                    if (zzj19 == i31) {
                        return zzj19;
                    }
                    throw zzko.zzf();
                }
                if (i10 == 0) {
                    zzkf zzkfVar4 = (zzkf) zzklVar2;
                    int zzj20 = zzir.zzj(bArr, i6, zziqVar);
                    zzkfVar4.zzh(zzjh.zzb(zziqVar.zza));
                    while (zzj20 < i7) {
                        int zzj21 = zzir.zzj(bArr, zzj20, zziqVar);
                        if (i8 != zziqVar.zza) {
                            return zzj20;
                        }
                        zzj20 = zzir.zzj(bArr, zzj21, zziqVar);
                        zzkfVar4.zzh(zzjh.zzb(zziqVar.zza));
                    }
                    return zzj20;
                }
                return i6;
            case 34:
            case 48:
                if (i10 == 2) {
                    zzla zzlaVar5 = (zzla) zzklVar2;
                    int zzj22 = zzir.zzj(bArr, i6, zziqVar);
                    int i32 = zziqVar.zza + zzj22;
                    while (zzj22 < i32) {
                        zzj22 = zzir.zzm(bArr, zzj22, zziqVar);
                        zzlaVar5.zzg(zzjh.zzc(zziqVar.zzb));
                    }
                    if (zzj22 == i32) {
                        return zzj22;
                    }
                    throw zzko.zzf();
                }
                if (i10 == 0) {
                    zzla zzlaVar6 = (zzla) zzklVar2;
                    int zzm3 = zzir.zzm(bArr, i6, zziqVar);
                    zzlaVar6.zzg(zzjh.zzc(zziqVar.zzb));
                    while (zzm3 < i7) {
                        int zzj23 = zzir.zzj(bArr, zzm3, zziqVar);
                        if (i8 != zziqVar.zza) {
                            return zzm3;
                        }
                        zzm3 = zzir.zzm(bArr, zzj23, zziqVar);
                        zzlaVar6.zzg(zzjh.zzc(zziqVar.zzb));
                    }
                    return zzm3;
                }
                return i6;
            default:
                if (i10 == 3) {
                    zzlw zzE = zzE(i11);
                    int i33 = (i8 & (-8)) | 4;
                    int zzc = zzir.zzc(zzE, bArr, i6, i7, i33, zziqVar);
                    zzlw zzlwVar = zzE;
                    zziq zziqVar2 = zziqVar;
                    zzklVar2.add(zziqVar2.zzc);
                    while (zzc < i7) {
                        int zzj24 = zzir.zzj(bArr, zzc, zziqVar2);
                        if (i8 != zziqVar2.zza) {
                            return zzc;
                        }
                        zzlw zzlwVar2 = zzlwVar;
                        zziq zziqVar3 = zziqVar2;
                        zzc = zzir.zzc(zzlwVar2, bArr, zzj24, i7, i33, zziqVar3);
                        zzklVar2.add(zziqVar3.zzc);
                        zzlwVar = zzlwVar2;
                        zziqVar2 = zziqVar3;
                    }
                    return zzc;
                }
                return i6;
        }
    }

    private final int zzw(int i6) {
        if (i6 >= this.zze && i6 <= this.zzf) {
            return zzz(i6, 0);
        }
        return -1;
    }

    private final int zzx(int i6, int i7) {
        if (i6 >= this.zze && i6 <= this.zzf) {
            return zzz(i6, i7);
        }
        return -1;
    }

    private final int zzy(int i6) {
        return this.zzc[i6 + 2];
    }

    private final int zzz(int i6, int i7) {
        int length = (this.zzc.length / 3) - 1;
        while (i7 <= length) {
            int i8 = (length + i7) >>> 1;
            int i9 = i8 * 3;
            int i10 = this.zzc[i9];
            if (i6 == i10) {
                return i9;
            }
            if (i6 < i10) {
                length = i8 - 1;
            } else {
                i7 = i8 + 1;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final int zza(Object obj) {
        if (this.zzi) {
            return zzq(obj);
        }
        return zzp(obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001a. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzlw
    public final int zzb(Object obj) {
        int i6;
        int zzc;
        int length = this.zzc.length;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8 += 3) {
            int zzB = zzB(i8);
            int i9 = this.zzc[i8];
            long j6 = 1048575 & zzB;
            int i10 = 37;
            switch (zzA(zzB)) {
                case 0:
                    i6 = i7 * 53;
                    zzc = zzkm.zzc(Double.doubleToLongBits(zzmx.zza(obj, j6)));
                    i7 = i6 + zzc;
                    break;
                case 1:
                    i6 = i7 * 53;
                    zzc = Float.floatToIntBits(zzmx.zzb(obj, j6));
                    i7 = i6 + zzc;
                    break;
                case 2:
                    i6 = i7 * 53;
                    zzc = zzkm.zzc(zzmx.zzd(obj, j6));
                    i7 = i6 + zzc;
                    break;
                case 3:
                    i6 = i7 * 53;
                    zzc = zzkm.zzc(zzmx.zzd(obj, j6));
                    i7 = i6 + zzc;
                    break;
                case 4:
                    i6 = i7 * 53;
                    zzc = zzmx.zzc(obj, j6);
                    i7 = i6 + zzc;
                    break;
                case 5:
                    i6 = i7 * 53;
                    zzc = zzkm.zzc(zzmx.zzd(obj, j6));
                    i7 = i6 + zzc;
                    break;
                case 6:
                    i6 = i7 * 53;
                    zzc = zzmx.zzc(obj, j6);
                    i7 = i6 + zzc;
                    break;
                case 7:
                    i6 = i7 * 53;
                    zzc = zzkm.zza(zzmx.zzw(obj, j6));
                    i7 = i6 + zzc;
                    break;
                case 8:
                    i6 = i7 * 53;
                    zzc = ((String) zzmx.zzf(obj, j6)).hashCode();
                    i7 = i6 + zzc;
                    break;
                case 9:
                    Object zzf = zzmx.zzf(obj, j6);
                    if (zzf != null) {
                        i10 = zzf.hashCode();
                    }
                    i7 = (i7 * 53) + i10;
                    break;
                case 10:
                    i6 = i7 * 53;
                    zzc = zzmx.zzf(obj, j6).hashCode();
                    i7 = i6 + zzc;
                    break;
                case 11:
                    i6 = i7 * 53;
                    zzc = zzmx.zzc(obj, j6);
                    i7 = i6 + zzc;
                    break;
                case 12:
                    i6 = i7 * 53;
                    zzc = zzmx.zzc(obj, j6);
                    i7 = i6 + zzc;
                    break;
                case 13:
                    i6 = i7 * 53;
                    zzc = zzmx.zzc(obj, j6);
                    i7 = i6 + zzc;
                    break;
                case 14:
                    i6 = i7 * 53;
                    zzc = zzkm.zzc(zzmx.zzd(obj, j6));
                    i7 = i6 + zzc;
                    break;
                case 15:
                    i6 = i7 * 53;
                    zzc = zzmx.zzc(obj, j6);
                    i7 = i6 + zzc;
                    break;
                case 16:
                    i6 = i7 * 53;
                    zzc = zzkm.zzc(zzmx.zzd(obj, j6));
                    i7 = i6 + zzc;
                    break;
                case 17:
                    Object zzf2 = zzmx.zzf(obj, j6);
                    if (zzf2 != null) {
                        i10 = zzf2.hashCode();
                    }
                    i7 = (i7 * 53) + i10;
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
                    i6 = i7 * 53;
                    zzc = zzmx.zzf(obj, j6).hashCode();
                    i7 = i6 + zzc;
                    break;
                case 50:
                    i6 = i7 * 53;
                    zzc = zzmx.zzf(obj, j6).hashCode();
                    i7 = i6 + zzc;
                    break;
                case 51:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzkm.zzc(Double.doubleToLongBits(zzn(obj, j6)));
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = Float.floatToIntBits(zzo(obj, j6));
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzkm.zzc(zzC(obj, j6));
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzkm.zzc(zzC(obj, j6));
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzr(obj, j6);
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzkm.zzc(zzC(obj, j6));
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzr(obj, j6);
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzkm.zza(zzS(obj, j6));
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = ((String) zzmx.zzf(obj, j6)).hashCode();
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzmx.zzf(obj, j6).hashCode();
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzmx.zzf(obj, j6).hashCode();
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzr(obj, j6);
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzr(obj, j6);
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzr(obj, j6);
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzkm.zzc(zzC(obj, j6));
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzr(obj, j6);
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzkm.zzc(zzC(obj, j6));
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i9, i8)) {
                        i6 = i7 * 53;
                        zzc = zzmx.zzf(obj, j6).hashCode();
                        i7 = i6 + zzc;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i7 * 53) + this.zzn.zzc(obj).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzo.zza(obj);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x04a0, code lost:
    
        if (r11 == r15) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x04a2, code lost:
    
        r20.putInt(r9, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x04a8, code lost:
    
        r0 = r8.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x04ac, code lost:
    
        if (r0 >= r8.zzl) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x04ae, code lost:
    
        r1 = r8.zzj[r0];
        r2 = r8.zzc[r1];
        r2 = com.google.android.gms.internal.measurement.zzmx.zzf(r9, r8.zzB(r1) & r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x04c0, code lost:
    
        if (r2 != null) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x04c7, code lost:
    
        if (r8.zzD(r1) != null) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x04cc, code lost:
    
        r2 = (com.google.android.gms.internal.measurement.zzlf) r2;
        r0 = (com.google.android.gms.internal.measurement.zzle) r8.zzF(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x04d4, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x04c9, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x04d5, code lost:
    
        if (r7 != 0) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x04d7, code lost:
    
        if (r3 != r4) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x04de, code lost:
    
        throw com.google.android.gms.internal.measurement.zzko.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x04e3, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x04df, code lost:
    
        if (r3 > r4) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x04e1, code lost:
    
        if (r6 != r7) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x04e8, code lost:
    
        throw com.google.android.gms.internal.measurement.zzko.zze();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:117:0x0088. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzc(Object obj, byte[] bArr, int i6, int i7, int i8, zziq zziqVar) {
        int i9;
        Object obj2;
        Unsafe unsafe;
        int i10;
        zzlo<T> zzloVar;
        int zzw;
        int i11;
        int i12;
        int zzi;
        zzjq zzjqVar;
        int i13;
        int i14;
        int i15;
        int i16;
        zziq zziqVar2;
        Unsafe unsafe2;
        int i17;
        int i18;
        byte[] bArr2;
        int i19;
        int zzh;
        int i20;
        byte[] bArr3;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        zzlo<T> zzloVar2 = this;
        Object obj3 = obj;
        byte[] bArr4 = bArr;
        int i27 = i7;
        zziq zziqVar3 = zziqVar;
        Unsafe unsafe3 = zzb;
        int i28 = i6;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = -1;
        int i33 = 1048575;
        while (true) {
            if (i28 < i27) {
                int i34 = i28 + 1;
                int i35 = bArr4[i28];
                if (i35 < 0) {
                    i34 = zzir.zzk(i35, bArr4, i34, zziqVar3);
                    i35 = zziqVar3.zza;
                }
                int i36 = i35;
                int i37 = i34;
                int i38 = i36 >>> 3;
                int i39 = i36 & 7;
                if (i38 > i32) {
                    zzw = zzloVar2.zzx(i38, i31 / 3);
                } else {
                    zzw = zzloVar2.zzw(i38);
                }
                i31 = zzw;
                if (i31 == -1) {
                    obj2 = obj3;
                    i11 = i37;
                    unsafe = unsafe3;
                    i31 = 0;
                    i10 = 1048575;
                    i9 = i8;
                    zzloVar = zzloVar2;
                    i12 = i36;
                } else {
                    int[] iArr = zzloVar2.zzc;
                    int i40 = iArr[i31 + 1];
                    int zzA = zzA(i40);
                    int i41 = i36;
                    long j6 = i40 & 1048575;
                    if (zzA <= 17) {
                        int i42 = iArr[i31 + 2];
                        int i43 = 1 << (i42 >>> 20);
                        int i44 = i42 & 1048575;
                        if (i44 != i33) {
                            i13 = 1048575;
                            if (i33 != 1048575) {
                                unsafe3.putInt(obj3, i33, i30);
                            }
                            i33 = i44;
                            i30 = unsafe3.getInt(obj3, i44);
                        } else {
                            i13 = 1048575;
                        }
                        switch (zzA) {
                            case 0:
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i17 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr2 = bArr;
                                if (i39 != 1) {
                                    int i45 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i45;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    zzmx.zzo(obj3, j6, Double.longBitsToDouble(zzir.zzn(bArr2, i17)));
                                    i28 = i17 + 8;
                                    i30 |= i43;
                                    bArr4 = bArr2;
                                    i29 = i18;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i7;
                                    break;
                                }
                            case 1:
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i17 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr2 = bArr;
                                if (i39 != 5) {
                                    int i452 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i452;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    zzmx.zzp(obj3, j6, Float.intBitsToFloat(zzir.zzb(bArr2, i17)));
                                    i28 = i17 + 4;
                                    i30 |= i43;
                                    bArr4 = bArr2;
                                    i29 = i18;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i7;
                                    break;
                                }
                            case 2:
                            case 3:
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i17 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                if (i39 != 0) {
                                    int i4522 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i4522;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    int zzm = zzir.zzm(bArr, i17, zziqVar2);
                                    unsafe2.putLong(obj, j6, zziqVar2.zzb);
                                    unsafe2 = unsafe2;
                                    obj3 = obj;
                                    i30 |= i43;
                                    bArr4 = bArr;
                                    i29 = i18;
                                    i28 = zzm;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i7;
                                    break;
                                }
                            case 4:
                            case 11:
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i17 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr2 = bArr;
                                if (i39 != 0) {
                                    int i45222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i45222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    i28 = zzir.zzj(bArr2, i17, zziqVar2);
                                    unsafe2.putInt(obj3, j6, zziqVar2.zza);
                                    i30 |= i43;
                                    bArr4 = bArr2;
                                    i29 = i18;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i7;
                                    break;
                                }
                            case 5:
                            case 14:
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i19 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr2 = bArr;
                                if (i39 != 1) {
                                    i17 = i19;
                                    int i452222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i452222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    i17 = i19;
                                    unsafe2.putLong(obj, j6, zzir.zzn(bArr2, i19));
                                    unsafe2 = unsafe2;
                                    obj3 = obj;
                                    i28 = i17 + 8;
                                    i30 |= i43;
                                    bArr4 = bArr2;
                                    i29 = i18;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i7;
                                    break;
                                }
                            case 6:
                            case 13:
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i19 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr2 = bArr;
                                if (i39 != 5) {
                                    i17 = i19;
                                    int i4522222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i4522222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    unsafe2.putInt(obj3, j6, zzir.zzb(bArr2, i19));
                                    i28 = i19 + 4;
                                    i30 |= i43;
                                    bArr4 = bArr2;
                                    i29 = i18;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i7;
                                    break;
                                }
                            case 7:
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i19 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr2 = bArr;
                                if (i39 != 0) {
                                    i17 = i19;
                                    int i45222222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i45222222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    i28 = zzir.zzm(bArr2, i19, zziqVar2);
                                    zzmx.zzm(obj3, j6, zziqVar2.zzb != 0);
                                    i30 |= i43;
                                    bArr4 = bArr2;
                                    i29 = i18;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i7;
                                    break;
                                }
                            case 8:
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i19 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr2 = bArr;
                                if (i39 != 2) {
                                    i17 = i19;
                                    int i452222222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i452222222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    if ((536870912 & i40) == 0) {
                                        zzh = zzir.zzg(bArr2, i19, zziqVar2);
                                    } else {
                                        zzh = zzir.zzh(bArr2, i19, zziqVar2);
                                    }
                                    i28 = zzh;
                                    unsafe2.putObject(obj3, j6, zziqVar2.zzc);
                                    i30 |= i43;
                                    bArr4 = bArr2;
                                    i29 = i18;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i7;
                                    break;
                                }
                            case 9:
                                i20 = i7;
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i19 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr3 = bArr;
                                if (i39 != 2) {
                                    i17 = i19;
                                    int i4522222222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i4522222222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    i28 = zzir.zzd(zzloVar2.zzE(i31), bArr3, i19, i20, zziqVar2);
                                    if ((i30 & i43) == 0) {
                                        unsafe2.putObject(obj3, j6, zziqVar2.zzc);
                                    } else {
                                        unsafe2.putObject(obj3, j6, zzkm.zzg(unsafe2.getObject(obj3, j6), zziqVar2.zzc));
                                    }
                                    i30 |= i43;
                                    bArr4 = bArr3;
                                    i29 = i18;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i20;
                                    break;
                                }
                            case 10:
                                i20 = i7;
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i19 = i37;
                                i18 = i41;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr3 = bArr;
                                if (i39 != 2) {
                                    i17 = i19;
                                    int i45222222222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i45222222222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    i28 = zzir.zza(bArr3, i19, zziqVar2);
                                    unsafe2.putObject(obj3, j6, zziqVar2.zzc);
                                    i30 |= i43;
                                    bArr4 = bArr3;
                                    i29 = i18;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    unsafe3 = unsafe2;
                                    i27 = i20;
                                    break;
                                }
                            case 12:
                                i20 = i7;
                                i14 = i38;
                                unsafe2 = unsafe3;
                                i19 = i37;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                bArr3 = bArr;
                                if (i39 != 0) {
                                    i18 = i41;
                                    i17 = i19;
                                    int i452222222222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i452222222222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    i28 = zzir.zzj(bArr3, i19, zziqVar2);
                                    int i46 = zziqVar2.zza;
                                    zzki zzD = zzloVar2.zzD(i31);
                                    if (zzD != null && !zzD.zza(i46)) {
                                        i18 = i41;
                                        zzd(obj3).zzh(i18, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i29 = i18;
                                        zziqVar3 = zziqVar2;
                                        i32 = i14;
                                        unsafe3 = unsafe2;
                                        i27 = i20;
                                    } else {
                                        i18 = i41;
                                        unsafe2.putInt(obj3, j6, i46);
                                        i30 |= i43;
                                        bArr4 = bArr3;
                                        i29 = i18;
                                        zziqVar3 = zziqVar2;
                                        i32 = i14;
                                        unsafe3 = unsafe2;
                                        i27 = i20;
                                        break;
                                    }
                                }
                                break;
                            case 15:
                                i21 = i7;
                                i14 = i38;
                                unsafe2 = unsafe3;
                                zziqVar2 = zziqVar;
                                i16 = i13;
                                if (i39 != 0) {
                                    i17 = i37;
                                    i18 = i41;
                                    int i4522222222222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i4522222222222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    i28 = zzir.zzj(bArr, i37, zziqVar2);
                                    unsafe2.putInt(obj3, j6, zzjh.zzb(zziqVar2.zza));
                                    i30 |= i43;
                                    unsafe3 = unsafe2;
                                    bArr4 = bArr;
                                    i27 = i21;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    i29 = i41;
                                    break;
                                }
                            case 16:
                                i21 = i7;
                                i14 = i38;
                                i15 = i37;
                                i16 = i13;
                                if (i39 != 0) {
                                    zziqVar2 = zziqVar;
                                    i17 = i15;
                                    unsafe2 = unsafe3;
                                    i18 = i41;
                                    int i45222222222222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i45222222222222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    int zzm2 = zzir.zzm(bArr, i15, zziqVar);
                                    zziqVar2 = zziqVar;
                                    Object obj4 = obj3;
                                    Unsafe unsafe4 = unsafe3;
                                    unsafe4.putLong(obj4, j6, zzjh.zzc(zziqVar.zzb));
                                    obj3 = obj4;
                                    i30 |= i43;
                                    unsafe3 = unsafe4;
                                    bArr4 = bArr;
                                    i28 = zzm2;
                                    i27 = i21;
                                    zziqVar3 = zziqVar2;
                                    i32 = i14;
                                    i29 = i41;
                                    break;
                                }
                            default:
                                if (i39 != 3) {
                                    i14 = i38;
                                    i15 = i37;
                                    i16 = i13;
                                    zziqVar2 = zziqVar;
                                    i17 = i15;
                                    unsafe2 = unsafe3;
                                    i18 = i41;
                                    int i452222222222222 = i18;
                                    zzloVar = zzloVar2;
                                    i12 = i452222222222222;
                                    i9 = i8;
                                    obj2 = obj3;
                                    zziqVar3 = zziqVar2;
                                    i11 = i17;
                                    i38 = i14;
                                    i10 = i16;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    int zzc = zzir.zzc(zzloVar2.zzE(i31), bArr, i37, i7, (i38 << 3) | 4, zziqVar);
                                    if ((i30 & i43) == 0) {
                                        unsafe3.putObject(obj3, j6, zziqVar.zzc);
                                    } else {
                                        unsafe3.putObject(obj3, j6, zzkm.zzg(unsafe3.getObject(obj3, j6), zziqVar.zzc));
                                    }
                                    i30 |= i43;
                                    zziqVar3 = zziqVar;
                                    i27 = i7;
                                    i29 = i41;
                                    i28 = zzc;
                                    bArr4 = bArr;
                                    i32 = i38;
                                    break;
                                }
                        }
                    } else {
                        Unsafe unsafe5 = unsafe3;
                        zziq zziqVar4 = zziqVar3;
                        if (zzA != 27) {
                            i41 = i41;
                            i22 = i37;
                            if (zzA <= 49) {
                                unsafe = unsafe5;
                                i10 = 1048575;
                                i23 = i33;
                                i25 = i30;
                                int zzv = zzloVar2.zzv(obj, bArr, i22, i7, i41, i38, i39, i31, i40, zzA, j6, zziqVar);
                                i24 = i38;
                                i26 = i31;
                                if (zzv != i22) {
                                    zzloVar2 = this;
                                    obj3 = obj;
                                    bArr4 = bArr;
                                    i27 = i7;
                                    zziqVar3 = zziqVar;
                                    i28 = zzv;
                                    i32 = i24;
                                    i31 = i26;
                                    i33 = i23;
                                    i30 = i25;
                                    unsafe3 = unsafe;
                                    i29 = i41;
                                } else {
                                    zzloVar = this;
                                    zziqVar3 = zziqVar;
                                    i11 = zzv;
                                    i38 = i24;
                                    i31 = i26;
                                    i33 = i23;
                                    i30 = i25;
                                    i12 = i41;
                                    obj2 = obj;
                                    i9 = i8;
                                }
                            } else {
                                unsafe = unsafe5;
                                i10 = 1048575;
                                i23 = i33;
                                i24 = i38;
                                i25 = i30;
                                i26 = i31;
                                if (zzA != 50) {
                                    i38 = i24;
                                    int zzt = zzt(obj, bArr, i22, i7, i41, i38, i39, i40, zzA, j6, i26, zziqVar);
                                    zzloVar = this;
                                    obj2 = obj;
                                    i12 = i41;
                                    zziqVar3 = zziqVar;
                                    if (zzt != i22) {
                                        bArr4 = bArr;
                                        i27 = i7;
                                        i28 = zzt;
                                        obj3 = obj2;
                                        i31 = i26;
                                        i33 = i23;
                                        i30 = i25;
                                        i32 = i38;
                                        i29 = i12;
                                        zzloVar2 = zzloVar;
                                        unsafe3 = unsafe;
                                    } else {
                                        i11 = zzt;
                                        i31 = i26;
                                        i33 = i23;
                                        i30 = i25;
                                        i9 = i8;
                                    }
                                } else if (i39 == 2) {
                                    int zzs = zzs(obj, bArr, i22, i7, i26, j6, zziqVar);
                                    if (zzs != i22) {
                                        zzloVar2 = this;
                                        obj3 = obj;
                                        bArr4 = bArr;
                                        i27 = i7;
                                        zziqVar3 = zziqVar;
                                        i28 = zzs;
                                        i32 = i24;
                                        i31 = i26;
                                        i33 = i23;
                                        i30 = i25;
                                        unsafe3 = unsafe;
                                        i29 = i41;
                                    } else {
                                        zzloVar = this;
                                        i9 = i8;
                                        zziqVar3 = zziqVar;
                                        i11 = zzs;
                                        i38 = i24;
                                        i31 = i26;
                                        i33 = i23;
                                        i30 = i25;
                                        i12 = i41;
                                        obj2 = obj;
                                    }
                                }
                            }
                        } else if (i39 == 2) {
                            zzkl zzklVar = (zzkl) unsafe5.getObject(obj3, j6);
                            if (!zzklVar.zzc()) {
                                int size = zzklVar.size();
                                zzklVar = zzklVar.zzd(size == 0 ? 10 : size + size);
                                unsafe5.putObject(obj3, j6, zzklVar);
                            }
                            int zze = zzir.zze(zzloVar2.zzE(i31), i41, bArr, i37, i7, zzklVar, zziqVar4);
                            bArr4 = bArr;
                            i27 = i7;
                            zziqVar3 = zziqVar;
                            i28 = zze;
                            unsafe3 = unsafe5;
                            i32 = i38;
                            i29 = i41;
                            obj3 = obj;
                        } else {
                            i41 = i41;
                            i23 = i33;
                            i22 = i37;
                            i24 = i38;
                            i10 = 1048575;
                            unsafe = unsafe5;
                            i25 = i30;
                            i26 = i31;
                        }
                        zzloVar = this;
                        i9 = i8;
                        zziqVar3 = zziqVar;
                        i11 = i22;
                        i38 = i24;
                        i31 = i26;
                        i33 = i23;
                        i30 = i25;
                        i12 = i41;
                        obj2 = obj;
                    }
                }
                if (i12 != i9 || i9 == 0) {
                    if (zzloVar.zzh && (zzjqVar = zziqVar3.zzd) != zzjq.zza) {
                        if (zzjqVar.zzb(zzloVar.zzg, i38) == null) {
                            zzi = zzir.zzi(i12, bArr, i11, i7, zzd(obj2), zziqVar3);
                            i27 = i7;
                        } else {
                            throw null;
                        }
                    } else {
                        zzi = zzir.zzi(i12, bArr, i11, i7, zzd(obj2), zziqVar);
                        i27 = i7;
                    }
                    i28 = zzi;
                    bArr4 = bArr;
                    zziqVar3 = zziqVar;
                    i32 = i38;
                    obj3 = obj2;
                    i29 = i12;
                    zzloVar2 = zzloVar;
                    unsafe3 = unsafe;
                } else {
                    i27 = i7;
                    i29 = i12;
                    i28 = i11;
                }
            } else {
                i9 = i8;
                obj2 = obj3;
                unsafe = unsafe3;
                i10 = 1048575;
                zzloVar = zzloVar2;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final Object zze() {
        return ((zzke) this.zzg).zzl(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final void zzf(Object obj) {
        int i6;
        int i7 = this.zzk;
        while (true) {
            i6 = this.zzl;
            if (i7 >= i6) {
                break;
            }
            long zzB = zzB(this.zzj[i7]) & 1048575;
            Object zzf = zzmx.zzf(obj, zzB);
            if (zzf != null) {
                ((zzlf) zzf).zzc();
                zzmx.zzs(obj, zzB, zzf);
            }
            i7++;
        }
        int length = this.zzj.length;
        while (i6 < length) {
            this.zzm.zza(obj, this.zzj[i6]);
            i6++;
        }
        this.zzn.zzg(obj);
        if (this.zzh) {
            this.zzo.zzb(obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final void zzg(Object obj, Object obj2) {
        obj2.getClass();
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int zzB = zzB(i6);
            long j6 = 1048575 & zzB;
            int i7 = this.zzc[i6];
            switch (zzA(zzB)) {
                case 0:
                    if (zzO(obj2, i6)) {
                        zzmx.zzo(obj, j6, zzmx.zza(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj2, i6)) {
                        zzmx.zzp(obj, j6, zzmx.zzb(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj2, i6)) {
                        zzmx.zzr(obj, j6, zzmx.zzd(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj2, i6)) {
                        zzmx.zzr(obj, j6, zzmx.zzd(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj2, i6)) {
                        zzmx.zzq(obj, j6, zzmx.zzc(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj2, i6)) {
                        zzmx.zzr(obj, j6, zzmx.zzd(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj2, i6)) {
                        zzmx.zzq(obj, j6, zzmx.zzc(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj2, i6)) {
                        zzmx.zzm(obj, j6, zzmx.zzw(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzO(obj2, i6)) {
                        zzmx.zzs(obj, j6, zzmx.zzf(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzH(obj, obj2, i6);
                    break;
                case 10:
                    if (zzO(obj2, i6)) {
                        zzmx.zzs(obj, j6, zzmx.zzf(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj2, i6)) {
                        zzmx.zzq(obj, j6, zzmx.zzc(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzO(obj2, i6)) {
                        zzmx.zzq(obj, j6, zzmx.zzc(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj2, i6)) {
                        zzmx.zzq(obj, j6, zzmx.zzc(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj2, i6)) {
                        zzmx.zzr(obj, j6, zzmx.zzd(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj2, i6)) {
                        zzmx.zzq(obj, j6, zzmx.zzc(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj2, i6)) {
                        zzmx.zzr(obj, j6, zzmx.zzd(obj2, j6));
                        zzJ(obj, i6);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzH(obj, obj2, i6);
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
                    this.zzm.zzb(obj, obj2, j6);
                    break;
                case 50:
                    zzly.zzaa(this.zzq, obj, obj2, j6);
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
                    if (zzR(obj2, i7, i6)) {
                        zzmx.zzs(obj, j6, zzmx.zzf(obj2, j6));
                        zzK(obj, i7, i6);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzI(obj, obj2, i6);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i7, i6)) {
                        zzmx.zzs(obj, j6, zzmx.zzf(obj2, j6));
                        zzK(obj, i7, i6);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzI(obj, obj2, i6);
                    break;
            }
        }
        zzly.zzF(this.zzn, obj, obj2);
        if (this.zzh) {
            zzly.zzE(this.zzo, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final void zzh(Object obj, byte[] bArr, int i6, int i7, zziq zziqVar) {
        if (this.zzi) {
            zzu(obj, bArr, i6, i7, zziqVar);
        } else {
            zzc(obj, bArr, i6, i7, 0, zziqVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final void zzi(Object obj, zznf zznfVar) {
        if (this.zzi) {
            if (!this.zzh) {
                int length = this.zzc.length;
                for (int i6 = 0; i6 < length; i6 += 3) {
                    int zzB = zzB(i6);
                    int i7 = this.zzc[i6];
                    switch (zzA(zzB)) {
                        case 0:
                            if (zzO(obj, i6)) {
                                zznfVar.zzf(i7, zzmx.zza(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if (zzO(obj, i6)) {
                                zznfVar.zzo(i7, zzmx.zzb(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if (zzO(obj, i6)) {
                                zznfVar.zzt(i7, zzmx.zzd(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if (zzO(obj, i6)) {
                                zznfVar.zzJ(i7, zzmx.zzd(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if (zzO(obj, i6)) {
                                zznfVar.zzr(i7, zzmx.zzc(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if (zzO(obj, i6)) {
                                zznfVar.zzm(i7, zzmx.zzd(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if (zzO(obj, i6)) {
                                zznfVar.zzk(i7, zzmx.zzc(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if (zzO(obj, i6)) {
                                zznfVar.zzb(i7, zzmx.zzw(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if (zzO(obj, i6)) {
                                zzT(i7, zzmx.zzf(obj, zzB & 1048575), zznfVar);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            if (zzO(obj, i6)) {
                                zznfVar.zzv(i7, zzmx.zzf(obj, zzB & 1048575), zzE(i6));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            if (zzO(obj, i6)) {
                                zznfVar.zzd(i7, (zzjd) zzmx.zzf(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            if (zzO(obj, i6)) {
                                zznfVar.zzH(i7, zzmx.zzc(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if (zzO(obj, i6)) {
                                zznfVar.zzi(i7, zzmx.zzc(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if (zzO(obj, i6)) {
                                zznfVar.zzw(i7, zzmx.zzc(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if (zzO(obj, i6)) {
                                zznfVar.zzy(i7, zzmx.zzd(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if (zzO(obj, i6)) {
                                zznfVar.zzA(i7, zzmx.zzc(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if (zzO(obj, i6)) {
                                zznfVar.zzC(i7, zzmx.zzd(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if (zzO(obj, i6)) {
                                zznfVar.zzq(i7, zzmx.zzf(obj, zzB & 1048575), zzE(i6));
                                break;
                            } else {
                                break;
                            }
                        case 18:
                            zzly.zzJ(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 19:
                            zzly.zzN(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 20:
                            zzly.zzQ(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 21:
                            zzly.zzY(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 22:
                            zzly.zzP(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 23:
                            zzly.zzM(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 24:
                            zzly.zzL(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 25:
                            zzly.zzH(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 26:
                            zzly.zzW(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar);
                            break;
                        case 27:
                            zzly.zzR(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, zzE(i6));
                            break;
                        case 28:
                            zzly.zzI(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar);
                            break;
                        case 29:
                            zzly.zzX(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 30:
                            zzly.zzK(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 31:
                            zzly.zzS(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 32:
                            zzly.zzT(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 33:
                            zzly.zzU(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 34:
                            zzly.zzV(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, false);
                            break;
                        case 35:
                            zzly.zzJ(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 36:
                            zzly.zzN(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 37:
                            zzly.zzQ(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 38:
                            zzly.zzY(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 39:
                            zzly.zzP(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 40:
                            zzly.zzM(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 41:
                            zzly.zzL(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 42:
                            zzly.zzH(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 43:
                            zzly.zzX(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 44:
                            zzly.zzK(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 45:
                            zzly.zzS(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 46:
                            zzly.zzT(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 47:
                            zzly.zzU(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 48:
                            zzly.zzV(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, true);
                            break;
                        case 49:
                            zzly.zzO(i7, (List) zzmx.zzf(obj, zzB & 1048575), zznfVar, zzE(i6));
                            break;
                        case 50:
                            zzM(zznfVar, i7, zzmx.zzf(obj, zzB & 1048575), i6);
                            break;
                        case 51:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzf(i7, zzn(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 52:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzo(i7, zzo(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzt(i7, zzC(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzJ(i7, zzC(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 55:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzr(i7, zzr(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 56:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzm(i7, zzC(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 57:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzk(i7, zzr(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 58:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzb(i7, zzS(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 59:
                            if (zzR(obj, i7, i6)) {
                                zzT(i7, zzmx.zzf(obj, zzB & 1048575), zznfVar);
                                break;
                            } else {
                                break;
                            }
                        case 60:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzv(i7, zzmx.zzf(obj, zzB & 1048575), zzE(i6));
                                break;
                            } else {
                                break;
                            }
                        case 61:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzd(i7, (zzjd) zzmx.zzf(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 62:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzH(i7, zzr(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 63:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzi(i7, zzr(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 64:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzw(i7, zzr(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 65:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzy(i7, zzC(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 66:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzA(i7, zzr(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 67:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzC(i7, zzC(obj, zzB & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 68:
                            if (zzR(obj, i7, i6)) {
                                zznfVar.zzq(i7, zzmx.zzf(obj, zzB & 1048575), zzE(i6));
                                break;
                            } else {
                                break;
                            }
                    }
                }
                zzmn zzmnVar = this.zzn;
                zzmnVar.zzi(zzmnVar.zzc(obj), zznfVar);
                return;
            }
            this.zzo.zza(obj);
            throw null;
        }
        zzL(obj, zznfVar);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c0 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzlw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzj(Object obj, Object obj2) {
        boolean zzZ;
        int length = this.zzc.length;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int zzB = zzB(i6);
            long j6 = zzB & 1048575;
            switch (zzA(zzB)) {
                case 0:
                    if (zzN(obj, obj2, i6) && Double.doubleToLongBits(zzmx.zza(obj, j6)) == Double.doubleToLongBits(zzmx.zza(obj2, j6))) {
                    }
                    return false;
                case 1:
                    if (zzN(obj, obj2, i6) && Float.floatToIntBits(zzmx.zzb(obj, j6)) == Float.floatToIntBits(zzmx.zzb(obj2, j6))) {
                    }
                    return false;
                case 2:
                    if (zzN(obj, obj2, i6) && zzmx.zzd(obj, j6) == zzmx.zzd(obj2, j6)) {
                    }
                    return false;
                case 3:
                    if (zzN(obj, obj2, i6) && zzmx.zzd(obj, j6) == zzmx.zzd(obj2, j6)) {
                    }
                    return false;
                case 4:
                    if (zzN(obj, obj2, i6) && zzmx.zzc(obj, j6) == zzmx.zzc(obj2, j6)) {
                    }
                    return false;
                case 5:
                    if (zzN(obj, obj2, i6) && zzmx.zzd(obj, j6) == zzmx.zzd(obj2, j6)) {
                    }
                    return false;
                case 6:
                    if (zzN(obj, obj2, i6) && zzmx.zzc(obj, j6) == zzmx.zzc(obj2, j6)) {
                    }
                    return false;
                case 7:
                    if (zzN(obj, obj2, i6) && zzmx.zzw(obj, j6) == zzmx.zzw(obj2, j6)) {
                    }
                    return false;
                case 8:
                    if (zzN(obj, obj2, i6) && zzly.zzZ(zzmx.zzf(obj, j6), zzmx.zzf(obj2, j6))) {
                    }
                    return false;
                case 9:
                    if (zzN(obj, obj2, i6) && zzly.zzZ(zzmx.zzf(obj, j6), zzmx.zzf(obj2, j6))) {
                    }
                    return false;
                case 10:
                    if (zzN(obj, obj2, i6) && zzly.zzZ(zzmx.zzf(obj, j6), zzmx.zzf(obj2, j6))) {
                    }
                    return false;
                case 11:
                    if (zzN(obj, obj2, i6) && zzmx.zzc(obj, j6) == zzmx.zzc(obj2, j6)) {
                    }
                    return false;
                case 12:
                    if (zzN(obj, obj2, i6) && zzmx.zzc(obj, j6) == zzmx.zzc(obj2, j6)) {
                    }
                    return false;
                case 13:
                    if (zzN(obj, obj2, i6) && zzmx.zzc(obj, j6) == zzmx.zzc(obj2, j6)) {
                    }
                    return false;
                case 14:
                    if (zzN(obj, obj2, i6) && zzmx.zzd(obj, j6) == zzmx.zzd(obj2, j6)) {
                    }
                    return false;
                case 15:
                    if (zzN(obj, obj2, i6) && zzmx.zzc(obj, j6) == zzmx.zzc(obj2, j6)) {
                    }
                    return false;
                case 16:
                    if (zzN(obj, obj2, i6) && zzmx.zzd(obj, j6) == zzmx.zzd(obj2, j6)) {
                    }
                    return false;
                case 17:
                    if (zzN(obj, obj2, i6) && zzly.zzZ(zzmx.zzf(obj, j6), zzmx.zzf(obj2, j6))) {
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
                    zzZ = zzly.zzZ(zzmx.zzf(obj, j6), zzmx.zzf(obj2, j6));
                    if (zzZ) {
                        return false;
                    }
                case 50:
                    zzZ = zzly.zzZ(zzmx.zzf(obj, j6), zzmx.zzf(obj2, j6));
                    if (zzZ) {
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
                    long zzy = zzy(i6) & 1048575;
                    if (zzmx.zzc(obj, zzy) == zzmx.zzc(obj2, zzy) && zzly.zzZ(zzmx.zzf(obj, j6), zzmx.zzf(obj2, j6))) {
                    }
                    return false;
                default:
            }
        }
        if (!this.zzn.zzc(obj).equals(this.zzn.zzc(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        this.zzo.zza(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final boolean zzk(Object obj) {
        int i6;
        int i7;
        int i8;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i11 < this.zzk) {
            int i12 = this.zzj[i11];
            int i13 = this.zzc[i12];
            int zzB = zzB(i12);
            int i14 = this.zzc[i12 + 2];
            int i15 = i14 & 1048575;
            int i16 = 1 << (i14 >>> 20);
            if (i15 != i9) {
                if (i15 != 1048575) {
                    i10 = zzb.getInt(obj, i15);
                }
                i7 = i12;
                i8 = i10;
                i6 = i15;
            } else {
                int i17 = i10;
                i6 = i9;
                i7 = i12;
                i8 = i17;
            }
            if ((268435456 & zzB) != 0 && !zzP(obj, i7, i6, i8, i16)) {
                return false;
            }
            int zzA = zzA(zzB);
            if (zzA != 9 && zzA != 17) {
                if (zzA != 27) {
                    if (zzA != 60 && zzA != 68) {
                        if (zzA != 49) {
                            if (zzA == 50 && !((zzlf) zzmx.zzf(obj, zzB & 1048575)).isEmpty()) {
                                throw null;
                            }
                        }
                    } else if (zzR(obj, i13, i7) && !zzQ(obj, zzB, zzE(i7))) {
                        return false;
                    }
                }
                List list = (List) zzmx.zzf(obj, zzB & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzlw zzE = zzE(i7);
                    for (int i18 = 0; i18 < list.size(); i18++) {
                        if (!zzE.zzk(list.get(i18))) {
                            return false;
                        }
                    }
                }
            } else if (zzP(obj, i7, i6, i8, i16) && !zzQ(obj, zzB, zzE(i7))) {
                return false;
            }
            i11++;
            i9 = i6;
            i10 = i8;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        throw null;
    }
}
