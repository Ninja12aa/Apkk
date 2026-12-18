package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@21.3.0 */
/* loaded from: classes.dex */
public final class zzml implements zzmt {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zznu.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzmi zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzlw zzm;
    private final zznk zzn;
    private final zzko zzo;
    private final zzmn zzp;
    private final zzmd zzq;

    private zzml(int[] iArr, Object[] objArr, int i, int i2, zzmi zzmiVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzmn zzmnVar, zzlw zzlwVar, zznk zznkVar, zzko zzkoVar, zzmd zzmdVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = z;
        boolean z3 = false;
        if (zzkoVar != null && zzkoVar.zzc(zzmiVar)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzp = zzmnVar;
        this.zzm = zzlwVar;
        this.zzn = zznkVar;
        this.zzo = zzkoVar;
        this.zzg = zzmiVar;
        this.zzq = zzmdVar;
    }

    private final zzlf zzA(int i) {
        int i2 = i / 3;
        return (zzlf) this.zzd[i2 + i2 + 1];
    }

    private final zzmt zzB(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzmt zzmtVar = (zzmt) this.zzd[i3];
        if (zzmtVar != null) {
            return zzmtVar;
        }
        zzmt zzb2 = zzmq.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzC(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzD(Object obj, int i) {
        zzmt zzB = zzB(i);
        int zzy = zzy(i) & 1048575;
        if (!zzP(obj, i)) {
            return zzB.zze();
        }
        Object object = zzb.getObject(obj, zzy);
        if (zzS(object)) {
            return object;
        }
        Object zze = zzB.zze();
        if (object != null) {
            zzB.zzg(zze, object);
        }
        return zze;
    }

    private final Object zzE(Object obj, int i, int i2) {
        zzmt zzB = zzB(i2);
        if (!zzT(obj, i, i2)) {
            return zzB.zze();
        }
        Object object = zzb.getObject(obj, zzy(i2) & 1048575);
        if (zzS(object)) {
            return object;
        }
        Object zze = zzB.zze();
        if (object != null) {
            zzB.zzg(zze, object);
        }
        return zze;
    }

    private static Field zzF(Class cls, String str) {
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

    private static void zzG(Object obj) {
        if (!zzS(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzH(Object obj, Object obj2, int i) {
        if (zzP(obj2, i)) {
            int zzy = zzy(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzy;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzmt zzB = zzB(i);
            if (!zzP(obj, i)) {
                if (!zzS(object)) {
                    unsafe.putObject(obj, j, object);
                } else {
                    Object zze = zzB.zze();
                    zzB.zzg(zze, object);
                    unsafe.putObject(obj, j, zze);
                }
                zzJ(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzS(object2)) {
                Object zze2 = zzB.zze();
                zzB.zzg(zze2, object2);
                unsafe.putObject(obj, j, zze2);
                object2 = zze2;
            }
            zzB.zzg(object2, object);
        }
    }

    private final void zzI(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzT(obj2, i2, i)) {
            int zzy = zzy(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzy;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzmt zzB = zzB(i);
            if (!zzT(obj, i2, i)) {
                if (!zzS(object)) {
                    unsafe.putObject(obj, j, object);
                } else {
                    Object zze = zzB.zze();
                    zzB.zzg(zze, object);
                    unsafe.putObject(obj, j, zze);
                }
                zzK(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzS(object2)) {
                Object zze2 = zzB.zze();
                zzB.zzg(zze2, object2);
                unsafe.putObject(obj, j, zze2);
                object2 = zze2;
            }
            zzB.zzg(object2, object);
        }
    }

    private final void zzJ(Object obj, int i) {
        int zzv = zzv(i);
        long j = 1048575 & zzv;
        if (j == 1048575) {
            return;
        }
        zznu.zzq(obj, j, (1 << (zzv >>> 20)) | zznu.zzc(obj, j));
    }

    private final void zzK(Object obj, int i, int i2) {
        zznu.zzq(obj, zzv(i2) & 1048575, i);
    }

    private final void zzL(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzy(i) & 1048575, obj2);
        zzJ(obj, i);
    }

    private final void zzM(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzy(i2) & 1048575, obj2);
        zzK(obj, i, i2);
    }

    private final void zzN(zzoc zzocVar, int i, Object obj, int i2) {
        if (obj == null) {
            return;
        }
        ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzC(i2));
        throw null;
    }

    private final boolean zzO(Object obj, Object obj2, int i) {
        return zzP(obj, i) == zzP(obj2, i);
    }

    private final boolean zzP(Object obj, int i) {
        int zzv = zzv(i);
        long j = zzv & 1048575;
        if (j != 1048575) {
            return ((1 << (zzv >>> 20)) & zznu.zzc(obj, j)) != 0;
        }
        int zzy = zzy(i);
        long j2 = zzy & 1048575;
        switch (zzx(zzy)) {
            case 0:
                return Double.doubleToRawLongBits(zznu.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zznu.zzb(obj, j2)) != 0;
            case 2:
                return zznu.zzd(obj, j2) != 0;
            case 3:
                return zznu.zzd(obj, j2) != 0;
            case 4:
                return zznu.zzc(obj, j2) != 0;
            case 5:
                return zznu.zzd(obj, j2) != 0;
            case 6:
                return zznu.zzc(obj, j2) != 0;
            case 7:
                return zznu.zzw(obj, j2);
            case 8:
                Object zzf = zznu.zzf(obj, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzka) {
                    return !zzka.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zznu.zzf(obj, j2) != null;
            case 10:
                return !zzka.zzb.equals(zznu.zzf(obj, j2));
            case 11:
                return zznu.zzc(obj, j2) != 0;
            case 12:
                return zznu.zzc(obj, j2) != 0;
            case 13:
                return zznu.zzc(obj, j2) != 0;
            case 14:
                return zznu.zzd(obj, j2) != 0;
            case 15:
                return zznu.zzc(obj, j2) != 0;
            case 16:
                return zznu.zzd(obj, j2) != 0;
            case 17:
                return zznu.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzQ(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzP(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzR(Object obj, int i, zzmt zzmtVar) {
        return zzmtVar.zzk(zznu.zzf(obj, i & 1048575));
    }

    private static boolean zzS(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzlb) {
            return ((zzlb) obj).zzbR();
        }
        return true;
    }

    private final boolean zzT(Object obj, int i, int i2) {
        return zznu.zzc(obj, (long) (zzv(i2) & 1048575)) == i;
    }

    private static boolean zzU(Object obj, long j) {
        return ((Boolean) zznu.zzf(obj, j)).booleanValue();
    }

    private static final void zzV(int i, Object obj, zzoc zzocVar) {
        if (obj instanceof String) {
            zzocVar.zzF(i, (String) obj);
        } else {
            zzocVar.zzd(i, (zzka) obj);
        }
    }

    static zznl zzd(Object obj) {
        zzlb zzlbVar = (zzlb) obj;
        zznl zznlVar = zzlbVar.zzc;
        if (zznlVar != zznl.zzc()) {
            return zznlVar;
        }
        zznl zzf = zznl.zzf();
        zzlbVar.zzc = zzf;
        return zzf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x027b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzml zzl(Class cls, zzmf zzmfVar, zzmn zzmnVar, zzlw zzlwVar, zznk zznkVar, zzko zzkoVar, zzmd zzmdVar) {
        int i;
        int charAt;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char charAt2;
        int i8;
        char charAt3;
        int i9;
        char charAt4;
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
        boolean z;
        zzms zzmsVar;
        int i16;
        int i17;
        int objectFieldOffset;
        String str;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Field zzF;
        char charAt10;
        int i24;
        int i25;
        Object obj;
        Field zzF2;
        Object obj2;
        Field zzF3;
        int i26;
        char charAt11;
        int i27;
        char charAt12;
        int i28;
        char charAt13;
        int i29;
        char charAt14;
        if (zzmfVar instanceof zzms) {
            zzms zzmsVar2 = (zzms) zzmfVar;
            int zzc = zzmsVar2.zzc();
            String zzd = zzmsVar2.zzd();
            int length = zzd.length();
            int i30 = 0;
            int i31 = 55296;
            if (zzd.charAt(0) >= 55296) {
                int i32 = 1;
                while (true) {
                    i = i32 + 1;
                    if (zzd.charAt(i32) < 55296) {
                        break;
                    }
                    i32 = i;
                }
            } else {
                i = 1;
            }
            int i33 = i + 1;
            int charAt15 = zzd.charAt(i);
            if (charAt15 >= 55296) {
                int i34 = charAt15 & 8191;
                int i35 = 13;
                while (true) {
                    i29 = i33 + 1;
                    charAt14 = zzd.charAt(i33);
                    if (charAt14 < 55296) {
                        break;
                    }
                    i34 |= (charAt14 & 8191) << i35;
                    i35 += 13;
                    i33 = i29;
                }
                charAt15 = i34 | (charAt14 << i35);
                i33 = i29;
            }
            if (charAt15 == 0) {
                i5 = 0;
                charAt = 0;
                i4 = 0;
                i6 = 0;
                i3 = 0;
                iArr = zza;
                i2 = 0;
            } else {
                int i36 = i33 + 1;
                int charAt16 = zzd.charAt(i33);
                if (charAt16 >= 55296) {
                    int i37 = charAt16 & 8191;
                    int i38 = 13;
                    while (true) {
                        i14 = i36 + 1;
                        charAt9 = zzd.charAt(i36);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i37 |= (charAt9 & 8191) << i38;
                        i38 += 13;
                        i36 = i14;
                    }
                    charAt16 = i37 | (charAt9 << i38);
                    i36 = i14;
                }
                int i39 = i36 + 1;
                int charAt17 = zzd.charAt(i36);
                if (charAt17 >= 55296) {
                    int i40 = charAt17 & 8191;
                    int i41 = 13;
                    while (true) {
                        i13 = i39 + 1;
                        charAt8 = zzd.charAt(i39);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i40 |= (charAt8 & 8191) << i41;
                        i41 += 13;
                        i39 = i13;
                    }
                    charAt17 = i40 | (charAt8 << i41);
                    i39 = i13;
                }
                int i42 = i39 + 1;
                int charAt18 = zzd.charAt(i39);
                if (charAt18 >= 55296) {
                    int i43 = charAt18 & 8191;
                    int i44 = 13;
                    while (true) {
                        i12 = i42 + 1;
                        charAt7 = zzd.charAt(i42);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i43 |= (charAt7 & 8191) << i44;
                        i44 += 13;
                        i42 = i12;
                    }
                    charAt18 = i43 | (charAt7 << i44);
                    i42 = i12;
                }
                int i45 = i42 + 1;
                int charAt19 = zzd.charAt(i42);
                if (charAt19 >= 55296) {
                    int i46 = charAt19 & 8191;
                    int i47 = 13;
                    while (true) {
                        i11 = i45 + 1;
                        charAt6 = zzd.charAt(i45);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i46 |= (charAt6 & 8191) << i47;
                        i47 += 13;
                        i45 = i11;
                    }
                    charAt19 = i46 | (charAt6 << i47);
                    i45 = i11;
                }
                int i48 = i45 + 1;
                charAt = zzd.charAt(i45);
                if (charAt >= 55296) {
                    int i49 = charAt & 8191;
                    int i50 = 13;
                    while (true) {
                        i10 = i48 + 1;
                        charAt5 = zzd.charAt(i48);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i49 |= (charAt5 & 8191) << i50;
                        i50 += 13;
                        i48 = i10;
                    }
                    charAt = i49 | (charAt5 << i50);
                    i48 = i10;
                }
                int i51 = i48 + 1;
                int charAt20 = zzd.charAt(i48);
                if (charAt20 >= 55296) {
                    int i52 = charAt20 & 8191;
                    int i53 = 13;
                    while (true) {
                        i9 = i51 + 1;
                        charAt4 = zzd.charAt(i51);
                        if (charAt4 < 55296) {
                            break;
                        }
                        i52 |= (charAt4 & 8191) << i53;
                        i53 += 13;
                        i51 = i9;
                    }
                    charAt20 = i52 | (charAt4 << i53);
                    i51 = i9;
                }
                int i54 = i51 + 1;
                int charAt21 = zzd.charAt(i51);
                if (charAt21 >= 55296) {
                    int i55 = charAt21 & 8191;
                    int i56 = 13;
                    while (true) {
                        i8 = i54 + 1;
                        charAt3 = zzd.charAt(i54);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i55 |= (charAt3 & 8191) << i56;
                        i56 += 13;
                        i54 = i8;
                    }
                    charAt21 = i55 | (charAt3 << i56);
                    i54 = i8;
                }
                int i57 = i54 + 1;
                int charAt22 = zzd.charAt(i54);
                if (charAt22 >= 55296) {
                    int i58 = charAt22 & 8191;
                    int i59 = i57;
                    int i60 = 13;
                    while (true) {
                        i7 = i59 + 1;
                        charAt2 = zzd.charAt(i59);
                        if (charAt2 < 55296) {
                            break;
                        }
                        i58 |= (charAt2 & 8191) << i60;
                        i60 += 13;
                        i59 = i7;
                    }
                    charAt22 = i58 | (charAt2 << i60);
                    i57 = i7;
                }
                int i61 = charAt22 + charAt20 + charAt21;
                int i62 = charAt16 + charAt16 + charAt17;
                int[] iArr2 = new int[i61];
                i30 = charAt16;
                iArr = iArr2;
                i2 = charAt20;
                i3 = charAt22;
                i33 = i57;
                i4 = charAt18;
                i5 = i62;
                i6 = charAt19;
            }
            Unsafe unsafe = zzb;
            Object[] zze = zzmsVar2.zze();
            Class<?> cls2 = zzmsVar2.zza().getClass();
            int i63 = i3 + i2;
            int i64 = charAt + charAt;
            int[] iArr3 = new int[charAt * 3];
            Object[] objArr = new Object[i64];
            int i65 = i3;
            int i66 = i63;
            int i67 = 0;
            int i68 = 0;
            while (true) {
                if (zzc == 2) {
                    i15 = i67;
                    z = true;
                } else {
                    i15 = i67;
                    z = false;
                }
                if (i33 < length) {
                    int i69 = i33 + 1;
                    int charAt23 = zzd.charAt(i33);
                    if (charAt23 >= i31) {
                        int i70 = charAt23 & 8191;
                        int i71 = i69;
                        int i72 = 13;
                        while (true) {
                            i28 = i71 + 1;
                            charAt13 = zzd.charAt(i71);
                            zzmsVar = zzmsVar2;
                            if (charAt13 < 55296) {
                                break;
                            }
                            i70 |= (charAt13 & 8191) << i72;
                            i72 += 13;
                            i71 = i28;
                            zzmsVar2 = zzmsVar;
                        }
                        charAt23 = i70 | (charAt13 << i72);
                        i16 = i28;
                    } else {
                        zzmsVar = zzmsVar2;
                        i16 = i69;
                    }
                    int i73 = i16 + 1;
                    int charAt24 = zzd.charAt(i16);
                    int i74 = zzc;
                    char c = 55296;
                    if (charAt24 >= 55296) {
                        int i75 = charAt24 & 8191;
                        int i76 = 13;
                        while (true) {
                            i27 = i73 + 1;
                            charAt12 = zzd.charAt(i73);
                            if (charAt12 < c) {
                                break;
                            }
                            i75 |= (charAt12 & 8191) << i76;
                            i76 += 13;
                            i73 = i27;
                            c = 55296;
                        }
                        charAt24 = i75 | (charAt12 << i76);
                        i73 = i27;
                    }
                    if ((charAt24 & 1024) != 0) {
                        iArr[i15] = i68;
                        i15++;
                    }
                    int i77 = charAt24 & 255;
                    int i78 = length;
                    if (i77 >= 51) {
                        int i79 = i73 + 1;
                        int charAt25 = zzd.charAt(i73);
                        char c2 = 55296;
                        if (charAt25 >= 55296) {
                            int i80 = charAt25 & 8191;
                            int i81 = i79;
                            int i82 = 13;
                            while (true) {
                                i26 = i81 + 1;
                                charAt11 = zzd.charAt(i81);
                                if (charAt11 < c2) {
                                    break;
                                }
                                i80 |= (charAt11 & 8191) << i82;
                                i82 += 13;
                                i81 = i26;
                                c2 = 55296;
                            }
                            charAt25 = i80 | (charAt11 << i82);
                            i24 = i26;
                        } else {
                            i24 = i79;
                        }
                        int i83 = i24;
                        int i84 = i77 - 51;
                        i17 = i30;
                        if (i84 == 9 || i84 == 17) {
                            int i85 = i68 / 3;
                            i25 = i5 + 1;
                            objArr[i85 + i85 + 1] = zze[i5];
                        } else {
                            if (i84 == 12 && !z) {
                                int i86 = i68 / 3;
                                i25 = i5 + 1;
                                objArr[i86 + i86 + 1] = zze[i5];
                            }
                            int i87 = charAt25 + charAt25;
                            obj = zze[i87];
                            if (!(obj instanceof Field)) {
                                zzF2 = (Field) obj;
                            } else {
                                zzF2 = zzF(cls2, (String) obj);
                                zze[i87] = zzF2;
                            }
                            int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzF2);
                            int i88 = i87 + 1;
                            obj2 = zze[i88];
                            if (!(obj2 instanceof Field)) {
                                zzF3 = (Field) obj2;
                            } else {
                                zzF3 = zzF(cls2, (String) obj2);
                                zze[i88] = zzF3;
                            }
                            str = zzd;
                            i21 = (int) unsafe.objectFieldOffset(zzF3);
                            i22 = objectFieldOffset2;
                            i73 = i83;
                            i20 = 0;
                            i18 = 55296;
                        }
                        i5 = i25;
                        int i872 = charAt25 + charAt25;
                        obj = zze[i872];
                        if (!(obj instanceof Field)) {
                        }
                        int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzF2);
                        int i882 = i872 + 1;
                        obj2 = zze[i882];
                        if (!(obj2 instanceof Field)) {
                        }
                        str = zzd;
                        i21 = (int) unsafe.objectFieldOffset(zzF3);
                        i22 = objectFieldOffset22;
                        i73 = i83;
                        i20 = 0;
                        i18 = 55296;
                    } else {
                        i17 = i30;
                        int i89 = i5 + 1;
                        Field zzF4 = zzF(cls2, (String) zze[i5]);
                        if (i77 == 9 || i77 == 17) {
                            int i90 = i68 / 3;
                            objArr[i90 + i90 + 1] = zzF4.getType();
                        } else {
                            if (i77 == 27 || i77 == 49) {
                                int i91 = i68 / 3;
                                i5 += 2;
                                objArr[i91 + i91 + 1] = zze[i89];
                            } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                                if (!z) {
                                    int i92 = i68 / 3;
                                    i5 += 2;
                                    objArr[i92 + i92 + 1] = zze[i89];
                                }
                            } else if (i77 == 50) {
                                int i93 = i65 + 1;
                                iArr[i65] = i68;
                                int i94 = i68 / 3;
                                int i95 = i5 + 2;
                                int i96 = i94 + i94;
                                objArr[i96] = zze[i89];
                                if ((charAt24 & 2048) != 0) {
                                    objArr[i96 + 1] = zze[i95];
                                    i5 += 3;
                                } else {
                                    i5 = i95;
                                }
                                i65 = i93;
                            }
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzF4);
                            if ((charAt24 & 4096) == 4096 || i77 > 17) {
                                str = zzd;
                                i18 = 55296;
                                i19 = 1048575;
                                i20 = 0;
                            } else {
                                int i97 = i73 + 1;
                                int charAt26 = zzd.charAt(i73);
                                if (charAt26 >= 55296) {
                                    int i98 = charAt26 & 8191;
                                    int i99 = 13;
                                    while (true) {
                                        i23 = i97 + 1;
                                        charAt10 = zzd.charAt(i97);
                                        if (charAt10 < 55296) {
                                            break;
                                        }
                                        i98 |= (charAt10 & 8191) << i99;
                                        i99 += 13;
                                        i97 = i23;
                                    }
                                    charAt26 = i98 | (charAt10 << i99);
                                } else {
                                    i23 = i97;
                                }
                                int i100 = i17 + i17 + (charAt26 / 32);
                                Object obj3 = zze[i100];
                                str = zzd;
                                if (obj3 instanceof Field) {
                                    zzF = (Field) obj3;
                                } else {
                                    zzF = zzF(cls2, (String) obj3);
                                    zze[i100] = zzF;
                                }
                                i20 = charAt26 % 32;
                                i19 = (int) unsafe.objectFieldOffset(zzF);
                                i73 = i23;
                                i18 = 55296;
                            }
                            if (i77 >= 18 && i77 <= 49) {
                                iArr[i66] = objectFieldOffset;
                                i66++;
                            }
                            i21 = i19;
                            i22 = objectFieldOffset;
                        }
                        i5 = i89;
                        objectFieldOffset = (int) unsafe.objectFieldOffset(zzF4);
                        if ((charAt24 & 4096) == 4096) {
                        }
                        str = zzd;
                        i18 = 55296;
                        i19 = 1048575;
                        i20 = 0;
                        if (i77 >= 18) {
                            iArr[i66] = objectFieldOffset;
                            i66++;
                        }
                        i21 = i19;
                        i22 = objectFieldOffset;
                    }
                    int i101 = i68 + 1;
                    iArr3[i68] = charAt23;
                    int i102 = i68 + 2;
                    iArr3[i101] = ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 512) != 0 ? 536870912 : 0) | (i77 << 20) | i22;
                    i68 += 3;
                    iArr3[i102] = (i20 << 20) | i21;
                    i33 = i73;
                    i67 = i15;
                    zzc = i74;
                    i31 = i18;
                    length = i78;
                    zzmsVar2 = zzmsVar;
                    zzd = str;
                    i30 = i17;
                } else {
                    return new zzml(iArr3, objArr, i4, i6, zzmsVar2.zza(), z, false, iArr, i3, i63, zzmnVar, zzlwVar, zznkVar, zzkoVar, zzmdVar);
                }
            }
        } else {
            ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzmfVar);
            throw null;
        }
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zznu.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zznu.zzf(obj, j)).floatValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x003d. Please report as an issue. */
    private final int zzo(Object obj) {
        int i;
        int zzx;
        int zzx2;
        int zzy;
        int zzx3;
        int zzx4;
        int zzx5;
        int zzx6;
        int zzn;
        int zzx7;
        int zzy2;
        int zzx8;
        int zzx9;
        Unsafe unsafe = zzb;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1048575;
        for (int i5 = 0; i5 < this.zzc.length; i5 += 3) {
            int zzy3 = zzy(i5);
            int[] iArr = this.zzc;
            int i6 = iArr[i5];
            int zzx10 = zzx(zzy3);
            if (zzx10 <= 17) {
                int i7 = iArr[i5 + 2];
                int i8 = i7 & 1048575;
                int i9 = i7 >>> 20;
                if (i8 != i4) {
                    i3 = unsafe.getInt(obj, i8);
                    i4 = i8;
                }
                i = 1 << i9;
            } else {
                i = 0;
            }
            long j = zzy3 & 1048575;
            switch (zzx10) {
                case 0:
                    if ((i3 & i) != 0) {
                        zzx = zzki.zzx(i6 << 3);
                        zzn = zzx + 8;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i3 & i) != 0) {
                        zzx2 = zzki.zzx(i6 << 3);
                        zzn = zzx2 + 4;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i3 & i) != 0) {
                        zzy = zzki.zzy(unsafe.getLong(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i3 & i) != 0) {
                        zzy = zzki.zzy(unsafe.getLong(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i3 & i) != 0) {
                        zzy = zzki.zzu(unsafe.getInt(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i3 & i) != 0) {
                        zzx = zzki.zzx(i6 << 3);
                        zzn = zzx + 8;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i3 & i) != 0) {
                        zzx2 = zzki.zzx(i6 << 3);
                        zzn = zzx2 + 4;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i3 & i) != 0) {
                        zzx4 = zzki.zzx(i6 << 3);
                        zzn = zzx4 + 1;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i3 & i) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzka) {
                            int i10 = i6 << 3;
                            int i11 = zzki.$r8$clinit;
                            int zzd = ((zzka) object).zzd();
                            zzx5 = zzki.zzx(zzd) + zzd;
                            zzx6 = zzki.zzx(i10);
                            zzn = zzx6 + zzx5;
                            i2 += zzn;
                            break;
                        } else {
                            zzy = zzki.zzw((String) object);
                            zzx3 = zzki.zzx(i6 << 3);
                            i2 += zzx3 + zzy;
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if ((i3 & i) != 0) {
                        zzn = zzmv.zzn(i6, unsafe.getObject(obj, j), zzB(i5));
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i3 & i) != 0) {
                        zzka zzkaVar = (zzka) unsafe.getObject(obj, j);
                        int i12 = i6 << 3;
                        int i13 = zzki.$r8$clinit;
                        int zzd2 = zzkaVar.zzd();
                        zzx5 = zzki.zzx(zzd2) + zzd2;
                        zzx6 = zzki.zzx(i12);
                        zzn = zzx6 + zzx5;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i3 & i) != 0) {
                        zzy = zzki.zzx(unsafe.getInt(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i3 & i) != 0) {
                        zzy = zzki.zzu(unsafe.getInt(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i3 & i) != 0) {
                        zzx2 = zzki.zzx(i6 << 3);
                        zzn = zzx2 + 4;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i3 & i) != 0) {
                        zzx = zzki.zzx(i6 << 3);
                        zzn = zzx + 8;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i3 & i) != 0) {
                        int i14 = unsafe.getInt(obj, j);
                        zzx3 = zzki.zzx(i6 << 3);
                        zzy = zzki.zzx((i14 >> 31) ^ (i14 + i14));
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i & i3) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        zzx7 = zzki.zzx(i6 << 3);
                        zzy2 = zzki.zzy((j2 + j2) ^ (j2 >> 63));
                        zzn = zzx7 + zzy2;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i3 & i) != 0) {
                        zzn = zzki.zzt(i6, (zzmi) unsafe.getObject(obj, j), zzB(i5));
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzn = zzmv.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 19:
                    zzn = zzmv.zze(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 20:
                    zzn = zzmv.zzl(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 21:
                    zzn = zzmv.zzw(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 22:
                    zzn = zzmv.zzj(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 23:
                    zzn = zzmv.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 24:
                    zzn = zzmv.zze(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 25:
                    zzn = zzmv.zza(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 26:
                    zzn = zzmv.zzt(i6, (List) unsafe.getObject(obj, j));
                    i2 += zzn;
                    break;
                case 27:
                    zzn = zzmv.zzo(i6, (List) unsafe.getObject(obj, j), zzB(i5));
                    i2 += zzn;
                    break;
                case 28:
                    zzn = zzmv.zzb(i6, (List) unsafe.getObject(obj, j));
                    i2 += zzn;
                    break;
                case 29:
                    zzn = zzmv.zzu(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 30:
                    zzn = zzmv.zzc(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 31:
                    zzn = zzmv.zze(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 32:
                    zzn = zzmv.zzg(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 33:
                    zzn = zzmv.zzp(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 34:
                    zzn = zzmv.zzr(i6, (List) unsafe.getObject(obj, j), false);
                    i2 += zzn;
                    break;
                case 35:
                    zzy = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i15 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i15);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzy = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i16 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i16);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzy = zzmv.zzm((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i17 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i17);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzy = zzmv.zzx((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i18 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i18);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzy = zzmv.zzk((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i19 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i19);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzy = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i20 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i20);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzy = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i21 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i21);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list = (List) unsafe.getObject(obj, j);
                    int i22 = zzmv.$r8$clinit;
                    zzy = list.size();
                    if (zzy > 0) {
                        int i23 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i23);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzy = zzmv.zzv((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i24 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i24);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzy = zzmv.zzd((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i25 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i25);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzy = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i26 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i26);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzy = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i27 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i27);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzy = zzmv.zzq((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i28 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i28);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzy = zzmv.zzs((List) unsafe.getObject(obj, j));
                    if (zzy > 0) {
                        int i29 = i6 << 3;
                        zzx8 = zzki.zzx(zzy);
                        zzx9 = zzki.zzx(i29);
                        zzx3 = zzx9 + zzx8;
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzn = zzmv.zzi(i6, (List) unsafe.getObject(obj, j), zzB(i5));
                    i2 += zzn;
                    break;
                case 50:
                    zzmd.zza(i6, unsafe.getObject(obj, j), zzC(i5));
                    break;
                case 51:
                    if (zzT(obj, i6, i5)) {
                        zzx = zzki.zzx(i6 << 3);
                        zzn = zzx + 8;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(obj, i6, i5)) {
                        zzx2 = zzki.zzx(i6 << 3);
                        zzn = zzx2 + 4;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(obj, i6, i5)) {
                        zzy = zzki.zzy(zzz(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(obj, i6, i5)) {
                        zzy = zzki.zzy(zzz(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(obj, i6, i5)) {
                        zzy = zzki.zzu(zzp(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(obj, i6, i5)) {
                        zzx = zzki.zzx(i6 << 3);
                        zzn = zzx + 8;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(obj, i6, i5)) {
                        zzx2 = zzki.zzx(i6 << 3);
                        zzn = zzx2 + 4;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(obj, i6, i5)) {
                        zzx4 = zzki.zzx(i6 << 3);
                        zzn = zzx4 + 1;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzT(obj, i6, i5)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzka) {
                            int i30 = i6 << 3;
                            int i31 = zzki.$r8$clinit;
                            int zzd3 = ((zzka) object2).zzd();
                            zzx5 = zzki.zzx(zzd3) + zzd3;
                            zzx6 = zzki.zzx(i30);
                            zzn = zzx6 + zzx5;
                            i2 += zzn;
                            break;
                        } else {
                            zzy = zzki.zzw((String) object2);
                            zzx3 = zzki.zzx(i6 << 3);
                            i2 += zzx3 + zzy;
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (zzT(obj, i6, i5)) {
                        zzn = zzmv.zzn(i6, unsafe.getObject(obj, j), zzB(i5));
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(obj, i6, i5)) {
                        zzka zzkaVar2 = (zzka) unsafe.getObject(obj, j);
                        int i32 = i6 << 3;
                        int i33 = zzki.$r8$clinit;
                        int zzd4 = zzkaVar2.zzd();
                        zzx5 = zzki.zzx(zzd4) + zzd4;
                        zzx6 = zzki.zzx(i32);
                        zzn = zzx6 + zzx5;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(obj, i6, i5)) {
                        zzy = zzki.zzx(zzp(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(obj, i6, i5)) {
                        zzy = zzki.zzu(zzp(obj, j));
                        zzx3 = zzki.zzx(i6 << 3);
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(obj, i6, i5)) {
                        zzx2 = zzki.zzx(i6 << 3);
                        zzn = zzx2 + 4;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(obj, i6, i5)) {
                        zzx = zzki.zzx(i6 << 3);
                        zzn = zzx + 8;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(obj, i6, i5)) {
                        int zzp = zzp(obj, j);
                        zzx3 = zzki.zzx(i6 << 3);
                        zzy = zzki.zzx((zzp >> 31) ^ (zzp + zzp));
                        i2 += zzx3 + zzy;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(obj, i6, i5)) {
                        long zzz = zzz(obj, j);
                        zzx7 = zzki.zzx(i6 << 3);
                        zzy2 = zzki.zzy((zzz + zzz) ^ (zzz >> 63));
                        zzn = zzx7 + zzy2;
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(obj, i6, i5)) {
                        zzn = zzki.zzt(i6, (zzmi) unsafe.getObject(obj, j), zzB(i5));
                        i2 += zzn;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zznk zznkVar = this.zzn;
        int zza2 = i2 + zznkVar.zza(zznkVar.zzd(obj));
        if (!this.zzh) {
            return zza2;
        }
        this.zzo.zza(obj);
        throw null;
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zznu.zzf(obj, j)).intValue();
    }

    private final int zzq(Object obj, byte[] bArr, int i, int i2, int i3, long j, zzjn zzjnVar) {
        Unsafe unsafe = zzb;
        Object zzC = zzC(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((zzmc) object).zze()) {
            zzmc zzb2 = zzmc.zza().zzb();
            zzmd.zzb(zzb2, object);
            unsafe.putObject(obj, j, zzb2);
        }
        ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzC);
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0018. Please report as an issue. */
    private final int zzr(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzjn zzjnVar) {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzjo.zzp(bArr, i))));
                int i9 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzjo.zzb(bArr, i))));
                int i10 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int zzm = zzjo.zzm(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Long.valueOf(zzjnVar.zzb));
                unsafe.putInt(obj, j2, i4);
                return zzm;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int zzj = zzjo.zzj(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzjnVar.zza));
                unsafe.putInt(obj, j2, i4);
                return zzj;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(zzjo.zzp(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(zzjo.zzb(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int zzm2 = zzjo.zzm(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Boolean.valueOf(zzjnVar.zzb != 0));
                unsafe.putInt(obj, j2, i4);
                return zzm2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int zzj2 = zzjo.zzj(bArr, i, zzjnVar);
                int i13 = zzjnVar.zza;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, "");
                } else if ((i6 & 536870912) == 0 || zznz.zze(bArr, zzj2, zzj2 + i13)) {
                    unsafe.putObject(obj, j, new String(bArr, zzj2, i13, zzlj.zzb));
                    zzj2 += i13;
                } else {
                    throw zzll.zzc();
                }
                unsafe.putInt(obj, j2, i4);
                return zzj2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object zzE = zzE(obj, i4, i8);
                int zzo = zzjo.zzo(zzE, zzB(i8), bArr, i, i2, zzjnVar);
                zzM(obj, i4, i8, zzE);
                return zzo;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int zza2 = zzjo.zza(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, zzjnVar.zzc);
                unsafe.putInt(obj, j2, i4);
                return zza2;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int zzj3 = zzjo.zzj(bArr, i, zzjnVar);
                int i14 = zzjnVar.zza;
                zzlf zzA = zzA(i8);
                if (zzA == null || zzA.zza(i14)) {
                    unsafe.putObject(obj, j, Integer.valueOf(i14));
                    unsafe.putInt(obj, j2, i4);
                    return zzj3;
                }
                zzd(obj).zzj(i3, Long.valueOf(i14));
                return zzj3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int zzj4 = zzjo.zzj(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzke.zzb(zzjnVar.zza)));
                unsafe.putInt(obj, j2, i4);
                return zzj4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int zzm3 = zzjo.zzm(bArr, i, zzjnVar);
                unsafe.putObject(obj, j, Long.valueOf(zzke.zzc(zzjnVar.zzb)));
                unsafe.putInt(obj, j2, i4);
                return zzm3;
            case 68:
                if (i5 == 3) {
                    Object zzE2 = zzE(obj, i4, i8);
                    int zzn = zzjo.zzn(zzE2, zzB(i8), bArr, i, i2, (i3 & (-8)) | 4, zzjnVar);
                    zzM(obj, i4, i8, zzE2);
                    return zzn;
                }
            default:
                return i;
        }
    }

    private final int zzs(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzjn zzjnVar) {
        int zzl;
        Unsafe unsafe = zzb;
        zzli zzliVar = (zzli) unsafe.getObject(obj, j2);
        if (!zzliVar.zzc()) {
            int size = zzliVar.size();
            zzliVar = zzliVar.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, zzliVar);
        }
        zzli zzliVar2 = zzliVar;
        Object obj2 = null;
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                    if (i5 == 1) {
                        ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzliVar2);
                        Double.longBitsToDouble(zzjo.zzp(bArr, i));
                        throw null;
                    }
                    return i;
                }
                ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzliVar2);
                int zzj = zzjo.zzj(bArr, i, zzjnVar);
                int i8 = zzjnVar.zza + zzj;
                if (zzj < i8) {
                    Double.longBitsToDouble(zzjo.zzp(bArr, zzj));
                    throw null;
                }
                if (zzj == i8) {
                    return zzj;
                }
                throw zzll.zzf();
            case 19:
            case 36:
                if (i5 != 2) {
                    if (i5 == 5) {
                        ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzliVar2);
                        Float.intBitsToFloat(zzjo.zzb(bArr, i));
                        throw null;
                    }
                    return i;
                }
                ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzliVar2);
                int zzj2 = zzjo.zzj(bArr, i, zzjnVar);
                int i9 = zzjnVar.zza + zzj2;
                if (zzj2 < i9) {
                    Float.intBitsToFloat(zzjo.zzb(bArr, zzj2));
                    throw null;
                }
                if (zzj2 == i9) {
                    return zzj2;
                }
                throw zzll.zzf();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzlx zzlxVar = (zzlx) zzliVar2;
                    int zzj3 = zzjo.zzj(bArr, i, zzjnVar);
                    int i10 = zzjnVar.zza + zzj3;
                    while (zzj3 < i10) {
                        zzj3 = zzjo.zzm(bArr, zzj3, zzjnVar);
                        zzlxVar.zzg(zzjnVar.zzb);
                    }
                    if (zzj3 == i10) {
                        return zzj3;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 0) {
                    zzlx zzlxVar2 = (zzlx) zzliVar2;
                    int zzm = zzjo.zzm(bArr, i, zzjnVar);
                    zzlxVar2.zzg(zzjnVar.zzb);
                    while (zzm < i2) {
                        int zzj4 = zzjo.zzj(bArr, zzm, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return zzm;
                        }
                        zzm = zzjo.zzm(bArr, zzj4, zzjnVar);
                        zzlxVar2.zzg(zzjnVar.zzb);
                    }
                    return zzm;
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzjo.zzf(bArr, i, zzliVar2, zzjnVar);
                }
                if (i5 == 0) {
                    return zzjo.zzl(i3, bArr, i, i2, zzliVar2, zzjnVar);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzlx zzlxVar3 = (zzlx) zzliVar2;
                    int zzj5 = zzjo.zzj(bArr, i, zzjnVar);
                    int i11 = zzjnVar.zza + zzj5;
                    while (zzj5 < i11) {
                        zzlxVar3.zzg(zzjo.zzp(bArr, zzj5));
                        zzj5 += 8;
                    }
                    if (zzj5 == i11) {
                        return zzj5;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 1) {
                    zzlx zzlxVar4 = (zzlx) zzliVar2;
                    zzlxVar4.zzg(zzjo.zzp(bArr, i));
                    int i12 = i + 8;
                    while (i12 < i2) {
                        int zzj6 = zzjo.zzj(bArr, i12, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return i12;
                        }
                        zzlxVar4.zzg(zzjo.zzp(bArr, zzj6));
                        i12 = zzj6 + 8;
                    }
                    return i12;
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzlc zzlcVar = (zzlc) zzliVar2;
                    int zzj7 = zzjo.zzj(bArr, i, zzjnVar);
                    int i13 = zzjnVar.zza + zzj7;
                    while (zzj7 < i13) {
                        zzlcVar.zzh(zzjo.zzb(bArr, zzj7));
                        zzj7 += 4;
                    }
                    if (zzj7 == i13) {
                        return zzj7;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 5) {
                    zzlc zzlcVar2 = (zzlc) zzliVar2;
                    zzlcVar2.zzh(zzjo.zzb(bArr, i));
                    int i14 = i + 4;
                    while (i14 < i2) {
                        int zzj8 = zzjo.zzj(bArr, i14, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return i14;
                        }
                        zzlcVar2.zzh(zzjo.zzb(bArr, zzj8));
                        i14 = zzj8 + 4;
                    }
                    return i14;
                }
                return i;
            case 25:
            case 42:
                if (i5 != 2) {
                    if (i5 == 0) {
                        ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzliVar2);
                        zzjo.zzm(bArr, i, zzjnVar);
                        long j3 = zzjnVar.zzb;
                        throw null;
                    }
                    return i;
                }
                ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzliVar2);
                int zzj9 = zzjo.zzj(bArr, i, zzjnVar);
                int i15 = zzjnVar.zza + zzj9;
                if (zzj9 < i15) {
                    zzjo.zzm(bArr, zzj9, zzjnVar);
                    throw null;
                }
                if (zzj9 == i15) {
                    return zzj9;
                }
                throw zzll.zzf();
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) != 0) {
                        int zzj10 = zzjo.zzj(bArr, i, zzjnVar);
                        int i16 = zzjnVar.zza;
                        if (i16 < 0) {
                            throw zzll.zzd();
                        }
                        if (i16 == 0) {
                            zzliVar2.add("");
                        } else {
                            int i17 = zzj10 + i16;
                            if (!zznz.zze(bArr, zzj10, i17)) {
                                throw zzll.zzc();
                            }
                            zzliVar2.add(new String(bArr, zzj10, i16, zzlj.zzb));
                            zzj10 = i17;
                        }
                        while (zzj10 < i2) {
                            int zzj11 = zzjo.zzj(bArr, zzj10, zzjnVar);
                            if (i3 != zzjnVar.zza) {
                                return zzj10;
                            }
                            zzj10 = zzjo.zzj(bArr, zzj11, zzjnVar);
                            int i18 = zzjnVar.zza;
                            if (i18 < 0) {
                                throw zzll.zzd();
                            }
                            if (i18 == 0) {
                                zzliVar2.add("");
                            } else {
                                int i19 = zzj10 + i18;
                                if (zznz.zze(bArr, zzj10, i19)) {
                                    zzliVar2.add(new String(bArr, zzj10, i18, zzlj.zzb));
                                    zzj10 = i19;
                                } else {
                                    throw zzll.zzc();
                                }
                            }
                        }
                        return zzj10;
                    }
                    int zzj12 = zzjo.zzj(bArr, i, zzjnVar);
                    int i20 = zzjnVar.zza;
                    if (i20 < 0) {
                        throw zzll.zzd();
                    }
                    if (i20 == 0) {
                        zzliVar2.add("");
                    } else {
                        zzliVar2.add(new String(bArr, zzj12, i20, zzlj.zzb));
                        zzj12 += i20;
                    }
                    while (zzj12 < i2) {
                        int zzj13 = zzjo.zzj(bArr, zzj12, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return zzj12;
                        }
                        zzj12 = zzjo.zzj(bArr, zzj13, zzjnVar);
                        int i21 = zzjnVar.zza;
                        if (i21 < 0) {
                            throw zzll.zzd();
                        }
                        if (i21 == 0) {
                            zzliVar2.add("");
                        } else {
                            zzliVar2.add(new String(bArr, zzj12, i21, zzlj.zzb));
                            zzj12 += i21;
                        }
                    }
                    return zzj12;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return zzjo.zze(zzB(i6), i3, bArr, i, i2, zzliVar2, zzjnVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int zzj14 = zzjo.zzj(bArr, i, zzjnVar);
                    int i22 = zzjnVar.zza;
                    if (i22 < 0) {
                        throw zzll.zzd();
                    }
                    if (i22 > bArr.length - zzj14) {
                        throw zzll.zzf();
                    }
                    if (i22 == 0) {
                        zzliVar2.add(zzka.zzb);
                    } else {
                        zzliVar2.add(zzka.zzl(bArr, zzj14, i22));
                        zzj14 += i22;
                    }
                    while (zzj14 < i2) {
                        int zzj15 = zzjo.zzj(bArr, zzj14, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return zzj14;
                        }
                        zzj14 = zzjo.zzj(bArr, zzj15, zzjnVar);
                        int i23 = zzjnVar.zza;
                        if (i23 >= 0) {
                            if (i23 > bArr.length - zzj14) {
                                throw zzll.zzf();
                            }
                            if (i23 == 0) {
                                zzliVar2.add(zzka.zzb);
                            } else {
                                zzliVar2.add(zzka.zzl(bArr, zzj14, i23));
                                zzj14 += i23;
                            }
                        } else {
                            throw zzll.zzd();
                        }
                    }
                    return zzj14;
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        zzl = zzjo.zzl(i3, bArr, i, i2, zzliVar2, zzjnVar);
                    }
                    return i;
                }
                zzl = zzjo.zzf(bArr, i, zzliVar2, zzjnVar);
                zzlf zzA = zzA(i6);
                zznk zznkVar = this.zzn;
                int i24 = zzmv.$r8$clinit;
                if (zzA != null) {
                    if (zzliVar2 != null) {
                        int size2 = zzliVar2.size();
                        int i25 = 0;
                        for (int i26 = 0; i26 < size2; i26++) {
                            Integer num = (Integer) zzliVar2.get(i26);
                            int intValue = num.intValue();
                            if (zzA.zza(intValue)) {
                                if (i26 != i25) {
                                    zzliVar2.set(i25, num);
                                }
                                i25++;
                            } else {
                                obj2 = zzmv.zzA(obj, i4, intValue, obj2, zznkVar);
                            }
                        }
                        if (i25 != size2) {
                            zzliVar2.subList(i25, size2).clear();
                            return zzl;
                        }
                    } else {
                        Iterator it = zzliVar2.iterator();
                        while (it.hasNext()) {
                            int intValue2 = ((Integer) it.next()).intValue();
                            if (!zzA.zza(intValue2)) {
                                obj2 = zzmv.zzA(obj, i4, intValue2, obj2, zznkVar);
                                it.remove();
                            }
                        }
                    }
                }
                return zzl;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzlc zzlcVar3 = (zzlc) zzliVar2;
                    int zzj16 = zzjo.zzj(bArr, i, zzjnVar);
                    int i27 = zzjnVar.zza + zzj16;
                    while (zzj16 < i27) {
                        zzj16 = zzjo.zzj(bArr, zzj16, zzjnVar);
                        zzlcVar3.zzh(zzke.zzb(zzjnVar.zza));
                    }
                    if (zzj16 == i27) {
                        return zzj16;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 0) {
                    zzlc zzlcVar4 = (zzlc) zzliVar2;
                    int zzj17 = zzjo.zzj(bArr, i, zzjnVar);
                    zzlcVar4.zzh(zzke.zzb(zzjnVar.zza));
                    while (zzj17 < i2) {
                        int zzj18 = zzjo.zzj(bArr, zzj17, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return zzj17;
                        }
                        zzj17 = zzjo.zzj(bArr, zzj18, zzjnVar);
                        zzlcVar4.zzh(zzke.zzb(zzjnVar.zza));
                    }
                    return zzj17;
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzlx zzlxVar5 = (zzlx) zzliVar2;
                    int zzj19 = zzjo.zzj(bArr, i, zzjnVar);
                    int i28 = zzjnVar.zza + zzj19;
                    while (zzj19 < i28) {
                        zzj19 = zzjo.zzm(bArr, zzj19, zzjnVar);
                        zzlxVar5.zzg(zzke.zzc(zzjnVar.zzb));
                    }
                    if (zzj19 == i28) {
                        return zzj19;
                    }
                    throw zzll.zzf();
                }
                if (i5 == 0) {
                    zzlx zzlxVar6 = (zzlx) zzliVar2;
                    int zzm2 = zzjo.zzm(bArr, i, zzjnVar);
                    zzlxVar6.zzg(zzke.zzc(zzjnVar.zzb));
                    while (zzm2 < i2) {
                        int zzj20 = zzjo.zzj(bArr, zzm2, zzjnVar);
                        if (i3 != zzjnVar.zza) {
                            return zzm2;
                        }
                        zzm2 = zzjo.zzm(bArr, zzj20, zzjnVar);
                        zzlxVar6.zzg(zzke.zzc(zzjnVar.zzb));
                    }
                    return zzm2;
                }
                return i;
            default:
                if (i5 == 3) {
                    zzmt zzB = zzB(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int zzc = zzjo.zzc(zzB, bArr, i, i2, i29, zzjnVar);
                    int i30 = i29;
                    zzjn zzjnVar2 = zzjnVar;
                    zzliVar2.add(zzjnVar2.zzc);
                    while (zzc < i2) {
                        int zzj21 = zzjo.zzj(bArr, zzc, zzjnVar2);
                        if (i3 != zzjnVar2.zza) {
                            return zzc;
                        }
                        int i31 = i30;
                        zzjn zzjnVar3 = zzjnVar2;
                        zzc = zzjo.zzc(zzB, bArr, zzj21, i2, i31, zzjnVar3);
                        zzliVar2.add(zzjnVar3.zzc);
                        i30 = i31;
                        zzjnVar2 = zzjnVar3;
                    }
                    return zzc;
                }
                return i;
        }
    }

    private final int zzt(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzw(i, 0);
    }

    private final int zzu(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzw(i, i2);
    }

    private final int zzv(int i) {
        return this.zzc[i + 2];
    }

    private final int zzw(int i, int i2) {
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

    private static int zzx(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzy(int i) {
        return this.zzc[i + 1];
    }

    private static long zzz(Object obj, long j) {
        return ((Long) zznu.zzf(obj, j)).longValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0037. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final int zza(Object obj) {
        int zzx;
        int zzx2;
        int zzy;
        int zzx3;
        int zzx4;
        int zzx5;
        int zzx6;
        int zzn;
        int zzx7;
        int zzy2;
        int zzx8;
        int zzx9;
        if (this.zzi) {
            Unsafe unsafe = zzb;
            int i = 0;
            for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
                int zzy3 = zzy(i2);
                int zzx10 = zzx(zzy3);
                int i3 = this.zzc[i2];
                int i4 = zzy3 & 1048575;
                if (zzx10 >= zzkt.zzJ.zza() && zzx10 <= zzkt.zzW.zza()) {
                    int i5 = this.zzc[i2 + 2];
                }
                long j = i4;
                switch (zzx10) {
                    case 0:
                        if (zzP(obj, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzP(obj, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzy(zznu.zzd(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzy(zznu.zzd(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzu(zznu.zzc(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzP(obj, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzP(obj, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzP(obj, i2)) {
                            zzx4 = zzki.zzx(i3 << 3);
                            zzn = zzx4 + 1;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzP(obj, i2)) {
                            Object zzf = zznu.zzf(obj, j);
                            if (zzf instanceof zzka) {
                                int i6 = i3 << 3;
                                int i7 = zzki.$r8$clinit;
                                int zzd = ((zzka) zzf).zzd();
                                zzx5 = zzki.zzx(zzd) + zzd;
                                zzx6 = zzki.zzx(i6);
                                zzn = zzx6 + zzx5;
                                i += zzn;
                                break;
                            } else {
                                zzy = zzki.zzw((String) zzf);
                                zzx3 = zzki.zzx(i3 << 3);
                                i += zzx3 + zzy;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (zzP(obj, i2)) {
                            zzn = zzmv.zzn(i3, zznu.zzf(obj, j), zzB(i2));
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (zzP(obj, i2)) {
                            zzka zzkaVar = (zzka) zznu.zzf(obj, j);
                            int i8 = i3 << 3;
                            int i9 = zzki.$r8$clinit;
                            int zzd2 = zzkaVar.zzd();
                            zzx5 = zzki.zzx(zzd2) + zzd2;
                            zzx6 = zzki.zzx(i8);
                            zzn = zzx6 + zzx5;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzx(zznu.zzc(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzu(zznu.zzc(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzP(obj, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzP(obj, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzP(obj, i2)) {
                            int zzc = zznu.zzc(obj, j);
                            zzx3 = zzki.zzx(i3 << 3);
                            zzy = zzki.zzx((zzc >> 31) ^ (zzc + zzc));
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzP(obj, i2)) {
                            long zzd3 = zznu.zzd(obj, j);
                            zzx7 = zzki.zzx(i3 << 3);
                            zzy2 = zzki.zzy((zzd3 + zzd3) ^ (zzd3 >> 63));
                            zzn = zzx7 + zzy2;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (zzP(obj, i2)) {
                            zzn = zzki.zzt(i3, (zzmi) zznu.zzf(obj, j), zzB(i2));
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        zzn = zzmv.zzg(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 19:
                        zzn = zzmv.zze(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 20:
                        zzn = zzmv.zzl(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 21:
                        zzn = zzmv.zzw(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 22:
                        zzn = zzmv.zzj(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 23:
                        zzn = zzmv.zzg(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 24:
                        zzn = zzmv.zze(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 25:
                        zzn = zzmv.zza(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 26:
                        zzn = zzmv.zzt(i3, (List) zznu.zzf(obj, j));
                        i += zzn;
                        break;
                    case 27:
                        zzn = zzmv.zzo(i3, (List) zznu.zzf(obj, j), zzB(i2));
                        i += zzn;
                        break;
                    case 28:
                        zzn = zzmv.zzb(i3, (List) zznu.zzf(obj, j));
                        i += zzn;
                        break;
                    case 29:
                        zzn = zzmv.zzu(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 30:
                        zzn = zzmv.zzc(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 31:
                        zzn = zzmv.zze(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 32:
                        zzn = zzmv.zzg(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 33:
                        zzn = zzmv.zzp(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 34:
                        zzn = zzmv.zzr(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 35:
                        zzy = zzmv.zzh((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i10 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i10);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        zzy = zzmv.zzf((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i11 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i11);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        zzy = zzmv.zzm((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i12 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i12);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        zzy = zzmv.zzx((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i13 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i13);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        zzy = zzmv.zzk((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i14 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i14);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        zzy = zzmv.zzh((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i15 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i15);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        zzy = zzmv.zzf((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i16 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i16);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        List list = (List) unsafe.getObject(obj, j);
                        int i17 = zzmv.$r8$clinit;
                        zzy = list.size();
                        if (zzy > 0) {
                            int i18 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i18);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        zzy = zzmv.zzv((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i19 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i19);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        zzy = zzmv.zzd((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i20 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i20);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        zzy = zzmv.zzf((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i21 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i21);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        zzy = zzmv.zzh((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i22 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i22);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        zzy = zzmv.zzq((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i23 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i23);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        zzy = zzmv.zzs((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i24 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i24);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        zzn = zzmv.zzi(i3, (List) zznu.zzf(obj, j), zzB(i2));
                        i += zzn;
                        break;
                    case 50:
                        zzmd.zza(i3, zznu.zzf(obj, j), zzC(i2));
                        break;
                    case 51:
                        if (zzT(obj, i3, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (zzT(obj, i3, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzy(zzz(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzy(zzz(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzu(zzp(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (zzT(obj, i3, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (zzT(obj, i3, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (zzT(obj, i3, i2)) {
                            zzx4 = zzki.zzx(i3 << 3);
                            zzn = zzx4 + 1;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (zzT(obj, i3, i2)) {
                            Object zzf2 = zznu.zzf(obj, j);
                            if (zzf2 instanceof zzka) {
                                int i25 = i3 << 3;
                                int i26 = zzki.$r8$clinit;
                                int zzd4 = ((zzka) zzf2).zzd();
                                zzx5 = zzki.zzx(zzd4) + zzd4;
                                zzx6 = zzki.zzx(i25);
                                zzn = zzx6 + zzx5;
                                i += zzn;
                                break;
                            } else {
                                zzy = zzki.zzw((String) zzf2);
                                zzx3 = zzki.zzx(i3 << 3);
                                i += zzx3 + zzy;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (zzT(obj, i3, i2)) {
                            zzn = zzmv.zzn(i3, zznu.zzf(obj, j), zzB(i2));
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (zzT(obj, i3, i2)) {
                            zzka zzkaVar2 = (zzka) zznu.zzf(obj, j);
                            int i27 = i3 << 3;
                            int i28 = zzki.$r8$clinit;
                            int zzd5 = zzkaVar2.zzd();
                            zzx5 = zzki.zzx(zzd5) + zzd5;
                            zzx6 = zzki.zzx(i27);
                            zzn = zzx6 + zzx5;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzx(zzp(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzu(zzp(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (zzT(obj, i3, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (zzT(obj, i3, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (zzT(obj, i3, i2)) {
                            int zzp = zzp(obj, j);
                            zzx3 = zzki.zzx(i3 << 3);
                            zzy = zzki.zzx((zzp >> 31) ^ (zzp + zzp));
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (zzT(obj, i3, i2)) {
                            long zzz = zzz(obj, j);
                            zzx7 = zzki.zzx(i3 << 3);
                            zzy2 = zzki.zzy((zzz + zzz) ^ (zzz >> 63));
                            zzn = zzx7 + zzy2;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (zzT(obj, i3, i2)) {
                            zzn = zzki.zzt(i3, (zzmi) zznu.zzf(obj, j), zzB(i2));
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                }
            }
            zznk zznkVar = this.zzn;
            return i + zznkVar.zza(zznkVar.zzd(obj));
        }
        return zzo(obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001c. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final int zzb(Object obj) {
        int i;
        long doubleToLongBits;
        int floatToIntBits;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int zzy = zzy(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & zzy;
            int i5 = 37;
            switch (zzx(zzy)) {
                case 0:
                    i = i2 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zznu.zza(obj, j));
                    byte[] bArr = zzlj.zzd;
                    floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i2 = i + floatToIntBits;
                    break;
                case 1:
                    i = i2 * 53;
                    floatToIntBits = Float.floatToIntBits(zznu.zzb(obj, j));
                    i2 = i + floatToIntBits;
                    break;
                case 2:
                    i = i2 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr2 = zzlj.zzd;
                    floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i2 = i + floatToIntBits;
                    break;
                case 3:
                    i = i2 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr3 = zzlj.zzd;
                    floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i2 = i + floatToIntBits;
                    break;
                case 4:
                    i = i2 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i2 = i + floatToIntBits;
                    break;
                case 5:
                    i = i2 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr4 = zzlj.zzd;
                    floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i2 = i + floatToIntBits;
                    break;
                case 6:
                    i = i2 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i2 = i + floatToIntBits;
                    break;
                case 7:
                    i = i2 * 53;
                    floatToIntBits = zzlj.zza(zznu.zzw(obj, j));
                    i2 = i + floatToIntBits;
                    break;
                case 8:
                    i = i2 * 53;
                    floatToIntBits = ((String) zznu.zzf(obj, j)).hashCode();
                    i2 = i + floatToIntBits;
                    break;
                case 9:
                    Object zzf = zznu.zzf(obj, j);
                    if (zzf != null) {
                        i5 = zzf.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    floatToIntBits = zznu.zzf(obj, j).hashCode();
                    i2 = i + floatToIntBits;
                    break;
                case 11:
                    i = i2 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i2 = i + floatToIntBits;
                    break;
                case 12:
                    i = i2 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i2 = i + floatToIntBits;
                    break;
                case 13:
                    i = i2 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i2 = i + floatToIntBits;
                    break;
                case 14:
                    i = i2 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr5 = zzlj.zzd;
                    floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i2 = i + floatToIntBits;
                    break;
                case 15:
                    i = i2 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i2 = i + floatToIntBits;
                    break;
                case 16:
                    i = i2 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr6 = zzlj.zzd;
                    floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i2 = i + floatToIntBits;
                    break;
                case 17:
                    Object zzf2 = zznu.zzf(obj, j);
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
                    floatToIntBits = zznu.zzf(obj, j).hashCode();
                    i2 = i + floatToIntBits;
                    break;
                case 50:
                    i = i2 * 53;
                    floatToIntBits = zznu.zzf(obj, j).hashCode();
                    i2 = i + floatToIntBits;
                    break;
                case 51:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzlj.zzd;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr8 = zzlj.zzd;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr9 = zzlj.zzd;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zzp(obj, j);
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr10 = zzlj.zzd;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zzp(obj, j);
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zzlj.zza(zzU(obj, j));
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = ((String) zznu.zzf(obj, j)).hashCode();
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zznu.zzf(obj, j).hashCode();
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zznu.zzf(obj, j).hashCode();
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zzp(obj, j);
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zzp(obj, j);
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zzp(obj, j);
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr11 = zzlj.zzd;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zzp(obj, j);
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr12 = zzlj.zzd;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(obj, i4, i3)) {
                        i = i2 * 53;
                        floatToIntBits = zznu.zzf(obj, j).hashCode();
                        i2 = i + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.zzn.zzd(obj).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzo.zza(obj);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Failed to find 'out' block for switch in B:107:0x0092. Please report as an issue. */
    public final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzjn zzjnVar) {
        int i4;
        Unsafe unsafe;
        zzml zzmlVar;
        Object obj2;
        int zzt;
        zzjn zzjnVar2;
        int i5;
        int i6;
        int i7;
        int i8;
        int zzi;
        zzkn zzknVar;
        int i9;
        int i10;
        zzjn zzjnVar3;
        int i11;
        Unsafe unsafe2;
        int i12;
        int i13;
        int i14;
        byte[] bArr2;
        Unsafe unsafe3;
        byte[] bArr3;
        Object obj3;
        zzjn zzjnVar4;
        int i15;
        byte[] bArr4;
        int zzm;
        byte[] bArr5;
        Unsafe unsafe4;
        int i16;
        zzjn zzjnVar5;
        int i17;
        int i18;
        int i19;
        zzml zzmlVar2 = this;
        Object obj4 = obj;
        byte[] bArr6 = bArr;
        int i20 = i2;
        zzjn zzjnVar6 = zzjnVar;
        zzG(obj4);
        Unsafe unsafe5 = zzb;
        int i21 = -1;
        int i22 = i;
        int i23 = -1;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 1048575;
        while (true) {
            if (i22 < i20) {
                int i28 = i22 + 1;
                int i29 = bArr6[i22];
                if (i29 < 0) {
                    i28 = zzjo.zzk(i29, bArr6, i28, zzjnVar6);
                    i29 = zzjnVar6.zza;
                }
                int i30 = i28;
                i26 = i29;
                int i31 = i26 >>> 3;
                if (i31 > i23) {
                    zzt = zzmlVar2.zzu(i31, i24 / 3);
                } else {
                    zzt = zzmlVar2.zzt(i31);
                }
                if (zzt == i21) {
                    zzjnVar2 = zzjnVar6;
                    i5 = i26;
                    i6 = i30;
                    i4 = i27;
                    unsafe = unsafe5;
                    i7 = i21;
                    i23 = i31;
                    i24 = 0;
                    zzmlVar = zzmlVar2;
                    obj2 = obj4;
                } else {
                    int i32 = i26 & 7;
                    int[] iArr = zzmlVar2.zzc;
                    int i33 = iArr[zzt + 1];
                    int zzx = zzx(i33);
                    long j = i33 & 1048575;
                    if (zzx <= 17) {
                        int i34 = iArr[zzt + 2];
                        int i35 = 1 << (i34 >>> 20);
                        int i36 = i34 & 1048575;
                        if (i36 != i27) {
                            i9 = i33;
                            if (i27 != 1048575) {
                                unsafe5.putInt(obj4, i27, i25);
                            }
                            i10 = i36;
                            i25 = unsafe5.getInt(obj4, i36);
                        } else {
                            i9 = i33;
                            i10 = i27;
                        }
                        switch (zzx) {
                            case 0:
                                zzjnVar3 = zzjnVar6;
                                i11 = zzt;
                                unsafe2 = unsafe5;
                                i12 = i25;
                                i13 = i26;
                                i14 = i30;
                                bArr2 = bArr;
                                if (i32 == 1) {
                                    zznu.zzo(obj4, j, Double.longBitsToDouble(zzjo.zzp(bArr2, i14)));
                                    i22 = i14 + 8;
                                    i25 = i12 | i35;
                                    i26 = i13;
                                    i20 = i2;
                                    bArr6 = bArr2;
                                    i24 = i11;
                                    i23 = i31;
                                    unsafe5 = unsafe2;
                                    zzjnVar6 = zzjnVar3;
                                    i27 = i10;
                                    i21 = -1;
                                    break;
                                } else {
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 1:
                                zzjnVar3 = zzjnVar6;
                                i11 = zzt;
                                unsafe2 = unsafe5;
                                i12 = i25;
                                i13 = i26;
                                i14 = i30;
                                bArr2 = bArr;
                                if (i32 == 5) {
                                    zznu.zzp(obj4, j, Float.intBitsToFloat(zzjo.zzb(bArr2, i14)));
                                    i22 = i14 + 4;
                                    i25 = i12 | i35;
                                    i26 = i13;
                                    i20 = i2;
                                    bArr6 = bArr2;
                                    i24 = i11;
                                    i23 = i31;
                                    unsafe5 = unsafe2;
                                    zzjnVar6 = zzjnVar3;
                                    i27 = i10;
                                    i21 = -1;
                                    break;
                                } else {
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 2:
                            case 3:
                                zzjnVar3 = zzjnVar6;
                                i11 = zzt;
                                unsafe3 = unsafe5;
                                i14 = i30;
                                bArr2 = bArr;
                                if (i32 == 0) {
                                    int zzm2 = zzjo.zzm(bArr2, i14, zzjnVar3);
                                    Object obj5 = obj4;
                                    unsafe3.putLong(obj5, j, zzjnVar3.zzb);
                                    unsafe2 = unsafe3;
                                    obj4 = obj5;
                                    i25 |= i35;
                                    i20 = i2;
                                    i22 = zzm2;
                                    bArr6 = bArr2;
                                    i24 = i11;
                                    i23 = i31;
                                    unsafe5 = unsafe2;
                                    zzjnVar6 = zzjnVar3;
                                    i27 = i10;
                                    i21 = -1;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    i12 = i25;
                                    i13 = i26;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 4:
                            case 11:
                                zzjnVar3 = zzjnVar6;
                                i11 = zzt;
                                unsafe3 = unsafe5;
                                i14 = i30;
                                bArr3 = bArr;
                                if (i32 == 0) {
                                    i22 = zzjo.zzj(bArr3, i14, zzjnVar3);
                                    unsafe3.putInt(obj4, j, zzjnVar3.zza);
                                    i25 |= i35;
                                    byte[] bArr7 = bArr3;
                                    unsafe5 = unsafe3;
                                    bArr6 = bArr7;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar3;
                                    i27 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i21 = -1;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    i12 = i25;
                                    i13 = i26;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 5:
                            case 14:
                                Object obj6 = obj4;
                                i11 = zzt;
                                if (i32 == 1) {
                                    Unsafe unsafe6 = unsafe5;
                                    bArr3 = bArr;
                                    zzjnVar3 = zzjnVar;
                                    unsafe6.putLong(obj6, j, zzjo.zzp(bArr, i30));
                                    unsafe3 = unsafe6;
                                    obj4 = obj6;
                                    i22 = i30 + 8;
                                    i25 |= i35;
                                    byte[] bArr72 = bArr3;
                                    unsafe5 = unsafe3;
                                    bArr6 = bArr72;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar3;
                                    i27 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i21 = -1;
                                    break;
                                } else {
                                    obj4 = obj6;
                                    zzjnVar3 = zzjnVar;
                                    unsafe2 = unsafe5;
                                    i12 = i25;
                                    i13 = i26;
                                    i14 = i30;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 6:
                            case 13:
                                Object obj7 = obj4;
                                i11 = zzt;
                                if (i32 == 5) {
                                    unsafe5.putInt(obj7, j, zzjo.zzb(bArr, i30));
                                    i22 = i30 + 4;
                                    i25 |= i35;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar;
                                    bArr6 = bArr;
                                    obj4 = obj7;
                                    i27 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i21 = -1;
                                    break;
                                } else {
                                    i14 = i30;
                                    unsafe2 = unsafe5;
                                    i12 = i25;
                                    i13 = i26;
                                    obj4 = obj7;
                                    zzjnVar3 = zzjnVar;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 7:
                                obj3 = obj4;
                                zzjnVar4 = zzjnVar6;
                                i11 = zzt;
                                i15 = i30;
                                bArr4 = bArr;
                                if (i32 == 0) {
                                    zzm = zzjo.zzm(bArr4, i15, zzjnVar4);
                                    zznu.zzm(obj3, j, zzjnVar4.zzb != 0);
                                    i25 |= i35;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar4;
                                    i24 = i11;
                                    i23 = i31;
                                    i22 = zzm;
                                    bArr6 = bArr4;
                                    obj4 = obj3;
                                    i27 = i10;
                                    i21 = -1;
                                    break;
                                } else {
                                    i14 = i15;
                                    unsafe2 = unsafe5;
                                    i12 = i25;
                                    i13 = i26;
                                    obj4 = obj3;
                                    zzjnVar3 = zzjnVar4;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 8:
                                obj3 = obj4;
                                zzjnVar4 = zzjnVar6;
                                i11 = zzt;
                                i15 = i30;
                                bArr4 = bArr;
                                if (i32 == 2) {
                                    if ((i9 & 536870912) == 0) {
                                        zzm = zzjo.zzg(bArr4, i15, zzjnVar4);
                                    } else {
                                        zzm = zzjo.zzh(bArr4, i15, zzjnVar4);
                                    }
                                    unsafe5.putObject(obj3, j, zzjnVar4.zzc);
                                    i25 |= i35;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar4;
                                    i24 = i11;
                                    i23 = i31;
                                    i22 = zzm;
                                    bArr6 = bArr4;
                                    obj4 = obj3;
                                    i27 = i10;
                                    i21 = -1;
                                    break;
                                } else {
                                    i14 = i15;
                                    unsafe2 = unsafe5;
                                    i12 = i25;
                                    i13 = i26;
                                    obj4 = obj3;
                                    zzjnVar3 = zzjnVar4;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 9:
                                i11 = zzt;
                                Unsafe unsafe7 = unsafe5;
                                zzjn zzjnVar7 = zzjnVar6;
                                if (i32 == 2) {
                                    Object obj8 = obj4;
                                    Object zzD = zzmlVar2.zzD(obj8, i11);
                                    obj3 = obj8;
                                    unsafe5 = unsafe7;
                                    zzm = zzjo.zzo(zzD, zzmlVar2.zzB(i11), bArr, i30, i2, zzjnVar7);
                                    bArr4 = bArr;
                                    zzjnVar4 = zzjnVar7;
                                    zzmlVar2.zzL(obj3, i11, zzD);
                                    i25 |= i35;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar4;
                                    i24 = i11;
                                    i23 = i31;
                                    i22 = zzm;
                                    bArr6 = bArr4;
                                    obj4 = obj3;
                                    i27 = i10;
                                    i21 = -1;
                                    break;
                                } else {
                                    obj3 = obj4;
                                    bArr4 = bArr;
                                    unsafe5 = unsafe7;
                                    i15 = i30;
                                    zzjnVar4 = zzjnVar7;
                                    i14 = i15;
                                    unsafe2 = unsafe5;
                                    i12 = i25;
                                    i13 = i26;
                                    obj4 = obj3;
                                    zzjnVar3 = zzjnVar4;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 10:
                                bArr5 = bArr;
                                i11 = zzt;
                                unsafe4 = unsafe5;
                                i16 = i30;
                                zzjnVar5 = zzjnVar6;
                                if (i32 == 2) {
                                    i22 = zzjo.zza(bArr5, i16, zzjnVar5);
                                    unsafe4.putObject(obj4, j, zzjnVar5.zzc);
                                    i25 |= i35;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar5;
                                    i24 = i11;
                                    i23 = i31;
                                    unsafe5 = unsafe4;
                                    bArr6 = bArr5;
                                    i27 = i10;
                                    i21 = -1;
                                    break;
                                } else {
                                    zzjnVar3 = zzjnVar5;
                                    unsafe2 = unsafe4;
                                    i14 = i16;
                                    i12 = i25;
                                    i13 = i26;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 12:
                                bArr5 = bArr;
                                i11 = zzt;
                                unsafe4 = unsafe5;
                                i16 = i30;
                                zzjnVar5 = zzjnVar6;
                                if (i32 != 0) {
                                    zzjnVar3 = zzjnVar5;
                                    unsafe2 = unsafe4;
                                    i14 = i16;
                                    i12 = i25;
                                    i13 = i26;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                } else {
                                    i22 = zzjo.zzj(bArr5, i16, zzjnVar5);
                                    int i37 = zzjnVar5.zza;
                                    zzlf zzA = zzmlVar2.zzA(i11);
                                    if (zzA == null || zzA.zza(i37)) {
                                        unsafe4.putInt(obj4, j, i37);
                                        i25 |= i35;
                                        i20 = i2;
                                        zzjnVar6 = zzjnVar5;
                                        i24 = i11;
                                        i23 = i31;
                                        unsafe5 = unsafe4;
                                        bArr6 = bArr5;
                                        i27 = i10;
                                        i21 = -1;
                                        break;
                                    } else {
                                        zzd(obj4).zzj(i26, Long.valueOf(i37));
                                        i20 = i2;
                                        zzjnVar6 = zzjnVar5;
                                        i24 = i11;
                                        i23 = i31;
                                        unsafe5 = unsafe4;
                                        bArr6 = bArr5;
                                        i27 = i10;
                                        i21 = -1;
                                    }
                                }
                                break;
                            case 15:
                                bArr5 = bArr;
                                i11 = zzt;
                                unsafe4 = unsafe5;
                                i16 = i30;
                                zzjnVar5 = zzjnVar6;
                                if (i32 == 0) {
                                    i22 = zzjo.zzj(bArr5, i16, zzjnVar5);
                                    unsafe4.putInt(obj4, j, zzke.zzb(zzjnVar5.zza));
                                    i25 |= i35;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar5;
                                    i24 = i11;
                                    i23 = i31;
                                    unsafe5 = unsafe4;
                                    bArr6 = bArr5;
                                    i27 = i10;
                                    i21 = -1;
                                    break;
                                } else {
                                    zzjnVar3 = zzjnVar5;
                                    unsafe2 = unsafe4;
                                    i14 = i16;
                                    i12 = i25;
                                    i13 = i26;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            case 16:
                                bArr5 = bArr;
                                zzjn zzjnVar8 = zzjnVar6;
                                i11 = zzt;
                                i16 = i30;
                                if (i32 == 0) {
                                    int zzm3 = zzjo.zzm(bArr5, i16, zzjnVar8);
                                    long zzc = zzke.zzc(zzjnVar8.zzb);
                                    Object obj9 = obj4;
                                    Unsafe unsafe8 = unsafe5;
                                    zzjnVar5 = zzjnVar8;
                                    unsafe8.putLong(obj9, j, zzc);
                                    unsafe4 = unsafe8;
                                    obj4 = obj9;
                                    i25 |= i35;
                                    i20 = i2;
                                    i22 = zzm3;
                                    zzjnVar6 = zzjnVar5;
                                    i24 = i11;
                                    i23 = i31;
                                    unsafe5 = unsafe4;
                                    bArr6 = bArr5;
                                    i27 = i10;
                                    i21 = -1;
                                    break;
                                } else {
                                    Unsafe unsafe9 = unsafe5;
                                    zzjnVar5 = zzjnVar8;
                                    unsafe4 = unsafe9;
                                    zzjnVar3 = zzjnVar5;
                                    unsafe2 = unsafe4;
                                    i14 = i16;
                                    i12 = i25;
                                    i13 = i26;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                            default:
                                if (i32 == 3) {
                                    Object zzD2 = zzmlVar2.zzD(obj4, zzt);
                                    zzjn zzjnVar9 = zzjnVar6;
                                    i11 = zzt;
                                    i22 = zzjo.zzn(zzD2, zzmlVar2.zzB(zzt), bArr, i30, i2, (i31 << 3) | 4, zzjnVar9);
                                    zzmlVar2.zzL(obj4, i11, zzD2);
                                    i25 |= i35;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar9;
                                    bArr6 = bArr;
                                    i27 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i21 = -1;
                                    break;
                                } else {
                                    i11 = zzt;
                                    zzjnVar3 = zzjnVar6;
                                    unsafe2 = unsafe5;
                                    i12 = i25;
                                    i13 = i26;
                                    i14 = i30;
                                    obj2 = obj4;
                                    i6 = i14;
                                    unsafe = unsafe2;
                                    i25 = i12;
                                    zzjnVar2 = zzjnVar3;
                                    i4 = i10;
                                    i24 = i11;
                                    i23 = i31;
                                    i7 = -1;
                                    i5 = i13;
                                    zzmlVar = zzmlVar2;
                                    break;
                                }
                        }
                    } else {
                        Unsafe unsafe10 = unsafe5;
                        int i38 = i25;
                        int i39 = zzt;
                        if (zzx != 27) {
                            i17 = i30;
                            if (zzx <= 49) {
                                unsafe = unsafe10;
                                i18 = i38;
                                i4 = i27;
                                i7 = -1;
                                int zzs = zzmlVar2.zzs(obj, bArr, i17, i2, i26, i31, i32, i39, i33, zzx, j, zzjnVar);
                                i26 = i26;
                                i39 = i39;
                                if (zzs != i17) {
                                    zzmlVar2 = this;
                                    obj4 = obj;
                                    bArr6 = bArr;
                                    i20 = i2;
                                    zzjnVar6 = zzjnVar;
                                    i22 = zzs;
                                    i23 = i31;
                                } else {
                                    zzmlVar = this;
                                    i6 = zzs;
                                    i23 = i31;
                                    i24 = i39;
                                    i5 = i26;
                                    i25 = i18;
                                    obj2 = obj;
                                    zzjnVar2 = zzjnVar;
                                }
                            } else {
                                i26 = i26;
                                unsafe = unsafe10;
                                i18 = i38;
                                i19 = i31;
                                i7 = -1;
                                i4 = i27;
                                if (zzx != 50) {
                                    zzjnVar2 = zzjnVar;
                                    i23 = i19;
                                    i5 = i26;
                                    int zzr = zzr(obj, bArr, i17, i2, i5, i23, i32, i33, zzx, j, i39, zzjnVar2);
                                    zzmlVar = this;
                                    obj2 = obj;
                                    i39 = i39;
                                    if (zzr != i17) {
                                        i26 = i5;
                                        zzjnVar6 = zzjnVar2;
                                        bArr6 = bArr;
                                        i20 = i2;
                                        i22 = zzr;
                                        zzmlVar2 = zzmlVar;
                                        obj4 = obj2;
                                    } else {
                                        i6 = zzr;
                                        i24 = i39;
                                        i25 = i18;
                                    }
                                } else if (i32 == 2) {
                                    int zzq = zzq(obj, bArr, i17, i2, i39, j, zzjnVar);
                                    if (zzq != i17) {
                                        zzmlVar2 = this;
                                        obj4 = obj;
                                        bArr6 = bArr;
                                        i20 = i2;
                                        zzjnVar6 = zzjnVar;
                                        i22 = zzq;
                                        i23 = i19;
                                    } else {
                                        zzmlVar = this;
                                        obj2 = obj;
                                        i6 = zzq;
                                        i23 = i19;
                                        i24 = i39;
                                        i5 = i26;
                                        i25 = i18;
                                        zzjnVar2 = zzjnVar;
                                    }
                                }
                            }
                            i24 = i39;
                            i27 = i4;
                            i25 = i18;
                            i21 = i7;
                            unsafe5 = unsafe;
                        } else if (i32 == 2) {
                            zzli zzliVar = (zzli) unsafe10.getObject(obj4, j);
                            if (!zzliVar.zzc()) {
                                int size = zzliVar.size();
                                zzliVar = zzliVar.zzd(size == 0 ? 10 : size + size);
                                unsafe10.putObject(obj4, j, zzliVar);
                            }
                            unsafe5 = unsafe10;
                            int zze = zzjo.zze(zzmlVar2.zzB(i39), i26, bArr, i30, i2, zzliVar, zzjnVar);
                            bArr6 = bArr;
                            i20 = i2;
                            i22 = zze;
                            i26 = i26;
                            i25 = i38;
                            i24 = i39;
                            i23 = i31;
                            i21 = -1;
                            obj4 = obj;
                            zzjnVar6 = zzjnVar;
                        } else {
                            i26 = i26;
                            i17 = i30;
                            i4 = i27;
                            unsafe = unsafe10;
                            i18 = i38;
                            i19 = i31;
                            i7 = -1;
                        }
                        zzmlVar = this;
                        obj2 = obj;
                        i6 = i17;
                        i23 = i19;
                        i24 = i39;
                        i5 = i26;
                        i25 = i18;
                        zzjnVar2 = zzjnVar;
                    }
                }
                if (i5 != i3 || i3 == 0) {
                    if (!zzmlVar.zzh || (zzknVar = zzjnVar2.zzd) == zzkn.zza) {
                        i8 = i5;
                        zzi = zzjo.zzi(i8, bArr, i6, i2, zzd(obj2), zzjnVar);
                        i20 = i2;
                    } else {
                        zzknVar.zzb(zzmlVar.zzg, i23);
                        i8 = i5;
                        zzi = zzjo.zzi(i8, bArr, i6, i2, zzd(obj2), zzjnVar2);
                        i20 = i2;
                    }
                    i22 = zzi;
                    bArr6 = bArr;
                    i26 = i8;
                    zzmlVar2 = zzmlVar;
                    obj4 = obj2;
                    i27 = i4;
                    i21 = i7;
                    unsafe5 = unsafe;
                    zzjnVar6 = zzjnVar;
                } else {
                    i20 = i2;
                    i22 = i6;
                    i26 = i5;
                }
            } else {
                i4 = i27;
                unsafe = unsafe5;
                zzmlVar = zzmlVar2;
                obj2 = obj4;
            }
        }
        int i40 = i4;
        if (i40 != 1048575) {
            unsafe.putInt(obj2, i40, i25);
        }
        for (int i41 = zzmlVar.zzk; i41 < zzmlVar.zzl; i41++) {
            int i42 = zzmlVar.zzj[i41];
            int i43 = zzmlVar.zzc[i42];
            Object zzf = zznu.zzf(obj2, zzmlVar.zzy(i42) & 1048575);
            if (zzf != null && zzmlVar.zzA(i42) != null) {
                ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzmlVar.zzC(i42));
                throw null;
            }
        }
        if (i3 == 0) {
            if (i22 != i20) {
                throw zzll.zze();
            }
        } else if (i22 > i20 || i26 != i3) {
            throw zzll.zze();
        }
        return i22;
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final Object zze() {
        return ((zzlb) this.zzg).zzbD();
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzf(Object obj) {
        if (zzS(obj)) {
            if (obj instanceof zzlb) {
                zzlb zzlbVar = (zzlb) obj;
                zzlbVar.zzbP(Integer.MAX_VALUE);
                zzlbVar.zzb = 0;
                zzlbVar.zzbN();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int zzy = zzy(i);
                int i2 = 1048575 & zzy;
                int zzx = zzx(zzy);
                long j = i2;
                if (zzx != 9) {
                    if (zzx == 60 || zzx == 68) {
                        if (zzT(obj, this.zzc[i], i)) {
                            zzB(i).zzf(zzb.getObject(obj, j));
                        }
                    } else {
                        switch (zzx) {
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
                                this.zzm.zza(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzmc) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                if (zzP(obj, i)) {
                    zzB(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzn.zzg(obj);
            if (this.zzh) {
                this.zzo.zzb(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzg(Object obj, Object obj2) {
        zzG(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzy = zzy(i);
            int i2 = this.zzc[i];
            long j = 1048575 & zzy;
            switch (zzx(zzy)) {
                case 0:
                    if (zzP(obj2, i)) {
                        zznu.zzo(obj, j, zznu.zza(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzP(obj2, i)) {
                        zznu.zzp(obj, j, zznu.zzb(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzP(obj2, i)) {
                        zznu.zzm(obj, j, zznu.zzw(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzP(obj2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzH(obj, obj2, i);
                    break;
                case 10:
                    if (zzP(obj2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzH(obj, obj2, i);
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
                    this.zzm.zzb(obj, obj2, j);
                    break;
                case 50:
                    int i3 = zzmv.$r8$clinit;
                    zznu.zzs(obj, j, zzmd.zzb(zznu.zzf(obj, j), zznu.zzf(obj2, j)));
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
                    if (zzT(obj2, i2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzK(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzI(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzT(obj2, i2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzK(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzI(obj, obj2, i);
                    break;
            }
        }
        zzmv.zzB(this.zzn, obj, obj2);
        if (this.zzh) {
            this.zzo.zza(obj2);
            throw null;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:79:0x0089. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzjn zzjnVar) {
        int zzt;
        Object obj2;
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Object obj3;
        Unsafe unsafe2;
        int i8;
        Unsafe unsafe3;
        int i9;
        Object obj4;
        int i10;
        Unsafe unsafe4;
        int i11;
        int i12;
        int i13;
        int i14;
        zzml zzmlVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i15 = i2;
        zzjn zzjnVar2 = zzjnVar;
        if (!zzmlVar.zzi) {
            zzc(obj5, bArr, i, i15, 0, zzjnVar);
            return;
        }
        zzG(obj5);
        Unsafe unsafe5 = zzb;
        int i16 = -1;
        int i17 = i;
        int i18 = -1;
        int i19 = 0;
        int i20 = 0;
        int i21 = 1048575;
        while (i17 < i15) {
            int i22 = i17 + 1;
            int i23 = bArr2[i17];
            if (i23 < 0) {
                i22 = zzjo.zzk(i23, bArr2, i22, zzjnVar2);
                i23 = zzjnVar2.zza;
            }
            int i24 = i23 >>> 3;
            if (i24 > i18) {
                zzt = zzmlVar.zzu(i24, i19 / 3);
            } else {
                zzt = zzmlVar.zzt(i24);
            }
            int i25 = zzt;
            if (i25 == i16) {
                obj2 = obj5;
                unsafe = unsafe5;
                i3 = i23;
                i4 = i22;
                i5 = i24;
                i6 = 0;
            } else {
                int i26 = i23 & 7;
                int[] iArr = zzmlVar.zzc;
                int i27 = iArr[i25 + 1];
                int zzx = zzx(i27);
                int i28 = i23;
                int i29 = i25;
                long j = i27 & 1048575;
                if (zzx <= 17) {
                    int i30 = iArr[i29 + 2];
                    int i31 = 1 << (i30 >>> 20);
                    int i32 = i30 & 1048575;
                    int i33 = i22;
                    if (i32 != i21) {
                        if (i21 != 1048575) {
                            unsafe5.putInt(obj5, i21, i20);
                        }
                        if (i32 != 1048575) {
                            i20 = unsafe5.getInt(obj5, i32);
                        }
                        i21 = i32;
                    }
                    switch (zzx) {
                        case 0:
                            i5 = i24;
                            i7 = i33;
                            obj3 = obj5;
                            unsafe2 = unsafe5;
                            i8 = i29;
                            if (i26 != 1) {
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                zznu.zzo(obj3, j, Double.longBitsToDouble(zzjo.zzp(bArr2, i7)));
                                i17 = i7 + 8;
                                i20 |= i31;
                                i15 = i2;
                                zzjnVar2 = zzjnVar;
                                unsafe5 = unsafe2;
                                i19 = i8;
                                obj5 = obj3;
                                i18 = i5;
                                i16 = -1;
                                break;
                            }
                        case 1:
                            i5 = i24;
                            i7 = i33;
                            obj3 = obj5;
                            unsafe2 = unsafe5;
                            i8 = i29;
                            if (i26 != 5) {
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                zznu.zzp(obj3, j, Float.intBitsToFloat(zzjo.zzb(bArr2, i7)));
                                i17 = i7 + 4;
                                i20 |= i31;
                                i15 = i2;
                                zzjnVar2 = zzjnVar;
                                unsafe5 = unsafe2;
                                i19 = i8;
                                obj5 = obj3;
                                i18 = i5;
                                i16 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            Unsafe unsafe6 = unsafe5;
                            i7 = i33;
                            i8 = i29;
                            if (i26 != 0) {
                                obj3 = obj5;
                                unsafe2 = unsafe6;
                                i5 = i24;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                int zzm = zzjo.zzm(bArr2, i7, zzjnVar2);
                                Object obj6 = obj5;
                                unsafe6.putLong(obj6, j, zzjnVar2.zzb);
                                i20 |= i31;
                                i15 = i2;
                                unsafe5 = unsafe6;
                                i19 = i8;
                                i18 = i24;
                                i17 = zzm;
                                obj5 = obj6;
                                i16 = -1;
                                break;
                            }
                        case 4:
                        case 11:
                            unsafe3 = unsafe5;
                            i7 = i33;
                            i8 = i29;
                            if (i26 != 0) {
                                Unsafe unsafe7 = unsafe3;
                                obj3 = obj5;
                                unsafe2 = unsafe7;
                                i5 = i24;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                int zzj = zzjo.zzj(bArr2, i7, zzjnVar2);
                                unsafe3.putInt(obj5, j, zzjnVar2.zza);
                                i20 |= i31;
                                i15 = i2;
                                i17 = zzj;
                                i19 = i8;
                                i18 = i24;
                                unsafe5 = unsafe3;
                                i16 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            i8 = i29;
                            Object obj7 = obj5;
                            unsafe3 = unsafe5;
                            if (i26 != 1) {
                                obj5 = obj7;
                                i7 = i33;
                                Unsafe unsafe72 = unsafe3;
                                obj3 = obj5;
                                unsafe2 = unsafe72;
                                i5 = i24;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                unsafe3.putLong(obj7, j, zzjo.zzp(bArr2, i33));
                                obj5 = obj7;
                                i17 = i33 + 8;
                                i20 |= i31;
                                i15 = i2;
                                i19 = i8;
                                i18 = i24;
                                unsafe5 = unsafe3;
                                i16 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            i9 = i33;
                            i8 = i29;
                            obj4 = obj5;
                            unsafe3 = unsafe5;
                            if (i26 != 5) {
                                i5 = i24;
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i7 = i9;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                unsafe3.putInt(obj4, j, zzjo.zzb(bArr2, i9));
                                i17 = i9 + 4;
                                i20 |= i31;
                                i15 = i2;
                                i19 = i8;
                                i18 = i24;
                                obj5 = obj4;
                                unsafe5 = unsafe3;
                                i16 = -1;
                                break;
                            }
                        case 7:
                            i9 = i33;
                            i8 = i29;
                            obj4 = obj5;
                            unsafe3 = unsafe5;
                            if (i26 != 0) {
                                i5 = i24;
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i7 = i9;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                i17 = zzjo.zzm(bArr2, i9, zzjnVar2);
                                zznu.zzm(obj4, j, zzjnVar2.zzb != 0);
                                i20 |= i31;
                                i15 = i2;
                                i19 = i8;
                                i18 = i24;
                                obj5 = obj4;
                                unsafe5 = unsafe3;
                                i16 = -1;
                                break;
                            }
                        case 8:
                            i9 = i33;
                            i8 = i29;
                            obj4 = obj5;
                            unsafe3 = unsafe5;
                            if (i26 != 2) {
                                i5 = i24;
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i7 = i9;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                if ((i27 & 536870912) == 0) {
                                    i17 = zzjo.zzg(bArr2, i9, zzjnVar2);
                                } else {
                                    i17 = zzjo.zzh(bArr2, i9, zzjnVar2);
                                }
                                unsafe3.putObject(obj4, j, zzjnVar2.zzc);
                                i20 |= i31;
                                i15 = i2;
                                i19 = i8;
                                i18 = i24;
                                obj5 = obj4;
                                unsafe5 = unsafe3;
                                i16 = -1;
                                break;
                            }
                        case 9:
                            obj4 = obj5;
                            unsafe3 = unsafe5;
                            i10 = i33;
                            i8 = i29;
                            if (i26 != 2) {
                                i5 = i24;
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i7 = i10;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                Object zzD = zzmlVar.zzD(obj4, i8);
                                int zzo = zzjo.zzo(zzD, zzmlVar.zzB(i8), bArr2, i10, i2, zzjnVar2);
                                zzmlVar.zzL(obj4, i8, zzD);
                                i20 |= i31;
                                i15 = i2;
                                i17 = zzo;
                                i19 = i8;
                                i18 = i24;
                                obj5 = obj4;
                                unsafe5 = unsafe3;
                                i16 = -1;
                                break;
                            }
                        case 10:
                            i10 = i33;
                            obj4 = obj5;
                            unsafe4 = unsafe5;
                            if (i26 != 2) {
                                i5 = i24;
                                unsafe2 = unsafe4;
                                i8 = i29;
                                obj3 = obj4;
                                i7 = i10;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                i17 = zzjo.zza(bArr2, i10, zzjnVar2);
                                unsafe4.putObject(obj4, j, zzjnVar2.zzc);
                                i20 |= i31;
                                i15 = i2;
                                i18 = i24;
                                obj5 = obj4;
                                unsafe5 = unsafe4;
                                i19 = i29;
                                i16 = -1;
                                break;
                            }
                        case 12:
                            i10 = i33;
                            obj4 = obj5;
                            unsafe4 = unsafe5;
                            if (i26 != 0) {
                                i5 = i24;
                                unsafe2 = unsafe4;
                                i8 = i29;
                                obj3 = obj4;
                                i7 = i10;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                i17 = zzjo.zzj(bArr2, i10, zzjnVar2);
                                unsafe4.putInt(obj4, j, zzjnVar2.zza);
                                i20 |= i31;
                                i15 = i2;
                                i18 = i24;
                                obj5 = obj4;
                                unsafe5 = unsafe4;
                                i19 = i29;
                                i16 = -1;
                                break;
                            }
                        case 15:
                            i10 = i33;
                            obj4 = obj5;
                            unsafe4 = unsafe5;
                            if (i26 != 0) {
                                i5 = i24;
                                unsafe2 = unsafe4;
                                i8 = i29;
                                obj3 = obj4;
                                i7 = i10;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                i17 = zzjo.zzj(bArr2, i10, zzjnVar2);
                                unsafe4.putInt(obj4, j, zzke.zzb(zzjnVar2.zza));
                                i20 |= i31;
                                i15 = i2;
                                i18 = i24;
                                obj5 = obj4;
                                unsafe5 = unsafe4;
                                i19 = i29;
                                i16 = -1;
                                break;
                            }
                        case 16:
                            if (i26 != 0) {
                                obj3 = obj5;
                                unsafe2 = unsafe5;
                                i7 = i33;
                                i8 = i29;
                                i5 = i24;
                                i3 = i28;
                                unsafe = unsafe2;
                                i6 = i8;
                                i4 = i7;
                                obj2 = obj3;
                                break;
                            } else {
                                int zzm2 = zzjo.zzm(bArr2, i33, zzjnVar2);
                                Unsafe unsafe8 = unsafe5;
                                Object obj8 = obj5;
                                unsafe8.putLong(obj8, j, zzke.zzc(zzjnVar2.zzb));
                                unsafe4 = unsafe8;
                                obj4 = obj8;
                                i20 |= i31;
                                i15 = i2;
                                i17 = zzm2;
                                i18 = i24;
                                obj5 = obj4;
                                unsafe5 = unsafe4;
                                i19 = i29;
                                i16 = -1;
                                break;
                            }
                        default:
                            obj3 = obj5;
                            unsafe2 = unsafe5;
                            i7 = i33;
                            i8 = i29;
                            i5 = i24;
                            i3 = i28;
                            unsafe = unsafe2;
                            i6 = i8;
                            i4 = i7;
                            obj2 = obj3;
                            break;
                    }
                } else {
                    i5 = i24;
                    Object obj9 = obj5;
                    Unsafe unsafe9 = unsafe5;
                    int i34 = i22;
                    if (zzx != 27) {
                        i6 = i29;
                        i14 = i34;
                        if (zzx <= 49) {
                            long j2 = i27;
                            i13 = i20;
                            unsafe = unsafe9;
                            i12 = i21;
                            int zzs = zzmlVar.zzs(obj9, bArr, i14, i2, i28, i5, i26, i6, j2, zzx, j, zzjnVar);
                            i11 = i28;
                            if (zzs != i14) {
                                zzmlVar = this;
                                obj5 = obj;
                                i15 = i2;
                                zzjnVar2 = zzjnVar;
                                i17 = zzs;
                                i21 = i12;
                                i18 = i5;
                                i19 = i6;
                                i20 = i13;
                                unsafe5 = unsafe;
                                i16 = -1;
                                bArr2 = bArr;
                            } else {
                                obj2 = obj;
                                i4 = zzs;
                                i3 = i11;
                                i21 = i12;
                                i20 = i13;
                            }
                        } else {
                            i12 = i21;
                            i13 = i20;
                            unsafe = unsafe9;
                            i11 = i28;
                            if (zzx != 50) {
                                i3 = i11;
                                int zzr = zzr(obj, bArr, i14, i2, i3, i5, i26, i27, zzx, j, i6, zzjnVar);
                                obj2 = obj;
                                if (zzr != i14) {
                                    zzmlVar = this;
                                    i15 = i2;
                                    zzjnVar2 = zzjnVar;
                                    i17 = zzr;
                                    obj5 = obj2;
                                    i21 = i12;
                                    i18 = i5;
                                    i19 = i6;
                                    i20 = i13;
                                    unsafe5 = unsafe;
                                    i16 = -1;
                                    bArr2 = bArr;
                                } else {
                                    i4 = zzr;
                                    i21 = i12;
                                    i20 = i13;
                                }
                            } else if (i26 == 2) {
                                int zzq = zzq(obj, bArr, i14, i2, i6, j, zzjnVar);
                                if (zzq != i14) {
                                    zzmlVar = this;
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i15 = i2;
                                    zzjnVar2 = zzjnVar;
                                    i17 = zzq;
                                    i21 = i12;
                                    i18 = i5;
                                    i19 = i6;
                                    i20 = i13;
                                    unsafe5 = unsafe;
                                    i16 = -1;
                                } else {
                                    obj2 = obj;
                                    i4 = zzq;
                                    i3 = i11;
                                    i21 = i12;
                                    i20 = i13;
                                }
                            }
                        }
                    } else if (i26 == 2) {
                        zzli zzliVar = (zzli) unsafe9.getObject(obj9, j);
                        if (!zzliVar.zzc()) {
                            int size = zzliVar.size();
                            zzliVar = zzliVar.zzd(size == 0 ? 10 : size + size);
                            unsafe9.putObject(obj9, j, zzliVar);
                        }
                        zzmt zzB = zzmlVar.zzB(i29);
                        i29 = i29;
                        byte[] bArr3 = bArr2;
                        bArr2 = bArr;
                        i15 = i2;
                        zzjnVar2 = zzjnVar;
                        i17 = zzjo.zze(zzB, i28, bArr3, i34, i2, zzliVar, zzjnVar);
                        unsafe5 = unsafe9;
                        obj5 = obj9;
                        i18 = i5;
                        i19 = i29;
                        i16 = -1;
                    } else {
                        i11 = i28;
                        unsafe = unsafe9;
                        i6 = i29;
                        i12 = i21;
                        i13 = i20;
                        i14 = i34;
                    }
                    obj2 = obj;
                    i4 = i14;
                    i3 = i11;
                    i21 = i12;
                    i20 = i13;
                }
            }
            int zzi = zzjo.zzi(i3, bArr, i4, i2, zzd(obj2), zzjnVar);
            bArr2 = bArr;
            zzjnVar2 = zzjnVar;
            i15 = i2;
            obj5 = obj2;
            i18 = i5;
            i19 = i6;
            unsafe5 = unsafe;
            i16 = -1;
            i17 = zzi;
            zzmlVar = this;
        }
        Object obj10 = obj5;
        Unsafe unsafe10 = unsafe5;
        int i35 = i15;
        int i36 = i21;
        int i37 = i20;
        if (i36 != 1048575) {
            unsafe10.putInt(obj10, i36, i37);
        }
        if (i17 != i35) {
            throw zzll.zze();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c0 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzmt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzj(Object obj, Object obj2) {
        int i;
        boolean zzV;
        int length = this.zzc.length;
        for (0; i < length; i + 3) {
            int zzy = zzy(i);
            long j = zzy & 1048575;
            switch (zzx(zzy)) {
                case 0:
                    i = (zzO(obj, obj2, i) && Double.doubleToLongBits(zznu.zza(obj, j)) == Double.doubleToLongBits(zznu.zza(obj2, j))) ? i + 3 : 0;
                    return false;
                case 1:
                    if (zzO(obj, obj2, i) && Float.floatToIntBits(zznu.zzb(obj, j)) == Float.floatToIntBits(zznu.zzb(obj2, j))) {
                    }
                    return false;
                case 2:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                    }
                    return false;
                case 3:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                    }
                    return false;
                case 4:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                    }
                    return false;
                case 5:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                    }
                    return false;
                case 6:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                    }
                    return false;
                case 7:
                    if (zzO(obj, obj2, i) && zznu.zzw(obj, j) == zznu.zzw(obj2, j)) {
                    }
                    return false;
                case 8:
                    if (zzO(obj, obj2, i) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                    }
                    return false;
                case 9:
                    if (zzO(obj, obj2, i) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                    }
                    return false;
                case 10:
                    if (zzO(obj, obj2, i) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                    }
                    return false;
                case 11:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                    }
                    return false;
                case 12:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                    }
                    return false;
                case 13:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                    }
                    return false;
                case 14:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                    }
                    return false;
                case 15:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                    }
                    return false;
                case 16:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                    }
                    return false;
                case 17:
                    if (zzO(obj, obj2, i) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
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
                    zzV = zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j));
                    if (zzV) {
                        return false;
                    }
                case 50:
                    zzV = zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j));
                    if (zzV) {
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
                    long zzv = zzv(i) & 1048575;
                    if (zznu.zzc(obj, zzv) == zznu.zzc(obj2, zzv) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                    }
                    return false;
                default:
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        this.zzo.zza(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzk) {
            int i7 = this.zzj[i5];
            int i8 = this.zzc[i7];
            int zzy = zzy(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = zzb.getInt(obj, i10);
                }
                i = i4;
                i6 = i10;
            } else {
                i = i4;
            }
            if ((268435456 & zzy) != 0) {
                i2 = i7;
                i3 = i6;
                if (!zzQ(obj, i2, i3, i, i11)) {
                    return false;
                }
            } else {
                i2 = i7;
                i3 = i6;
            }
            int zzx = zzx(zzy);
            if (zzx != 9 && zzx != 17) {
                if (zzx != 27) {
                    if (zzx == 60 || zzx == 68) {
                        if (zzT(obj, i8, i2) && !zzR(obj, zzy, zzB(i2))) {
                            return false;
                        }
                    } else if (zzx != 49) {
                        if (zzx == 50 && !((zzmc) zznu.zzf(obj, zzy & 1048575)).isEmpty()) {
                            ExtensionRegistryLite$$ExternalSyntheticThrowCCEIfNotNull0.m(zzC(i2));
                            throw null;
                        }
                    }
                }
                List list = (List) zznu.zzf(obj, zzy & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzmt zzB = zzB(i2);
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (!zzB.zzk(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (zzQ(obj, i2, i3, i, i11) && !zzR(obj, zzy, zzB(i2))) {
                return false;
            }
            i5++;
            i6 = i3;
            i4 = i;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzi(Object obj, zzoc zzocVar) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 1048575;
        if (this.zzi) {
            if (!this.zzh) {
                int length = this.zzc.length;
                for (int i5 = 0; i5 < length; i5 += 3) {
                    int zzy = zzy(i5);
                    int i6 = this.zzc[i5];
                    switch (zzx(zzy)) {
                        case 0:
                            if (zzP(obj, i5)) {
                                zzocVar.zzf(i6, zznu.zza(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if (zzP(obj, i5)) {
                                zzocVar.zzo(i6, zznu.zzb(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if (zzP(obj, i5)) {
                                zzocVar.zzt(i6, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if (zzP(obj, i5)) {
                                zzocVar.zzJ(i6, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if (zzP(obj, i5)) {
                                zzocVar.zzr(i6, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if (zzP(obj, i5)) {
                                zzocVar.zzm(i6, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if (zzP(obj, i5)) {
                                zzocVar.zzk(i6, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if (zzP(obj, i5)) {
                                zzocVar.zzb(i6, zznu.zzw(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if (zzP(obj, i5)) {
                                zzV(i6, zznu.zzf(obj, zzy & 1048575), zzocVar);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            if (zzP(obj, i5)) {
                                zzocVar.zzv(i6, zznu.zzf(obj, zzy & 1048575), zzB(i5));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            if (zzP(obj, i5)) {
                                zzocVar.zzd(i6, (zzka) zznu.zzf(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            if (zzP(obj, i5)) {
                                zzocVar.zzH(i6, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if (zzP(obj, i5)) {
                                zzocVar.zzi(i6, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if (zzP(obj, i5)) {
                                zzocVar.zzw(i6, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if (zzP(obj, i5)) {
                                zzocVar.zzy(i6, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if (zzP(obj, i5)) {
                                zzocVar.zzA(i6, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if (zzP(obj, i5)) {
                                zzocVar.zzC(i6, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if (zzP(obj, i5)) {
                                zzocVar.zzq(i6, zznu.zzf(obj, zzy & 1048575), zzB(i5));
                                break;
                            } else {
                                break;
                            }
                        case 18:
                            zzmv.zzF(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 19:
                            zzmv.zzJ(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 20:
                            zzmv.zzM(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 21:
                            zzmv.zzU(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 22:
                            zzmv.zzL(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 23:
                            zzmv.zzI(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 24:
                            zzmv.zzH(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 25:
                            zzmv.zzD(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 26:
                            zzmv.zzS(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar);
                            break;
                        case 27:
                            zzmv.zzN(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, zzB(i5));
                            break;
                        case 28:
                            zzmv.zzE(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar);
                            break;
                        case 29:
                            zzmv.zzT(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 30:
                            zzmv.zzG(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 31:
                            zzmv.zzO(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 32:
                            zzmv.zzP(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 33:
                            zzmv.zzQ(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 34:
                            zzmv.zzR(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 35:
                            zzmv.zzF(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 36:
                            zzmv.zzJ(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 37:
                            zzmv.zzM(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 38:
                            zzmv.zzU(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 39:
                            zzmv.zzL(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 40:
                            zzmv.zzI(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 41:
                            zzmv.zzH(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 42:
                            zzmv.zzD(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 43:
                            zzmv.zzT(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 44:
                            zzmv.zzG(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 45:
                            zzmv.zzO(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 46:
                            zzmv.zzP(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 47:
                            zzmv.zzQ(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 48:
                            zzmv.zzR(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 49:
                            zzmv.zzK(i6, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, zzB(i5));
                            break;
                        case 50:
                            zzN(zzocVar, i6, zznu.zzf(obj, zzy & 1048575), i5);
                            break;
                        case 51:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzf(i6, zzm(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 52:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzo(i6, zzn(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzt(i6, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzJ(i6, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 55:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzr(i6, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 56:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzm(i6, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 57:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzk(i6, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 58:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzb(i6, zzU(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 59:
                            if (zzT(obj, i6, i5)) {
                                zzV(i6, zznu.zzf(obj, zzy & 1048575), zzocVar);
                                break;
                            } else {
                                break;
                            }
                        case 60:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzv(i6, zznu.zzf(obj, zzy & 1048575), zzB(i5));
                                break;
                            } else {
                                break;
                            }
                        case 61:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzd(i6, (zzka) zznu.zzf(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 62:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzH(i6, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 63:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzi(i6, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 64:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzw(i6, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 65:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzy(i6, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 66:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzA(i6, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 67:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzC(i6, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 68:
                            if (zzT(obj, i6, i5)) {
                                zzocVar.zzq(i6, zznu.zzf(obj, zzy & 1048575), zzB(i5));
                                break;
                            } else {
                                break;
                            }
                    }
                }
                zznk zznkVar = this.zzn;
                zznkVar.zzi(zznkVar.zzd(obj), zzocVar);
                return;
            }
            this.zzo.zza(obj);
            throw null;
        }
        if (!this.zzh) {
            int length2 = this.zzc.length;
            Unsafe unsafe = zzb;
            int i7 = 0;
            int i8 = 0;
            int i9 = 1048575;
            while (i7 < length2) {
                int zzy2 = zzy(i7);
                int[] iArr = this.zzc;
                int i10 = iArr[i7];
                int zzx = zzx(zzy2);
                if (zzx <= 17) {
                    int i11 = iArr[i7 + 2];
                    int i12 = i11 & i4;
                    if (i12 != i9) {
                        i8 = unsafe.getInt(obj, i12);
                        i9 = i12;
                    }
                    i = 1 << (i11 >>> 20);
                } else {
                    i = i3;
                }
                long j = zzy2 & i4;
                switch (zzx) {
                    case 0:
                        i2 = 0;
                        if ((i8 & i) == 0) {
                            break;
                        } else {
                            zzocVar.zzf(i10, zznu.zza(obj, j));
                            continue;
                        }
                    case 1:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzo(i10, zznu.zzb(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 2:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzt(i10, unsafe.getLong(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 3:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzJ(i10, unsafe.getLong(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 4:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzr(i10, unsafe.getInt(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 5:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzm(i10, unsafe.getLong(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 6:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzk(i10, unsafe.getInt(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 7:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzb(i10, zznu.zzw(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 8:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzV(i10, unsafe.getObject(obj, j), zzocVar);
                            break;
                        } else {
                            continue;
                        }
                    case 9:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzv(i10, unsafe.getObject(obj, j), zzB(i7));
                            break;
                        } else {
                            continue;
                        }
                    case 10:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzd(i10, (zzka) unsafe.getObject(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 11:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzH(i10, unsafe.getInt(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 12:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzi(i10, unsafe.getInt(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 13:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzw(i10, unsafe.getInt(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 14:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzy(i10, unsafe.getLong(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 15:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzA(i10, unsafe.getInt(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 16:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzC(i10, unsafe.getLong(obj, j));
                            break;
                        } else {
                            continue;
                        }
                    case 17:
                        i2 = 0;
                        if ((i8 & i) != 0) {
                            zzocVar.zzq(i10, unsafe.getObject(obj, j), zzB(i7));
                            break;
                        } else {
                            continue;
                        }
                    case 18:
                        i2 = 0;
                        zzmv.zzF(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 19:
                        i2 = 0;
                        zzmv.zzJ(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 20:
                        i2 = 0;
                        zzmv.zzM(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 21:
                        i2 = 0;
                        zzmv.zzU(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 22:
                        i2 = 0;
                        zzmv.zzL(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 23:
                        i2 = 0;
                        zzmv.zzI(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 24:
                        i2 = 0;
                        zzmv.zzH(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 25:
                        i2 = 0;
                        zzmv.zzD(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 26:
                        zzmv.zzS(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar);
                        break;
                    case 27:
                        zzmv.zzN(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, zzB(i7));
                        break;
                    case 28:
                        zzmv.zzE(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar);
                        break;
                    case 29:
                        zzmv.zzT(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        break;
                    case 30:
                        i2 = 0;
                        zzmv.zzG(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 31:
                        i2 = 0;
                        zzmv.zzO(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 32:
                        i2 = 0;
                        zzmv.zzP(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 33:
                        i2 = 0;
                        zzmv.zzQ(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 34:
                        i2 = 0;
                        zzmv.zzR(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                    case 35:
                        zzmv.zzF(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 36:
                        zzmv.zzJ(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 37:
                        zzmv.zzM(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 38:
                        zzmv.zzU(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 39:
                        zzmv.zzL(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 40:
                        zzmv.zzI(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 41:
                        zzmv.zzH(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 42:
                        zzmv.zzD(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 43:
                        zzmv.zzT(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 44:
                        zzmv.zzG(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 45:
                        zzmv.zzO(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 46:
                        zzmv.zzP(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 47:
                        zzmv.zzQ(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 48:
                        zzmv.zzR(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 49:
                        zzmv.zzK(this.zzc[i7], (List) unsafe.getObject(obj, j), zzocVar, zzB(i7));
                        break;
                    case 50:
                        zzN(zzocVar, i10, unsafe.getObject(obj, j), i7);
                        break;
                    case 51:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzf(i10, zzm(obj, j));
                            break;
                        }
                        break;
                    case 52:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzo(i10, zzn(obj, j));
                            break;
                        }
                        break;
                    case 53:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzt(i10, zzz(obj, j));
                            break;
                        }
                        break;
                    case 54:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzJ(i10, zzz(obj, j));
                            break;
                        }
                        break;
                    case 55:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzr(i10, zzp(obj, j));
                            break;
                        }
                        break;
                    case 56:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzm(i10, zzz(obj, j));
                            break;
                        }
                        break;
                    case 57:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzk(i10, zzp(obj, j));
                            break;
                        }
                        break;
                    case 58:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzb(i10, zzU(obj, j));
                            break;
                        }
                        break;
                    case 59:
                        if (zzT(obj, i10, i7)) {
                            zzV(i10, unsafe.getObject(obj, j), zzocVar);
                            break;
                        }
                        break;
                    case 60:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzv(i10, unsafe.getObject(obj, j), zzB(i7));
                            break;
                        }
                        break;
                    case 61:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzd(i10, (zzka) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 62:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzH(i10, zzp(obj, j));
                            break;
                        }
                        break;
                    case 63:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzi(i10, zzp(obj, j));
                            break;
                        }
                        break;
                    case 64:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzw(i10, zzp(obj, j));
                            break;
                        }
                        break;
                    case 65:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzy(i10, zzz(obj, j));
                            break;
                        }
                        break;
                    case 66:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzA(i10, zzp(obj, j));
                            break;
                        }
                        break;
                    case 67:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzC(i10, zzz(obj, j));
                            break;
                        }
                        break;
                    case 68:
                        if (zzT(obj, i10, i7)) {
                            zzocVar.zzq(i10, unsafe.getObject(obj, j), zzB(i7));
                            break;
                        }
                        break;
                }
                i2 = 0;
                i7 += 3;
                i3 = i2;
                i4 = 1048575;
            }
            zznk zznkVar2 = this.zzn;
            zznkVar2.zzi(zznkVar2.zzd(obj), zzocVar);
            return;
        }
        this.zzo.zza(obj);
        throw null;
    }
}
