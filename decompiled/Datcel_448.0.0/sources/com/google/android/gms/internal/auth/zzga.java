package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.f;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import sun.misc.Unsafe;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
final class zzga<T> implements zzgi<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhj.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfx zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzfl zzk;
    private final zzgz zzl;
    private final zzem zzm;
    private final zzgc zzn;
    private final zzfs zzo;

    private zzga(int[] iArr, Object[] objArr, int i9, int i10, zzfx zzfxVar, int i11, boolean z8, int[] iArr2, int i12, int i13, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i9;
        this.zzf = i10;
        this.zzh = iArr2;
        this.zzi = i12;
        this.zzj = i13;
        this.zzn = zzgcVar;
        this.zzk = zzflVar;
        this.zzl = zzgzVar;
        this.zzm = zzemVar;
        this.zzg = zzfxVar;
        this.zzo = zzfsVar;
    }

    private final void zzA(Object obj, int i9, int i10) {
        zzhj.zzn(obj, zzl(i10) & 1048575, i9);
    }

    private final void zzB(Object obj, int i9, Object obj2) {
        zzb.putObject(obj, zzo(i9) & 1048575, obj2);
        zzz(obj, i9);
    }

    private final void zzC(Object obj, int i9, int i10, Object obj2) {
        zzb.putObject(obj, zzo(i10) & 1048575, obj2);
        zzA(obj, i9, i10);
    }

    private final boolean zzD(Object obj, Object obj2, int i9) {
        return zzE(obj, i9) == zzE(obj2, i9);
    }

    private final boolean zzE(Object obj, int i9) {
        int zzl = zzl(i9);
        long j9 = zzl & 1048575;
        if (j9 != 1048575) {
            return (zzhj.zzc(obj, j9) & (1 << (zzl >>> 20))) != 0;
        }
        int zzo = zzo(i9);
        long j10 = zzo & 1048575;
        switch (zzn(zzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzhj.zza(obj, j10)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhj.zzb(obj, j10)) != 0;
            case 2:
                return zzhj.zzd(obj, j10) != 0;
            case 3:
                return zzhj.zzd(obj, j10) != 0;
            case 4:
                return zzhj.zzc(obj, j10) != 0;
            case 5:
                return zzhj.zzd(obj, j10) != 0;
            case 6:
                return zzhj.zzc(obj, j10) != 0;
            case 7:
                return zzhj.zzt(obj, j10);
            case 8:
                Object zzf = zzhj.zzf(obj, j10);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzef) {
                    return !zzef.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return zzhj.zzf(obj, j10) != null;
            case 10:
                return !zzef.zzb.equals(zzhj.zzf(obj, j10));
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return zzhj.zzc(obj, j10) != 0;
            case 12:
                return zzhj.zzc(obj, j10) != 0;
            case 13:
                return zzhj.zzc(obj, j10) != 0;
            case 14:
                return zzhj.zzd(obj, j10) != 0;
            case 15:
                return zzhj.zzc(obj, j10) != 0;
            case 16:
                return zzhj.zzd(obj, j10) != 0;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return zzhj.zzf(obj, j10) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzF(Object obj, int i9, int i10, int i11, int i12) {
        return i10 == 1048575 ? zzE(obj, i9) : (i11 & i12) != 0;
    }

    private static boolean zzG(Object obj, int i9, zzgi zzgiVar) {
        return zzgiVar.zzi(zzhj.zzf(obj, i9 & 1048575));
    }

    private static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzev) {
            return ((zzev) obj).zzm();
        }
        return true;
    }

    private final boolean zzI(Object obj, int i9, int i10) {
        return zzhj.zzc(obj, (long) (zzl(i10) & 1048575)) == i9;
    }

    public static zzha zzc(Object obj) {
        zzev zzevVar = (zzev) obj;
        zzha zzhaVar = zzevVar.zzc;
        if (zzhaVar != zzha.zza()) {
            return zzhaVar;
        }
        zzha zzd = zzha.zzd();
        zzevVar.zzc = zzd;
        return zzd;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x025a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzga zzj(Class cls, zzfu zzfuVar, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        int i9;
        int charAt;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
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
        zzgh zzghVar;
        int i26;
        int i27;
        int i28;
        String str;
        int i29;
        int i30;
        int i31;
        int i32;
        Field zzv;
        char charAt10;
        int i33;
        int i34;
        Object obj;
        Field zzv2;
        Object obj2;
        Field zzv3;
        int i35;
        char charAt11;
        int i36;
        char charAt12;
        int i37;
        char charAt13;
        int i38;
        char charAt14;
        if (!(zzfuVar instanceof zzgh)) {
            throw null;
        }
        zzgh zzghVar2 = (zzgh) zzfuVar;
        String zzd = zzghVar2.zzd();
        int length = zzd.length();
        char c3 = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i9 = i39 + 1;
                if (zzd.charAt(i39) < 55296) {
                    break;
                }
                i39 = i9;
            }
        } else {
            i9 = 1;
        }
        int i40 = i9 + 1;
        int charAt15 = zzd.charAt(i9);
        if (charAt15 >= 55296) {
            int i41 = charAt15 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                charAt14 = zzd.charAt(i40);
                if (charAt14 < 55296) {
                    break;
                }
                i41 |= (charAt14 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            charAt15 = i41 | (charAt14 << i42);
            i40 = i38;
        }
        if (charAt15 == 0) {
            i12 = 0;
            charAt = 0;
            i11 = 0;
            i13 = 0;
            i10 = 0;
            i14 = 0;
            iArr = zza;
            i15 = 0;
        } else {
            int i43 = i40 + 1;
            int charAt16 = zzd.charAt(i40);
            if (charAt16 >= 55296) {
                int i44 = charAt16 & 8191;
                int i45 = 13;
                while (true) {
                    i23 = i43 + 1;
                    charAt9 = zzd.charAt(i43);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i44 |= (charAt9 & 8191) << i45;
                    i45 += 13;
                    i43 = i23;
                }
                charAt16 = i44 | (charAt9 << i45);
                i43 = i23;
            }
            int i46 = i43 + 1;
            int charAt17 = zzd.charAt(i43);
            if (charAt17 >= 55296) {
                int i47 = charAt17 & 8191;
                int i48 = 13;
                while (true) {
                    i22 = i46 + 1;
                    charAt8 = zzd.charAt(i46);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i47 |= (charAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i22;
                }
                charAt17 = i47 | (charAt8 << i48);
                i46 = i22;
            }
            int i49 = i46 + 1;
            int charAt18 = zzd.charAt(i46);
            if (charAt18 >= 55296) {
                int i50 = charAt18 & 8191;
                int i51 = 13;
                while (true) {
                    i21 = i49 + 1;
                    charAt7 = zzd.charAt(i49);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i50 |= (charAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i21;
                }
                charAt18 = i50 | (charAt7 << i51);
                i49 = i21;
            }
            int i52 = i49 + 1;
            int charAt19 = zzd.charAt(i49);
            if (charAt19 >= 55296) {
                int i53 = charAt19 & 8191;
                int i54 = 13;
                while (true) {
                    i20 = i52 + 1;
                    charAt6 = zzd.charAt(i52);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i53 |= (charAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i20;
                }
                charAt19 = i53 | (charAt6 << i54);
                i52 = i20;
            }
            int i55 = i52 + 1;
            charAt = zzd.charAt(i52);
            if (charAt >= 55296) {
                int i56 = charAt & 8191;
                int i57 = 13;
                while (true) {
                    i19 = i55 + 1;
                    charAt5 = zzd.charAt(i55);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i56 |= (charAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i19;
                }
                charAt = i56 | (charAt5 << i57);
                i55 = i19;
            }
            int i58 = i55 + 1;
            int charAt20 = zzd.charAt(i55);
            if (charAt20 >= 55296) {
                int i59 = charAt20 & 8191;
                int i60 = 13;
                while (true) {
                    i18 = i58 + 1;
                    charAt4 = zzd.charAt(i58);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i59 |= (charAt4 & 8191) << i60;
                    i60 += 13;
                    i58 = i18;
                }
                charAt20 = i59 | (charAt4 << i60);
                i58 = i18;
            }
            int i61 = i58 + 1;
            int charAt21 = zzd.charAt(i58);
            if (charAt21 >= 55296) {
                int i62 = charAt21 & 8191;
                int i63 = 13;
                while (true) {
                    i17 = i61 + 1;
                    charAt3 = zzd.charAt(i61);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i62 |= (charAt3 & 8191) << i63;
                    i63 += 13;
                    i61 = i17;
                }
                charAt21 = i62 | (charAt3 << i63);
                i61 = i17;
            }
            int i64 = i61 + 1;
            int charAt22 = zzd.charAt(i61);
            if (charAt22 >= 55296) {
                int i65 = charAt22 & 8191;
                int i66 = 13;
                while (true) {
                    i16 = i64 + 1;
                    charAt2 = zzd.charAt(i64);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i65 |= (charAt2 & 8191) << i66;
                    i66 += 13;
                    i64 = i16;
                }
                charAt22 = i65 | (charAt2 << i66);
                i64 = i16;
            }
            i10 = charAt16 + charAt16 + charAt17;
            int[] iArr2 = new int[charAt22 + charAt20 + charAt21];
            int i67 = charAt20;
            i11 = charAt18;
            i12 = i67;
            iArr = iArr2;
            i13 = charAt19;
            i14 = charAt22;
            i15 = charAt16;
            i40 = i64;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzghVar2.zze();
        Class<?> cls2 = zzghVar2.zza().getClass();
        int i68 = i14 + i12;
        int i69 = charAt + charAt;
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr = new Object[i69];
        int i70 = 0;
        int i71 = 0;
        int i72 = i14;
        int i73 = i68;
        while (i40 < length) {
            int i74 = i40 + 1;
            int charAt23 = zzd.charAt(i40);
            if (charAt23 >= c3) {
                int i75 = charAt23 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i37 = i76 + 1;
                    charAt13 = zzd.charAt(i76);
                    if (charAt13 < c3) {
                        break;
                    }
                    i75 |= (charAt13 & 8191) << i77;
                    i77 += 13;
                    i76 = i37;
                }
                charAt23 = i75 | (charAt13 << i77);
                i24 = i37;
            } else {
                i24 = i74;
            }
            int i78 = i24 + 1;
            int charAt24 = zzd.charAt(i24);
            if (charAt24 >= c3) {
                int i79 = charAt24 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i36 = i80 + 1;
                    charAt12 = zzd.charAt(i80);
                    if (charAt12 < c3) {
                        break;
                    }
                    i79 |= (charAt12 & 8191) << i81;
                    i81 += 13;
                    i80 = i36;
                }
                charAt24 = i79 | (charAt12 << i81);
                i25 = i36;
            } else {
                i25 = i78;
            }
            if ((charAt24 & 1024) != 0) {
                iArr[i70] = i71;
                i70++;
            }
            int i82 = charAt24 & 255;
            if (i82 >= 51) {
                int i83 = i25 + 1;
                int charAt25 = zzd.charAt(i25);
                zzghVar = zzghVar2;
                char c9 = 55296;
                if (charAt25 >= 55296) {
                    int i84 = charAt25 & 8191;
                    int i85 = 13;
                    while (true) {
                        i35 = i83 + 1;
                        charAt11 = zzd.charAt(i83);
                        if (charAt11 < c9) {
                            break;
                        }
                        i84 |= (charAt11 & 8191) << i85;
                        i85 += 13;
                        i83 = i35;
                        c9 = 55296;
                    }
                    charAt25 = i84 | (charAt11 << i85);
                    i83 = i35;
                }
                int i86 = i82 - 51;
                i26 = length;
                if (i86 == 9 || i86 == 17) {
                    int i87 = i71 / 3;
                    i34 = i10 + 1;
                    objArr[i87 + i87 + 1] = zze[i10];
                } else {
                    if (i86 == 12 && (zzghVar.zzc() == 1 || (charAt24 & 2048) != 0)) {
                        int i88 = i71 / 3;
                        i34 = i10 + 1;
                        objArr[i88 + i88 + 1] = zze[i10];
                    }
                    int i89 = charAt25 + charAt25;
                    obj = zze[i89];
                    if (obj instanceof Field) {
                        zzv2 = zzv(cls2, (String) obj);
                        zze[i89] = zzv2;
                    } else {
                        zzv2 = (Field) obj;
                    }
                    i27 = charAt23;
                    int i90 = i83;
                    i31 = (int) unsafe.objectFieldOffset(zzv2);
                    int i91 = i89 + 1;
                    obj2 = zze[i91];
                    if (obj2 instanceof Field) {
                        zzv3 = zzv(cls2, (String) obj2);
                        zze[i91] = zzv3;
                    } else {
                        zzv3 = (Field) obj2;
                    }
                    i32 = (int) unsafe.objectFieldOffset(zzv3);
                    str = zzd;
                    i29 = i90;
                    i30 = 0;
                }
                i10 = i34;
                int i892 = charAt25 + charAt25;
                obj = zze[i892];
                if (obj instanceof Field) {
                }
                i27 = charAt23;
                int i902 = i83;
                i31 = (int) unsafe.objectFieldOffset(zzv2);
                int i912 = i892 + 1;
                obj2 = zze[i912];
                if (obj2 instanceof Field) {
                }
                i32 = (int) unsafe.objectFieldOffset(zzv3);
                str = zzd;
                i29 = i902;
                i30 = 0;
            } else {
                zzghVar = zzghVar2;
                i26 = length;
                i27 = charAt23;
                int i92 = i10 + 1;
                Field zzv4 = zzv(cls2, (String) zze[i10]);
                if (i82 == 9 || i82 == 17) {
                    i28 = i92;
                    int i93 = i71 / 3;
                    objArr[i93 + i93 + 1] = zzv4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        int i94 = i71 / 3;
                        i33 = i10 + 2;
                        objArr[i94 + i94 + 1] = zze[i92];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i28 = i92;
                        if (zzghVar.zzc() == 1 || (charAt24 & 2048) != 0) {
                            int i95 = i71 / 3;
                            i33 = i10 + 2;
                            objArr[i95 + i95 + 1] = zze[i28];
                        }
                    } else if (i82 == 50) {
                        int i96 = i72 + 1;
                        iArr[i72] = i71;
                        int i97 = i71 / 3;
                        i28 = i10 + 2;
                        int i98 = i97 + i97;
                        objArr[i98] = zze[i92];
                        if ((charAt24 & 2048) != 0) {
                            objArr[i98 + 1] = zze[i28];
                            i28 = i10 + 3;
                        }
                        i72 = i96;
                    } else {
                        i28 = i92;
                    }
                    i28 = i33;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(zzv4);
                int i99 = 1048575;
                if ((charAt24 & 4096) == 0 || i82 > 17) {
                    str = zzd;
                    i29 = i25;
                    i30 = 0;
                } else {
                    int i100 = i25 + 1;
                    int charAt26 = zzd.charAt(i25);
                    if (charAt26 >= 55296) {
                        int i101 = charAt26 & 8191;
                        int i102 = 13;
                        while (true) {
                            i29 = i100 + 1;
                            charAt10 = zzd.charAt(i100);
                            if (charAt10 < 55296) {
                                break;
                            }
                            i101 |= (charAt10 & 8191) << i102;
                            i102 += 13;
                            i100 = i29;
                        }
                        charAt26 = i101 | (charAt10 << i102);
                    } else {
                        i29 = i100;
                    }
                    int i103 = (charAt26 / 32) + i15 + i15;
                    Object obj3 = zze[i103];
                    if (obj3 instanceof Field) {
                        zzv = (Field) obj3;
                    } else {
                        zzv = zzv(cls2, (String) obj3);
                        zze[i103] = zzv;
                    }
                    str = zzd;
                    i30 = charAt26 % 32;
                    i99 = (int) unsafe.objectFieldOffset(zzv);
                }
                if (i82 >= 18 && i82 <= 49) {
                    iArr[i73] = objectFieldOffset;
                    i73++;
                }
                i31 = objectFieldOffset;
                i32 = i99;
                i10 = i28;
            }
            int i104 = i71 + 1;
            iArr3[i71] = i27;
            int i105 = i71 + 2;
            iArr3[i104] = ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i82 << 20) | i31;
            i71 += 3;
            iArr3[i105] = (i30 << 20) | i32;
            i40 = i29;
            zzghVar2 = zzghVar;
            zzd = str;
            length = i26;
            c3 = 55296;
        }
        zzgh zzghVar3 = zzghVar2;
        return new zzga(iArr3, objArr, i11, i13, zzghVar3.zza(), zzghVar3.zzc(), false, iArr, i14, i68, zzgcVar, zzflVar, zzgzVar, zzemVar, zzfsVar);
    }

    private static int zzk(Object obj, long j9) {
        return ((Integer) zzhj.zzf(obj, j9)).intValue();
    }

    private final int zzl(int i9) {
        return this.zzc[i9 + 2];
    }

    private final int zzm(int i9, int i10) {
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

    private static int zzn(int i9) {
        return (i9 >>> 20) & 255;
    }

    private final int zzo(int i9) {
        return this.zzc[i9 + 1];
    }

    private static long zzp(Object obj, long j9) {
        return ((Long) zzhj.zzf(obj, j9)).longValue();
    }

    private final zzey zzq(int i9) {
        int i10 = i9 / 3;
        return (zzey) this.zzd[i10 + i10 + 1];
    }

    private final zzgi zzr(int i9) {
        int i10 = i9 / 3;
        int i11 = i10 + i10;
        zzgi zzgiVar = (zzgi) this.zzd[i11];
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi zzb2 = zzgf.zza().zzb((Class) this.zzd[i11 + 1]);
        this.zzd[i11] = zzb2;
        return zzb2;
    }

    private final Object zzs(int i9) {
        int i10 = i9 / 3;
        return this.zzd[i10 + i10];
    }

    private final Object zzt(Object obj, int i9) {
        zzgi zzr = zzr(i9);
        int zzo = zzo(i9) & 1048575;
        if (!zzE(obj, i9)) {
            return zzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo);
        if (zzH(object)) {
            return object;
        }
        Object zzd = zzr.zzd();
        if (object != null) {
            zzr.zzf(zzd, object);
        }
        return zzd;
    }

    private final Object zzu(Object obj, int i9, int i10) {
        zzgi zzr = zzr(i10);
        if (!zzI(obj, i9, i10)) {
            return zzr.zzd();
        }
        Object object = zzb.getObject(obj, zzo(i10) & 1048575);
        if (zzH(object)) {
            return object;
        }
        Object zzd = zzr.zzd();
        if (object != null) {
            zzr.zzf(zzd, object);
        }
        return zzd;
    }

    private static Field zzv(Class cls, String str) {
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

    private static void zzw(Object obj) {
        if (!zzH(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzx(Object obj, Object obj2, int i9) {
        if (zzE(obj2, i9)) {
            int zzo = zzo(i9) & 1048575;
            Unsafe unsafe = zzb;
            long j9 = zzo;
            Object object = unsafe.getObject(obj2, j9);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i9] + " is present but null: " + obj2.toString());
            }
            zzgi zzr = zzr(i9);
            if (!zzE(obj, i9)) {
                if (zzH(object)) {
                    Object zzd = zzr.zzd();
                    zzr.zzf(zzd, object);
                    unsafe.putObject(obj, j9, zzd);
                } else {
                    unsafe.putObject(obj, j9, object);
                }
                zzz(obj, i9);
                return;
            }
            Object object2 = unsafe.getObject(obj, j9);
            if (!zzH(object2)) {
                Object zzd2 = zzr.zzd();
                zzr.zzf(zzd2, object2);
                unsafe.putObject(obj, j9, zzd2);
                object2 = zzd2;
            }
            zzr.zzf(object2, object);
        }
    }

    private final void zzy(Object obj, Object obj2, int i9) {
        int i10 = this.zzc[i9];
        if (zzI(obj2, i10, i9)) {
            int zzo = zzo(i9) & 1048575;
            Unsafe unsafe = zzb;
            long j9 = zzo;
            Object object = unsafe.getObject(obj2, j9);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i9] + " is present but null: " + obj2.toString());
            }
            zzgi zzr = zzr(i9);
            if (!zzI(obj, i10, i9)) {
                if (zzH(object)) {
                    Object zzd = zzr.zzd();
                    zzr.zzf(zzd, object);
                    unsafe.putObject(obj, j9, zzd);
                } else {
                    unsafe.putObject(obj, j9, object);
                }
                zzA(obj, i10, i9);
                return;
            }
            Object object2 = unsafe.getObject(obj, j9);
            if (!zzH(object2)) {
                Object zzd2 = zzr.zzd();
                zzr.zzf(zzd2, object2);
                unsafe.putObject(obj, j9, zzd2);
                object2 = zzd2;
            }
            zzr.zzf(object2, object);
        }
    }

    private final void zzz(Object obj, int i9) {
        int zzl = zzl(i9);
        long j9 = 1048575 & zzl;
        if (j9 == 1048575) {
            return;
        }
        zzhj.zzn(obj, j9, (1 << (zzl >>> 20)) | zzhj.zzc(obj, j9));
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final int zza(Object obj) {
        int i9;
        long doubleToLongBits;
        int i10;
        int floatToIntBits;
        int zzc;
        int length = this.zzc.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int zzo = zzo(i12);
            int i13 = this.zzc[i12];
            long j9 = 1048575 & zzo;
            int i14 = 37;
            switch (zzn(zzo)) {
                case 0:
                    i9 = i11 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zzhj.zza(obj, j9));
                    byte[] bArr = zzfa.zzd;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i11 = i9 + zzc;
                    break;
                case 1:
                    i10 = i11 * 53;
                    floatToIntBits = Float.floatToIntBits(zzhj.zzb(obj, j9));
                    i11 = floatToIntBits + i10;
                    break;
                case 2:
                    i9 = i11 * 53;
                    doubleToLongBits = zzhj.zzd(obj, j9);
                    byte[] bArr2 = zzfa.zzd;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i11 = i9 + zzc;
                    break;
                case 3:
                    i9 = i11 * 53;
                    doubleToLongBits = zzhj.zzd(obj, j9);
                    byte[] bArr3 = zzfa.zzd;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i11 = i9 + zzc;
                    break;
                case 4:
                    i9 = i11 * 53;
                    zzc = zzhj.zzc(obj, j9);
                    i11 = i9 + zzc;
                    break;
                case 5:
                    i9 = i11 * 53;
                    doubleToLongBits = zzhj.zzd(obj, j9);
                    byte[] bArr4 = zzfa.zzd;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i11 = i9 + zzc;
                    break;
                case 6:
                    i9 = i11 * 53;
                    zzc = zzhj.zzc(obj, j9);
                    i11 = i9 + zzc;
                    break;
                case 7:
                    i10 = i11 * 53;
                    floatToIntBits = zzfa.zza(zzhj.zzt(obj, j9));
                    i11 = floatToIntBits + i10;
                    break;
                case 8:
                    i10 = i11 * 53;
                    floatToIntBits = ((String) zzhj.zzf(obj, j9)).hashCode();
                    i11 = floatToIntBits + i10;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    Object zzf = zzhj.zzf(obj, j9);
                    if (zzf != null) {
                        i14 = zzf.hashCode();
                    }
                    i11 = (i11 * 53) + i14;
                    break;
                case 10:
                    i10 = i11 * 53;
                    floatToIntBits = zzhj.zzf(obj, j9).hashCode();
                    i11 = floatToIntBits + i10;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    i9 = i11 * 53;
                    zzc = zzhj.zzc(obj, j9);
                    i11 = i9 + zzc;
                    break;
                case 12:
                    i9 = i11 * 53;
                    zzc = zzhj.zzc(obj, j9);
                    i11 = i9 + zzc;
                    break;
                case 13:
                    i9 = i11 * 53;
                    zzc = zzhj.zzc(obj, j9);
                    i11 = i9 + zzc;
                    break;
                case 14:
                    i9 = i11 * 53;
                    doubleToLongBits = zzhj.zzd(obj, j9);
                    byte[] bArr5 = zzfa.zzd;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i11 = i9 + zzc;
                    break;
                case 15:
                    i9 = i11 * 53;
                    zzc = zzhj.zzc(obj, j9);
                    i11 = i9 + zzc;
                    break;
                case 16:
                    i9 = i11 * 53;
                    doubleToLongBits = zzhj.zzd(obj, j9);
                    byte[] bArr6 = zzfa.zzd;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i11 = i9 + zzc;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    Object zzf2 = zzhj.zzf(obj, j9);
                    if (zzf2 != null) {
                        i14 = zzf2.hashCode();
                    }
                    i11 = (i11 * 53) + i14;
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
                    i10 = i11 * 53;
                    floatToIntBits = zzhj.zzf(obj, j9).hashCode();
                    i11 = floatToIntBits + i10;
                    break;
                case 50:
                    i10 = i11 * 53;
                    floatToIntBits = zzhj.zzf(obj, j9).hashCode();
                    i11 = floatToIntBits + i10;
                    break;
                case 51:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) zzhj.zzf(obj, j9)).doubleValue());
                        byte[] bArr7 = zzfa.zzd;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzI(obj, i13, i12)) {
                        i10 = i11 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) zzhj.zzf(obj, j9)).floatValue());
                        i11 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        doubleToLongBits = zzp(obj, j9);
                        byte[] bArr8 = zzfa.zzd;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        doubleToLongBits = zzp(obj, j9);
                        byte[] bArr9 = zzfa.zzd;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        zzc = zzk(obj, j9);
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        doubleToLongBits = zzp(obj, j9);
                        byte[] bArr10 = zzfa.zzd;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        zzc = zzk(obj, j9);
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzI(obj, i13, i12)) {
                        i10 = i11 * 53;
                        floatToIntBits = zzfa.zza(((Boolean) zzhj.zzf(obj, j9)).booleanValue());
                        i11 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzI(obj, i13, i12)) {
                        i10 = i11 * 53;
                        floatToIntBits = ((String) zzhj.zzf(obj, j9)).hashCode();
                        i11 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (zzI(obj, i13, i12)) {
                        i10 = i11 * 53;
                        floatToIntBits = zzhj.zzf(obj, j9).hashCode();
                        i11 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzI(obj, i13, i12)) {
                        i10 = i11 * 53;
                        floatToIntBits = zzhj.zzf(obj, j9).hashCode();
                        i11 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        zzc = zzk(obj, j9);
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        zzc = zzk(obj, j9);
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        zzc = zzk(obj, j9);
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        doubleToLongBits = zzp(obj, j9);
                        byte[] bArr11 = zzfa.zzd;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        zzc = zzk(obj, j9);
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzI(obj, i13, i12)) {
                        i9 = i11 * 53;
                        doubleToLongBits = zzp(obj, j9);
                        byte[] bArr12 = zzfa.zzd;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i11 = i9 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzI(obj, i13, i12)) {
                        i10 = i11 * 53;
                        floatToIntBits = zzhj.zzf(obj, j9).hashCode();
                        i11 = floatToIntBits + i10;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this.zzl.zzb(obj).hashCode() + (i11 * 53);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zzb(java.lang.Object r37, byte[] r38, int r39, int r40, int r41, com.google.android.gms.internal.auth.zzdt r42) {
        /*
            Method dump skipped, instructions count: 3818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzga.zzb(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.auth.zzdt):int");
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final Object zzd() {
        return ((zzev) this.zzg).zzc();
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zze(Object obj) {
        if (zzH(obj)) {
            if (obj instanceof zzev) {
                zzev zzevVar = (zzev) obj;
                zzevVar.zzl(f.API_PRIORITY_OTHER);
                zzevVar.zza = 0;
                zzevVar.zzj();
            }
            int length = this.zzc.length;
            for (int i9 = 0; i9 < length; i9 += 3) {
                int zzo = zzo(i9);
                int i10 = 1048575 & zzo;
                int zzn = zzn(zzo);
                long j9 = i10;
                if (zzn != 9) {
                    if (zzn != 60 && zzn != 68) {
                        switch (zzn) {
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
                                this.zzk.zza(obj, j9);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j9);
                                if (object != null) {
                                    ((zzfr) object).zzc();
                                    unsafe.putObject(obj, j9, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzI(obj, this.zzc[i9], i9)) {
                        zzr(i9).zze(zzb.getObject(obj, j9));
                    }
                }
                if (zzE(obj, i9)) {
                    zzr(i9).zze(zzb.getObject(obj, j9));
                }
            }
            this.zzl.zze(obj);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzf(Object obj, Object obj2) {
        zzw(obj);
        obj2.getClass();
        for (int i9 = 0; i9 < this.zzc.length; i9 += 3) {
            int zzo = zzo(i9);
            int i10 = this.zzc[i9];
            long j9 = 1048575 & zzo;
            switch (zzn(zzo)) {
                case 0:
                    if (zzE(obj2, i9)) {
                        zzhj.zzl(obj, j9, zzhj.zza(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzE(obj2, i9)) {
                        zzhj.zzm(obj, j9, zzhj.zzb(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzE(obj2, i9)) {
                        zzhj.zzo(obj, j9, zzhj.zzd(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzE(obj2, i9)) {
                        zzhj.zzo(obj, j9, zzhj.zzd(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzE(obj2, i9)) {
                        zzhj.zzn(obj, j9, zzhj.zzc(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzE(obj2, i9)) {
                        zzhj.zzo(obj, j9, zzhj.zzd(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzE(obj2, i9)) {
                        zzhj.zzn(obj, j9, zzhj.zzc(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzE(obj2, i9)) {
                        zzhj.zzk(obj, j9, zzhj.zzt(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzE(obj2, i9)) {
                        zzhj.zzp(obj, j9, zzhj.zzf(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    zzx(obj, obj2, i9);
                    break;
                case 10:
                    if (zzE(obj2, i9)) {
                        zzhj.zzp(obj, j9, zzhj.zzf(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (zzE(obj2, i9)) {
                        zzhj.zzn(obj, j9, zzhj.zzc(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzE(obj2, i9)) {
                        zzhj.zzn(obj, j9, zzhj.zzc(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzE(obj2, i9)) {
                        zzhj.zzn(obj, j9, zzhj.zzc(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzE(obj2, i9)) {
                        zzhj.zzo(obj, j9, zzhj.zzd(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzE(obj2, i9)) {
                        zzhj.zzn(obj, j9, zzhj.zzc(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzE(obj2, i9)) {
                        zzhj.zzo(obj, j9, zzhj.zzd(obj2, j9));
                        zzz(obj, i9);
                        break;
                    } else {
                        break;
                    }
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    zzx(obj, obj2, i9);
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
                    this.zzk.zzb(obj, obj2, j9);
                    break;
                case 50:
                    int i11 = zzgk.zza;
                    zzhj.zzp(obj, j9, zzfs.zza(zzhj.zzf(obj, j9), zzhj.zzf(obj2, j9)));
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
                    if (zzI(obj2, i10, i9)) {
                        zzhj.zzp(obj, j9, zzhj.zzf(obj2, j9));
                        zzA(obj, i10, i9);
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    zzy(obj, obj2, i9);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzI(obj2, i10, i9)) {
                        zzhj.zzp(obj, j9, zzhj.zzf(obj2, j9));
                        zzA(obj, i10, i9);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzy(obj, obj2, i9);
                    break;
            }
        }
        zzgk.zzd(this.zzl, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzg(Object obj, byte[] bArr, int i9, int i10, zzdt zzdtVar) {
        zzb(obj, bArr, i9, i10, 0, zzdtVar);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzh(Object obj, Object obj2) {
        boolean zzf;
        int length = this.zzc.length;
        for (int i9 = 0; i9 < length; i9 += 3) {
            int zzo = zzo(i9);
            long j9 = zzo & 1048575;
            switch (zzn(zzo)) {
                case 0:
                    if (zzD(obj, obj2, i9) && Double.doubleToLongBits(zzhj.zza(obj, j9)) == Double.doubleToLongBits(zzhj.zza(obj2, j9))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzD(obj, obj2, i9) && Float.floatToIntBits(zzhj.zzb(obj, j9)) == Float.floatToIntBits(zzhj.zzb(obj2, j9))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzD(obj, obj2, i9) && zzhj.zzd(obj, j9) == zzhj.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzD(obj, obj2, i9) && zzhj.zzd(obj, j9) == zzhj.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzD(obj, obj2, i9) && zzhj.zzc(obj, j9) == zzhj.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzD(obj, obj2, i9) && zzhj.zzd(obj, j9) == zzhj.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzD(obj, obj2, i9) && zzhj.zzc(obj, j9) == zzhj.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzD(obj, obj2, i9) && zzhj.zzt(obj, j9) == zzhj.zzt(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzD(obj, obj2, i9) && zzgk.zzf(zzhj.zzf(obj, j9), zzhj.zzf(obj2, j9))) {
                        continue;
                    }
                    return false;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (zzD(obj, obj2, i9) && zzgk.zzf(zzhj.zzf(obj, j9), zzhj.zzf(obj2, j9))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzD(obj, obj2, i9) && zzgk.zzf(zzhj.zzf(obj, j9), zzhj.zzf(obj2, j9))) {
                        continue;
                    }
                    return false;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (zzD(obj, obj2, i9) && zzhj.zzc(obj, j9) == zzhj.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzD(obj, obj2, i9) && zzhj.zzc(obj, j9) == zzhj.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzD(obj, obj2, i9) && zzhj.zzc(obj, j9) == zzhj.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzD(obj, obj2, i9) && zzhj.zzd(obj, j9) == zzhj.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzD(obj, obj2, i9) && zzhj.zzc(obj, j9) == zzhj.zzc(obj2, j9)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzD(obj, obj2, i9) && zzhj.zzd(obj, j9) == zzhj.zzd(obj2, j9)) {
                        continue;
                    }
                    return false;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (zzD(obj, obj2, i9) && zzgk.zzf(zzhj.zzf(obj, j9), zzhj.zzf(obj2, j9))) {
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
                    zzf = zzgk.zzf(zzhj.zzf(obj, j9), zzhj.zzf(obj2, j9));
                    break;
                case 50:
                    zzf = zzgk.zzf(zzhj.zzf(obj, j9), zzhj.zzf(obj2, j9));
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
                    long zzl = zzl(i9) & 1048575;
                    if (zzhj.zzc(obj, zzl) == zzhj.zzc(obj2, zzl) && zzgk.zzf(zzhj.zzf(obj, j9), zzhj.zzf(obj2, j9))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzf) {
                return false;
            }
        }
        return this.zzl.zzb(obj).equals(this.zzl.zzb(obj2));
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzi(Object obj) {
        int i9;
        int i10;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i11 < this.zzi) {
            int i14 = this.zzh[i11];
            int i15 = this.zzc[i14];
            int zzo = zzo(i14);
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
            if ((268435456 & zzo) != 0 && !zzF(obj2, i14, i9, i10, i18)) {
                return false;
            }
            int zzn = zzn(zzo);
            if (zzn != 9 && zzn != 17) {
                if (zzn != 27) {
                    if (zzn == 60 || zzn == 68) {
                        if (zzI(obj2, i15, i14) && !zzG(obj2, zzo, zzr(i14))) {
                            return false;
                        }
                    } else if (zzn != 49) {
                        if (zzn == 50 && !((zzfr) zzhj.zzf(obj2, zzo & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzhj.zzf(obj2, zzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgi zzr = zzr(i14);
                    for (int i19 = 0; i19 < list.size(); i19++) {
                        if (!zzr.zzi(list.get(i19))) {
                            return false;
                        }
                    }
                }
            } else if (zzF(obj2, i14, i9, i10, i18) && !zzG(obj2, zzo, zzr(i14))) {
                return false;
            }
            i11++;
            obj = obj2;
            i13 = i9;
            i12 = i10;
        }
        return true;
    }
}
