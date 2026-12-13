package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* loaded from: classes3.dex */
final class zzfp<T> implements zzge<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzgz.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfm zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzgs zzl;
    private final zzdt zzm;

    private zzfp(int[] iArr, Object[] objArr, int i, int i2, zzfm zzfmVar, boolean z, int[] iArr2, int i3, int i4, zzfs zzfsVar, zzez zzezVar, zzgs zzgsVar, zzdt zzdtVar, zzfh zzfhVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzdtVar != null && (zzfmVar instanceof zzed)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzgsVar;
        this.zzm = zzdtVar;
        this.zzg = zzfmVar;
    }

    private static void zzA(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        if (zzI(obj2, i)) {
            int zzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzge zzv = zzv(i);
            if (!zzI(obj, i)) {
                if (zzL(object)) {
                    Object zze = zzv.zze();
                    zzv.zzg(zze, object);
                    unsafe.putObject(obj, j, zze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object zze2 = zzv.zze();
                zzv.zzg(zze2, object2);
                unsafe.putObject(obj, j, zze2);
                object2 = zze2;
            }
            zzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzM(obj2, i2, i)) {
            int zzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzge zzv = zzv(i);
            if (!zzM(obj, i2, i)) {
                if (zzL(object)) {
                    Object zze = zzv.zze();
                    zzv.zzg(zze, object);
                    unsafe.putObject(obj, j, zze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzE(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object zze2 = zzv.zze();
                zzv.zzg(zze2, object2);
                unsafe.putObject(obj, j, zze2);
                object2 = zze2;
            }
            zzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i) {
        int zzp = zzp(i);
        long j = 1048575 & zzp;
        if (j == 1048575) {
            return;
        }
        zzgz.zzq(obj, j, (1 << (zzp >>> 20)) | zzgz.zzc(obj, j));
    }

    private final void zzE(Object obj, int i, int i2) {
        zzgz.zzq(obj, zzp(i2) & 1048575, i);
    }

    private final void zzF(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzs(i) & 1048575, obj2);
        zzD(obj, i);
    }

    private final void zzG(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzs(i2) & 1048575, obj2);
        zzE(obj, i, i2);
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzI(obj, i) == zzI(obj2, i);
    }

    private final boolean zzI(Object obj, int i) {
        int zzp = zzp(i);
        long j = zzp & 1048575;
        if (j != 1048575) {
            return (zzgz.zzc(obj, j) & (1 << (zzp >>> 20))) != 0;
        }
        int zzs = zzs(i);
        long j2 = zzs & 1048575;
        switch (zzr(zzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzgz.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzgz.zzb(obj, j2)) != 0;
            case 2:
                return zzgz.zzd(obj, j2) != 0;
            case 3:
                return zzgz.zzd(obj, j2) != 0;
            case 4:
                return zzgz.zzc(obj, j2) != 0;
            case 5:
                return zzgz.zzd(obj, j2) != 0;
            case 6:
                return zzgz.zzc(obj, j2) != 0;
            case 7:
                return zzgz.zzw(obj, j2);
            case 8:
                Object zzf = zzgz.zzf(obj, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzdf) {
                    return !zzdf.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzgz.zzf(obj, j2) != null;
            case 10:
                return !zzdf.zzb.equals(zzgz.zzf(obj, j2));
            case 11:
                return zzgz.zzc(obj, j2) != 0;
            case 12:
                return zzgz.zzc(obj, j2) != 0;
            case 13:
                return zzgz.zzc(obj, j2) != 0;
            case 14:
                return zzgz.zzd(obj, j2) != 0;
            case 15:
                return zzgz.zzc(obj, j2) != 0;
            case 16:
                return zzgz.zzd(obj, j2) != 0;
            case 17:
                return zzgz.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzJ(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzI(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzK(Object obj, int i, zzge zzgeVar) {
        return zzgeVar.zzk(zzgz.zzf(obj, i & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzeh) {
            return ((zzeh) obj).zzY();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzgz.zzc(obj, (long) (zzp(i2) & 1048575)) == i;
    }

    private static boolean zzN(Object obj, long j) {
        return ((Boolean) zzgz.zzf(obj, j)).booleanValue();
    }

    private static final void zzO(int i, Object obj, zzhh zzhhVar) throws IOException {
        if (obj instanceof String) {
            zzhhVar.zzG(i, (String) obj);
        } else {
            zzhhVar.zzd(i, (zzdf) obj);
        }
    }

    static zzgt zzd(Object obj) {
        zzeh zzehVar = (zzeh) obj;
        zzgt zzgtVar = zzehVar.zzc;
        if (zzgtVar != zzgt.zzc()) {
            return zzgtVar;
        }
        zzgt zzf = zzgt.zzf();
        zzehVar.zzc = zzf;
        return zzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static zzfp zzl(Class cls, zzfj zzfjVar, zzfs zzfsVar, zzez zzezVar, zzgs zzgsVar, zzdt zzdtVar, zzfh zzfhVar) {
        int i;
        int charAt;
        int charAt2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        char charAt3;
        int i8;
        char charAt4;
        int i9;
        char charAt5;
        int i10;
        char charAt6;
        int i11;
        char charAt7;
        int i12;
        char charAt8;
        int i13;
        char charAt9;
        int i14;
        char charAt10;
        int i15;
        int i16;
        int i17;
        int i18;
        zzfw zzfwVar;
        String str;
        int objectFieldOffset;
        int i19;
        Class<?> cls2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Field zzz;
        int i26;
        char charAt11;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field zzz2;
        Object obj2;
        Field zzz3;
        int i31;
        char charAt12;
        int i32;
        char charAt13;
        int i33;
        char charAt14;
        int i34;
        char charAt15;
        if (!(zzfjVar instanceof zzfw)) {
            throw null;
        }
        zzfw zzfwVar2 = (zzfw) zzfjVar;
        String zzd = zzfwVar2.zzd();
        int length = zzd.length();
        char c = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i = i35 + 1;
                if (zzd.charAt(i35) < 55296) {
                    break;
                }
                i35 = i;
            }
        } else {
            i = 1;
        }
        int i36 = i + 1;
        int charAt16 = zzd.charAt(i);
        if (charAt16 >= 55296) {
            int i37 = charAt16 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                charAt15 = zzd.charAt(i36);
                if (charAt15 < 55296) {
                    break;
                }
                i37 |= (charAt15 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            charAt16 = i37 | (charAt15 << i38);
            i36 = i34;
        }
        if (charAt16 == 0) {
            iArr = zza;
            i6 = 0;
            i4 = 0;
            charAt = 0;
            charAt2 = 0;
            i2 = 0;
            i5 = 0;
            i3 = 0;
        } else {
            int i39 = i36 + 1;
            int charAt17 = zzd.charAt(i36);
            if (charAt17 >= 55296) {
                int i40 = charAt17 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    charAt10 = zzd.charAt(i39);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i40 |= (charAt10 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                charAt17 = i40 | (charAt10 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int charAt18 = zzd.charAt(i39);
            if (charAt18 >= 55296) {
                int i43 = charAt18 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    charAt9 = zzd.charAt(i42);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i43 |= (charAt9 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                charAt18 = i43 | (charAt9 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int charAt19 = zzd.charAt(i42);
            if (charAt19 >= 55296) {
                int i46 = charAt19 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    charAt8 = zzd.charAt(i45);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i46 |= (charAt8 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                charAt19 = i46 | (charAt8 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            int charAt20 = zzd.charAt(i45);
            if (charAt20 >= 55296) {
                int i49 = charAt20 & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    charAt7 = zzd.charAt(i48);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i49 |= (charAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                charAt20 = i49 | (charAt7 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            charAt = zzd.charAt(i48);
            if (charAt >= 55296) {
                int i52 = charAt & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    charAt6 = zzd.charAt(i51);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i52 |= (charAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                charAt = i52 | (charAt6 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            charAt2 = zzd.charAt(i51);
            if (charAt2 >= 55296) {
                int i55 = charAt2 & 8191;
                int i56 = 13;
                while (true) {
                    i9 = i54 + 1;
                    charAt5 = zzd.charAt(i54);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i55 |= (charAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i9;
                }
                charAt2 = i55 | (charAt5 << i56);
                i54 = i9;
            }
            int i57 = i54 + 1;
            int charAt21 = zzd.charAt(i54);
            if (charAt21 >= 55296) {
                int i58 = charAt21 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    charAt4 = zzd.charAt(i57);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i58 |= (charAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                charAt21 = i58 | (charAt4 << i59);
                i57 = i8;
            }
            int i60 = i57 + 1;
            int charAt22 = zzd.charAt(i57);
            if (charAt22 >= 55296) {
                int i61 = charAt22 & 8191;
                int i62 = 13;
                while (true) {
                    i7 = i60 + 1;
                    charAt3 = zzd.charAt(i60);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i61 |= (charAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i7;
                }
                charAt22 = i61 | (charAt3 << i62);
                i60 = i7;
            }
            int i63 = charAt17 + charAt17 + charAt18;
            int[] iArr2 = new int[charAt22 + charAt2 + charAt21];
            i2 = charAt19;
            i3 = charAt22;
            i4 = i63;
            iArr = iArr2;
            i5 = charAt20;
            i6 = charAt17;
            i36 = i60;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzfwVar2.zze();
        Class<?> cls3 = zzfwVar2.zza().getClass();
        int i64 = i3 + charAt2;
        int i65 = charAt + charAt;
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr = new Object[i65];
        int i66 = i3;
        int i67 = i64;
        int i68 = 0;
        int i69 = 0;
        while (i36 < length) {
            int i70 = i36 + 1;
            int charAt23 = zzd.charAt(i36);
            if (charAt23 >= c) {
                int i71 = charAt23 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i33 = i72 + 1;
                    charAt14 = zzd.charAt(i72);
                    if (charAt14 < c) {
                        break;
                    }
                    i71 |= (charAt14 & 8191) << i73;
                    i73 += 13;
                    i72 = i33;
                }
                charAt23 = i71 | (charAt14 << i73);
                i15 = i33;
            } else {
                i15 = i70;
            }
            int i74 = i15 + 1;
            int charAt24 = zzd.charAt(i15);
            if (charAt24 >= c) {
                int i75 = charAt24 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i32 = i76 + 1;
                    charAt13 = zzd.charAt(i76);
                    if (charAt13 < c) {
                        break;
                    }
                    i75 |= (charAt13 & 8191) << i77;
                    i77 += 13;
                    i76 = i32;
                }
                charAt24 = i75 | (charAt13 << i77);
                i16 = i32;
            } else {
                i16 = i74;
            }
            if ((charAt24 & 1024) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            int i78 = charAt24 & 255;
            int i79 = length;
            int i80 = charAt24 & 2048;
            int i81 = i5;
            if (i78 >= 51) {
                int i82 = i16 + 1;
                int charAt25 = zzd.charAt(i16);
                if (charAt25 >= 55296) {
                    int i83 = charAt25 & 8191;
                    int i84 = i82;
                    int i85 = 13;
                    while (true) {
                        i31 = i84 + 1;
                        charAt12 = zzd.charAt(i84);
                        i17 = i2;
                        if (charAt12 < 55296) {
                            break;
                        }
                        i83 |= (charAt12 & 8191) << i85;
                        i85 += 13;
                        i84 = i31;
                        i2 = i17;
                    }
                    charAt25 = i83 | (charAt12 << i85);
                    i29 = i31;
                } else {
                    i17 = i2;
                    i29 = i82;
                }
                int i86 = i78 - 51;
                int i87 = i29;
                if (i86 == 9 || i86 == 17) {
                    i30 = i4 + 1;
                    int i88 = i69 / 3;
                    objArr[i88 + i88 + 1] = zze[i4];
                } else {
                    if (i86 == 12) {
                        if (zzfwVar2.zzc() == 1 || i80 != 0) {
                            i30 = i4 + 1;
                            int i89 = i69 / 3;
                            objArr[i89 + i89 + 1] = zze[i4];
                        } else {
                            i80 = 0;
                        }
                    }
                    int i90 = charAt25 + charAt25;
                    obj = zze[i90];
                    if (obj instanceof Field) {
                        zzz2 = zzz(cls3, (String) obj);
                        zze[i90] = zzz2;
                    } else {
                        zzz2 = (Field) obj;
                    }
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzz2);
                    int i91 = i90 + 1;
                    obj2 = zze[i91];
                    int i92 = i80;
                    if (obj2 instanceof Field) {
                        zzz3 = zzz(cls3, (String) obj2);
                        zze[i91] = zzz3;
                    } else {
                        zzz3 = (Field) obj2;
                    }
                    i22 = (int) unsafe.objectFieldOffset(zzz3);
                    objectFieldOffset = objectFieldOffset2;
                    i24 = i92;
                    zzfwVar = zzfwVar2;
                    cls2 = cls3;
                    i23 = i87;
                    i18 = charAt23;
                    str = zzd;
                    i21 = 0;
                }
                i4 = i30;
                int i902 = charAt25 + charAt25;
                obj = zze[i902];
                if (obj instanceof Field) {
                }
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzz2);
                int i912 = i902 + 1;
                obj2 = zze[i912];
                int i922 = i80;
                if (obj2 instanceof Field) {
                }
                i22 = (int) unsafe.objectFieldOffset(zzz3);
                objectFieldOffset = objectFieldOffset22;
                i24 = i922;
                zzfwVar = zzfwVar2;
                cls2 = cls3;
                i23 = i87;
                i18 = charAt23;
                str = zzd;
                i21 = 0;
            } else {
                i17 = i2;
                int i93 = i4 + 1;
                Field zzz4 = zzz(cls3, (String) zze[i4]);
                i18 = charAt23;
                if (i78 == 9 || i78 == 17) {
                    zzfwVar = zzfwVar2;
                    int i94 = i69 / 3;
                    objArr[i94 + i94 + 1] = zzz4.getType();
                } else {
                    if (i78 == 27) {
                        zzfwVar = zzfwVar2;
                        i27 = 1;
                        i28 = i4 + 2;
                    } else if (i78 == 49) {
                        i28 = i4 + 2;
                        zzfwVar = zzfwVar2;
                        i27 = 1;
                    } else {
                        if (i78 == 12 || i78 == 30 || i78 == 44) {
                            zzfwVar = zzfwVar2;
                            if (zzfwVar2.zzc() == 1 || i80 != 0) {
                                i28 = i4 + 2;
                                int i95 = i69 / 3;
                                objArr[i95 + i95 + 1] = zze[i93];
                                str = zzd;
                                i93 = i28;
                            } else {
                                str = zzd;
                                i80 = 0;
                            }
                        } else if (i78 == 50) {
                            int i96 = i4 + 2;
                            int i97 = i66 + 1;
                            iArr[i66] = i69;
                            int i98 = i69 / 3;
                            int i99 = i98 + i98;
                            objArr[i99] = zze[i93];
                            if (i80 != 0) {
                                i93 = i4 + 3;
                                objArr[i99 + 1] = zze[i96];
                                str = zzd;
                                i66 = i97;
                                zzfwVar = zzfwVar2;
                            } else {
                                i93 = i96;
                                i66 = i97;
                                i80 = 0;
                                zzfwVar = zzfwVar2;
                            }
                        } else {
                            zzfwVar = zzfwVar2;
                        }
                        objectFieldOffset = (int) unsafe.objectFieldOffset(zzz4);
                        if ((charAt24 & 4096) != 0 || i78 > 17) {
                            i19 = i80;
                            cls2 = cls3;
                            i20 = i16;
                            i21 = 0;
                            i22 = 1048575;
                        } else {
                            int i100 = i16 + 1;
                            int charAt26 = str.charAt(i16);
                            if (charAt26 >= 55296) {
                                int i101 = charAt26 & 8191;
                                int i102 = 13;
                                while (true) {
                                    i26 = i100 + 1;
                                    charAt11 = str.charAt(i100);
                                    if (charAt11 < 55296) {
                                        break;
                                    }
                                    i101 |= (charAt11 & 8191) << i102;
                                    i102 += 13;
                                    i100 = i26;
                                }
                                charAt26 = i101 | (charAt11 << i102);
                                i25 = i26;
                            } else {
                                i25 = i100;
                            }
                            int i103 = i6 + i6 + (charAt26 / 32);
                            Object obj3 = zze[i103];
                            i19 = i80;
                            if (obj3 instanceof Field) {
                                zzz = (Field) obj3;
                            } else {
                                zzz = zzz(cls3, (String) obj3);
                                zze[i103] = zzz;
                            }
                            cls2 = cls3;
                            i21 = charAt26 % 32;
                            i20 = i25;
                            i22 = (int) unsafe.objectFieldOffset(zzz);
                        }
                        if (i78 >= 18 || i78 > 49) {
                            i23 = i20;
                            i4 = i93;
                        } else {
                            iArr[i67] = objectFieldOffset;
                            i67++;
                            i4 = i93;
                            i23 = i20;
                        }
                        i24 = i19;
                    }
                    int i104 = i69 / 3;
                    objArr[i104 + i104 + i27] = zze[i93];
                    str = zzd;
                    i93 = i28;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzz4);
                    if ((charAt24 & 4096) != 0) {
                    }
                    i19 = i80;
                    cls2 = cls3;
                    i20 = i16;
                    i21 = 0;
                    i22 = 1048575;
                    if (i78 >= 18) {
                    }
                    i23 = i20;
                    i4 = i93;
                    i24 = i19;
                }
                str = zzd;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzz4);
                if ((charAt24 & 4096) != 0) {
                }
                i19 = i80;
                cls2 = cls3;
                i20 = i16;
                i21 = 0;
                i22 = 1048575;
                if (i78 >= 18) {
                }
                i23 = i20;
                i4 = i93;
                i24 = i19;
            }
            int i105 = i69 + 1;
            iArr3[i69] = i18;
            int i106 = i69 + 2;
            Class<?> cls4 = cls2;
            iArr3[i105] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | (i24 != 0 ? Integer.MIN_VALUE : 0) | (i78 << 20) | objectFieldOffset;
            i69 += 3;
            iArr3[i106] = (i21 << 20) | i22;
            zzd = str;
            length = i79;
            i5 = i81;
            zzfwVar2 = zzfwVar;
            i2 = i17;
            c = 55296;
            i36 = i23;
            cls3 = cls4;
        }
        return new zzfp(iArr3, objArr, i2, i5, zzfwVar2.zza(), false, iArr, i3, i64, zzfsVar, zzezVar, zzgsVar, zzdtVar, zzfhVar);
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zzgz.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zzgz.zzf(obj, j)).floatValue();
    }

    private static int zzo(Object obj, long j) {
        return ((Integer) zzgz.zzf(obj, j)).intValue();
    }

    private final int zzp(int i) {
        return this.zzc[i + 2];
    }

    private final int zzq(int i, int i2) {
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

    private static int zzr(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzs(int i) {
        return this.zzc[i + 1];
    }

    private static long zzt(Object obj, long j) {
        return ((Long) zzgz.zzf(obj, j)).longValue();
    }

    private final zzel zzu(int i) {
        int i2 = i / 3;
        return (zzel) this.zzd[i2 + i2 + 1];
    }

    private final zzge zzv(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzge zzgeVar = (zzge) objArr[i3];
        if (zzgeVar != null) {
            return zzgeVar;
        }
        zzge zzb2 = zzfu.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzw(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzx(Object obj, int i) {
        zzge zzv = zzv(i);
        int zzs = zzs(i) & 1048575;
        if (!zzI(obj, i)) {
            return zzv.zze();
        }
        Object object = zzb.getObject(obj, zzs);
        if (zzL(object)) {
            return object;
        }
        Object zze = zzv.zze();
        if (object != null) {
            zzv.zzg(zze, object);
        }
        return zze;
    }

    private final Object zzy(Object obj, int i, int i2) {
        zzge zzv = zzv(i2);
        if (!zzM(obj, i, i2)) {
            return zzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i2) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object zze = zzv.zze();
        if (object != null) {
            zzv.zzg(zze, object);
        }
        return zze;
    }

    private static Field zzz(Class cls, String str) {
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

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final int zza(Object obj) {
        int i;
        int i2;
        int i3;
        int zzA;
        int zzA2;
        int zzA3;
        int zzB;
        int zzA4;
        int zzA5;
        int zzd;
        int zzA6;
        int zzh;
        int zzg;
        int size;
        int zzA7;
        int zzA8;
        int zzA9;
        int zze;
        int zzA10;
        int zzA11;
        int i4;
        Unsafe unsafe = zzb;
        boolean z = false;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < this.zzc.length) {
            int zzs = zzs(i8);
            int zzr = zzr(zzs);
            int[] iArr = this.zzc;
            int i10 = iArr[i8];
            int i11 = iArr[i8 + 2];
            int i12 = i11 & i5;
            if (zzr <= 17) {
                if (i12 != i6) {
                    i7 = i12 == i5 ? 0 : unsafe.getInt(obj, i12);
                    i6 = i12;
                }
                i = i6;
                i2 = i7;
                i3 = 1 << (i11 >>> 20);
            } else {
                i = i6;
                i2 = i7;
                i3 = 0;
            }
            int i13 = zzs & i5;
            if (zzr >= zzdy.DOUBLE_LIST_PACKED.zza()) {
                zzdy.SINT64_LIST_PACKED.zza();
            }
            long j = i13;
            switch (zzr) {
                case 0:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzA = zzdn.zzA(i10 << 3);
                        zzh = zzA + 8;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 1:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzA2 = zzdn.zzA(i10 << 3);
                        zzh = zzA2 + 4;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 2:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB(j2);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 3:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        long j3 = unsafe.getLong(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB(j3);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 4:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        long j4 = unsafe.getInt(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB(j4);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 5:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzA = zzdn.zzA(i10 << 3);
                        zzh = zzA + 8;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 6:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzA2 = zzdn.zzA(i10 << 3);
                        zzh = zzA2 + 4;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 7:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzA4 = zzdn.zzA(i10 << 3);
                        zzh = zzA4 + 1;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 8:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzdf) {
                            zzA5 = zzdn.zzA(i14);
                            zzd = ((zzdf) object).zzd();
                            zzA6 = zzdn.zzA(zzd);
                            zzh = zzA5 + zzA6 + zzd;
                            i9 += zzh;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            z = false;
                            i5 = 1048575;
                        } else {
                            zzA3 = zzdn.zzA(i14);
                            zzB = zzdn.zzz((String) object);
                            zzh = zzA3 + zzB;
                            i9 += zzh;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            z = false;
                            i5 = 1048575;
                        }
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 9:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzh = zzgg.zzh(i10, unsafe.getObject(obj, j), zzv(i8));
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 10:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzdf zzdfVar = (zzdf) unsafe.getObject(obj, j);
                        zzA5 = zzdn.zzA(i10 << 3);
                        zzd = zzdfVar.zzd();
                        zzA6 = zzdn.zzA(zzd);
                        zzh = zzA5 + zzA6 + zzd;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 11:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        int i15 = unsafe.getInt(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzA(i15);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 12:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        long j5 = unsafe.getInt(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB(j5);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 13:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzA2 = zzdn.zzA(i10 << 3);
                        zzh = zzA2 + 4;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 14:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzA = zzdn.zzA(i10 << 3);
                        zzh = zzA + 8;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 15:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        int i16 = unsafe.getInt(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzA((i16 >> 31) ^ (i16 + i16));
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 16:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        long j6 = unsafe.getLong(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB((j6 >> 63) ^ (j6 + j6));
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 17:
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzh = zzdn.zzw(i10, (zzfm) unsafe.getObject(obj, j), zzv(i8));
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 18:
                    zzh = zzgg.zzd(i10, (List) unsafe.getObject(obj, j), z);
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 19:
                    zzh = zzgg.zzb(i10, (List) unsafe.getObject(obj, j), z);
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i17 = zzgg.zza;
                    if (list.size() != 0) {
                        zzg = zzgg.zzg(list) + (list.size() * zzdn.zzA(i10 << 3));
                        i9 += zzg;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                    zzg = 0;
                    i9 += zzg;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i18 = zzgg.zza;
                    size = list2.size();
                    if (size != 0) {
                        zzA3 = zzgg.zzl(list2);
                        zzA7 = zzdn.zzA(i10 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                    zzh = 0;
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i19 = zzgg.zza;
                    size = list3.size();
                    if (size != 0) {
                        zzA3 = zzgg.zzf(list3);
                        zzA7 = zzdn.zzA(i10 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                    zzh = 0;
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 23:
                    zzh = zzgg.zzd(i10, (List) unsafe.getObject(obj, j), z);
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 24:
                    zzh = zzgg.zzb(i10, (List) unsafe.getObject(obj, j), z);
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i20 = zzgg.zza;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        zzh = size2 * (zzdn.zzA(i10 << 3) + 1);
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                    zzh = 0;
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i21 = zzgg.zza;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        zzg = zzdn.zzA(i10 << 3) * size3;
                        if (list5 instanceof zzey) {
                            zzey zzeyVar = (zzey) list5;
                            for (int i22 = 0; i22 < size3; i22++) {
                                Object zza2 = zzeyVar.zza();
                                if (zza2 instanceof zzdf) {
                                    int zzd2 = ((zzdf) zza2).zzd();
                                    zzg += zzdn.zzA(zzd2) + zzd2;
                                } else {
                                    zzg += zzdn.zzz((String) zza2);
                                }
                            }
                        } else {
                            for (int i23 = 0; i23 < size3; i23++) {
                                Object obj2 = list5.get(i23);
                                if (obj2 instanceof zzdf) {
                                    int zzd3 = ((zzdf) obj2).zzd();
                                    zzg += zzdn.zzA(zzd3) + zzd3;
                                } else {
                                    zzg += zzdn.zzz((String) obj2);
                                }
                            }
                        }
                        i9 += zzg;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                    zzg = 0;
                    i9 += zzg;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    zzge zzv = zzv(i8);
                    int i24 = zzgg.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        zzA8 = 0;
                    } else {
                        zzA8 = zzdn.zzA(i10 << 3) * size4;
                        for (int i25 = 0; i25 < size4; i25++) {
                            Object obj3 = list6.get(i25);
                            if (obj3 instanceof zzex) {
                                int zza3 = ((zzex) obj3).zza();
                                zzA8 += zzdn.zzA(zza3) + zza3;
                            } else {
                                zzA8 += zzdn.zzy((zzfm) obj3, zzv);
                            }
                        }
                    }
                    i9 += zzA8;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i26 = zzgg.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        zzA9 = 0;
                    } else {
                        zzA9 = size5 * zzdn.zzA(i10 << 3);
                        for (int i27 = 0; i27 < list7.size(); i27++) {
                            int zzd4 = ((zzdf) list7.get(i27)).zzd();
                            zzA9 += zzdn.zzA(zzd4) + zzd4;
                        }
                    }
                    i9 += zzA9;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i28 = zzgg.zza;
                    size = list8.size();
                    if (size != 0) {
                        zzA3 = zzgg.zzk(list8);
                        zzA7 = zzdn.zzA(i10 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                    zzh = 0;
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i29 = zzgg.zza;
                    size = list9.size();
                    if (size != 0) {
                        zzA3 = zzgg.zza(list9);
                        zzA7 = zzdn.zzA(i10 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                    zzh = 0;
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    zzh = zzgg.zzb(i10, (List) unsafe.getObject(obj, j), z);
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 32:
                    zzh = zzgg.zzd(i10, (List) unsafe.getObject(obj, j), z);
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i30 = zzgg.zza;
                    size = list10.size();
                    if (size != 0) {
                        zzA3 = zzgg.zzi(list10);
                        zzA7 = zzdn.zzA(i10 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                    zzh = 0;
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i31 = zzgg.zza;
                    size = list11.size();
                    if (size != 0) {
                        zzA3 = zzgg.zzj(list11);
                        zzA7 = zzdn.zzA(i10 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                    zzh = 0;
                    i9 += zzh;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 35:
                    zze = zzgg.zze((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 36:
                    zze = zzgg.zzc((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 37:
                    zze = zzgg.zzg((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 38:
                    zze = zzgg.zzl((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 39:
                    zze = zzgg.zzf((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 40:
                    zze = zzgg.zze((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 41:
                    zze = zzgg.zzc((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i32 = zzgg.zza;
                    zze = list12.size();
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 43:
                    zze = zzgg.zzk((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 44:
                    zze = zzgg.zza((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 45:
                    zze = zzgg.zzc((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 46:
                    zze = zzgg.zze((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 47:
                    zze = zzgg.zzi((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                    zze = zzgg.zzj((List) unsafe.getObject(obj, j));
                    if (zze > 0) {
                        zzA10 = zzdn.zzA(i10 << 3);
                        zzA11 = zzdn.zzA(zze);
                        zzA9 = zzA10 + zzA11 + zze;
                        i9 += zzA9;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    List list13 = (List) unsafe.getObject(obj, j);
                    zzge zzv2 = zzv(i8);
                    int i33 = zzgg.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i34 = 0; i34 < size6; i34++) {
                            i4 += zzdn.zzw(i10, (zzfm) list13.get(i34), zzv2);
                        }
                    }
                    i9 += i4;
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case 50:
                    zzfg zzfgVar = (zzfg) unsafe.getObject(obj, j);
                    if (zzfgVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzfgVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzM(obj, i10, i8)) {
                        zzA = zzdn.zzA(i10 << 3);
                        zzh = zzA + 8;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (zzM(obj, i10, i8)) {
                        zzA2 = zzdn.zzA(i10 << 3);
                        zzh = zzA2 + 4;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                    if (zzM(obj, i10, i8)) {
                        long zzt = zzt(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB(zzt);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (zzM(obj, i10, i8)) {
                        long zzt2 = zzt(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB(zzt2);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 55:
                    if (zzM(obj, i10, i8)) {
                        long zzo = zzo(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB(zzo);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 56:
                    if (zzM(obj, i10, i8)) {
                        zzA = zzdn.zzA(i10 << 3);
                        zzh = zzA + 8;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 57:
                    if (zzM(obj, i10, i8)) {
                        zzA2 = zzdn.zzA(i10 << 3);
                        zzh = zzA2 + 4;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 58:
                    if (zzM(obj, i10, i8)) {
                        zzA4 = zzdn.zzA(i10 << 3);
                        zzh = zzA4 + 1;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 59:
                    if (zzM(obj, i10, i8)) {
                        int i35 = i10 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzdf) {
                            zzA5 = zzdn.zzA(i35);
                            zzd = ((zzdf) object2).zzd();
                            zzA6 = zzdn.zzA(zzd);
                            zzh = zzA5 + zzA6 + zzd;
                            i9 += zzh;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            z = false;
                            i5 = 1048575;
                        } else {
                            zzA3 = zzdn.zzA(i35);
                            zzB = zzdn.zzz((String) object2);
                            zzh = zzA3 + zzB;
                            i9 += zzh;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            z = false;
                            i5 = 1048575;
                        }
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 60:
                    if (zzM(obj, i10, i8)) {
                        zzh = zzgg.zzh(i10, unsafe.getObject(obj, j), zzv(i8));
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzM(obj, i10, i8)) {
                        zzdf zzdfVar2 = (zzdf) unsafe.getObject(obj, j);
                        zzA5 = zzdn.zzA(i10 << 3);
                        zzd = zzdfVar2.zzd();
                        zzA6 = zzdn.zzA(zzd);
                        zzh = zzA5 + zzA6 + zzd;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 62:
                    if (zzM(obj, i10, i8)) {
                        int zzo2 = zzo(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzA(zzo2);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzM(obj, i10, i8)) {
                        long zzo3 = zzo(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB(zzo3);
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 64:
                    if (zzM(obj, i10, i8)) {
                        zzA2 = zzdn.zzA(i10 << 3);
                        zzh = zzA2 + 4;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (zzM(obj, i10, i8)) {
                        zzA = zzdn.zzA(i10 << 3);
                        zzh = zzA + 8;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzM(obj, i10, i8)) {
                        int zzo4 = zzo(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzA((zzo4 >> 31) ^ (zzo4 + zzo4));
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzM(obj, i10, i8)) {
                        long zzt3 = zzt(obj, j);
                        zzA3 = zzdn.zzA(i10 << 3);
                        zzB = zzdn.zzB((zzt3 >> 63) ^ (zzt3 + zzt3));
                        zzh = zzA3 + zzB;
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                case 68:
                    if (zzM(obj, i10, i8)) {
                        zzh = zzdn.zzw(i10, (zzfm) unsafe.getObject(obj, j), zzv(i8));
                        i9 += zzh;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    } else {
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        z = false;
                        i5 = 1048575;
                    }
                default:
                    i8 += 3;
                    i6 = i;
                    i7 = i2;
                    z = false;
                    i5 = 1048575;
            }
        }
        int zza4 = i9 + ((zzeh) obj).zzc.zza();
        if (!this.zzh) {
            return zza4;
        }
        zzdx zzdxVar = ((zzed) obj).zzb;
        int zzc = zzdxVar.zza.zzc();
        int i36 = 0;
        for (int i37 = 0; i37 < zzc; i37++) {
            Map.Entry zzg2 = zzdxVar.zza.zzg(i37);
            i36 += zzdx.zza((zzdw) ((zzgi) zzg2).zza(), zzg2.getValue());
        }
        for (Map.Entry entry2 : zzdxVar.zza.zzd()) {
            i36 += zzdx.zza((zzdw) entry2.getKey(), entry2.getValue());
        }
        return zza4 + i36;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final int zzb(Object obj) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzc.length; i5 += 3) {
            int zzs = zzs(i5);
            int[] iArr = this.zzc;
            int i6 = 1048575 & zzs;
            int zzr = zzr(zzs);
            int i7 = iArr[i5];
            long j = i6;
            int i8 = 37;
            switch (zzr) {
                case 0:
                    i = i4 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zzgz.zza(obj, j));
                    byte[] bArr = zzep.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i4 * 53;
                    floatToIntBits = Float.floatToIntBits(zzgz.zzb(obj, j));
                    i4 = i2 + floatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    doubleToLongBits = zzgz.zzd(obj, j);
                    byte[] bArr2 = zzep.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i4 * 53;
                    doubleToLongBits = zzgz.zzd(obj, j);
                    byte[] bArr3 = zzep.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i4 * 53;
                    floatToIntBits = zzgz.zzc(obj, j);
                    i4 = i2 + floatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    doubleToLongBits = zzgz.zzd(obj, j);
                    byte[] bArr4 = zzep.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i4 * 53;
                    floatToIntBits = zzgz.zzc(obj, j);
                    i4 = i2 + floatToIntBits;
                    break;
                case 7:
                    i2 = i4 * 53;
                    floatToIntBits = zzep.zza(zzgz.zzw(obj, j));
                    i4 = i2 + floatToIntBits;
                    break;
                case 8:
                    i2 = i4 * 53;
                    floatToIntBits = ((String) zzgz.zzf(obj, j)).hashCode();
                    i4 = i2 + floatToIntBits;
                    break;
                case 9:
                    i3 = i4 * 53;
                    Object zzf = zzgz.zzf(obj, j);
                    if (zzf != null) {
                        i8 = zzf.hashCode();
                    }
                    i4 = i3 + i8;
                    break;
                case 10:
                    i2 = i4 * 53;
                    floatToIntBits = zzgz.zzf(obj, j).hashCode();
                    i4 = i2 + floatToIntBits;
                    break;
                case 11:
                    i2 = i4 * 53;
                    floatToIntBits = zzgz.zzc(obj, j);
                    i4 = i2 + floatToIntBits;
                    break;
                case 12:
                    i2 = i4 * 53;
                    floatToIntBits = zzgz.zzc(obj, j);
                    i4 = i2 + floatToIntBits;
                    break;
                case 13:
                    i2 = i4 * 53;
                    floatToIntBits = zzgz.zzc(obj, j);
                    i4 = i2 + floatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    doubleToLongBits = zzgz.zzd(obj, j);
                    byte[] bArr5 = zzep.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i4 * 53;
                    floatToIntBits = zzgz.zzc(obj, j);
                    i4 = i2 + floatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    doubleToLongBits = zzgz.zzd(obj, j);
                    byte[] bArr6 = zzep.zzb;
                    i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i3 = i4 * 53;
                    Object zzf2 = zzgz.zzf(obj, j);
                    if (zzf2 != null) {
                        i8 = zzf2.hashCode();
                    }
                    i4 = i3 + i8;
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
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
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
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    i2 = i4 * 53;
                    floatToIntBits = zzgz.zzf(obj, j).hashCode();
                    i4 = i2 + floatToIntBits;
                    break;
                case 50:
                    i2 = i4 * 53;
                    floatToIntBits = zzgz.zzf(obj, j).hashCode();
                    i4 = i2 + floatToIntBits;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzM(obj, i7, i5)) {
                        i = i4 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzep.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                    if (zzM(obj, i7, i5)) {
                        i = i4 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr8 = zzep.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (zzM(obj, i7, i5)) {
                        i = i4 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr9 = zzep.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzo(obj, j);
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzM(obj, i7, i5)) {
                        i = i4 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr10 = zzep.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzo(obj, j);
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzep.zza(zzN(obj, j));
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = ((String) zzgz.zzf(obj, j)).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzgz.zzf(obj, j).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzgz.zzf(obj, j).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzo(obj, j);
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzo(obj, j);
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzo(obj, j);
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (zzM(obj, i7, i5)) {
                        i = i4 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr11 = zzep.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzo(obj, j);
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzM(obj, i7, i5)) {
                        i = i4 * 53;
                        doubleToLongBits = zzt(obj, j);
                        byte[] bArr12 = zzep.zzb;
                        i4 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzM(obj, i7, i5)) {
                        i2 = i4 * 53;
                        floatToIntBits = zzgz.zzf(obj, j).hashCode();
                        i4 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i4 * 53) + ((zzeh) obj).zzc.hashCode();
        return this.zzh ? (hashCode * 53) + ((zzed) obj).zzb.zza.hashCode() : hashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0dac, code lost:
    
        if (r6 == 1048575) goto L552;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0dae, code lost:
    
        r9.putInt(r7, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0db2, code lost:
    
        r3 = r10.zzj;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0db6, code lost:
    
        if (r3 >= r10.zzk) goto L664;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0db8, code lost:
    
        r5 = r10.zzi;
        r6 = r10.zzc;
        r5 = r5[r3];
        r6 = r6[r5];
        r6 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgz.zzf(r7, r10.zzs(r5) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0dca, code lost:
    
        if (r6 != null) goto L558;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0dd1, code lost:
    
        if (r10.zzu(r5) != null) goto L663;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0dda, code lost:
    
        r6 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfg) r6;
        r0 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzff) r10.zzw(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0de2, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0dd3, code lost:
    
        r5 = (com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgt) null;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0de5, code lost:
    
        if (r0 != 0) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0de7, code lost:
    
        if (r1 != r8) goto L567;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0def, code lost:
    
        throw new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0df4, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0df0, code lost:
    
        if (r1 > r8) goto L572;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0df2, code lost:
    
        if (r4 != r0) goto L572;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0dfa, code lost:
    
        throw new com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer("Failed to parse the message.");
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0a21 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0a35 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0cec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0d01 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:610:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0d1c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzcu zzcuVar) throws IOException {
        zzfp<T> zzfpVar;
        Unsafe unsafe;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int zzq;
        int i10;
        int i11;
        int i12;
        int i13;
        Unsafe unsafe2;
        zzcu zzcuVar2;
        int i14;
        int i15;
        int i16;
        int i17;
        Unsafe unsafe3;
        zzfp<T> zzfpVar2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Unsafe unsafe4;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        zzcu zzcuVar3;
        int i29;
        int i30;
        int i31;
        long j;
        zzcu zzcuVar4;
        int i32;
        int i33;
        int i34;
        int i35;
        Unsafe unsafe5;
        int i36;
        Object obj2;
        zzcu zzcuVar5;
        int i37;
        int i38;
        int i39;
        int i40;
        int zzl;
        int i41;
        int zzj;
        int i42;
        int i43;
        int i44;
        zzcu zzcuVar6;
        int i45;
        int i46;
        Unsafe unsafe6;
        int zza2;
        zzfp<T> zzfpVar3 = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i47 = i2;
        int i48 = i3;
        zzcu zzcuVar7 = zzcuVar;
        zzA(obj);
        Unsafe unsafe7 = zzb;
        int i49 = 0;
        int i50 = i;
        int i51 = -1;
        int i52 = 0;
        int i53 = 0;
        int i54 = 0;
        int i55 = 1048575;
        while (true) {
            if (i50 < i47) {
                int i56 = i50 + 1;
                byte b = bArr2[i50];
                if (b < 0) {
                    i7 = zzcv.zzk(b, bArr2, i56, zzcuVar7);
                    i6 = zzcuVar7.zza;
                } else {
                    i6 = b;
                    i7 = i56;
                }
                int i57 = i6 >>> 3;
                if (i57 > i51) {
                    zzq = (i57 < zzfpVar3.zze || i57 > zzfpVar3.zzf) ? -1 : zzfpVar3.zzq(i57, i52 / 3);
                } else if (i57 < zzfpVar3.zze || i57 > zzfpVar3.zzf) {
                    i8 = -1;
                    i9 = -1;
                    if (i9 != i8) {
                        i10 = i7;
                        i11 = i6;
                        i12 = i54;
                        i13 = i55;
                        unsafe2 = unsafe7;
                        zzcuVar2 = zzcuVar7;
                        i4 = i48;
                        i14 = 0;
                        i15 = i57;
                    } else {
                        int i58 = i6 & 7;
                        int[] iArr = zzfpVar3.zzc;
                        int i59 = iArr[i9 + 1];
                        int i60 = i6;
                        int zzr = zzr(i59);
                        long j2 = i59 & 1048575;
                        String str = "Protocol message had invalid UTF-8.";
                        if (zzr <= 17) {
                            int i61 = iArr[i9 + 2];
                            int i62 = 1 << (i61 >>> 20);
                            int i63 = i61 & 1048575;
                            if (i63 != i55) {
                                if (i55 != 1048575) {
                                    unsafe7.putInt(obj3, i55, i54);
                                }
                                i54 = i63 == 1048575 ? 0 : unsafe7.getInt(obj3, i63);
                                i13 = i63;
                            } else {
                                i13 = i55;
                            }
                            switch (zzr) {
                                case 0:
                                    i19 = i7;
                                    i20 = i9;
                                    i21 = i60;
                                    i49 = 0;
                                    if (i58 == 1) {
                                        i50 = i19 + 8;
                                        i54 |= i62;
                                        zzgz.zzo(obj3, j2, Double.longBitsToDouble(zzcv.zzq(bArr2, i19)));
                                        i48 = i3;
                                        i52 = i20;
                                        i55 = i13;
                                        i51 = i57;
                                        i53 = i21;
                                        i47 = i2;
                                        break;
                                    } else {
                                        i22 = i54;
                                        i23 = i19;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i24 = i20;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 1:
                                    i19 = i7;
                                    i20 = i9;
                                    i21 = i60;
                                    i49 = 0;
                                    if (i58 == 5) {
                                        i50 = i19 + 4;
                                        i54 |= i62;
                                        zzgz.zzp(obj3, j2, Float.intBitsToFloat(zzcv.zzc(bArr2, i19)));
                                        i48 = i3;
                                        i52 = i20;
                                        i55 = i13;
                                        i51 = i57;
                                        i53 = i21;
                                        i47 = i2;
                                        break;
                                    } else {
                                        i22 = i54;
                                        i23 = i19;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i24 = i20;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 2:
                                case 3:
                                    i19 = i7;
                                    i20 = i9;
                                    i21 = i60;
                                    i49 = 0;
                                    if (i58 == 0) {
                                        int i64 = i54 | i62;
                                        int zzm = zzcv.zzm(bArr2, i19, zzcuVar7);
                                        unsafe7.putLong(obj, j2, zzcuVar7.zzb);
                                        i48 = i3;
                                        i54 = i64;
                                        i50 = zzm;
                                        i52 = i20;
                                        i55 = i13;
                                        i51 = i57;
                                        i53 = i21;
                                        i47 = i2;
                                        break;
                                    } else {
                                        i22 = i54;
                                        i23 = i19;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i24 = i20;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 4:
                                case 11:
                                    i19 = i7;
                                    i20 = i9;
                                    i21 = i60;
                                    i49 = 0;
                                    if (i58 == 0) {
                                        i54 |= i62;
                                        i50 = zzcv.zzj(bArr2, i19, zzcuVar7);
                                        unsafe7.putInt(obj3, j2, zzcuVar7.zza);
                                        i48 = i3;
                                        i52 = i20;
                                        i55 = i13;
                                        i51 = i57;
                                        i53 = i21;
                                        i47 = i2;
                                        break;
                                    } else {
                                        i22 = i54;
                                        i23 = i19;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i24 = i20;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 5:
                                case 14:
                                    i19 = i7;
                                    i20 = i9;
                                    i21 = i60;
                                    i49 = 0;
                                    if (i58 == 1) {
                                        unsafe7.putLong(obj, j2, zzcv.zzq(bArr2, i19));
                                        i48 = i3;
                                        i50 = i19 + 8;
                                        i54 = i62 | i54;
                                        i52 = i20;
                                        i55 = i13;
                                        i51 = i57;
                                        i53 = i21;
                                        i47 = i2;
                                        break;
                                    } else {
                                        i22 = i54;
                                        i23 = i19;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i24 = i20;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 6:
                                case 13:
                                    i19 = i7;
                                    i20 = i9;
                                    i21 = i60;
                                    i49 = 0;
                                    if (i58 == 5) {
                                        i50 = i19 + 4;
                                        i54 |= i62;
                                        unsafe7.putInt(obj3, j2, zzcv.zzc(bArr2, i19));
                                        i48 = i3;
                                        i52 = i20;
                                        i55 = i13;
                                        i51 = i57;
                                        i53 = i21;
                                        i47 = i2;
                                        break;
                                    } else {
                                        i22 = i54;
                                        i23 = i19;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i24 = i20;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 7:
                                    i19 = i7;
                                    i20 = i9;
                                    i21 = i60;
                                    i49 = 0;
                                    if (i58 == 0) {
                                        i54 |= i62;
                                        i50 = zzcv.zzm(bArr2, i19, zzcuVar7);
                                        zzgz.zzm(obj3, j2, zzcuVar7.zzb != 0);
                                        i48 = i3;
                                        i52 = i20;
                                        i55 = i13;
                                        i51 = i57;
                                        i53 = i21;
                                        i47 = i2;
                                        break;
                                    } else {
                                        i22 = i54;
                                        i23 = i19;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i24 = i20;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 8:
                                    int i65 = i7;
                                    i20 = i9;
                                    int i66 = i60;
                                    if (i58 == 2) {
                                        if ((i59 & 536870912) != 0) {
                                            i50 = zzcv.zzj(bArr2, i65, zzcuVar7);
                                            int i67 = zzcuVar7.zza;
                                            if (i67 < 0) {
                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i68 = i54 | i62;
                                            if (i67 == 0) {
                                                zzcuVar7.zzc = "";
                                                i26 = i68;
                                                i21 = i66;
                                                i49 = 0;
                                            } else {
                                                int length = bArr2.length;
                                                int i69 = zzhe.zza;
                                                if ((i50 | i67 | ((length - i50) - i67)) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i50), Integer.valueOf(i67)));
                                                }
                                                int i70 = i50 + i67;
                                                char[] cArr = new char[i67];
                                                int i71 = 0;
                                                while (i50 < i70) {
                                                    byte b2 = bArr2[i50];
                                                    if (zzha.zzd(b2)) {
                                                        i50++;
                                                        cArr[i71] = (char) b2;
                                                        i71++;
                                                    } else {
                                                        while (i50 < i70) {
                                                            int i72 = i50 + 1;
                                                            byte b3 = bArr2[i50];
                                                            if (zzha.zzd(b3)) {
                                                                cArr[i71] = (char) b3;
                                                                i71++;
                                                                i50 = i72;
                                                                while (i50 < i70) {
                                                                    byte b4 = bArr2[i50];
                                                                    if (zzha.zzd(b4)) {
                                                                        i50++;
                                                                        cArr[i71] = (char) b4;
                                                                        i71++;
                                                                    }
                                                                }
                                                            } else {
                                                                int i73 = i68;
                                                                if (b3 >= -32) {
                                                                    int i74 = i66;
                                                                    String str2 = str;
                                                                    if (b3 < -16) {
                                                                        if (i72 >= i70 - 1) {
                                                                            throw new zzer(str2);
                                                                        }
                                                                        zzha.zzb(b3, bArr2[i72], bArr2[i50 + 2], cArr, i71);
                                                                        i50 += 3;
                                                                        str = str2;
                                                                        i71++;
                                                                    } else {
                                                                        if (i72 >= i70 - 2) {
                                                                            throw new zzer(str2);
                                                                        }
                                                                        byte b5 = bArr2[i72];
                                                                        int i75 = i50 + 3;
                                                                        byte b6 = bArr2[i50 + 2];
                                                                        i50 += 4;
                                                                        zzha.zza(b3, b5, b6, bArr2[i75], cArr, i71);
                                                                        i71 += 2;
                                                                        str = str2;
                                                                    }
                                                                    i68 = i73;
                                                                    i66 = i74;
                                                                } else {
                                                                    if (i72 >= i70) {
                                                                        throw new zzer(str);
                                                                    }
                                                                    i50 += 2;
                                                                    zzha.zzc(b3, bArr2[i72], cArr, i71);
                                                                    i71++;
                                                                    i68 = i73;
                                                                }
                                                            }
                                                        }
                                                        i26 = i68;
                                                        i21 = i66;
                                                        i49 = 0;
                                                        zzcuVar7.zzc = new String(cArr, 0, i71);
                                                        i50 = i70;
                                                    }
                                                }
                                                while (i50 < i70) {
                                                }
                                                i26 = i68;
                                                i21 = i66;
                                                i49 = 0;
                                                zzcuVar7.zzc = new String(cArr, 0, i71);
                                                i50 = i70;
                                            }
                                            i54 = i26;
                                        } else {
                                            i21 = i66;
                                            i49 = 0;
                                            i54 |= i62;
                                            i50 = zzcv.zzh(bArr2, i65, zzcuVar7);
                                        }
                                        unsafe7.putObject(obj3, j2, zzcuVar7.zzc);
                                        i48 = i3;
                                        i52 = i20;
                                        i55 = i13;
                                        i51 = i57;
                                        i53 = i21;
                                        i47 = i2;
                                        break;
                                    } else {
                                        i22 = i54;
                                        i23 = i65;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i21 = i66;
                                        i24 = i20;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                    break;
                                case 9:
                                    i27 = i9;
                                    i28 = i60;
                                    if (i58 == 2) {
                                        int i76 = i54 | i62;
                                        Object zzx = zzfpVar3.zzx(obj3, i27);
                                        i50 = zzcv.zzo(zzx, zzfpVar3.zzv(i27), bArr, i7, i2, zzcuVar);
                                        zzfpVar3.zzF(obj3, i27, zzx);
                                        i54 = i76;
                                        i53 = i28;
                                        i52 = i27;
                                        i55 = i13;
                                        i51 = i57;
                                        i49 = 0;
                                        i47 = i2;
                                        i48 = i3;
                                        break;
                                    } else {
                                        i23 = i7;
                                        i22 = i54;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i21 = i28;
                                        i24 = i27;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 10:
                                    i27 = i9;
                                    i28 = i60;
                                    if (i58 == 2) {
                                        i54 |= i62;
                                        i50 = zzcv.zza(bArr2, i7, zzcuVar7);
                                        unsafe7.putObject(obj3, j2, zzcuVar7.zzc);
                                        i53 = i28;
                                        i52 = i27;
                                        i55 = i13;
                                        i51 = i57;
                                        i49 = 0;
                                        i47 = i2;
                                        i48 = i3;
                                        break;
                                    } else {
                                        i23 = i7;
                                        i22 = i54;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i21 = i28;
                                        i24 = i27;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 12:
                                    i27 = i9;
                                    i28 = i60;
                                    if (i58 == 0) {
                                        i50 = zzcv.zzj(bArr2, i7, zzcuVar7);
                                        int i77 = zzcuVar7.zza;
                                        zzel zzu = zzfpVar3.zzu(i27);
                                        if ((i59 & Integer.MIN_VALUE) == 0 || zzu == null || zzu.zza(i77)) {
                                            i54 |= i62;
                                            unsafe7.putInt(obj3, j2, i77);
                                        } else {
                                            zzd(obj).zzj(i28, Long.valueOf(i77));
                                        }
                                        i53 = i28;
                                        i52 = i27;
                                        i55 = i13;
                                        i51 = i57;
                                        i49 = 0;
                                        i47 = i2;
                                        i48 = i3;
                                        break;
                                    } else {
                                        i23 = i7;
                                        i22 = i54;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i21 = i28;
                                        i24 = i27;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 15:
                                    i27 = i9;
                                    i28 = i60;
                                    if (i58 == 0) {
                                        i54 |= i62;
                                        i50 = zzcv.zzj(bArr2, i7, zzcuVar7);
                                        unsafe7.putInt(obj3, j2, zzdj.zzb(zzcuVar7.zza));
                                        i53 = i28;
                                        i52 = i27;
                                        i55 = i13;
                                        i51 = i57;
                                        i49 = 0;
                                        i47 = i2;
                                        i48 = i3;
                                        break;
                                    } else {
                                        i23 = i7;
                                        i22 = i54;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i21 = i28;
                                        i24 = i27;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                case 16:
                                    if (i58 == 0) {
                                        int i78 = i54 | i62;
                                        int zzm2 = zzcv.zzm(bArr2, i7, zzcuVar7);
                                        i27 = i9;
                                        i28 = i60;
                                        unsafe7.putLong(obj, j2, zzdj.zzc(zzcuVar7.zzb));
                                        i54 = i78;
                                        i50 = zzm2;
                                        i53 = i28;
                                        i52 = i27;
                                        i55 = i13;
                                        i51 = i57;
                                        i49 = 0;
                                        i47 = i2;
                                        i48 = i3;
                                        break;
                                    } else {
                                        i23 = i7;
                                        i22 = i54;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i21 = i60;
                                        i25 = i57;
                                        i24 = i9;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                                default:
                                    i19 = i7;
                                    i20 = i9;
                                    i21 = i60;
                                    if (i58 == 3) {
                                        Object zzx2 = zzfpVar3.zzx(obj3, i20);
                                        i51 = i57;
                                        int zzn = zzcv.zzn(zzx2, zzfpVar3.zzv(i20), bArr, i19, i2, (i57 << 3) | 4, zzcuVar);
                                        zzfpVar3.zzF(obj3, i20, zzx2);
                                        i48 = i3;
                                        zzcuVar7 = zzcuVar;
                                        unsafe7 = unsafe7;
                                        i52 = i20;
                                        i47 = i2;
                                        i50 = zzn;
                                        i55 = i13;
                                        i53 = i21;
                                        i49 = 0;
                                        i54 |= i62;
                                        break;
                                    } else {
                                        i22 = i54;
                                        i23 = i19;
                                        unsafe4 = unsafe7;
                                        zzcuVar2 = zzcuVar7;
                                        i24 = i20;
                                        i25 = i57;
                                        i4 = i3;
                                        i15 = i25;
                                        i14 = i24;
                                        i12 = i22;
                                        i10 = i23;
                                        i11 = i21;
                                        unsafe2 = unsafe4;
                                        break;
                                    }
                            }
                        } else {
                            i12 = i54;
                            i13 = i55;
                            int i79 = i60;
                            int i80 = i9;
                            zzcu zzcuVar8 = zzcuVar7;
                            int i81 = i7;
                            Unsafe unsafe8 = unsafe7;
                            if (zzr != 27) {
                                int i82 = i80;
                                if (zzr <= 49) {
                                    long j3 = i59;
                                    Unsafe unsafe9 = zzb;
                                    zzeo zzeoVar = (zzeo) unsafe9.getObject(obj3, j2);
                                    if (zzeoVar.zzc()) {
                                        j = j3;
                                    } else {
                                        int size = zzeoVar.size();
                                        if (size == 0) {
                                            j = j3;
                                            i42 = 10;
                                        } else {
                                            j = j3;
                                            i42 = size + size;
                                        }
                                        zzeoVar = zzeoVar.zzd(i42);
                                        unsafe9.putObject(obj3, j2, zzeoVar);
                                    }
                                    zzeo zzeoVar2 = zzeoVar;
                                    switch (zzr) {
                                        case 18:
                                        case 35:
                                            zzcuVar4 = zzcuVar8;
                                            i32 = i2;
                                            i33 = i57;
                                            i34 = i82;
                                            i35 = i79;
                                            unsafe5 = unsafe8;
                                            if (i58 == 2) {
                                                int i83 = zzcv.zza;
                                                zzdp zzdpVar = (zzdp) zzeoVar2;
                                                i50 = zzcv.zzj(bArr2, i81, zzcuVar4);
                                                int i84 = zzcuVar4.zza + i50;
                                                while (i50 < i84) {
                                                    zzdpVar.zzf(Double.longBitsToDouble(zzcv.zzq(bArr2, i50)));
                                                    i50 += 8;
                                                }
                                                if (i50 != i84) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i58 == 1) {
                                                    i50 = i81 + 8;
                                                    int i85 = zzcv.zza;
                                                    zzdp zzdpVar2 = (zzdp) zzeoVar2;
                                                    zzdpVar2.zzf(Double.longBitsToDouble(zzcv.zzq(bArr2, i81)));
                                                    while (i50 < i32) {
                                                        int zzj2 = zzcv.zzj(bArr2, i50, zzcuVar4);
                                                        if (i35 == zzcuVar4.zza) {
                                                            zzdpVar2.zzf(Double.longBitsToDouble(zzcv.zzq(bArr2, zzj2)));
                                                            i50 = zzj2 + 8;
                                                        }
                                                    }
                                                }
                                                i50 = i81;
                                            }
                                            if (i50 == i81) {
                                                i48 = i3;
                                                i53 = i35;
                                                zzcuVar7 = zzcuVar4;
                                                i52 = i34;
                                                i51 = i33;
                                                i55 = i13;
                                                i54 = i12;
                                                i49 = 0;
                                                obj3 = obj;
                                                Unsafe unsafe10 = unsafe5;
                                                i47 = i32;
                                                unsafe7 = unsafe10;
                                                break;
                                            } else {
                                                i4 = i3;
                                                i10 = i50;
                                                zzcuVar2 = zzcuVar4;
                                                i14 = i34;
                                                i15 = i33;
                                                unsafe2 = unsafe5;
                                                i11 = i35;
                                                obj3 = obj;
                                                break;
                                            }
                                        case 19:
                                        case 36:
                                            zzcuVar4 = zzcuVar8;
                                            i32 = i2;
                                            i33 = i57;
                                            i34 = i82;
                                            i35 = i79;
                                            unsafe5 = unsafe8;
                                            if (i58 == 2) {
                                                int i86 = zzcv.zza;
                                                zzdz zzdzVar = (zzdz) zzeoVar2;
                                                i50 = zzcv.zzj(bArr2, i81, zzcuVar4);
                                                int i87 = zzcuVar4.zza + i50;
                                                while (i50 < i87) {
                                                    zzdzVar.zzh(Float.intBitsToFloat(zzcv.zzc(bArr2, i50)));
                                                    i50 += 4;
                                                }
                                                if (i50 != i87) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i58 == 5) {
                                                    i50 = i81 + 4;
                                                    int i88 = zzcv.zza;
                                                    zzdz zzdzVar2 = (zzdz) zzeoVar2;
                                                    zzdzVar2.zzh(Float.intBitsToFloat(zzcv.zzc(bArr2, i81)));
                                                    while (i50 < i32) {
                                                        int zzj3 = zzcv.zzj(bArr2, i50, zzcuVar4);
                                                        if (i35 == zzcuVar4.zza) {
                                                            zzdzVar2.zzh(Float.intBitsToFloat(zzcv.zzc(bArr2, zzj3)));
                                                            i50 = zzj3 + 4;
                                                        }
                                                    }
                                                }
                                                i50 = i81;
                                            }
                                            if (i50 == i81) {
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            zzcuVar4 = zzcuVar8;
                                            i32 = i2;
                                            i33 = i57;
                                            i34 = i82;
                                            i35 = i79;
                                            unsafe5 = unsafe8;
                                            if (i58 == 2) {
                                                int i89 = zzcv.zza;
                                                zzfb zzfbVar = (zzfb) zzeoVar2;
                                                i50 = zzcv.zzj(bArr2, i81, zzcuVar4);
                                                int i90 = zzcuVar4.zza + i50;
                                                while (i50 < i90) {
                                                    i50 = zzcv.zzm(bArr2, i50, zzcuVar4);
                                                    zzfbVar.zzf(zzcuVar4.zzb);
                                                }
                                                if (i50 != i90) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i58 == 0) {
                                                    int i91 = zzcv.zza;
                                                    zzfb zzfbVar2 = (zzfb) zzeoVar2;
                                                    i50 = zzcv.zzm(bArr2, i81, zzcuVar4);
                                                    zzfbVar2.zzf(zzcuVar4.zzb);
                                                    while (i50 < i32) {
                                                        int zzj4 = zzcv.zzj(bArr2, i50, zzcuVar4);
                                                        if (i35 == zzcuVar4.zza) {
                                                            i50 = zzcv.zzm(bArr2, zzj4, zzcuVar4);
                                                            zzfbVar2.zzf(zzcuVar4.zzb);
                                                        }
                                                    }
                                                }
                                                i50 = i81;
                                            }
                                            if (i50 == i81) {
                                            }
                                            break;
                                        case 22:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                        case 39:
                                        case 43:
                                            zzcuVar4 = zzcuVar8;
                                            i36 = i57;
                                            i35 = i79;
                                            unsafe5 = unsafe8;
                                            if (i58 == 2) {
                                                i50 = zzcv.zzg(bArr2, i81, zzeoVar2, zzcuVar4);
                                                i33 = i36;
                                                i32 = i2;
                                                i34 = i82;
                                                if (i50 == i81) {
                                                }
                                            } else {
                                                if (i58 == 0) {
                                                    i34 = i82;
                                                    i33 = i36;
                                                    i32 = i2;
                                                    i50 = zzcv.zzl(i35, bArr, i81, i2, zzeoVar2, zzcuVar);
                                                    if (i50 == i81) {
                                                    }
                                                }
                                                i33 = i36;
                                                i32 = i2;
                                                i34 = i82;
                                                i50 = i81;
                                                if (i50 == i81) {
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            zzcuVar4 = zzcuVar8;
                                            i36 = i57;
                                            i35 = i79;
                                            unsafe5 = unsafe8;
                                            if (i58 == 2) {
                                                int i92 = zzcv.zza;
                                                zzfb zzfbVar3 = (zzfb) zzeoVar2;
                                                i50 = zzcv.zzj(bArr2, i81, zzcuVar4);
                                                int i93 = zzcuVar4.zza + i50;
                                                while (i50 < i93) {
                                                    zzfbVar3.zzf(zzcv.zzq(bArr2, i50));
                                                    i50 += 8;
                                                }
                                                if (i50 != i93) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i58 == 1) {
                                                    i50 = i81 + 8;
                                                    int i94 = zzcv.zza;
                                                    zzfb zzfbVar4 = (zzfb) zzeoVar2;
                                                    zzfbVar4.zzf(zzcv.zzq(bArr2, i81));
                                                    while (i50 < i2) {
                                                        int zzj5 = zzcv.zzj(bArr2, i50, zzcuVar4);
                                                        if (i35 == zzcuVar4.zza) {
                                                            zzfbVar4.zzf(zzcv.zzq(bArr2, zzj5));
                                                            i50 = zzj5 + 8;
                                                        }
                                                    }
                                                }
                                                i33 = i36;
                                                i32 = i2;
                                                i34 = i82;
                                                i50 = i81;
                                                if (i50 == i81) {
                                                }
                                            }
                                            i33 = i36;
                                            i32 = i2;
                                            i34 = i82;
                                            if (i50 == i81) {
                                            }
                                            break;
                                        case 24:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                        case 41:
                                        case 45:
                                            zzcuVar4 = zzcuVar8;
                                            i36 = i57;
                                            i35 = i79;
                                            unsafe5 = unsafe8;
                                            if (i58 == 2) {
                                                int i95 = zzcv.zza;
                                                zzei zzeiVar = (zzei) zzeoVar2;
                                                i50 = zzcv.zzj(bArr2, i81, zzcuVar4);
                                                int i96 = zzcuVar4.zza + i50;
                                                while (i50 < i96) {
                                                    zzeiVar.zzg(zzcv.zzc(bArr2, i50));
                                                    i50 += 4;
                                                }
                                                if (i50 != i96) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i58 == 5) {
                                                    i50 = i81 + 4;
                                                    int i97 = zzcv.zza;
                                                    zzei zzeiVar2 = (zzei) zzeoVar2;
                                                    zzeiVar2.zzg(zzcv.zzc(bArr2, i81));
                                                    while (i50 < i2) {
                                                        int zzj6 = zzcv.zzj(bArr2, i50, zzcuVar4);
                                                        if (i35 == zzcuVar4.zza) {
                                                            zzeiVar2.zzg(zzcv.zzc(bArr2, zzj6));
                                                            i50 = zzj6 + 4;
                                                        }
                                                    }
                                                }
                                                i33 = i36;
                                                i32 = i2;
                                                i34 = i82;
                                                i50 = i81;
                                                if (i50 == i81) {
                                                }
                                            }
                                            i33 = i36;
                                            i32 = i2;
                                            i34 = i82;
                                            if (i50 == i81) {
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            zzcuVar4 = zzcuVar8;
                                            i36 = i57;
                                            i35 = i79;
                                            unsafe5 = unsafe8;
                                            if (i58 == 2) {
                                                int i98 = zzcv.zza;
                                                zzcw zzcwVar = (zzcw) zzeoVar2;
                                                i50 = zzcv.zzj(bArr2, i81, zzcuVar4);
                                                int i99 = zzcuVar4.zza + i50;
                                                while (i50 < i99) {
                                                    i50 = zzcv.zzm(bArr2, i50, zzcuVar4);
                                                    zzcwVar.zze(zzcuVar4.zzb != 0);
                                                }
                                                if (i50 != i99) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i58 == 0) {
                                                    int i100 = zzcv.zza;
                                                    zzcw zzcwVar2 = (zzcw) zzeoVar2;
                                                    i50 = zzcv.zzm(bArr2, i81, zzcuVar4);
                                                    zzcwVar2.zze(zzcuVar4.zzb != 0);
                                                    while (i50 < i2) {
                                                        int zzj7 = zzcv.zzj(bArr2, i50, zzcuVar4);
                                                        if (i35 == zzcuVar4.zza) {
                                                            i50 = zzcv.zzm(bArr2, zzj7, zzcuVar4);
                                                            zzcwVar2.zze(zzcuVar4.zzb != 0);
                                                        }
                                                    }
                                                }
                                                i33 = i36;
                                                i32 = i2;
                                                i34 = i82;
                                                i50 = i81;
                                                if (i50 == i81) {
                                                }
                                            }
                                            i33 = i36;
                                            i32 = i2;
                                            i34 = i82;
                                            if (i50 == i81) {
                                            }
                                            break;
                                        case 26:
                                            i35 = i79;
                                            unsafe5 = unsafe8;
                                            if (i58 != 2) {
                                                i34 = i82;
                                                i33 = i57;
                                                zzcuVar4 = zzcuVar8;
                                                i32 = i2;
                                                i50 = i81;
                                                if (i50 == i81) {
                                                }
                                            } else if ((j & 536870912) == 0) {
                                                int zzj8 = zzcv.zzj(bArr2, i81, zzcuVar8);
                                                int i101 = zzcuVar8.zza;
                                                if (i101 < 0) {
                                                    throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i101 == 0) {
                                                    obj2 = "";
                                                    zzeoVar2.add(obj2);
                                                } else {
                                                    obj2 = "";
                                                    zzeoVar2.add(new String(bArr2, zzj8, i101, zzep.zza));
                                                    zzj8 += i101;
                                                }
                                                while (zzj8 < i2) {
                                                    int zzj9 = zzcv.zzj(bArr2, zzj8, zzcuVar8);
                                                    if (i35 == zzcuVar8.zza) {
                                                        zzj8 = zzcv.zzj(bArr2, zzj9, zzcuVar8);
                                                        int i102 = zzcuVar8.zza;
                                                        if (i102 < 0) {
                                                            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i102 == 0) {
                                                            zzeoVar2.add(obj2);
                                                        } else {
                                                            zzeoVar2.add(new String(bArr2, zzj8, i102, zzep.zza));
                                                            zzj8 += i102;
                                                        }
                                                    } else {
                                                        i34 = i82;
                                                        i50 = zzj8;
                                                        i33 = i57;
                                                        zzcuVar4 = zzcuVar8;
                                                        i32 = i2;
                                                        if (i50 == i81) {
                                                        }
                                                    }
                                                }
                                                i34 = i82;
                                                i50 = zzj8;
                                                i33 = i57;
                                                zzcuVar4 = zzcuVar8;
                                                i32 = i2;
                                                if (i50 == i81) {
                                                }
                                            } else {
                                                int zzj10 = zzcv.zzj(bArr2, i81, zzcuVar8);
                                                int i103 = zzcuVar8.zza;
                                                if (i103 < 0) {
                                                    throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i103 == 0) {
                                                    zzeoVar2.add("");
                                                    i82 = i82;
                                                } else {
                                                    int i104 = zzj10 + i103;
                                                    if (!zzhe.zzg(bArr2, zzj10, i104)) {
                                                        throw new zzer(str);
                                                    }
                                                    i82 = i82;
                                                    zzeoVar2.add(new String(bArr2, zzj10, i103, zzep.zza));
                                                    zzj10 = i104;
                                                }
                                                while (zzj10 < i2) {
                                                    int zzj11 = zzcv.zzj(bArr2, zzj10, zzcuVar8);
                                                    if (i35 == zzcuVar8.zza) {
                                                        zzj10 = zzcv.zzj(bArr2, zzj11, zzcuVar8);
                                                        int i105 = zzcuVar8.zza;
                                                        if (i105 < 0) {
                                                            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i105 == 0) {
                                                            zzeoVar2.add("");
                                                        } else {
                                                            int i106 = zzj10 + i105;
                                                            if (!zzhe.zzg(bArr2, zzj10, i106)) {
                                                                throw new zzer(str);
                                                            }
                                                            zzeoVar2.add(new String(bArr2, zzj10, i105, zzep.zza));
                                                            zzj10 = i106;
                                                        }
                                                    } else {
                                                        i50 = zzj10;
                                                        i33 = i57;
                                                        zzcuVar4 = zzcuVar8;
                                                        i32 = i2;
                                                        i34 = i82;
                                                        if (i50 == i81) {
                                                        }
                                                    }
                                                }
                                                i50 = zzj10;
                                                i33 = i57;
                                                zzcuVar4 = zzcuVar8;
                                                i32 = i2;
                                                i34 = i82;
                                                if (i50 == i81) {
                                                }
                                            }
                                            break;
                                        case 27:
                                            zzcuVar5 = zzcuVar8;
                                            i37 = i2;
                                            i38 = i82;
                                            i39 = i79;
                                            if (i58 == 2) {
                                                zzfpVar3 = this;
                                                i35 = i39;
                                                int zzf = zzcv.zzf(zzfpVar3.zzv(i38), i39, bArr, i81, i2, zzeoVar2, zzcuVar);
                                                i34 = i38;
                                                i81 = i81;
                                                unsafe5 = unsafe8;
                                                i33 = i57;
                                                i32 = i37;
                                                i50 = zzf;
                                                zzcuVar4 = zzcuVar5;
                                                if (i50 == i81) {
                                                }
                                            }
                                            zzfpVar3 = this;
                                            i35 = i39;
                                            unsafe5 = unsafe8;
                                            zzcu zzcuVar9 = zzcuVar5;
                                            i32 = i37;
                                            zzcuVar4 = zzcuVar9;
                                            int i107 = i38;
                                            i33 = i57;
                                            i34 = i107;
                                            i50 = i81;
                                            if (i50 == i81) {
                                            }
                                            break;
                                        case 28:
                                            zzcuVar5 = zzcuVar8;
                                            i37 = i2;
                                            i38 = i82;
                                            i39 = i79;
                                            if (i58 == 2) {
                                                int zzj12 = zzcv.zzj(bArr2, i81, zzcuVar5);
                                                int i108 = zzcuVar5.zza;
                                                if (i108 < 0) {
                                                    throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i108 > bArr2.length - zzj12) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i108 == 0) {
                                                    zzeoVar2.add(zzdf.zzb);
                                                } else {
                                                    zzeoVar2.add(zzdf.zzr(bArr2, zzj12, i108));
                                                    zzj12 += i108;
                                                }
                                                while (zzj12 < i37) {
                                                    int zzj13 = zzcv.zzj(bArr2, zzj12, zzcuVar5);
                                                    if (i39 == zzcuVar5.zza) {
                                                        zzj12 = zzcv.zzj(bArr2, zzj13, zzcuVar5);
                                                        int i109 = zzcuVar5.zza;
                                                        if (i109 < 0) {
                                                            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i109 > bArr2.length - zzj12) {
                                                            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i109 == 0) {
                                                            zzeoVar2.add(zzdf.zzb);
                                                        } else {
                                                            zzeoVar2.add(zzdf.zzr(bArr2, zzj12, i109));
                                                            zzj12 += i109;
                                                        }
                                                    } else {
                                                        i50 = zzj12;
                                                        i35 = i39;
                                                        unsafe5 = unsafe8;
                                                        zzfpVar3 = this;
                                                        zzcu zzcuVar10 = zzcuVar5;
                                                        i32 = i37;
                                                        zzcuVar4 = zzcuVar10;
                                                        int i110 = i38;
                                                        i33 = i57;
                                                        i34 = i110;
                                                        if (i50 == i81) {
                                                        }
                                                    }
                                                }
                                                i50 = zzj12;
                                                i35 = i39;
                                                unsafe5 = unsafe8;
                                                zzfpVar3 = this;
                                                zzcu zzcuVar102 = zzcuVar5;
                                                i32 = i37;
                                                zzcuVar4 = zzcuVar102;
                                                int i1102 = i38;
                                                i33 = i57;
                                                i34 = i1102;
                                                if (i50 == i81) {
                                                }
                                            }
                                            zzfpVar3 = this;
                                            i35 = i39;
                                            unsafe5 = unsafe8;
                                            zzcu zzcuVar92 = zzcuVar5;
                                            i32 = i37;
                                            zzcuVar4 = zzcuVar92;
                                            int i1072 = i38;
                                            i33 = i57;
                                            i34 = i1072;
                                            i50 = i81;
                                            if (i50 == i81) {
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i40 = i79;
                                            if (i58 == 2) {
                                                zzl = zzcv.zzg(bArr2, i81, zzeoVar2, zzcuVar8);
                                                zzcuVar5 = zzcuVar8;
                                                i37 = i2;
                                                i38 = i82;
                                            } else if (i58 == 0) {
                                                zzcuVar5 = zzcuVar8;
                                                i38 = i82;
                                                i37 = i2;
                                                zzl = zzcv.zzl(i40, bArr, i81, i2, zzeoVar2, zzcuVar);
                                            } else {
                                                zzfpVar3 = this;
                                                zzcuVar4 = zzcuVar8;
                                                i32 = i2;
                                                i33 = i57;
                                                i35 = i40;
                                                i34 = i82;
                                                unsafe5 = unsafe8;
                                                i50 = i81;
                                                if (i50 == i81) {
                                                }
                                            }
                                            zzel zzu2 = zzfpVar3.zzu(i38);
                                            zzgs zzgsVar = zzfpVar3.zzl;
                                            int i111 = zzgg.zza;
                                            if (zzu2 == null) {
                                                i41 = zzl;
                                            } else if (zzeoVar2 instanceof RandomAccess) {
                                                int size2 = zzeoVar2.size();
                                                i41 = zzl;
                                                Object obj4 = null;
                                                int i112 = 0;
                                                for (int i113 = 0; i113 < size2; i113++) {
                                                    int intValue = ((Integer) zzeoVar2.get(i113)).intValue();
                                                    if (zzu2.zza(intValue)) {
                                                        if (i113 != i112) {
                                                            zzeoVar2.set(i112, Integer.valueOf(intValue));
                                                        }
                                                        i112++;
                                                    } else {
                                                        obj4 = zzgg.zzn(obj3, i57, intValue, obj4, zzgsVar);
                                                    }
                                                }
                                                if (i112 != size2) {
                                                    zzeoVar2.subList(i112, size2).clear();
                                                }
                                            } else {
                                                i41 = zzl;
                                                Iterator it = zzeoVar2.iterator();
                                                Object obj5 = null;
                                                while (it.hasNext()) {
                                                    int intValue2 = ((Integer) it.next()).intValue();
                                                    if (!zzu2.zza(intValue2)) {
                                                        obj5 = zzgg.zzn(obj3, i57, intValue2, obj5, zzgsVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            zzfpVar3 = this;
                                            i50 = i41;
                                            i35 = i40;
                                            unsafe5 = unsafe8;
                                            zzcu zzcuVar1022 = zzcuVar5;
                                            i32 = i37;
                                            zzcuVar4 = zzcuVar1022;
                                            int i11022 = i38;
                                            i33 = i57;
                                            i34 = i11022;
                                            if (i50 == i81) {
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i40 = i79;
                                            if (i58 == 2) {
                                                int i114 = zzcv.zza;
                                                zzei zzeiVar3 = (zzei) zzeoVar2;
                                                zzj = zzcv.zzj(bArr2, i81, zzcuVar8);
                                                int i115 = zzcuVar8.zza + zzj;
                                                while (zzj < i115) {
                                                    zzj = zzcv.zzj(bArr2, zzj, zzcuVar8);
                                                    zzeiVar3.zzg(zzdj.zzb(zzcuVar8.zza));
                                                }
                                                if (zzj != i115) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i58 == 0) {
                                                    int i116 = zzcv.zza;
                                                    zzei zzeiVar4 = (zzei) zzeoVar2;
                                                    zzj = zzcv.zzj(bArr2, i81, zzcuVar8);
                                                    zzeiVar4.zzg(zzdj.zzb(zzcuVar8.zza));
                                                    while (zzj < i2) {
                                                        int zzj14 = zzcv.zzj(bArr2, zzj, zzcuVar8);
                                                        if (i40 == zzcuVar8.zza) {
                                                            zzj = zzcv.zzj(bArr2, zzj14, zzcuVar8);
                                                            zzeiVar4.zzg(zzdj.zzb(zzcuVar8.zza));
                                                        }
                                                    }
                                                }
                                                zzcuVar4 = zzcuVar8;
                                                i32 = i2;
                                                i33 = i57;
                                                i35 = i40;
                                                i34 = i82;
                                                unsafe5 = unsafe8;
                                                i50 = i81;
                                                if (i50 == i81) {
                                                }
                                            }
                                            zzcuVar4 = zzcuVar8;
                                            i50 = zzj;
                                            i32 = i2;
                                            i33 = i57;
                                            i35 = i40;
                                            i34 = i82;
                                            unsafe5 = unsafe8;
                                            if (i50 == i81) {
                                            }
                                            break;
                                        case 34:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                                            if (i58 == 2) {
                                                int i117 = zzcv.zza;
                                                zzfb zzfbVar5 = (zzfb) zzeoVar2;
                                                int zzj15 = zzcv.zzj(bArr2, i81, zzcuVar8);
                                                int i118 = zzcuVar8.zza + zzj15;
                                                while (zzj15 < i118) {
                                                    zzj15 = zzcv.zzm(bArr2, zzj15, zzcuVar8);
                                                    zzfbVar5.zzf(zzdj.zzc(zzcuVar8.zzb));
                                                }
                                                if (zzj15 != i118) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzcuVar4 = zzcuVar8;
                                                i50 = zzj15;
                                                i32 = i2;
                                                i33 = i57;
                                                i34 = i82;
                                                i35 = i79;
                                                unsafe5 = unsafe8;
                                                if (i50 == i81) {
                                                }
                                            } else if (i58 == 0) {
                                                int i119 = zzcv.zza;
                                                zzfb zzfbVar6 = (zzfb) zzeoVar2;
                                                zzj = zzcv.zzm(bArr2, i81, zzcuVar8);
                                                zzfbVar6.zzf(zzdj.zzc(zzcuVar8.zzb));
                                                while (true) {
                                                    if (zzj < i2) {
                                                        int zzj16 = zzcv.zzj(bArr2, zzj, zzcuVar8);
                                                        i40 = i79;
                                                        if (i40 == zzcuVar8.zza) {
                                                            zzj = zzcv.zzm(bArr2, zzj16, zzcuVar8);
                                                            zzfbVar6.zzf(zzdj.zzc(zzcuVar8.zzb));
                                                            i79 = i40;
                                                        }
                                                    } else {
                                                        i40 = i79;
                                                    }
                                                }
                                                zzcuVar4 = zzcuVar8;
                                                i50 = zzj;
                                                i32 = i2;
                                                i33 = i57;
                                                i35 = i40;
                                                i34 = i82;
                                                unsafe5 = unsafe8;
                                                if (i50 == i81) {
                                                }
                                            } else {
                                                zzcuVar4 = zzcuVar8;
                                                i32 = i2;
                                                i33 = i57;
                                                i34 = i82;
                                                i35 = i79;
                                                unsafe5 = unsafe8;
                                                i50 = i81;
                                                if (i50 == i81) {
                                                }
                                            }
                                            break;
                                        default:
                                            zzcuVar4 = zzcuVar8;
                                            i32 = i2;
                                            i33 = i57;
                                            i34 = i82;
                                            i35 = i79;
                                            unsafe5 = unsafe8;
                                            if (i58 == 3) {
                                                int i120 = (i35 & (-8)) | 4;
                                                zzge zzv = zzfpVar3.zzv(i34);
                                                i50 = zzcv.zzd(zzv, bArr, i81, i2, i120, zzcuVar);
                                                zzeoVar2.add(zzcuVar4.zzc);
                                                while (i50 < i32) {
                                                    int zzj17 = zzcv.zzj(bArr2, i50, zzcuVar4);
                                                    if (i35 == zzcuVar4.zza) {
                                                        i50 = zzcv.zzd(zzv, bArr, zzj17, i2, i120, zzcuVar);
                                                        zzeoVar2.add(zzcuVar4.zzc);
                                                    } else if (i50 == i81) {
                                                    }
                                                }
                                                if (i50 == i81) {
                                                }
                                            }
                                            i50 = i81;
                                            if (i50 == i81) {
                                            }
                                            break;
                                    }
                                } else {
                                    i29 = i82;
                                    zzcuVar3 = zzcuVar8;
                                    i30 = i57;
                                    if (zzr != 50) {
                                        obj3 = obj;
                                        Unsafe unsafe11 = zzb;
                                        unsafe2 = unsafe8;
                                        long j4 = iArr[i29 + 2] & 1048575;
                                        switch (zzr) {
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                                i11 = i79;
                                                i14 = i29;
                                                i43 = i81;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar;
                                                if (i58 == 1) {
                                                    i44 = i43 + 8;
                                                    unsafe11.putObject(obj3, j2, Double.valueOf(Double.longBitsToDouble(zzcv.zzq(bArr2, i43))));
                                                    unsafe11.putInt(obj3, j4, i15);
                                                    if (i44 == i43) {
                                                        i48 = i3;
                                                        i51 = i15;
                                                        i53 = i11;
                                                        i55 = i13;
                                                        i54 = i12;
                                                        i52 = i14;
                                                        unsafe7 = unsafe2;
                                                        i49 = 0;
                                                        i47 = i2;
                                                        zzcuVar7 = zzcuVar2;
                                                        i50 = i44;
                                                        zzfpVar3 = this;
                                                        break;
                                                    } else {
                                                        i10 = i44;
                                                        i4 = i3;
                                                        break;
                                                    }
                                                }
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                                i11 = i79;
                                                i14 = i29;
                                                i43 = i81;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar;
                                                if (i58 == 5) {
                                                    i44 = i43 + 4;
                                                    unsafe11.putObject(obj3, j2, Float.valueOf(Float.intBitsToFloat(zzcv.zzc(bArr2, i43))));
                                                    unsafe11.putInt(obj3, j4, i15);
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                                i11 = i79;
                                                i14 = i29;
                                                i43 = i81;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar;
                                                if (i58 == 0) {
                                                    i44 = zzcv.zzm(bArr2, i43, zzcuVar2);
                                                    unsafe11.putObject(obj3, j2, Long.valueOf(zzcuVar2.zzb));
                                                    unsafe11.putInt(obj3, j4, i15);
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                i11 = i79;
                                                i14 = i29;
                                                i43 = i81;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar;
                                                if (i58 == 0) {
                                                    i44 = zzcv.zzj(bArr2, i43, zzcuVar2);
                                                    unsafe11.putObject(obj3, j2, Integer.valueOf(zzcuVar2.zza));
                                                    unsafe11.putInt(obj3, j4, i15);
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case 56:
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                                                i11 = i79;
                                                i14 = i29;
                                                i43 = i81;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar;
                                                if (i58 == 1) {
                                                    i44 = i43 + 8;
                                                    unsafe11.putObject(obj3, j2, Long.valueOf(zzcv.zzq(bArr2, i43)));
                                                    unsafe11.putInt(obj3, j4, i15);
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                i11 = i79;
                                                i14 = i29;
                                                i43 = i81;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar;
                                                if (i58 == 5) {
                                                    i44 = i43 + 4;
                                                    unsafe11.putObject(obj3, j2, Integer.valueOf(zzcv.zzc(bArr2, i43)));
                                                    unsafe11.putInt(obj3, j4, i15);
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case 58:
                                                i11 = i79;
                                                i14 = i29;
                                                i43 = i81;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar;
                                                if (i58 == 0) {
                                                    i44 = zzcv.zzm(bArr2, i43, zzcuVar2);
                                                    unsafe11.putObject(obj3, j2, Boolean.valueOf(zzcuVar2.zzb != 0));
                                                    unsafe11.putInt(obj3, j4, i15);
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case 59:
                                                i11 = i79;
                                                i14 = i29;
                                                i43 = i81;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar;
                                                if (i58 == 2) {
                                                    int zzj18 = zzcv.zzj(bArr2, i43, zzcuVar2);
                                                    int i121 = zzcuVar2.zza;
                                                    if (i121 == 0) {
                                                        unsafe11.putObject(obj3, j2, "");
                                                    } else {
                                                        int i122 = zzj18 + i121;
                                                        if ((i59 & 536870912) != 0 && !zzhe.zzg(bArr2, zzj18, i122)) {
                                                            throw new zzer(str);
                                                        }
                                                        unsafe11.putObject(obj3, j2, new String(bArr2, zzj18, i121, zzep.zza));
                                                        zzj18 = i122;
                                                    }
                                                    unsafe11.putInt(obj3, j4, i15);
                                                    i44 = zzj18;
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case 60:
                                                zzcuVar6 = zzcuVar;
                                                i43 = i81;
                                                i45 = i29;
                                                if (i58 == 2) {
                                                    Object zzy = zzfpVar3.zzy(obj3, i30, i45);
                                                    unsafe2 = unsafe2;
                                                    i11 = i79;
                                                    int zzo = zzcv.zzo(zzy, zzfpVar3.zzv(i45), bArr, i43, i2, zzcuVar);
                                                    zzfpVar3.zzG(obj3, i30, i45, zzy);
                                                    i44 = zzo;
                                                    zzcuVar2 = zzcuVar6;
                                                    i14 = i45;
                                                    i15 = i30;
                                                    if (i44 == i43) {
                                                    }
                                                } else {
                                                    unsafe2 = unsafe2;
                                                    i11 = i79;
                                                    i14 = i45;
                                                    i15 = i30;
                                                    zzcuVar2 = zzcuVar6;
                                                    i44 = i43;
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                break;
                                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                                zzcuVar6 = zzcuVar;
                                                i46 = i79;
                                                unsafe6 = unsafe2;
                                                i43 = i81;
                                                i45 = i29;
                                                if (i58 == 2) {
                                                    zza2 = zzcv.zza(bArr2, i43, zzcuVar6);
                                                    unsafe11.putObject(obj3, j2, zzcuVar6.zzc);
                                                    unsafe11.putInt(obj3, j4, i30);
                                                    i44 = zza2;
                                                    i14 = i45;
                                                    unsafe2 = unsafe6;
                                                    i15 = i30;
                                                    zzcuVar2 = zzcuVar6;
                                                    i11 = i46;
                                                    if (i44 == i43) {
                                                    }
                                                } else {
                                                    i14 = i45;
                                                    unsafe2 = unsafe6;
                                                    i15 = i30;
                                                    zzcuVar2 = zzcuVar6;
                                                    i11 = i46;
                                                    i44 = i43;
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                break;
                                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                                zzcuVar6 = zzcuVar;
                                                unsafe6 = unsafe2;
                                                i43 = i81;
                                                i45 = i29;
                                                if (i58 == 0) {
                                                    zza2 = zzcv.zzj(bArr2, i43, zzcuVar6);
                                                    int i123 = zzcuVar6.zza;
                                                    zzel zzu3 = zzfpVar3.zzu(i45);
                                                    if (zzu3 == null || zzu3.zza(i123)) {
                                                        i46 = i79;
                                                        unsafe11.putObject(obj3, j2, Integer.valueOf(i123));
                                                        unsafe11.putInt(obj3, j4, i30);
                                                    } else {
                                                        i46 = i79;
                                                        zzd(obj).zzj(i46, Long.valueOf(i123));
                                                    }
                                                    i44 = zza2;
                                                    i14 = i45;
                                                    unsafe2 = unsafe6;
                                                    i15 = i30;
                                                    zzcuVar2 = zzcuVar6;
                                                    i11 = i46;
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                unsafe2 = unsafe6;
                                                i11 = i79;
                                                i14 = i45;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar6;
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                                zzcuVar6 = zzcuVar;
                                                unsafe6 = unsafe2;
                                                i43 = i81;
                                                i45 = i29;
                                                if (i58 == 0) {
                                                    int zzj19 = zzcv.zzj(bArr2, i43, zzcuVar6);
                                                    unsafe11.putObject(obj3, j2, Integer.valueOf(zzdj.zzb(zzcuVar6.zza)));
                                                    unsafe11.putInt(obj3, j4, i30);
                                                    i44 = zzj19;
                                                    unsafe2 = unsafe6;
                                                    i11 = i79;
                                                    i14 = i45;
                                                    i15 = i30;
                                                    zzcuVar2 = zzcuVar6;
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                unsafe2 = unsafe6;
                                                i11 = i79;
                                                i14 = i45;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar6;
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                                zzcuVar6 = zzcuVar;
                                                unsafe6 = unsafe2;
                                                i43 = i81;
                                                i45 = i29;
                                                if (i58 == 0) {
                                                    int zzm3 = zzcv.zzm(bArr2, i43, zzcuVar6);
                                                    unsafe11.putObject(obj3, j2, Long.valueOf(zzdj.zzc(zzcuVar6.zzb)));
                                                    unsafe11.putInt(obj3, j4, i30);
                                                    i44 = zzm3;
                                                    unsafe2 = unsafe6;
                                                    i11 = i79;
                                                    i14 = i45;
                                                    i15 = i30;
                                                    zzcuVar2 = zzcuVar6;
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                unsafe2 = unsafe6;
                                                i11 = i79;
                                                i14 = i45;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar6;
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                            case 68:
                                                if (i58 == 3) {
                                                    Object zzy2 = zzfpVar3.zzy(obj3, i30, i29);
                                                    int zzn2 = zzcv.zzn(zzy2, zzfpVar3.zzv(i29), bArr, i81, i2, (i79 & (-8)) | 4, zzcuVar);
                                                    zzfpVar3.zzG(obj3, i30, i29, zzy2);
                                                    i15 = i30;
                                                    zzcuVar2 = zzcuVar;
                                                    i43 = i81;
                                                    i44 = zzn2;
                                                    i11 = i79;
                                                    i14 = i29;
                                                    if (i44 == i43) {
                                                    }
                                                }
                                                break;
                                            default:
                                                i11 = i79;
                                                i14 = i29;
                                                i43 = i81;
                                                i15 = i30;
                                                zzcuVar2 = zzcuVar;
                                                i44 = i43;
                                                if (i44 == i43) {
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i58 == 2) {
                                            Unsafe unsafe12 = zzb;
                                            Object zzw = zzfpVar3.zzw(i29);
                                            Object object = unsafe12.getObject(obj, j2);
                                            if (!((zzfg) object).zze()) {
                                                zzfg zzb2 = zzfg.zza().zzb();
                                                zzfh.zza(zzb2, object);
                                                unsafe12.putObject(obj, j2, zzb2);
                                            }
                                            throw null;
                                        }
                                        i31 = i79;
                                        obj3 = obj;
                                    }
                                }
                            } else if (i58 == 2) {
                                zzeo zzeoVar3 = (zzeo) unsafe8.getObject(obj3, j2);
                                if (!zzeoVar3.zzc()) {
                                    int size3 = zzeoVar3.size();
                                    zzeoVar3 = zzeoVar3.zzd(size3 == 0 ? 10 : size3 + size3);
                                    unsafe8.putObject(obj3, j2, zzeoVar3);
                                }
                                zzeo zzeoVar4 = zzeoVar3;
                                i51 = i57;
                                int zzf2 = zzcv.zzf(zzfpVar3.zzv(i80), i79, bArr, i81, i2, zzeoVar4, zzcuVar);
                                i48 = i3;
                                zzcuVar7 = zzcuVar8;
                                unsafe7 = unsafe8;
                                i50 = zzf2;
                                i52 = i80;
                                i47 = i2;
                                i55 = i13;
                                i54 = i12;
                                i53 = i79;
                                i49 = 0;
                            } else {
                                zzcuVar3 = zzcuVar8;
                                i29 = i80;
                                i30 = i57;
                                i31 = i79;
                            }
                            i4 = i3;
                            i10 = i81;
                            i14 = i29;
                            unsafe2 = unsafe8;
                            i15 = i30;
                            i11 = i31;
                            zzcuVar2 = zzcuVar3;
                        }
                    }
                    if (i11 == i4 || i4 == 0) {
                        if (this.zzh) {
                            zzds zzdsVar = zzcuVar2.zzd;
                            int i124 = zzds.zzb;
                            int i125 = zzfu.zza;
                            if (zzdsVar != zzds.zza) {
                                zzfm zzfmVar = this.zzg;
                                zzgs zzgsVar2 = this.zzl;
                                zzds zzdsVar2 = zzcuVar2.zzd;
                                int i126 = zzcv.zza;
                                zzef zzb3 = zzdsVar2.zzb(zzfmVar, i15);
                                if (zzb3 == null) {
                                    i50 = zzcv.zzi(i11, bArr, i10, i2, zzd(obj), zzcuVar);
                                    i18 = i2;
                                    i16 = i15;
                                    zzfpVar2 = this;
                                    i17 = i11;
                                    unsafe3 = unsafe2;
                                } else {
                                    zzed zzedVar = (zzed) obj3;
                                    zzedVar.zzc();
                                    i16 = i15;
                                    i17 = i11;
                                    i50 = zzcv.zzb(i11, bArr, i10, i2, zzedVar, zzb3, zzgsVar2, zzcuVar);
                                    unsafe3 = unsafe2;
                                    zzfpVar2 = this;
                                    i18 = i2;
                                }
                                bArr2 = bArr;
                                zzcuVar7 = zzcuVar;
                                i48 = i4;
                                i47 = i18;
                                unsafe7 = unsafe3;
                                zzfpVar3 = zzfpVar2;
                                i51 = i16;
                                i55 = i13;
                                i54 = i12;
                                i52 = i14;
                                i53 = i17;
                                i49 = 0;
                            }
                        }
                        i16 = i15;
                        i17 = i11;
                        unsafe3 = unsafe2;
                        zzfpVar2 = this;
                        i18 = i2;
                        i50 = zzcv.zzi(i17, bArr, i10, i2, zzd(obj), zzcuVar);
                        bArr2 = bArr;
                        zzcuVar7 = zzcuVar;
                        i48 = i4;
                        i47 = i18;
                        unsafe7 = unsafe3;
                        zzfpVar3 = zzfpVar2;
                        i51 = i16;
                        i55 = i13;
                        i54 = i12;
                        i52 = i14;
                        i53 = i17;
                        i49 = 0;
                    } else {
                        zzfpVar = this;
                        i5 = i2;
                        i50 = i10;
                        i53 = i11;
                        i55 = i13;
                        i54 = i12;
                        unsafe = unsafe2;
                    }
                } else {
                    zzq = zzfpVar3.zzq(i57, i49);
                }
                i9 = zzq;
                i8 = -1;
                if (i9 != i8) {
                }
                if (i11 == i4) {
                }
                if (this.zzh) {
                }
                i16 = i15;
                i17 = i11;
                unsafe3 = unsafe2;
                zzfpVar2 = this;
                i18 = i2;
                i50 = zzcv.zzi(i17, bArr, i10, i2, zzd(obj), zzcuVar);
                bArr2 = bArr;
                zzcuVar7 = zzcuVar;
                i48 = i4;
                i47 = i18;
                unsafe7 = unsafe3;
                zzfpVar3 = zzfpVar2;
                i51 = i16;
                i55 = i13;
                i54 = i12;
                i52 = i14;
                i53 = i17;
                i49 = 0;
            } else {
                zzfpVar = zzfpVar3;
                unsafe = unsafe7;
                i4 = i48;
                i5 = i47;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final Object zze() {
        return ((zzeh) this.zzg).zzK();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final void zzf(Object obj) {
        if (zzL(obj)) {
            if (obj instanceof zzeh) {
                zzeh zzehVar = (zzeh) obj;
                zzehVar.zzW(Integer.MAX_VALUE);
                zzehVar.zza = 0;
                zzehVar.zzU();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int zzs = zzs(i);
                int i2 = 1048575 & zzs;
                int zzr = zzr(zzs);
                long j = i2;
                if (zzr != 9) {
                    if (zzr != 60 && zzr != 68) {
                        switch (zzr) {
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
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                            case 30:
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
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
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                ((zzeo) zzgz.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzfg) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzM(obj, this.zzc[i], i)) {
                        zzv(i).zzf(zzb.getObject(obj, j));
                    }
                }
                if (zzI(obj, i)) {
                    zzv(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzl.zza(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzs = zzs(i);
            int i2 = 1048575 & zzs;
            int[] iArr = this.zzc;
            int zzr = zzr(zzs);
            int i3 = iArr[i];
            long j = i2;
            switch (zzr) {
                case 0:
                    if (zzI(obj2, i)) {
                        zzgz.zzo(obj, j, zzgz.zza(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzI(obj2, i)) {
                        zzgz.zzp(obj, j, zzgz.zzb(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzI(obj2, i)) {
                        zzgz.zzr(obj, j, zzgz.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzI(obj2, i)) {
                        zzgz.zzr(obj, j, zzgz.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzI(obj2, i)) {
                        zzgz.zzq(obj, j, zzgz.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzI(obj2, i)) {
                        zzgz.zzr(obj, j, zzgz.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzI(obj2, i)) {
                        zzgz.zzq(obj, j, zzgz.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzI(obj2, i)) {
                        zzgz.zzm(obj, j, zzgz.zzw(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzI(obj2, i)) {
                        zzgz.zzs(obj, j, zzgz.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzB(obj, obj2, i);
                    break;
                case 10:
                    if (zzI(obj2, i)) {
                        zzgz.zzs(obj, j, zzgz.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzI(obj2, i)) {
                        zzgz.zzq(obj, j, zzgz.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzI(obj2, i)) {
                        zzgz.zzq(obj, j, zzgz.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzI(obj2, i)) {
                        zzgz.zzq(obj, j, zzgz.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzI(obj2, i)) {
                        zzgz.zzr(obj, j, zzgz.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzI(obj2, i)) {
                        zzgz.zzq(obj, j, zzgz.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzI(obj2, i)) {
                        zzgz.zzr(obj, j, zzgz.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzB(obj, obj2, i);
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
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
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
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    zzeo zzeoVar = (zzeo) zzgz.zzf(obj, j);
                    zzeo zzeoVar2 = (zzeo) zzgz.zzf(obj2, j);
                    int size = zzeoVar.size();
                    int size2 = zzeoVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzeoVar.zzc()) {
                            zzeoVar = zzeoVar.zzd(size2 + size);
                        }
                        zzeoVar.addAll(zzeoVar2);
                    }
                    if (size > 0) {
                        zzeoVar2 = zzeoVar;
                    }
                    zzgz.zzs(obj, j, zzeoVar2);
                    break;
                case 50:
                    int i4 = zzgg.zza;
                    zzgz.zzs(obj, j, zzfh.zza(zzgz.zzf(obj, j), zzgz.zzf(obj2, j)));
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzM(obj2, i3, i)) {
                        zzgz.zzs(obj, j, zzgz.zzf(obj2, j));
                        zzE(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzC(obj, obj2, i);
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case 62:
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                case 64:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzM(obj2, i3, i)) {
                        zzgz.zzs(obj, j, zzgz.zzf(obj2, j));
                        zzE(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzC(obj, obj2, i);
                    break;
            }
        }
        zzgg.zzp(this.zzl, obj, obj2);
        if (this.zzh) {
            zzgg.zzo(this.zzm, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzcu zzcuVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzcuVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzi(Object obj, zzhh zzhhVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int[] iArr;
        int i;
        int i2;
        Map.Entry entry2;
        int i3;
        Iterator it2;
        int[] iArr2;
        Map.Entry entry3;
        if (this.zzh) {
            zzdx zzdxVar = ((zzed) obj).zzb;
            if (!zzdxVar.zza.isEmpty()) {
                Iterator zzf = zzdxVar.zzf();
                entry = (Map.Entry) zzf.next();
                it = zzf;
                iArr = this.zzc;
                Unsafe unsafe = zzb;
                int i4 = 1048575;
                int i5 = 0;
                i = 0;
                while (i < iArr.length) {
                    int zzs = zzs(i);
                    int[] iArr3 = this.zzc;
                    int zzr = zzr(zzs);
                    int i6 = iArr3[i];
                    if (zzr <= 17) {
                        int i7 = iArr3[i + 2];
                        int i8 = i7 & 1048575;
                        if (i8 != i4) {
                            if (i8 == 1048575) {
                                entry3 = entry;
                                i5 = 0;
                            } else {
                                entry3 = entry;
                                i5 = unsafe.getInt(obj, i8);
                            }
                            i4 = i8;
                        } else {
                            entry3 = entry;
                        }
                        i3 = 1 << (i7 >>> 20);
                        i2 = i5;
                        entry2 = entry3;
                    } else {
                        i2 = i5;
                        entry2 = entry;
                        i3 = 0;
                    }
                    int i9 = i4;
                    while (entry2 != null && ((zzee) entry2.getKey()).zza <= i6) {
                        this.zzm.zzb(zzhhVar, entry2);
                        entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    long j = zzs & 1048575;
                    switch (zzr) {
                        case 0:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzf(i6, zzgz.zza(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 1:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzo(i6, zzgz.zzb(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 2:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzt(i6, unsafe.getLong(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 3:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzK(i6, unsafe.getLong(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 4:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzr(i6, unsafe.getInt(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 5:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzm(i6, unsafe.getLong(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 6:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzk(i6, unsafe.getInt(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 7:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzb(i6, zzgz.zzw(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 8:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzO(i6, unsafe.getObject(obj, j), zzhhVar);
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 9:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzv(i6, unsafe.getObject(obj, j), zzv(i));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 10:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzd(i6, (zzdf) unsafe.getObject(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 11:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzI(i6, unsafe.getInt(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 12:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzi(i6, unsafe.getInt(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 13:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzx(i6, unsafe.getInt(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 14:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzz(i6, unsafe.getLong(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 15:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzB(i6, unsafe.getInt(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 16:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzD(i6, unsafe.getLong(obj, j));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 17:
                            it2 = it;
                            iArr2 = iArr;
                            if (zzJ(obj, i, i9, i2, i3)) {
                                zzhhVar.zzq(i6, unsafe.getObject(obj, j), zzv(i));
                            }
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 18:
                            zzgg.zzr(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 19:
                            zzgg.zzv(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 20:
                            zzgg.zzx(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 21:
                            zzgg.zzD(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 22:
                            zzgg.zzw(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 23:
                            zzgg.zzu(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 24:
                            zzgg.zzt(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 25:
                            zzgg.zzq(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 26:
                            int i10 = this.zzc[i];
                            List list = (List) unsafe.getObject(obj, j);
                            int i11 = zzgg.zza;
                            if (list != null && !list.isEmpty()) {
                                zzhhVar.zzH(i10, list);
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                            break;
                        case 27:
                            int i12 = this.zzc[i];
                            List list2 = (List) unsafe.getObject(obj, j);
                            zzge zzv = zzv(i);
                            int i13 = zzgg.zza;
                            if (list2 != null && !list2.isEmpty()) {
                                for (int i14 = 0; i14 < list2.size(); i14++) {
                                    ((zzdo) zzhhVar).zzv(i12, list2.get(i14), zzv);
                                }
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                            break;
                        case 28:
                            int i15 = this.zzc[i];
                            List list3 = (List) unsafe.getObject(obj, j);
                            int i16 = zzgg.zza;
                            if (list3 != null && !list3.isEmpty()) {
                                zzhhVar.zze(i15, list3);
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                            zzgg.zzC(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 30:
                            zzgg.zzs(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                            zzgg.zzy(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 32:
                            zzgg.zzz(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 33:
                            zzgg.zzA(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 34:
                            zzgg.zzB(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, false);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 35:
                            zzgg.zzr(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 36:
                            zzgg.zzv(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 37:
                            zzgg.zzx(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 38:
                            zzgg.zzD(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 39:
                            zzgg.zzw(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 40:
                            zzgg.zzu(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 41:
                            zzgg.zzt(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 42:
                            zzgg.zzq(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 43:
                            zzgg.zzC(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 44:
                            zzgg.zzs(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 45:
                            zzgg.zzy(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 46:
                            zzgg.zzz(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 47:
                            zzgg.zzA(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                            zzgg.zzB(this.zzc[i], (List) unsafe.getObject(obj, j), zzhhVar, true);
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                            int i17 = this.zzc[i];
                            List list4 = (List) unsafe.getObject(obj, j);
                            zzge zzv2 = zzv(i);
                            int i18 = zzgg.zza;
                            if (list4 != null && !list4.isEmpty()) {
                                for (int i19 = 0; i19 < list4.size(); i19++) {
                                    ((zzdo) zzhhVar).zzq(i17, list4.get(i19), zzv2);
                                }
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                            break;
                        case 50:
                            if (unsafe.getObject(obj, j) != null) {
                                throw null;
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzf(i6, zzm(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzo(i6, zzn(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzt(i6, zzt(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzK(i6, zzt(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 55:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzr(i6, zzo(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 56:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzm(i6, zzt(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 57:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzk(i6, zzo(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 58:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzb(i6, zzN(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 59:
                            if (zzM(obj, i6, i)) {
                                zzO(i6, unsafe.getObject(obj, j), zzhhVar);
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 60:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzv(i6, unsafe.getObject(obj, j), zzv(i));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzd(i6, (zzdf) unsafe.getObject(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 62:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzI(i6, zzo(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzi(i6, zzo(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 64:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzx(i6, zzo(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzz(i6, zzt(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzB(i6, zzo(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzD(i6, zzt(obj, j));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        case 68:
                            if (zzM(obj, i6, i)) {
                                zzhhVar.zzq(i6, unsafe.getObject(obj, j), zzv(i));
                            }
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                        default:
                            it2 = it;
                            iArr2 = iArr;
                            i += 3;
                            i4 = i9;
                            entry = entry2;
                            it = it2;
                            iArr = iArr2;
                            i5 = i2;
                    }
                }
                Iterator it3 = it;
                while (entry != null) {
                    this.zzm.zzb(zzhhVar, entry);
                    entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
                }
                ((zzeh) obj).zzc.zzl(zzhhVar);
            }
        }
        entry = null;
        it = null;
        iArr = this.zzc;
        Unsafe unsafe2 = zzb;
        int i42 = 1048575;
        int i52 = 0;
        i = 0;
        while (i < iArr.length) {
        }
        Iterator it32 = it;
        while (entry != null) {
        }
        ((zzeh) obj).zzc.zzl(zzhhVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final boolean zzj(Object obj, Object obj2) {
        boolean zzE;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzs = zzs(i);
            long j = zzs & 1048575;
            switch (zzr(zzs)) {
                case 0:
                    if (zzH(obj, obj2, i) && Double.doubleToLongBits(zzgz.zza(obj, j)) == Double.doubleToLongBits(zzgz.zza(obj2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzH(obj, obj2, i) && Float.floatToIntBits(zzgz.zzb(obj, j)) == Float.floatToIntBits(zzgz.zzb(obj2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzH(obj, obj2, i) && zzgz.zzd(obj, j) == zzgz.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzH(obj, obj2, i) && zzgz.zzd(obj, j) == zzgz.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzH(obj, obj2, i) && zzgz.zzc(obj, j) == zzgz.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzH(obj, obj2, i) && zzgz.zzd(obj, j) == zzgz.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzH(obj, obj2, i) && zzgz.zzc(obj, j) == zzgz.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzH(obj, obj2, i) && zzgz.zzw(obj, j) == zzgz.zzw(obj2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzH(obj, obj2, i) && zzgg.zzE(zzgz.zzf(obj, j), zzgz.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zzH(obj, obj2, i) && zzgg.zzE(zzgz.zzf(obj, j), zzgz.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzH(obj, obj2, i) && zzgg.zzE(zzgz.zzf(obj, j), zzgz.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzH(obj, obj2, i) && zzgz.zzc(obj, j) == zzgz.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzH(obj, obj2, i) && zzgz.zzc(obj, j) == zzgz.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzH(obj, obj2, i) && zzgz.zzc(obj, j) == zzgz.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzH(obj, obj2, i) && zzgz.zzd(obj, j) == zzgz.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzH(obj, obj2, i) && zzgz.zzc(obj, j) == zzgz.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzH(obj, obj2, i) && zzgz.zzd(obj, j) == zzgz.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzH(obj, obj2, i) && zzgg.zzE(zzgz.zzf(obj, j), zzgz.zzf(obj2, j))) {
                        continue;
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
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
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
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    zzE = zzgg.zzE(zzgz.zzf(obj, j), zzgz.zzf(obj2, j));
                    break;
                case 50:
                    zzE = zzgg.zzE(zzgz.zzf(obj, j), zzgz.zzf(obj2, j));
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case 62:
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                case 64:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                case 68:
                    long zzp = zzp(i) & 1048575;
                    if (zzgz.zzc(obj, zzp) == zzgz.zzc(obj2, zzp) && zzgg.zzE(zzgz.zzf(obj, j), zzgz.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzE) {
                return false;
            }
        }
        if (!((zzeh) obj).zzc.equals(((zzeh) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzed) obj).zzb.equals(((zzed) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzge
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i6 = iArr[i5];
            int i7 = iArr2[i6];
            int zzs = zzs(i6);
            int i8 = this.zzc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = zzb.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i3;
                i2 = i4;
            }
            if ((268435456 & zzs) != 0 && !zzJ(obj, i6, i, i2, i10)) {
                return false;
            }
            int zzr = zzr(zzs);
            if (zzr != 9 && zzr != 17) {
                if (zzr != 27) {
                    if (zzr == 60 || zzr == 68) {
                        if (zzM(obj, i7, i6) && !zzK(obj, zzs, zzv(i6))) {
                            return false;
                        }
                    } else if (zzr != 49) {
                        if (zzr == 50 && !((zzfg) zzgz.zzf(obj, zzs & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzgz.zzf(obj, zzs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzge zzv = zzv(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzv.zzk(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (zzJ(obj, i6, i, i2, i10) && !zzK(obj, zzs, zzv(i6))) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzed) obj).zzb.zzk();
    }
}
