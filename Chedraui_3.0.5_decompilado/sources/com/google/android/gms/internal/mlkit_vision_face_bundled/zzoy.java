package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.adobe.xmp.options.PropertyOptions;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzoy<T> implements zzph<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzqf.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzov zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzoj zzm;
    private final zzpv<?, ?> zzn;
    private final zzne<?> zzo;
    private final zzpb zzp;
    private final zzoq zzq;

    /* JADX WARN: Multi-variable type inference failed */
    private zzoy(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzov zzovVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzpb zzpbVar, zzoj zzojVar, zzpv<?, ?> zzpvVar, zzne<?> zzneVar, zzoq zzoqVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzi = zzovVar;
        boolean z3 = false;
        if (zzpvVar != 0 && zzpvVar.zzf(i2)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzj = z2;
        this.zzk = iArr3;
        this.zzl = i3;
        this.zzp = i4;
        this.zzm = zzpbVar;
        this.zzn = zzojVar;
        this.zzo = zzpvVar;
        this.zzg = i2;
        this.zzq = zzneVar;
    }

    private static int zzA(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzB(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzC(T t, long j) {
        return ((Long) zzqf.zzf(t, j)).longValue();
    }

    private final zznw zzD(int i) {
        int i2 = i / 3;
        return (zznw) this.zzd[i2 + i2 + 1];
    }

    private final zzph zzE(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzph zzphVar = (zzph) this.zzd[i3];
        if (zzphVar != null) {
            return zzphVar;
        }
        zzph<T> zzb2 = zzpe.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzF(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzG(Class<?> cls, String str) {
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

    private final void zzH(T t, T t2, int i) {
        long zzB = zzB(i) & 1048575;
        if (zzM(t2, i)) {
            Object zzf = zzqf.zzf(t, zzB);
            Object zzf2 = zzqf.zzf(t2, zzB);
            if (zzf != null && zzf2 != null) {
                zzqf.zzs(t, zzB, zzny.zzg(zzf, zzf2));
                zzJ(t, i);
            } else if (zzf2 != null) {
                zzqf.zzs(t, zzB, zzf2);
                zzJ(t, i);
            }
        }
    }

    private final void zzI(T t, T t2, int i) {
        int zzB = zzB(i);
        int i2 = this.zzc[i];
        long j = zzB & 1048575;
        if (zzP(t2, i2, i)) {
            Object zzf = zzP(t, i2, i) ? zzqf.zzf(t, j) : null;
            Object zzf2 = zzqf.zzf(t2, j);
            if (zzf != null && zzf2 != null) {
                zzqf.zzs(t, j, zzny.zzg(zzf, zzf2));
                zzK(t, i2, i);
            } else if (zzf2 != null) {
                zzqf.zzs(t, j, zzf2);
                zzK(t, i2, i);
            }
        }
    }

    private final void zzJ(T t, int i) {
        int zzy = zzy(i);
        long j = 1048575 & zzy;
        if (j == 1048575) {
            return;
        }
        zzqf.zzq(t, j, (1 << (zzy >>> 20)) | zzqf.zzc(t, j));
    }

    private final void zzK(T t, int i, int i2) {
        zzqf.zzq(t, zzy(i2) & 1048575, i);
    }

    private final boolean zzL(T t, T t2, int i) {
        return zzM(t, i) == zzM(t2, i);
    }

    private final boolean zzM(T t, int i) {
        int zzy = zzy(i);
        long j = zzy & 1048575;
        if (j != 1048575) {
            return (zzqf.zzc(t, j) & (1 << (zzy >>> 20))) != 0;
        }
        int zzB = zzB(i);
        long j2 = zzB & 1048575;
        switch (zzA(zzB)) {
            case 0:
                return zzqf.zza(t, j2) != 0.0d;
            case 1:
                return zzqf.zzb(t, j2) != 0.0f;
            case 2:
                return zzqf.zzd(t, j2) != 0;
            case 3:
                return zzqf.zzd(t, j2) != 0;
            case 4:
                return zzqf.zzc(t, j2) != 0;
            case 5:
                return zzqf.zzd(t, j2) != 0;
            case 6:
                return zzqf.zzc(t, j2) != 0;
            case 7:
                return zzqf.zzw(t, j2);
            case 8:
                Object zzf = zzqf.zzf(t, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzmr) {
                    return !zzmr.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzqf.zzf(t, j2) != null;
            case 10:
                return !zzmr.zzb.equals(zzqf.zzf(t, j2));
            case 11:
                return zzqf.zzc(t, j2) != 0;
            case 12:
                return zzqf.zzc(t, j2) != 0;
            case 13:
                return zzqf.zzc(t, j2) != 0;
            case 14:
                return zzqf.zzd(t, j2) != 0;
            case 15:
                return zzqf.zzc(t, j2) != 0;
            case 16:
                return zzqf.zzd(t, j2) != 0;
            case 17:
                return zzqf.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzN(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzM(t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzO(Object obj, int i, zzph zzphVar) {
        return zzphVar.zzj(zzqf.zzf(obj, i & 1048575));
    }

    private final boolean zzP(T t, int i, int i2) {
        return zzqf.zzc(t, (long) (zzy(i2) & 1048575)) == i;
    }

    private static <T> boolean zzQ(T t, long j) {
        return ((Boolean) zzqf.zzf(t, j)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzR(T t, zzmz zzmzVar) throws IOException {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, ?> entry;
        int length;
        int i;
        int i2;
        if (this.zzh) {
            zzni<?> zzb2 = this.zzo.zzb(t);
            if (!zzb2.zza.isEmpty()) {
                it = zzb2.zzf();
                entry = (Map.Entry) it.next();
                length = this.zzc.length;
                Unsafe unsafe = zzb;
                int i3 = 1048575;
                i = 0;
                int i4 = 1048575;
                int i5 = 0;
                while (i < length) {
                    int zzB = zzB(i);
                    int i6 = this.zzc[i];
                    int zzA = zzA(zzB);
                    if (zzA <= 17) {
                        int i7 = this.zzc[i + 2];
                        int i8 = i7 & i3;
                        if (i8 != i4) {
                            i5 = unsafe.getInt(t, i8);
                            i4 = i8;
                        }
                        i2 = 1 << (i7 >>> 20);
                    } else {
                        i2 = 0;
                    }
                    while (entry != null) {
                        this.zzo.zza(entry);
                        if (i6 >= 202056002) {
                            this.zzo.zzg(zzmzVar, entry);
                            entry = it.hasNext() ? (Map.Entry) it.next() : null;
                        } else {
                            long j = zzB & i3;
                            switch (zzA) {
                                case 0:
                                    if ((i2 & i5) == 0) {
                                        break;
                                    } else {
                                        zzmzVar.zzf(i6, zzqf.zza(t, j));
                                        continue;
                                        continue;
                                    }
                                case 1:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzo(i6, zzqf.zzb(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 2:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzt(i6, unsafe.getLong(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 3:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzK(i6, unsafe.getLong(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 4:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzr(i6, unsafe.getInt(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 5:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzm(i6, unsafe.getLong(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 6:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzk(i6, unsafe.getInt(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 7:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzb(i6, zzqf.zzw(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 8:
                                    if ((i2 & i5) != 0) {
                                        zzT(i6, unsafe.getObject(t, j), zzmzVar);
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 9:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzv(i6, unsafe.getObject(t, j), zzE(i));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 10:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzd(i6, (zzmr) unsafe.getObject(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 11:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzI(i6, unsafe.getInt(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 12:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzi(i6, unsafe.getInt(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 13:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzx(i6, unsafe.getInt(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 14:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzz(i6, unsafe.getLong(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 15:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzB(i6, unsafe.getInt(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 16:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzD(i6, unsafe.getLong(t, j));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 17:
                                    if ((i2 & i5) != 0) {
                                        zzmzVar.zzq(i6, unsafe.getObject(t, j), zzE(i));
                                        break;
                                    } else {
                                        continue;
                                        continue;
                                    }
                                case 18:
                                    zzpj.zzL(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    continue;
                                    continue;
                                case 19:
                                    zzpj.zzP(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    continue;
                                    continue;
                                case 20:
                                    zzpj.zzS(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    continue;
                                    continue;
                                case 21:
                                    zzpj.zzaa(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    continue;
                                    continue;
                                case 22:
                                    zzpj.zzR(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    continue;
                                    continue;
                                case 23:
                                    zzpj.zzO(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    continue;
                                    continue;
                                case 24:
                                    zzpj.zzN(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    continue;
                                    continue;
                                case 25:
                                    zzpj.zzJ(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    continue;
                                    continue;
                                case 26:
                                    zzpj.zzY(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar);
                                    break;
                                case 27:
                                    zzpj.zzT(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, zzE(i));
                                    break;
                                case 28:
                                    zzpj.zzK(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar);
                                    break;
                                case 29:
                                    zzpj.zzZ(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    break;
                                case 30:
                                    zzpj.zzM(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    break;
                                case 31:
                                    zzpj.zzU(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    break;
                                case 32:
                                    zzpj.zzV(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    break;
                                case 33:
                                    zzpj.zzW(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    break;
                                case 34:
                                    zzpj.zzX(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, false);
                                    break;
                                case 35:
                                    zzpj.zzL(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 36:
                                    zzpj.zzP(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 37:
                                    zzpj.zzS(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 38:
                                    zzpj.zzaa(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 39:
                                    zzpj.zzR(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 40:
                                    zzpj.zzO(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 41:
                                    zzpj.zzN(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 42:
                                    zzpj.zzJ(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 43:
                                    zzpj.zzZ(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 44:
                                    zzpj.zzM(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 45:
                                    zzpj.zzU(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 46:
                                    zzpj.zzV(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 47:
                                    zzpj.zzW(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 48:
                                    zzpj.zzX(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, true);
                                    break;
                                case 49:
                                    zzpj.zzQ(this.zzc[i], (List) unsafe.getObject(t, j), zzmzVar, zzE(i));
                                    break;
                                case 50:
                                    zzS(zzmzVar, i6, unsafe.getObject(t, j), i);
                                    break;
                                case 51:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzf(i6, zzn(t, j));
                                        break;
                                    }
                                    break;
                                case 52:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzo(i6, zzo(t, j));
                                        break;
                                    }
                                    break;
                                case 53:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzt(i6, zzC(t, j));
                                        break;
                                    }
                                    break;
                                case 54:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzK(i6, zzC(t, j));
                                        break;
                                    }
                                    break;
                                case 55:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzr(i6, zzr(t, j));
                                        break;
                                    }
                                    break;
                                case 56:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzm(i6, zzC(t, j));
                                        break;
                                    }
                                    break;
                                case 57:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzk(i6, zzr(t, j));
                                        break;
                                    }
                                    break;
                                case 58:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzb(i6, zzQ(t, j));
                                        break;
                                    }
                                    break;
                                case 59:
                                    if (zzP(t, i6, i)) {
                                        zzT(i6, unsafe.getObject(t, j), zzmzVar);
                                        break;
                                    }
                                    break;
                                case 60:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzv(i6, unsafe.getObject(t, j), zzE(i));
                                        break;
                                    }
                                    break;
                                case 61:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzd(i6, (zzmr) unsafe.getObject(t, j));
                                        break;
                                    }
                                    break;
                                case 62:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzI(i6, zzr(t, j));
                                        break;
                                    }
                                    break;
                                case 63:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzi(i6, zzr(t, j));
                                        break;
                                    }
                                    break;
                                case 64:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzx(i6, zzr(t, j));
                                        break;
                                    }
                                    break;
                                case 65:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzz(i6, zzC(t, j));
                                        break;
                                    }
                                    break;
                                case 66:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzB(i6, zzr(t, j));
                                        break;
                                    }
                                    break;
                                case 67:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzD(i6, zzC(t, j));
                                        break;
                                    }
                                    break;
                                case 68:
                                    if (zzP(t, i6, i)) {
                                        zzmzVar.zzq(i6, unsafe.getObject(t, j), zzE(i));
                                        break;
                                    }
                                    break;
                            }
                            i += 3;
                            i3 = 1048575;
                        }
                    }
                    long j2 = zzB & i3;
                    switch (zzA) {
                    }
                    i += 3;
                    i3 = 1048575;
                }
                while (entry != null) {
                    this.zzo.zzg(zzmzVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                zzpv<?, ?> zzpvVar = this.zzn;
                zzpvVar.zzj(zzpvVar.zzc(t), zzmzVar);
            }
        }
        it = null;
        entry = null;
        length = this.zzc.length;
        Unsafe unsafe2 = zzb;
        int i32 = 1048575;
        i = 0;
        int i42 = 1048575;
        int i52 = 0;
        while (i < length) {
        }
        while (entry != null) {
        }
        zzpv<?, ?> zzpvVar2 = this.zzn;
        zzpvVar2.zzj(zzpvVar2.zzc(t), zzmzVar);
    }

    private final <K, V> void zzS(zzmz zzmzVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzT(int i, Object obj, zzmz zzmzVar) throws IOException {
        if (obj instanceof String) {
            zzmzVar.zzG(i, (String) obj);
        } else {
            zzmzVar.zzd(i, (zzmr) obj);
        }
    }

    static zzpw zzd(Object obj) {
        zzns zznsVar = (zzns) obj;
        zzpw zzpwVar = zznsVar.zzc;
        if (zzpwVar != zzpw.zzc()) {
            return zzpwVar;
        }
        zzpw zze = zzpw.zze();
        zznsVar.zzc = zze;
        return zze;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzoy<T> zzk(Class<T> cls, zzos zzosVar, zzpb zzpbVar, zzoj zzojVar, zzpv<?, ?> zzpvVar, zzne<?> zzneVar, zzoq zzoqVar) {
        if (zzosVar instanceof zzpg) {
            return zzl((zzpg) zzosVar, zzpbVar, zzojVar, zzpvVar, zzneVar, zzoqVar);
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
    static <T> zzoy<T> zzl(zzpg zzpgVar, zzpb zzpbVar, zzoj zzojVar, zzpv<?, ?> zzpvVar, zzne<?> zzneVar, zzoq zzoqVar) {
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
        Field zzG;
        char charAt12;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field zzG2;
        Object obj2;
        Field zzG3;
        int i26;
        char charAt13;
        int i27;
        char charAt14;
        int i28;
        char charAt15;
        int i29;
        char charAt16;
        boolean z = zzpgVar.zzc() == 2;
        String zzd = zzpgVar.zzd();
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
        Object[] zze = zzpgVar.zze();
        Class<?> cls2 = zzpgVar.zza().getClass();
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
                        zzG2 = (Field) obj;
                    } else {
                        zzG2 = zzG(cls2, (String) obj);
                        zze[i81] = zzG2;
                    }
                    iArr2 = iArr3;
                    i17 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzG2);
                    int i82 = i81 + 1;
                    obj2 = zze[i82];
                    if (!(obj2 instanceof Field)) {
                        zzG3 = (Field) obj2;
                    } else {
                        zzG3 = zzG(cls2, (String) obj2);
                        zze[i82] = zzG3;
                    }
                    int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzG3);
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
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzG2);
                int i822 = i812 + 1;
                obj2 = zze[i822];
                if (!(obj2 instanceof Field)) {
                }
                int objectFieldOffset32 = (int) unsafe.objectFieldOffset(zzG3);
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
                Field zzG4 = zzG(cls2, (String) zze[i2]);
                if (i72 == 9 || i72 == 17) {
                    int i84 = i62 / 3;
                    objArr2[i84 + i84 + 1] = zzG4.getType();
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
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzG4);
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
                                    zzG = (Field) obj3;
                                } else {
                                    zzG = zzG(cls2, (String) obj3);
                                    zze[i94] = zzG;
                                }
                                cls = cls2;
                                i21 = (int) unsafe.objectFieldOffset(zzG);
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
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzG4);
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
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzG4);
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
        return new zzoy<>(iArr3, objArr2, charAt, i4, zzpgVar.zza(), z, false, iArr, charAt3, i59, zzpbVar, zzojVar, zzpvVar, zzneVar, zzoqVar, null);
    }

    private static <T> double zzn(T t, long j) {
        return ((Double) zzqf.zzf(t, j)).doubleValue();
    }

    private static <T> float zzo(T t, long j) {
        return ((Float) zzqf.zzf(t, j)).floatValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003c. Please report as an issue. */
    private final int zzp(T t) {
        int i;
        int zzD;
        int zzD2;
        int zzD3;
        int zzE;
        int zzD4;
        int zzx;
        int zzD5;
        int zzD6;
        int zzd;
        int zzD7;
        int zzo;
        int zzC;
        int zzD8;
        int i2;
        Unsafe unsafe = zzb;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int zzB = zzB(i6);
            int i7 = this.zzc[i6];
            int zzA = zzA(zzB);
            if (zzA <= 17) {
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
            long j = zzB & 1048575;
            switch (zzA) {
                case 0:
                    if ((i4 & i) != 0) {
                        zzD = zzmy.zzD(i7 << 3);
                        zzo = zzD + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i4 & i) != 0) {
                        zzD2 = zzmy.zzD(i7 << 3);
                        zzo = zzD2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i4 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        zzD3 = zzmy.zzD(i7 << 3);
                        zzE = zzmy.zzE(j2);
                        zzo = zzD3 + zzE;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        zzD3 = zzmy.zzD(i7 << 3);
                        zzE = zzmy.zzE(j3);
                        zzo = zzD3 + zzE;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i4 & i) != 0) {
                        int i10 = unsafe.getInt(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzx(i10);
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i4 & i) != 0) {
                        zzD = zzmy.zzD(i7 << 3);
                        zzo = zzD + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i4 & i) != 0) {
                        zzD2 = zzmy.zzD(i7 << 3);
                        zzo = zzD2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i4 & i) != 0) {
                        zzD5 = zzmy.zzD(i7 << 3);
                        zzo = zzD5 + 1;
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
                        if (object instanceof zzmr) {
                            zzD6 = zzmy.zzD(i7 << 3);
                            zzd = ((zzmr) object).zzd();
                            zzD7 = zzmy.zzD(zzd);
                            i2 = zzD6 + zzD7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzD4 = zzmy.zzD(i7 << 3);
                            zzx = zzmy.zzB((String) object);
                            i2 = zzD4 + zzx;
                            i3 += i2;
                        }
                    }
                case 9:
                    if ((i4 & i) != 0) {
                        zzo = zzpj.zzo(i7, unsafe.getObject(t, j), zzE(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i4 & i) != 0) {
                        zzmr zzmrVar = (zzmr) unsafe.getObject(t, j);
                        zzD6 = zzmy.zzD(i7 << 3);
                        zzd = zzmrVar.zzd();
                        zzD7 = zzmy.zzD(zzd);
                        i2 = zzD6 + zzD7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzD(i11);
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzx(i12);
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i4 & i) != 0) {
                        zzD2 = zzmy.zzD(i7 << 3);
                        zzo = zzD2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i4 & i) != 0) {
                        zzD = zzmy.zzD(i7 << 3);
                        zzo = zzD + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzD((i13 >> 31) ^ (i13 + i13));
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i4 & i) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzE((j4 >> 63) ^ (j4 + j4));
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i4 & i) != 0) {
                        zzo = zzmy.zzv(i7, (zzov) unsafe.getObject(t, j), zzE(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzpj.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 19:
                    zzo = zzpj.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 20:
                    zzo = zzpj.zzm(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 21:
                    zzo = zzpj.zzx(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 22:
                    zzo = zzpj.zzk(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 23:
                    zzo = zzpj.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 24:
                    zzo = zzpj.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 25:
                    zzo = zzpj.zza(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 26:
                    zzo = zzpj.zzu(i7, (List) unsafe.getObject(t, j));
                    i3 += zzo;
                    break;
                case 27:
                    zzo = zzpj.zzp(i7, (List) unsafe.getObject(t, j), zzE(i6));
                    i3 += zzo;
                    break;
                case 28:
                    zzo = zzpj.zzc(i7, (List) unsafe.getObject(t, j));
                    i3 += zzo;
                    break;
                case 29:
                    zzo = zzpj.zzv(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 30:
                    zzo = zzpj.zzd(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 31:
                    zzo = zzpj.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 32:
                    zzo = zzpj.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 33:
                    zzo = zzpj.zzq(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 34:
                    zzo = zzpj.zzs(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 35:
                    zzx = zzpj.zzi((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzx = zzpj.zzg((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzx = zzpj.zzn((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzx = zzpj.zzy((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzx = zzpj.zzl((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzx = zzpj.zzi((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzx = zzpj.zzg((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzx = zzpj.zzb((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzx = zzpj.zzw((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzx = zzpj.zze((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzx = zzpj.zzg((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzx = zzpj.zzi((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzx = zzpj.zzr((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzx = zzpj.zzt((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i7);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzpj.zzj(i7, (List) unsafe.getObject(t, j), zzE(i6));
                    i3 += zzo;
                    break;
                case 50:
                    zzoq.zza(i7, unsafe.getObject(t, j), zzF(i6));
                    break;
                case 51:
                    if (zzP(t, i7, i6)) {
                        zzD = zzmy.zzD(i7 << 3);
                        zzo = zzD + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzP(t, i7, i6)) {
                        zzD2 = zzmy.zzD(i7 << 3);
                        zzo = zzD2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzP(t, i7, i6)) {
                        long zzC2 = zzC(t, j);
                        zzD3 = zzmy.zzD(i7 << 3);
                        zzE = zzmy.zzE(zzC2);
                        zzo = zzD3 + zzE;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzP(t, i7, i6)) {
                        long zzC3 = zzC(t, j);
                        zzD3 = zzmy.zzD(i7 << 3);
                        zzE = zzmy.zzE(zzC3);
                        zzo = zzD3 + zzE;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzP(t, i7, i6)) {
                        int zzr = zzr(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzx(zzr);
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzP(t, i7, i6)) {
                        zzD = zzmy.zzD(i7 << 3);
                        zzo = zzD + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzP(t, i7, i6)) {
                        zzD2 = zzmy.zzD(i7 << 3);
                        zzo = zzD2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzP(t, i7, i6)) {
                        zzD5 = zzmy.zzD(i7 << 3);
                        zzo = zzD5 + 1;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzP(t, i7, i6)) {
                        break;
                    } else {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzmr) {
                            zzD6 = zzmy.zzD(i7 << 3);
                            zzd = ((zzmr) object2).zzd();
                            zzD7 = zzmy.zzD(zzd);
                            i2 = zzD6 + zzD7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzD4 = zzmy.zzD(i7 << 3);
                            zzx = zzmy.zzB((String) object2);
                            i2 = zzD4 + zzx;
                            i3 += i2;
                        }
                    }
                case 60:
                    if (zzP(t, i7, i6)) {
                        zzo = zzpj.zzo(i7, unsafe.getObject(t, j), zzE(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzP(t, i7, i6)) {
                        zzmr zzmrVar2 = (zzmr) unsafe.getObject(t, j);
                        zzD6 = zzmy.zzD(i7 << 3);
                        zzd = zzmrVar2.zzd();
                        zzD7 = zzmy.zzD(zzd);
                        i2 = zzD6 + zzD7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzP(t, i7, i6)) {
                        int zzr2 = zzr(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzD(zzr2);
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzP(t, i7, i6)) {
                        int zzr3 = zzr(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzx(zzr3);
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzP(t, i7, i6)) {
                        zzD2 = zzmy.zzD(i7 << 3);
                        zzo = zzD2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzP(t, i7, i6)) {
                        zzD = zzmy.zzD(i7 << 3);
                        zzo = zzD + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzP(t, i7, i6)) {
                        int zzr4 = zzr(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzD((zzr4 >> 31) ^ (zzr4 + zzr4));
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzP(t, i7, i6)) {
                        long zzC4 = zzC(t, j);
                        zzD4 = zzmy.zzD(i7 << 3);
                        zzx = zzmy.zzE((zzC4 >> 63) ^ (zzC4 + zzC4));
                        i2 = zzD4 + zzx;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzP(t, i7, i6)) {
                        zzo = zzmy.zzv(i7, (zzov) unsafe.getObject(t, j), zzE(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzpv<?, ?> zzpvVar = this.zzn;
        int zza2 = i3 + zzpvVar.zza(zzpvVar.zzc(t));
        if (!this.zzh) {
            return zza2;
        }
        zzni<?> zzb2 = this.zzo.zzb(t);
        int i14 = 0;
        for (int i15 = 0; i15 < zzb2.zza.zzb(); i15++) {
            Map.Entry<?, Object> zzg = zzb2.zza.zzg(i15);
            i14 += zzni.zza((zznh) zzg.getKey(), zzg.getValue());
        }
        for (Map.Entry<?, Object> entry : zzb2.zza.zzc()) {
            i14 += zzni.zza((zznh) entry.getKey(), entry.getValue());
        }
        return zza2 + i14;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0033. Please report as an issue. */
    private final int zzq(T t) {
        int zzD;
        int zzD2;
        int zzD3;
        int zzE;
        int zzD4;
        int zzx;
        int zzD5;
        int zzD6;
        int zzd;
        int zzD7;
        int zzo;
        int zzC;
        int zzD8;
        int i;
        Unsafe unsafe = zzb;
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int zzB = zzB(i3);
            int zzA = zzA(zzB);
            int i4 = this.zzc[i3];
            long j = zzB & 1048575;
            if (zzA >= zznj.DOUBLE_LIST_PACKED.zza() && zzA <= zznj.SINT64_LIST_PACKED.zza()) {
                int i5 = this.zzc[i3 + 2];
            }
            switch (zzA) {
                case 0:
                    if (zzM(t, i3)) {
                        zzD = zzmy.zzD(i4 << 3);
                        zzo = zzD + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzM(t, i3)) {
                        zzD2 = zzmy.zzD(i4 << 3);
                        zzo = zzD2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzM(t, i3)) {
                        long zzd2 = zzqf.zzd(t, j);
                        zzD3 = zzmy.zzD(i4 << 3);
                        zzE = zzmy.zzE(zzd2);
                        i2 += zzD3 + zzE;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzM(t, i3)) {
                        long zzd3 = zzqf.zzd(t, j);
                        zzD3 = zzmy.zzD(i4 << 3);
                        zzE = zzmy.zzE(zzd3);
                        i2 += zzD3 + zzE;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzM(t, i3)) {
                        int zzc = zzqf.zzc(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzx(zzc);
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzM(t, i3)) {
                        zzD = zzmy.zzD(i4 << 3);
                        zzo = zzD + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzM(t, i3)) {
                        zzD2 = zzmy.zzD(i4 << 3);
                        zzo = zzD2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzM(t, i3)) {
                        zzD5 = zzmy.zzD(i4 << 3);
                        zzo = zzD5 + 1;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzM(t, i3)) {
                        break;
                    } else {
                        Object zzf = zzqf.zzf(t, j);
                        if (zzf instanceof zzmr) {
                            zzD6 = zzmy.zzD(i4 << 3);
                            zzd = ((zzmr) zzf).zzd();
                            zzD7 = zzmy.zzD(zzd);
                            i = zzD6 + zzD7 + zzd;
                            i2 += i;
                            break;
                        } else {
                            zzD4 = zzmy.zzD(i4 << 3);
                            zzx = zzmy.zzB((String) zzf);
                            i = zzD4 + zzx;
                            i2 += i;
                        }
                    }
                case 9:
                    if (zzM(t, i3)) {
                        zzo = zzpj.zzo(i4, zzqf.zzf(t, j), zzE(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzM(t, i3)) {
                        zzmr zzmrVar = (zzmr) zzqf.zzf(t, j);
                        zzD6 = zzmy.zzD(i4 << 3);
                        zzd = zzmrVar.zzd();
                        zzD7 = zzmy.zzD(zzd);
                        i = zzD6 + zzD7 + zzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzM(t, i3)) {
                        int zzc2 = zzqf.zzc(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzD(zzc2);
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzM(t, i3)) {
                        int zzc3 = zzqf.zzc(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzx(zzc3);
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzM(t, i3)) {
                        zzD2 = zzmy.zzD(i4 << 3);
                        zzo = zzD2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzM(t, i3)) {
                        zzD = zzmy.zzD(i4 << 3);
                        zzo = zzD + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzM(t, i3)) {
                        int zzc4 = zzqf.zzc(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzD((zzc4 >> 31) ^ (zzc4 + zzc4));
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzM(t, i3)) {
                        long zzd4 = zzqf.zzd(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzE((zzd4 >> 63) ^ (zzd4 + zzd4));
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzM(t, i3)) {
                        zzo = zzmy.zzv(i4, (zzov) zzqf.zzf(t, j), zzE(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzpj.zzh(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 19:
                    zzo = zzpj.zzf(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 20:
                    zzo = zzpj.zzm(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 21:
                    zzo = zzpj.zzx(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 22:
                    zzo = zzpj.zzk(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 23:
                    zzo = zzpj.zzh(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 24:
                    zzo = zzpj.zzf(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 25:
                    zzo = zzpj.zza(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 26:
                    zzo = zzpj.zzu(i4, (List) zzqf.zzf(t, j));
                    i2 += zzo;
                    break;
                case 27:
                    zzo = zzpj.zzp(i4, (List) zzqf.zzf(t, j), zzE(i3));
                    i2 += zzo;
                    break;
                case 28:
                    zzo = zzpj.zzc(i4, (List) zzqf.zzf(t, j));
                    i2 += zzo;
                    break;
                case 29:
                    zzo = zzpj.zzv(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 30:
                    zzo = zzpj.zzd(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 31:
                    zzo = zzpj.zzf(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 32:
                    zzo = zzpj.zzh(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 33:
                    zzo = zzpj.zzq(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 34:
                    zzo = zzpj.zzs(i4, (List) zzqf.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 35:
                    zzx = zzpj.zzi((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzx = zzpj.zzg((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzx = zzpj.zzn((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzx = zzpj.zzy((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzx = zzpj.zzl((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzx = zzpj.zzi((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzx = zzpj.zzg((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzx = zzpj.zzb((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzx = zzpj.zzw((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzx = zzpj.zze((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzx = zzpj.zzg((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzx = zzpj.zzi((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzx = zzpj.zzr((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzx = zzpj.zzt((List) unsafe.getObject(t, j));
                    if (zzx > 0) {
                        zzC = zzmy.zzC(i4);
                        zzD8 = zzmy.zzD(zzx);
                        zzD4 = zzC + zzD8;
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzpj.zzj(i4, (List) zzqf.zzf(t, j), zzE(i3));
                    i2 += zzo;
                    break;
                case 50:
                    zzoq.zza(i4, zzqf.zzf(t, j), zzF(i3));
                    break;
                case 51:
                    if (zzP(t, i4, i3)) {
                        zzD = zzmy.zzD(i4 << 3);
                        zzo = zzD + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzP(t, i4, i3)) {
                        zzD2 = zzmy.zzD(i4 << 3);
                        zzo = zzD2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzP(t, i4, i3)) {
                        long zzC2 = zzC(t, j);
                        zzD3 = zzmy.zzD(i4 << 3);
                        zzE = zzmy.zzE(zzC2);
                        i2 += zzD3 + zzE;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzP(t, i4, i3)) {
                        long zzC3 = zzC(t, j);
                        zzD3 = zzmy.zzD(i4 << 3);
                        zzE = zzmy.zzE(zzC3);
                        i2 += zzD3 + zzE;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzP(t, i4, i3)) {
                        int zzr = zzr(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzx(zzr);
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzP(t, i4, i3)) {
                        zzD = zzmy.zzD(i4 << 3);
                        zzo = zzD + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzP(t, i4, i3)) {
                        zzD2 = zzmy.zzD(i4 << 3);
                        zzo = zzD2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzP(t, i4, i3)) {
                        zzD5 = zzmy.zzD(i4 << 3);
                        zzo = zzD5 + 1;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzP(t, i4, i3)) {
                        break;
                    } else {
                        Object zzf2 = zzqf.zzf(t, j);
                        if (zzf2 instanceof zzmr) {
                            zzD6 = zzmy.zzD(i4 << 3);
                            zzd = ((zzmr) zzf2).zzd();
                            zzD7 = zzmy.zzD(zzd);
                            i = zzD6 + zzD7 + zzd;
                            i2 += i;
                            break;
                        } else {
                            zzD4 = zzmy.zzD(i4 << 3);
                            zzx = zzmy.zzB((String) zzf2);
                            i = zzD4 + zzx;
                            i2 += i;
                        }
                    }
                case 60:
                    if (zzP(t, i4, i3)) {
                        zzo = zzpj.zzo(i4, zzqf.zzf(t, j), zzE(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzP(t, i4, i3)) {
                        zzmr zzmrVar2 = (zzmr) zzqf.zzf(t, j);
                        zzD6 = zzmy.zzD(i4 << 3);
                        zzd = zzmrVar2.zzd();
                        zzD7 = zzmy.zzD(zzd);
                        i = zzD6 + zzD7 + zzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzP(t, i4, i3)) {
                        int zzr2 = zzr(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzD(zzr2);
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzP(t, i4, i3)) {
                        int zzr3 = zzr(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzx(zzr3);
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzP(t, i4, i3)) {
                        zzD2 = zzmy.zzD(i4 << 3);
                        zzo = zzD2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzP(t, i4, i3)) {
                        zzD = zzmy.zzD(i4 << 3);
                        zzo = zzD + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzP(t, i4, i3)) {
                        int zzr4 = zzr(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzD((zzr4 >> 31) ^ (zzr4 + zzr4));
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzP(t, i4, i3)) {
                        long zzC4 = zzC(t, j);
                        zzD4 = zzmy.zzD(i4 << 3);
                        zzx = zzmy.zzE((zzC4 >> 63) ^ (zzC4 + zzC4));
                        i = zzD4 + zzx;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzP(t, i4, i3)) {
                        zzo = zzmy.zzv(i4, (zzov) zzqf.zzf(t, j), zzE(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzpv<?, ?> zzpvVar = this.zzn;
        return i2 + zzpvVar.zza(zzpvVar.zzc(t));
    }

    private static <T> int zzr(T t, long j) {
        return ((Integer) zzqf.zzf(t, j)).intValue();
    }

    private final <K, V> int zzs(T t, byte[] bArr, int i, int i2, int i3, long j, zzme zzmeVar) throws IOException {
        Unsafe unsafe = zzb;
        Object zzF = zzF(i3);
        Object object = unsafe.getObject(t, j);
        if (!((zzop) object).zze()) {
            zzop<K, V> zzb2 = zzop.zza().zzb();
            zzoq.zzb(zzb2, object);
            unsafe.putObject(t, j, zzb2);
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0023. Please report as an issue. */
    private final int zzt(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzme zzmeVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzmf.zzo(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                return i;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzmf.zzb(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                return i;
            case 53:
            case 54:
                if (i5 == 0) {
                    int zzm = zzmf.zzm(bArr, i, zzmeVar);
                    unsafe.putObject(t, j, Long.valueOf(zzmeVar.zzb));
                    unsafe.putInt(t, j2, i4);
                    return zzm;
                }
                return i;
            case 55:
            case 62:
                if (i5 == 0) {
                    int zzj = zzmf.zzj(bArr, i, zzmeVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzmeVar.zza));
                    unsafe.putInt(t, j2, i4);
                    return zzj;
                }
                return i;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(zzmf.zzo(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                return i;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(zzmf.zzb(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                return i;
            case 58:
                if (i5 == 0) {
                    int zzm2 = zzmf.zzm(bArr, i, zzmeVar);
                    unsafe.putObject(t, j, Boolean.valueOf(zzmeVar.zzb != 0));
                    unsafe.putInt(t, j2, i4);
                    return zzm2;
                }
                return i;
            case 59:
                if (i5 == 2) {
                    int zzj2 = zzmf.zzj(bArr, i, zzmeVar);
                    int i9 = zzmeVar.zza;
                    if (i9 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & PropertyOptions.DELETE_EXISTING) == 0 || zzqk.zzf(bArr, zzj2, zzj2 + i9)) {
                        unsafe.putObject(t, j, new String(bArr, zzj2, i9, zzny.zza));
                        zzj2 += i9;
                    } else {
                        throw zzoa.zzc();
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzj2;
                }
                return i;
            case 60:
                if (i5 == 2) {
                    int zzd = zzmf.zzd(zzE(i8), bArr, i, i2, zzmeVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzmeVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzny.zzg(object, zzmeVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzd;
                }
                return i;
            case 61:
                if (i5 == 2) {
                    int zza2 = zzmf.zza(bArr, i, zzmeVar);
                    unsafe.putObject(t, j, zzmeVar.zzc);
                    unsafe.putInt(t, j2, i4);
                    return zza2;
                }
                return i;
            case 63:
                if (i5 == 0) {
                    int zzj3 = zzmf.zzj(bArr, i, zzmeVar);
                    int i10 = zzmeVar.zza;
                    zznw zzD = zzD(i8);
                    if (zzD == null || zzD.zza(i10)) {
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
                    int zzj4 = zzmf.zzj(bArr, i, zzmeVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzmu.zzb(zzmeVar.zza)));
                    unsafe.putInt(t, j2, i4);
                    return zzj4;
                }
                return i;
            case 67:
                if (i5 == 0) {
                    int zzm3 = zzmf.zzm(bArr, i, zzmeVar);
                    unsafe.putObject(t, j, Long.valueOf(zzmu.zzc(zzmeVar.zzb)));
                    unsafe.putInt(t, j2, i4);
                    return zzm3;
                }
                return i;
            case 68:
                if (i5 == 3) {
                    int zzc = zzmf.zzc(zzE(i8), bArr, i, i2, (i3 & (-8)) | 4, zzmeVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, zzmeVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzny.zzg(object2, zzmeVar.zzc));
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
    private final int zzu(T t, byte[] bArr, int i, int i2, zzme zzmeVar) throws IOException {
        byte b;
        int i3;
        int zzw;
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
        zzoy<T> zzoyVar = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i14 = i2;
        zzme zzmeVar2 = zzmeVar;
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
                i3 = zzmf.zzk(b2, bArr2, i22, zzmeVar2);
                b = zzmeVar2.zza;
            } else {
                b = b2;
                i3 = i22;
            }
            int i23 = b >>> 3;
            int i24 = b & 7;
            if (i23 > i18) {
                zzw = zzoyVar.zzx(i23, i19 / 3);
            } else {
                zzw = zzoyVar.zzw(i23);
            }
            int i25 = zzw;
            if (i25 == i15) {
                i4 = i3;
                i5 = i23;
                unsafe = unsafe4;
                i6 = 0;
            } else {
                int i26 = zzoyVar.zzc[i25 + 1];
                int zzA = zzA(i26);
                Unsafe unsafe5 = unsafe4;
                long j = i26 & i16;
                if (zzA <= 17) {
                    int i27 = zzoyVar.zzc[i25 + 2];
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
                    switch (zzA) {
                        case 0:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 1) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzqf.zzo(t2, j, Double.longBitsToDouble(zzmf.zzo(bArr2, i3)));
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
                                zzqf.zzp(t2, j, Float.intBitsToFloat(zzmf.zzb(bArr2, i3)));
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
                                zzm = zzmf.zzm(bArr2, i3, zzmeVar2);
                                unsafe2.putLong(t, j, zzmeVar2.zzb);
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
                                i17 = zzmf.zzj(bArr2, i3, zzmeVar2);
                                unsafe2.putInt(t2, j, zzmeVar2.zza);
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
                                unsafe2.putLong(t, j, zzmf.zzo(bArr2, i3));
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
                                unsafe2.putInt(t2, j, zzmf.zzb(bArr2, i3));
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
                                i17 = zzmf.zzm(bArr2, i3, zzmeVar2);
                                zzqf.zzm(t2, j, zzmeVar2.zzb != 0);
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
                                    i17 = zzmf.zzg(bArr2, i3, zzmeVar2);
                                } else {
                                    i17 = zzmf.zzh(bArr2, i3, zzmeVar2);
                                }
                                unsafe2.putObject(t2, j, zzmeVar2.zzc);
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
                                i17 = zzmf.zzd(zzoyVar.zzE(i7), bArr2, i3, i13, zzmeVar2);
                                Object object = unsafe2.getObject(t2, j);
                                if (object == null) {
                                    unsafe2.putObject(t2, j, zzmeVar2.zzc);
                                } else {
                                    unsafe2.putObject(t2, j, zzny.zzg(object, zzmeVar2.zzc));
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
                                i17 = zzmf.zza(bArr2, i3, zzmeVar2);
                                unsafe2.putObject(t2, j, zzmeVar2.zzc);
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
                                i17 = zzmf.zzj(bArr2, i3, zzmeVar2);
                                unsafe2.putInt(t2, j, zzmeVar2.zza);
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
                                i17 = zzmf.zzj(bArr2, i3, zzmeVar2);
                                unsafe2.putInt(t2, j, zzmu.zzb(zzmeVar2.zza));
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
                                zzm = zzmf.zzm(bArr2, i3, zzmeVar2);
                                i7 = i12;
                                i5 = i23;
                                unsafe2.putLong(t, j, zzmu.zzc(zzmeVar2.zzb));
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
                    if (zzA != 27) {
                        if (zzA <= 49) {
                            int i31 = i3;
                            i9 = i20;
                            i10 = i21;
                            unsafe = unsafe2;
                            i6 = i7;
                            i17 = zzv(t, bArr, i3, i2, b, i5, i24, i7, i26, zzA, j, zzmeVar);
                        } else {
                            i8 = i3;
                            i9 = i20;
                            i10 = i21;
                            unsafe = unsafe2;
                            i6 = i7;
                            if (zzA != 50) {
                                i17 = zzt(t, bArr, i8, i2, b, i5, i24, i26, zzA, j, i6, zzmeVar);
                            } else if (i24 == 2) {
                                i17 = zzs(t, bArr, i8, i2, i6, j, zzmeVar);
                            }
                        }
                        unsafe4 = unsafe;
                        i16 = 1048575;
                        i15 = -1;
                    } else if (i24 == 2) {
                        zznx zznxVar = (zznx) unsafe2.getObject(t2, j);
                        if (!zznxVar.zzc()) {
                            int size = zznxVar.size();
                            zznxVar = zznxVar.zzd(size == 0 ? 10 : size + size);
                            unsafe2.putObject(t2, j, zznxVar);
                        }
                        i17 = zzmf.zze(zzoyVar.zzE(i7), b, bArr, i3, i2, zznxVar, zzmeVar);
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
            i17 = zzmf.zzi(b, bArr, i4, i2, zzd(t), zzmeVar);
            zzoyVar = this;
            t2 = t;
            bArr2 = bArr;
            i14 = i2;
            zzmeVar2 = zzmeVar;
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
        throw zzoa.zze();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0037. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    private final int zzv(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzme zzmeVar) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int zzj;
        int i12 = i;
        Unsafe unsafe = zzb;
        zznx zznxVar = (zznx) unsafe.getObject(t, j2);
        if (!zznxVar.zzc()) {
            int size = zznxVar.size();
            zznxVar = zznxVar.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t, j2, zznxVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzna zznaVar = (zzna) zznxVar;
                    int zzj2 = zzmf.zzj(bArr, i12, zzmeVar);
                    int i13 = zzmeVar.zza + zzj2;
                    while (zzj2 < i13) {
                        zznaVar.zze(Double.longBitsToDouble(zzmf.zzo(bArr, zzj2)));
                        zzj2 += 8;
                    }
                    if (zzj2 == i13) {
                        return zzj2;
                    }
                    throw zzoa.zzg();
                }
                if (i5 == 1) {
                    zzna zznaVar2 = (zzna) zznxVar;
                    zznaVar2.zze(Double.longBitsToDouble(zzmf.zzo(bArr, i)));
                    while (true) {
                        i8 = i12 + 8;
                        if (i8 < i2) {
                            i12 = zzmf.zzj(bArr, i8, zzmeVar);
                            if (i3 == zzmeVar.zza) {
                                zznaVar2.zze(Double.longBitsToDouble(zzmf.zzo(bArr, i12)));
                            }
                        }
                    }
                    return i8;
                }
                return i12;
            case 19:
            case 36:
                if (i5 == 2) {
                    zznk zznkVar = (zznk) zznxVar;
                    int zzj3 = zzmf.zzj(bArr, i12, zzmeVar);
                    int i14 = zzmeVar.zza + zzj3;
                    while (zzj3 < i14) {
                        zznkVar.zze(Float.intBitsToFloat(zzmf.zzb(bArr, zzj3)));
                        zzj3 += 4;
                    }
                    if (zzj3 == i14) {
                        return zzj3;
                    }
                    throw zzoa.zzg();
                }
                if (i5 == 5) {
                    zznk zznkVar2 = (zznk) zznxVar;
                    zznkVar2.zze(Float.intBitsToFloat(zzmf.zzb(bArr, i)));
                    while (true) {
                        i9 = i12 + 4;
                        if (i9 < i2) {
                            i12 = zzmf.zzj(bArr, i9, zzmeVar);
                            if (i3 == zzmeVar.zza) {
                                zznkVar2.zze(Float.intBitsToFloat(zzmf.zzb(bArr, i12)));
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
                    zzok zzokVar = (zzok) zznxVar;
                    int zzj4 = zzmf.zzj(bArr, i12, zzmeVar);
                    int i15 = zzmeVar.zza + zzj4;
                    while (zzj4 < i15) {
                        zzj4 = zzmf.zzm(bArr, zzj4, zzmeVar);
                        zzokVar.zzf(zzmeVar.zzb);
                    }
                    if (zzj4 == i15) {
                        return zzj4;
                    }
                    throw zzoa.zzg();
                }
                if (i5 == 0) {
                    zzok zzokVar2 = (zzok) zznxVar;
                    int zzm = zzmf.zzm(bArr, i12, zzmeVar);
                    zzokVar2.zzf(zzmeVar.zzb);
                    while (zzm < i2) {
                        int zzj5 = zzmf.zzj(bArr, zzm, zzmeVar);
                        if (i3 != zzmeVar.zza) {
                            return zzm;
                        }
                        zzm = zzmf.zzm(bArr, zzj5, zzmeVar);
                        zzokVar2.zzf(zzmeVar.zzb);
                    }
                    return zzm;
                }
                return i12;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzmf.zzf(bArr, i12, zznxVar, zzmeVar);
                }
                if (i5 == 0) {
                    return zzmf.zzl(i3, bArr, i, i2, zznxVar, zzmeVar);
                }
                return i12;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzok zzokVar3 = (zzok) zznxVar;
                    int zzj6 = zzmf.zzj(bArr, i12, zzmeVar);
                    int i16 = zzmeVar.zza + zzj6;
                    while (zzj6 < i16) {
                        zzokVar3.zzf(zzmf.zzo(bArr, zzj6));
                        zzj6 += 8;
                    }
                    if (zzj6 == i16) {
                        return zzj6;
                    }
                    throw zzoa.zzg();
                }
                if (i5 == 1) {
                    zzok zzokVar4 = (zzok) zznxVar;
                    zzokVar4.zzf(zzmf.zzo(bArr, i));
                    while (true) {
                        i10 = i12 + 8;
                        if (i10 < i2) {
                            i12 = zzmf.zzj(bArr, i10, zzmeVar);
                            if (i3 == zzmeVar.zza) {
                                zzokVar4.zzf(zzmf.zzo(bArr, i12));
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
                    zznt zzntVar = (zznt) zznxVar;
                    int zzj7 = zzmf.zzj(bArr, i12, zzmeVar);
                    int i17 = zzmeVar.zza + zzj7;
                    while (zzj7 < i17) {
                        zzntVar.zzf(zzmf.zzb(bArr, zzj7));
                        zzj7 += 4;
                    }
                    if (zzj7 == i17) {
                        return zzj7;
                    }
                    throw zzoa.zzg();
                }
                if (i5 == 5) {
                    zznt zzntVar2 = (zznt) zznxVar;
                    zzntVar2.zzf(zzmf.zzb(bArr, i));
                    while (true) {
                        i11 = i12 + 4;
                        if (i11 < i2) {
                            i12 = zzmf.zzj(bArr, i11, zzmeVar);
                            if (i3 == zzmeVar.zza) {
                                zzntVar2.zzf(zzmf.zzb(bArr, i12));
                            }
                        }
                    }
                    return i11;
                }
                return i12;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzmg zzmgVar = (zzmg) zznxVar;
                    zzj = zzmf.zzj(bArr, i12, zzmeVar);
                    int i18 = zzmeVar.zza + zzj;
                    while (zzj < i18) {
                        zzj = zzmf.zzm(bArr, zzj, zzmeVar);
                        zzmgVar.zze(zzmeVar.zzb != 0);
                    }
                    if (zzj != i18) {
                        throw zzoa.zzg();
                    }
                    return zzj;
                }
                if (i5 == 0) {
                    zzmg zzmgVar2 = (zzmg) zznxVar;
                    int zzm2 = zzmf.zzm(bArr, i12, zzmeVar);
                    zzmgVar2.zze(zzmeVar.zzb != 0);
                    while (zzm2 < i2) {
                        int zzj8 = zzmf.zzj(bArr, zzm2, zzmeVar);
                        if (i3 != zzmeVar.zza) {
                            return zzm2;
                        }
                        zzm2 = zzmf.zzm(bArr, zzj8, zzmeVar);
                        zzmgVar2.zze(zzmeVar.zzb != 0);
                    }
                    return zzm2;
                }
                return i12;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) != 0) {
                        i12 = zzmf.zzj(bArr, i12, zzmeVar);
                        int i19 = zzmeVar.zza;
                        if (i19 < 0) {
                            throw zzoa.zzd();
                        }
                        if (i19 == 0) {
                            zznxVar.add("");
                        } else {
                            int i20 = i12 + i19;
                            if (!zzqk.zzf(bArr, i12, i20)) {
                                throw zzoa.zzc();
                            }
                            zznxVar.add(new String(bArr, i12, i19, zzny.zza));
                            i12 = i20;
                        }
                        while (i12 < i2) {
                            int zzj9 = zzmf.zzj(bArr, i12, zzmeVar);
                            if (i3 == zzmeVar.zza) {
                                i12 = zzmf.zzj(bArr, zzj9, zzmeVar);
                                int i21 = zzmeVar.zza;
                                if (i21 < 0) {
                                    throw zzoa.zzd();
                                }
                                if (i21 == 0) {
                                    zznxVar.add("");
                                } else {
                                    int i22 = i12 + i21;
                                    if (zzqk.zzf(bArr, i12, i22)) {
                                        zznxVar.add(new String(bArr, i12, i21, zzny.zza));
                                        i12 = i22;
                                    } else {
                                        throw zzoa.zzc();
                                    }
                                }
                            }
                        }
                    } else {
                        i12 = zzmf.zzj(bArr, i12, zzmeVar);
                        int i23 = zzmeVar.zza;
                        if (i23 < 0) {
                            throw zzoa.zzd();
                        }
                        if (i23 == 0) {
                            zznxVar.add("");
                        } else {
                            zznxVar.add(new String(bArr, i12, i23, zzny.zza));
                            i12 += i23;
                        }
                        while (i12 < i2) {
                            int zzj10 = zzmf.zzj(bArr, i12, zzmeVar);
                            if (i3 == zzmeVar.zza) {
                                i12 = zzmf.zzj(bArr, zzj10, zzmeVar);
                                int i24 = zzmeVar.zza;
                                if (i24 < 0) {
                                    throw zzoa.zzd();
                                }
                                if (i24 == 0) {
                                    zznxVar.add("");
                                } else {
                                    zznxVar.add(new String(bArr, i12, i24, zzny.zza));
                                    i12 += i24;
                                }
                            }
                        }
                    }
                }
                return i12;
            case 27:
                if (i5 == 2) {
                    return zzmf.zze(zzE(i6), i3, bArr, i, i2, zznxVar, zzmeVar);
                }
                return i12;
            case 28:
                if (i5 == 2) {
                    int zzj11 = zzmf.zzj(bArr, i12, zzmeVar);
                    int i25 = zzmeVar.zza;
                    if (i25 >= 0) {
                        if (i25 > bArr.length - zzj11) {
                            throw zzoa.zzg();
                        }
                        if (i25 == 0) {
                            zznxVar.add(zzmr.zzb);
                        } else {
                            zznxVar.add(zzmr.zzl(bArr, zzj11, i25));
                            zzj11 += i25;
                        }
                        while (zzj11 < i2) {
                            int zzj12 = zzmf.zzj(bArr, zzj11, zzmeVar);
                            if (i3 != zzmeVar.zza) {
                                return zzj11;
                            }
                            zzj11 = zzmf.zzj(bArr, zzj12, zzmeVar);
                            int i26 = zzmeVar.zza;
                            if (i26 >= 0) {
                                if (i26 > bArr.length - zzj11) {
                                    throw zzoa.zzg();
                                }
                                if (i26 == 0) {
                                    zznxVar.add(zzmr.zzb);
                                } else {
                                    zznxVar.add(zzmr.zzl(bArr, zzj11, i26));
                                    zzj11 += i26;
                                }
                            } else {
                                throw zzoa.zzd();
                            }
                        }
                        return zzj11;
                    }
                    throw zzoa.zzd();
                }
                return i12;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        zzj = zzmf.zzl(i3, bArr, i, i2, zznxVar, zzmeVar);
                    }
                    return i12;
                }
                zzj = zzmf.zzf(bArr, i12, zznxVar, zzmeVar);
                zzns zznsVar = (zzns) t;
                zzpw zzpwVar = zznsVar.zzc;
                if (zzpwVar == zzpw.zzc()) {
                    zzpwVar = null;
                }
                Object zzC = zzpj.zzC(i4, zznxVar, zzD(i6), zzpwVar, this.zzn);
                if (zzC != null) {
                    zznsVar.zzc = (zzpw) zzC;
                    return zzj;
                }
                return zzj;
            case 33:
            case 47:
                if (i5 == 2) {
                    zznt zzntVar3 = (zznt) zznxVar;
                    int zzj13 = zzmf.zzj(bArr, i12, zzmeVar);
                    int i27 = zzmeVar.zza + zzj13;
                    while (zzj13 < i27) {
                        zzj13 = zzmf.zzj(bArr, zzj13, zzmeVar);
                        zzntVar3.zzf(zzmu.zzb(zzmeVar.zza));
                    }
                    if (zzj13 == i27) {
                        return zzj13;
                    }
                    throw zzoa.zzg();
                }
                if (i5 == 0) {
                    zznt zzntVar4 = (zznt) zznxVar;
                    int zzj14 = zzmf.zzj(bArr, i12, zzmeVar);
                    zzntVar4.zzf(zzmu.zzb(zzmeVar.zza));
                    while (zzj14 < i2) {
                        int zzj15 = zzmf.zzj(bArr, zzj14, zzmeVar);
                        if (i3 != zzmeVar.zza) {
                            return zzj14;
                        }
                        zzj14 = zzmf.zzj(bArr, zzj15, zzmeVar);
                        zzntVar4.zzf(zzmu.zzb(zzmeVar.zza));
                    }
                    return zzj14;
                }
                return i12;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzok zzokVar5 = (zzok) zznxVar;
                    int zzj16 = zzmf.zzj(bArr, i12, zzmeVar);
                    int i28 = zzmeVar.zza + zzj16;
                    while (zzj16 < i28) {
                        zzj16 = zzmf.zzm(bArr, zzj16, zzmeVar);
                        zzokVar5.zzf(zzmu.zzc(zzmeVar.zzb));
                    }
                    if (zzj16 == i28) {
                        return zzj16;
                    }
                    throw zzoa.zzg();
                }
                if (i5 == 0) {
                    zzok zzokVar6 = (zzok) zznxVar;
                    int zzm3 = zzmf.zzm(bArr, i12, zzmeVar);
                    zzokVar6.zzf(zzmu.zzc(zzmeVar.zzb));
                    while (zzm3 < i2) {
                        int zzj17 = zzmf.zzj(bArr, zzm3, zzmeVar);
                        if (i3 != zzmeVar.zza) {
                            return zzm3;
                        }
                        zzm3 = zzmf.zzm(bArr, zzj17, zzmeVar);
                        zzokVar6.zzf(zzmu.zzc(zzmeVar.zzb));
                    }
                    return zzm3;
                }
                return i12;
            default:
                if (i5 == 3) {
                    zzph zzE = zzE(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int zzc = zzmf.zzc(zzE, bArr, i, i2, i29, zzmeVar);
                    zznxVar.add(zzmeVar.zzc);
                    while (zzc < i2) {
                        int zzj18 = zzmf.zzj(bArr, zzc, zzmeVar);
                        if (i3 != zzmeVar.zza) {
                            return zzc;
                        }
                        zzc = zzmf.zzc(zzE, bArr, zzj18, i2, i29, zzmeVar);
                        zznxVar.add(zzmeVar.zzc);
                    }
                    return zzc;
                }
                return i12;
        }
    }

    private final int zzw(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzz(i, 0);
    }

    private final int zzx(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzz(i, i2);
    }

    private final int zzy(int i) {
        return this.zzc[i + 2];
    }

    private final int zzz(int i, int i2) {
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

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final int zza(T t) {
        return this.zzi ? zzq(t) : zzp(t);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001a. Please report as an issue. */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final int zzb(T t) {
        int i;
        int zzc;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int zzB = zzB(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & zzB;
            int i5 = 37;
            switch (zzA(zzB)) {
                case 0:
                    i = i2 * 53;
                    zzc = zzny.zzc(Double.doubleToLongBits(zzqf.zza(t, j)));
                    i2 = i + zzc;
                    break;
                case 1:
                    i = i2 * 53;
                    zzc = Float.floatToIntBits(zzqf.zzb(t, j));
                    i2 = i + zzc;
                    break;
                case 2:
                    i = i2 * 53;
                    zzc = zzny.zzc(zzqf.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 3:
                    i = i2 * 53;
                    zzc = zzny.zzc(zzqf.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 4:
                    i = i2 * 53;
                    zzc = zzqf.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 5:
                    i = i2 * 53;
                    zzc = zzny.zzc(zzqf.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 6:
                    i = i2 * 53;
                    zzc = zzqf.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 7:
                    i = i2 * 53;
                    zzc = zzny.zza(zzqf.zzw(t, j));
                    i2 = i + zzc;
                    break;
                case 8:
                    i = i2 * 53;
                    zzc = ((String) zzqf.zzf(t, j)).hashCode();
                    i2 = i + zzc;
                    break;
                case 9:
                    Object zzf = zzqf.zzf(t, j);
                    if (zzf != null) {
                        i5 = zzf.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    zzc = zzqf.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 11:
                    i = i2 * 53;
                    zzc = zzqf.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 12:
                    i = i2 * 53;
                    zzc = zzqf.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 13:
                    i = i2 * 53;
                    zzc = zzqf.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 14:
                    i = i2 * 53;
                    zzc = zzny.zzc(zzqf.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 15:
                    i = i2 * 53;
                    zzc = zzqf.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 16:
                    i = i2 * 53;
                    zzc = zzny.zzc(zzqf.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 17:
                    Object zzf2 = zzqf.zzf(t, j);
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
                    zzc = zzqf.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 50:
                    i = i2 * 53;
                    zzc = zzqf.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 51:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzny.zzc(Double.doubleToLongBits(zzn(t, j)));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = Float.floatToIntBits(zzo(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzny.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzny.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzny.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzny.zza(zzQ(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = ((String) zzqf.zzf(t, j)).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzqf.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzqf.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzny.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzny.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzqf.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.zzn.zzc(t).hashCode();
        return this.zzh ? (hashCode * 53) + this.zzo.zzb(t).zza.hashCode() : hashCode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x055e, code lost:
    
        if (r2 == r3) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0560, code lost:
    
        r29.putInt(r13, r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0566, code lost:
    
        r2 = r9.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x056a, code lost:
    
        if (r2 >= r9.zzl) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x056c, code lost:
    
        r4 = r9.zzj[r2];
        r5 = r9.zzc[r4];
        r5 = com.google.android.gms.internal.mlkit_vision_face_bundled.zzqf.zzf(r13, r9.zzB(r4) & r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x057e, code lost:
    
        if (r5 != null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0585, code lost:
    
        if (r9.zzD(r4) != null) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x058a, code lost:
    
        r5 = (com.google.android.gms.internal.mlkit_vision_face_bundled.zzop) r5;
        r0 = (com.google.android.gms.internal.mlkit_vision_face_bundled.zzoo) r9.zzF(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0592, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0587, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0593, code lost:
    
        if (r7 != 0) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0595, code lost:
    
        if (r0 != r6) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x059c, code lost:
    
        throw com.google.android.gms.internal.mlkit_vision_face_bundled.zzoa.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x05a1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x059d, code lost:
    
        if (r0 > r6) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x059f, code lost:
    
        if (r1 != r7) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x05a6, code lost:
    
        throw com.google.android.gms.internal.mlkit_vision_face_bundled.zzoa.zze();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:144:0x0096. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:70:0x03f1. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0390 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03a8  */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzc(T t, byte[] bArr, int i, int i2, int i3, zzme zzmeVar) throws IOException {
        Unsafe unsafe;
        int i4;
        int i5;
        T t2;
        zzoy<T> zzoyVar;
        int i6;
        int i7;
        int i8;
        int zzw;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        T t3;
        byte[] bArr2;
        zzme zzmeVar2;
        int i14;
        int i15;
        int i16;
        T t4;
        Object obj;
        Object valueOf;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        zzoy<T> zzoyVar2 = this;
        T t5 = t;
        byte[] bArr3 = bArr;
        int i28 = i2;
        int i29 = i3;
        zzme zzmeVar3 = zzmeVar;
        Unsafe unsafe2 = zzb;
        int i30 = i;
        int i31 = 0;
        int i32 = -1;
        int i33 = 0;
        int i34 = 0;
        int i35 = 1048575;
        while (true) {
            Object obj2 = null;
            if (i30 < i28) {
                int i36 = i30 + 1;
                byte b = bArr3[i30];
                if (b < 0) {
                    int zzk = zzmf.zzk(b, bArr3, i36, zzmeVar3);
                    i8 = zzmeVar3.zza;
                    i36 = zzk;
                } else {
                    i8 = b;
                }
                int i37 = i8 >>> 3;
                int i38 = i8 & 7;
                if (i37 > i32) {
                    zzw = zzoyVar2.zzx(i37, i33 / 3);
                } else {
                    zzw = zzoyVar2.zzw(i37);
                }
                if (zzw == -1) {
                    i9 = i37;
                    i10 = i36;
                    i11 = i8;
                    i12 = i34;
                    unsafe = unsafe2;
                    i4 = i29;
                    i13 = 0;
                } else {
                    int i39 = zzoyVar2.zzc[zzw + 1];
                    int zzA = zzA(i39);
                    i9 = i37;
                    int i40 = i36;
                    long j = i39 & 1048575;
                    if (zzA <= 17) {
                        int i41 = zzoyVar2.zzc[zzw + 2];
                        int i42 = 1 << (i41 >>> 20);
                        int i43 = i41 & 1048575;
                        if (i43 != i35) {
                            i17 = zzw;
                            if (i35 != 1048575) {
                                unsafe2.putInt(t5, i35, i34);
                            }
                            i34 = unsafe2.getInt(t5, i43);
                            i18 = i43;
                        } else {
                            i17 = zzw;
                            i18 = i35;
                        }
                        int i44 = i34;
                        switch (zzA) {
                            case 0:
                                i19 = i8;
                                i20 = i17;
                                i21 = i9;
                                i22 = i40;
                                if (i38 != 1) {
                                    i9 = i21;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    zzqf.zzo(t5, j, Double.longBitsToDouble(zzmf.zzo(bArr3, i22)));
                                    i30 = i22 + 8;
                                    i34 = i44 | i42;
                                    i33 = i20;
                                    i31 = i19;
                                    i32 = i21;
                                    i35 = i18;
                                    i28 = i2;
                                    i29 = i3;
                                }
                            case 1:
                                i19 = i8;
                                i20 = i17;
                                i21 = i9;
                                i22 = i40;
                                if (i38 != 5) {
                                    i9 = i21;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    zzqf.zzp(t5, j, Float.intBitsToFloat(zzmf.zzb(bArr3, i22)));
                                    i30 = i22 + 4;
                                    i34 = i44 | i42;
                                    i33 = i20;
                                    i31 = i19;
                                    i32 = i21;
                                    i35 = i18;
                                    i28 = i2;
                                    i29 = i3;
                                }
                            case 2:
                            case 3:
                                i19 = i8;
                                i20 = i17;
                                i21 = i9;
                                i22 = i40;
                                if (i38 != 0) {
                                    i9 = i21;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    int zzm = zzmf.zzm(bArr3, i22, zzmeVar3);
                                    unsafe2.putLong(t, j, zzmeVar3.zzb);
                                    i34 = i44 | i42;
                                    i30 = zzm;
                                    i33 = i20;
                                    i31 = i19;
                                    i32 = i21;
                                    i35 = i18;
                                    i28 = i2;
                                    i29 = i3;
                                }
                            case 4:
                            case 11:
                                i19 = i8;
                                i20 = i17;
                                i21 = i9;
                                i22 = i40;
                                if (i38 != 0) {
                                    i9 = i21;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    i30 = zzmf.zzj(bArr3, i22, zzmeVar3);
                                    unsafe2.putInt(t5, j, zzmeVar3.zza);
                                    i34 = i44 | i42;
                                    i33 = i20;
                                    i31 = i19;
                                    i32 = i21;
                                    i35 = i18;
                                    i28 = i2;
                                    i29 = i3;
                                }
                            case 5:
                            case 14:
                                i19 = i8;
                                i20 = i17;
                                i23 = i9;
                                i24 = i40;
                                if (i38 != 1) {
                                    i9 = i23;
                                    i22 = i24;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    i21 = i23;
                                    unsafe2.putLong(t, j, zzmf.zzo(bArr3, i24));
                                    i30 = i24 + 8;
                                    i34 = i44 | i42;
                                    i33 = i20;
                                    i31 = i19;
                                    i32 = i21;
                                    i35 = i18;
                                    i28 = i2;
                                    i29 = i3;
                                }
                            case 6:
                            case 13:
                                i19 = i8;
                                i20 = i17;
                                i23 = i9;
                                i24 = i40;
                                if (i38 != 5) {
                                    i9 = i23;
                                    i22 = i24;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    unsafe2.putInt(t5, j, zzmf.zzb(bArr3, i24));
                                    i30 = i24 + 4;
                                    i34 = i44 | i42;
                                    i32 = i23;
                                    i33 = i20;
                                    i31 = i19;
                                    i35 = i18;
                                    i29 = i3;
                                }
                            case 7:
                                i19 = i8;
                                i20 = i17;
                                i23 = i9;
                                i24 = i40;
                                if (i38 != 0) {
                                    i9 = i23;
                                    i22 = i24;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    int zzm2 = zzmf.zzm(bArr3, i24, zzmeVar3);
                                    zzqf.zzm(t5, j, zzmeVar3.zzb != 0);
                                    i34 = i44 | i42;
                                    i30 = zzm2;
                                    i32 = i23;
                                    i33 = i20;
                                    i31 = i19;
                                    i35 = i18;
                                    i29 = i3;
                                }
                            case 8:
                                i19 = i8;
                                i20 = i17;
                                i23 = i9;
                                i24 = i40;
                                if (i38 != 2) {
                                    i9 = i23;
                                    i22 = i24;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    if ((i39 & PropertyOptions.DELETE_EXISTING) == 0) {
                                        i30 = zzmf.zzg(bArr3, i24, zzmeVar3);
                                    } else {
                                        i30 = zzmf.zzh(bArr3, i24, zzmeVar3);
                                    }
                                    unsafe2.putObject(t5, j, zzmeVar3.zzc);
                                    i34 = i44 | i42;
                                    i32 = i23;
                                    i33 = i20;
                                    i31 = i19;
                                    i35 = i18;
                                    i29 = i3;
                                }
                            case 9:
                                i19 = i8;
                                i20 = i17;
                                i24 = i40;
                                if (i38 != 2) {
                                    i22 = i24;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    i30 = zzmf.zzd(zzoyVar2.zzE(i20), bArr3, i24, i28, zzmeVar3);
                                    if ((i44 & i42) == 0) {
                                        unsafe2.putObject(t5, j, zzmeVar3.zzc);
                                    } else {
                                        unsafe2.putObject(t5, j, zzny.zzg(unsafe2.getObject(t5, j), zzmeVar3.zzc));
                                    }
                                    i34 = i44 | i42;
                                    i33 = i20;
                                    i31 = i19;
                                    break;
                                }
                            case 10:
                                i19 = i8;
                                i20 = i17;
                                i24 = i40;
                                if (i38 != 2) {
                                    i22 = i24;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    i30 = zzmf.zza(bArr3, i24, zzmeVar3);
                                    unsafe2.putObject(t5, j, zzmeVar3.zzc);
                                    i34 = i44 | i42;
                                    i33 = i20;
                                    i31 = i19;
                                    break;
                                }
                            case 12:
                                i19 = i8;
                                i20 = i17;
                                i24 = i40;
                                if (i38 != 0) {
                                    i22 = i24;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    i30 = zzmf.zzj(bArr3, i24, zzmeVar3);
                                    int i45 = zzmeVar3.zza;
                                    zznw zzD = zzoyVar2.zzD(i20);
                                    if (zzD == null || zzD.zza(i45)) {
                                        unsafe2.putInt(t5, j, i45);
                                        i34 = i44 | i42;
                                        i33 = i20;
                                        i31 = i19;
                                        break;
                                    } else {
                                        zzd(t).zzh(i19, Long.valueOf(i45));
                                        i34 = i44;
                                        i33 = i20;
                                        i31 = i19;
                                    }
                                }
                                break;
                            case 15:
                                i19 = i8;
                                i20 = i17;
                                i24 = i40;
                                if (i38 != 0) {
                                    i22 = i24;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    i30 = zzmf.zzj(bArr3, i24, zzmeVar3);
                                    unsafe2.putInt(t5, j, zzmu.zzb(zzmeVar3.zza));
                                    i34 = i44 | i42;
                                    i33 = i20;
                                    i31 = i19;
                                    break;
                                }
                            case 16:
                                if (i38 != 0) {
                                    i19 = i8;
                                    i20 = i17;
                                    i22 = i40;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    int zzm3 = zzmf.zzm(bArr3, i40, zzmeVar3);
                                    i19 = i8;
                                    i20 = i17;
                                    unsafe2.putLong(t, j, zzmu.zzc(zzmeVar3.zzb));
                                    i34 = i44 | i42;
                                    i30 = zzm3;
                                    i33 = i20;
                                    i31 = i19;
                                    break;
                                }
                            default:
                                i19 = i8;
                                i20 = i17;
                                i21 = i9;
                                i22 = i40;
                                if (i38 != 3) {
                                    i9 = i21;
                                    i4 = i3;
                                    i10 = i22;
                                    i12 = i44;
                                    i13 = i20;
                                    unsafe = unsafe2;
                                    i11 = i19;
                                    i35 = i18;
                                    break;
                                } else {
                                    i9 = i21;
                                    i30 = zzmf.zzc(zzoyVar2.zzE(i20), bArr, i22, i2, (i21 << 3) | 4, zzmeVar);
                                    if ((i44 & i42) == 0) {
                                        unsafe2.putObject(t5, j, zzmeVar3.zzc);
                                    } else {
                                        unsafe2.putObject(t5, j, zzny.zzg(unsafe2.getObject(t5, j), zzmeVar3.zzc));
                                    }
                                    i34 = i44 | i42;
                                    bArr3 = bArr;
                                    i28 = i2;
                                    i33 = i20;
                                    i31 = i19;
                                    break;
                                }
                        }
                    } else {
                        int i46 = i8;
                        int i47 = zzw;
                        if (zzA != 27) {
                            i12 = i34;
                            i25 = i35;
                            if (zzA <= 49) {
                                i13 = i47;
                                unsafe = unsafe2;
                                i27 = i46;
                                i30 = zzv(t, bArr, i40, i2, i46, i9, i38, i47, i39, zzA, j, zzmeVar);
                                if (i30 != i40) {
                                    zzoyVar2 = this;
                                    t5 = t;
                                    bArr3 = bArr;
                                    i28 = i2;
                                    i29 = i3;
                                    zzmeVar3 = zzmeVar;
                                    i33 = i13;
                                    i34 = i12;
                                    i32 = i9;
                                    i31 = i27;
                                    i35 = i25;
                                    unsafe2 = unsafe;
                                } else {
                                    i4 = i3;
                                    i10 = i30;
                                    i11 = i27;
                                    i35 = i25;
                                }
                            } else {
                                i26 = i40;
                                i13 = i47;
                                unsafe = unsafe2;
                                i27 = i46;
                                if (zzA != 50) {
                                    i30 = zzt(t, bArr, i26, i2, i27, i9, i38, i39, zzA, j, i13, zzmeVar);
                                    if (i30 != i26) {
                                        zzoyVar2 = this;
                                        t5 = t;
                                        bArr3 = bArr;
                                        i28 = i2;
                                        i29 = i3;
                                        zzmeVar3 = zzmeVar;
                                        i33 = i13;
                                        i34 = i12;
                                        i32 = i9;
                                        i31 = i27;
                                        i35 = i25;
                                        unsafe2 = unsafe;
                                    } else {
                                        i4 = i3;
                                        i10 = i30;
                                        i11 = i27;
                                        i35 = i25;
                                    }
                                } else if (i38 == 2) {
                                    i30 = zzs(t, bArr, i26, i2, i13, j, zzmeVar);
                                    if (i30 != i26) {
                                        zzoyVar2 = this;
                                        t5 = t;
                                        bArr3 = bArr;
                                        i28 = i2;
                                        i29 = i3;
                                        zzmeVar3 = zzmeVar;
                                        i33 = i13;
                                        i34 = i12;
                                        i32 = i9;
                                        i31 = i27;
                                        i35 = i25;
                                        unsafe2 = unsafe;
                                    } else {
                                        i4 = i3;
                                        i10 = i30;
                                        i11 = i27;
                                        i35 = i25;
                                    }
                                }
                            }
                            if (i11 == i4 || i4 == 0) {
                                if (this.zzh) {
                                    zzmeVar2 = zzmeVar;
                                    if (zzmeVar2.zzd != zznd.zza()) {
                                        i15 = i9;
                                        zznq zzc = zzmeVar2.zzd.zzc(this.zzg, i15);
                                        if (zzc == null) {
                                            i30 = zzmf.zzi(i11, bArr, i10, i2, zzd(t), zzmeVar);
                                            t4 = t;
                                            bArr2 = bArr;
                                            i14 = i35;
                                            i16 = i2;
                                        } else {
                                            ?? r13 = t;
                                            zzno zznoVar = (zzno) r13;
                                            zznoVar.zzc();
                                            zzni<zznp> zzniVar = zznoVar.zzb;
                                            if (zzc.zzd.zzc != zzql.ENUM) {
                                                switch (zzc.zzd.zzc) {
                                                    case DOUBLE:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        obj2 = Double.valueOf(Double.longBitsToDouble(zzmf.zzo(bArr2, i10)));
                                                        i10 += 8;
                                                        obj = obj2;
                                                        zznp zznpVar = zzc.zzd;
                                                        boolean z = zznpVar.zzd;
                                                        zzniVar.zzg(zznpVar, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case FLOAT:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        obj2 = Float.valueOf(Float.intBitsToFloat(zzmf.zzb(bArr2, i10)));
                                                        i10 += 4;
                                                        obj = obj2;
                                                        zznp zznpVar2 = zzc.zzd;
                                                        boolean z2 = zznpVar2.zzd;
                                                        zzniVar.zzg(zznpVar2, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case INT64:
                                                    case UINT64:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        i10 = zzmf.zzm(bArr2, i10, zzmeVar2);
                                                        obj2 = Long.valueOf(zzmeVar2.zzb);
                                                        obj = obj2;
                                                        zznp zznpVar22 = zzc.zzd;
                                                        boolean z22 = zznpVar22.zzd;
                                                        zzniVar.zzg(zznpVar22, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case INT32:
                                                    case UINT32:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        i10 = zzmf.zzj(bArr2, i10, zzmeVar2);
                                                        obj2 = Integer.valueOf(zzmeVar2.zza);
                                                        obj = obj2;
                                                        zznp zznpVar222 = zzc.zzd;
                                                        boolean z222 = zznpVar222.zzd;
                                                        zzniVar.zzg(zznpVar222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case FIXED64:
                                                    case SFIXED64:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        obj2 = Long.valueOf(zzmf.zzo(bArr2, i10));
                                                        i10 += 8;
                                                        obj = obj2;
                                                        zznp zznpVar2222 = zzc.zzd;
                                                        boolean z2222 = zznpVar2222.zzd;
                                                        zzniVar.zzg(zznpVar2222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case FIXED32:
                                                    case SFIXED32:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        obj2 = Integer.valueOf(zzmf.zzb(bArr2, i10));
                                                        i10 += 4;
                                                        obj = obj2;
                                                        zznp zznpVar22222 = zzc.zzd;
                                                        boolean z22222 = zznpVar22222.zzd;
                                                        zzniVar.zzg(zznpVar22222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case BOOL:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        i10 = zzmf.zzm(bArr2, i10, zzmeVar2);
                                                        obj2 = Boolean.valueOf(zzmeVar2.zzb != 0);
                                                        obj = obj2;
                                                        zznp zznpVar222222 = zzc.zzd;
                                                        boolean z222222 = zznpVar222222.zzd;
                                                        zzniVar.zzg(zznpVar222222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case STRING:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        i10 = zzmf.zzg(bArr2, i10, zzmeVar2);
                                                        obj = zzmeVar2.zzc;
                                                        zznp zznpVar2222222 = zzc.zzd;
                                                        boolean z2222222 = zznpVar2222222.zzd;
                                                        zzniVar.zzg(zznpVar2222222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case GROUP:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        i10 = zzmf.zzc(zzpe.zza().zzb(zzc.zzc.getClass()), bArr, i10, i2, (i15 << 3) | 4, zzmeVar);
                                                        obj = zzmeVar2.zzc;
                                                        zznp zznpVar22222222 = zzc.zzd;
                                                        boolean z22222222 = zznpVar22222222.zzd;
                                                        zzniVar.zzg(zznpVar22222222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case MESSAGE:
                                                        bArr2 = bArr;
                                                        i10 = zzmf.zzd(zzpe.zza().zzb(zzc.zzc.getClass()), bArr2, i10, i2, zzmeVar2);
                                                        obj = zzmeVar2.zzc;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        zznp zznpVar222222222 = zzc.zzd;
                                                        boolean z222222222 = zznpVar222222222.zzd;
                                                        zzniVar.zzg(zznpVar222222222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case BYTES:
                                                        bArr2 = bArr;
                                                        i10 = zzmf.zza(bArr2, i10, zzmeVar2);
                                                        obj = zzmeVar2.zzc;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        zznp zznpVar2222222222 = zzc.zzd;
                                                        boolean z2222222222 = zznpVar2222222222.zzd;
                                                        zzniVar.zzg(zznpVar2222222222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case ENUM:
                                                        throw new IllegalStateException("Shouldn't reach here.");
                                                    case SINT32:
                                                        bArr2 = bArr;
                                                        i10 = zzmf.zzj(bArr2, i10, zzmeVar2);
                                                        valueOf = Integer.valueOf(zzmu.zzb(zzmeVar2.zza));
                                                        i14 = i35;
                                                        obj = valueOf;
                                                        i16 = i2;
                                                        zznp zznpVar22222222222 = zzc.zzd;
                                                        boolean z22222222222 = zznpVar22222222222.zzd;
                                                        zzniVar.zzg(zznpVar22222222222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    case SINT64:
                                                        bArr2 = bArr;
                                                        i10 = zzmf.zzm(bArr2, i10, zzmeVar2);
                                                        valueOf = Long.valueOf(zzmu.zzc(zzmeVar2.zzb));
                                                        i14 = i35;
                                                        obj = valueOf;
                                                        i16 = i2;
                                                        zznp zznpVar222222222222 = zzc.zzd;
                                                        boolean z222222222222 = zznpVar222222222222.zzd;
                                                        zzniVar.zzg(zznpVar222222222222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                    default:
                                                        bArr2 = bArr;
                                                        i14 = i35;
                                                        i16 = i2;
                                                        obj = obj2;
                                                        zznp zznpVar2222222222222 = zzc.zzd;
                                                        boolean z2222222222222 = zznpVar2222222222222.zzd;
                                                        zzniVar.zzg(zznpVar2222222222222, obj);
                                                        i30 = i10;
                                                        t4 = r13;
                                                        break;
                                                }
                                            } else {
                                                zzmf.zzj(bArr, i10, zzmeVar2);
                                                throw null;
                                            }
                                        }
                                        i31 = i11;
                                        i32 = i15;
                                        t5 = t4;
                                        bArr3 = bArr2;
                                        i33 = i13;
                                        i34 = i12;
                                        i28 = i16;
                                        i29 = i4;
                                        zzoyVar2 = this;
                                        zzmeVar3 = zzmeVar2;
                                        unsafe2 = unsafe;
                                        i35 = i14;
                                    } else {
                                        t3 = t;
                                        bArr2 = bArr;
                                    }
                                } else {
                                    t3 = t;
                                    bArr2 = bArr;
                                    zzmeVar2 = zzmeVar;
                                }
                                i14 = i35;
                                i15 = i9;
                                i16 = i2;
                                i30 = zzmf.zzi(i11, bArr, i10, i2, zzd(t), zzmeVar);
                                t4 = t3;
                                i31 = i11;
                                i32 = i15;
                                t5 = t4;
                                bArr3 = bArr2;
                                i33 = i13;
                                i34 = i12;
                                i28 = i16;
                                i29 = i4;
                                zzoyVar2 = this;
                                zzmeVar3 = zzmeVar2;
                                unsafe2 = unsafe;
                                i35 = i14;
                            } else {
                                zzoyVar = this;
                                t2 = t;
                                i30 = i10;
                                i6 = i35;
                                i31 = i11;
                                i34 = i12;
                                i7 = 1048575;
                                i5 = i2;
                            }
                        } else if (i38 == 2) {
                            zznx zznxVar = (zznx) unsafe2.getObject(t5, j);
                            if (!zznxVar.zzc()) {
                                int size = zznxVar.size();
                                zznxVar = zznxVar.zzd(size == 0 ? 10 : size + size);
                                unsafe2.putObject(t5, j, zznxVar);
                            }
                            i31 = i46;
                            i18 = i35;
                            i30 = zzmf.zze(zzoyVar2.zzE(i47), i31, bArr, i40, i2, zznxVar, zzmeVar);
                            bArr3 = bArr;
                            i28 = i2;
                            i33 = i47;
                            i34 = i34;
                        } else {
                            i12 = i34;
                            i25 = i35;
                            i26 = i40;
                            i13 = i47;
                            unsafe = unsafe2;
                            i27 = i46;
                        }
                        i4 = i3;
                        i10 = i26;
                        i11 = i27;
                        i35 = i25;
                        if (i11 == i4) {
                        }
                        if (this.zzh) {
                        }
                        i14 = i35;
                        i15 = i9;
                        i16 = i2;
                        i30 = zzmf.zzi(i11, bArr, i10, i2, zzd(t), zzmeVar);
                        t4 = t3;
                        i31 = i11;
                        i32 = i15;
                        t5 = t4;
                        bArr3 = bArr2;
                        i33 = i13;
                        i34 = i12;
                        i28 = i16;
                        i29 = i4;
                        zzoyVar2 = this;
                        zzmeVar3 = zzmeVar2;
                        unsafe2 = unsafe;
                        i35 = i14;
                    }
                    i32 = i9;
                    i35 = i18;
                    i29 = i3;
                }
                if (i11 == i4) {
                }
                if (this.zzh) {
                }
                i14 = i35;
                i15 = i9;
                i16 = i2;
                i30 = zzmf.zzi(i11, bArr, i10, i2, zzd(t), zzmeVar);
                t4 = t3;
                i31 = i11;
                i32 = i15;
                t5 = t4;
                bArr3 = bArr2;
                i33 = i13;
                i34 = i12;
                i28 = i16;
                i29 = i4;
                zzoyVar2 = this;
                zzmeVar3 = zzmeVar2;
                unsafe2 = unsafe;
                i35 = i14;
            } else {
                int i48 = i35;
                unsafe = unsafe2;
                i4 = i29;
                i5 = i28;
                t2 = t5;
                zzoyVar = zzoyVar2;
                i6 = i48;
                i7 = 1048575;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final T zze() {
        return (T) ((zzns) this.zzg).zzh(4, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final void zzf(T t) {
        int i;
        int i2 = this.zzk;
        while (true) {
            i = this.zzl;
            if (i2 >= i) {
                break;
            }
            long zzB = zzB(this.zzj[i2]) & 1048575;
            Object zzf = zzqf.zzf(t, zzB);
            if (zzf != null) {
                ((zzop) zzf).zzc();
                zzqf.zzs(t, zzB, zzf);
            }
            i2++;
        }
        int length = this.zzj.length;
        while (i < length) {
            this.zzm.zza(t, this.zzj[i]);
            i++;
        }
        this.zzn.zzg(t);
        if (this.zzh) {
            this.zzo.zze(t);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final void zzh(T t, byte[] bArr, int i, int i2, zzme zzmeVar) throws IOException {
        if (this.zzi) {
            zzu(t, bArr, i, i2, zzmeVar);
        } else {
            zzc(t, bArr, i, i2, 0, zzmeVar);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzi(T t, T t2) {
        int i;
        boolean zzH;
        int length = this.zzc.length;
        while (i < length) {
            int zzB = zzB(i);
            long j = zzB & 1048575;
            switch (zzA(zzB)) {
                case 0:
                    i = (zzL(t, t2, i) && Double.doubleToLongBits(zzqf.zza(t, j)) == Double.doubleToLongBits(zzqf.zza(t2, j))) ? i + 3 : 0;
                    return false;
                case 1:
                    if (zzL(t, t2, i) && Float.floatToIntBits(zzqf.zzb(t, j)) == Float.floatToIntBits(zzqf.zzb(t2, j))) {
                    }
                    return false;
                case 2:
                    if (zzL(t, t2, i) && zzqf.zzd(t, j) == zzqf.zzd(t2, j)) {
                    }
                    return false;
                case 3:
                    if (zzL(t, t2, i) && zzqf.zzd(t, j) == zzqf.zzd(t2, j)) {
                    }
                    return false;
                case 4:
                    if (zzL(t, t2, i) && zzqf.zzc(t, j) == zzqf.zzc(t2, j)) {
                    }
                    return false;
                case 5:
                    if (zzL(t, t2, i) && zzqf.zzd(t, j) == zzqf.zzd(t2, j)) {
                    }
                    return false;
                case 6:
                    if (zzL(t, t2, i) && zzqf.zzc(t, j) == zzqf.zzc(t2, j)) {
                    }
                    return false;
                case 7:
                    if (zzL(t, t2, i) && zzqf.zzw(t, j) == zzqf.zzw(t2, j)) {
                    }
                    return false;
                case 8:
                    if (zzL(t, t2, i) && zzpj.zzH(zzqf.zzf(t, j), zzqf.zzf(t2, j))) {
                    }
                    return false;
                case 9:
                    if (zzL(t, t2, i) && zzpj.zzH(zzqf.zzf(t, j), zzqf.zzf(t2, j))) {
                    }
                    return false;
                case 10:
                    if (zzL(t, t2, i) && zzpj.zzH(zzqf.zzf(t, j), zzqf.zzf(t2, j))) {
                    }
                    return false;
                case 11:
                    if (zzL(t, t2, i) && zzqf.zzc(t, j) == zzqf.zzc(t2, j)) {
                    }
                    return false;
                case 12:
                    if (zzL(t, t2, i) && zzqf.zzc(t, j) == zzqf.zzc(t2, j)) {
                    }
                    return false;
                case 13:
                    if (zzL(t, t2, i) && zzqf.zzc(t, j) == zzqf.zzc(t2, j)) {
                    }
                    return false;
                case 14:
                    if (zzL(t, t2, i) && zzqf.zzd(t, j) == zzqf.zzd(t2, j)) {
                    }
                    return false;
                case 15:
                    if (zzL(t, t2, i) && zzqf.zzc(t, j) == zzqf.zzc(t2, j)) {
                    }
                    return false;
                case 16:
                    if (zzL(t, t2, i) && zzqf.zzd(t, j) == zzqf.zzd(t2, j)) {
                    }
                    return false;
                case 17:
                    if (zzL(t, t2, i) && zzpj.zzH(zzqf.zzf(t, j), zzqf.zzf(t2, j))) {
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
                    zzH = zzpj.zzH(zzqf.zzf(t, j), zzqf.zzf(t2, j));
                    if (zzH) {
                        return false;
                    }
                case 50:
                    zzH = zzpj.zzH(zzqf.zzf(t, j), zzqf.zzf(t2, j));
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
                    long zzy = zzy(i) & 1048575;
                    if (zzqf.zzc(t, zzy) == zzqf.zzc(t2, zzy) && zzpj.zzH(zzqf.zzf(t, j), zzqf.zzf(t2, j))) {
                    }
                    return false;
                default:
            }
        }
        if (!this.zzn.zzc(t).equals(this.zzn.zzc(t2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzo.zzb(t).equals(this.zzo.zzb(t2));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final boolean zzj(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzk) {
            int i6 = this.zzj[i5];
            int i7 = this.zzc[i6];
            int zzB = zzB(i6);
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
            if ((268435456 & zzB) != 0 && !zzN(t, i6, i, i2, i10)) {
                return false;
            }
            int zzA = zzA(zzB);
            if (zzA != 9 && zzA != 17) {
                if (zzA != 27) {
                    if (zzA == 60 || zzA == 68) {
                        if (zzP(t, i7, i6) && !zzO(t, zzB, zzE(i6))) {
                            return false;
                        }
                    } else if (zzA != 49) {
                        if (zzA == 50 && !((zzop) zzqf.zzf(t, zzB & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzqf.zzf(t, zzB & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzph zzE = zzE(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzE.zzj(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (zzN(t, i6, i, i2, i10) && !zzO(t, zzB, zzE(i6))) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return !this.zzh || this.zzo.zzb(t).zzl();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0503 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0158  */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzm(T t, zzmz zzmzVar) throws IOException {
        Iterator<Map.Entry<?, Object>> it;
        Map.Entry<?, ?> entry;
        int length;
        int i;
        if (this.zzi) {
            if (this.zzh) {
                zzni<?> zzb2 = this.zzo.zzb(t);
                if (!zzb2.zza.isEmpty()) {
                    it = zzb2.zzf();
                    entry = (Map.Entry) it.next();
                    length = this.zzc.length;
                    for (i = 0; i < length; i += 3) {
                        int zzB = zzB(i);
                        int i2 = this.zzc[i];
                        while (entry != null) {
                            this.zzo.zza(entry);
                            if (i2 >= 202056002) {
                                this.zzo.zzg(zzmzVar, entry);
                                entry = it.hasNext() ? (Map.Entry) it.next() : null;
                            } else {
                                switch (zzA(zzB)) {
                                    case 0:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzf(i2, zzqf.zza(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzo(i2, zzqf.zzb(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 2:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzt(i2, zzqf.zzd(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 3:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzK(i2, zzqf.zzd(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 4:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzr(i2, zzqf.zzc(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 5:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzm(i2, zzqf.zzd(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 6:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzk(i2, zzqf.zzc(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 7:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzb(i2, zzqf.zzw(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 8:
                                        if (zzM(t, i)) {
                                            zzT(i2, zzqf.zzf(t, zzB & 1048575), zzmzVar);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 9:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzv(i2, zzqf.zzf(t, zzB & 1048575), zzE(i));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 10:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzd(i2, (zzmr) zzqf.zzf(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 11:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzI(i2, zzqf.zzc(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 12:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzi(i2, zzqf.zzc(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 13:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzx(i2, zzqf.zzc(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 14:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzz(i2, zzqf.zzd(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 15:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzB(i2, zzqf.zzc(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 16:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzD(i2, zzqf.zzd(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 17:
                                        if (zzM(t, i)) {
                                            zzmzVar.zzq(i2, zzqf.zzf(t, zzB & 1048575), zzE(i));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 18:
                                        zzpj.zzL(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 19:
                                        zzpj.zzP(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 20:
                                        zzpj.zzS(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 21:
                                        zzpj.zzaa(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 22:
                                        zzpj.zzR(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 23:
                                        zzpj.zzO(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 24:
                                        zzpj.zzN(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 25:
                                        zzpj.zzJ(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 26:
                                        zzpj.zzY(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar);
                                        break;
                                    case 27:
                                        zzpj.zzT(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, zzE(i));
                                        break;
                                    case 28:
                                        zzpj.zzK(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar);
                                        break;
                                    case 29:
                                        zzpj.zzZ(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 30:
                                        zzpj.zzM(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 31:
                                        zzpj.zzU(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 32:
                                        zzpj.zzV(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 33:
                                        zzpj.zzW(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 34:
                                        zzpj.zzX(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, false);
                                        break;
                                    case 35:
                                        zzpj.zzL(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 36:
                                        zzpj.zzP(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 37:
                                        zzpj.zzS(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 38:
                                        zzpj.zzaa(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 39:
                                        zzpj.zzR(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 40:
                                        zzpj.zzO(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 41:
                                        zzpj.zzN(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 42:
                                        zzpj.zzJ(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 43:
                                        zzpj.zzZ(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 44:
                                        zzpj.zzM(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 45:
                                        zzpj.zzU(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 46:
                                        zzpj.zzV(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 47:
                                        zzpj.zzW(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 48:
                                        zzpj.zzX(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, true);
                                        break;
                                    case 49:
                                        zzpj.zzQ(this.zzc[i], (List) zzqf.zzf(t, zzB & 1048575), zzmzVar, zzE(i));
                                        break;
                                    case 50:
                                        zzS(zzmzVar, i2, zzqf.zzf(t, zzB & 1048575), i);
                                        break;
                                    case 51:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzf(i2, zzn(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 52:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzo(i2, zzo(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 53:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzt(i2, zzC(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 54:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzK(i2, zzC(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 55:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzr(i2, zzr(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 56:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzm(i2, zzC(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 57:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzk(i2, zzr(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 58:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzb(i2, zzQ(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 59:
                                        if (zzP(t, i2, i)) {
                                            zzT(i2, zzqf.zzf(t, zzB & 1048575), zzmzVar);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 60:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzv(i2, zzqf.zzf(t, zzB & 1048575), zzE(i));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 61:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzd(i2, (zzmr) zzqf.zzf(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 62:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzI(i2, zzr(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 63:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzi(i2, zzr(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 64:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzx(i2, zzr(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 65:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzz(i2, zzC(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 66:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzB(i2, zzr(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 67:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzD(i2, zzC(t, zzB & 1048575));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 68:
                                        if (zzP(t, i2, i)) {
                                            zzmzVar.zzq(i2, zzqf.zzf(t, zzB & 1048575), zzE(i));
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            }
                        }
                        switch (zzA(zzB)) {
                        }
                    }
                    while (entry != null) {
                        this.zzo.zzg(zzmzVar, entry);
                        entry = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    zzpv<?, ?> zzpvVar = this.zzn;
                    zzpvVar.zzj(zzpvVar.zzc(t), zzmzVar);
                    return;
                }
            }
            it = null;
            entry = null;
            length = this.zzc.length;
            while (i < length) {
            }
            while (entry != null) {
            }
            zzpv<?, ?> zzpvVar2 = this.zzn;
            zzpvVar2.zzj(zzpvVar2.zzc(t), zzmzVar);
            return;
        }
        zzR(t, zzmzVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzph
    public final void zzg(T t, T t2) {
        Objects.requireNonNull(t2);
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzB = zzB(i);
            long j = 1048575 & zzB;
            int i2 = this.zzc[i];
            switch (zzA(zzB)) {
                case 0:
                    if (zzM(t2, i)) {
                        zzqf.zzo(t, j, zzqf.zza(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzM(t2, i)) {
                        zzqf.zzp(t, j, zzqf.zzb(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzM(t2, i)) {
                        zzqf.zzr(t, j, zzqf.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzM(t2, i)) {
                        zzqf.zzr(t, j, zzqf.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzM(t2, i)) {
                        zzqf.zzq(t, j, zzqf.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzM(t2, i)) {
                        zzqf.zzr(t, j, zzqf.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzM(t2, i)) {
                        zzqf.zzq(t, j, zzqf.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzM(t2, i)) {
                        zzqf.zzm(t, j, zzqf.zzw(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzM(t2, i)) {
                        zzqf.zzs(t, j, zzqf.zzf(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzH(t, t2, i);
                    break;
                case 10:
                    if (zzM(t2, i)) {
                        zzqf.zzs(t, j, zzqf.zzf(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzM(t2, i)) {
                        zzqf.zzq(t, j, zzqf.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzM(t2, i)) {
                        zzqf.zzq(t, j, zzqf.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzM(t2, i)) {
                        zzqf.zzq(t, j, zzqf.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzM(t2, i)) {
                        zzqf.zzr(t, j, zzqf.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzM(t2, i)) {
                        zzqf.zzq(t, j, zzqf.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzM(t2, i)) {
                        zzqf.zzr(t, j, zzqf.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzH(t, t2, i);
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
                    this.zzm.zzb(t, t2, j);
                    break;
                case 50:
                    zzpj.zzI(this.zzq, t, t2, j);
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
                    if (zzP(t2, i2, i)) {
                        zzqf.zzs(t, j, zzqf.zzf(t2, j));
                        zzK(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzI(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzP(t2, i2, i)) {
                        zzqf.zzs(t, j, zzqf.zzf(t2, j));
                        zzK(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzI(t, t2, i);
                    break;
            }
        }
        zzpj.zzF(this.zzn, t, t2);
        if (this.zzh) {
            zzpj.zzE(this.zzo, t, t2);
        }
    }
}
