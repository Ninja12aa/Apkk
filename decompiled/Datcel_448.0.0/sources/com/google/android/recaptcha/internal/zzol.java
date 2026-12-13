package com.google.android.recaptcha.internal;

import U4.e;
import com.google.android.gms.common.api.f;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import sun.misc.Unsafe;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
final class zzol<T> implements zzow<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzps.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzoi zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzpl zzm;
    private final zzmp zzn;

    private zzol(int[] iArr, Object[] objArr, int i9, int i10, zzoi zzoiVar, boolean z8, int[] iArr2, int i11, int i12, zzoo zzooVar, zznv zznvVar, zzpl zzplVar, zzmp zzmpVar, zzod zzodVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i9;
        this.zzf = i10;
        this.zzi = zzoiVar instanceof zznd;
        boolean z9 = false;
        if (zzmpVar != null && (zzoiVar instanceof zzna)) {
            z9 = true;
        }
        this.zzh = z9;
        this.zzj = iArr2;
        this.zzk = i11;
        this.zzl = i12;
        this.zzm = zzplVar;
        this.zzn = zzmpVar;
        this.zzg = zzoiVar;
    }

    private final Object zzA(Object obj, int i9) {
        zzow zzx = zzx(i9);
        int zzu = zzu(i9) & 1048575;
        if (!zzN(obj, i9)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, zzu);
        if (zzQ(object)) {
            return object;
        }
        Object zze = zzx.zze();
        if (object != null) {
            zzx.zzg(zze, object);
        }
        return zze;
    }

    private final Object zzB(Object obj, int i9, int i10) {
        zzow zzx = zzx(i10);
        if (!zzR(obj, i9, i10)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i10) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object zze = zzx.zze();
        if (object != null) {
            zzx.zzg(zze, object);
        }
        return zze;
    }

    private static Field zzC(Class cls, String str) {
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
            StringBuilder f9 = AbstractC1330t.f("Field ", str, " for ", name, " not found. Known fields are ");
            f9.append(arrays);
            throw new RuntimeException(f9.toString());
        }
    }

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i9) {
        if (zzN(obj2, i9)) {
            int zzu = zzu(i9) & 1048575;
            Unsafe unsafe = zzb;
            long j9 = zzu;
            Object object = unsafe.getObject(obj2, j9);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i9] + " is present but null: " + obj2.toString());
            }
            zzow zzx = zzx(i9);
            if (!zzN(obj, i9)) {
                if (zzQ(object)) {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, j9, zze);
                } else {
                    unsafe.putObject(obj, j9, object);
                }
                zzH(obj, i9);
                return;
            }
            Object object2 = unsafe.getObject(obj, j9);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, j9, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i9) {
        int i10 = this.zzc[i9];
        if (zzR(obj2, i10, i9)) {
            int zzu = zzu(i9) & 1048575;
            Unsafe unsafe = zzb;
            long j9 = zzu;
            Object object = unsafe.getObject(obj2, j9);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i9] + " is present but null: " + obj2.toString());
            }
            zzow zzx = zzx(i9);
            if (!zzR(obj, i10, i9)) {
                if (zzQ(object)) {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, j9, zze);
                } else {
                    unsafe.putObject(obj, j9, object);
                }
                zzI(obj, i10, i9);
                return;
            }
            Object object2 = unsafe.getObject(obj, j9);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, j9, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i9, zzov zzovVar) {
        long j9 = i9 & 1048575;
        if (zzM(i9)) {
            zzps.zzs(obj, j9, zzovVar.zzs());
        } else if (this.zzi) {
            zzps.zzs(obj, j9, zzovVar.zzr());
        } else {
            zzps.zzs(obj, j9, zzovVar.zzp());
        }
    }

    private final void zzH(Object obj, int i9) {
        int zzr = zzr(i9);
        long j9 = 1048575 & zzr;
        if (j9 == 1048575) {
            return;
        }
        zzps.zzq(obj, j9, (1 << (zzr >>> 20)) | zzps.zzc(obj, j9));
    }

    private final void zzI(Object obj, int i9, int i10) {
        zzps.zzq(obj, zzr(i10) & 1048575, i9);
    }

    private final void zzJ(Object obj, int i9, Object obj2) {
        zzb.putObject(obj, zzu(i9) & 1048575, obj2);
        zzH(obj, i9);
    }

    private final void zzK(Object obj, int i9, int i10, Object obj2) {
        zzb.putObject(obj, zzu(i10) & 1048575, obj2);
        zzI(obj, i9, i10);
    }

    private final boolean zzL(Object obj, Object obj2, int i9) {
        return zzN(obj, i9) == zzN(obj2, i9);
    }

    private static boolean zzM(int i9) {
        return (i9 & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i9) {
        int zzr = zzr(i9);
        long j9 = zzr & 1048575;
        if (j9 != 1048575) {
            return (zzps.zzc(obj, j9) & (1 << (zzr >>> 20))) != 0;
        }
        int zzu = zzu(i9);
        long j10 = zzu & 1048575;
        switch (zzt(zzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzps.zza(obj, j10)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzps.zzb(obj, j10)) != 0;
            case 2:
                return zzps.zzd(obj, j10) != 0;
            case 3:
                return zzps.zzd(obj, j10) != 0;
            case 4:
                return zzps.zzc(obj, j10) != 0;
            case 5:
                return zzps.zzd(obj, j10) != 0;
            case 6:
                return zzps.zzc(obj, j10) != 0;
            case 7:
                return zzps.zzw(obj, j10);
            case 8:
                Object zzf = zzps.zzf(obj, j10);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzle) {
                    return !zzle.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return zzps.zzf(obj, j10) != null;
            case 10:
                return !zzle.zzb.equals(zzps.zzf(obj, j10));
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return zzps.zzc(obj, j10) != 0;
            case 12:
                return zzps.zzc(obj, j10) != 0;
            case 13:
                return zzps.zzc(obj, j10) != 0;
            case 14:
                return zzps.zzd(obj, j10) != 0;
            case 15:
                return zzps.zzc(obj, j10) != 0;
            case 16:
                return zzps.zzd(obj, j10) != 0;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return zzps.zzf(obj, j10) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i9, int i10, int i11, int i12) {
        return i10 == 1048575 ? zzN(obj, i9) : (i11 & i12) != 0;
    }

    private static boolean zzP(Object obj, int i9, zzow zzowVar) {
        return zzowVar.zzl(zzps.zzf(obj, i9 & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zznd) {
            return ((zznd) obj).zzL();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i9, int i10) {
        return zzps.zzc(obj, (long) (zzr(i10) & 1048575)) == i9;
    }

    private static boolean zzS(Object obj, long j9) {
        return ((Boolean) zzps.zzf(obj, j9)).booleanValue();
    }

    private static final void zzT(int i9, Object obj, zzpy zzpyVar) {
        if (obj instanceof String) {
            zzpyVar.zzG(i9, (String) obj);
        } else {
            zzpyVar.zzd(i9, (zzle) obj);
        }
    }

    public static zzpm zzd(Object obj) {
        zznd zzndVar = (zznd) obj;
        zzpm zzpmVar = zzndVar.zzc;
        if (zzpmVar != zzpm.zzc()) {
            return zzpmVar;
        }
        zzpm zzf = zzpm.zzf();
        zzndVar.zzc = zzf;
        return zzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0274  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzol zzm(Class cls, zzof zzofVar, zzoo zzooVar, zznv zznvVar, zzpl zzplVar, zzmp zzmpVar, zzod zzodVar) {
        int i9;
        int charAt;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        char charAt2;
        int i17;
        char charAt3;
        int i18;
        char charAt4;
        int i19;
        char charAt5;
        int i20;
        char charAt6;
        int i21;
        char charAt7;
        int i22;
        char charAt8;
        int i23;
        char charAt9;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        String str;
        int objectFieldOffset;
        char c3;
        int i29;
        int i30;
        int i31;
        int i32;
        Field zzC;
        char charAt10;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        Object obj;
        Field zzC2;
        Object obj2;
        Field zzC3;
        int i38;
        char charAt11;
        int i39;
        char charAt12;
        int i40;
        char charAt13;
        int i41;
        char charAt14;
        if (!(zzofVar instanceof zzou)) {
            throw null;
        }
        zzou zzouVar = (zzou) zzofVar;
        String zzd = zzouVar.zzd();
        int length = zzd.length();
        char c9 = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i42 = 1;
            while (true) {
                i9 = i42 + 1;
                if (zzd.charAt(i42) < 55296) {
                    break;
                }
                i42 = i9;
            }
        } else {
            i9 = 1;
        }
        int i43 = i9 + 1;
        int charAt15 = zzd.charAt(i9);
        if (charAt15 >= 55296) {
            int i44 = charAt15 & 8191;
            int i45 = 13;
            while (true) {
                i41 = i43 + 1;
                charAt14 = zzd.charAt(i43);
                if (charAt14 < 55296) {
                    break;
                }
                i44 |= (charAt14 & 8191) << i45;
                i45 += 13;
                i43 = i41;
            }
            charAt15 = i44 | (charAt14 << i45);
            i43 = i41;
        }
        if (charAt15 == 0) {
            i11 = 0;
            i14 = 0;
            charAt = 0;
            i10 = 0;
            i12 = 0;
            i13 = 0;
            iArr = zza;
            i15 = 0;
        } else {
            int i46 = i43 + 1;
            int charAt16 = zzd.charAt(i43);
            if (charAt16 >= 55296) {
                int i47 = charAt16 & 8191;
                int i48 = 13;
                while (true) {
                    i23 = i46 + 1;
                    charAt9 = zzd.charAt(i46);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i47 |= (charAt9 & 8191) << i48;
                    i48 += 13;
                    i46 = i23;
                }
                charAt16 = i47 | (charAt9 << i48);
                i46 = i23;
            }
            int i49 = i46 + 1;
            int charAt17 = zzd.charAt(i46);
            if (charAt17 >= 55296) {
                int i50 = charAt17 & 8191;
                int i51 = 13;
                while (true) {
                    i22 = i49 + 1;
                    charAt8 = zzd.charAt(i49);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i50 |= (charAt8 & 8191) << i51;
                    i51 += 13;
                    i49 = i22;
                }
                charAt17 = i50 | (charAt8 << i51);
                i49 = i22;
            }
            int i52 = i49 + 1;
            int charAt18 = zzd.charAt(i49);
            if (charAt18 >= 55296) {
                int i53 = charAt18 & 8191;
                int i54 = 13;
                while (true) {
                    i21 = i52 + 1;
                    charAt7 = zzd.charAt(i52);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i53 |= (charAt7 & 8191) << i54;
                    i54 += 13;
                    i52 = i21;
                }
                charAt18 = i53 | (charAt7 << i54);
                i52 = i21;
            }
            int i55 = i52 + 1;
            int charAt19 = zzd.charAt(i52);
            if (charAt19 >= 55296) {
                int i56 = charAt19 & 8191;
                int i57 = 13;
                while (true) {
                    i20 = i55 + 1;
                    charAt6 = zzd.charAt(i55);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i56 |= (charAt6 & 8191) << i57;
                    i57 += 13;
                    i55 = i20;
                }
                charAt19 = i56 | (charAt6 << i57);
                i55 = i20;
            }
            int i58 = i55 + 1;
            charAt = zzd.charAt(i55);
            if (charAt >= 55296) {
                int i59 = charAt & 8191;
                int i60 = 13;
                while (true) {
                    i19 = i58 + 1;
                    charAt5 = zzd.charAt(i58);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i59 |= (charAt5 & 8191) << i60;
                    i60 += 13;
                    i58 = i19;
                }
                charAt = i59 | (charAt5 << i60);
                i58 = i19;
            }
            int i61 = i58 + 1;
            int charAt20 = zzd.charAt(i58);
            if (charAt20 >= 55296) {
                int i62 = charAt20 & 8191;
                int i63 = 13;
                while (true) {
                    i18 = i61 + 1;
                    charAt4 = zzd.charAt(i61);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i62 |= (charAt4 & 8191) << i63;
                    i63 += 13;
                    i61 = i18;
                }
                charAt20 = i62 | (charAt4 << i63);
                i61 = i18;
            }
            int i64 = i61 + 1;
            int charAt21 = zzd.charAt(i61);
            if (charAt21 >= 55296) {
                int i65 = charAt21 & 8191;
                int i66 = 13;
                while (true) {
                    i17 = i64 + 1;
                    charAt3 = zzd.charAt(i64);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i65 |= (charAt3 & 8191) << i66;
                    i66 += 13;
                    i64 = i17;
                }
                charAt21 = i65 | (charAt3 << i66);
                i64 = i17;
            }
            int i67 = i64 + 1;
            int charAt22 = zzd.charAt(i64);
            if (charAt22 >= 55296) {
                int i68 = charAt22 & 8191;
                int i69 = 13;
                while (true) {
                    i16 = i67 + 1;
                    charAt2 = zzd.charAt(i67);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i68 |= (charAt2 & 8191) << i69;
                    i69 += 13;
                    i67 = i16;
                }
                charAt22 = i68 | (charAt2 << i69);
                i67 = i16;
            }
            int i70 = charAt16 + charAt16 + charAt17;
            int[] iArr2 = new int[charAt22 + charAt20 + charAt21];
            int i71 = charAt20;
            i10 = charAt18;
            i11 = i71;
            i12 = charAt19;
            i13 = charAt22;
            i14 = i70;
            iArr = iArr2;
            i15 = charAt16;
            i43 = i67;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzouVar.zze();
        Class<?> cls2 = zzouVar.zza().getClass();
        int i72 = i13 + i11;
        int i73 = charAt + charAt;
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr = new Object[i73];
        int i74 = i13;
        int i75 = i72;
        int i76 = 0;
        int i77 = 0;
        while (i43 < length) {
            int i78 = i43 + 1;
            int charAt23 = zzd.charAt(i43);
            if (charAt23 >= c9) {
                int i79 = charAt23 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i40 = i80 + 1;
                    charAt13 = zzd.charAt(i80);
                    if (charAt13 < c9) {
                        break;
                    }
                    i79 |= (charAt13 & 8191) << i81;
                    i81 += 13;
                    i80 = i40;
                }
                charAt23 = i79 | (charAt13 << i81);
                i24 = i40;
            } else {
                i24 = i78;
            }
            int i82 = i24 + 1;
            int charAt24 = zzd.charAt(i24);
            if (charAt24 >= c9) {
                int i83 = charAt24 & 8191;
                int i84 = i82;
                int i85 = 13;
                while (true) {
                    i39 = i84 + 1;
                    charAt12 = zzd.charAt(i84);
                    if (charAt12 < c9) {
                        break;
                    }
                    i83 |= (charAt12 & 8191) << i85;
                    i85 += 13;
                    i84 = i39;
                }
                charAt24 = i83 | (charAt12 << i85);
                i25 = i39;
            } else {
                i25 = i82;
            }
            if ((charAt24 & 1024) != 0) {
                iArr[i76] = i77;
                i76++;
            }
            int i86 = charAt24 & 255;
            zzou zzouVar2 = zzouVar;
            int i87 = charAt24 & 2048;
            if (i86 >= 51) {
                int i88 = i25 + 1;
                int charAt25 = zzd.charAt(i25);
                char c10 = 55296;
                if (charAt25 >= 55296) {
                    int i89 = charAt25 & 8191;
                    int i90 = i88;
                    int i91 = 13;
                    while (true) {
                        i38 = i90 + 1;
                        charAt11 = zzd.charAt(i90);
                        if (charAt11 < c10) {
                            break;
                        }
                        i89 |= (charAt11 & 8191) << i91;
                        i91 += 13;
                        i90 = i38;
                        c10 = 55296;
                    }
                    charAt25 = i89 | (charAt11 << i91);
                    i35 = i38;
                } else {
                    i35 = i88;
                }
                int i92 = i35;
                int i93 = i86 - 51;
                i26 = length;
                if (i93 == 9 || i93 == 17) {
                    i36 = i14 + 1;
                    int i94 = i77 / 3;
                    objArr[i94 + i94 + 1] = zze[i14];
                } else {
                    if (i93 == 12) {
                        if (zzouVar2.zzc() == 1 || i87 != 0) {
                            i36 = i14 + 1;
                            int i95 = i77 / 3;
                            objArr[i95 + i95 + 1] = zze[i14];
                        } else {
                            i37 = 0;
                            int i96 = charAt25 + charAt25;
                            obj = zze[i96];
                            int i97 = i37;
                            if (obj instanceof Field) {
                                zzC2 = (Field) obj;
                            } else {
                                zzC2 = zzC(cls2, (String) obj);
                                zze[i96] = zzC2;
                            }
                            int i98 = i15;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzC2);
                            int i99 = i96 + 1;
                            obj2 = zze[i99];
                            i27 = i98;
                            if (obj2 instanceof Field) {
                                zzC3 = (Field) obj2;
                            } else {
                                zzC3 = zzC(cls2, (String) obj2);
                                zze[i99] = zzC3;
                            }
                            i29 = (int) unsafe.objectFieldOffset(zzC3);
                            str = zzd;
                            i31 = i97;
                            i25 = i92;
                            i30 = 0;
                            c3 = 55296;
                        }
                    }
                    i37 = i87;
                    int i962 = charAt25 + charAt25;
                    obj = zze[i962];
                    int i972 = i37;
                    if (obj instanceof Field) {
                    }
                    int i982 = i15;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzC2);
                    int i992 = i962 + 1;
                    obj2 = zze[i992];
                    i27 = i982;
                    if (obj2 instanceof Field) {
                    }
                    i29 = (int) unsafe.objectFieldOffset(zzC3);
                    str = zzd;
                    i31 = i972;
                    i25 = i92;
                    i30 = 0;
                    c3 = 55296;
                }
                i14 = i36;
                i37 = i87;
                int i9622 = charAt25 + charAt25;
                obj = zze[i9622];
                int i9722 = i37;
                if (obj instanceof Field) {
                }
                int i9822 = i15;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzC2);
                int i9922 = i9622 + 1;
                obj2 = zze[i9922];
                i27 = i9822;
                if (obj2 instanceof Field) {
                }
                i29 = (int) unsafe.objectFieldOffset(zzC3);
                str = zzd;
                i31 = i9722;
                i25 = i92;
                i30 = 0;
                c3 = 55296;
            } else {
                i26 = length;
                i27 = i15;
                int i100 = i14 + 1;
                Field zzC4 = zzC(cls2, (String) zze[i14]);
                if (i86 == 9 || i86 == 17) {
                    i28 = i100;
                    int i101 = i77 / 3;
                    objArr[i101 + i101 + 1] = zzC4.getType();
                } else {
                    if (i86 == 27) {
                        i33 = i100;
                        i34 = 1;
                        i14 += 2;
                    } else if (i86 == 49) {
                        i14 += 2;
                        i33 = i100;
                        i34 = 1;
                    } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                        if (zzouVar2.zzc() == 1 || i87 != 0) {
                            i14 += 2;
                            int i102 = i77 / 3;
                            objArr[i102 + i102 + 1] = zze[i100];
                            str = zzd;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzC4);
                            if ((charAt24 & 4096) != 0 || i86 > 17) {
                                c3 = 55296;
                                i29 = 1048575;
                                i30 = 0;
                            } else {
                                int i103 = i25 + 1;
                                int charAt26 = str.charAt(i25);
                                if (charAt26 >= 55296) {
                                    int i104 = charAt26 & 8191;
                                    int i105 = 13;
                                    while (true) {
                                        i32 = i103 + 1;
                                        charAt10 = str.charAt(i103);
                                        if (charAt10 < 55296) {
                                            break;
                                        }
                                        i104 |= (charAt10 & 8191) << i105;
                                        i105 += 13;
                                        i103 = i32;
                                    }
                                    charAt26 = i104 | (charAt10 << i105);
                                } else {
                                    i32 = i103;
                                }
                                int i106 = (charAt26 / 32) + i27 + i27;
                                Object obj3 = zze[i106];
                                if (obj3 instanceof Field) {
                                    zzC = (Field) obj3;
                                } else {
                                    zzC = zzC(cls2, (String) obj3);
                                    zze[i106] = zzC;
                                }
                                i30 = charAt26 % 32;
                                i25 = i32;
                                c3 = 55296;
                                i29 = (int) unsafe.objectFieldOffset(zzC);
                            }
                            if (i86 >= 18 && i86 <= 49) {
                                iArr[i75] = objectFieldOffset;
                                i75++;
                            }
                            i31 = i87;
                        } else {
                            str = zzd;
                            i14 = i100;
                            i87 = 0;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzC4);
                            if ((charAt24 & 4096) != 0) {
                            }
                            c3 = 55296;
                            i29 = 1048575;
                            i30 = 0;
                            if (i86 >= 18) {
                                iArr[i75] = objectFieldOffset;
                                i75++;
                            }
                            i31 = i87;
                        }
                    } else if (i86 == 50) {
                        int i107 = i14 + 2;
                        int i108 = i74 + 1;
                        iArr[i74] = i77;
                        int i109 = i77 / 3;
                        int i110 = i109 + i109;
                        objArr[i110] = zze[i100];
                        if (i87 != 0) {
                            objArr[i110 + 1] = zze[i107];
                            i14 += 3;
                            str = zzd;
                            i74 = i108;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzC4);
                            if ((charAt24 & 4096) != 0) {
                            }
                            c3 = 55296;
                            i29 = 1048575;
                            i30 = 0;
                            if (i86 >= 18) {
                            }
                            i31 = i87;
                        } else {
                            i14 = i107;
                            i74 = i108;
                            i87 = 0;
                            str = zzd;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzC4);
                            if ((charAt24 & 4096) != 0) {
                            }
                            c3 = 55296;
                            i29 = 1048575;
                            i30 = 0;
                            if (i86 >= 18) {
                            }
                            i31 = i87;
                        }
                    } else {
                        i28 = i100;
                    }
                    int i111 = i77 / 3;
                    objArr[i111 + i111 + i34] = zze[i33];
                    str = zzd;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzC4);
                    if ((charAt24 & 4096) != 0) {
                    }
                    c3 = 55296;
                    i29 = 1048575;
                    i30 = 0;
                    if (i86 >= 18) {
                    }
                    i31 = i87;
                }
                str = zzd;
                i14 = i28;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzC4);
                if ((charAt24 & 4096) != 0) {
                }
                c3 = 55296;
                i29 = 1048575;
                i30 = 0;
                if (i86 >= 18) {
                }
                i31 = i87;
            }
            int i112 = i77 + 1;
            iArr3[i77] = charAt23;
            int i113 = i77 + 2;
            iArr3[i112] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | (i31 != 0 ? Integer.MIN_VALUE : 0) | (i86 << 20) | objectFieldOffset;
            i77 += 3;
            iArr3[i113] = (i30 << 20) | i29;
            i43 = i25;
            zzd = str;
            c9 = c3;
            zzouVar = zzouVar2;
            length = i26;
            i15 = i27;
        }
        return new zzol(iArr3, objArr, i10, i12, zzouVar.zza(), false, iArr, i13, i72, zzooVar, zznvVar, zzplVar, zzmpVar, zzodVar);
    }

    private static double zzn(Object obj, long j9) {
        return ((Double) zzps.zzf(obj, j9)).doubleValue();
    }

    private static float zzo(Object obj, long j9) {
        return ((Float) zzps.zzf(obj, j9)).floatValue();
    }

    private static int zzp(Object obj, long j9) {
        return ((Integer) zzps.zzf(obj, j9)).intValue();
    }

    private final int zzq(int i9) {
        if (i9 < this.zze || i9 > this.zzf) {
            return -1;
        }
        return zzs(i9, 0);
    }

    private final int zzr(int i9) {
        return this.zzc[i9 + 2];
    }

    private final int zzs(int i9, int i10) {
        int length = (this.zzc.length / 3) - 1;
        while (i10 <= length) {
            int i11 = (length + i10) >>> 1;
            int i12 = i11 * 3;
            int i13 = this.zzc[i12];
            if (i9 == i13) {
                return i12;
            }
            if (i9 < i13) {
                length = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
        }
        return -1;
    }

    private static int zzt(int i9) {
        return (i9 >>> 20) & 255;
    }

    private final int zzu(int i9) {
        return this.zzc[i9 + 1];
    }

    private static long zzv(Object obj, long j9) {
        return ((Long) zzps.zzf(obj, j9)).longValue();
    }

    private final zznh zzw(int i9) {
        int i10 = i9 / 3;
        return (zznh) this.zzd[i10 + i10 + 1];
    }

    private final zzow zzx(int i9) {
        Object[] objArr = this.zzd;
        int i10 = i9 / 3;
        int i11 = i10 + i10;
        zzow zzowVar = (zzow) objArr[i11];
        if (zzowVar != null) {
            return zzowVar;
        }
        zzow zzb2 = zzos.zza().zzb((Class) objArr[i11 + 1]);
        this.zzd[i11] = zzb2;
        return zzb2;
    }

    private final Object zzy(Object obj, int i9, Object obj2, zzpl zzplVar, Object obj3) {
        int i10 = this.zzc[i9];
        Object zzf = zzps.zzf(obj, zzu(i9) & 1048575);
        if (zzf == null || zzw(i9) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i9) {
        int i10 = i9 / 3;
        return this.zzd[i10 + i10];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.recaptcha.internal.zzow
    public final int zza(Object obj) {
        int i9;
        int zzA;
        int zzB;
        int zzA2;
        int zzd;
        int zzA3;
        int zzh;
        int zzA4;
        int size;
        int zzl;
        int zzA5;
        int zzd2;
        boolean z8;
        int zzb2;
        int zzA6;
        int zzA7;
        int size2;
        int zzk;
        int zzA8;
        int size3;
        int zzi;
        int zzA9;
        int zze;
        int zzA10;
        int zzA11;
        int zzA12;
        int zzB2;
        zzol<T> zzolVar = this;
        Object obj2 = obj;
        Unsafe unsafe = zzb;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < zzolVar.zzc.length) {
            int zzu = zzolVar.zzu(i12);
            int zzt = zzt(zzu);
            int[] iArr = zzolVar.zzc;
            int i15 = iArr[i12];
            int i16 = iArr[i12 + 2];
            int i17 = i16 & i10;
            if (zzt <= 17) {
                if (i17 != i11) {
                    i13 = i17 == i10 ? 0 : unsafe.getInt(obj2, i17);
                    i11 = i17;
                }
                i9 = 1 << (i16 >>> 20);
            } else {
                i9 = 0;
            }
            int i18 = zzu & i10;
            if (zzt >= zzmu.zzJ.zza()) {
                zzmu.zzW.zza();
            }
            long j9 = i18;
            switch (zzt) {
                case 0:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        i14 = e.d(i15 << 3, 8, i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 1:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        i14 = e.d(i15 << 3, 4, i14);
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 2:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        long j10 = unsafe.getLong(obj2, j9);
                        zzA = zzln.zzA(i15 << 3);
                        zzB = zzln.zzB(j10);
                        i14 += zzB + zzA;
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 3:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        long j11 = unsafe.getLong(obj2, j9);
                        zzA = zzln.zzA(i15 << 3);
                        zzB = zzln.zzB(j11);
                        i14 += zzB + zzA;
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 4:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        long j12 = unsafe.getInt(obj2, j9);
                        zzA = zzln.zzA(i15 << 3);
                        zzB = zzln.zzB(j12);
                        i14 += zzB + zzA;
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 5:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        i14 = e.d(i15 << 3, 8, i14);
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 6:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        i14 = e.d(i15 << 3, 4, i14);
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 7:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        i14 = e.d(i15 << 3, 1, i14);
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 8:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        int i19 = i15 << 3;
                        Object object = unsafe.getObject(obj2, j9);
                        if (object instanceof zzle) {
                            zzA2 = zzln.zzA(i19);
                            zzd = ((zzle) object).zzd();
                            zzA3 = zzln.zzA(zzd);
                            i14 += zzA3 + zzd + zzA2;
                        } else {
                            zzA = zzln.zzA(i19);
                            zzB = zzln.zzz((String) object);
                            i14 += zzB + zzA;
                        }
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        zzh = zzoy.zzh(i15, unsafe.getObject(obj2, j9), zzolVar.zzx(i12));
                        i14 += zzh;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    } else {
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                case 10:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        zzle zzleVar = (zzle) unsafe.getObject(obj2, j9);
                        zzA2 = zzln.zzA(i15 << 3);
                        zzd = zzleVar.zzd();
                        zzA3 = zzln.zzA(zzd);
                        i14 += zzA3 + zzd + zzA2;
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        i14 = e.d(unsafe.getInt(obj2, j9), zzln.zzA(i15 << 3), i14);
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 12:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        long j13 = unsafe.getInt(obj2, j9);
                        zzA = zzln.zzA(i15 << 3);
                        zzB = zzln.zzB(j13);
                        i14 += zzB + zzA;
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 13:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        i14 = e.d(i15 << 3, 4, i14);
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 14:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        i14 = e.d(i15 << 3, 8, i14);
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 15:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        int i20 = unsafe.getInt(obj2, j9);
                        i14 = e.d((i20 >> 31) ^ (i20 + i20), zzln.zzA(i15 << 3), i14);
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 16:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        long j14 = unsafe.getLong(obj2, j9);
                        zzA = zzln.zzA(i15 << 3);
                        zzB = zzln.zzB((j14 >> 63) ^ (j14 + j14));
                        i14 += zzB + zzA;
                    }
                    zzolVar = this;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (zzolVar.zzO(obj2, i12, i11, i13, i9)) {
                        i14 += zzln.zzw(i15, (zzoi) unsafe.getObject(obj2, j9), zzolVar.zzx(i12));
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 18:
                    zzh = zzoy.zzd(i15, (List) unsafe.getObject(obj2, j9), false);
                    i14 += zzh;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 19:
                    zzh = zzoy.zzb(i15, (List) unsafe.getObject(obj2, j9), false);
                    i14 += zzh;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    List list = (List) unsafe.getObject(obj2, j9);
                    int i21 = zzoy.zza;
                    if (list.size() != 0) {
                        zzA4 = (zzln.zzA(i15 << 3) * list.size()) + zzoy.zzg(list);
                        i14 += zzA4;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzA4 = 0;
                    i14 += zzA4;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j9);
                    int i22 = zzoy.zza;
                    size = list2.size();
                    if (size != 0) {
                        zzl = zzoy.zzl(list2);
                        zzA5 = zzln.zzA(i15 << 3);
                        zzA4 = (zzA5 * size) + zzl;
                        i14 += zzA4;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzA4 = 0;
                    i14 += zzA4;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j9);
                    int i23 = zzoy.zza;
                    size = list3.size();
                    if (size != 0) {
                        zzl = zzoy.zzf(list3);
                        zzA5 = zzln.zzA(i15 << 3);
                        zzA4 = (zzA5 * size) + zzl;
                        i14 += zzA4;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzA4 = 0;
                    i14 += zzA4;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 23:
                    zzd2 = zzoy.zzd(i15, (List) unsafe.getObject(obj2, j9), false);
                    i14 += zzd2;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 24:
                    z8 = false;
                    zzb2 = zzoy.zzb(i15, (List) unsafe.getObject(obj2, j9), false);
                    i14 += zzb2;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j9);
                    int i24 = zzoy.zza;
                    int size4 = list4.size();
                    if (size4 != 0) {
                        zzA6 = (zzln.zzA(i15 << 3) + 1) * size4;
                        i14 += zzA6;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzA6 = 0;
                    i14 += zzA6;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j9);
                    int i25 = zzoy.zza;
                    int size5 = list5.size();
                    if (size5 != 0) {
                        int zzA13 = zzln.zzA(i15 << 3) * size5;
                        if (list5 instanceof zznu) {
                            zznu zznuVar = (zznu) list5;
                            for (int i26 = 0; i26 < size5; i26++) {
                                Object zzc = zznuVar.zzc();
                                if (zzc instanceof zzle) {
                                    int zzd3 = ((zzle) zzc).zzd();
                                    zzA13 = e.d(zzd3, zzd3, zzA13);
                                } else {
                                    zzA13 = zzln.zzz((String) zzc) + zzA13;
                                }
                            }
                        } else {
                            for (int i27 = 0; i27 < size5; i27++) {
                                Object obj3 = list5.get(i27);
                                if (obj3 instanceof zzle) {
                                    int zzd4 = ((zzle) obj3).zzd();
                                    zzA13 = e.d(zzd4, zzd4, zzA13);
                                } else {
                                    zzA13 = zzln.zzz((String) obj3) + zzA13;
                                }
                            }
                        }
                        zzA6 = zzA13;
                        i14 += zzA6;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzA6 = 0;
                    i14 += zzA6;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j9);
                    zzow zzx = zzolVar.zzx(i12);
                    int i28 = zzoy.zza;
                    int size6 = list6.size();
                    if (size6 != 0) {
                        int zzA14 = zzln.zzA(i15 << 3) * size6;
                        for (int i29 = 0; i29 < size6; i29++) {
                            Object obj4 = list6.get(i29);
                            if (obj4 instanceof zznt) {
                                int zza2 = ((zznt) obj4).zza();
                                zzA14 = e.d(zza2, zza2, zzA14);
                            } else {
                                zzA14 = zzln.zzy((zzoi) obj4, zzx) + zzA14;
                            }
                        }
                        zzA6 = zzA14;
                        i14 += zzA6;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzA6 = 0;
                    i14 += zzA6;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j9);
                    int i30 = zzoy.zza;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        zzA7 = 0;
                    } else {
                        zzA7 = zzln.zzA(i15 << 3) * size7;
                        for (int i31 = 0; i31 < list7.size(); i31++) {
                            int zzd5 = ((zzle) list7.get(i31)).zzd();
                            zzA7 = e.d(zzd5, zzd5, zzA7);
                        }
                    }
                    i14 += zzA7;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j9);
                    int i32 = zzoy.zza;
                    size2 = list8.size();
                    if (size2 != 0) {
                        zzk = zzoy.zzk(list8);
                        zzA8 = zzln.zzA(i15 << 3);
                        zzd2 = zzk + (zzA8 * size2);
                        i14 += zzd2;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzd2 = 0;
                    i14 += zzd2;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j9);
                    int i33 = zzoy.zza;
                    size2 = list9.size();
                    if (size2 != 0) {
                        zzk = zzoy.zza(list9);
                        zzA8 = zzln.zzA(i15 << 3);
                        zzd2 = zzk + (zzA8 * size2);
                        i14 += zzd2;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzd2 = 0;
                    i14 += zzd2;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 31:
                    zzd2 = zzoy.zzb(i15, (List) unsafe.getObject(obj2, j9), false);
                    i14 += zzd2;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 32:
                    z8 = false;
                    zzb2 = zzoy.zzd(i15, (List) unsafe.getObject(obj2, j9), false);
                    i14 += zzb2;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j9);
                    int i34 = zzoy.zza;
                    size3 = list10.size();
                    if (size3 != 0) {
                        zzi = zzoy.zzi(list10);
                        zzA9 = zzln.zzA(i15 << 3);
                        zzA6 = (zzA9 * size3) + zzi;
                        i14 += zzA6;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzA6 = 0;
                    i14 += zzA6;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j9);
                    int i35 = zzoy.zza;
                    size3 = list11.size();
                    if (size3 != 0) {
                        zzi = zzoy.zzj(list11);
                        zzA9 = zzln.zzA(i15 << 3);
                        zzA6 = (zzA9 * size3) + zzi;
                        i14 += zzA6;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzA6 = 0;
                    i14 += zzA6;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 35:
                    zze = zzoy.zze((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 36:
                    zze = zzoy.zzc((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 37:
                    zze = zzoy.zzg((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 38:
                    zze = zzoy.zzl((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 39:
                    zze = zzoy.zzf((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 40:
                    zze = zzoy.zze((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 41:
                    zze = zzoy.zzc((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j9);
                    int i36 = zzoy.zza;
                    zze = list12.size();
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 43:
                    zze = zzoy.zzk((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 44:
                    zze = zzoy.zza((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 45:
                    zze = zzoy.zzc((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 46:
                    zze = zzoy.zze((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 47:
                    zze = zzoy.zzi((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 48:
                    zze = zzoy.zzj((List) unsafe.getObject(obj2, j9));
                    if (zze > 0) {
                        zzA10 = zzln.zzA(i15 << 3);
                        zzA11 = zzln.zzA(zze);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j9);
                    zzow zzx2 = zzolVar.zzx(i12);
                    int i37 = zzoy.zza;
                    int size8 = list13.size();
                    if (size8 != 0) {
                        int i38 = 0;
                        for (int i39 = 0; i39 < size8; i39++) {
                            i38 += zzln.zzw(i15, (zzoi) list13.get(i39), zzx2);
                        }
                        zzA6 = i38;
                        i14 += zzA6;
                        i12 += 3;
                        obj2 = obj;
                        i10 = 1048575;
                    }
                    zzA6 = 0;
                    i14 += zzA6;
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 50:
                    zzoc zzocVar = (zzoc) unsafe.getObject(obj2, j9);
                    if (!zzocVar.isEmpty()) {
                        Iterator it = zzocVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 51:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        i14 = e.d(i15 << 3, 8, i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 52:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        i14 = e.d(i15 << 3, 4, i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 53:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        long zzv = zzv(obj2, j9);
                        zzA12 = zzln.zzA(i15 << 3);
                        zzB2 = zzln.zzB(zzv);
                        i14 += zzB2 + zzA12;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 54:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        long zzv2 = zzv(obj2, j9);
                        zzA12 = zzln.zzA(i15 << 3);
                        zzB2 = zzln.zzB(zzv2);
                        i14 += zzB2 + zzA12;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 55:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        long zzp = zzp(obj2, j9);
                        zzA12 = zzln.zzA(i15 << 3);
                        zzB2 = zzln.zzB(zzp);
                        i14 += zzB2 + zzA12;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 56:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        i14 = e.d(i15 << 3, 8, i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 57:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        i14 = e.d(i15 << 3, 4, i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 58:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        i14 = e.d(i15 << 3, 1, i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 59:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        int i40 = i15 << 3;
                        Object object2 = unsafe.getObject(obj2, j9);
                        if (object2 instanceof zzle) {
                            zze = zzln.zzA(i40);
                            zzA10 = ((zzle) object2).zzd();
                            zzA11 = zzln.zzA(zzA10);
                            i14 += zzA11 + zzA10 + zze;
                        } else {
                            zzA12 = zzln.zzA(i40);
                            zzB2 = zzln.zzz((String) object2);
                            i14 += zzB2 + zzA12;
                        }
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        zzd2 = zzoy.zzh(i15, unsafe.getObject(obj2, j9), zzolVar.zzx(i12));
                        i14 += zzd2;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 61:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        zzle zzleVar2 = (zzle) unsafe.getObject(obj2, j9);
                        zze = zzln.zzA(i15 << 3);
                        zzA10 = zzleVar2.zzd();
                        zzA11 = zzln.zzA(zzA10);
                        i14 += zzA11 + zzA10 + zze;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 62:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        i14 = e.d(zzp(obj2, j9), zzln.zzA(i15 << 3), i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 63:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        long zzp2 = zzp(obj2, j9);
                        zzA12 = zzln.zzA(i15 << 3);
                        zzB2 = zzln.zzB(zzp2);
                        i14 += zzB2 + zzA12;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 64:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        i14 = e.d(i15 << 3, 4, i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 65:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        i14 = e.d(i15 << 3, 8, i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 66:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        int zzp3 = zzp(obj2, j9);
                        i14 = e.d((zzp3 >> 31) ^ (zzp3 + zzp3), zzln.zzA(i15 << 3), i14);
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 67:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        long zzv3 = zzv(obj2, j9);
                        zzA12 = zzln.zzA(i15 << 3);
                        zzB2 = zzln.zzB((zzv3 >> 63) ^ (zzv3 + zzv3));
                        i14 += zzB2 + zzA12;
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                case 68:
                    if (zzolVar.zzR(obj2, i15, i12)) {
                        i14 += zzln.zzw(i15, (zzoi) unsafe.getObject(obj2, j9), zzolVar.zzx(i12));
                    }
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
                default:
                    i12 += 3;
                    obj2 = obj;
                    i10 = 1048575;
            }
        }
        int i41 = 0;
        int zza3 = ((zznd) obj).zzc.zza() + i14;
        if (!zzolVar.zzh) {
            return zza3;
        }
        zzmt zzmtVar = ((zzna) obj).zzb;
        int zzc2 = zzmtVar.zza.zzc();
        for (int i42 = 0; i42 < zzc2; i42++) {
            Map.Entry zzg = zzmtVar.zza.zzg(i42);
            i41 += zzmt.zza((zzms) ((zzpa) zzg).zza(), zzg.getValue());
        }
        for (Map.Entry entry2 : zzmtVar.zza.zzd()) {
            i41 += zzmt.zza((zzms) entry2.getKey(), entry2.getValue());
        }
        return zza3 + i41;
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final int zzb(Object obj) {
        int i9;
        long doubleToLongBits;
        int i10;
        int floatToIntBits;
        int zzc;
        int i11;
        int i12 = 0;
        for (int i13 = 0; i13 < this.zzc.length; i13 += 3) {
            int zzu = zzu(i13);
            int[] iArr = this.zzc;
            int i14 = 1048575 & zzu;
            int zzt = zzt(zzu);
            int i15 = iArr[i13];
            long j9 = i14;
            int i16 = 37;
            switch (zzt) {
                case 0:
                    i9 = i12 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zzps.zza(obj, j9));
                    byte[] bArr = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i12 = i9 + zzc;
                    break;
                case 1:
                    i10 = i12 * 53;
                    floatToIntBits = Float.floatToIntBits(zzps.zzb(obj, j9));
                    i12 = floatToIntBits + i10;
                    break;
                case 2:
                    i9 = i12 * 53;
                    doubleToLongBits = zzps.zzd(obj, j9);
                    byte[] bArr2 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i12 = i9 + zzc;
                    break;
                case 3:
                    i9 = i12 * 53;
                    doubleToLongBits = zzps.zzd(obj, j9);
                    byte[] bArr3 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i12 = i9 + zzc;
                    break;
                case 4:
                    i9 = i12 * 53;
                    zzc = zzps.zzc(obj, j9);
                    i12 = i9 + zzc;
                    break;
                case 5:
                    i9 = i12 * 53;
                    doubleToLongBits = zzps.zzd(obj, j9);
                    byte[] bArr4 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i12 = i9 + zzc;
                    break;
                case 6:
                    i9 = i12 * 53;
                    zzc = zzps.zzc(obj, j9);
                    i12 = i9 + zzc;
                    break;
                case 7:
                    i10 = i12 * 53;
                    floatToIntBits = zznl.zza(zzps.zzw(obj, j9));
                    i12 = floatToIntBits + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    floatToIntBits = ((String) zzps.zzf(obj, j9)).hashCode();
                    i12 = floatToIntBits + i10;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    i11 = i12 * 53;
                    Object zzf = zzps.zzf(obj, j9);
                    if (zzf != null) {
                        i16 = zzf.hashCode();
                    }
                    i12 = i11 + i16;
                    break;
                case 10:
                    i10 = i12 * 53;
                    floatToIntBits = zzps.zzf(obj, j9).hashCode();
                    i12 = floatToIntBits + i10;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    i9 = i12 * 53;
                    zzc = zzps.zzc(obj, j9);
                    i12 = i9 + zzc;
                    break;
                case 12:
                    i9 = i12 * 53;
                    zzc = zzps.zzc(obj, j9);
                    i12 = i9 + zzc;
                    break;
                case 13:
                    i9 = i12 * 53;
                    zzc = zzps.zzc(obj, j9);
                    i12 = i9 + zzc;
                    break;
                case 14:
                    i9 = i12 * 53;
                    doubleToLongBits = zzps.zzd(obj, j9);
                    byte[] bArr5 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i12 = i9 + zzc;
                    break;
                case 15:
                    i9 = i12 * 53;
                    zzc = zzps.zzc(obj, j9);
                    i12 = i9 + zzc;
                    break;
                case 16:
                    i9 = i12 * 53;
                    doubleToLongBits = zzps.zzd(obj, j9);
                    byte[] bArr6 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i12 = i9 + zzc;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    i11 = i12 * 53;
                    Object zzf2 = zzps.zzf(obj, j9);
                    if (zzf2 != null) {
                        i16 = zzf2.hashCode();
                    }
                    i12 = i11 + i16;
                    break;
                case 18:
                case 19:
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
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
                    i10 = i12 * 53;
                    floatToIntBits = zzps.zzf(obj, j9).hashCode();
                    i12 = floatToIntBits + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    floatToIntBits = zzps.zzf(obj, j9).hashCode();
                    i12 = floatToIntBits + i10;
                    break;
                case 51:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzn(obj, j9));
                        byte[] bArr7 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        floatToIntBits = Float.floatToIntBits(zzo(obj, j9));
                        i12 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        doubleToLongBits = zzv(obj, j9);
                        byte[] bArr8 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        doubleToLongBits = zzv(obj, j9);
                        byte[] bArr9 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        zzc = zzp(obj, j9);
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        doubleToLongBits = zzv(obj, j9);
                        byte[] bArr10 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        zzc = zzp(obj, j9);
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        floatToIntBits = zznl.zza(zzS(obj, j9));
                        i12 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        floatToIntBits = ((String) zzps.zzf(obj, j9)).hashCode();
                        i12 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        floatToIntBits = zzps.zzf(obj, j9).hashCode();
                        i12 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        floatToIntBits = zzps.zzf(obj, j9).hashCode();
                        i12 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        zzc = zzp(obj, j9);
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        zzc = zzp(obj, j9);
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        zzc = zzp(obj, j9);
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        doubleToLongBits = zzv(obj, j9);
                        byte[] bArr11 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        zzc = zzp(obj, j9);
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i15, i13)) {
                        i9 = i12 * 53;
                        doubleToLongBits = zzv(obj, j9);
                        byte[] bArr12 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i12 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        floatToIntBits = zzps.zzf(obj, j9).hashCode();
                        i12 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = ((zznd) obj).zzc.hashCode() + (i12 * 53);
        return this.zzh ? (hashCode * 53) + ((zzna) obj).zzb.zza.hashCode() : hashCode;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zzc(java.lang.Object r35, byte[] r36, int r37, int r38, int r39, com.google.android.recaptcha.internal.zzkt r40) {
        /*
            Method dump skipped, instructions count: 3822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzol.zzc(java.lang.Object, byte[], int, int, int, com.google.android.recaptcha.internal.zzkt):int");
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final Object zze() {
        return ((zznd) this.zzg).zzv();
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zznd) {
                zznd zzndVar = (zznd) obj;
                zzndVar.zzJ(f.API_PRIORITY_OTHER);
                zzndVar.zza = 0;
                zzndVar.zzH();
            }
            int[] iArr = this.zzc;
            for (int i9 = 0; i9 < iArr.length; i9 += 3) {
                int zzu = zzu(i9);
                int i10 = 1048575 & zzu;
                int zzt = zzt(zzu);
                long j9 = i10;
                if (zzt != 9) {
                    if (zzt != 60 && zzt != 68) {
                        switch (zzt) {
                            case 18:
                            case 19:
                            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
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
                                ((zznk) zzps.zzf(obj, j9)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j9);
                                if (object != null) {
                                    ((zzoc) object).zzc();
                                    unsafe.putObject(obj, j9, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzR(obj, this.zzc[i9], i9)) {
                        zzx(i9).zzf(zzb.getObject(obj, j9));
                    }
                }
                if (zzN(obj, i9)) {
                    zzx(i9).zzf(zzb.getObject(obj, j9));
                }
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i9 = 0; i9 < this.zzc.length; i9 += 3) {
            int zzu = zzu(i9);
            int i10 = 1048575 & zzu;
            int[] iArr = this.zzc;
            int zzt = zzt(zzu);
            int i11 = iArr[i9];
            long j9 = i10;
            switch (zzt) {
                case 0:
                    if (zzN(obj2, i9)) {
                        zzps.zzo(obj, j9, zzps.zza(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzN(obj2, i9)) {
                        zzps.zzp(obj, j9, zzps.zzb(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzN(obj2, i9)) {
                        zzps.zzr(obj, j9, zzps.zzd(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzN(obj2, i9)) {
                        zzps.zzr(obj, j9, zzps.zzd(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzN(obj2, i9)) {
                        zzps.zzq(obj, j9, zzps.zzc(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzN(obj2, i9)) {
                        zzps.zzr(obj, j9, zzps.zzd(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzN(obj2, i9)) {
                        zzps.zzq(obj, j9, zzps.zzc(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzN(obj2, i9)) {
                        zzps.zzm(obj, j9, zzps.zzw(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzN(obj2, i9)) {
                        zzps.zzs(obj, j9, zzps.zzf(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    zzE(obj, obj2, i9);
                    break;
                case 10:
                    if (zzN(obj2, i9)) {
                        zzps.zzs(obj, j9, zzps.zzf(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (zzN(obj2, i9)) {
                        zzps.zzq(obj, j9, zzps.zzc(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzN(obj2, i9)) {
                        zzps.zzq(obj, j9, zzps.zzc(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzN(obj2, i9)) {
                        zzps.zzq(obj, j9, zzps.zzc(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzN(obj2, i9)) {
                        zzps.zzr(obj, j9, zzps.zzd(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzN(obj2, i9)) {
                        zzps.zzq(obj, j9, zzps.zzc(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzN(obj2, i9)) {
                        zzps.zzr(obj, j9, zzps.zzd(obj2, j9));
                        zzH(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    zzE(obj, obj2, i9);
                    break;
                case 18:
                case 19:
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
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
                    zznk zznkVar = (zznk) zzps.zzf(obj, j9);
                    zznk zznkVar2 = (zznk) zzps.zzf(obj2, j9);
                    int size = zznkVar.size();
                    int size2 = zznkVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zznkVar.zzc()) {
                            zznkVar = zznkVar.zzd(size2 + size);
                        }
                        zznkVar.addAll(zznkVar2);
                    }
                    if (size > 0) {
                        zznkVar2 = zznkVar;
                    }
                    zzps.zzs(obj, j9, zznkVar2);
                    break;
                case 50:
                    int i12 = zzoy.zza;
                    zzps.zzs(obj, j9, zzod.zzb(zzps.zzf(obj, j9), zzps.zzf(obj2, j9)));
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
                    if (zzR(obj2, i11, i9)) {
                        zzps.zzs(obj, j9, zzps.zzf(obj2, j9));
                        zzI(obj, i11, i9);
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    zzF(obj, obj2, i9);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i11, i9)) {
                        zzps.zzs(obj, j9, zzps.zzf(obj2, j9));
                        zzI(obj, i11, i9);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzF(obj, obj2, i9);
                    break;
            }
        }
        zzoy.zzq(this.zzm, obj, obj2);
        if (this.zzh) {
            zzoy.zzp(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x003e, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x084b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0872 A[LOOP:3: B:53:0x086e->B:55:0x0872, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x083e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r15v7, types: [int] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // com.google.android.recaptcha.internal.zzow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzh(Object obj, zzov zzovVar, zzmo zzmoVar) {
        Object obj2;
        zzol<T> zzolVar;
        Object obj3;
        boolean z8;
        ?? r15;
        int i9;
        zzpl zzplVar;
        zzpl zzplVar2;
        Object obj4;
        zzpl zzplVar3;
        Object obj5;
        Object valueOf;
        int ordinal;
        Object zze;
        boolean z9;
        boolean z10;
        ?? r152;
        boolean z11;
        Object obj6;
        Object obj7;
        zzol<T> zzolVar2 = this;
        boolean z12 = true;
        zzmoVar.getClass();
        zzD(obj);
        zzpl zzplVar4 = zzolVar2.zzm;
        ?? r9 = 0;
        Object obj8 = null;
        zzmt zzmtVar = null;
        while (true) {
            try {
                int zzc = zzovVar.zzc();
                int zzq = zzolVar2.zzq(zzc);
                if (zzq >= 0) {
                    obj5 = obj;
                    zzplVar3 = zzplVar4;
                    obj4 = obj8;
                    try {
                        int zzu = zzolVar2.zzu(zzq);
                        try {
                        } catch (zznm unused) {
                            zzolVar = zzolVar2;
                            obj3 = obj4;
                            zzplVar4 = zzplVar3;
                            obj2 = obj5;
                        }
                        switch (zzt(zzu)) {
                            case 0:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzo(obj5, zzu & 1048575, zzovVar.zza());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 1:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzp(obj5, zzu & 1048575, zzovVar.zzb());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 2:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzr(obj5, zzu & 1048575, zzovVar.zzl());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 3:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzr(obj5, zzu & 1048575, zzovVar.zzo());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 4:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzq(obj5, zzu & 1048575, zzovVar.zzg());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 5:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzr(obj5, zzu & 1048575, zzovVar.zzk());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 6:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzq(obj5, zzu & 1048575, zzovVar.zzf());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 7:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzm(obj5, zzu & 1048575, zzovVar.zzN());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 8:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzolVar.zzG(obj5, zzu, zzovVar);
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzoi zzoiVar = (zzoi) zzolVar.zzA(obj5, zzq);
                                zzovVar.zzu(zzoiVar, zzolVar.zzx(zzq), zzmoVar);
                                zzolVar.zzJ(obj5, zzq, zzoiVar);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 10:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzs(obj5, zzu & 1048575, zzovVar.zzp());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzq(obj5, zzu & 1048575, zzovVar.zzj());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 12:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                boolean z13 = z12 ? 1 : 0;
                                int zze2 = zzovVar.zze();
                                zznh zzw = zzolVar.zzw(zzq);
                                if (zzw != null && !zzw.zza(zze2)) {
                                    obj8 = zzoy.zzo(obj5, zzc, zze2, obj3, zzplVar4);
                                    z10 = z13;
                                    zzolVar2 = zzolVar;
                                    z12 = z10;
                                    r9 = 0;
                                }
                                zzps.zzq(obj5, zzu & 1048575, zze2);
                                zzolVar.zzH(obj5, zzq);
                                z11 = z13;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                                break;
                            case 13:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzq(obj5, zzu & 1048575, zzovVar.zzh());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 14:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzr(obj5, zzu & 1048575, zzovVar.zzm());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 15:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                z11 = z12 ? 1 : 0;
                                zzps.zzq(obj5, zzu & 1048575, zzovVar.zzi());
                                zzolVar.zzH(obj5, zzq);
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 16:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                obj2 = obj5;
                                int i10 = zzu & 1048575;
                                long zzn = zzovVar.zzn();
                                z9 = z12 ? 1 : 0;
                                try {
                                    zzps.zzr(obj2, i10, zzn);
                                    zzolVar.zzH(obj2, zzq);
                                    z11 = z9;
                                    obj8 = obj3;
                                    z10 = z11;
                                } catch (zznm unused2) {
                                    obj8 = obj3;
                                    r152 = z9;
                                    if (obj8 == null) {
                                    }
                                    z10 = r152;
                                    if (!zzplVar4.zzk(obj8, zzovVar, 0)) {
                                    }
                                    zzolVar2 = zzolVar;
                                    z12 = z10;
                                    r9 = 0;
                                } catch (Throwable th) {
                                    th = th;
                                    z8 = z9;
                                    obj8 = obj3;
                                    r15 = z8;
                                    i9 = zzolVar.zzk;
                                    while (i9 < zzolVar.zzl) {
                                    }
                                    if (obj8 != null) {
                                    }
                                    throw th;
                                }
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                                break;
                            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzoi zzoiVar2 = (zzoi) zzolVar.zzA(obj5, zzq);
                                zzovVar.zzt(zzoiVar2, zzolVar.zzx(zzq), zzmoVar);
                                zzolVar.zzJ(obj5, zzq, zzoiVar2);
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 18:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzx(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 19:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzB(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzE(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 21:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzM(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 22:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzD(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 23:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzA(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 24:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzz(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 25:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzv(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 26:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                if (zzM(zzu)) {
                                    ((zzlj) zzovVar).zzK(zznv.zza(obj5, zzu & 1048575), z12);
                                } else {
                                    ((zzlj) zzovVar).zzK(zznv.zza(obj5, zzu & 1048575), false);
                                }
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 27:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzF(zznv.zza(obj5, zzu & 1048575), zzolVar.zzx(zzq), zzmoVar);
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 28:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzw(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 29:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzL(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 30:
                                zzolVar = zzolVar2;
                                List zza2 = zznv.zza(obj5, zzu & 1048575);
                                zzovVar.zzy(zza2);
                                zzplVar2 = zzplVar3;
                                obj8 = zzoy.zzn(obj5, zzc, zza2, zzolVar.zzw(zzq), obj4, zzplVar2);
                                zzplVar4 = zzplVar2;
                                zzolVar2 = zzolVar;
                            case 31:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzG(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 32:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzH(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 33:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzI(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 34:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzJ(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 35:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzx(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 36:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzB(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 37:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzE(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 38:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzM(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 39:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzD(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 40:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzA(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 41:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzz(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 42:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                zzovVar.zzv(zznv.zza(obj5, zzu & 1048575));
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 43:
                                zzolVar = zzolVar2;
                                obj3 = obj4;
                                zzplVar4 = zzplVar3;
                                obj2 = obj5;
                                try {
                                    zzovVar.zzL(zznv.zza(obj2, zzu & 1048575));
                                    z11 = z12 ? 1 : 0;
                                    obj8 = obj3;
                                    z10 = z11;
                                } catch (zznm unused3) {
                                    z9 = z12 ? 1 : 0;
                                    obj8 = obj3;
                                    r152 = z9;
                                    if (obj8 == null) {
                                    }
                                    z10 = r152;
                                    if (!zzplVar4.zzk(obj8, zzovVar, 0)) {
                                    }
                                    zzolVar2 = zzolVar;
                                    z12 = z10;
                                    r9 = 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z8 = z12 ? 1 : 0;
                                    obj8 = obj3;
                                    r15 = z8;
                                    i9 = zzolVar.zzk;
                                    while (i9 < zzolVar.zzl) {
                                    }
                                    if (obj8 != null) {
                                    }
                                    throw th;
                                }
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                                break;
                            case 44:
                                zzolVar = zzolVar2;
                                zzplVar2 = zzplVar3;
                                List zza3 = zznv.zza(obj5, zzu & 1048575);
                                zzovVar.zzy(zza3);
                                obj8 = zzoy.zzn(obj5, zzc, zza3, zzolVar.zzw(zzq), obj4, zzplVar2);
                                zzplVar4 = zzplVar2;
                                zzolVar2 = zzolVar;
                            case 45:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzovVar.zzG(zznv.zza(obj6, zzu & 1048575));
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 46:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzovVar.zzH(zznv.zza(obj6, zzu & 1048575));
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 47:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzovVar.zzI(zznv.zza(obj6, zzu & 1048575));
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 48:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzovVar.zzJ(zznv.zza(obj6, zzu & 1048575));
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 49:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzovVar.zzC(zznv.zza(obj6, zzu & 1048575), zzolVar.zzx(zzq), zzmoVar);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 50:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                Object zzz = zzolVar.zzz(zzq);
                                long zzu2 = zzolVar.zzu(zzq) & 1048575;
                                Object zzf = zzps.zzf(obj6, zzu2);
                                if (zzf != null) {
                                    boolean zza4 = zzod.zza(zzf);
                                    obj7 = zzf;
                                    if (zza4) {
                                        zzoc zzb2 = zzoc.zza().zzb();
                                        zzod.zzb(zzb2, zzf);
                                        zzps.zzs(obj6, zzu2, zzb2);
                                        obj7 = zzb2;
                                    }
                                } else {
                                    zzoc zzb3 = zzoc.zza().zzb();
                                    zzps.zzs(obj6, zzu2, zzb3);
                                    obj7 = zzb3;
                                }
                                throw r9;
                                break;
                            case 51:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Double.valueOf(zzovVar.zza()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 52:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Float.valueOf(zzovVar.zzb()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 53:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Long.valueOf(zzovVar.zzl()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 54:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Long.valueOf(zzovVar.zzo()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 55:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Integer.valueOf(zzovVar.zzg()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 56:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Long.valueOf(zzovVar.zzk()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 57:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Integer.valueOf(zzovVar.zzf()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 58:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Boolean.valueOf(zzovVar.zzN()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 59:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzolVar.zzG(obj6, zzu, zzovVar);
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzoi zzoiVar3 = (zzoi) zzolVar.zzB(obj6, zzc, zzq);
                                zzovVar.zzu(zzoiVar3, zzolVar.zzx(zzq), zzmoVar);
                                zzolVar.zzK(obj6, zzc, zzq, zzoiVar3);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 61:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, zzovVar.zzp());
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 62:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Integer.valueOf(zzovVar.zzj()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 63:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                int zze3 = zzovVar.zze();
                                zznh zzw2 = zzolVar.zzw(zzq);
                                if (zzw2 != null && !zzw2.zza(zze3)) {
                                    obj8 = zzoy.zzo(obj6, zzc, zze3, obj4, zzplVar2);
                                    zzplVar4 = zzplVar2;
                                    zzolVar2 = zzolVar;
                                }
                                zzps.zzs(obj6, zzu & 1048575, Integer.valueOf(zze3));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                                break;
                            case 64:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Integer.valueOf(zzovVar.zzh()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 65:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Long.valueOf(zzovVar.zzm()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 66:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Integer.valueOf(zzovVar.zzi()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 67:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                zzps.zzs(obj6, zzu & 1048575, Long.valueOf(zzovVar.zzn()));
                                zzolVar.zzI(obj6, zzc, zzq);
                                obj3 = obj4;
                                zzplVar4 = zzplVar2;
                                z11 = z12 ? 1 : 0;
                                obj8 = obj3;
                                z10 = z11;
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                            case 68:
                                zzolVar = zzolVar2;
                                obj6 = obj5;
                                zzplVar2 = zzplVar3;
                                try {
                                    zzoi zzoiVar4 = (zzoi) zzolVar.zzB(obj6, zzc, zzq);
                                    zzovVar.zzt(zzoiVar4, zzolVar.zzx(zzq), zzmoVar);
                                    zzolVar.zzK(obj6, zzc, zzq, zzoiVar4);
                                    obj3 = obj4;
                                    zzplVar4 = zzplVar2;
                                    z11 = z12 ? 1 : 0;
                                    obj8 = obj3;
                                    z10 = z11;
                                } catch (zznm unused4) {
                                    obj2 = obj6;
                                    obj3 = obj4;
                                    zzplVar4 = zzplVar2;
                                    z9 = z12 ? 1 : 0;
                                    obj8 = obj3;
                                    r152 = z9;
                                    if (obj8 == null) {
                                    }
                                    z10 = r152;
                                    if (!zzplVar4.zzk(obj8, zzovVar, 0)) {
                                    }
                                    zzolVar2 = zzolVar;
                                    z12 = z10;
                                    r9 = 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj2 = obj6;
                                    obj3 = obj4;
                                    zzplVar4 = zzplVar2;
                                    z8 = z12 ? 1 : 0;
                                    obj8 = obj3;
                                    r15 = z8;
                                    i9 = zzolVar.zzk;
                                    while (i9 < zzolVar.zzl) {
                                    }
                                    if (obj8 != null) {
                                    }
                                    throw th;
                                }
                                zzolVar2 = zzolVar;
                                z12 = z10;
                                r9 = 0;
                                break;
                            default:
                                obj8 = obj4 == null ? zzplVar3.zza(obj5) : obj4;
                                try {
                                } catch (zznm unused5) {
                                    zzolVar = zzolVar2;
                                    obj2 = obj5;
                                    zzplVar4 = zzplVar3;
                                    r152 = z12 ? 1 : 0;
                                    if (obj8 == null) {
                                        try {
                                            obj8 = zzplVar4.zza(obj2);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            r15 = r152;
                                            i9 = zzolVar.zzk;
                                            while (i9 < zzolVar.zzl) {
                                            }
                                            if (obj8 != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    z10 = r152;
                                    if (!zzplVar4.zzk(obj8, zzovVar, 0)) {
                                        for (int i11 = zzolVar.zzk; i11 < zzolVar.zzl; i11 += r152) {
                                            zzolVar.zzy(obj2, zzolVar.zzj[i11], obj8, zzplVar4, obj);
                                        }
                                        if (obj8 == null) {
                                        }
                                    }
                                    zzolVar2 = zzolVar;
                                    z12 = z10;
                                    r9 = 0;
                                } catch (Throwable th5) {
                                    th = th5;
                                    zzolVar = zzolVar2;
                                    obj2 = obj5;
                                    zzplVar4 = zzplVar3;
                                    r15 = z12 ? 1 : 0;
                                    i9 = zzolVar.zzk;
                                    while (i9 < zzolVar.zzl) {
                                    }
                                    if (obj8 != null) {
                                    }
                                    throw th;
                                }
                                if (!zzplVar3.zzk(obj8, zzovVar, 0)) {
                                    int i12 = zzolVar2.zzk;
                                    while (i12 < zzolVar2.zzl) {
                                        zzpl zzplVar5 = zzplVar3;
                                        zzolVar2.zzy(obj, zzolVar2.zzj[i12], obj8, zzplVar5, obj);
                                        i12 += z12 ? 1 : 0;
                                        obj5 = obj;
                                        zzolVar2 = zzolVar2;
                                        zzplVar3 = zzplVar5;
                                    }
                                    Object obj9 = obj5;
                                    zzplVar = zzplVar3;
                                    obj2 = obj9;
                                    break;
                                } else {
                                    zzolVar = zzolVar2;
                                    zzplVar2 = zzplVar3;
                                    zzplVar4 = zzplVar2;
                                    zzolVar2 = zzolVar;
                                }
                                break;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        zzpl zzplVar6 = zzplVar3;
                        zzolVar = zzolVar2;
                        obj3 = obj4;
                        zzplVar4 = zzplVar6;
                        obj2 = obj5;
                        z8 = z12 ? 1 : 0;
                        obj8 = obj3;
                        r15 = z8;
                        i9 = zzolVar.zzk;
                        while (i9 < zzolVar.zzl) {
                            zzolVar.zzy(obj2, zzolVar.zzj[i9], obj8, zzplVar4, obj);
                            i9 += r15;
                            zzolVar = this;
                        }
                        if (obj8 != null) {
                            zzplVar4.zzj(obj2, obj8);
                        }
                        throw th;
                    }
                } else if (zzc == Integer.MAX_VALUE) {
                    int i13 = zzolVar2.zzk;
                    while (i13 < zzolVar2.zzl) {
                        zzolVar2.zzy(obj, zzolVar2.zzj[i13], obj8, zzplVar4, obj);
                        i13 += z12 ? 1 : 0;
                        zzplVar4 = zzplVar4;
                    }
                    zzplVar = zzplVar4;
                    obj2 = obj;
                } else {
                    Object obj10 = obj;
                    zzplVar2 = zzplVar4;
                    obj4 = obj8;
                    try {
                        zznc zza5 = !zzolVar2.zzh ? r9 : zzmoVar.zza(zzolVar2.zzg, zzc);
                        if (zza5 != null) {
                            if (zzmtVar == null) {
                                try {
                                    zzmtVar = ((zzna) obj10).zzi();
                                } catch (Throwable th7) {
                                    th = th7;
                                    zzolVar = zzolVar2;
                                    obj2 = obj10;
                                    obj3 = obj4;
                                    zzplVar4 = zzplVar2;
                                    z8 = z12 ? 1 : 0;
                                    obj8 = obj3;
                                    r15 = z8;
                                    i9 = zzolVar.zzk;
                                    while (i9 < zzolVar.zzl) {
                                    }
                                    if (obj8 != null) {
                                    }
                                    throw th;
                                }
                            }
                            zznb zznbVar = zza5.zza;
                            zzpw zzpwVar = zzpw.zzn;
                            zzpw zzpwVar2 = zznbVar.zzb;
                            if (zzpwVar2 == zzpwVar) {
                                zzovVar.zzg();
                                throw r9;
                            }
                            switch (zzpwVar2.ordinal()) {
                                case 0:
                                    valueOf = Double.valueOf(zzovVar.zza());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if ((ordinal != 9 || ordinal == 10) && (zze = zzmtVar.zze(zza5.zza)) != null) {
                                        byte[] bArr = zznl.zzb;
                                        valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    }
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 1:
                                    valueOf = Float.valueOf(zzovVar.zzb());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                        break;
                                    }
                                    byte[] bArr2 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 2:
                                    valueOf = Long.valueOf(zzovVar.zzl());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr22 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 3:
                                    valueOf = Long.valueOf(zzovVar.zzo());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 4:
                                    valueOf = Integer.valueOf(zzovVar.zzg());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr2222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 5:
                                    valueOf = Long.valueOf(zzovVar.zzk());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr22222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 6:
                                    valueOf = Integer.valueOf(zzovVar.zzf());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 7:
                                    valueOf = Boolean.valueOf(zzovVar.zzN());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr2222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 8:
                                    valueOf = zzovVar.zzr();
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr22222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    Object zze4 = zzmtVar.zze(zza5.zza);
                                    if (!(zze4 instanceof zznd)) {
                                        throw r9;
                                    }
                                    zzow zzb4 = zzos.zza().zzb(zze4.getClass());
                                    if (!((zznd) zze4).zzL()) {
                                        Object zze5 = zzb4.zze();
                                        zzb4.zzg(zze5, zze4);
                                        zzmtVar.zzi(zza5.zza, zze5);
                                        zze4 = zze5;
                                    }
                                    zzovVar.zzt(zze4, zzb4, zzmoVar);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 10:
                                    Object zze6 = zzmtVar.zze(zza5.zza);
                                    if (!(zze6 instanceof zznd)) {
                                        throw r9;
                                    }
                                    zzow zzb5 = zzos.zza().zzb(zze6.getClass());
                                    if (!((zznd) zze6).zzL()) {
                                        Object zze7 = zzb5.zze();
                                        zzb5.zzg(zze7, zze6);
                                        zzmtVar.zzi(zza5.zza, zze7);
                                        zze6 = zze7;
                                    }
                                    zzovVar.zzu(zze6, zzb5, zzmoVar);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                    valueOf = zzovVar.zzp();
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr222222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 12:
                                    valueOf = Integer.valueOf(zzovVar.zzj());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr2222222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 13:
                                    throw new IllegalStateException("Shouldn't reach here.");
                                case 14:
                                    valueOf = Integer.valueOf(zzovVar.zzh());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr22222222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 15:
                                    valueOf = Long.valueOf(zzovVar.zzm());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr222222222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case 16:
                                    valueOf = Integer.valueOf(zzovVar.zzi());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr2222222222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                    valueOf = Long.valueOf(zzovVar.zzn());
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr22222222222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                                default:
                                    valueOf = r9;
                                    ordinal = zza5.zza.zzb.ordinal();
                                    if (ordinal != 9) {
                                    }
                                    byte[] bArr222222222222222 = zznl.zzb;
                                    valueOf = ((zzoi) zze).zzae().zzc((zzoi) valueOf).zzl();
                                    zzmtVar.zzi(zza5.zza, valueOf);
                                    obj8 = obj4;
                                    zzplVar4 = zzplVar2;
                                    break;
                            }
                        } else {
                            obj8 = obj4 == null ? zzplVar2.zza(obj10) : obj4;
                            try {
                                if (zzplVar2.zzk(obj8, zzovVar, 0)) {
                                    zzplVar4 = zzplVar2;
                                } else {
                                    int i14 = zzolVar2.zzk;
                                    while (i14 < zzolVar2.zzl) {
                                        zzpl zzplVar7 = zzplVar2;
                                        Object obj11 = obj10;
                                        zzolVar2.zzy(obj11, zzolVar2.zzj[i14], obj8, zzplVar7, obj);
                                        i14 += z12 ? 1 : 0;
                                        obj10 = obj11;
                                        zzplVar2 = zzplVar7;
                                    }
                                    obj2 = obj10;
                                    zzplVar4 = zzplVar2;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                obj2 = obj10;
                                r15 = z12 ? 1 : 0;
                                zzplVar4 = zzplVar2;
                                zzolVar = zzolVar2;
                                i9 = zzolVar.zzk;
                                while (i9 < zzolVar.zzl) {
                                }
                                if (obj8 != null) {
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        zzplVar3 = zzplVar2;
                        obj5 = obj10;
                        zzpl zzplVar62 = zzplVar3;
                        zzolVar = zzolVar2;
                        obj3 = obj4;
                        zzplVar4 = zzplVar62;
                        obj2 = obj5;
                        z8 = z12 ? 1 : 0;
                        obj8 = obj3;
                        r15 = z8;
                        i9 = zzolVar.zzk;
                        while (i9 < zzolVar.zzl) {
                        }
                        if (obj8 != null) {
                        }
                        throw th;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                obj2 = obj;
                zzolVar = zzolVar2;
                obj3 = obj8;
            }
        }
        if (obj8 == null) {
            zzplVar4.zzj(obj2, obj8);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzi(Object obj, byte[] bArr, int i9, int i10, zzkt zzktVar) {
        zzc(obj, bArr, i9, i10, 0, zzktVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // com.google.android.recaptcha.internal.zzow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzj(Object obj, zzpy zzpyVar) {
        Map.Entry entry;
        Iterator it;
        int[] iArr;
        int i9;
        Map.Entry entry2;
        int i10;
        int i11;
        int i12;
        zzol<T> zzolVar = this;
        if (zzolVar.zzh) {
            zzmt zzmtVar = ((zzna) obj).zzb;
            if (!zzmtVar.zza.isEmpty()) {
                Iterator zzf = zzmtVar.zzf();
                entry = (Map.Entry) zzf.next();
                it = zzf;
                iArr = zzolVar.zzc;
                Unsafe unsafe = zzb;
                int i13 = 1048575;
                int i14 = 1048575;
                i9 = 0;
                int i15 = 0;
                while (i9 < iArr.length) {
                    int zzu = zzolVar.zzu(i9);
                    int[] iArr2 = zzolVar.zzc;
                    int zzt = zzt(zzu);
                    int i16 = iArr2[i9];
                    if (zzt <= 17) {
                        int i17 = iArr2[i9 + 2];
                        int i18 = i17 & i13;
                        if (i18 != i14) {
                            i15 = i18 == i13 ? 0 : unsafe.getInt(obj, i18);
                            i14 = i18;
                        }
                        int i19 = 1 << (i17 >>> 20);
                        entry2 = entry;
                        i10 = i14;
                        i11 = i15;
                        i12 = i19;
                    } else {
                        entry2 = entry;
                        i10 = i14;
                        i11 = i15;
                        i12 = 0;
                    }
                    while (entry2 != null && ((zznb) entry2.getKey()).zza <= i16) {
                        zzolVar.zzn.zzb(zzpyVar, entry2);
                        entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    long j9 = zzu & i13;
                    switch (zzt) {
                        case 0:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzf(i16, zzps.zza(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 1:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzo(i16, zzps.zzb(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 2:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzt(i16, unsafe.getLong(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 3:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzK(i16, unsafe.getLong(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 4:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzr(i16, unsafe.getInt(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 5:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzm(i16, unsafe.getLong(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 6:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzk(i16, unsafe.getInt(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 7:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzb(i16, zzps.zzw(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 8:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzT(i16, unsafe.getObject(obj, j9), zzpyVar);
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzv(i16, unsafe.getObject(obj, j9), zzolVar.zzx(i9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 10:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzd(i16, (zzle) unsafe.getObject(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzI(i16, unsafe.getInt(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 12:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzi(i16, unsafe.getInt(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 13:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzx(i16, unsafe.getInt(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 14:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzz(i16, unsafe.getLong(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 15:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzB(i16, unsafe.getInt(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 16:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzD(i16, unsafe.getLong(obj, j9));
                            }
                            zzolVar = this;
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            if (zzolVar.zzO(obj, i9, i10, i11, i12)) {
                                zzpyVar.zzq(i16, unsafe.getObject(obj, j9), zzolVar.zzx(i9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 18:
                            zzoy.zzs(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 19:
                            zzoy.zzw(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            zzoy.zzy(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 21:
                            zzoy.zzE(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 22:
                            zzoy.zzx(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 23:
                            zzoy.zzv(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 24:
                            zzoy.zzu(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 25:
                            zzoy.zzr(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 26:
                            int i20 = zzolVar.zzc[i9];
                            List list = (List) unsafe.getObject(obj, j9);
                            int i21 = zzoy.zza;
                            if (list != null && !list.isEmpty()) {
                                zzpyVar.zzH(i20, list);
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                            break;
                        case 27:
                            int i22 = zzolVar.zzc[i9];
                            List list2 = (List) unsafe.getObject(obj, j9);
                            zzow zzx = zzolVar.zzx(i9);
                            int i23 = zzoy.zza;
                            if (list2 != null && !list2.isEmpty()) {
                                for (int i24 = 0; i24 < list2.size(); i24++) {
                                    ((zzlo) zzpyVar).zzv(i22, list2.get(i24), zzx);
                                }
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                            break;
                        case 28:
                            int i25 = zzolVar.zzc[i9];
                            List list3 = (List) unsafe.getObject(obj, j9);
                            int i26 = zzoy.zza;
                            if (list3 != null && !list3.isEmpty()) {
                                zzpyVar.zze(i25, list3);
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                            break;
                        case 29:
                            zzoy.zzD(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 30:
                            zzoy.zzt(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 31:
                            zzoy.zzz(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 32:
                            zzoy.zzA(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 33:
                            zzoy.zzB(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 34:
                            zzoy.zzC(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, false);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 35:
                            zzoy.zzs(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 36:
                            zzoy.zzw(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 37:
                            zzoy.zzy(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 38:
                            zzoy.zzE(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 39:
                            zzoy.zzx(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 40:
                            zzoy.zzv(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 41:
                            zzoy.zzu(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 42:
                            zzoy.zzr(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 43:
                            zzoy.zzD(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 44:
                            zzoy.zzt(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 45:
                            zzoy.zzz(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 46:
                            zzoy.zzA(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 47:
                            zzoy.zzB(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 48:
                            zzoy.zzC(zzolVar.zzc[i9], (List) unsafe.getObject(obj, j9), zzpyVar, true);
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 49:
                            int i27 = zzolVar.zzc[i9];
                            List list4 = (List) unsafe.getObject(obj, j9);
                            zzow zzx2 = zzolVar.zzx(i9);
                            int i28 = zzoy.zza;
                            if (list4 != null && !list4.isEmpty()) {
                                for (int i29 = 0; i29 < list4.size(); i29++) {
                                    ((zzlo) zzpyVar).zzq(i27, list4.get(i29), zzx2);
                                }
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                            break;
                        case 50:
                            if (unsafe.getObject(obj, j9) != null) {
                                throw null;
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 51:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzf(i16, zzn(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 52:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzo(i16, zzo(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 53:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzt(i16, zzv(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 54:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzK(i16, zzv(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 55:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzr(i16, zzp(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 56:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzm(i16, zzv(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 57:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzk(i16, zzp(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 58:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzb(i16, zzS(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 59:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzT(i16, unsafe.getObject(obj, j9), zzpyVar);
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzv(i16, unsafe.getObject(obj, j9), zzolVar.zzx(i9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 61:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzd(i16, (zzle) unsafe.getObject(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 62:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzI(i16, zzp(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 63:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzi(i16, zzp(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 64:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzx(i16, zzp(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 65:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzz(i16, zzv(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 66:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzB(i16, zzp(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 67:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzD(i16, zzv(obj, j9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        case 68:
                            if (zzolVar.zzR(obj, i16, i9)) {
                                zzpyVar.zzq(i16, unsafe.getObject(obj, j9), zzolVar.zzx(i9));
                            }
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                        default:
                            i9 += 3;
                            i15 = i11;
                            i13 = 1048575;
                            i14 = i10;
                            entry = entry2;
                    }
                }
                while (entry != null) {
                    zzolVar.zzn.zzb(zzpyVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                ((zznd) obj).zzc.zzl(zzpyVar);
            }
        }
        entry = null;
        it = null;
        iArr = zzolVar.zzc;
        Unsafe unsafe2 = zzb;
        int i132 = 1048575;
        int i142 = 1048575;
        i9 = 0;
        int i152 = 0;
        while (i9 < iArr.length) {
        }
        while (entry != null) {
        }
        ((zznd) obj).zzc.zzl(zzpyVar);
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzk(Object obj, Object obj2) {
        boolean zzF;
        for (int i9 = 0; i9 < this.zzc.length; i9 += 3) {
            int zzu = zzu(i9);
            long j9 = zzu & 1048575;
            switch (zzt(zzu)) {
                case 0:
                    if (zzL(obj, obj2, i9) && Double.doubleToLongBits(zzps.zza(obj, j9)) == Double.doubleToLongBits(zzps.zza(obj2, j9))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzL(obj, obj2, i9) && Float.floatToIntBits(zzps.zzb(obj, j9)) == Float.floatToIntBits(zzps.zzb(obj2, j9))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzL(obj, obj2, i9) && zzps.zzd(obj, j9) == zzps.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzL(obj, obj2, i9) && zzps.zzd(obj, j9) == zzps.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzL(obj, obj2, i9) && zzps.zzc(obj, j9) == zzps.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzL(obj, obj2, i9) && zzps.zzd(obj, j9) == zzps.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzL(obj, obj2, i9) && zzps.zzc(obj, j9) == zzps.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzL(obj, obj2, i9) && zzps.zzw(obj, j9) == zzps.zzw(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzL(obj, obj2, i9) && zzoy.zzF(zzps.zzf(obj, j9), zzps.zzf(obj2, j9))) {
                        continue;
                    }
                    return false;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (zzL(obj, obj2, i9) && zzoy.zzF(zzps.zzf(obj, j9), zzps.zzf(obj2, j9))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzL(obj, obj2, i9) && zzoy.zzF(zzps.zzf(obj, j9), zzps.zzf(obj2, j9))) {
                        continue;
                    }
                    return false;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (zzL(obj, obj2, i9) && zzps.zzc(obj, j9) == zzps.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzL(obj, obj2, i9) && zzps.zzc(obj, j9) == zzps.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzL(obj, obj2, i9) && zzps.zzc(obj, j9) == zzps.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzL(obj, obj2, i9) && zzps.zzd(obj, j9) == zzps.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzL(obj, obj2, i9) && zzps.zzc(obj, j9) == zzps.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzL(obj, obj2, i9) && zzps.zzd(obj, j9) == zzps.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (zzL(obj, obj2, i9) && zzoy.zzF(zzps.zzf(obj, j9), zzps.zzf(obj2, j9))) {
                        continue;
                    }
                    return false;
                case 18:
                case 19:
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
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
                    zzF = zzoy.zzF(zzps.zzf(obj, j9), zzps.zzf(obj2, j9));
                    break;
                case 50:
                    zzF = zzoy.zzF(zzps.zzf(obj, j9), zzps.zzf(obj2, j9));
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
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzr = zzr(i9) & 1048575;
                    if (zzps.zzc(obj, zzr) == zzps.zzc(obj2, zzr) && zzoy.zzF(zzps.zzf(obj, j9), zzps.zzf(obj2, j9))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzF) {
                return false;
            }
        }
        if (!((zznd) obj).zzc.equals(((zznd) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzna) obj).zzb.equals(((zzna) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzl(Object obj) {
        int i9;
        int i10;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i11 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i14 = iArr[i11];
            int i15 = iArr2[i14];
            int zzu = zzu(i14);
            int i16 = this.zzc[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i13) {
                if (i17 != 1048575) {
                    i12 = zzb.getInt(obj, i17);
                }
                i10 = i12;
                i9 = i17;
            } else {
                i9 = i13;
                i10 = i12;
            }
            Object obj2 = obj;
            if ((268435456 & zzu) != 0 && !zzO(obj2, i14, i9, i10, i18)) {
                return false;
            }
            int zzt = zzt(zzu);
            if (zzt != 9 && zzt != 17) {
                if (zzt != 27) {
                    if (zzt == 60 || zzt == 68) {
                        if (zzR(obj2, i15, i14) && !zzP(obj2, zzu, zzx(i14))) {
                            return false;
                        }
                    } else if (zzt != 49) {
                        if (zzt == 50 && !((zzoc) zzps.zzf(obj2, zzu & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzps.zzf(obj2, zzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzow zzx = zzx(i14);
                    for (int i19 = 0; i19 < list.size(); i19++) {
                        if (!zzx.zzl(list.get(i19))) {
                            return false;
                        }
                    }
                }
            } else if (zzO(obj2, i14, i9, i10, i18) && !zzP(obj2, zzu, zzx(i14))) {
                return false;
            }
            i11++;
            obj = obj2;
            i13 = i9;
            i12 = i10;
        }
        return !this.zzh || ((zzna) obj).zzb.zzk();
    }
}
