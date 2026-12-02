package com.google.android.gms.internal.p002firebaseauthapi;

import com.adobe.xmp.options.PropertyOptions;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzabc<T> implements zzabl<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzacj.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzaaz zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzaan zzn;
    private final zzabz<?, ?> zzo;
    private final zzzk<?> zzp;
    private final zzabe zzq;
    private final zzaau zzr;

    /* JADX WARN: Multi-variable type inference failed */
    private zzabc(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzaaz zzaazVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzabe zzabeVar, zzaan zzaanVar, zzabz<?, ?> zzabzVar, zzzk<?> zzzkVar, zzaau zzaauVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzi = i2 instanceof zzzw;
        this.zzj = zzaazVar;
        boolean z3 = false;
        if (zzabzVar != 0 && zzabzVar.zzh(i2)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzk = z2;
        this.zzl = iArr3;
        this.zzm = i3;
        this.zzq = i4;
        this.zzn = zzabeVar;
        this.zzo = zzaanVar;
        this.zzp = zzabzVar;
        this.zzg = i2;
        this.zzr = zzzkVar;
    }

    private final int zzA(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzB(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzC(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzD(T t, long j) {
        return ((Long) zzacj.zzf(t, j)).longValue();
    }

    private final zzaaa zzE(int i) {
        int i2 = i / 3;
        return (zzaaa) this.zzd[i2 + i2 + 1];
    }

    private final zzabl zzF(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzabl zzablVar = (zzabl) this.zzd[i3];
        if (zzablVar != null) {
            return zzablVar;
        }
        zzabl<T> zzb2 = zzabh.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final <UT, UB> UB zzG(Object obj, int i, UB ub, zzabz<UT, UB> zzabzVar) {
        int i2 = this.zzc[i];
        Object zzf = zzacj.zzf(obj, zzC(i) & 1048575);
        if (zzf == null || zzE(i) == null) {
            return ub;
        }
        throw null;
    }

    private final Object zzH(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzI(Class<?> cls, String str) {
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

    private final void zzJ(T t, T t2, int i) {
        long zzC = zzC(i) & 1048575;
        if (zzQ(t2, i)) {
            Object zzf = zzacj.zzf(t, zzC);
            Object zzf2 = zzacj.zzf(t2, zzC);
            if (zzf != null && zzf2 != null) {
                zzacj.zzs(t, zzC, zzaac.zzg(zzf, zzf2));
                zzM(t, i);
            } else if (zzf2 != null) {
                zzacj.zzs(t, zzC, zzf2);
                zzM(t, i);
            }
        }
    }

    private final void zzK(T t, T t2, int i) {
        int zzC = zzC(i);
        int i2 = this.zzc[i];
        long j = zzC & 1048575;
        if (zzT(t2, i2, i)) {
            Object zzf = zzT(t, i2, i) ? zzacj.zzf(t, j) : null;
            Object zzf2 = zzacj.zzf(t2, j);
            if (zzf != null && zzf2 != null) {
                zzacj.zzs(t, j, zzaac.zzg(zzf, zzf2));
                zzN(t, i2, i);
            } else if (zzf2 != null) {
                zzacj.zzs(t, j, zzf2);
                zzN(t, i2, i);
            }
        }
    }

    private final void zzL(Object obj, int i, zzabk zzabkVar) throws IOException {
        if (zzP(i)) {
            zzacj.zzs(obj, i & 1048575, zzabkVar.zzu());
        } else if (!this.zzi) {
            zzacj.zzs(obj, i & 1048575, zzabkVar.zzp());
        } else {
            zzacj.zzs(obj, i & 1048575, zzabkVar.zzt());
        }
    }

    private final void zzM(T t, int i) {
        int zzz = zzz(i);
        long j = 1048575 & zzz;
        if (j == 1048575) {
            return;
        }
        zzacj.zzq(t, j, (1 << (zzz >>> 20)) | zzacj.zzc(t, j));
    }

    private final void zzN(T t, int i, int i2) {
        zzacj.zzq(t, zzz(i2) & 1048575, i);
    }

    private final boolean zzO(T t, T t2, int i) {
        return zzQ(t, i) == zzQ(t2, i);
    }

    private static boolean zzP(int i) {
        return (i & PropertyOptions.DELETE_EXISTING) != 0;
    }

    private final boolean zzQ(T t, int i) {
        int zzz = zzz(i);
        long j = zzz & 1048575;
        if (j != 1048575) {
            return (zzacj.zzc(t, j) & (1 << (zzz >>> 20))) != 0;
        }
        int zzC = zzC(i);
        long j2 = zzC & 1048575;
        switch (zzB(zzC)) {
            case 0:
                return zzacj.zza(t, j2) != 0.0d;
            case 1:
                return zzacj.zzb(t, j2) != 0.0f;
            case 2:
                return zzacj.zzd(t, j2) != 0;
            case 3:
                return zzacj.zzd(t, j2) != 0;
            case 4:
                return zzacj.zzc(t, j2) != 0;
            case 5:
                return zzacj.zzd(t, j2) != 0;
            case 6:
                return zzacj.zzc(t, j2) != 0;
            case 7:
                return zzacj.zzw(t, j2);
            case 8:
                Object zzf = zzacj.zzf(t, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzyu) {
                    return !zzyu.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzacj.zzf(t, j2) != null;
            case 10:
                return !zzyu.zzb.equals(zzacj.zzf(t, j2));
            case 11:
                return zzacj.zzc(t, j2) != 0;
            case 12:
                return zzacj.zzc(t, j2) != 0;
            case 13:
                return zzacj.zzc(t, j2) != 0;
            case 14:
                return zzacj.zzd(t, j2) != 0;
            case 15:
                return zzacj.zzc(t, j2) != 0;
            case 16:
                return zzacj.zzd(t, j2) != 0;
            case 17:
                return zzacj.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzR(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzQ(t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzS(Object obj, int i, zzabl zzablVar) {
        return zzablVar.zzk(zzacj.zzf(obj, i & 1048575));
    }

    private final boolean zzT(T t, int i, int i2) {
        return zzacj.zzc(t, (long) (zzz(i2) & 1048575)) == i;
    }

    private static <T> boolean zzU(T t, long j) {
        return ((Boolean) zzacj.zzf(t, j)).booleanValue();
    }

    private final void zzV(T t, zzzf zzzfVar) throws IOException {
        int i;
        if (this.zzh) {
            this.zzp.zza(t);
            throw null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < length) {
            int zzC = zzC(i3);
            int i6 = this.zzc[i3];
            int zzB = zzB(zzC);
            if (zzB <= 17) {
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
            long j = zzC & i2;
            switch (zzB) {
                case 0:
                    if ((i4 & i) == 0) {
                        break;
                    } else {
                        zzzfVar.zzf(i6, zzacj.zza(t, j));
                        continue;
                    }
                case 1:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzo(i6, zzacj.zzb(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzt(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzJ(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzr(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzm(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzk(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzb(i6, zzacj.zzw(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if ((i4 & i) != 0) {
                        zzX(i6, unsafe.getObject(t, j), zzzfVar);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzv(i6, unsafe.getObject(t, j), zzF(i3));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzd(i6, (zzyu) unsafe.getObject(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzH(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzi(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzw(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzy(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzA(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzC(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if ((i4 & i) != 0) {
                        zzzfVar.zzq(i6, unsafe.getObject(t, j), zzF(i3));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    zzabn.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    continue;
                case 19:
                    zzabn.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    continue;
                case 20:
                    zzabn.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    continue;
                case 21:
                    zzabn.zzaa(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    continue;
                case 22:
                    zzabn.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    continue;
                case 23:
                    zzabn.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    continue;
                case 24:
                    zzabn.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    continue;
                case 25:
                    zzabn.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    continue;
                case 26:
                    zzabn.zzY(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar);
                    break;
                case 27:
                    zzabn.zzT(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, zzF(i3));
                    break;
                case 28:
                    zzabn.zzK(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar);
                    break;
                case 29:
                    zzabn.zzZ(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    break;
                case 30:
                    zzabn.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    break;
                case 31:
                    zzabn.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    break;
                case 32:
                    zzabn.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    break;
                case 33:
                    zzabn.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    break;
                case 34:
                    zzabn.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, false);
                    break;
                case 35:
                    zzabn.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 36:
                    zzabn.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 37:
                    zzabn.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 38:
                    zzabn.zzaa(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 39:
                    zzabn.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 40:
                    zzabn.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 41:
                    zzabn.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 42:
                    zzabn.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 43:
                    zzabn.zzZ(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 44:
                    zzabn.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 45:
                    zzabn.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 46:
                    zzabn.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 47:
                    zzabn.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 48:
                    zzabn.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, true);
                    break;
                case 49:
                    zzabn.zzQ(this.zzc[i3], (List) unsafe.getObject(t, j), zzzfVar, zzF(i3));
                    break;
                case 50:
                    zzW(zzzfVar, i6, unsafe.getObject(t, j), i3);
                    break;
                case 51:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzf(i6, zzo(t, j));
                        break;
                    }
                    break;
                case 52:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzo(i6, zzp(t, j));
                        break;
                    }
                    break;
                case 53:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzt(i6, zzD(t, j));
                        break;
                    }
                    break;
                case 54:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzJ(i6, zzD(t, j));
                        break;
                    }
                    break;
                case 55:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzr(i6, zzs(t, j));
                        break;
                    }
                    break;
                case 56:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzm(i6, zzD(t, j));
                        break;
                    }
                    break;
                case 57:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzk(i6, zzs(t, j));
                        break;
                    }
                    break;
                case 58:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzb(i6, zzU(t, j));
                        break;
                    }
                    break;
                case 59:
                    if (zzT(t, i6, i3)) {
                        zzX(i6, unsafe.getObject(t, j), zzzfVar);
                        break;
                    }
                    break;
                case 60:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzv(i6, unsafe.getObject(t, j), zzF(i3));
                        break;
                    }
                    break;
                case 61:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzd(i6, (zzyu) unsafe.getObject(t, j));
                        break;
                    }
                    break;
                case 62:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzH(i6, zzs(t, j));
                        break;
                    }
                    break;
                case 63:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzi(i6, zzs(t, j));
                        break;
                    }
                    break;
                case 64:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzw(i6, zzs(t, j));
                        break;
                    }
                    break;
                case 65:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzy(i6, zzD(t, j));
                        break;
                    }
                    break;
                case 66:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzA(i6, zzs(t, j));
                        break;
                    }
                    break;
                case 67:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzC(i6, zzD(t, j));
                        break;
                    }
                    break;
                case 68:
                    if (zzT(t, i6, i3)) {
                        zzzfVar.zzq(i6, unsafe.getObject(t, j), zzF(i3));
                        break;
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        zzabz<?, ?> zzabzVar = this.zzo;
        zzabzVar.zzr(zzabzVar.zzd(t), zzzfVar);
    }

    private final <K, V> void zzW(zzzf zzzfVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzX(int i, Object obj, zzzf zzzfVar) throws IOException {
        if (obj instanceof String) {
            zzzfVar.zzF(i, (String) obj);
        } else {
            zzzfVar.zzd(i, (zzyu) obj);
        }
    }

    static zzaca zzd(Object obj) {
        zzzw zzzwVar = (zzzw) obj;
        zzaca zzacaVar = zzzwVar.zzc;
        if (zzacaVar != zzaca.zzc()) {
            return zzacaVar;
        }
        zzaca zze = zzaca.zze();
        zzzwVar.zzc = zze;
        return zze;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzabc<T> zzl(Class<T> cls, zzaaw zzaawVar, zzabe zzabeVar, zzaan zzaanVar, zzabz<?, ?> zzabzVar, zzzk<?> zzzkVar, zzaau zzaauVar) {
        if (zzaawVar instanceof zzabj) {
            return zzm((zzabj) zzaawVar, zzabeVar, zzaanVar, zzabzVar, zzzkVar, zzaauVar);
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
    static <T> zzabc<T> zzm(zzabj zzabjVar, zzabe zzabeVar, zzaan zzaanVar, zzabz<?, ?> zzabzVar, zzzk<?> zzzkVar, zzaau zzaauVar) {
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
        Field zzI;
        char charAt12;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field zzI2;
        Object obj2;
        Field zzI3;
        int i26;
        char charAt13;
        int i27;
        char charAt14;
        int i28;
        char charAt15;
        int i29;
        char charAt16;
        boolean z = zzabjVar.zzc() == 2;
        String zzd = zzabjVar.zzd();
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
        Object[] zze = zzabjVar.zze();
        Class<?> cls2 = zzabjVar.zza().getClass();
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
                        zzI2 = (Field) obj;
                    } else {
                        zzI2 = zzI(cls2, (String) obj);
                        zze[i81] = zzI2;
                    }
                    iArr2 = iArr3;
                    i17 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzI2);
                    int i82 = i81 + 1;
                    obj2 = zze[i82];
                    if (!(obj2 instanceof Field)) {
                        zzI3 = (Field) obj2;
                    } else {
                        zzI3 = zzI(cls2, (String) obj2);
                        zze[i82] = zzI3;
                    }
                    int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzI3);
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
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzI2);
                int i822 = i812 + 1;
                obj2 = zze[i822];
                if (!(obj2 instanceof Field)) {
                }
                int objectFieldOffset32 = (int) unsafe.objectFieldOffset(zzI3);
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
                Field zzI4 = zzI(cls2, (String) zze[i2]);
                if (i72 == 9 || i72 == 17) {
                    int i84 = i62 / 3;
                    objArr2[i84 + i84 + 1] = zzI4.getType();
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
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzI4);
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
                                    zzI = (Field) obj3;
                                } else {
                                    zzI = zzI(cls2, (String) obj3);
                                    zze[i94] = zzI;
                                }
                                cls = cls2;
                                i21 = (int) unsafe.objectFieldOffset(zzI);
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
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzI4);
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
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzI4);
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
        return new zzabc<>(iArr3, objArr2, charAt, i4, zzabjVar.zza(), z, false, iArr, charAt3, i59, zzabeVar, zzaanVar, zzabzVar, zzzkVar, zzaauVar, null);
    }

    private static <T> double zzo(T t, long j) {
        return ((Double) zzacj.zzf(t, j)).doubleValue();
    }

    private static <T> float zzp(T t, long j) {
        return ((Float) zzacj.zzf(t, j)).floatValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003c. Please report as an issue. */
    private final int zzq(T t) {
        int i;
        int zzE;
        int zzE2;
        int zzE3;
        int zzF;
        int zzE4;
        int zzy;
        int zzE5;
        int zzE6;
        int zzd;
        int zzE7;
        int zzo;
        int zzD;
        int zzE8;
        int i2;
        Unsafe unsafe = zzb;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int zzC = zzC(i6);
            int i7 = this.zzc[i6];
            int zzB = zzB(zzC);
            if (zzB <= 17) {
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
            long j = zzC & 1048575;
            switch (zzB) {
                case 0:
                    if ((i4 & i) != 0) {
                        zzE = zzze.zzE(i7 << 3);
                        zzo = zzE + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i4 & i) != 0) {
                        zzE2 = zzze.zzE(i7 << 3);
                        zzo = zzE2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i4 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        zzE3 = zzze.zzE(i7 << 3);
                        zzF = zzze.zzF(j2);
                        zzo = zzE3 + zzF;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        zzE3 = zzze.zzE(i7 << 3);
                        zzF = zzze.zzF(j3);
                        zzo = zzE3 + zzF;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i4 & i) != 0) {
                        int i10 = unsafe.getInt(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzy(i10);
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i4 & i) != 0) {
                        zzE = zzze.zzE(i7 << 3);
                        zzo = zzE + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i4 & i) != 0) {
                        zzE2 = zzze.zzE(i7 << 3);
                        zzo = zzE2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i4 & i) != 0) {
                        zzE5 = zzze.zzE(i7 << 3);
                        zzo = zzE5 + 1;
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
                        if (object instanceof zzyu) {
                            zzE6 = zzze.zzE(i7 << 3);
                            zzd = ((zzyu) object).zzd();
                            zzE7 = zzze.zzE(zzd);
                            i2 = zzE6 + zzE7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzE4 = zzze.zzE(i7 << 3);
                            zzy = zzze.zzC((String) object);
                            i2 = zzE4 + zzy;
                            i3 += i2;
                        }
                    }
                case 9:
                    if ((i4 & i) != 0) {
                        zzo = zzabn.zzo(i7, unsafe.getObject(t, j), zzF(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i4 & i) != 0) {
                        zzyu zzyuVar = (zzyu) unsafe.getObject(t, j);
                        zzE6 = zzze.zzE(i7 << 3);
                        zzd = zzyuVar.zzd();
                        zzE7 = zzze.zzE(zzd);
                        i2 = zzE6 + zzE7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzE(i11);
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzy(i12);
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i4 & i) != 0) {
                        zzE2 = zzze.zzE(i7 << 3);
                        zzo = zzE2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i4 & i) != 0) {
                        zzE = zzze.zzE(i7 << 3);
                        zzo = zzE + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzE((i13 >> 31) ^ (i13 + i13));
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i4 & i) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzF((j4 >> 63) ^ (j4 + j4));
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i4 & i) != 0) {
                        zzo = zzze.zzx(i7, (zzaaz) unsafe.getObject(t, j), zzF(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzabn.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 19:
                    zzo = zzabn.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 20:
                    zzo = zzabn.zzm(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 21:
                    zzo = zzabn.zzx(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 22:
                    zzo = zzabn.zzk(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 23:
                    zzo = zzabn.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 24:
                    zzo = zzabn.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 25:
                    zzo = zzabn.zza(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 26:
                    zzo = zzabn.zzu(i7, (List) unsafe.getObject(t, j));
                    i3 += zzo;
                    break;
                case 27:
                    zzo = zzabn.zzp(i7, (List) unsafe.getObject(t, j), zzF(i6));
                    i3 += zzo;
                    break;
                case 28:
                    zzo = zzabn.zzc(i7, (List) unsafe.getObject(t, j));
                    i3 += zzo;
                    break;
                case 29:
                    zzo = zzabn.zzv(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 30:
                    zzo = zzabn.zzd(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 31:
                    zzo = zzabn.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 32:
                    zzo = zzabn.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 33:
                    zzo = zzabn.zzq(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 34:
                    zzo = zzabn.zzs(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 35:
                    zzy = zzabn.zzi((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzy = zzabn.zzg((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzy = zzabn.zzn((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzy = zzabn.zzy((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzy = zzabn.zzl((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzy = zzabn.zzi((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzy = zzabn.zzg((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzy = zzabn.zzb((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzy = zzabn.zzw((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzy = zzabn.zze((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzy = zzabn.zzg((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzy = zzabn.zzi((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzy = zzabn.zzr((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzy = zzabn.zzt((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i7);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzabn.zzj(i7, (List) unsafe.getObject(t, j), zzF(i6));
                    i3 += zzo;
                    break;
                case 50:
                    zzaau.zza(i7, unsafe.getObject(t, j), zzH(i6));
                    break;
                case 51:
                    if (zzT(t, i7, i6)) {
                        zzE = zzze.zzE(i7 << 3);
                        zzo = zzE + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(t, i7, i6)) {
                        zzE2 = zzze.zzE(i7 << 3);
                        zzo = zzE2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(t, i7, i6)) {
                        long zzD2 = zzD(t, j);
                        zzE3 = zzze.zzE(i7 << 3);
                        zzF = zzze.zzF(zzD2);
                        zzo = zzE3 + zzF;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(t, i7, i6)) {
                        long zzD3 = zzD(t, j);
                        zzE3 = zzze.zzE(i7 << 3);
                        zzF = zzze.zzF(zzD3);
                        zzo = zzE3 + zzF;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(t, i7, i6)) {
                        int zzs = zzs(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzy(zzs);
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(t, i7, i6)) {
                        zzE = zzze.zzE(i7 << 3);
                        zzo = zzE + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(t, i7, i6)) {
                        zzE2 = zzze.zzE(i7 << 3);
                        zzo = zzE2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(t, i7, i6)) {
                        zzE5 = zzze.zzE(i7 << 3);
                        zzo = zzE5 + 1;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzT(t, i7, i6)) {
                        break;
                    } else {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzyu) {
                            zzE6 = zzze.zzE(i7 << 3);
                            zzd = ((zzyu) object2).zzd();
                            zzE7 = zzze.zzE(zzd);
                            i2 = zzE6 + zzE7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzE4 = zzze.zzE(i7 << 3);
                            zzy = zzze.zzC((String) object2);
                            i2 = zzE4 + zzy;
                            i3 += i2;
                        }
                    }
                case 60:
                    if (zzT(t, i7, i6)) {
                        zzo = zzabn.zzo(i7, unsafe.getObject(t, j), zzF(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(t, i7, i6)) {
                        zzyu zzyuVar2 = (zzyu) unsafe.getObject(t, j);
                        zzE6 = zzze.zzE(i7 << 3);
                        zzd = zzyuVar2.zzd();
                        zzE7 = zzze.zzE(zzd);
                        i2 = zzE6 + zzE7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(t, i7, i6)) {
                        int zzs2 = zzs(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzE(zzs2);
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(t, i7, i6)) {
                        int zzs3 = zzs(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzy(zzs3);
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(t, i7, i6)) {
                        zzE2 = zzze.zzE(i7 << 3);
                        zzo = zzE2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(t, i7, i6)) {
                        zzE = zzze.zzE(i7 << 3);
                        zzo = zzE + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(t, i7, i6)) {
                        int zzs4 = zzs(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzE((zzs4 >> 31) ^ (zzs4 + zzs4));
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(t, i7, i6)) {
                        long zzD4 = zzD(t, j);
                        zzE4 = zzze.zzE(i7 << 3);
                        zzy = zzze.zzF((zzD4 >> 63) ^ (zzD4 + zzD4));
                        i2 = zzE4 + zzy;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(t, i7, i6)) {
                        zzo = zzze.zzx(i7, (zzaaz) unsafe.getObject(t, j), zzF(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzabz<?, ?> zzabzVar = this.zzo;
        int zza2 = i3 + zzabzVar.zza(zzabzVar.zzd(t));
        if (!this.zzh) {
            return zza2;
        }
        this.zzp.zza(t);
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0033. Please report as an issue. */
    private final int zzr(T t) {
        int zzE;
        int zzE2;
        int zzE3;
        int zzF;
        int zzE4;
        int zzy;
        int zzE5;
        int zzE6;
        int zzd;
        int zzE7;
        int zzo;
        int zzD;
        int zzE8;
        int i;
        Unsafe unsafe = zzb;
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int zzC = zzC(i3);
            int zzB = zzB(zzC);
            int i4 = this.zzc[i3];
            long j = zzC & 1048575;
            if (zzB >= zzzp.DOUBLE_LIST_PACKED.zza() && zzB <= zzzp.SINT64_LIST_PACKED.zza()) {
                int i5 = this.zzc[i3 + 2];
            }
            switch (zzB) {
                case 0:
                    if (zzQ(t, i3)) {
                        zzE = zzze.zzE(i4 << 3);
                        zzo = zzE + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzQ(t, i3)) {
                        zzE2 = zzze.zzE(i4 << 3);
                        zzo = zzE2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzQ(t, i3)) {
                        long zzd2 = zzacj.zzd(t, j);
                        zzE3 = zzze.zzE(i4 << 3);
                        zzF = zzze.zzF(zzd2);
                        i2 += zzE3 + zzF;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzQ(t, i3)) {
                        long zzd3 = zzacj.zzd(t, j);
                        zzE3 = zzze.zzE(i4 << 3);
                        zzF = zzze.zzF(zzd3);
                        i2 += zzE3 + zzF;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzQ(t, i3)) {
                        int zzc = zzacj.zzc(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzy(zzc);
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzQ(t, i3)) {
                        zzE = zzze.zzE(i4 << 3);
                        zzo = zzE + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzQ(t, i3)) {
                        zzE2 = zzze.zzE(i4 << 3);
                        zzo = zzE2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzQ(t, i3)) {
                        zzE5 = zzze.zzE(i4 << 3);
                        zzo = zzE5 + 1;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzQ(t, i3)) {
                        break;
                    } else {
                        Object zzf = zzacj.zzf(t, j);
                        if (zzf instanceof zzyu) {
                            zzE6 = zzze.zzE(i4 << 3);
                            zzd = ((zzyu) zzf).zzd();
                            zzE7 = zzze.zzE(zzd);
                            i = zzE6 + zzE7 + zzd;
                            i2 += i;
                            break;
                        } else {
                            zzE4 = zzze.zzE(i4 << 3);
                            zzy = zzze.zzC((String) zzf);
                            i = zzE4 + zzy;
                            i2 += i;
                        }
                    }
                case 9:
                    if (zzQ(t, i3)) {
                        zzo = zzabn.zzo(i4, zzacj.zzf(t, j), zzF(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzQ(t, i3)) {
                        zzyu zzyuVar = (zzyu) zzacj.zzf(t, j);
                        zzE6 = zzze.zzE(i4 << 3);
                        zzd = zzyuVar.zzd();
                        zzE7 = zzze.zzE(zzd);
                        i = zzE6 + zzE7 + zzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzQ(t, i3)) {
                        int zzc2 = zzacj.zzc(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzE(zzc2);
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzQ(t, i3)) {
                        int zzc3 = zzacj.zzc(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzy(zzc3);
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzQ(t, i3)) {
                        zzE2 = zzze.zzE(i4 << 3);
                        zzo = zzE2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzQ(t, i3)) {
                        zzE = zzze.zzE(i4 << 3);
                        zzo = zzE + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzQ(t, i3)) {
                        int zzc4 = zzacj.zzc(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzE((zzc4 >> 31) ^ (zzc4 + zzc4));
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzQ(t, i3)) {
                        long zzd4 = zzacj.zzd(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzF((zzd4 >> 63) ^ (zzd4 + zzd4));
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzQ(t, i3)) {
                        zzo = zzze.zzx(i4, (zzaaz) zzacj.zzf(t, j), zzF(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzabn.zzh(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 19:
                    zzo = zzabn.zzf(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 20:
                    zzo = zzabn.zzm(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 21:
                    zzo = zzabn.zzx(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 22:
                    zzo = zzabn.zzk(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 23:
                    zzo = zzabn.zzh(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 24:
                    zzo = zzabn.zzf(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 25:
                    zzo = zzabn.zza(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 26:
                    zzo = zzabn.zzu(i4, (List) zzacj.zzf(t, j));
                    i2 += zzo;
                    break;
                case 27:
                    zzo = zzabn.zzp(i4, (List) zzacj.zzf(t, j), zzF(i3));
                    i2 += zzo;
                    break;
                case 28:
                    zzo = zzabn.zzc(i4, (List) zzacj.zzf(t, j));
                    i2 += zzo;
                    break;
                case 29:
                    zzo = zzabn.zzv(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 30:
                    zzo = zzabn.zzd(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 31:
                    zzo = zzabn.zzf(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 32:
                    zzo = zzabn.zzh(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 33:
                    zzo = zzabn.zzq(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 34:
                    zzo = zzabn.zzs(i4, (List) zzacj.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 35:
                    zzy = zzabn.zzi((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzy = zzabn.zzg((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzy = zzabn.zzn((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzy = zzabn.zzy((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzy = zzabn.zzl((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzy = zzabn.zzi((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzy = zzabn.zzg((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzy = zzabn.zzb((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzy = zzabn.zzw((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzy = zzabn.zze((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzy = zzabn.zzg((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzy = zzabn.zzi((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzy = zzabn.zzr((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzy = zzabn.zzt((List) unsafe.getObject(t, j));
                    if (zzy > 0) {
                        zzD = zzze.zzD(i4);
                        zzE8 = zzze.zzE(zzy);
                        zzE4 = zzD + zzE8;
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzabn.zzj(i4, (List) zzacj.zzf(t, j), zzF(i3));
                    i2 += zzo;
                    break;
                case 50:
                    zzaau.zza(i4, zzacj.zzf(t, j), zzH(i3));
                    break;
                case 51:
                    if (zzT(t, i4, i3)) {
                        zzE = zzze.zzE(i4 << 3);
                        zzo = zzE + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(t, i4, i3)) {
                        zzE2 = zzze.zzE(i4 << 3);
                        zzo = zzE2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(t, i4, i3)) {
                        long zzD2 = zzD(t, j);
                        zzE3 = zzze.zzE(i4 << 3);
                        zzF = zzze.zzF(zzD2);
                        i2 += zzE3 + zzF;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(t, i4, i3)) {
                        long zzD3 = zzD(t, j);
                        zzE3 = zzze.zzE(i4 << 3);
                        zzF = zzze.zzF(zzD3);
                        i2 += zzE3 + zzF;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(t, i4, i3)) {
                        int zzs = zzs(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzy(zzs);
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(t, i4, i3)) {
                        zzE = zzze.zzE(i4 << 3);
                        zzo = zzE + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(t, i4, i3)) {
                        zzE2 = zzze.zzE(i4 << 3);
                        zzo = zzE2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(t, i4, i3)) {
                        zzE5 = zzze.zzE(i4 << 3);
                        zzo = zzE5 + 1;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzT(t, i4, i3)) {
                        break;
                    } else {
                        Object zzf2 = zzacj.zzf(t, j);
                        if (zzf2 instanceof zzyu) {
                            zzE6 = zzze.zzE(i4 << 3);
                            zzd = ((zzyu) zzf2).zzd();
                            zzE7 = zzze.zzE(zzd);
                            i = zzE6 + zzE7 + zzd;
                            i2 += i;
                            break;
                        } else {
                            zzE4 = zzze.zzE(i4 << 3);
                            zzy = zzze.zzC((String) zzf2);
                            i = zzE4 + zzy;
                            i2 += i;
                        }
                    }
                case 60:
                    if (zzT(t, i4, i3)) {
                        zzo = zzabn.zzo(i4, zzacj.zzf(t, j), zzF(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(t, i4, i3)) {
                        zzyu zzyuVar2 = (zzyu) zzacj.zzf(t, j);
                        zzE6 = zzze.zzE(i4 << 3);
                        zzd = zzyuVar2.zzd();
                        zzE7 = zzze.zzE(zzd);
                        i = zzE6 + zzE7 + zzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(t, i4, i3)) {
                        int zzs2 = zzs(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzE(zzs2);
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(t, i4, i3)) {
                        int zzs3 = zzs(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzy(zzs3);
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(t, i4, i3)) {
                        zzE2 = zzze.zzE(i4 << 3);
                        zzo = zzE2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(t, i4, i3)) {
                        zzE = zzze.zzE(i4 << 3);
                        zzo = zzE + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(t, i4, i3)) {
                        int zzs4 = zzs(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzE((zzs4 >> 31) ^ (zzs4 + zzs4));
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(t, i4, i3)) {
                        long zzD4 = zzD(t, j);
                        zzE4 = zzze.zzE(i4 << 3);
                        zzy = zzze.zzF((zzD4 >> 63) ^ (zzD4 + zzD4));
                        i = zzE4 + zzy;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(t, i4, i3)) {
                        zzo = zzze.zzx(i4, (zzaaz) zzacj.zzf(t, j), zzF(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzabz<?, ?> zzabzVar = this.zzo;
        return i2 + zzabzVar.zza(zzabzVar.zzd(t));
    }

    private static <T> int zzs(T t, long j) {
        return ((Integer) zzacj.zzf(t, j)).intValue();
    }

    private final <K, V> int zzt(T t, byte[] bArr, int i, int i2, int i3, long j, zzyh zzyhVar) throws IOException {
        Unsafe unsafe = zzb;
        Object zzH = zzH(i3);
        Object object = unsafe.getObject(t, j);
        if (zzaau.zzb(object)) {
            zzaat<K, V> zzb2 = zzaat.zza().zzb();
            zzaau.zzc(zzb2, object);
            unsafe.putObject(t, j, zzb2);
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0023. Please report as an issue. */
    private final int zzu(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzyh zzyhVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzyi.zzn(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                return i;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzyi.zzb(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                return i;
            case 53:
            case 54:
                if (i5 == 0) {
                    int zzm = zzyi.zzm(bArr, i, zzyhVar);
                    unsafe.putObject(t, j, Long.valueOf(zzyhVar.zzb));
                    unsafe.putInt(t, j2, i4);
                    return zzm;
                }
                return i;
            case 55:
            case 62:
                if (i5 == 0) {
                    int zzj = zzyi.zzj(bArr, i, zzyhVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzyhVar.zza));
                    unsafe.putInt(t, j2, i4);
                    return zzj;
                }
                return i;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(zzyi.zzn(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                return i;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(zzyi.zzb(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                return i;
            case 58:
                if (i5 == 0) {
                    int zzm2 = zzyi.zzm(bArr, i, zzyhVar);
                    unsafe.putObject(t, j, Boolean.valueOf(zzyhVar.zzb != 0));
                    unsafe.putInt(t, j2, i4);
                    return zzm2;
                }
                return i;
            case 59:
                if (i5 == 2) {
                    int zzj2 = zzyi.zzj(bArr, i, zzyhVar);
                    int i9 = zzyhVar.zza;
                    if (i9 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & PropertyOptions.DELETE_EXISTING) == 0 || zzaco.zzf(bArr, zzj2, zzj2 + i9)) {
                        unsafe.putObject(t, j, new String(bArr, zzj2, i9, zzaac.zza));
                        zzj2 += i9;
                    } else {
                        throw zzaae.zzd();
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzj2;
                }
                return i;
            case 60:
                if (i5 == 2) {
                    int zzd = zzyi.zzd(zzF(i8), bArr, i, i2, zzyhVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzyhVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzaac.zzg(object, zzyhVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzd;
                }
                return i;
            case 61:
                if (i5 == 2) {
                    int zza2 = zzyi.zza(bArr, i, zzyhVar);
                    unsafe.putObject(t, j, zzyhVar.zzc);
                    unsafe.putInt(t, j2, i4);
                    return zza2;
                }
                return i;
            case 63:
                if (i5 == 0) {
                    int zzj3 = zzyi.zzj(bArr, i, zzyhVar);
                    int i10 = zzyhVar.zza;
                    zzaaa zzE = zzE(i8);
                    if (zzE == null || zzE.zza()) {
                        unsafe.putObject(t, j, Integer.valueOf(i10));
                        unsafe.putInt(t, j2, i4);
                    } else {
                        zzd(t).zzh(i3, Long.valueOf(i10));
                    }
                    return zzj3;
                }
                return i;
            case 66:
                if (i5 == 0) {
                    int zzj4 = zzyi.zzj(bArr, i, zzyhVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzyx.zzs(zzyhVar.zza)));
                    unsafe.putInt(t, j2, i4);
                    return zzj4;
                }
                return i;
            case 67:
                if (i5 == 0) {
                    int zzm3 = zzyi.zzm(bArr, i, zzyhVar);
                    unsafe.putObject(t, j, Long.valueOf(zzyx.zzt(zzyhVar.zzb)));
                    unsafe.putInt(t, j2, i4);
                    return zzm3;
                }
                return i;
            case 68:
                if (i5 == 3) {
                    int zzc = zzyi.zzc(zzF(i8), bArr, i, i2, (i3 & (-8)) | 4, zzyhVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, zzyhVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzaac.zzg(object2, zzyhVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzc;
                }
                return i;
            default:
                return i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x02a8, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02aa, code lost:
    
        r15 = r30;
        r14 = r31;
        r12 = r32;
        r13 = r34;
        r11 = r35;
        r2 = r19;
        r1 = r20;
        r6 = r24;
        r7 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02be, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02f1, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0314, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0097. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzv(T t, byte[] bArr, int i, int i2, zzyh zzyhVar) throws IOException {
        byte b;
        int i3;
        int zzx;
        int i4;
        int i5;
        Unsafe unsafe;
        int i6;
        int i7;
        Unsafe unsafe2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int zzm;
        int i13;
        Unsafe unsafe3;
        zzabc<T> zzabcVar = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i14 = i2;
        zzyh zzyhVar2 = zzyhVar;
        Unsafe unsafe4 = zzb;
        int i15 = -1;
        int i16 = 1048575;
        int i17 = i;
        int i18 = -1;
        int i19 = 0;
        int i20 = 0;
        int i21 = 1048575;
        while (i17 < i14) {
            int i22 = i17 + 1;
            byte b2 = bArr2[i17];
            if (b2 < 0) {
                i3 = zzyi.zzk(b2, bArr2, i22, zzyhVar2);
                b = zzyhVar2.zza;
            } else {
                b = b2;
                i3 = i22;
            }
            int i23 = b >>> 3;
            int i24 = b & 7;
            if (i23 > i18) {
                zzx = zzabcVar.zzy(i23, i19 / 3);
            } else {
                zzx = zzabcVar.zzx(i23);
            }
            int i25 = zzx;
            if (i25 == i15) {
                i4 = i3;
                i5 = i23;
                unsafe = unsafe4;
                i6 = 0;
            } else {
                int i26 = zzabcVar.zzc[i25 + 1];
                int zzB = zzB(i26);
                Unsafe unsafe5 = unsafe4;
                long j = i26 & i16;
                if (zzB <= 17) {
                    int i27 = zzabcVar.zzc[i25 + 2];
                    int i28 = 1 << (i27 >>> 20);
                    int i29 = i27 & 1048575;
                    if (i29 != i21) {
                        i11 = i26;
                        i12 = i25;
                        if (i21 != 1048575) {
                            long j2 = i21;
                            unsafe3 = unsafe5;
                            unsafe3.putInt(t2, j2, i20);
                        } else {
                            unsafe3 = unsafe5;
                        }
                        if (i29 != 1048575) {
                            i20 = unsafe3.getInt(t2, i29);
                        }
                        unsafe2 = unsafe3;
                        i21 = i29;
                    } else {
                        i11 = i26;
                        i12 = i25;
                        unsafe2 = unsafe5;
                    }
                    switch (zzB) {
                        case 0:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 1) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzacj.zzo(t2, j, Double.longBitsToDouble(zzyi.zzn(bArr2, i3)));
                                i17 = i3 + 8;
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 1:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 5) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzacj.zzp(t2, j, Float.intBitsToFloat(zzyi.zzb(bArr2, i3)));
                                i17 = i3 + 4;
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 2:
                        case 3:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzm = zzyi.zzm(bArr2, i3, zzyhVar2);
                                unsafe2.putLong(t, j, zzyhVar2.zzb);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i17 = zzm;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 4:
                        case 11:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzyi.zzj(bArr2, i3, zzyhVar2);
                                unsafe2.putInt(t2, j, zzyhVar2.zza);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 5:
                        case 14:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 1) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                unsafe2.putLong(t, j, zzyi.zzn(bArr2, i3));
                                i17 = i3 + 8;
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 6:
                        case 13:
                            i13 = i2;
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 5) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                unsafe2.putInt(t2, j, zzyi.zzb(bArr2, i3));
                                i17 = i3 + 4;
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                int i30 = i7;
                                i14 = i13;
                                i19 = i30;
                                break;
                            }
                        case 7:
                            i13 = i2;
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzyi.zzm(bArr2, i3, zzyhVar2);
                                zzacj.zzm(t2, j, zzyhVar2.zzb != 0);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                int i302 = i7;
                                i14 = i13;
                                i19 = i302;
                                break;
                            }
                        case 8:
                            i13 = i2;
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 2) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                if ((i11 & PropertyOptions.DELETE_EXISTING) == 0) {
                                    i17 = zzyi.zzg(bArr2, i3, zzyhVar2);
                                } else {
                                    i17 = zzyi.zzh(bArr2, i3, zzyhVar2);
                                }
                                unsafe2.putObject(t2, j, zzyhVar2.zzc);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                int i3022 = i7;
                                i14 = i13;
                                i19 = i3022;
                                break;
                            }
                        case 9:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 2) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i13 = i2;
                                i17 = zzyi.zzd(zzabcVar.zzF(i7), bArr2, i3, i13, zzyhVar2);
                                Object object = unsafe2.getObject(t2, j);
                                if (object == null) {
                                    unsafe2.putObject(t2, j, zzyhVar2.zzc);
                                } else {
                                    unsafe2.putObject(t2, j, zzaac.zzg(object, zzyhVar2.zzc));
                                }
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                int i30222 = i7;
                                i14 = i13;
                                i19 = i30222;
                                break;
                            }
                        case 10:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 2) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzyi.zza(bArr2, i3, zzyhVar2);
                                unsafe2.putObject(t2, j, zzyhVar2.zzc);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 12:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzyi.zzj(bArr2, i3, zzyhVar2);
                                unsafe2.putInt(t2, j, zzyhVar2.zza);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 15:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzyi.zzj(bArr2, i3, zzyhVar2);
                                unsafe2.putInt(t2, j, zzyx.zzs(zzyhVar2.zza));
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 16:
                            if (i24 != 0) {
                                i7 = i12;
                                i5 = i23;
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzm = zzyi.zzm(bArr2, i3, zzyhVar2);
                                i7 = i12;
                                i5 = i23;
                                unsafe2.putLong(t, j, zzyx.zzt(zzyhVar2.zzb));
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i17 = zzm;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        default:
                            i7 = i12;
                            i5 = i23;
                            i4 = i3;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                    }
                } else {
                    i5 = i23;
                    i7 = i25;
                    unsafe2 = unsafe5;
                    if (zzB != 27) {
                        if (zzB <= 49) {
                            int i31 = i3;
                            i9 = i20;
                            i10 = i21;
                            unsafe = unsafe2;
                            i6 = i7;
                            i17 = zzw(t, bArr, i3, i2, b, i5, i24, i7, i26, zzB, j, zzyhVar);
                        } else {
                            i8 = i3;
                            i9 = i20;
                            i10 = i21;
                            unsafe = unsafe2;
                            i6 = i7;
                            if (zzB != 50) {
                                i17 = zzu(t, bArr, i8, i2, b, i5, i24, i26, zzB, j, i6, zzyhVar);
                            } else if (i24 == 2) {
                                i17 = zzt(t, bArr, i8, i2, i6, j, zzyhVar);
                            }
                        }
                        unsafe4 = unsafe;
                        i16 = 1048575;
                        i15 = -1;
                    } else if (i24 == 2) {
                        zzaab zzaabVar = (zzaab) unsafe2.getObject(t2, j);
                        if (!zzaabVar.zzc()) {
                            int size = zzaabVar.size();
                            zzaabVar = zzaabVar.zzd(size == 0 ? 10 : size + size);
                            unsafe2.putObject(t2, j, zzaabVar);
                        }
                        i17 = zzyi.zze(zzabcVar.zzF(i7), b, bArr, i3, i2, zzaabVar, zzyhVar);
                        i20 = i20;
                        unsafe4 = unsafe2;
                        i19 = i7;
                        i18 = i5;
                        i16 = 1048575;
                        i15 = -1;
                        i14 = i2;
                    } else {
                        i8 = i3;
                        i9 = i20;
                        i10 = i21;
                        unsafe = unsafe2;
                        i6 = i7;
                    }
                    i4 = i8;
                    i20 = i9;
                    i21 = i10;
                }
            }
            i17 = zzyi.zzi(b, bArr, i4, i2, zzd(t), zzyhVar);
            zzabcVar = this;
            t2 = t;
            bArr2 = bArr;
            i14 = i2;
            zzyhVar2 = zzyhVar;
            i19 = i6;
            i18 = i5;
            unsafe4 = unsafe;
            i16 = 1048575;
            i15 = -1;
        }
        int i32 = i20;
        Unsafe unsafe6 = unsafe4;
        if (i21 != 1048575) {
            unsafe6.putInt(t, i21, i32);
        }
        if (i17 == i2) {
            return i17;
        }
        throw zzaae.zzg();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0037. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    private final int zzw(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzyh zzyhVar) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int zzj;
        int i12 = i;
        Unsafe unsafe = zzb;
        zzaab zzaabVar = (zzaab) unsafe.getObject(t, j2);
        if (!zzaabVar.zzc()) {
            int size = zzaabVar.size();
            zzaabVar = zzaabVar.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t, j2, zzaabVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzzg zzzgVar = (zzzg) zzaabVar;
                    int zzj2 = zzyi.zzj(bArr, i12, zzyhVar);
                    int i13 = zzyhVar.zza + zzj2;
                    while (zzj2 < i13) {
                        zzzgVar.zze(Double.longBitsToDouble(zzyi.zzn(bArr, zzj2)));
                        zzj2 += 8;
                    }
                    if (zzj2 == i13) {
                        return zzj2;
                    }
                    throw zzaae.zzi();
                }
                if (i5 == 1) {
                    zzzg zzzgVar2 = (zzzg) zzaabVar;
                    zzzgVar2.zze(Double.longBitsToDouble(zzyi.zzn(bArr, i)));
                    while (true) {
                        i8 = i12 + 8;
                        if (i8 < i2) {
                            i12 = zzyi.zzj(bArr, i8, zzyhVar);
                            if (i3 == zzyhVar.zza) {
                                zzzgVar2.zze(Double.longBitsToDouble(zzyi.zzn(bArr, i12)));
                            }
                        }
                    }
                    return i8;
                }
                return i12;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzzq zzzqVar = (zzzq) zzaabVar;
                    int zzj3 = zzyi.zzj(bArr, i12, zzyhVar);
                    int i14 = zzyhVar.zza + zzj3;
                    while (zzj3 < i14) {
                        zzzqVar.zze(Float.intBitsToFloat(zzyi.zzb(bArr, zzj3)));
                        zzj3 += 4;
                    }
                    if (zzj3 == i14) {
                        return zzj3;
                    }
                    throw zzaae.zzi();
                }
                if (i5 == 5) {
                    zzzq zzzqVar2 = (zzzq) zzaabVar;
                    zzzqVar2.zze(Float.intBitsToFloat(zzyi.zzb(bArr, i)));
                    while (true) {
                        i9 = i12 + 4;
                        if (i9 < i2) {
                            i12 = zzyi.zzj(bArr, i9, zzyhVar);
                            if (i3 == zzyhVar.zza) {
                                zzzqVar2.zze(Float.intBitsToFloat(zzyi.zzb(bArr, i12)));
                            }
                        }
                    }
                    return i9;
                }
                return i12;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzaao zzaaoVar = (zzaao) zzaabVar;
                    int zzj4 = zzyi.zzj(bArr, i12, zzyhVar);
                    int i15 = zzyhVar.zza + zzj4;
                    while (zzj4 < i15) {
                        zzj4 = zzyi.zzm(bArr, zzj4, zzyhVar);
                        zzaaoVar.zzf(zzyhVar.zzb);
                    }
                    if (zzj4 == i15) {
                        return zzj4;
                    }
                    throw zzaae.zzi();
                }
                if (i5 == 0) {
                    zzaao zzaaoVar2 = (zzaao) zzaabVar;
                    int zzm = zzyi.zzm(bArr, i12, zzyhVar);
                    zzaaoVar2.zzf(zzyhVar.zzb);
                    while (zzm < i2) {
                        int zzj5 = zzyi.zzj(bArr, zzm, zzyhVar);
                        if (i3 != zzyhVar.zza) {
                            return zzm;
                        }
                        zzm = zzyi.zzm(bArr, zzj5, zzyhVar);
                        zzaaoVar2.zzf(zzyhVar.zzb);
                    }
                    return zzm;
                }
                return i12;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzyi.zzf(bArr, i12, zzaabVar, zzyhVar);
                }
                if (i5 == 0) {
                    return zzyi.zzl(i3, bArr, i, i2, zzaabVar, zzyhVar);
                }
                return i12;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzaao zzaaoVar3 = (zzaao) zzaabVar;
                    int zzj6 = zzyi.zzj(bArr, i12, zzyhVar);
                    int i16 = zzyhVar.zza + zzj6;
                    while (zzj6 < i16) {
                        zzaaoVar3.zzf(zzyi.zzn(bArr, zzj6));
                        zzj6 += 8;
                    }
                    if (zzj6 == i16) {
                        return zzj6;
                    }
                    throw zzaae.zzi();
                }
                if (i5 == 1) {
                    zzaao zzaaoVar4 = (zzaao) zzaabVar;
                    zzaaoVar4.zzf(zzyi.zzn(bArr, i));
                    while (true) {
                        i10 = i12 + 8;
                        if (i10 < i2) {
                            i12 = zzyi.zzj(bArr, i10, zzyhVar);
                            if (i3 == zzyhVar.zza) {
                                zzaaoVar4.zzf(zzyi.zzn(bArr, i12));
                            }
                        }
                    }
                    return i10;
                }
                return i12;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzzx zzzxVar = (zzzx) zzaabVar;
                    int zzj7 = zzyi.zzj(bArr, i12, zzyhVar);
                    int i17 = zzyhVar.zza + zzj7;
                    while (zzj7 < i17) {
                        zzzxVar.zzf(zzyi.zzb(bArr, zzj7));
                        zzj7 += 4;
                    }
                    if (zzj7 == i17) {
                        return zzj7;
                    }
                    throw zzaae.zzi();
                }
                if (i5 == 5) {
                    zzzx zzzxVar2 = (zzzx) zzaabVar;
                    zzzxVar2.zzf(zzyi.zzb(bArr, i));
                    while (true) {
                        i11 = i12 + 4;
                        if (i11 < i2) {
                            i12 = zzyi.zzj(bArr, i11, zzyhVar);
                            if (i3 == zzyhVar.zza) {
                                zzzxVar2.zzf(zzyi.zzb(bArr, i12));
                            }
                        }
                    }
                    return i11;
                }
                return i12;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzyj zzyjVar = (zzyj) zzaabVar;
                    zzj = zzyi.zzj(bArr, i12, zzyhVar);
                    int i18 = zzyhVar.zza + zzj;
                    while (zzj < i18) {
                        zzj = zzyi.zzm(bArr, zzj, zzyhVar);
                        zzyjVar.zze(zzyhVar.zzb != 0);
                    }
                    if (zzj != i18) {
                        throw zzaae.zzi();
                    }
                    return zzj;
                }
                if (i5 == 0) {
                    zzyj zzyjVar2 = (zzyj) zzaabVar;
                    int zzm2 = zzyi.zzm(bArr, i12, zzyhVar);
                    zzyjVar2.zze(zzyhVar.zzb != 0);
                    while (zzm2 < i2) {
                        int zzj8 = zzyi.zzj(bArr, zzm2, zzyhVar);
                        if (i3 != zzyhVar.zza) {
                            return zzm2;
                        }
                        zzm2 = zzyi.zzm(bArr, zzj8, zzyhVar);
                        zzyjVar2.zze(zzyhVar.zzb != 0);
                    }
                    return zzm2;
                }
                return i12;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) != 0) {
                        i12 = zzyi.zzj(bArr, i12, zzyhVar);
                        int i19 = zzyhVar.zza;
                        if (i19 < 0) {
                            throw zzaae.zzf();
                        }
                        if (i19 == 0) {
                            zzaabVar.add("");
                        } else {
                            int i20 = i12 + i19;
                            if (!zzaco.zzf(bArr, i12, i20)) {
                                throw zzaae.zzd();
                            }
                            zzaabVar.add(new String(bArr, i12, i19, zzaac.zza));
                            i12 = i20;
                        }
                        while (i12 < i2) {
                            int zzj9 = zzyi.zzj(bArr, i12, zzyhVar);
                            if (i3 == zzyhVar.zza) {
                                i12 = zzyi.zzj(bArr, zzj9, zzyhVar);
                                int i21 = zzyhVar.zza;
                                if (i21 < 0) {
                                    throw zzaae.zzf();
                                }
                                if (i21 == 0) {
                                    zzaabVar.add("");
                                } else {
                                    int i22 = i12 + i21;
                                    if (zzaco.zzf(bArr, i12, i22)) {
                                        zzaabVar.add(new String(bArr, i12, i21, zzaac.zza));
                                        i12 = i22;
                                    } else {
                                        throw zzaae.zzd();
                                    }
                                }
                            }
                        }
                    } else {
                        i12 = zzyi.zzj(bArr, i12, zzyhVar);
                        int i23 = zzyhVar.zza;
                        if (i23 < 0) {
                            throw zzaae.zzf();
                        }
                        if (i23 == 0) {
                            zzaabVar.add("");
                        } else {
                            zzaabVar.add(new String(bArr, i12, i23, zzaac.zza));
                            i12 += i23;
                        }
                        while (i12 < i2) {
                            int zzj10 = zzyi.zzj(bArr, i12, zzyhVar);
                            if (i3 == zzyhVar.zza) {
                                i12 = zzyi.zzj(bArr, zzj10, zzyhVar);
                                int i24 = zzyhVar.zza;
                                if (i24 < 0) {
                                    throw zzaae.zzf();
                                }
                                if (i24 == 0) {
                                    zzaabVar.add("");
                                } else {
                                    zzaabVar.add(new String(bArr, i12, i24, zzaac.zza));
                                    i12 += i24;
                                }
                            }
                        }
                    }
                }
                return i12;
            case 27:
                if (i5 == 2) {
                    return zzyi.zze(zzF(i6), i3, bArr, i, i2, zzaabVar, zzyhVar);
                }
                return i12;
            case 28:
                if (i5 == 2) {
                    int zzj11 = zzyi.zzj(bArr, i12, zzyhVar);
                    int i25 = zzyhVar.zza;
                    if (i25 < 0) {
                        throw zzaae.zzf();
                    }
                    if (i25 > bArr.length - zzj11) {
                        throw zzaae.zzi();
                    }
                    if (i25 == 0) {
                        zzaabVar.add(zzyu.zzb);
                    } else {
                        zzaabVar.add(zzyu.zzo(bArr, zzj11, i25));
                        zzj11 += i25;
                    }
                    while (zzj11 < i2) {
                        int zzj12 = zzyi.zzj(bArr, zzj11, zzyhVar);
                        if (i3 != zzyhVar.zza) {
                            return zzj11;
                        }
                        zzj11 = zzyi.zzj(bArr, zzj12, zzyhVar);
                        int i26 = zzyhVar.zza;
                        if (i26 >= 0) {
                            if (i26 > bArr.length - zzj11) {
                                throw zzaae.zzi();
                            }
                            if (i26 == 0) {
                                zzaabVar.add(zzyu.zzb);
                            } else {
                                zzaabVar.add(zzyu.zzo(bArr, zzj11, i26));
                                zzj11 += i26;
                            }
                        } else {
                            throw zzaae.zzf();
                        }
                    }
                    return zzj11;
                }
                return i12;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        zzj = zzyi.zzl(i3, bArr, i, i2, zzaabVar, zzyhVar);
                    }
                    return i12;
                }
                zzj = zzyi.zzf(bArr, i12, zzaabVar, zzyhVar);
                zzzw zzzwVar = (zzzw) t;
                zzaca zzacaVar = zzzwVar.zzc;
                if (zzacaVar == zzaca.zzc()) {
                    zzacaVar = null;
                }
                Object zzC = zzabn.zzC(i4, zzaabVar, zzE(i6), zzacaVar, this.zzo);
                if (zzC != null) {
                    zzzwVar.zzc = (zzaca) zzC;
                    return zzj;
                }
                return zzj;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzzx zzzxVar3 = (zzzx) zzaabVar;
                    int zzj13 = zzyi.zzj(bArr, i12, zzyhVar);
                    int i27 = zzyhVar.zza + zzj13;
                    while (zzj13 < i27) {
                        zzj13 = zzyi.zzj(bArr, zzj13, zzyhVar);
                        zzzxVar3.zzf(zzyx.zzs(zzyhVar.zza));
                    }
                    if (zzj13 == i27) {
                        return zzj13;
                    }
                    throw zzaae.zzi();
                }
                if (i5 == 0) {
                    zzzx zzzxVar4 = (zzzx) zzaabVar;
                    int zzj14 = zzyi.zzj(bArr, i12, zzyhVar);
                    zzzxVar4.zzf(zzyx.zzs(zzyhVar.zza));
                    while (zzj14 < i2) {
                        int zzj15 = zzyi.zzj(bArr, zzj14, zzyhVar);
                        if (i3 != zzyhVar.zza) {
                            return zzj14;
                        }
                        zzj14 = zzyi.zzj(bArr, zzj15, zzyhVar);
                        zzzxVar4.zzf(zzyx.zzs(zzyhVar.zza));
                    }
                    return zzj14;
                }
                return i12;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzaao zzaaoVar5 = (zzaao) zzaabVar;
                    int zzj16 = zzyi.zzj(bArr, i12, zzyhVar);
                    int i28 = zzyhVar.zza + zzj16;
                    while (zzj16 < i28) {
                        zzj16 = zzyi.zzm(bArr, zzj16, zzyhVar);
                        zzaaoVar5.zzf(zzyx.zzt(zzyhVar.zzb));
                    }
                    if (zzj16 == i28) {
                        return zzj16;
                    }
                    throw zzaae.zzi();
                }
                if (i5 == 0) {
                    zzaao zzaaoVar6 = (zzaao) zzaabVar;
                    int zzm3 = zzyi.zzm(bArr, i12, zzyhVar);
                    zzaaoVar6.zzf(zzyx.zzt(zzyhVar.zzb));
                    while (zzm3 < i2) {
                        int zzj17 = zzyi.zzj(bArr, zzm3, zzyhVar);
                        if (i3 != zzyhVar.zza) {
                            return zzm3;
                        }
                        zzm3 = zzyi.zzm(bArr, zzj17, zzyhVar);
                        zzaaoVar6.zzf(zzyx.zzt(zzyhVar.zzb));
                    }
                    return zzm3;
                }
                return i12;
            default:
                if (i5 == 3) {
                    zzabl zzF = zzF(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int zzc = zzyi.zzc(zzF, bArr, i, i2, i29, zzyhVar);
                    zzaabVar.add(zzyhVar.zzc);
                    while (zzc < i2) {
                        int zzj18 = zzyi.zzj(bArr, zzc, zzyhVar);
                        if (i3 != zzyhVar.zza) {
                            return zzc;
                        }
                        zzc = zzyi.zzc(zzF, bArr, zzj18, i2, i29, zzyhVar);
                        zzaabVar.add(zzyhVar.zzc);
                    }
                    return zzc;
                }
                return i12;
        }
    }

    private final int zzx(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzA(i, 0);
    }

    private final int zzy(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzA(i, i2);
    }

    private final int zzz(int i) {
        return this.zzc[i + 2];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final int zza(T t) {
        return this.zzj ? zzr(t) : zzq(t);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001a. Please report as an issue. */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final int zzb(T t) {
        int i;
        int zzc;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int zzC = zzC(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & zzC;
            int i5 = 37;
            switch (zzB(zzC)) {
                case 0:
                    i = i2 * 53;
                    zzc = zzaac.zzc(Double.doubleToLongBits(zzacj.zza(t, j)));
                    i2 = i + zzc;
                    break;
                case 1:
                    i = i2 * 53;
                    zzc = Float.floatToIntBits(zzacj.zzb(t, j));
                    i2 = i + zzc;
                    break;
                case 2:
                    i = i2 * 53;
                    zzc = zzaac.zzc(zzacj.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 3:
                    i = i2 * 53;
                    zzc = zzaac.zzc(zzacj.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 4:
                    i = i2 * 53;
                    zzc = zzacj.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 5:
                    i = i2 * 53;
                    zzc = zzaac.zzc(zzacj.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 6:
                    i = i2 * 53;
                    zzc = zzacj.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 7:
                    i = i2 * 53;
                    zzc = zzaac.zza(zzacj.zzw(t, j));
                    i2 = i + zzc;
                    break;
                case 8:
                    i = i2 * 53;
                    zzc = ((String) zzacj.zzf(t, j)).hashCode();
                    i2 = i + zzc;
                    break;
                case 9:
                    Object zzf = zzacj.zzf(t, j);
                    if (zzf != null) {
                        i5 = zzf.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    zzc = zzacj.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 11:
                    i = i2 * 53;
                    zzc = zzacj.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 12:
                    i = i2 * 53;
                    zzc = zzacj.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 13:
                    i = i2 * 53;
                    zzc = zzacj.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 14:
                    i = i2 * 53;
                    zzc = zzaac.zzc(zzacj.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 15:
                    i = i2 * 53;
                    zzc = zzacj.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 16:
                    i = i2 * 53;
                    zzc = zzaac.zzc(zzacj.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 17:
                    Object zzf2 = zzacj.zzf(t, j);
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
                    zzc = zzacj.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 50:
                    i = i2 * 53;
                    zzc = zzacj.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 51:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzaac.zzc(Double.doubleToLongBits(zzo(t, j)));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = Float.floatToIntBits(zzp(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzaac.zzc(zzD(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzaac.zzc(zzD(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzs(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzaac.zzc(zzD(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzs(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzaac.zza(zzU(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = ((String) zzacj.zzf(t, j)).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzacj.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzacj.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzs(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzs(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzs(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzaac.zzc(zzD(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzs(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzaac.zzc(zzD(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzacj.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.zzo.zzd(t).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzp.zza(t);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x042b, code lost:
    
        if (r6 == r3) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x042d, code lost:
    
        r26.putInt(r12, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0433, code lost:
    
        r3 = r9.zzl;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0437, code lost:
    
        if (r3 >= r9.zzm) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0439, code lost:
    
        r9.zzG(r12, r9.zzk[r3], r2, r9.zzo);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0445, code lost:
    
        if (r7 != 0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0449, code lost:
    
        if (r0 != r32) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0450, code lost:
    
        throw com.google.android.gms.internal.p002firebaseauthapi.zzaae.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0457, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0453, code lost:
    
        if (r0 > r32) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0455, code lost:
    
        if (r1 != r7) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x045c, code lost:
    
        throw com.google.android.gms.internal.p002firebaseauthapi.zzaae.zzg();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:103:0x0091. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzc(T t, byte[] bArr, int i, int i2, int i3, zzyh zzyhVar) throws IOException {
        Unsafe unsafe;
        int i4;
        Object obj;
        zzabc<T> zzabcVar;
        boolean z;
        int i5;
        int i6;
        int i7;
        int zzx;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Object obj2;
        zzyh zzyhVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int zzm;
        int i19;
        int i20;
        int i21;
        int i22;
        zzabc<T> zzabcVar2 = this;
        Object obj3 = t;
        byte[] bArr2 = bArr;
        int i23 = i2;
        int i24 = i3;
        zzyh zzyhVar3 = zzyhVar;
        Unsafe unsafe2 = zzb;
        int i25 = i;
        int i26 = 0;
        int i27 = -1;
        int i28 = 0;
        int i29 = 0;
        int i30 = 1048575;
        while (true) {
            if (i25 < i23) {
                int i31 = i25 + 1;
                byte b = bArr2[i25];
                if (b < 0) {
                    i7 = zzyi.zzk(b, bArr2, i31, zzyhVar3);
                    i6 = zzyhVar3.zza;
                } else {
                    i6 = b;
                    i7 = i31;
                }
                int i32 = i6 >>> 3;
                int i33 = i6 & 7;
                if (i32 > i27) {
                    zzx = zzabcVar2.zzy(i32, i28 / 3);
                } else {
                    zzx = zzabcVar2.zzx(i32);
                }
                if (zzx == -1) {
                    i8 = i7;
                    i9 = i6;
                    i10 = i29;
                    i11 = i32;
                    unsafe = unsafe2;
                    i4 = i24;
                    i12 = 0;
                } else {
                    int i34 = zzabcVar2.zzc[zzx + 1];
                    int zzB = zzB(i34);
                    int i35 = i6;
                    int i36 = i7;
                    long j = i34 & 1048575;
                    if (zzB <= 17) {
                        int i37 = zzabcVar2.zzc[zzx + 2];
                        int i38 = 1 << (i37 >>> 20);
                        int i39 = i37 & 1048575;
                        if (i39 != i30) {
                            i14 = zzx;
                            if (i30 != 1048575) {
                                unsafe2.putInt(obj3, i30, i29);
                            }
                            i29 = unsafe2.getInt(obj3, i39);
                            i15 = i39;
                        } else {
                            i14 = zzx;
                            i15 = i30;
                        }
                        int i40 = i29;
                        switch (zzB) {
                            case 0:
                                i16 = i35;
                                i8 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 1) {
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    zzacj.zzo(obj3, j, Double.longBitsToDouble(zzyi.zzn(bArr2, i8)));
                                    i25 = i8 + 8;
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 1:
                                i16 = i35;
                                i8 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 5) {
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    zzacj.zzp(obj3, j, Float.intBitsToFloat(zzyi.zzb(bArr2, i8)));
                                    i25 = i8 + 4;
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 2:
                            case 3:
                                i16 = i35;
                                i8 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 0) {
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    zzm = zzyi.zzm(bArr2, i8, zzyhVar3);
                                    unsafe2.putLong(t, j, zzyhVar3.zzb);
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i25 = zzm;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 4:
                            case 11:
                                i16 = i35;
                                i8 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 0) {
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    i25 = zzyi.zzj(bArr2, i8, zzyhVar3);
                                    unsafe2.putInt(obj3, j, zzyhVar3.zza);
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 5:
                            case 14:
                                i16 = i35;
                                i19 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 1) {
                                    i8 = i19;
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    unsafe2.putLong(t, j, zzyi.zzn(bArr2, i19));
                                    i25 = i19 + 8;
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 6:
                            case 13:
                                i16 = i35;
                                i19 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 5) {
                                    i8 = i19;
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    unsafe2.putInt(obj3, j, zzyi.zzb(bArr2, i19));
                                    i25 = i19 + 4;
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 7:
                                i16 = i35;
                                i19 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 0) {
                                    i8 = i19;
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    i25 = zzyi.zzm(bArr2, i19, zzyhVar3);
                                    zzacj.zzm(obj3, j, zzyhVar3.zzb != 0);
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 8:
                                i16 = i35;
                                i19 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 2) {
                                    i8 = i19;
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    if ((536870912 & i34) == 0) {
                                        i25 = zzyi.zzg(bArr2, i19, zzyhVar3);
                                    } else {
                                        i25 = zzyi.zzh(bArr2, i19, zzyhVar3);
                                    }
                                    unsafe2.putObject(obj3, j, zzyhVar3.zzc);
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 9:
                                i16 = i35;
                                i19 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 2) {
                                    i8 = i19;
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    i25 = zzyi.zzd(zzabcVar2.zzF(i18), bArr2, i19, i23, zzyhVar3);
                                    if ((i40 & i38) == 0) {
                                        unsafe2.putObject(obj3, j, zzyhVar3.zzc);
                                    } else {
                                        unsafe2.putObject(obj3, j, zzaac.zzg(unsafe2.getObject(obj3, j), zzyhVar3.zzc));
                                    }
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 10:
                                i16 = i35;
                                i19 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 2) {
                                    i8 = i19;
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    i25 = zzyi.zza(bArr2, i19, zzyhVar3);
                                    unsafe2.putObject(obj3, j, zzyhVar3.zzc);
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 12:
                                i16 = i35;
                                i19 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 0) {
                                    i8 = i19;
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    i25 = zzyi.zzj(bArr2, i19, zzyhVar3);
                                    int i41 = zzyhVar3.zza;
                                    zzaaa zzE = zzabcVar2.zzE(i18);
                                    if (zzE == null || zzE.zza()) {
                                        unsafe2.putInt(obj3, j, i41);
                                        i29 = i40 | i38;
                                        i28 = i18;
                                        i26 = i16;
                                        i27 = i17;
                                        i30 = i15;
                                        i24 = i3;
                                    } else {
                                        zzd(t).zzh(i16, Long.valueOf(i41));
                                        i29 = i40;
                                        i28 = i18;
                                        i26 = i16;
                                        i27 = i17;
                                        i30 = i15;
                                        i24 = i3;
                                    }
                                }
                                break;
                            case 15:
                                i16 = i35;
                                i19 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 0) {
                                    i8 = i19;
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    i25 = zzyi.zzj(bArr2, i19, zzyhVar3);
                                    unsafe2.putInt(obj3, j, zzyx.zzs(zzyhVar3.zza));
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            case 16:
                                if (i33 != 0) {
                                    i16 = i35;
                                    i17 = i32;
                                    i18 = i14;
                                    i8 = i36;
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    zzm = zzyi.zzm(bArr2, i36, zzyhVar3);
                                    i16 = i35;
                                    i17 = i32;
                                    i18 = i14;
                                    unsafe2.putLong(t, j, zzyx.zzt(zzyhVar3.zzb));
                                    i29 = i40 | i38;
                                    i28 = i18;
                                    i25 = zzm;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                            default:
                                i16 = i35;
                                i8 = i36;
                                i17 = i32;
                                i18 = i14;
                                if (i33 != 3) {
                                    i10 = i40;
                                    i12 = i18;
                                    unsafe = unsafe2;
                                    i9 = i16;
                                    i11 = i17;
                                    i30 = i15;
                                    i4 = i3;
                                    break;
                                } else {
                                    i25 = zzyi.zzc(zzabcVar2.zzF(i18), bArr, i8, i2, (i17 << 3) | 4, zzyhVar);
                                    if ((i40 & i38) == 0) {
                                        unsafe2.putObject(obj3, j, zzyhVar3.zzc);
                                    } else {
                                        unsafe2.putObject(obj3, j, zzaac.zzg(unsafe2.getObject(obj3, j), zzyhVar3.zzc));
                                    }
                                    i29 = i40 | i38;
                                    bArr2 = bArr;
                                    i23 = i2;
                                    i28 = i18;
                                    i26 = i16;
                                    i27 = i17;
                                    i30 = i15;
                                    i24 = i3;
                                }
                        }
                    } else {
                        i17 = i32;
                        int i42 = zzx;
                        if (zzB != 27) {
                            i10 = i29;
                            i20 = i30;
                            if (zzB <= 49) {
                                i12 = i42;
                                i11 = i17;
                                unsafe = unsafe2;
                                i22 = i35;
                                i25 = zzw(t, bArr, i36, i2, i35, i17, i33, i12, i34, zzB, j, zzyhVar);
                                if (i25 != i36) {
                                    zzabcVar2 = this;
                                    obj3 = t;
                                    bArr2 = bArr;
                                    i23 = i2;
                                    i24 = i3;
                                    zzyhVar3 = zzyhVar;
                                    i29 = i10;
                                    i28 = i12;
                                    i26 = i22;
                                    i27 = i11;
                                    i30 = i20;
                                    unsafe2 = unsafe;
                                } else {
                                    i4 = i3;
                                    i8 = i25;
                                    i9 = i22;
                                    i30 = i20;
                                }
                            } else {
                                i21 = i36;
                                i12 = i42;
                                unsafe = unsafe2;
                                i11 = i17;
                                i22 = i35;
                                if (zzB != 50) {
                                    i25 = zzu(t, bArr, i21, i2, i22, i11, i33, i34, zzB, j, i12, zzyhVar);
                                    if (i25 != i21) {
                                        zzabcVar2 = this;
                                        obj3 = t;
                                        bArr2 = bArr;
                                        i23 = i2;
                                        i24 = i3;
                                        zzyhVar3 = zzyhVar;
                                        i29 = i10;
                                        i28 = i12;
                                        i26 = i22;
                                        i27 = i11;
                                        i30 = i20;
                                        unsafe2 = unsafe;
                                    } else {
                                        i4 = i3;
                                        i8 = i25;
                                        i9 = i22;
                                        i30 = i20;
                                    }
                                } else if (i33 == 2) {
                                    i25 = zzt(t, bArr, i21, i2, i12, j, zzyhVar);
                                    if (i25 != i21) {
                                        zzabcVar2 = this;
                                        obj3 = t;
                                        bArr2 = bArr;
                                        i23 = i2;
                                        i24 = i3;
                                        zzyhVar3 = zzyhVar;
                                        i29 = i10;
                                        i28 = i12;
                                        i26 = i22;
                                        i27 = i11;
                                        i30 = i20;
                                        unsafe2 = unsafe;
                                    } else {
                                        i4 = i3;
                                        i8 = i25;
                                        i9 = i22;
                                        i30 = i20;
                                    }
                                }
                            }
                        } else if (i33 == 2) {
                            zzaab zzaabVar = (zzaab) unsafe2.getObject(obj3, j);
                            if (!zzaabVar.zzc()) {
                                int size = zzaabVar.size();
                                zzaabVar = zzaabVar.zzd(size == 0 ? 10 : size + size);
                                unsafe2.putObject(obj3, j, zzaabVar);
                            }
                            i26 = i35;
                            i15 = i30;
                            i25 = zzyi.zze(zzabcVar2.zzF(i42), i26, bArr, i36, i2, zzaabVar, zzyhVar);
                            bArr2 = bArr;
                            i23 = i2;
                            i28 = i42;
                            i29 = i29;
                            i27 = i17;
                            i30 = i15;
                            i24 = i3;
                        } else {
                            i10 = i29;
                            i20 = i30;
                            i21 = i36;
                            i12 = i42;
                            unsafe = unsafe2;
                            i11 = i17;
                            i22 = i35;
                        }
                        i4 = i3;
                        i8 = i21;
                        i9 = i22;
                        i30 = i20;
                    }
                }
                if (i9 != i4 || i4 == 0) {
                    if (this.zzh) {
                        zzyhVar2 = zzyhVar;
                        if (zzyhVar2.zzd != zzzj.zza()) {
                            i13 = i11;
                            if (zzyhVar2.zzd.zzb(this.zzg, i13) == null) {
                                i25 = zzyi.zzi(i9, bArr, i8, i2, zzd(t), zzyhVar);
                                obj2 = t;
                                i23 = i2;
                                i26 = i9;
                                zzabcVar2 = this;
                                zzyhVar3 = zzyhVar2;
                                i27 = i13;
                                obj3 = obj2;
                                i29 = i10;
                                i28 = i12;
                                unsafe2 = unsafe;
                                bArr2 = bArr;
                                i24 = i4;
                            } else {
                                throw null;
                            }
                        } else {
                            obj2 = t;
                        }
                    } else {
                        obj2 = t;
                        zzyhVar2 = zzyhVar;
                    }
                    i13 = i11;
                    i25 = zzyi.zzi(i9, bArr, i8, i2, zzd(t), zzyhVar);
                    i23 = i2;
                    i26 = i9;
                    zzabcVar2 = this;
                    zzyhVar3 = zzyhVar2;
                    i27 = i13;
                    obj3 = obj2;
                    i29 = i10;
                    i28 = i12;
                    unsafe2 = unsafe;
                    bArr2 = bArr;
                    i24 = i4;
                } else {
                    i5 = 1048575;
                    zzabcVar = this;
                    obj = t;
                    i25 = i8;
                    i26 = i9;
                    i29 = i10;
                    z = false;
                }
            } else {
                unsafe = unsafe2;
                i4 = i24;
                obj = obj3;
                zzabcVar = zzabcVar2;
                z = false;
                i5 = 1048575;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final T zze() {
        return (T) ((zzzw) this.zzg).zzj(4, null, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzf(T t) {
        int i;
        int i2 = this.zzl;
        while (true) {
            i = this.zzm;
            if (i2 >= i) {
                break;
            }
            long zzC = zzC(this.zzk[i2]) & 1048575;
            Object zzf = zzacj.zzf(t, zzC);
            if (zzf != null) {
                ((zzaat) zzf).zzc();
                zzacj.zzs(t, zzC, zzf);
            }
            i2++;
        }
        int length = this.zzk.length;
        while (i < length) {
            this.zzn.zzb(t, this.zzk[i]);
            i++;
        }
        this.zzo.zzm(t);
        if (this.zzh) {
            this.zzp.zze(t);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0086. Please report as an issue. */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzh(T t, zzabk zzabkVar, zzzj zzzjVar) throws IOException {
        Objects.requireNonNull(zzzjVar);
        zzabz zzabzVar = this.zzo;
        zzzk<?> zzzkVar = this.zzp;
        zzzo<?> zzzoVar = null;
        Object obj = null;
        while (true) {
            try {
                int zzc = zzabkVar.zzc();
                int zzx = zzx(zzc);
                if (zzx >= 0) {
                    int zzC = zzC(zzx);
                    try {
                        switch (zzB(zzC)) {
                            case 0:
                                zzacj.zzo(t, zzC & 1048575, zzabkVar.zza());
                                zzM(t, zzx);
                                break;
                            case 1:
                                zzacj.zzp(t, zzC & 1048575, zzabkVar.zzb());
                                zzM(t, zzx);
                                break;
                            case 2:
                                zzacj.zzr(t, zzC & 1048575, zzabkVar.zzl());
                                zzM(t, zzx);
                                break;
                            case 3:
                                zzacj.zzr(t, zzC & 1048575, zzabkVar.zzo());
                                zzM(t, zzx);
                                break;
                            case 4:
                                zzacj.zzq(t, zzC & 1048575, zzabkVar.zzg());
                                zzM(t, zzx);
                                break;
                            case 5:
                                zzacj.zzr(t, zzC & 1048575, zzabkVar.zzk());
                                zzM(t, zzx);
                                break;
                            case 6:
                                zzacj.zzq(t, zzC & 1048575, zzabkVar.zzf());
                                zzM(t, zzx);
                                break;
                            case 7:
                                zzacj.zzm(t, zzC & 1048575, zzabkVar.zzN());
                                zzM(t, zzx);
                                break;
                            case 8:
                                zzL(t, zzC, zzabkVar);
                                zzM(t, zzx);
                                break;
                            case 9:
                                if (zzQ(t, zzx)) {
                                    long j = zzC & 1048575;
                                    zzacj.zzs(t, j, zzaac.zzg(zzacj.zzf(t, j), zzabkVar.zzs(zzF(zzx), zzzjVar)));
                                    break;
                                } else {
                                    zzacj.zzs(t, zzC & 1048575, zzabkVar.zzs(zzF(zzx), zzzjVar));
                                    zzM(t, zzx);
                                    break;
                                }
                            case 10:
                                zzacj.zzs(t, zzC & 1048575, zzabkVar.zzp());
                                zzM(t, zzx);
                                break;
                            case 11:
                                zzacj.zzq(t, zzC & 1048575, zzabkVar.zzj());
                                zzM(t, zzx);
                                break;
                            case 12:
                                int zze = zzabkVar.zze();
                                zzaaa zzE = zzE(zzx);
                                if (zzE != null && !zzE.zza()) {
                                    obj = zzabn.zzD(zzc, zze, obj, zzabzVar);
                                    break;
                                }
                                zzacj.zzq(t, zzC & 1048575, zze);
                                zzM(t, zzx);
                                break;
                            case 13:
                                zzacj.zzq(t, zzC & 1048575, zzabkVar.zzh());
                                zzM(t, zzx);
                                break;
                            case 14:
                                zzacj.zzr(t, zzC & 1048575, zzabkVar.zzm());
                                zzM(t, zzx);
                                break;
                            case 15:
                                zzacj.zzq(t, zzC & 1048575, zzabkVar.zzi());
                                zzM(t, zzx);
                                break;
                            case 16:
                                zzacj.zzr(t, zzC & 1048575, zzabkVar.zzn());
                                zzM(t, zzx);
                                break;
                            case 17:
                                if (zzQ(t, zzx)) {
                                    long j2 = zzC & 1048575;
                                    zzacj.zzs(t, j2, zzaac.zzg(zzacj.zzf(t, j2), zzabkVar.zzr(zzF(zzx), zzzjVar)));
                                    break;
                                } else {
                                    zzacj.zzs(t, zzC & 1048575, zzabkVar.zzr(zzF(zzx), zzzjVar));
                                    zzM(t, zzx);
                                    break;
                                }
                            case 18:
                                zzabkVar.zzx(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 19:
                                zzabkVar.zzB(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 20:
                                zzabkVar.zzE(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 21:
                                zzabkVar.zzM(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 22:
                                zzabkVar.zzD(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 23:
                                zzabkVar.zzA(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 24:
                                zzabkVar.zzz(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 25:
                                zzabkVar.zzv(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 26:
                                if (zzP(zzC)) {
                                    ((zzyy) zzabkVar).zzK(this.zzn.zza(t, zzC & 1048575), true);
                                    break;
                                } else {
                                    ((zzyy) zzabkVar).zzK(this.zzn.zza(t, zzC & 1048575), false);
                                    break;
                                }
                            case 27:
                                zzabkVar.zzF(this.zzn.zza(t, zzC & 1048575), zzF(zzx), zzzjVar);
                                break;
                            case 28:
                                zzabkVar.zzw(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 29:
                                zzabkVar.zzL(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 30:
                                List<Integer> zza2 = this.zzn.zza(t, zzC & 1048575);
                                zzabkVar.zzy(zza2);
                                obj = zzabn.zzC(zzc, zza2, zzE(zzx), obj, zzabzVar);
                                break;
                            case 31:
                                zzabkVar.zzG(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 32:
                                zzabkVar.zzH(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 33:
                                zzabkVar.zzI(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 34:
                                zzabkVar.zzJ(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 35:
                                zzabkVar.zzx(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 36:
                                zzabkVar.zzB(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 37:
                                zzabkVar.zzE(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 38:
                                zzabkVar.zzM(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 39:
                                zzabkVar.zzD(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 40:
                                zzabkVar.zzA(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 41:
                                zzabkVar.zzz(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 42:
                                zzabkVar.zzv(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 43:
                                zzabkVar.zzL(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 44:
                                List<Integer> zza3 = this.zzn.zza(t, zzC & 1048575);
                                zzabkVar.zzy(zza3);
                                obj = zzabn.zzC(zzc, zza3, zzE(zzx), obj, zzabzVar);
                                break;
                            case 45:
                                zzabkVar.zzG(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 46:
                                zzabkVar.zzH(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 47:
                                zzabkVar.zzI(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 48:
                                zzabkVar.zzJ(this.zzn.zza(t, zzC & 1048575));
                                break;
                            case 49:
                                zzabkVar.zzC(this.zzn.zza(t, zzC & 1048575), zzF(zzx), zzzjVar);
                                break;
                            case 50:
                                Object zzH = zzH(zzx);
                                long zzC2 = zzC(zzx) & 1048575;
                                Object zzf = zzacj.zzf(t, zzC2);
                                if (zzf == null) {
                                    zzf = zzaat.zza().zzb();
                                    zzacj.zzs(t, zzC2, zzf);
                                } else if (zzaau.zzb(zzf)) {
                                    Object zzb2 = zzaat.zza().zzb();
                                    zzaau.zzc(zzb2, zzf);
                                    zzacj.zzs(t, zzC2, zzb2);
                                    zzf = zzb2;
                                }
                                throw null;
                                break;
                            case 51:
                                zzacj.zzs(t, zzC & 1048575, Double.valueOf(zzabkVar.zza()));
                                zzN(t, zzc, zzx);
                                break;
                            case 52:
                                zzacj.zzs(t, zzC & 1048575, Float.valueOf(zzabkVar.zzb()));
                                zzN(t, zzc, zzx);
                                break;
                            case 53:
                                zzacj.zzs(t, zzC & 1048575, Long.valueOf(zzabkVar.zzl()));
                                zzN(t, zzc, zzx);
                                break;
                            case 54:
                                zzacj.zzs(t, zzC & 1048575, Long.valueOf(zzabkVar.zzo()));
                                zzN(t, zzc, zzx);
                                break;
                            case 55:
                                zzacj.zzs(t, zzC & 1048575, Integer.valueOf(zzabkVar.zzg()));
                                zzN(t, zzc, zzx);
                                break;
                            case 56:
                                zzacj.zzs(t, zzC & 1048575, Long.valueOf(zzabkVar.zzk()));
                                zzN(t, zzc, zzx);
                                break;
                            case 57:
                                zzacj.zzs(t, zzC & 1048575, Integer.valueOf(zzabkVar.zzf()));
                                zzN(t, zzc, zzx);
                                break;
                            case 58:
                                zzacj.zzs(t, zzC & 1048575, Boolean.valueOf(zzabkVar.zzN()));
                                zzN(t, zzc, zzx);
                                break;
                            case 59:
                                zzL(t, zzC, zzabkVar);
                                zzN(t, zzc, zzx);
                                break;
                            case 60:
                                if (zzT(t, zzc, zzx)) {
                                    long j3 = zzC & 1048575;
                                    zzacj.zzs(t, j3, zzaac.zzg(zzacj.zzf(t, j3), zzabkVar.zzs(zzF(zzx), zzzjVar)));
                                } else {
                                    zzacj.zzs(t, zzC & 1048575, zzabkVar.zzs(zzF(zzx), zzzjVar));
                                    zzM(t, zzx);
                                }
                                zzN(t, zzc, zzx);
                                break;
                            case 61:
                                zzacj.zzs(t, zzC & 1048575, zzabkVar.zzp());
                                zzN(t, zzc, zzx);
                                break;
                            case 62:
                                zzacj.zzs(t, zzC & 1048575, Integer.valueOf(zzabkVar.zzj()));
                                zzN(t, zzc, zzx);
                                break;
                            case 63:
                                int zze2 = zzabkVar.zze();
                                zzaaa zzE2 = zzE(zzx);
                                if (zzE2 != null && !zzE2.zza()) {
                                    obj = zzabn.zzD(zzc, zze2, obj, zzabzVar);
                                    break;
                                }
                                zzacj.zzs(t, zzC & 1048575, Integer.valueOf(zze2));
                                zzN(t, zzc, zzx);
                                break;
                            case 64:
                                zzacj.zzs(t, zzC & 1048575, Integer.valueOf(zzabkVar.zzh()));
                                zzN(t, zzc, zzx);
                                break;
                            case 65:
                                zzacj.zzs(t, zzC & 1048575, Long.valueOf(zzabkVar.zzm()));
                                zzN(t, zzc, zzx);
                                break;
                            case 66:
                                zzacj.zzs(t, zzC & 1048575, Integer.valueOf(zzabkVar.zzi()));
                                zzN(t, zzc, zzx);
                                break;
                            case 67:
                                zzacj.zzs(t, zzC & 1048575, Long.valueOf(zzabkVar.zzn()));
                                zzN(t, zzc, zzx);
                                break;
                            case 68:
                                zzacj.zzs(t, zzC & 1048575, zzabkVar.zzr(zzF(zzx), zzzjVar));
                                zzN(t, zzc, zzx);
                                break;
                            default:
                                if (obj == null) {
                                    obj = zzabzVar.zzf();
                                }
                                if (!zzabzVar.zzp(obj, zzabkVar)) {
                                    for (int i = this.zzl; i < this.zzm; i++) {
                                        obj = zzG(t, this.zzk[i], obj, zzabzVar);
                                    }
                                    if (obj != null) {
                                        zzabzVar.zzn(t, obj);
                                        return;
                                    }
                                    return;
                                }
                                break;
                        }
                    } catch (zzaad unused) {
                        zzabzVar.zzq(zzabkVar);
                        if (obj == null) {
                            obj = zzabzVar.zzc(t);
                        }
                        if (!zzabzVar.zzp(obj, zzabkVar)) {
                            for (int i2 = this.zzl; i2 < this.zzm; i2++) {
                                obj = zzG(t, this.zzk[i2], obj, zzabzVar);
                            }
                            if (obj != null) {
                                zzabzVar.zzn(t, obj);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (zzc == Integer.MAX_VALUE) {
                        for (int i3 = this.zzl; i3 < this.zzm; i3++) {
                            obj = zzG(t, this.zzk[i3], obj, zzabzVar);
                        }
                        if (obj != null) {
                            zzabzVar.zzn(t, obj);
                            return;
                        }
                        return;
                    }
                    Object zzc2 = !this.zzh ? null : zzzkVar.zzc(zzzjVar, this.zzg, zzc);
                    if (zzc2 != null) {
                        if (zzzoVar == null) {
                            zzzoVar = zzzkVar.zzb(t);
                        }
                        zzzo<?> zzzoVar2 = zzzoVar;
                        obj = zzzkVar.zzd(zzabkVar, zzc2, zzzjVar, zzzoVar2, obj, zzabzVar);
                        zzzoVar = zzzoVar2;
                    } else {
                        zzabzVar.zzq(zzabkVar);
                        if (obj == null) {
                            obj = zzabzVar.zzc(t);
                        }
                        if (!zzabzVar.zzp(obj, zzabkVar)) {
                            for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                                obj = zzG(t, this.zzk[i4], obj, zzabzVar);
                            }
                            if (obj != null) {
                                zzabzVar.zzn(t, obj);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                    obj = zzG(t, this.zzk[i5], obj, zzabzVar);
                }
                if (obj != null) {
                    zzabzVar.zzn(t, obj);
                }
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzi(T t, byte[] bArr, int i, int i2, zzyh zzyhVar) throws IOException {
        if (this.zzj) {
            zzv(t, bArr, i, i2, zzyhVar);
        } else {
            zzc(t, bArr, i, i2, 0, zzyhVar);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzj(T t, T t2) {
        int i;
        boolean zzH;
        int length = this.zzc.length;
        while (i < length) {
            int zzC = zzC(i);
            long j = zzC & 1048575;
            switch (zzB(zzC)) {
                case 0:
                    i = (zzO(t, t2, i) && Double.doubleToLongBits(zzacj.zza(t, j)) == Double.doubleToLongBits(zzacj.zza(t2, j))) ? i + 3 : 0;
                    return false;
                case 1:
                    if (zzO(t, t2, i) && Float.floatToIntBits(zzacj.zzb(t, j)) == Float.floatToIntBits(zzacj.zzb(t2, j))) {
                    }
                    return false;
                case 2:
                    if (zzO(t, t2, i) && zzacj.zzd(t, j) == zzacj.zzd(t2, j)) {
                    }
                    return false;
                case 3:
                    if (zzO(t, t2, i) && zzacj.zzd(t, j) == zzacj.zzd(t2, j)) {
                    }
                    return false;
                case 4:
                    if (zzO(t, t2, i) && zzacj.zzc(t, j) == zzacj.zzc(t2, j)) {
                    }
                    return false;
                case 5:
                    if (zzO(t, t2, i) && zzacj.zzd(t, j) == zzacj.zzd(t2, j)) {
                    }
                    return false;
                case 6:
                    if (zzO(t, t2, i) && zzacj.zzc(t, j) == zzacj.zzc(t2, j)) {
                    }
                    return false;
                case 7:
                    if (zzO(t, t2, i) && zzacj.zzw(t, j) == zzacj.zzw(t2, j)) {
                    }
                    return false;
                case 8:
                    if (zzO(t, t2, i) && zzabn.zzH(zzacj.zzf(t, j), zzacj.zzf(t2, j))) {
                    }
                    return false;
                case 9:
                    if (zzO(t, t2, i) && zzabn.zzH(zzacj.zzf(t, j), zzacj.zzf(t2, j))) {
                    }
                    return false;
                case 10:
                    if (zzO(t, t2, i) && zzabn.zzH(zzacj.zzf(t, j), zzacj.zzf(t2, j))) {
                    }
                    return false;
                case 11:
                    if (zzO(t, t2, i) && zzacj.zzc(t, j) == zzacj.zzc(t2, j)) {
                    }
                    return false;
                case 12:
                    if (zzO(t, t2, i) && zzacj.zzc(t, j) == zzacj.zzc(t2, j)) {
                    }
                    return false;
                case 13:
                    if (zzO(t, t2, i) && zzacj.zzc(t, j) == zzacj.zzc(t2, j)) {
                    }
                    return false;
                case 14:
                    if (zzO(t, t2, i) && zzacj.zzd(t, j) == zzacj.zzd(t2, j)) {
                    }
                    return false;
                case 15:
                    if (zzO(t, t2, i) && zzacj.zzc(t, j) == zzacj.zzc(t2, j)) {
                    }
                    return false;
                case 16:
                    if (zzO(t, t2, i) && zzacj.zzd(t, j) == zzacj.zzd(t2, j)) {
                    }
                    return false;
                case 17:
                    if (zzO(t, t2, i) && zzabn.zzH(zzacj.zzf(t, j), zzacj.zzf(t2, j))) {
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
                    zzH = zzabn.zzH(zzacj.zzf(t, j), zzacj.zzf(t2, j));
                    if (zzH) {
                        return false;
                    }
                case 50:
                    zzH = zzabn.zzH(zzacj.zzf(t, j), zzacj.zzf(t2, j));
                    if (zzH) {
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
                    long zzz = zzz(i) & 1048575;
                    if (zzacj.zzc(t, zzz) == zzacj.zzc(t2, zzz) && zzabn.zzH(zzacj.zzf(t, j), zzacj.zzf(t2, j))) {
                    }
                    return false;
                default:
            }
        }
        if (!this.zzo.zzd(t).equals(this.zzo.zzd(t2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zza(t);
        this.zzp.zza(t2);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final boolean zzk(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzl) {
            int i6 = this.zzk[i5];
            int i7 = this.zzc[i6];
            int zzC = zzC(i6);
            int i8 = this.zzc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = zzb.getInt(t, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i3;
                i2 = i4;
            }
            if ((268435456 & zzC) != 0 && !zzR(t, i6, i, i2, i10)) {
                return false;
            }
            int zzB = zzB(zzC);
            if (zzB != 9 && zzB != 17) {
                if (zzB != 27) {
                    if (zzB == 60 || zzB == 68) {
                        if (zzT(t, i7, i6) && !zzS(t, zzC, zzF(i6))) {
                            return false;
                        }
                    } else if (zzB != 49) {
                        if (zzB == 50 && !((zzaat) zzacj.zzf(t, zzC & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzacj.zzf(t, zzC & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzabl zzF = zzF(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzF.zzk(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (zzR(t, i6, i, i2, i10) && !zzS(t, zzC, zzF(i6))) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzn(T t, zzzf zzzfVar) throws IOException {
        if (!this.zzj) {
            zzV(t, zzzfVar);
            return;
        }
        if (!this.zzh) {
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int zzC = zzC(i);
                int i2 = this.zzc[i];
                switch (zzB(zzC)) {
                    case 0:
                        if (zzQ(t, i)) {
                            zzzfVar.zzf(i2, zzacj.zza(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzQ(t, i)) {
                            zzzfVar.zzo(i2, zzacj.zzb(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzQ(t, i)) {
                            zzzfVar.zzt(i2, zzacj.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzQ(t, i)) {
                            zzzfVar.zzJ(i2, zzacj.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzQ(t, i)) {
                            zzzfVar.zzr(i2, zzacj.zzc(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzQ(t, i)) {
                            zzzfVar.zzm(i2, zzacj.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzQ(t, i)) {
                            zzzfVar.zzk(i2, zzacj.zzc(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzQ(t, i)) {
                            zzzfVar.zzb(i2, zzacj.zzw(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzQ(t, i)) {
                            zzX(i2, zzacj.zzf(t, zzC & 1048575), zzzfVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (zzQ(t, i)) {
                            zzzfVar.zzv(i2, zzacj.zzf(t, zzC & 1048575), zzF(i));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (zzQ(t, i)) {
                            zzzfVar.zzd(i2, (zzyu) zzacj.zzf(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzQ(t, i)) {
                            zzzfVar.zzH(i2, zzacj.zzc(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzQ(t, i)) {
                            zzzfVar.zzi(i2, zzacj.zzc(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzQ(t, i)) {
                            zzzfVar.zzw(i2, zzacj.zzc(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzQ(t, i)) {
                            zzzfVar.zzy(i2, zzacj.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzQ(t, i)) {
                            zzzfVar.zzA(i2, zzacj.zzc(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzQ(t, i)) {
                            zzzfVar.zzC(i2, zzacj.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (zzQ(t, i)) {
                            zzzfVar.zzq(i2, zzacj.zzf(t, zzC & 1048575), zzF(i));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        zzabn.zzL(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 19:
                        zzabn.zzP(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 20:
                        zzabn.zzS(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 21:
                        zzabn.zzaa(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 22:
                        zzabn.zzR(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 23:
                        zzabn.zzO(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 24:
                        zzabn.zzN(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 25:
                        zzabn.zzJ(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 26:
                        zzabn.zzY(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar);
                        break;
                    case 27:
                        zzabn.zzT(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, zzF(i));
                        break;
                    case 28:
                        zzabn.zzK(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar);
                        break;
                    case 29:
                        zzabn.zzZ(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 30:
                        zzabn.zzM(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 31:
                        zzabn.zzU(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 32:
                        zzabn.zzV(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 33:
                        zzabn.zzW(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 34:
                        zzabn.zzX(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, false);
                        break;
                    case 35:
                        zzabn.zzL(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 36:
                        zzabn.zzP(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 37:
                        zzabn.zzS(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 38:
                        zzabn.zzaa(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 39:
                        zzabn.zzR(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 40:
                        zzabn.zzO(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 41:
                        zzabn.zzN(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 42:
                        zzabn.zzJ(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 43:
                        zzabn.zzZ(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 44:
                        zzabn.zzM(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 45:
                        zzabn.zzU(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 46:
                        zzabn.zzV(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 47:
                        zzabn.zzW(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 48:
                        zzabn.zzX(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, true);
                        break;
                    case 49:
                        zzabn.zzQ(this.zzc[i], (List) zzacj.zzf(t, zzC & 1048575), zzzfVar, zzF(i));
                        break;
                    case 50:
                        zzW(zzzfVar, i2, zzacj.zzf(t, zzC & 1048575), i);
                        break;
                    case 51:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzf(i2, zzo(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzo(i2, zzp(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzt(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzJ(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzr(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzm(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzk(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzb(i2, zzU(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (zzT(t, i2, i)) {
                            zzX(i2, zzacj.zzf(t, zzC & 1048575), zzzfVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzv(i2, zzacj.zzf(t, zzC & 1048575), zzF(i));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzd(i2, (zzyu) zzacj.zzf(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzH(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzi(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzw(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzy(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzA(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzC(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (zzT(t, i2, i)) {
                            zzzfVar.zzq(i2, zzacj.zzf(t, zzC & 1048575), zzF(i));
                            break;
                        } else {
                            break;
                        }
                }
            }
            zzabz<?, ?> zzabzVar = this.zzo;
            zzabzVar.zzr(zzabzVar.zzd(t), zzzfVar);
            return;
        }
        this.zzp.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabl
    public final void zzg(T t, T t2) {
        Objects.requireNonNull(t2);
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzC = zzC(i);
            long j = 1048575 & zzC;
            int i2 = this.zzc[i];
            switch (zzB(zzC)) {
                case 0:
                    if (zzQ(t2, i)) {
                        zzacj.zzo(t, j, zzacj.zza(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzQ(t2, i)) {
                        zzacj.zzp(t, j, zzacj.zzb(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzQ(t2, i)) {
                        zzacj.zzr(t, j, zzacj.zzd(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzQ(t2, i)) {
                        zzacj.zzr(t, j, zzacj.zzd(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzQ(t2, i)) {
                        zzacj.zzq(t, j, zzacj.zzc(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzQ(t2, i)) {
                        zzacj.zzr(t, j, zzacj.zzd(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzQ(t2, i)) {
                        zzacj.zzq(t, j, zzacj.zzc(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzQ(t2, i)) {
                        zzacj.zzm(t, j, zzacj.zzw(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzQ(t2, i)) {
                        zzacj.zzs(t, j, zzacj.zzf(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzJ(t, t2, i);
                    break;
                case 10:
                    if (zzQ(t2, i)) {
                        zzacj.zzs(t, j, zzacj.zzf(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzQ(t2, i)) {
                        zzacj.zzq(t, j, zzacj.zzc(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzQ(t2, i)) {
                        zzacj.zzq(t, j, zzacj.zzc(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzQ(t2, i)) {
                        zzacj.zzq(t, j, zzacj.zzc(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzQ(t2, i)) {
                        zzacj.zzr(t, j, zzacj.zzd(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzQ(t2, i)) {
                        zzacj.zzq(t, j, zzacj.zzc(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzQ(t2, i)) {
                        zzacj.zzr(t, j, zzacj.zzd(t2, j));
                        zzM(t, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzJ(t, t2, i);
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
                    this.zzn.zzc(t, t2, j);
                    break;
                case 50:
                    zzabn.zzI(this.zzr, t, t2, j);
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
                    if (zzT(t2, i2, i)) {
                        zzacj.zzs(t, j, zzacj.zzf(t2, j));
                        zzN(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzK(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzT(t2, i2, i)) {
                        zzacj.zzs(t, j, zzacj.zzf(t2, j));
                        zzN(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzK(t, t2, i);
                    break;
            }
        }
        zzabn.zzF(this.zzo, t, t2);
        if (this.zzh) {
            zzabn.zzE(this.zzp, t, t2);
        }
    }
}
