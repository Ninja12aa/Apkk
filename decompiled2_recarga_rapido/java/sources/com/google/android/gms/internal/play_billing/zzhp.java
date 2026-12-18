package com.google.android.gms.internal.play_billing;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzhp<T> implements zzhw<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzis.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhm zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzil zzl;
    private final zzfu zzm;

    private zzhp(int[] iArr, Object[] objArr, int i, int i2, zzhm zzhmVar, boolean z, int[] iArr2, int i3, int i4, zzhr zzhrVar, zzgv zzgvVar, zzil zzilVar, zzfu zzfuVar, zzhh zzhhVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzfuVar != null && (zzhmVar instanceof zzgd)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzilVar;
        this.zzm = zzfuVar;
        this.zzg = zzhmVar;
    }

    private final void zzA(Object obj, Object obj2, int i) {
        if (zzH(obj2, i)) {
            int zzq = zzq(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzq;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzhw zzt = zzt(i);
            if (!zzH(obj, i)) {
                if (!zzK(object)) {
                    unsafe.putObject(obj, j, object);
                } else {
                    Object zze = zzt.zze();
                    zzt.zzg(zze, object);
                    unsafe.putObject(obj, j, zze);
                }
                zzC(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzK(object2)) {
                Object zze2 = zzt.zze();
                zzt.zzg(zze2, object2);
                unsafe.putObject(obj, j, zze2);
                object2 = zze2;
            }
            zzt.zzg(object2, object);
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzM(obj2, i2, i)) {
            int zzq = zzq(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = zzq;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            zzhw zzt = zzt(i);
            if (!zzM(obj, i2, i)) {
                if (!zzK(object)) {
                    unsafe.putObject(obj, j, object);
                } else {
                    Object zze = zzt.zze();
                    zzt.zzg(zze, object);
                    unsafe.putObject(obj, j, zze);
                }
                zzD(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzK(object2)) {
                Object zze2 = zzt.zze();
                zzt.zzg(zze2, object2);
                unsafe.putObject(obj, j, zze2);
                object2 = zze2;
            }
            zzt.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, int i) {
        int zzn = zzn(i);
        long j = 1048575 & zzn;
        if (j == 1048575) {
            return;
        }
        zzis.zzq(obj, j, (1 << (zzn >>> 20)) | zzis.zzc(obj, j));
    }

    private final void zzD(Object obj, int i, int i2) {
        zzis.zzq(obj, zzn(i2) & 1048575, i);
    }

    private final void zzE(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzq(i) & 1048575, obj2);
        zzC(obj, i);
    }

    private final void zzF(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzq(i2) & 1048575, obj2);
        zzD(obj, i, i2);
    }

    private final boolean zzG(Object obj, Object obj2, int i) {
        return zzH(obj, i) == zzH(obj2, i);
    }

    private final boolean zzH(Object obj, int i) {
        int zzn = zzn(i);
        long j = zzn & 1048575;
        if (j != 1048575) {
            return (zzis.zzc(obj, j) & (1 << (zzn >>> 20))) != 0;
        }
        int zzq = zzq(i);
        long j2 = zzq & 1048575;
        switch (zzp(zzq)) {
            case 0:
                return Double.doubleToRawLongBits(zzis.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzis.zzb(obj, j2)) != 0;
            case 2:
                return zzis.zzd(obj, j2) != 0;
            case 3:
                return zzis.zzd(obj, j2) != 0;
            case 4:
                return zzis.zzc(obj, j2) != 0;
            case 5:
                return zzis.zzd(obj, j2) != 0;
            case 6:
                return zzis.zzc(obj, j2) != 0;
            case 7:
                return zzis.zzw(obj, j2);
            case 8:
                Object zzf = zzis.zzf(obj, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzfg) {
                    return !zzfg.zza.equals(zzf);
                }
                return zzN();
            case 9:
                return zzis.zzf(obj, j2) != null;
            case 10:
                return !zzfg.zza.equals(zzis.zzf(obj, j2));
            case 11:
                return zzis.zzc(obj, j2) != 0;
            case 12:
                return zzis.zzc(obj, j2) != 0;
            case 13:
                return zzis.zzc(obj, j2) != 0;
            case 14:
                return zzis.zzd(obj, j2) != 0;
            case 15:
                return zzis.zzc(obj, j2) != 0;
            case 16:
                return zzis.zzd(obj, j2) != 0;
            case 17:
                return zzis.zzf(obj, j2) != null;
            default:
                return zzN();
        }
    }

    private final boolean zzI(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzH(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzJ(Object obj, int i, zzhw zzhwVar) {
        return zzhwVar.zzk(zzis.zzf(obj, i & 1048575));
    }

    private static boolean zzK(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgg) {
            return ((zzgg) obj).zzF();
        }
        return true;
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        long zzn = zzn(i) & 1048575;
        return zzis.zzc(obj, zzn) == zzis.zzc(obj2, zzn);
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzis.zzc(obj, (long) (zzn(i2) & 1048575)) == i;
    }

    private boolean zzN() {
        throw new IllegalArgumentException();
    }

    private static final int zzO(byte[] bArr, int i, int i2, zzjb zzjbVar, Class cls, zzeu zzeuVar) throws IOException {
        int i3;
        zzjb zzjbVar2 = zzjb.DOUBLE;
        switch (zzjbVar) {
            case DOUBLE:
                i3 = i + 8;
                zzeuVar.zzc = Double.valueOf(Double.longBitsToDouble(zzev.zzp(bArr, i)));
                break;
            case FLOAT:
                i3 = i + 4;
                zzeuVar.zzc = Float.valueOf(Float.intBitsToFloat(zzev.zzb(bArr, i)));
                break;
            case INT64:
            case UINT64:
                int zzl = zzev.zzl(bArr, i, zzeuVar);
                zzeuVar.zzc = Long.valueOf(zzeuVar.zzb);
                return zzl;
            case INT32:
            case UINT32:
            case ENUM:
                int zzi = zzev.zzi(bArr, i, zzeuVar);
                zzeuVar.zzc = Integer.valueOf(zzeuVar.zza);
                return zzi;
            case FIXED64:
            case SFIXED64:
                i3 = i + 8;
                zzeuVar.zzc = Long.valueOf(zzev.zzp(bArr, i));
                break;
            case FIXED32:
            case SFIXED32:
                i3 = i + 4;
                zzeuVar.zzc = Integer.valueOf(zzev.zzb(bArr, i));
                break;
            case BOOL:
                int zzl2 = zzev.zzl(bArr, i, zzeuVar);
                zzeuVar.zzc = Boolean.valueOf(zzeuVar.zzb != 0);
                return zzl2;
            case STRING:
                return zzev.zzg(bArr, i, zzeuVar);
            case GROUP:
            default:
                throw new RuntimeException("unsupported field type.");
            case MESSAGE:
                return zzev.zzd(zzht.zza().zzb(cls), bArr, i, i2, zzeuVar);
            case BYTES:
                return zzev.zza(bArr, i, zzeuVar);
            case SINT32:
                int zzi2 = zzev.zzi(bArr, i, zzeuVar);
                zzeuVar.zzc = Integer.valueOf(zzfk.zzb(zzeuVar.zza));
                return zzi2;
            case SINT64:
                int zzl3 = zzev.zzl(bArr, i, zzeuVar);
                zzeuVar.zzc = Long.valueOf(zzfk.zzc(zzeuVar.zzb));
                return zzl3;
        }
        return i3;
    }

    private static final void zzP(int i, Object obj, zzjd zzjdVar) throws IOException {
        if (obj instanceof String) {
            zzjdVar.zzH(i, (String) obj);
        } else {
            zzjdVar.zzd(i, (zzfg) obj);
        }
    }

    static zzim zzd(Object obj) {
        zzgg zzggVar = (zzgg) obj;
        zzim zzimVar = zzggVar.zzc;
        if (zzimVar != zzim.zzc()) {
            return zzimVar;
        }
        zzim zzf = zzim.zzf();
        zzggVar.zzc = zzf;
        return zzf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzhp zzl(Class cls, zzhj zzhjVar, zzhr zzhrVar, zzgv zzgvVar, zzil zzilVar, zzfu zzfuVar, zzhh zzhhVar) {
        int i;
        int charAt;
        int charAt2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        char charAt3;
        int i8;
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
        int i16;
        int i17;
        int i18;
        int i19;
        zzhv zzhvVar;
        String str;
        int objectFieldOffset;
        int i20;
        int i21;
        int i22;
        Field zzy;
        int i23;
        char charAt10;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field zzy2;
        Object obj2;
        Field zzy3;
        int i28;
        char charAt11;
        int i29;
        char charAt12;
        int i30;
        char charAt13;
        int i31;
        char charAt14;
        if (zzhjVar instanceof zzhv) {
            zzhv zzhvVar2 = (zzhv) zzhjVar;
            String zzd = zzhvVar2.zzd();
            int length = zzd.length();
            char c = 55296;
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
                    i31 = i33 + 1;
                    charAt14 = zzd.charAt(i33);
                    if (charAt14 < 55296) {
                        break;
                    }
                    i34 |= (charAt14 & 8191) << i35;
                    i35 += 13;
                    i33 = i31;
                }
                charAt15 = i34 | (charAt14 << i35);
                i33 = i31;
            }
            if (charAt15 == 0) {
                i6 = 0;
                charAt = 0;
                charAt2 = 0;
                i5 = 0;
                i3 = 0;
                i2 = 0;
                iArr = zza;
                i4 = 0;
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
                charAt2 = zzd.charAt(i48);
                if (charAt2 >= 55296) {
                    int i52 = charAt2 & 8191;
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
                    charAt2 = i52 | (charAt4 << i53);
                    i51 = i9;
                }
                int i54 = i51 + 1;
                if (zzd.charAt(i51) >= 55296) {
                    while (true) {
                        i8 = i54 + 1;
                        if (zzd.charAt(i54) < 55296) {
                            break;
                        }
                        i54 = i8;
                    }
                    i54 = i8;
                }
                int i55 = i54 + 1;
                int charAt20 = zzd.charAt(i54);
                if (charAt20 >= 55296) {
                    int i56 = charAt20 & 8191;
                    int i57 = 13;
                    while (true) {
                        i7 = i55 + 1;
                        charAt3 = zzd.charAt(i55);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i56 |= (charAt3 & 8191) << i57;
                        i57 += 13;
                        i55 = i7;
                    }
                    charAt20 = i56 | (charAt3 << i57);
                    i55 = i7;
                }
                int i58 = charAt16 + charAt16 + charAt17;
                int[] iArr2 = new int[charAt20 + charAt2 + charAt16];
                i2 = charAt20;
                i3 = charAt19;
                i4 = charAt16;
                i33 = i55;
                i5 = charAt18;
                i6 = i58;
                iArr = iArr2;
            }
            Unsafe unsafe = zzb;
            Object[] zze = zzhvVar2.zze();
            Class<?> cls2 = zzhvVar2.zza().getClass();
            int i59 = i2 + charAt2;
            int i60 = charAt + charAt;
            int[] iArr3 = new int[charAt * 3];
            Object[] objArr = new Object[i60];
            int i61 = i2;
            int i62 = i59;
            int i63 = 0;
            int i64 = 0;
            while (i33 < length) {
                int i65 = i33 + 1;
                int charAt21 = zzd.charAt(i33);
                if (charAt21 >= c) {
                    int i66 = charAt21 & 8191;
                    int i67 = i65;
                    int i68 = 13;
                    while (true) {
                        i30 = i67 + 1;
                        charAt13 = zzd.charAt(i67);
                        if (charAt13 < c) {
                            break;
                        }
                        i66 |= (charAt13 & 8191) << i68;
                        i68 += 13;
                        i67 = i30;
                    }
                    charAt21 = i66 | (charAt13 << i68);
                    i15 = i30;
                } else {
                    i15 = i65;
                }
                int i69 = i15 + 1;
                int charAt22 = zzd.charAt(i15);
                if (charAt22 >= c) {
                    int i70 = charAt22 & 8191;
                    int i71 = i69;
                    int i72 = 13;
                    while (true) {
                        i29 = i71 + 1;
                        charAt12 = zzd.charAt(i71);
                        if (charAt12 < c) {
                            break;
                        }
                        i70 |= (charAt12 & 8191) << i72;
                        i72 += 13;
                        i71 = i29;
                    }
                    charAt22 = i70 | (charAt12 << i72);
                    i16 = i29;
                } else {
                    i16 = i69;
                }
                if ((charAt22 & 1024) != 0) {
                    iArr[i63] = i64;
                    i63++;
                }
                int i73 = charAt22 & 255;
                int i74 = length;
                int i75 = charAt22 & 2048;
                int i76 = i3;
                if (i73 >= 51) {
                    int i77 = i16 + 1;
                    int charAt23 = zzd.charAt(i16);
                    if (charAt23 >= 55296) {
                        int i78 = charAt23 & 8191;
                        int i79 = i77;
                        int i80 = 13;
                        while (true) {
                            i28 = i79 + 1;
                            charAt11 = zzd.charAt(i79);
                            i17 = i5;
                            if (charAt11 < 55296) {
                                break;
                            }
                            i78 |= (charAt11 & 8191) << i80;
                            i80 += 13;
                            i79 = i28;
                            i5 = i17;
                        }
                        charAt23 = i78 | (charAt11 << i80);
                        i26 = i28;
                    } else {
                        i17 = i5;
                        i26 = i77;
                    }
                    int i81 = i73 - 51;
                    int i82 = i26;
                    if (i81 == 9 || i81 == 17) {
                        i27 = i6 + 1;
                        int i83 = i64 / 3;
                        objArr[i83 + i83 + 1] = zze[i6];
                    } else {
                        if (i81 == 12) {
                            if (zzhvVar2.zzc() == 1 || i75 != 0) {
                                i27 = i6 + 1;
                                int i84 = i64 / 3;
                                objArr[i84 + i84 + 1] = zze[i6];
                            } else {
                                i75 = 0;
                            }
                        }
                        int i85 = charAt23 + charAt23;
                        obj = zze[i85];
                        if (!(obj instanceof Field)) {
                            zzy2 = (Field) obj;
                        } else {
                            zzy2 = zzy(cls2, (String) obj);
                            zze[i85] = zzy2;
                            iArr[i62] = i64;
                            i62++;
                        }
                        int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzy2);
                        int i86 = i85 + 1;
                        obj2 = zze[i86];
                        int i87 = i75;
                        if (!(obj2 instanceof Field)) {
                            zzy3 = (Field) obj2;
                        } else {
                            zzy3 = zzy(cls2, (String) obj2);
                            zze[i86] = zzy3;
                        }
                        i21 = objectFieldOffset2;
                        i18 = i6;
                        i75 = i87;
                        zzhvVar = zzhvVar2;
                        i20 = (int) unsafe.objectFieldOffset(zzy3);
                        i16 = i82;
                        i22 = 0;
                        i19 = charAt21;
                        str = zzd;
                    }
                    i6 = i27;
                    int i852 = charAt23 + charAt23;
                    obj = zze[i852];
                    if (!(obj instanceof Field)) {
                    }
                    int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzy2);
                    int i862 = i852 + 1;
                    obj2 = zze[i862];
                    int i872 = i75;
                    if (!(obj2 instanceof Field)) {
                    }
                    i21 = objectFieldOffset22;
                    i18 = i6;
                    i75 = i872;
                    zzhvVar = zzhvVar2;
                    i20 = (int) unsafe.objectFieldOffset(zzy3);
                    i16 = i82;
                    i22 = 0;
                    i19 = charAt21;
                    str = zzd;
                } else {
                    i17 = i5;
                    i18 = i6 + 1;
                    Field zzy4 = zzy(cls2, (String) zze[i6]);
                    i19 = charAt21;
                    if (i73 == 9 || i73 == 17) {
                        zzhvVar = zzhvVar2;
                        int i88 = i64 / 3;
                        objArr[i88 + i88 + 1] = zzy4.getType();
                    } else {
                        if (i73 == 27) {
                            zzhvVar = zzhvVar2;
                            i24 = 1;
                            i25 = i6 + 2;
                        } else if (i73 == 49) {
                            i25 = i6 + 2;
                            zzhvVar = zzhvVar2;
                            i24 = 1;
                        } else {
                            if (i73 == 12 || i73 == 30 || i73 == 44) {
                                zzhvVar = zzhvVar2;
                                if (zzhvVar2.zzc() == 1 || i75 != 0) {
                                    i25 = i6 + 2;
                                    int i89 = i64 / 3;
                                    objArr[i89 + i89 + 1] = zze[i18];
                                    str = zzd;
                                    i18 = i25;
                                } else {
                                    str = zzd;
                                    i75 = 0;
                                }
                            } else if (i73 == 50) {
                                int i90 = i6 + 2;
                                int i91 = i61 + 1;
                                iArr[i61] = i64;
                                int i92 = i64 / 3;
                                int i93 = i92 + i92;
                                objArr[i93] = zze[i18];
                                if (i75 != 0) {
                                    i18 = i6 + 3;
                                    objArr[i93 + 1] = zze[i90];
                                    str = zzd;
                                    i61 = i91;
                                    zzhvVar = zzhvVar2;
                                } else {
                                    i18 = i90;
                                    i61 = i91;
                                    i75 = 0;
                                    zzhvVar = zzhvVar2;
                                }
                            } else {
                                zzhvVar = zzhvVar2;
                            }
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzy4);
                            i20 = 1048575;
                            if ((charAt22 & 4096) != 0 || i73 > 17) {
                                i21 = objectFieldOffset;
                                i22 = 0;
                            } else {
                                int i94 = i16 + 1;
                                int charAt24 = str.charAt(i16);
                                if (charAt24 >= 55296) {
                                    int i95 = charAt24 & 8191;
                                    int i96 = 13;
                                    while (true) {
                                        i23 = i94 + 1;
                                        charAt10 = str.charAt(i94);
                                        if (charAt10 < 55296) {
                                            break;
                                        }
                                        i95 |= (charAt10 & 8191) << i96;
                                        i96 += 13;
                                        i94 = i23;
                                    }
                                    charAt24 = i95 | (charAt10 << i96);
                                    i94 = i23;
                                }
                                int i97 = i4 + i4 + (charAt24 / 32);
                                Object obj3 = zze[i97];
                                i21 = objectFieldOffset;
                                if (obj3 instanceof Field) {
                                    zzy = (Field) obj3;
                                } else {
                                    zzy = zzy(cls2, (String) obj3);
                                    zze[i97] = zzy;
                                }
                                i20 = (int) unsafe.objectFieldOffset(zzy);
                                i22 = charAt24 % 32;
                                i16 = i94;
                            }
                        }
                        int i98 = i64 / 3;
                        objArr[i98 + i98 + i24] = zze[i18];
                        str = zzd;
                        i18 = i25;
                        objectFieldOffset = (int) unsafe.objectFieldOffset(zzy4);
                        i20 = 1048575;
                        if ((charAt22 & 4096) != 0) {
                        }
                        i21 = objectFieldOffset;
                        i22 = 0;
                    }
                    str = zzd;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzy4);
                    i20 = 1048575;
                    if ((charAt22 & 4096) != 0) {
                    }
                    i21 = objectFieldOffset;
                    i22 = 0;
                }
                int i99 = i64 + 1;
                iArr3[i64] = i19;
                int i100 = i64 + 2;
                Class<?> cls3 = cls2;
                iArr3[i99] = (i75 != 0 ? Integer.MIN_VALUE : 0) | ((charAt22 & 512) != 0 ? 536870912 : 0) | ((charAt22 & 256) != 0 ? 268435456 : 0) | (i73 << 20) | i21;
                i64 += 3;
                iArr3[i100] = (i22 << 20) | i20;
                zzd = str;
                i33 = i16;
                i6 = i18;
                length = i74;
                i3 = i76;
                cls2 = cls3;
                zzhvVar2 = zzhvVar;
                i5 = i17;
                c = 55296;
            }
            return new zzhp(iArr3, objArr, i5, i3, zzhvVar2.zza(), false, iArr, i2, i59, zzhrVar, zzgvVar, zzilVar, zzfuVar, zzhhVar);
        }
        throw null;
    }

    private static int zzm(Object obj, long j) {
        return ((Integer) zzis.zzf(obj, j)).intValue();
    }

    private final int zzn(int i) {
        return this.zzc[i + 2];
    }

    private final int zzo(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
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

    private static int zzp(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzq(int i) {
        return this.zzc[i + 1];
    }

    private static long zzr(Object obj, long j) {
        return ((Long) zzis.zzf(obj, j)).longValue();
    }

    private final zzgj zzs(int i) {
        int i2 = i / 3;
        return (zzgj) this.zzd[i2 + i2 + 1];
    }

    private final zzhw zzt(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzhw zzhwVar = (zzhw) objArr[i3];
        if (zzhwVar != null) {
            return zzhwVar;
        }
        zzhw zzb2 = zzht.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzb2;
        return zzb2;
    }

    private final Object zzu(Object obj, int i, Object obj2, zzil zzilVar, Object obj3) {
        zzgj zzs;
        int i2 = this.zzc[i];
        Object zzf = zzis.zzf(obj, zzq(i) & 1048575);
        if (zzf == null || (zzs = zzs(i)) == null) {
            return obj2;
        }
        zzhe zzc = ((zzhf) zzv(i)).zzc();
        Iterator it = ((zzhg) zzf).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzs.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zzilVar.zza(obj3);
                }
                int zzb2 = zzhf.zzb(zzc, entry.getKey(), entry.getValue());
                zzfg zzfgVar = zzfg.zza;
                byte[] bArr = new byte[zzb2];
                int i3 = zzfo.zzb;
                zzfl zzflVar = new zzfl(bArr, 0, zzb2);
                try {
                    zzhf.zze(zzflVar, zzc, entry.getKey(), entry.getValue());
                    ((zzim) obj2).zzj((i2 << 3) | 2, zzfc.zza(zzflVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    private final Object zzv(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzw(Object obj, int i) {
        zzhw zzt = zzt(i);
        int zzq = zzq(i) & 1048575;
        if (!zzH(obj, i)) {
            return zzt.zze();
        }
        Object object = zzb.getObject(obj, zzq);
        if (zzK(object)) {
            return object;
        }
        Object zze = zzt.zze();
        if (object != null) {
            zzt.zzg(zze, object);
        }
        return zze;
    }

    private final Object zzx(Object obj, int i, int i2) {
        zzhw zzt = zzt(i2);
        if (!zzM(obj, i, i2)) {
            return zzt.zze();
        }
        Object object = zzb.getObject(obj, zzq(i2) & 1048575);
        if (zzK(object)) {
            return object;
        }
        Object zze = zzt.zze();
        if (object != null) {
            zzt.zzg(zze, object);
        }
        return zze;
    }

    private static Field zzy(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e);
        }
    }

    private static void zzz(Object obj) {
        if (!zzK(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0054. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v253, types: [int] */
    /* JADX WARN: Type inference failed for: r0v260, types: [int] */
    /* JADX WARN: Type inference failed for: r0v265 */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267 */
    /* JADX WARN: Type inference failed for: r0v268 */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r0v270 */
    /* JADX WARN: Type inference failed for: r0v271 */
    /* JADX WARN: Type inference failed for: r0v272 */
    /* JADX WARN: Type inference failed for: r0v273 */
    /* JADX WARN: Type inference failed for: r0v274 */
    /* JADX WARN: Type inference failed for: r0v275 */
    /* JADX WARN: Type inference failed for: r0v276 */
    /* JADX WARN: Type inference failed for: r0v277 */
    /* JADX WARN: Type inference failed for: r0v278 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v120, types: [int] */
    /* JADX WARN: Type inference failed for: r1v123, types: [int] */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v80, types: [int] */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v35, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81, types: [int] */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84, types: [int] */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32, types: [int] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v39, types: [int] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v46, types: [int] */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [int] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v39, types: [int] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.play_billing.zzhw
    public final int zza(Object obj) {
        int i;
        int i2;
        ?? r5;
        int zzy;
        int zzy2;
        int zzy3;
        int zzz;
        int zzy4;
        int zzy5;
        int zzb2;
        int zzy6;
        ?? zzh;
        int size;
        int zzy7;
        int zzb3;
        int zzy8;
        int zzb4;
        int zzy9;
        ?? r3;
        ?? r1;
        ?? r0;
        int zzf;
        int zzy10;
        int zzy11;
        ?? r4;
        Unsafe unsafe = zzb;
        boolean z = false;
        int i3 = 1048575;
        ?? r12 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = this.zzc;
            if (i4 < iArr.length) {
                int zzq = zzq(i4);
                int zzp = zzp(zzq);
                int i7 = iArr[i4];
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i3;
                if (zzp <= 17) {
                    if (i9 != i6) {
                        r12 = i9 == i3 ? z : unsafe.getInt(obj, i9);
                        i6 = i9;
                    }
                    i = i6;
                    i2 = r12;
                    r5 = 1 << (i8 >>> 20);
                } else {
                    i = i6;
                    i2 = r12;
                    r5 = z;
                }
                int i10 = zzq & i3;
                if (zzp >= zzfz.DOUBLE_LIST_PACKED.zza()) {
                    zzfz.SINT64_LIST_PACKED.zza();
                }
                long j = i10;
                switch (zzp) {
                    case 0:
                        if (zzI(obj, i4, i, i2, r5)) {
                            zzy = zzfo.zzy(i7 << 3);
                            r0 = zzy + 8;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzI(obj, i4, i, i2, r5)) {
                            zzy2 = zzfo.zzy(i7 << 3);
                            r0 = zzy2 + 4;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzI(obj, i4, i, i2, r5)) {
                            long j2 = unsafe.getLong(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz(j2);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzI(obj, i4, i, i2, r5)) {
                            long j3 = unsafe.getLong(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz(j3);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzI(obj, i4, i, i2, r5)) {
                            long j4 = unsafe.getInt(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz(j4);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzI(obj, i4, i, i2, r5)) {
                            zzy = zzfo.zzy(i7 << 3);
                            r0 = zzy + 8;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzI(obj, i4, i, i2, r5)) {
                            zzy2 = zzfo.zzy(i7 << 3);
                            r0 = zzy2 + 4;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzI(obj, i4, i, i2, r5)) {
                            zzy4 = zzfo.zzy(i7 << 3);
                            r0 = zzy4 + 1;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzI(obj, i4, i, i2, r5)) {
                            int i11 = i7 << 3;
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof zzfg) {
                                zzy5 = zzfo.zzy(i11);
                                zzb2 = ((zzfg) object).zzd();
                                zzy6 = zzfo.zzy(zzb2);
                            } else {
                                zzy5 = zzfo.zzy(i11);
                                int i12 = zzix.zza;
                                zzb2 = zziu.zzb((String) object);
                                zzy6 = zzfo.zzy(zzb2);
                            }
                            r0 = zzy5 + zzy6 + zzb2;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (zzI(obj, i4, i, i2, r5)) {
                            Object object2 = unsafe.getObject(obj, j);
                            zzhw zzt = zzt(i4);
                            int i13 = zzhx.zza;
                            zzy5 = zzfo.zzy(i7 << 3);
                            zzb2 = ((zzer) object2).zzi(zzt);
                            zzy6 = zzfo.zzy(zzb2);
                            r0 = zzy5 + zzy6 + zzb2;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (zzI(obj, i4, i, i2, r5)) {
                            zzfg zzfgVar = (zzfg) unsafe.getObject(obj, j);
                            zzy5 = zzfo.zzy(i7 << 3);
                            zzb2 = zzfgVar.zzd();
                            zzy6 = zzfo.zzy(zzb2);
                            r0 = zzy5 + zzy6 + zzb2;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzI(obj, i4, i, i2, r5)) {
                            int i14 = unsafe.getInt(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzy(i14);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzI(obj, i4, i, i2, r5)) {
                            long j5 = unsafe.getInt(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz(j5);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzI(obj, i4, i, i2, r5)) {
                            zzy2 = zzfo.zzy(i7 << 3);
                            r0 = zzy2 + 4;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzI(obj, i4, i, i2, r5)) {
                            zzy = zzfo.zzy(i7 << 3);
                            r0 = zzy + 8;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzI(obj, i4, i, i2, r5)) {
                            int i15 = unsafe.getInt(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzy((i15 >> 31) ^ (i15 + i15));
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzI(obj, i4, i, i2, r5)) {
                            long j6 = unsafe.getLong(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz((j6 >> 63) ^ (j6 + j6));
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (zzI(obj, i4, i, i2, r5)) {
                            r0 = zzhx.zza(i7, (zzhm) unsafe.getObject(obj, j), zzt(i4));
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        r0 = zzhx.zze(i7, (List) unsafe.getObject(obj, j), z);
                        i5 += r0;
                        break;
                    case 19:
                        r0 = zzhx.zzc(i7, (List) unsafe.getObject(obj, j), z);
                        i5 += r0;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(obj, j);
                        int i16 = zzhx.zza;
                        if (list.size() != 0) {
                            zzh = zzhx.zzh(list) + (list.size() * zzfo.zzy(i7 << 3));
                            i5 += zzh;
                            break;
                        }
                        zzh = z;
                        i5 += zzh;
                    case 21:
                        List list2 = (List) unsafe.getObject(obj, j);
                        int i17 = zzhx.zza;
                        size = list2.size();
                        if (size != 0) {
                            zzy3 = zzhx.zzl(list2);
                            zzy7 = zzfo.zzy(i7 << 3);
                            zzz = size * zzy7;
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        }
                        r0 = z;
                        i5 += r0;
                    case 22:
                        List list3 = (List) unsafe.getObject(obj, j);
                        int i18 = zzhx.zza;
                        size = list3.size();
                        if (size != 0) {
                            zzy3 = zzhx.zzg(list3);
                            zzy7 = zzfo.zzy(i7 << 3);
                            zzz = size * zzy7;
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        }
                        r0 = z;
                        i5 += r0;
                    case 23:
                        r0 = zzhx.zze(i7, (List) unsafe.getObject(obj, j), z);
                        i5 += r0;
                        break;
                    case 24:
                        r0 = zzhx.zzc(i7, (List) unsafe.getObject(obj, j), z);
                        i5 += r0;
                        break;
                    case 25:
                        List list4 = (List) unsafe.getObject(obj, j);
                        int i19 = zzhx.zza;
                        int size2 = list4.size();
                        if (size2 != 0) {
                            r0 = size2 * (zzfo.zzy(i7 << 3) + 1);
                            i5 += r0;
                            break;
                        }
                        r0 = z;
                        i5 += r0;
                    case 26:
                        ?? r02 = (List) unsafe.getObject(obj, j);
                        int i20 = zzhx.zza;
                        int size3 = r02.size();
                        if (size3 != 0) {
                            int zzy12 = zzfo.zzy(i7 << 3) * size3;
                            if (r02 instanceof zzgu) {
                                zzgu zzguVar = (zzgu) r02;
                                zzh = zzy12;
                                for (?? r32 = z; r32 < size3; r32++) {
                                    Object zza2 = zzguVar.zza();
                                    if (zza2 instanceof zzfg) {
                                        zzb4 = ((zzfg) zza2).zzd();
                                        zzy9 = zzfo.zzy(zzb4);
                                    } else {
                                        int i21 = zzix.zza;
                                        zzb4 = zziu.zzb((String) zza2);
                                        zzy9 = zzfo.zzy(zzb4);
                                    }
                                    zzh += zzy9 + zzb4;
                                }
                            } else {
                                zzh = zzy12;
                                for (?? r33 = z; r33 < size3; r33++) {
                                    Object obj2 = r02.get(r33);
                                    if (obj2 instanceof zzfg) {
                                        zzb3 = ((zzfg) obj2).zzd();
                                        zzy8 = zzfo.zzy(zzb3);
                                    } else {
                                        int i22 = zzix.zza;
                                        zzb3 = zziu.zzb((String) obj2);
                                        zzy8 = zzfo.zzy(zzb3);
                                    }
                                    zzh += zzy8 + zzb3;
                                }
                            }
                            i5 += zzh;
                            break;
                        }
                        zzh = z;
                        i5 += zzh;
                    case 27:
                        ?? r03 = (List) unsafe.getObject(obj, j);
                        zzhw zzt2 = zzt(i4);
                        int i23 = zzhx.zza;
                        int size4 = r03.size();
                        if (size4 == 0) {
                            r3 = z;
                        } else {
                            r3 = zzfo.zzy(i7 << 3) * size4;
                            for (?? r42 = z; r42 < size4; r42++) {
                                int zzi = ((zzer) r03.get(r42)).zzi(zzt2);
                                r3 = (r3 == true ? 1 : 0) + zzfo.zzy(zzi) + zzi;
                            }
                        }
                        i5 += r3;
                        break;
                    case 28:
                        ?? r04 = (List) unsafe.getObject(obj, j);
                        int i24 = zzhx.zza;
                        int size5 = r04.size();
                        if (size5 == 0) {
                            r1 = z;
                        } else {
                            r1 = size5 * zzfo.zzy(i7 << 3);
                            for (?? r2 = z; r2 < r04.size(); r2++) {
                                int zzd = ((zzfg) r04.get(r2)).zzd();
                                r1 += zzfo.zzy(zzd) + zzd;
                            }
                        }
                        i5 += r1;
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                        List list5 = (List) unsafe.getObject(obj, j);
                        int i25 = zzhx.zza;
                        size = list5.size();
                        if (size != 0) {
                            zzy3 = zzhx.zzk(list5);
                            zzy7 = zzfo.zzy(i7 << 3);
                            zzz = size * zzy7;
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        }
                        r0 = z;
                        i5 += r0;
                    case 30:
                        List list6 = (List) unsafe.getObject(obj, j);
                        int i26 = zzhx.zza;
                        size = list6.size();
                        if (size != 0) {
                            zzy3 = zzhx.zzb(list6);
                            zzy7 = zzfo.zzy(i7 << 3);
                            zzz = size * zzy7;
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        }
                        r0 = z;
                        i5 += r0;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                        r0 = zzhx.zzc(i7, (List) unsafe.getObject(obj, j), z);
                        i5 += r0;
                        break;
                    case 32:
                        r0 = zzhx.zze(i7, (List) unsafe.getObject(obj, j), z);
                        i5 += r0;
                        break;
                    case 33:
                        List list7 = (List) unsafe.getObject(obj, j);
                        int i27 = zzhx.zza;
                        size = list7.size();
                        if (size != 0) {
                            zzy3 = zzhx.zzi(list7);
                            zzy7 = zzfo.zzy(i7 << 3);
                            zzz = size * zzy7;
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        }
                        r0 = z;
                        i5 += r0;
                    case 34:
                        List list8 = (List) unsafe.getObject(obj, j);
                        int i28 = zzhx.zza;
                        size = list8.size();
                        if (size != 0) {
                            zzy3 = zzhx.zzj(list8);
                            zzy7 = zzfo.zzy(i7 << 3);
                            zzz = size * zzy7;
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        }
                        r0 = z;
                        i5 += r0;
                    case 35:
                        zzf = zzhx.zzf((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        zzf = zzhx.zzd((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        zzf = zzhx.zzh((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        zzf = zzhx.zzl((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        zzf = zzhx.zzg((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        zzf = zzhx.zzf((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        zzf = zzhx.zzd((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        List list9 = (List) unsafe.getObject(obj, j);
                        int i29 = zzhx.zza;
                        zzf = list9.size();
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        zzf = zzhx.zzk((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        zzf = zzhx.zzb((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        zzf = zzhx.zzd((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        zzf = zzhx.zzf((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        zzf = zzhx.zzi((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                        zzf = zzhx.zzj((List) unsafe.getObject(obj, j));
                        if (zzf > 0) {
                            zzy10 = zzfo.zzy(i7 << 3);
                            zzy11 = zzfo.zzy(zzf);
                            r1 = zzy10 + zzy11 + zzf;
                            i5 += r1;
                            break;
                        } else {
                            break;
                        }
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                        ?? r05 = (List) unsafe.getObject(obj, j);
                        zzhw zzt3 = zzt(i4);
                        int i30 = zzhx.zza;
                        int size6 = r05.size();
                        if (size6 == 0) {
                            r4 = z;
                        } else {
                            boolean z2 = z;
                            r4 = z2;
                            ?? r34 = z2;
                            while (r34 < size6) {
                                int zza3 = zzhx.zza(i7, (zzhm) r05.get(r34), zzt3);
                                r34++;
                                r4 = (r4 == true ? 1 : 0) + zza3;
                            }
                        }
                        i5 += r4;
                        break;
                    case 50:
                        zzhg zzhgVar = (zzhg) unsafe.getObject(obj, j);
                        zzhf zzhfVar = (zzhf) zzv(i4);
                        if (!zzhgVar.isEmpty()) {
                            zzh = z;
                            for (Map.Entry entry : zzhgVar.entrySet()) {
                                zzh += zzhfVar.zza(i7, entry.getKey(), entry.getValue());
                            }
                            i5 += zzh;
                            break;
                        }
                        zzh = z;
                        i5 += zzh;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                        if (zzM(obj, i7, i4)) {
                            zzy = zzfo.zzy(i7 << 3);
                            r0 = zzy + 8;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                        if (zzM(obj, i7, i4)) {
                            zzy2 = zzfo.zzy(i7 << 3);
                            r0 = zzy2 + 4;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                        if (zzM(obj, i7, i4)) {
                            long zzr = zzr(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz(zzr);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                        if (zzM(obj, i7, i4)) {
                            long zzr2 = zzr(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz(zzr2);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (zzM(obj, i7, i4)) {
                            long zzm = zzm(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz(zzm);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (zzM(obj, i7, i4)) {
                            zzy = zzfo.zzy(i7 << 3);
                            r0 = zzy + 8;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (zzM(obj, i7, i4)) {
                            zzy2 = zzfo.zzy(i7 << 3);
                            r0 = zzy2 + 4;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (zzM(obj, i7, i4)) {
                            zzy4 = zzfo.zzy(i7 << 3);
                            r0 = zzy4 + 1;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (zzM(obj, i7, i4)) {
                            int i31 = i7 << 3;
                            Object object3 = unsafe.getObject(obj, j);
                            if (object3 instanceof zzfg) {
                                zzy5 = zzfo.zzy(i31);
                                zzb2 = ((zzfg) object3).zzd();
                                zzy6 = zzfo.zzy(zzb2);
                            } else {
                                zzy5 = zzfo.zzy(i31);
                                int i32 = zzix.zza;
                                zzb2 = zziu.zzb((String) object3);
                                zzy6 = zzfo.zzy(zzb2);
                            }
                            r0 = zzy5 + zzy6 + zzb2;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (zzM(obj, i7, i4)) {
                            Object object4 = unsafe.getObject(obj, j);
                            zzhw zzt4 = zzt(i4);
                            int i33 = zzhx.zza;
                            zzy5 = zzfo.zzy(i7 << 3);
                            zzb2 = ((zzer) object4).zzi(zzt4);
                            zzy6 = zzfo.zzy(zzb2);
                            r0 = zzy5 + zzy6 + zzb2;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                        if (zzM(obj, i7, i4)) {
                            zzfg zzfgVar2 = (zzfg) unsafe.getObject(obj, j);
                            zzy5 = zzfo.zzy(i7 << 3);
                            zzb2 = zzfgVar2.zzd();
                            zzy6 = zzfo.zzy(zzb2);
                            r0 = zzy5 + zzy6 + zzb2;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (zzM(obj, i7, i4)) {
                            int zzm2 = zzm(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzy(zzm2);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                        if (zzM(obj, i7, i4)) {
                            long zzm3 = zzm(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz(zzm3);
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (zzM(obj, i7, i4)) {
                            zzy2 = zzfo.zzy(i7 << 3);
                            r0 = zzy2 + 4;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (zzM(obj, i7, i4)) {
                            zzy = zzfo.zzy(i7 << 3);
                            r0 = zzy + 8;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                        if (zzM(obj, i7, i4)) {
                            int zzm4 = zzm(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzy((zzm4 >> 31) ^ (zzm4 + zzm4));
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                        if (zzM(obj, i7, i4)) {
                            long zzr3 = zzr(obj, j);
                            zzy3 = zzfo.zzy(i7 << 3);
                            zzz = zzfo.zzz((zzr3 >> 63) ^ (zzr3 + zzr3));
                            r0 = zzy3 + zzz;
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (zzM(obj, i7, i4)) {
                            r0 = zzhx.zza(i7, (zzhm) unsafe.getObject(obj, j), zzt(i4));
                            i5 += r0;
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i6 = i;
                r12 = i2;
                z = false;
                i3 = 1048575;
            } else {
                int zza4 = i5 + ((zzgg) obj).zzc.zza();
                if (!this.zzh) {
                    return zza4;
                }
                zzid zzidVar = ((zzgd) obj).zzb.zza;
                int zzc = zzidVar.zzc();
                int i34 = 0;
                for (int i35 = 0; i35 < zzc; i35++) {
                    Map.Entry zzg = zzidVar.zzg(i35);
                    i34 += zzfy.zzc((zzfx) ((zzhz) zzg).zza(), zzg.getValue());
                }
                for (Map.Entry entry2 : zzidVar.zzd()) {
                    i34 += zzfy.zzc((zzfx) entry2.getKey(), entry2.getValue());
                }
                return zza4 + i34;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0021. Please report as an issue. */
    @Override // com.google.android.gms.internal.play_billing.zzhw
    public final int zzb(Object obj) {
        int i;
        long doubleToLongBits;
        int floatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzc.length; i4 += 3) {
            int zzq = zzq(i4);
            int zzp = zzp(zzq);
            if (zzp <= 50 || zzp >= 69) {
                long j = zzq & 1048575;
                int i5 = 37;
                switch (zzp) {
                    case 0:
                        i = i3 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzis.zza(obj, j));
                        byte[] bArr = zzgm.zza;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i3 = i + floatToIntBits;
                        break;
                    case 1:
                        i = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(zzis.zzb(obj, j));
                        i3 = i + floatToIntBits;
                        break;
                    case 2:
                        i = i3 * 53;
                        doubleToLongBits = zzis.zzd(obj, j);
                        byte[] bArr2 = zzgm.zza;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i3 = i + floatToIntBits;
                        break;
                    case 3:
                        i = i3 * 53;
                        doubleToLongBits = zzis.zzd(obj, j);
                        byte[] bArr3 = zzgm.zza;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i3 = i + floatToIntBits;
                        break;
                    case 4:
                        i = i3 * 53;
                        floatToIntBits = zzis.zzc(obj, j);
                        i3 = i + floatToIntBits;
                        break;
                    case 5:
                        i = i3 * 53;
                        doubleToLongBits = zzis.zzd(obj, j);
                        byte[] bArr4 = zzgm.zza;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i3 = i + floatToIntBits;
                        break;
                    case 6:
                        i = i3 * 53;
                        floatToIntBits = zzis.zzc(obj, j);
                        i3 = i + floatToIntBits;
                        break;
                    case 7:
                        i = i3 * 53;
                        floatToIntBits = zzgm.zza(zzis.zzw(obj, j));
                        i3 = i + floatToIntBits;
                        break;
                    case 8:
                        i = i3 * 53;
                        floatToIntBits = ((String) zzis.zzf(obj, j)).hashCode();
                        i3 = i + floatToIntBits;
                        break;
                    case 9:
                        i2 = i3 * 53;
                        Object zzf = zzis.zzf(obj, j);
                        if (zzf != null) {
                            i5 = zzf.hashCode();
                        }
                        i3 = i2 + i5;
                        break;
                    case 10:
                        i = i3 * 53;
                        floatToIntBits = zzis.zzf(obj, j).hashCode();
                        i3 = i + floatToIntBits;
                        break;
                    case 11:
                        i = i3 * 53;
                        floatToIntBits = zzis.zzc(obj, j);
                        i3 = i + floatToIntBits;
                        break;
                    case 12:
                        i = i3 * 53;
                        floatToIntBits = zzis.zzc(obj, j);
                        i3 = i + floatToIntBits;
                        break;
                    case 13:
                        i = i3 * 53;
                        floatToIntBits = zzis.zzc(obj, j);
                        i3 = i + floatToIntBits;
                        break;
                    case 14:
                        i = i3 * 53;
                        doubleToLongBits = zzis.zzd(obj, j);
                        byte[] bArr5 = zzgm.zza;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i3 = i + floatToIntBits;
                        break;
                    case 15:
                        i = i3 * 53;
                        floatToIntBits = zzis.zzc(obj, j);
                        i3 = i + floatToIntBits;
                        break;
                    case 16:
                        i = i3 * 53;
                        doubleToLongBits = zzis.zzd(obj, j);
                        byte[] bArr6 = zzgm.zza;
                        floatToIntBits = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i3 = i + floatToIntBits;
                        break;
                    case 17:
                        i2 = i3 * 53;
                        Object zzf2 = zzis.zzf(obj, j);
                        if (zzf2 != null) {
                            i5 = zzf2.hashCode();
                        }
                        i3 = i2 + i5;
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
                        i = i3 * 53;
                        floatToIntBits = zzis.zzf(obj, j).hashCode();
                        i3 = i + floatToIntBits;
                        break;
                    case 50:
                        i = i3 * 53;
                        floatToIntBits = zzis.zzf(obj, j).hashCode();
                        i3 = i + floatToIntBits;
                        break;
                }
            }
        }
        int i6 = this.zzk;
        while (true) {
            int[] iArr = this.zzi;
            if (i6 < iArr.length) {
                if (!zzM(obj, 0, iArr[i6])) {
                    i3 = (i3 * 53) + zzis.zzf(obj, zzq(r3) & 1048575).hashCode();
                }
                i6++;
            } else {
                int hashCode = (i3 * 53) + ((zzgg) obj).zzc.hashCode();
                return this.zzh ? (hashCode * 53) + ((zzgd) obj).zzb.zza.hashCode() : hashCode;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0c31, code lost:
    
        throw new com.google.android.gms.internal.play_billing.zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0f7a, code lost:
    
        if (r5 == r0) goto L627;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0f7c, code lost:
    
        r8.putInt(r7, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0f80, code lost:
    
        r8 = r10.zzj;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0f87, code lost:
    
        if (r8 >= r10.zzk) goto L759;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0f89, code lost:
    
        r3 = (com.google.android.gms.internal.play_billing.zzim) zzu(r39, r10.zzi[r8], r3, r10.zzl, r39);
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0f9f, code lost:
    
        if (r3 == null) goto L633;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0fa1, code lost:
    
        ((com.google.android.gms.internal.play_billing.zzgg) r7).zzc = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0fa9, code lost:
    
        if (r9 != 0) goto L639;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0fad, code lost:
    
        if (r6 != r42) goto L637;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0fb7, code lost:
    
        throw new com.google.android.gms.internal.play_billing.zzgs(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0fc0, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0fb8, code lost:
    
        r1 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0fbc, code lost:
    
        if (r6 > r42) goto L643;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0fbe, code lost:
    
        if (r11 != r9) goto L643;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0fc6, code lost:
    
        throw new com.google.android.gms.internal.play_billing.zzgs(r1);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:209:0x0421. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0c5d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:674:0x00bd. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0ac9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0ade A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0ef5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0f07 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v144, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzeu zzeuVar) throws IOException {
        zzhp<T> zzhpVar;
        String str;
        Unsafe unsafe;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        zzeu zzeuVar2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z;
        int i21;
        int zzl;
        Unsafe unsafe2;
        zzeu zzeuVar3;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z2;
        int i28;
        int i29;
        boolean z3;
        int i30;
        int i31;
        zzeu zzeuVar4;
        int i32;
        Unsafe unsafe3;
        int i33;
        String str2;
        int i34;
        int i35;
        zzeu zzeuVar5;
        int i36;
        Unsafe unsafe4;
        int i37;
        String str3;
        int i38;
        zzhp<T> zzhpVar2;
        int i39;
        zzeu zzeuVar6;
        int i40;
        zzhp<T> zzhpVar3;
        String str4;
        Object obj2;
        zzeu zzeuVar7;
        int i41;
        Unsafe unsafe5;
        int i42;
        Unsafe unsafe6;
        int zzk;
        int i43;
        int i44;
        int i45;
        int zzi;
        zzeu zzeuVar8;
        Unsafe unsafe7;
        Object obj3;
        String str5;
        int i46;
        int i47;
        Object obj4;
        zzeu zzeuVar9;
        String str6;
        int i48;
        int zza2;
        zzhp<T> zzhpVar4 = this;
        Object obj5 = obj;
        int i49 = i2;
        int i50 = i3;
        zzeu zzeuVar10 = zzeuVar;
        zzz(obj);
        Unsafe unsafe8 = zzb;
        int i51 = i;
        int i52 = -1;
        int i53 = 0;
        int i54 = 0;
        int i55 = 0;
        int i56 = 1048575;
        while (true) {
            if (i51 < i49) {
                int i57 = i51 + 1;
                int i58 = bArr[i51];
                if (i58 < 0) {
                    i9 = zzev.zzj(i58, bArr, i57, zzeuVar10);
                    i8 = zzeuVar10.zza;
                } else {
                    i8 = i58;
                    i9 = i57;
                }
                int i59 = i8 >>> 3;
                if (i59 > i52) {
                    i11 = (i59 < zzhpVar4.zze || i59 > zzhpVar4.zzf) ? -1 : zzhpVar4.zzo(i59, i53 / 3);
                    i10 = 0;
                } else if (i59 < zzhpVar4.zze || i59 > zzhpVar4.zzf) {
                    i10 = 0;
                    i11 = -1;
                } else {
                    i10 = 0;
                    i11 = zzhpVar4.zzo(i59, 0);
                }
                if (i11 == -1) {
                    i12 = i10;
                    i13 = i55;
                    i14 = i56;
                    str = "Failed to parse the message.";
                    i15 = i59;
                    unsafe = unsafe8;
                    zzeuVar2 = zzeuVar10;
                    i4 = i50;
                    i16 = i9;
                    i17 = i8;
                } else {
                    int i60 = i8 & 7;
                    int[] iArr = zzhpVar4.zzc;
                    int i61 = i8;
                    int i62 = iArr[i11 + 1];
                    str = "Failed to parse the message.";
                    int zzp = zzp(i62);
                    long j = i62 & 1048575;
                    if (zzp <= 17) {
                        int i63 = iArr[i11 + 2];
                        int i64 = 1 << (i63 >>> 20);
                        int i65 = i63 & 1048575;
                        if (i65 != i56) {
                            if (i56 != 1048575) {
                                unsafe8.putInt(obj5, i56, i55);
                            }
                            i55 = i65 == 1048575 ? 0 : unsafe8.getInt(obj5, i65);
                            i14 = i65;
                        } else {
                            i14 = i56;
                        }
                        switch (zzp) {
                            case 0:
                                i19 = i9;
                                i20 = i11;
                                z = 1048575;
                                zzhpVar4 = this;
                                if (i60 != 1) {
                                    unsafe2 = unsafe8;
                                    zzeuVar3 = zzeuVar10;
                                    i22 = i61;
                                    i23 = i59;
                                    i24 = i55;
                                    i25 = i20;
                                    i26 = i19;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i66 = i22;
                                    i12 = i25;
                                    i17 = i66;
                                    break;
                                } else {
                                    i51 = i19 + 8;
                                    i55 |= i64;
                                    zzis.zzo(obj5, j, Double.longBitsToDouble(zzev.zzp(bArr, i19)));
                                    i49 = i2;
                                    i50 = i3;
                                    i53 = i20;
                                    i56 = i14;
                                    i54 = i61;
                                    i52 = i59;
                                }
                            case 1:
                                i19 = i9;
                                i20 = i11;
                                z = 1048575;
                                zzhpVar4 = this;
                                if (i60 != 5) {
                                    unsafe2 = unsafe8;
                                    zzeuVar3 = zzeuVar10;
                                    i22 = i61;
                                    i23 = i59;
                                    i24 = i55;
                                    i25 = i20;
                                    i26 = i19;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i662 = i22;
                                    i12 = i25;
                                    i17 = i662;
                                    break;
                                } else {
                                    i51 = i19 + 4;
                                    i55 |= i64;
                                    zzis.zzp(obj5, j, Float.intBitsToFloat(zzev.zzb(bArr, i19)));
                                    i49 = i2;
                                    i50 = i3;
                                    i53 = i20;
                                    i56 = i14;
                                    i54 = i61;
                                    i52 = i59;
                                }
                            case 2:
                            case 3:
                                i19 = i9;
                                i20 = i11;
                                z = 1048575;
                                zzhpVar4 = this;
                                if (i60 != 0) {
                                    unsafe2 = unsafe8;
                                    zzeuVar3 = zzeuVar10;
                                    i22 = i61;
                                    i23 = i59;
                                    i24 = i55;
                                    i25 = i20;
                                    i26 = i19;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i6622 = i22;
                                    i12 = i25;
                                    i17 = i6622;
                                    break;
                                } else {
                                    i21 = i64 | i55;
                                    zzl = zzev.zzl(bArr, i19, zzeuVar10);
                                    unsafe8.putLong(obj, j, zzeuVar10.zzb);
                                    i49 = i2;
                                    i50 = i3;
                                    i53 = i20;
                                    i55 = i21;
                                    i56 = i14;
                                    i51 = zzl;
                                    i54 = i61;
                                    i52 = i59;
                                }
                            case 4:
                            case 11:
                                i19 = i9;
                                i20 = i11;
                                z = 1048575;
                                zzhpVar4 = this;
                                if (i60 != 0) {
                                    unsafe2 = unsafe8;
                                    zzeuVar3 = zzeuVar10;
                                    i22 = i61;
                                    i23 = i59;
                                    i24 = i55;
                                    i25 = i20;
                                    i26 = i19;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i66222 = i22;
                                    i12 = i25;
                                    i17 = i66222;
                                    break;
                                } else {
                                    i55 |= i64;
                                    i51 = zzev.zzi(bArr, i19, zzeuVar10);
                                    unsafe8.putInt(obj5, j, zzeuVar10.zza);
                                    i49 = i2;
                                    i50 = i3;
                                    i53 = i20;
                                    i56 = i14;
                                    i54 = i61;
                                    i52 = i59;
                                }
                            case 5:
                            case 14:
                                int i67 = i9;
                                zzhpVar4 = this;
                                if (i60 != 1) {
                                    i26 = i67;
                                    zzeuVar3 = zzeuVar10;
                                    i22 = i61;
                                    i23 = i59;
                                    i24 = i55;
                                    i25 = i11;
                                    unsafe2 = unsafe8;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i662222 = i22;
                                    i12 = i25;
                                    i17 = i662222;
                                    break;
                                } else {
                                    zzl = i67 + 8;
                                    i21 = i64 | i55;
                                    i61 = i61;
                                    i20 = i11;
                                    unsafe8.putLong(obj, j, zzev.zzp(bArr, i67));
                                    i49 = i2;
                                    i50 = i3;
                                    i53 = i20;
                                    i55 = i21;
                                    i56 = i14;
                                    i51 = zzl;
                                    i54 = i61;
                                    i52 = i59;
                                }
                            case 6:
                            case 13:
                                i27 = i9;
                                z2 = 1048575;
                                i28 = i61;
                                zzhpVar4 = this;
                                if (i60 != 5) {
                                    i22 = i28;
                                    zzeuVar3 = zzeuVar10;
                                    i23 = i59;
                                    i24 = i55;
                                    i26 = i27;
                                    i25 = i11;
                                    unsafe2 = unsafe8;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i6622222 = i22;
                                    i12 = i25;
                                    i17 = i6622222;
                                    break;
                                } else {
                                    i51 = i27 + 4;
                                    i55 |= i64;
                                    unsafe8.putInt(obj5, j, zzev.zzb(bArr, i27));
                                    i49 = i2;
                                    i50 = i3;
                                    i53 = i11;
                                    i54 = i28;
                                    i56 = i14;
                                    i52 = i59;
                                }
                            case 7:
                                i27 = i9;
                                z2 = 1048575;
                                i28 = i61;
                                zzhpVar4 = this;
                                if (i60 != 0) {
                                    i22 = i28;
                                    zzeuVar3 = zzeuVar10;
                                    i23 = i59;
                                    i24 = i55;
                                    i26 = i27;
                                    i25 = i11;
                                    unsafe2 = unsafe8;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i66222222 = i22;
                                    i12 = i25;
                                    i17 = i66222222;
                                    break;
                                } else {
                                    i55 |= i64;
                                    i51 = zzev.zzl(bArr, i27, zzeuVar10);
                                    zzis.zzm(obj5, j, zzeuVar10.zzb != 0);
                                    i49 = i2;
                                    i50 = i3;
                                    i53 = i11;
                                    i54 = i28;
                                    i56 = i14;
                                    i52 = i59;
                                }
                            case 8:
                                i27 = i9;
                                z2 = 1048575;
                                i28 = i61;
                                zzhpVar4 = this;
                                if (i60 != 2) {
                                    i22 = i28;
                                    zzeuVar3 = zzeuVar10;
                                    i23 = i59;
                                    i24 = i55;
                                    i26 = i27;
                                    i25 = i11;
                                    unsafe2 = unsafe8;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i662222222 = i22;
                                    i12 = i25;
                                    i17 = i662222222;
                                    break;
                                } else {
                                    if ((i62 & 536870912) == 0) {
                                        i51 = zzev.zzi(bArr, i27, zzeuVar10);
                                        int i68 = zzeuVar10.zza;
                                        if (i68 < 0) {
                                            throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        int i69 = i55 | i64;
                                        if (i68 != 0) {
                                            zzeuVar10.zzc = new String(bArr, i51, i68, StandardCharsets.UTF_8);
                                            i51 += i68;
                                        } else {
                                            zzeuVar10.zzc = "";
                                        }
                                        i55 = i69;
                                    } else {
                                        i55 |= i64;
                                        i51 = zzev.zzg(bArr, i27, zzeuVar10);
                                    }
                                    unsafe8.putObject(obj5, j, zzeuVar10.zzc);
                                    i49 = i2;
                                    i50 = i3;
                                    i53 = i11;
                                    i54 = i28;
                                    i56 = i14;
                                    i52 = i59;
                                }
                            case 9:
                                i29 = i11;
                                z3 = 1048575;
                                i30 = i61;
                                zzhpVar4 = this;
                                if (i60 != 2) {
                                    i22 = i30;
                                    unsafe2 = unsafe8;
                                    i23 = i59;
                                    i26 = i9;
                                    i24 = i55;
                                    zzeuVar3 = zzeuVar10;
                                    i25 = i29;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i6622222222 = i22;
                                    i12 = i25;
                                    i17 = i6622222222;
                                    break;
                                } else {
                                    Object zzw = zzhpVar4.zzw(obj5, i29);
                                    i51 = zzev.zzn(zzw, zzhpVar4.zzt(i29), bArr, i9, i2, zzeuVar);
                                    zzhpVar4.zzE(obj5, i29, zzw);
                                    i49 = i2;
                                    i54 = i30;
                                    i55 = i64 | i55;
                                    i53 = i29;
                                    i56 = i14;
                                    i52 = i59;
                                    i50 = i3;
                                }
                            case 10:
                                i29 = i11;
                                z3 = 1048575;
                                i30 = i61;
                                zzhpVar4 = this;
                                if (i60 != 2) {
                                    i22 = i30;
                                    unsafe2 = unsafe8;
                                    i23 = i59;
                                    i26 = i9;
                                    i24 = i55;
                                    zzeuVar3 = zzeuVar10;
                                    i25 = i29;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i66222222222 = i22;
                                    i12 = i25;
                                    i17 = i66222222222;
                                    break;
                                } else {
                                    i55 |= i64;
                                    i51 = zzev.zza(bArr, i9, zzeuVar10);
                                    unsafe8.putObject(obj5, j, zzeuVar10.zzc);
                                    i49 = i2;
                                    i50 = i3;
                                    i54 = i30;
                                    i56 = i14;
                                    i53 = i29;
                                    i52 = i59;
                                }
                            case 12:
                                int i70 = i11;
                                i30 = i61;
                                if (i60 != 0) {
                                    i22 = i30;
                                    unsafe2 = unsafe8;
                                    i23 = i59;
                                    i26 = i9;
                                    i24 = i55;
                                    zzeuVar3 = zzeuVar10;
                                    i25 = i70;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i662222222222 = i22;
                                    i12 = i25;
                                    i17 = i662222222222;
                                    break;
                                } else {
                                    i51 = zzev.zzi(bArr, i9, zzeuVar10);
                                    int i71 = zzeuVar10.zza;
                                    zzhpVar4 = this;
                                    zzgj zzs = zzhpVar4.zzs(i70);
                                    if ((i62 & Integer.MIN_VALUE) == 0 || zzs == null || zzs.zza(i71)) {
                                        i29 = i70;
                                        i55 |= i64;
                                        unsafe8.putInt(obj5, j, i71);
                                    } else {
                                        i29 = i70;
                                        zzd(obj).zzj(i30, Long.valueOf(i71));
                                    }
                                    i49 = i2;
                                    i50 = i3;
                                    i54 = i30;
                                    i56 = i14;
                                    i53 = i29;
                                    i52 = i59;
                                }
                            case 15:
                                i31 = i11;
                                if (i60 != 0) {
                                    i24 = i55;
                                    i22 = i61;
                                    unsafe2 = unsafe8;
                                    i25 = i31;
                                    i23 = i59;
                                    i26 = i9;
                                    zzeuVar3 = zzeuVar10;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i6622222222222 = i22;
                                    i12 = i25;
                                    i17 = i6622222222222;
                                    break;
                                } else {
                                    i55 |= i64;
                                    i51 = zzev.zzi(bArr, i9, zzeuVar10);
                                    unsafe8.putInt(obj5, j, zzfk.zzb(zzeuVar10.zza));
                                    zzhpVar4 = this;
                                    i50 = i3;
                                    i54 = i61;
                                    i53 = i31;
                                    i56 = i14;
                                    i52 = i59;
                                    i49 = i2;
                                }
                            case 16:
                                if (i60 != 0) {
                                    i26 = i9;
                                    i24 = i55;
                                    zzeuVar3 = zzeuVar10;
                                    i22 = i61;
                                    i23 = i59;
                                    i25 = i11;
                                    unsafe2 = unsafe8;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i66222222222222 = i22;
                                    i12 = i25;
                                    i17 = i66222222222222;
                                    break;
                                } else {
                                    int zzl2 = zzev.zzl(bArr, i9, zzeuVar10);
                                    i31 = i11;
                                    unsafe8.putLong(obj, j, zzfk.zzc(zzeuVar10.zzb));
                                    zzhpVar4 = this;
                                    i50 = i3;
                                    i55 |= i64;
                                    i51 = zzl2;
                                    i54 = i61;
                                    i53 = i31;
                                    i56 = i14;
                                    i52 = i59;
                                    i49 = i2;
                                }
                            default:
                                i19 = i9;
                                i20 = i11;
                                z = 1048575;
                                zzhpVar4 = this;
                                if (i60 != 3) {
                                    unsafe2 = unsafe8;
                                    zzeuVar3 = zzeuVar10;
                                    i22 = i61;
                                    i23 = i59;
                                    i24 = i55;
                                    i25 = i20;
                                    i26 = i19;
                                    zzeuVar2 = zzeuVar3;
                                    i15 = i23;
                                    i13 = i24;
                                    i16 = i26;
                                    i4 = i3;
                                    unsafe = unsafe2;
                                    int i662222222222222 = i22;
                                    i12 = i25;
                                    i17 = i662222222222222;
                                    break;
                                } else {
                                    Object zzw2 = zzhpVar4.zzw(obj5, i20);
                                    int zzm = zzev.zzm(zzw2, zzhpVar4.zzt(i20), bArr, i19, i2, (i59 << 3) | 4, zzeuVar);
                                    zzhpVar4.zzE(obj5, i20, zzw2);
                                    i50 = i3;
                                    zzeuVar10 = zzeuVar;
                                    unsafe8 = unsafe8;
                                    i52 = i59;
                                    i53 = i20;
                                    i49 = i2;
                                    i51 = zzm;
                                    i56 = i14;
                                    i54 = i61;
                                    i55 |= i64;
                                }
                        }
                    } else {
                        int i72 = i9;
                        i14 = i56;
                        zzeu zzeuVar11 = zzeuVar10;
                        int i73 = i61;
                        Unsafe unsafe9 = unsafe8;
                        i13 = i55;
                        int i74 = i11;
                        if (zzp != 27) {
                            i34 = i72;
                            if (zzp > 49) {
                                unsafe3 = unsafe9;
                                zzeu zzeuVar12 = zzeuVar11;
                                zzhp<T> zzhpVar5 = zzhpVar4;
                                i32 = i74;
                                int i75 = i59;
                                if (zzp != 50) {
                                    long j2 = iArr[i32 + 2] & 1048575;
                                    switch (zzp) {
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                            unsafe = unsafe3;
                                            i12 = i32;
                                            str = str;
                                            i15 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            zzeuVar2 = zzeuVar;
                                            if (i60 == 1) {
                                                i51 = i34 + 8;
                                                unsafe.putObject(obj5, j, Double.valueOf(Double.longBitsToDouble(zzev.zzp(bArr, i34))));
                                                unsafe.putInt(obj5, j2, i15);
                                                if (i51 == i34) {
                                                    i4 = i3;
                                                    i16 = i51;
                                                    break;
                                                } else {
                                                    i49 = i2;
                                                    i50 = i3;
                                                    i54 = i17;
                                                    zzeuVar10 = zzeuVar2;
                                                    i52 = i15;
                                                    unsafe8 = unsafe;
                                                    i56 = i14;
                                                    i53 = i12;
                                                    i55 = i13;
                                                    zzhpVar4 = this;
                                                    break;
                                                }
                                            }
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                            unsafe = unsafe3;
                                            i12 = i32;
                                            str = str;
                                            i15 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            zzeuVar2 = zzeuVar;
                                            if (i60 == 5) {
                                                i51 = i34 + 4;
                                                unsafe.putObject(obj5, j, Float.valueOf(Float.intBitsToFloat(zzev.zzb(bArr, i34))));
                                                unsafe.putInt(obj5, j2, i15);
                                                if (i51 == i34) {
                                                }
                                            }
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                            unsafe = unsafe3;
                                            i12 = i32;
                                            str = str;
                                            i15 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            zzeuVar2 = zzeuVar;
                                            if (i60 == 0) {
                                                i51 = zzev.zzl(bArr, i34, zzeuVar2);
                                                unsafe.putObject(obj5, j, Long.valueOf(zzeuVar2.zzb));
                                                unsafe.putInt(obj5, j2, i15);
                                                if (i51 == i34) {
                                                }
                                            }
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            unsafe = unsafe3;
                                            i12 = i32;
                                            str = str;
                                            i15 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            zzeuVar2 = zzeuVar;
                                            if (i60 == 0) {
                                                i51 = zzev.zzi(bArr, i34, zzeuVar2);
                                                unsafe.putObject(obj5, j, Integer.valueOf(zzeuVar2.zza));
                                                unsafe.putInt(obj5, j2, i15);
                                                if (i51 == i34) {
                                                }
                                            }
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            unsafe = unsafe3;
                                            i12 = i32;
                                            str = str;
                                            i15 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            zzeuVar2 = zzeuVar;
                                            if (i60 == 1) {
                                                i51 = i34 + 8;
                                                unsafe.putObject(obj5, j, Long.valueOf(zzev.zzp(bArr, i34)));
                                                unsafe.putInt(obj5, j2, i15);
                                                if (i51 == i34) {
                                                }
                                            }
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            unsafe = unsafe3;
                                            i12 = i32;
                                            str = str;
                                            i15 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            zzeuVar2 = zzeuVar;
                                            if (i60 == 5) {
                                                i51 = i34 + 4;
                                                unsafe.putObject(obj5, j, Integer.valueOf(zzev.zzb(bArr, i34)));
                                                unsafe.putInt(obj5, j2, i15);
                                                if (i51 == i34) {
                                                }
                                            }
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                        case 58:
                                            unsafe = unsafe3;
                                            i12 = i32;
                                            str = str;
                                            i15 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            zzeuVar2 = zzeuVar;
                                            if (i60 == 0) {
                                                i51 = zzev.zzl(bArr, i34, zzeuVar2);
                                                unsafe.putObject(obj5, j, Boolean.valueOf(zzeuVar2.zzb != 0));
                                                unsafe.putInt(obj5, j2, i15);
                                                if (i51 == i34) {
                                                }
                                            }
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                        case 59:
                                            unsafe = unsafe3;
                                            i12 = i32;
                                            str = str;
                                            i15 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            zzeuVar2 = zzeuVar;
                                            if (i60 == 2) {
                                                int zzi2 = zzev.zzi(bArr, i34, zzeuVar2);
                                                int i76 = zzeuVar2.zza;
                                                if (i76 == 0) {
                                                    unsafe.putObject(obj5, j, "");
                                                } else {
                                                    int i77 = i62 & 536870912;
                                                    int i78 = zzi2 + i76;
                                                    if (i77 == 0 || zzix.zzb(bArr, zzi2, i78)) {
                                                        unsafe.putObject(obj5, j, new String(bArr, zzi2, i76, StandardCharsets.UTF_8));
                                                        zzi2 = i78;
                                                    } else {
                                                        throw new zzgs("Protocol message had invalid UTF-8.");
                                                    }
                                                }
                                                unsafe.putInt(obj5, j2, i15);
                                                i51 = zzi2;
                                                if (i51 == i34) {
                                                }
                                            }
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                        case 60:
                                            i17 = i73;
                                            obj5 = obj;
                                            if (i60 == 2) {
                                                Object zzx = zzx(obj5, i75, i32);
                                                str = str;
                                                unsafe = unsafe3;
                                                i51 = zzev.zzn(zzx, zzt(i32), bArr, i34, i2, zzeuVar);
                                                zzF(obj5, i75, i32, zzx);
                                                i12 = i32;
                                                i15 = i75;
                                                zzeuVar2 = zzeuVar;
                                                i17 = i17;
                                                if (i51 == i34) {
                                                }
                                            } else {
                                                str = str;
                                                unsafe = unsafe3;
                                                zzeuVar2 = zzeuVar;
                                                i12 = i32;
                                                i15 = i75;
                                                i51 = i34;
                                                if (i51 == i34) {
                                                }
                                            }
                                            break;
                                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                            zzeuVar9 = zzeuVar;
                                            str6 = str;
                                            i48 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            if (i60 == 2) {
                                                zza2 = zzev.zza(bArr, i34, zzeuVar9);
                                                unsafe3.putObject(obj5, j, zzeuVar9.zzc);
                                                unsafe3.putInt(obj5, j2, i48);
                                                i51 = zza2;
                                                i12 = i32;
                                                str = str6;
                                                i15 = i48;
                                                unsafe = unsafe3;
                                                zzeuVar2 = zzeuVar9;
                                                if (i51 == i34) {
                                                }
                                            }
                                            i12 = i32;
                                            str = str6;
                                            i15 = i48;
                                            unsafe = unsafe3;
                                            zzeuVar2 = zzeuVar9;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                        case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                            zzeuVar9 = zzeuVar;
                                            str6 = str;
                                            i48 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            if (i60 == 0) {
                                                int zzi3 = zzev.zzi(bArr, i34, zzeuVar9);
                                                int i79 = zzeuVar9.zza;
                                                zzgj zzs2 = zzs(i32);
                                                if (zzs2 == null || zzs2.zza(i79)) {
                                                    unsafe3.putObject(obj5, j, Integer.valueOf(i79));
                                                    unsafe3.putInt(obj5, j2, i48);
                                                } else {
                                                    zzd(obj).zzj(i17, Long.valueOf(i79));
                                                }
                                                i51 = zzi3;
                                                i12 = i32;
                                                str = str6;
                                                i15 = i48;
                                                unsafe = unsafe3;
                                                zzeuVar2 = zzeuVar9;
                                                if (i51 == i34) {
                                                }
                                            }
                                            i12 = i32;
                                            str = str6;
                                            i15 = i48;
                                            unsafe = unsafe3;
                                            zzeuVar2 = zzeuVar9;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                            zzeuVar9 = zzeuVar;
                                            str6 = str;
                                            i48 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            if (i60 == 0) {
                                                i34 = i34;
                                                zza2 = zzev.zzi(bArr, i34, zzeuVar9);
                                                unsafe3.putObject(obj5, j, Integer.valueOf(zzfk.zzb(zzeuVar9.zza)));
                                                unsafe3.putInt(obj5, j2, i48);
                                                i51 = zza2;
                                                i12 = i32;
                                                str = str6;
                                                i15 = i48;
                                                unsafe = unsafe3;
                                                zzeuVar2 = zzeuVar9;
                                                if (i51 == i34) {
                                                }
                                            } else {
                                                i34 = i34;
                                                i12 = i32;
                                                str = str6;
                                                i15 = i48;
                                                unsafe = unsafe3;
                                                zzeuVar2 = zzeuVar9;
                                                i51 = i34;
                                                if (i51 == i34) {
                                                }
                                            }
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                            zzeuVar9 = zzeuVar;
                                            i48 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            if (i60 == 0) {
                                                int zzl3 = zzev.zzl(bArr, i34, zzeuVar9);
                                                unsafe3.putObject(obj5, j, Long.valueOf(zzfk.zzc(zzeuVar9.zzb)));
                                                unsafe3.putInt(obj5, j2, i48);
                                                i51 = zzl3;
                                                i12 = i32;
                                                str = str;
                                                i34 = i34;
                                                i15 = i48;
                                                unsafe = unsafe3;
                                                zzeuVar2 = zzeuVar9;
                                                if (i51 == i34) {
                                                }
                                            } else {
                                                i12 = i32;
                                                str = str;
                                                i34 = i34;
                                                i15 = i48;
                                                unsafe = unsafe3;
                                                zzeuVar2 = zzeuVar9;
                                                i51 = i34;
                                                if (i51 == i34) {
                                                }
                                            }
                                            break;
                                        case 68:
                                            if (i60 == 3) {
                                                i17 = i73;
                                                zzeuVar9 = zzeuVar;
                                                i48 = i75;
                                                obj5 = obj;
                                                Object zzx2 = zzx(obj5, i48, i32);
                                                str = str;
                                                int zzm2 = zzev.zzm(zzx2, zzt(i32), bArr, i34, i2, (i17 & (-8)) | 4, zzeuVar);
                                                zzF(obj5, i48, i32, zzx2);
                                                i12 = i32;
                                                i51 = zzm2;
                                                i15 = i48;
                                                unsafe = unsafe3;
                                                zzeuVar2 = zzeuVar9;
                                                if (i51 == i34) {
                                                }
                                            } else {
                                                str = str;
                                                obj5 = obj;
                                                unsafe = unsafe3;
                                                i12 = i32;
                                                i15 = i75;
                                                i17 = i73;
                                                zzeuVar2 = zzeuVar;
                                                i51 = i34;
                                                if (i51 == i34) {
                                                }
                                            }
                                            break;
                                        default:
                                            unsafe = unsafe3;
                                            i12 = i32;
                                            str = str;
                                            i15 = i75;
                                            i17 = i73;
                                            obj5 = obj;
                                            zzeuVar2 = zzeuVar;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                            break;
                                    }
                                } else if (i60 == 2) {
                                    Object zzv = zzhpVar5.zzv(i32);
                                    int i80 = i73;
                                    Unsafe unsafe10 = unsafe3;
                                    Object object = unsafe10.getObject(obj, j);
                                    if (!((zzhg) object).zze()) {
                                        zzhg zzb2 = zzhg.zza().zzb();
                                        zzhh.zza(zzb2, object);
                                        unsafe10.putObject(obj, j, zzb2);
                                        object = zzb2;
                                    }
                                    zzhe zzc = ((zzhf) zzv).zzc();
                                    zzhg zzhgVar = (zzhg) object;
                                    int zzi4 = zzev.zzi(bArr, i34, zzeuVar12);
                                    int i81 = zzeuVar12.zza;
                                    if (i81 >= 0 && i81 <= i2 - zzi4) {
                                        int i82 = zzi4 + i81;
                                        Object obj6 = zzc.zzb;
                                        Object obj7 = zzc.zzd;
                                        Object obj8 = obj6;
                                        Object obj9 = obj7;
                                        while (zzi4 < i82) {
                                            Object obj10 = obj9;
                                            int i83 = zzi4 + 1;
                                            byte b = bArr[zzi4];
                                            if (b < 0) {
                                                i83 = zzev.zzj(b, bArr, i83, zzeuVar12);
                                                b = zzeuVar12.zza;
                                            }
                                            Object obj11 = obj8;
                                            int i84 = b >>> 3;
                                            int i85 = i80;
                                            int i86 = b & 7;
                                            if (i84 != 1) {
                                                if (i84 == 2) {
                                                    zzjb zzjbVar = zzc.zzc;
                                                    if (i86 == zzjbVar.zza()) {
                                                        i46 = i85;
                                                        zzi4 = zzO(bArr, i83, i2, zzjbVar, obj7.getClass(), zzeuVar);
                                                        obj9 = zzeuVar.zzc;
                                                        str = str;
                                                        obj8 = obj11;
                                                        zzeuVar12 = zzeuVar;
                                                        obj7 = obj7;
                                                        unsafe10 = unsafe10;
                                                        i80 = i46;
                                                    }
                                                }
                                                zzeuVar8 = zzeuVar;
                                                unsafe7 = unsafe10;
                                                obj3 = obj11;
                                                str5 = str;
                                                i46 = i85;
                                                i47 = i75;
                                                obj4 = obj7;
                                            } else {
                                                zzeuVar8 = zzeuVar;
                                                unsafe7 = unsafe10;
                                                obj3 = obj11;
                                                str5 = str;
                                                i46 = i85;
                                                i47 = i75;
                                                obj4 = obj7;
                                                zzjb zzjbVar2 = zzc.zza;
                                                if (i86 == zzjbVar2.zza()) {
                                                    zzi4 = zzO(bArr, i83, i2, zzjbVar2, null, zzeuVar);
                                                    obj8 = zzeuVar8.zzc;
                                                    str = str5;
                                                    obj9 = obj10;
                                                    zzeuVar12 = zzeuVar8;
                                                    obj7 = obj4;
                                                    unsafe10 = unsafe7;
                                                    i75 = i47;
                                                    i80 = i46;
                                                }
                                            }
                                            zzi4 = zzev.zzo(b, bArr, i83, i2, zzeuVar8);
                                            obj9 = obj10;
                                            str = str5;
                                            obj8 = obj3;
                                            zzeuVar12 = zzeuVar8;
                                            obj7 = obj4;
                                            unsafe10 = unsafe7;
                                            i75 = i47;
                                            i80 = i46;
                                        }
                                        Object obj12 = obj9;
                                        int i87 = i80;
                                        zzeu zzeuVar13 = zzeuVar12;
                                        Unsafe unsafe11 = unsafe10;
                                        String str7 = str;
                                        int i88 = i75;
                                        Object obj13 = obj8;
                                        if (zzi4 == i82) {
                                            zzhgVar.put(obj13, obj12);
                                            if (i82 != i34) {
                                                obj5 = obj;
                                                i50 = i3;
                                                i53 = i32;
                                                i51 = i82;
                                                i49 = i2;
                                                i56 = i14;
                                                i55 = i13;
                                                unsafe8 = unsafe11;
                                                i52 = i88;
                                                i54 = i87;
                                                zzhpVar4 = this;
                                                zzeuVar10 = zzeuVar13;
                                            } else {
                                                i12 = i32;
                                                str = str7;
                                                i16 = i82;
                                                zzeuVar2 = zzeuVar13;
                                                unsafe = unsafe11;
                                                i15 = i88;
                                                i17 = i87;
                                                obj5 = obj;
                                                i4 = i3;
                                            }
                                        } else {
                                            throw new zzgs(str7);
                                        }
                                    }
                                } else {
                                    zzeuVar4 = zzeuVar12;
                                    i33 = i73;
                                    str2 = str;
                                    i35 = i75;
                                    i4 = i3;
                                    i12 = i32;
                                    str = str2;
                                    zzeuVar2 = zzeuVar4;
                                    i16 = i34;
                                    unsafe = unsafe3;
                                    i15 = i35;
                                    i17 = i33;
                                }
                            } else {
                                long j3 = i62;
                                zzgl zzglVar = (zzgl) unsafe9.getObject(obj5, j);
                                if (!zzglVar.zzc()) {
                                    int size = zzglVar.size();
                                    zzglVar = zzglVar.zzd(size + size);
                                    unsafe9.putObject(obj5, j, zzglVar);
                                }
                                zzgl zzglVar2 = zzglVar;
                                switch (zzp) {
                                    case 18:
                                    case 35:
                                        zzeuVar5 = zzeuVar11;
                                        i36 = i59;
                                        unsafe4 = unsafe9;
                                        i37 = i73;
                                        str3 = str;
                                        i38 = i2;
                                        zzhpVar2 = zzhpVar4;
                                        i39 = i74;
                                        if (i60 != 2) {
                                            if (i60 == 1) {
                                                i51 = i34 + 8;
                                                int i89 = zzev.zza;
                                                zzfq zzfqVar = (zzfq) zzglVar2;
                                                zzfqVar.zzf(Double.longBitsToDouble(zzev.zzp(bArr, i34)));
                                                while (i51 < i38) {
                                                    int zzi5 = zzev.zzi(bArr, i51, zzeuVar5);
                                                    if (i37 == zzeuVar5.zza) {
                                                        zzfqVar.zzf(Double.longBitsToDouble(zzev.zzp(bArr, zzi5)));
                                                        i51 = zzi5 + 8;
                                                    }
                                                }
                                            }
                                            str = str3;
                                            zzhpVar3 = zzhpVar2;
                                            i51 = i34;
                                            if (i51 == i34) {
                                                i4 = i3;
                                                i16 = i51;
                                                i12 = i39;
                                                i17 = i37;
                                                i15 = i36;
                                                zzeuVar2 = zzeuVar5;
                                                unsafe = unsafe4;
                                                break;
                                            } else {
                                                i50 = i3;
                                                i53 = i39;
                                                i54 = i37;
                                                i52 = i36;
                                                zzhpVar4 = zzhpVar3;
                                                i56 = i14;
                                                i55 = i13;
                                                unsafe8 = unsafe4;
                                                obj5 = obj;
                                                zzeu zzeuVar14 = zzeuVar5;
                                                i49 = i38;
                                                zzeuVar10 = zzeuVar14;
                                                break;
                                            }
                                        } else {
                                            int i90 = zzev.zza;
                                            zzfq zzfqVar2 = (zzfq) zzglVar2;
                                            i51 = zzev.zzi(bArr, i34, zzeuVar5);
                                            int i91 = zzeuVar5.zza;
                                            if (i91 >= 0) {
                                                if (i91 <= bArr.length - i51) {
                                                    int i92 = i51 + i91;
                                                    zzfqVar2.zzg(zzfqVar2.size() + (i91 >> 3));
                                                    while (i51 < i92) {
                                                        zzfqVar2.zzf(Double.longBitsToDouble(zzev.zzp(bArr, i51)));
                                                        i51 += 8;
                                                    }
                                                    if (i51 != i92) {
                                                        throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                } else {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        }
                                        str = str3;
                                        zzhpVar3 = zzhpVar2;
                                        if (i51 == i34) {
                                        }
                                    case 19:
                                    case 36:
                                        zzeuVar5 = zzeuVar11;
                                        i36 = i59;
                                        unsafe4 = unsafe9;
                                        i37 = i73;
                                        str3 = str;
                                        i38 = i2;
                                        zzhpVar2 = zzhpVar4;
                                        i39 = i74;
                                        if (i60 == 2) {
                                            int i93 = zzev.zza;
                                            zzga zzgaVar = (zzga) zzglVar2;
                                            i51 = zzev.zzi(bArr, i34, zzeuVar5);
                                            int i94 = zzeuVar5.zza;
                                            if (i94 >= 0) {
                                                if (i94 <= bArr.length - i51) {
                                                    int i95 = i51 + i94;
                                                    zzgaVar.zzg(zzgaVar.size() + (i94 >> 2));
                                                    while (i51 < i95) {
                                                        zzgaVar.zzf(Float.intBitsToFloat(zzev.zzb(bArr, i51)));
                                                        i51 += 4;
                                                    }
                                                    if (i51 != i95) {
                                                        throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                } else {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        } else {
                                            if (i60 == 5) {
                                                i51 = i34 + 4;
                                                int i96 = zzev.zza;
                                                zzga zzgaVar2 = (zzga) zzglVar2;
                                                zzgaVar2.zzf(Float.intBitsToFloat(zzev.zzb(bArr, i34)));
                                                while (i51 < i38) {
                                                    int zzi6 = zzev.zzi(bArr, i51, zzeuVar5);
                                                    if (i37 == zzeuVar5.zza) {
                                                        zzgaVar2.zzf(Float.intBitsToFloat(zzev.zzb(bArr, zzi6)));
                                                        i51 = zzi6 + 4;
                                                    }
                                                }
                                            }
                                            str = str3;
                                            zzhpVar3 = zzhpVar2;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        }
                                        str = str3;
                                        zzhpVar3 = zzhpVar2;
                                        if (i51 == i34) {
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        zzeuVar5 = zzeuVar11;
                                        i36 = i59;
                                        unsafe4 = unsafe9;
                                        i37 = i73;
                                        str3 = str;
                                        i38 = i2;
                                        zzhpVar2 = zzhpVar4;
                                        i39 = i74;
                                        if (i60 == 2) {
                                            int i97 = zzev.zza;
                                            zzha zzhaVar = (zzha) zzglVar2;
                                            i51 = zzev.zzi(bArr, i34, zzeuVar5);
                                            int i98 = zzeuVar5.zza;
                                            if (i98 >= 0) {
                                                if (i98 > bArr.length - i51) {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                int i99 = i98 + i51;
                                                while (i51 < i99) {
                                                    i51 = zzev.zzl(bArr, i51, zzeuVar5);
                                                    zzhaVar.zzf(zzeuVar5.zzb);
                                                }
                                                if (i51 != i99) {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        } else {
                                            if (i60 == 0) {
                                                int i100 = zzev.zza;
                                                zzha zzhaVar2 = (zzha) zzglVar2;
                                                i51 = zzev.zzl(bArr, i34, zzeuVar5);
                                                zzhaVar2.zzf(zzeuVar5.zzb);
                                                while (i51 < i38) {
                                                    int zzi7 = zzev.zzi(bArr, i51, zzeuVar5);
                                                    if (i37 == zzeuVar5.zza) {
                                                        i51 = zzev.zzl(bArr, zzi7, zzeuVar5);
                                                        zzhaVar2.zzf(zzeuVar5.zzb);
                                                    }
                                                }
                                            }
                                            str = str3;
                                            zzhpVar3 = zzhpVar2;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        }
                                        str = str3;
                                        zzhpVar3 = zzhpVar2;
                                        if (i51 == i34) {
                                        }
                                        break;
                                    case 22:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                    case 39:
                                    case 43:
                                        zzeuVar6 = zzeuVar11;
                                        unsafe4 = unsafe9;
                                        i37 = i73;
                                        i38 = i2;
                                        zzhpVar2 = zzhpVar4;
                                        i39 = i74;
                                        i40 = i59;
                                        if (i60 == 2) {
                                            i51 = zzev.zzf(bArr, i34, zzglVar2, zzeuVar6);
                                            zzeuVar5 = zzeuVar6;
                                            zzhpVar3 = zzhpVar2;
                                            i36 = i40;
                                            if (i51 == i34) {
                                            }
                                        } else if (i60 == 0) {
                                            i36 = i40;
                                            zzeuVar5 = zzeuVar6;
                                            i51 = zzev.zzk(i37, bArr, i34, i2, zzglVar2, zzeuVar);
                                            zzhpVar3 = zzhpVar2;
                                            if (i51 == i34) {
                                            }
                                        } else {
                                            zzeuVar5 = zzeuVar6;
                                            i36 = i40;
                                            zzhpVar3 = zzhpVar2;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        zzeuVar6 = zzeuVar11;
                                        unsafe4 = unsafe9;
                                        i37 = i73;
                                        String str8 = str;
                                        i38 = i2;
                                        zzhpVar2 = zzhpVar4;
                                        i39 = i74;
                                        i40 = i59;
                                        if (i60 == 2) {
                                            int i101 = zzev.zza;
                                            zzha zzhaVar3 = (zzha) zzglVar2;
                                            i51 = zzev.zzi(bArr, i34, zzeuVar6);
                                            int i102 = zzeuVar6.zza;
                                            if (i102 >= 0) {
                                                if (i102 <= bArr.length - i51) {
                                                    int i103 = i51 + i102;
                                                    zzhaVar3.zzg(zzhaVar3.size() + (i102 >> 3));
                                                    while (i51 < i103) {
                                                        zzhaVar3.zzf(zzev.zzp(bArr, i51));
                                                        i51 += 8;
                                                        str8 = str8;
                                                    }
                                                    str = str8;
                                                    if (i51 != i103) {
                                                        throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                } else {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        } else {
                                            str = str8;
                                            if (i60 == 1) {
                                                i51 = i34 + 8;
                                                int i104 = zzev.zza;
                                                zzha zzhaVar4 = (zzha) zzglVar2;
                                                zzhaVar4.zzf(zzev.zzp(bArr, i34));
                                                while (i51 < i38) {
                                                    int zzi8 = zzev.zzi(bArr, i51, zzeuVar6);
                                                    if (i37 == zzeuVar6.zza) {
                                                        zzhaVar4.zzf(zzev.zzp(bArr, zzi8));
                                                        i51 = zzi8 + 8;
                                                    }
                                                }
                                            }
                                            zzeuVar5 = zzeuVar6;
                                            zzhpVar3 = zzhpVar2;
                                            i36 = i40;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        }
                                        zzeuVar5 = zzeuVar6;
                                        zzhpVar3 = zzhpVar2;
                                        i36 = i40;
                                        if (i51 == i34) {
                                        }
                                        break;
                                    case 24:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                    case 41:
                                    case 45:
                                        zzeuVar6 = zzeuVar11;
                                        unsafe4 = unsafe9;
                                        i37 = i73;
                                        str4 = str;
                                        i38 = i2;
                                        zzhpVar2 = zzhpVar4;
                                        i39 = i74;
                                        i40 = i59;
                                        if (i60 == 2) {
                                            int i105 = zzev.zza;
                                            zzgh zzghVar = (zzgh) zzglVar2;
                                            i51 = zzev.zzi(bArr, i34, zzeuVar6);
                                            int i106 = zzeuVar6.zza;
                                            if (i106 >= 0) {
                                                if (i106 <= bArr.length - i51) {
                                                    int i107 = i51 + i106;
                                                    zzghVar.zzi(zzghVar.size() + (i106 >> 2));
                                                    while (i51 < i107) {
                                                        zzghVar.zzh(zzev.zzb(bArr, i51));
                                                        i51 += 4;
                                                    }
                                                    if (i51 != i107) {
                                                        throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                } else {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        } else {
                                            if (i60 == 5) {
                                                i51 = i34 + 4;
                                                int i108 = zzev.zza;
                                                zzgh zzghVar2 = (zzgh) zzglVar2;
                                                zzghVar2.zzh(zzev.zzb(bArr, i34));
                                                while (i51 < i38) {
                                                    int zzi9 = zzev.zzi(bArr, i51, zzeuVar6);
                                                    if (i37 == zzeuVar6.zza) {
                                                        zzghVar2.zzh(zzev.zzb(bArr, zzi9));
                                                        i51 = zzi9 + 4;
                                                    }
                                                }
                                            }
                                            str = str4;
                                            zzeuVar5 = zzeuVar6;
                                            zzhpVar3 = zzhpVar2;
                                            i36 = i40;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        }
                                        str = str4;
                                        zzeuVar5 = zzeuVar6;
                                        zzhpVar3 = zzhpVar2;
                                        i36 = i40;
                                        if (i51 == i34) {
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        zzeuVar6 = zzeuVar11;
                                        unsafe4 = unsafe9;
                                        i37 = i73;
                                        str4 = str;
                                        i38 = i2;
                                        zzhpVar2 = zzhpVar4;
                                        i39 = i74;
                                        i40 = i59;
                                        if (i60 == 2) {
                                            int i109 = zzev.zza;
                                            zzew zzewVar = (zzew) zzglVar2;
                                            i51 = zzev.zzi(bArr, i34, zzeuVar6);
                                            int i110 = zzeuVar6.zza;
                                            if (i110 >= 0) {
                                                if (i110 > bArr.length - i51) {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                int i111 = i110 + i51;
                                                while (i51 < i111) {
                                                    int zzl4 = zzev.zzl(bArr, i51, zzeuVar6);
                                                    zzewVar.zze(zzeuVar6.zzb != 0);
                                                    i51 = zzl4;
                                                }
                                                if (i51 != i111) {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        } else {
                                            if (i60 == 0) {
                                                int i112 = zzev.zza;
                                                zzew zzewVar2 = (zzew) zzglVar2;
                                                i51 = zzev.zzl(bArr, i34, zzeuVar6);
                                                zzewVar2.zze(zzeuVar6.zzb != 0);
                                                while (i51 < i38) {
                                                    int zzi10 = zzev.zzi(bArr, i51, zzeuVar6);
                                                    if (i37 == zzeuVar6.zza) {
                                                        i51 = zzev.zzl(bArr, zzi10, zzeuVar6);
                                                        zzewVar2.zze(zzeuVar6.zzb != 0);
                                                    }
                                                }
                                            }
                                            str = str4;
                                            zzeuVar5 = zzeuVar6;
                                            zzhpVar3 = zzhpVar2;
                                            i36 = i40;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        }
                                        str = str4;
                                        zzeuVar5 = zzeuVar6;
                                        zzhpVar3 = zzhpVar2;
                                        i36 = i40;
                                        if (i51 == i34) {
                                        }
                                        break;
                                    case 26:
                                        zzeuVar6 = zzeuVar11;
                                        unsafe4 = unsafe9;
                                        i37 = i73;
                                        str4 = str;
                                        i38 = i2;
                                        zzhpVar2 = zzhpVar4;
                                        i39 = i74;
                                        if (i60 != 2) {
                                            i36 = i59;
                                            str = str4;
                                            zzeuVar5 = zzeuVar6;
                                            zzhpVar3 = zzhpVar2;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        } else if ((j3 & 536870912) == 0) {
                                            int zzi11 = zzev.zzi(bArr, i34, zzeuVar6);
                                            int i113 = zzeuVar6.zza;
                                            if (i113 < 0) {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i113 == 0) {
                                                obj2 = "";
                                                zzglVar2.add(obj2);
                                            } else {
                                                obj2 = "";
                                                zzglVar2.add(new String(bArr, zzi11, i113, StandardCharsets.UTF_8));
                                                zzi11 += i113;
                                            }
                                            while (zzi11 < i38) {
                                                int zzi12 = zzev.zzi(bArr, zzi11, zzeuVar6);
                                                if (i37 == zzeuVar6.zza) {
                                                    zzi11 = zzev.zzi(bArr, zzi12, zzeuVar6);
                                                    int i114 = zzeuVar6.zza;
                                                    if (i114 < 0) {
                                                        throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i114 == 0) {
                                                        zzglVar2.add(obj2);
                                                    } else {
                                                        zzglVar2.add(new String(bArr, zzi11, i114, StandardCharsets.UTF_8));
                                                        zzi11 += i114;
                                                    }
                                                } else {
                                                    i36 = i59;
                                                    i51 = zzi11;
                                                    str = str4;
                                                    zzeuVar5 = zzeuVar6;
                                                    zzhpVar3 = zzhpVar2;
                                                    if (i51 == i34) {
                                                    }
                                                }
                                            }
                                            i36 = i59;
                                            i51 = zzi11;
                                            str = str4;
                                            zzeuVar5 = zzeuVar6;
                                            zzhpVar3 = zzhpVar2;
                                            if (i51 == i34) {
                                            }
                                        } else {
                                            int zzi13 = zzev.zzi(bArr, i34, zzeuVar6);
                                            int i115 = zzeuVar6.zza;
                                            if (i115 < 0) {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i115 == 0) {
                                                zzglVar2.add("");
                                                i40 = i59;
                                            } else {
                                                int i116 = zzi13 + i115;
                                                if (zzix.zzb(bArr, zzi13, i116)) {
                                                    i40 = i59;
                                                    zzglVar2.add(new String(bArr, zzi13, i115, StandardCharsets.UTF_8));
                                                    zzi13 = i116;
                                                } else {
                                                    throw new zzgs("Protocol message had invalid UTF-8.");
                                                }
                                            }
                                            while (zzi13 < i38) {
                                                int zzi14 = zzev.zzi(bArr, zzi13, zzeuVar6);
                                                if (i37 == zzeuVar6.zza) {
                                                    zzi13 = zzev.zzi(bArr, zzi14, zzeuVar6);
                                                    int i117 = zzeuVar6.zza;
                                                    if (i117 < 0) {
                                                        throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i117 == 0) {
                                                        zzglVar2.add("");
                                                    } else {
                                                        int i118 = zzi13 + i117;
                                                        if (zzix.zzb(bArr, zzi13, i118)) {
                                                            zzglVar2.add(new String(bArr, zzi13, i117, StandardCharsets.UTF_8));
                                                            zzi13 = i118;
                                                        } else {
                                                            throw new zzgs("Protocol message had invalid UTF-8.");
                                                        }
                                                    }
                                                } else {
                                                    i51 = zzi13;
                                                    str = str4;
                                                    zzeuVar5 = zzeuVar6;
                                                    zzhpVar3 = zzhpVar2;
                                                    i36 = i40;
                                                    if (i51 == i34) {
                                                    }
                                                }
                                            }
                                            i51 = zzi13;
                                            str = str4;
                                            zzeuVar5 = zzeuVar6;
                                            zzhpVar3 = zzhpVar2;
                                            i36 = i40;
                                            if (i51 == i34) {
                                            }
                                        }
                                        break;
                                    case 27:
                                        zzeuVar7 = zzeuVar11;
                                        i41 = i73;
                                        i39 = i74;
                                        unsafe5 = unsafe9;
                                        i38 = i2;
                                        if (i60 == 2) {
                                            unsafe4 = unsafe5;
                                            i37 = i41;
                                            int zze = zzev.zze(zzt(i39), i41, bArr, i34, i2, zzglVar2, zzeuVar);
                                            i38 = i38;
                                            zzeuVar5 = zzeuVar7;
                                            zzhpVar3 = this;
                                            i36 = i59;
                                            i51 = zze;
                                            if (i51 == i34) {
                                            }
                                        }
                                        i37 = i41;
                                        unsafe4 = unsafe5;
                                        zzeuVar5 = zzeuVar7;
                                        i36 = i59;
                                        zzhpVar3 = this;
                                        i51 = i34;
                                        if (i51 == i34) {
                                        }
                                        break;
                                    case 28:
                                        zzeuVar7 = zzeuVar11;
                                        i41 = i73;
                                        i39 = i74;
                                        unsafe5 = unsafe9;
                                        i38 = i2;
                                        if (i60 == 2) {
                                            i51 = zzev.zzi(bArr, i34, zzeuVar7);
                                            int i119 = zzeuVar7.zza;
                                            if (i119 >= 0) {
                                                if (i119 > bArr.length - i51) {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i119 == 0) {
                                                    zzglVar2.add(zzfg.zza);
                                                } else {
                                                    zzglVar2.add(zzfg.zzk(bArr, i51, i119));
                                                    i51 += i119;
                                                }
                                                while (i51 < i38) {
                                                    int zzi15 = zzev.zzi(bArr, i51, zzeuVar7);
                                                    if (i41 == zzeuVar7.zza) {
                                                        i51 = zzev.zzi(bArr, zzi15, zzeuVar7);
                                                        int i120 = zzeuVar7.zza;
                                                        if (i120 >= 0) {
                                                            if (i120 > bArr.length - i51) {
                                                                throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            }
                                                            if (i120 == 0) {
                                                                zzglVar2.add(zzfg.zza);
                                                            } else {
                                                                zzglVar2.add(zzfg.zzk(bArr, i51, i120));
                                                                i51 += i120;
                                                            }
                                                        } else {
                                                            throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                    } else {
                                                        i37 = i41;
                                                        unsafe4 = unsafe5;
                                                        zzeuVar5 = zzeuVar7;
                                                        i36 = i59;
                                                        zzhpVar3 = this;
                                                        if (i51 == i34) {
                                                        }
                                                    }
                                                }
                                                i37 = i41;
                                                unsafe4 = unsafe5;
                                                zzeuVar5 = zzeuVar7;
                                                i36 = i59;
                                                zzhpVar3 = this;
                                                if (i51 == i34) {
                                                }
                                            } else {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        }
                                        i37 = i41;
                                        unsafe4 = unsafe5;
                                        zzeuVar5 = zzeuVar7;
                                        i36 = i59;
                                        zzhpVar3 = this;
                                        i51 = i34;
                                        if (i51 == i34) {
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        if (i60 == 2) {
                                            zzk = zzev.zzf(bArr, i34, zzglVar2, zzeuVar11);
                                            zzeuVar7 = zzeuVar11;
                                            unsafe6 = unsafe9;
                                            i42 = i74;
                                            i38 = i2;
                                        } else if (i60 == 0) {
                                            zzeuVar7 = zzeuVar11;
                                            i42 = i74;
                                            unsafe6 = unsafe9;
                                            i38 = i2;
                                            zzk = zzev.zzk(i73, bArr, i34, i2, zzglVar2, zzeuVar);
                                        } else {
                                            i36 = i59;
                                            unsafe4 = unsafe9;
                                            i37 = i73;
                                            i39 = i74;
                                            zzhpVar3 = this;
                                            zzeuVar5 = zzeuVar11;
                                            i38 = i2;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        }
                                        zzgj zzs3 = zzhpVar4.zzs(i42);
                                        zzil zzilVar = zzhpVar4.zzl;
                                        int i121 = zzhx.zza;
                                        if (zzs3 == null) {
                                            i43 = zzk;
                                            i44 = i42;
                                        } else if (zzglVar2 instanceof RandomAccess) {
                                            int size2 = zzglVar2.size();
                                            i43 = zzk;
                                            Object obj14 = null;
                                            int i122 = 0;
                                            int i123 = 0;
                                            while (i122 < size2) {
                                                int i124 = i42;
                                                Integer num = (Integer) zzglVar2.get(i122);
                                                int intValue = num.intValue();
                                                if (zzs3.zza(intValue)) {
                                                    if (i122 != i123) {
                                                        zzglVar2.set(i123, num);
                                                    }
                                                    i123++;
                                                } else {
                                                    obj14 = zzhx.zzn(obj5, i59, intValue, obj14, zzilVar);
                                                }
                                                i122++;
                                                i42 = i124;
                                            }
                                            i44 = i42;
                                            if (i123 != size2) {
                                                zzglVar2.subList(i123, size2).clear();
                                            }
                                        } else {
                                            i43 = zzk;
                                            i44 = i42;
                                            Iterator it = zzglVar2.iterator();
                                            Object obj15 = null;
                                            while (it.hasNext()) {
                                                int intValue2 = ((Integer) it.next()).intValue();
                                                if (!zzs3.zza(intValue2)) {
                                                    obj15 = zzhx.zzn(obj5, i59, intValue2, obj15, zzilVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        i51 = i43;
                                        i37 = i73;
                                        unsafe4 = unsafe6;
                                        i39 = i44;
                                        zzeuVar5 = zzeuVar7;
                                        i36 = i59;
                                        zzhpVar3 = this;
                                        if (i51 == i34) {
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i45 = i73;
                                        if (i60 == 2) {
                                            int i125 = zzev.zza;
                                            zzgh zzghVar3 = (zzgh) zzglVar2;
                                            int zzi16 = zzev.zzi(bArr, i34, zzeuVar11);
                                            int i126 = zzeuVar11.zza;
                                            if (i126 >= 0) {
                                                if (i126 > bArr.length - zzi16) {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                int i127 = i126 + zzi16;
                                                while (zzi16 < i127) {
                                                    zzi16 = zzev.zzi(bArr, zzi16, zzeuVar11);
                                                    zzghVar3.zzh(zzfk.zzb(zzeuVar11.zza));
                                                }
                                                if (zzi16 != i127) {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i36 = i59;
                                                unsafe4 = unsafe9;
                                                i37 = i45;
                                                zzeuVar5 = zzeuVar11;
                                                i51 = zzi16;
                                                i38 = i2;
                                                zzhpVar3 = zzhpVar4;
                                                i39 = i74;
                                                if (i51 == i34) {
                                                }
                                            } else {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        } else if (i60 == 0) {
                                            int i128 = zzev.zza;
                                            zzgh zzghVar4 = (zzgh) zzglVar2;
                                            zzi = zzev.zzi(bArr, i34, zzeuVar11);
                                            zzghVar4.zzh(zzfk.zzb(zzeuVar11.zza));
                                            while (zzi < i2) {
                                                int zzi17 = zzev.zzi(bArr, zzi, zzeuVar11);
                                                if (i45 == zzeuVar11.zza) {
                                                    zzi = zzev.zzi(bArr, zzi17, zzeuVar11);
                                                    zzghVar4.zzh(zzfk.zzb(zzeuVar11.zza));
                                                } else {
                                                    i36 = i59;
                                                    unsafe4 = unsafe9;
                                                    i37 = i45;
                                                    zzeuVar5 = zzeuVar11;
                                                    i51 = zzi;
                                                    i38 = i2;
                                                    zzhpVar3 = zzhpVar4;
                                                    i39 = i74;
                                                    if (i51 == i34) {
                                                    }
                                                }
                                            }
                                            i36 = i59;
                                            unsafe4 = unsafe9;
                                            i37 = i45;
                                            zzeuVar5 = zzeuVar11;
                                            i51 = zzi;
                                            i38 = i2;
                                            zzhpVar3 = zzhpVar4;
                                            i39 = i74;
                                            if (i51 == i34) {
                                            }
                                        } else {
                                            i36 = i59;
                                            unsafe4 = unsafe9;
                                            i37 = i45;
                                            zzeuVar5 = zzeuVar11;
                                            i38 = i2;
                                            zzhpVar3 = zzhpVar4;
                                            i39 = i74;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        }
                                        break;
                                    case 34:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                                        if (i60 == 2) {
                                            int i129 = zzev.zza;
                                            zzha zzhaVar5 = (zzha) zzglVar2;
                                            int zzi18 = zzev.zzi(bArr, i34, zzeuVar11);
                                            int i130 = zzeuVar11.zza;
                                            if (i130 >= 0) {
                                                if (i130 > bArr.length - zzi18) {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                int i131 = i130 + zzi18;
                                                while (zzi18 < i131) {
                                                    int zzl5 = zzev.zzl(bArr, zzi18, zzeuVar11);
                                                    zzhaVar5.zzf(zzfk.zzc(zzeuVar11.zzb));
                                                    zzi18 = zzl5;
                                                }
                                                if (zzi18 != i131) {
                                                    throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzeuVar5 = zzeuVar11;
                                                i51 = zzi18;
                                                i36 = i59;
                                                unsafe4 = unsafe9;
                                                i37 = i73;
                                                i38 = i2;
                                                zzhpVar3 = zzhpVar4;
                                                i39 = i74;
                                                if (i51 == i34) {
                                                }
                                            } else {
                                                throw new zzgs("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                        } else if (i60 == 0) {
                                            int i132 = zzev.zza;
                                            zzha zzhaVar6 = (zzha) zzglVar2;
                                            zzi = zzev.zzl(bArr, i34, zzeuVar11);
                                            zzhaVar6.zzf(zzfk.zzc(zzeuVar11.zzb));
                                            while (true) {
                                                if (zzi < i2) {
                                                    int zzi19 = zzev.zzi(bArr, zzi, zzeuVar11);
                                                    i45 = i73;
                                                    if (i45 == zzeuVar11.zza) {
                                                        zzi = zzev.zzl(bArr, zzi19, zzeuVar11);
                                                        zzhaVar6.zzf(zzfk.zzc(zzeuVar11.zzb));
                                                        i73 = i45;
                                                    }
                                                } else {
                                                    i45 = i73;
                                                }
                                            }
                                            i36 = i59;
                                            unsafe4 = unsafe9;
                                            i37 = i45;
                                            zzeuVar5 = zzeuVar11;
                                            i51 = zzi;
                                            i38 = i2;
                                            zzhpVar3 = zzhpVar4;
                                            i39 = i74;
                                            if (i51 == i34) {
                                            }
                                        } else {
                                            zzeuVar5 = zzeuVar11;
                                            i36 = i59;
                                            unsafe4 = unsafe9;
                                            i37 = i73;
                                            i38 = i2;
                                            zzhpVar3 = zzhpVar4;
                                            i39 = i74;
                                            i51 = i34;
                                            if (i51 == i34) {
                                            }
                                        }
                                        break;
                                    default:
                                        zzeuVar5 = zzeuVar11;
                                        i36 = i59;
                                        unsafe4 = unsafe9;
                                        i37 = i73;
                                        str3 = str;
                                        i38 = i2;
                                        zzhpVar2 = zzhpVar4;
                                        i39 = i74;
                                        if (i60 == 3) {
                                            int i133 = (i37 & (-8)) | 4;
                                            zzhw zzt = zzhpVar2.zzt(i39);
                                            str = str3;
                                            zzhpVar3 = zzhpVar2;
                                            i51 = zzev.zzc(zzt, bArr, i34, i2, i133, zzeuVar);
                                            zzglVar2.add(zzeuVar5.zzc);
                                            while (i51 < i38) {
                                                int zzi20 = zzev.zzi(bArr, i51, zzeuVar5);
                                                if (i37 == zzeuVar5.zza) {
                                                    i51 = zzev.zzc(zzt, bArr, zzi20, i2, i133, zzeuVar);
                                                    zzglVar2.add(zzeuVar5.zzc);
                                                } else if (i51 == i34) {
                                                }
                                            }
                                            if (i51 == i34) {
                                            }
                                        }
                                        str = str3;
                                        zzhpVar3 = zzhpVar2;
                                        i51 = i34;
                                        if (i51 == i34) {
                                        }
                                        break;
                                }
                            }
                        } else if (i60 == 2) {
                            zzgl zzglVar3 = (zzgl) unsafe9.getObject(obj5, j);
                            if (!zzglVar3.zzc()) {
                                int size3 = zzglVar3.size();
                                zzglVar3 = zzglVar3.zzd(size3 == 0 ? 10 : size3 + size3);
                                unsafe9.putObject(obj5, j, zzglVar3);
                            }
                            zzgl zzglVar4 = zzglVar3;
                            i52 = i59;
                            int zze2 = zzev.zze(zzhpVar4.zzt(i74), i73, bArr, i72, i2, zzglVar4, zzeuVar);
                            i50 = i3;
                            zzeuVar10 = zzeuVar11;
                            unsafe8 = unsafe9;
                            i51 = zze2;
                            i53 = i74;
                            i49 = i2;
                            i56 = i14;
                            i54 = i73;
                            i55 = i13;
                        } else {
                            zzeuVar4 = zzeuVar11;
                            i32 = i74;
                            unsafe3 = unsafe9;
                            i33 = i73;
                            str2 = str;
                            i34 = i72;
                            i35 = i59;
                            i4 = i3;
                            i12 = i32;
                            str = str2;
                            zzeuVar2 = zzeuVar4;
                            i16 = i34;
                            unsafe = unsafe3;
                            i15 = i35;
                            i17 = i33;
                        }
                        obj5 = obj;
                    }
                }
                if (i17 != i4 || i4 == 0) {
                    if (this.zzh) {
                        zzft zzftVar = zzeuVar2.zzd;
                        int i134 = zzft.zzb;
                        int i135 = zzet.zza;
                        if (zzftVar != zzft.zza) {
                            zzhm zzhmVar = this.zzg;
                            int i136 = zzev.zza;
                            if (zzftVar.zza(zzhmVar, i15) == null) {
                                i18 = i17;
                                i51 = zzev.zzh(i17, bArr, i16, i2, zzd(obj), zzeuVar);
                                i49 = i2;
                                i52 = i15;
                                unsafe8 = unsafe;
                                i50 = i4;
                                zzhpVar4 = this;
                                i54 = i18;
                                i56 = i14;
                                i53 = i12;
                                i55 = i13;
                                zzeuVar10 = zzeuVar;
                            } else {
                                throw null;
                            }
                        }
                    }
                    i18 = i17;
                    i51 = zzev.zzh(i18, bArr, i16, i2, zzd(obj), zzeuVar);
                    i49 = i2;
                    i52 = i15;
                    unsafe8 = unsafe;
                    i50 = i4;
                    zzhpVar4 = this;
                    i54 = i18;
                    i56 = i14;
                    i53 = i12;
                    i55 = i13;
                    zzeuVar10 = zzeuVar;
                } else {
                    i7 = 1048575;
                    zzhpVar = this;
                    i5 = i16;
                    i6 = i17;
                    i56 = i14;
                    i55 = i13;
                }
            } else {
                zzhpVar = zzhpVar4;
                str = "Failed to parse the message.";
                unsafe = unsafe8;
                i4 = i50;
                i5 = i51;
                i6 = i54;
                i7 = 1048575;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhw
    public final Object zze() {
        return ((zzgg) this.zzg).zzs();
    }

    @Override // com.google.android.gms.internal.play_billing.zzhw
    public final void zzf(Object obj) {
        if (zzK(obj)) {
            if (obj instanceof zzgg) {
                zzgg zzggVar = (zzgg) obj;
                zzggVar.zzC(Integer.MAX_VALUE);
                zzggVar.zza = 0;
                zzggVar.zzA();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int zzq = zzq(i);
                int i2 = 1048575 & zzq;
                int zzp = zzp(zzq);
                long j = i2;
                if (zzp != 9) {
                    if (zzp != 60 && zzp != 68) {
                        switch (zzp) {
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
                                ((zzgl) zzis.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzhg) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzM(obj, iArr[i], i)) {
                        zzt(i).zzf(zzb.getObject(obj, j));
                    }
                }
                if (zzH(obj, i)) {
                    zzt(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzl.zzb(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhw
    public final void zzg(Object obj, Object obj2) {
        zzz(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i < iArr.length) {
                int zzq = zzq(i);
                int i2 = 1048575 & zzq;
                int zzp = zzp(zzq);
                int i3 = iArr[i];
                long j = i2;
                switch (zzp) {
                    case 0:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzo(obj, j, zzis.zza(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 1:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzp(obj, j, zzis.zzb(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 2:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzr(obj, j, zzis.zzd(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 3:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzr(obj, j, zzis.zzd(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 4:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzq(obj, j, zzis.zzc(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 5:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzr(obj, j, zzis.zzd(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 6:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzq(obj, j, zzis.zzc(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 7:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzm(obj, j, zzis.zzw(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 8:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzs(obj, j, zzis.zzf(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 9:
                        zzA(obj, obj2, i);
                        break;
                    case 10:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzs(obj, j, zzis.zzf(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 11:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzq(obj, j, zzis.zzc(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 12:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzq(obj, j, zzis.zzc(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 13:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzq(obj, j, zzis.zzc(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 14:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzr(obj, j, zzis.zzd(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 15:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzq(obj, j, zzis.zzc(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 16:
                        if (!zzH(obj2, i)) {
                            break;
                        } else {
                            zzis.zzr(obj, j, zzis.zzd(obj2, j));
                            zzC(obj, i);
                            break;
                        }
                    case 17:
                        zzA(obj, obj2, i);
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
                        zzgl zzglVar = (zzgl) zzis.zzf(obj, j);
                        zzgl zzglVar2 = (zzgl) zzis.zzf(obj2, j);
                        int size = zzglVar.size();
                        int size2 = zzglVar2.size();
                        if (size > 0 && size2 > 0) {
                            if (!zzglVar.zzc()) {
                                zzglVar = zzglVar.zzd(size2 + size);
                            }
                            zzglVar.addAll(zzglVar2);
                        }
                        if (size > 0) {
                            zzglVar2 = zzglVar;
                        }
                        zzis.zzs(obj, j, zzglVar2);
                        break;
                    case 50:
                        int i4 = zzhx.zza;
                        zzis.zzs(obj, j, zzhh.zza(zzis.zzf(obj, j), zzis.zzf(obj2, j)));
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
                        if (!zzM(obj2, i3, i)) {
                            break;
                        } else {
                            zzis.zzs(obj, j, zzis.zzf(obj2, j));
                            zzD(obj, i3, i);
                            break;
                        }
                    case 60:
                        zzB(obj, obj2, i);
                        break;
                    case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    case 62:
                    case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    case 64:
                    case 65:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                        if (!zzM(obj2, i3, i)) {
                            break;
                        } else {
                            zzis.zzs(obj, j, zzis.zzf(obj2, j));
                            zzD(obj, i3, i);
                            break;
                        }
                    case 68:
                        zzB(obj, obj2, i);
                        break;
                }
                i += 3;
            } else {
                zzhx.zzp(this.zzl, obj, obj2);
                if (this.zzh) {
                    zzhx.zzo(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhw
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzeu zzeuVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzeuVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // com.google.android.gms.internal.play_billing.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzi(Object obj, zzjd zzjdVar) throws IOException {
        Map.Entry entry;
        int[] iArr;
        int i;
        Map.Entry entry2;
        int i2;
        int i3;
        int i4;
        Map.Entry entry3;
        if (this.zzh) {
            zzfy zzfyVar = ((zzgd) obj).zzb;
            if (!zzfyVar.zza.isEmpty()) {
                entry = (Map.Entry) zzfyVar.zzf().next();
                iArr = this.zzc;
                Unsafe unsafe = zzb;
                int i5 = 1048575;
                int i6 = 1048575;
                int i7 = 0;
                i = 0;
                while (i < iArr.length) {
                    int zzq = zzq(i);
                    int zzp = zzp(zzq);
                    int i8 = iArr[i];
                    if (zzp <= 17) {
                        int i9 = iArr[i + 2];
                        int i10 = i9 & i5;
                        if (i10 != i6) {
                            i7 = i10 == i5 ? 0 : unsafe.getInt(obj, i10);
                            i6 = i10;
                        }
                        i2 = i6;
                        i3 = i7;
                        i4 = 1 << (i9 >>> 20);
                    } else {
                        i2 = i6;
                        i3 = i7;
                        i4 = 0;
                    }
                    if (entry == null) {
                        long j = zzq & i5;
                        switch (zzp) {
                            case 0:
                                entry3 = entry;
                                if (!zzI(obj, i, i2, i3, i4)) {
                                    break;
                                } else {
                                    zzjdVar.zzf(i8, zzis.zza(obj, j));
                                    continue;
                                }
                            case 1:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzo(i8, zzis.zzb(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 2:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzt(i8, unsafe.getLong(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 3:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzL(i8, unsafe.getLong(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 4:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzr(i8, unsafe.getInt(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 5:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzm(i8, unsafe.getLong(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 6:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzk(i8, unsafe.getInt(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 7:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzb(i8, zzis.zzw(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 8:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzP(i8, unsafe.getObject(obj, j), zzjdVar);
                                    break;
                                } else {
                                    continue;
                                }
                            case 9:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzw(i8, unsafe.getObject(obj, j), zzt(i));
                                    break;
                                } else {
                                    continue;
                                }
                            case 10:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzd(i8, (zzfg) unsafe.getObject(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 11:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzJ(i8, unsafe.getInt(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 12:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzi(i8, unsafe.getInt(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 13:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzy(i8, unsafe.getInt(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 14:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzA(i8, unsafe.getLong(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 15:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzC(i8, unsafe.getInt(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 16:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzE(i8, unsafe.getLong(obj, j));
                                    break;
                                } else {
                                    continue;
                                }
                            case 17:
                                entry3 = entry;
                                if (zzI(obj, i, i2, i3, i4)) {
                                    zzjdVar.zzq(i8, unsafe.getObject(obj, j), zzt(i));
                                    break;
                                } else {
                                    continue;
                                }
                            case 18:
                                zzhx.zzr(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 19:
                                zzhx.zzv(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 20:
                                zzhx.zzx(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 21:
                                zzhx.zzD(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 22:
                                zzhx.zzw(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 23:
                                zzhx.zzu(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 24:
                                zzhx.zzt(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 25:
                                zzhx.zzq(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 26:
                                int i11 = iArr[i];
                                List list = (List) unsafe.getObject(obj, j);
                                int i12 = zzhx.zza;
                                if (list != null && !list.isEmpty()) {
                                    zzjdVar.zzI(i11, list);
                                    break;
                                }
                                break;
                            case 27:
                                int i13 = iArr[i];
                                List list2 = (List) unsafe.getObject(obj, j);
                                zzhw zzt = zzt(i);
                                int i14 = zzhx.zza;
                                if (list2 != null && !list2.isEmpty()) {
                                    for (int i15 = 0; i15 < list2.size(); i15++) {
                                        ((zzfp) zzjdVar).zzw(i13, list2.get(i15), zzt);
                                    }
                                    break;
                                }
                                break;
                            case 28:
                                int i16 = iArr[i];
                                List list3 = (List) unsafe.getObject(obj, j);
                                int i17 = zzhx.zza;
                                if (list3 != null && !list3.isEmpty()) {
                                    zzjdVar.zze(i16, list3);
                                    break;
                                }
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                zzhx.zzC(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 30:
                                zzhx.zzs(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                zzhx.zzy(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 32:
                                zzhx.zzz(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 33:
                                zzhx.zzA(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 34:
                                zzhx.zzB(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, false);
                                break;
                            case 35:
                                zzhx.zzr(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 36:
                                zzhx.zzv(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 37:
                                zzhx.zzx(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 38:
                                zzhx.zzD(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 39:
                                zzhx.zzw(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 40:
                                zzhx.zzu(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 41:
                                zzhx.zzt(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 42:
                                zzhx.zzq(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 43:
                                zzhx.zzC(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 44:
                                zzhx.zzs(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 45:
                                zzhx.zzy(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 46:
                                zzhx.zzz(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case 47:
                                zzhx.zzA(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                                zzhx.zzB(iArr[i], (List) unsafe.getObject(obj, j), zzjdVar, true);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                int i18 = iArr[i];
                                List list4 = (List) unsafe.getObject(obj, j);
                                zzhw zzt2 = zzt(i);
                                int i19 = zzhx.zza;
                                if (list4 != null && !list4.isEmpty()) {
                                    for (int i20 = 0; i20 < list4.size(); i20++) {
                                        ((zzfp) zzjdVar).zzq(i18, list4.get(i20), zzt2);
                                    }
                                    break;
                                }
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    zzjdVar.zzv(i8, ((zzhf) zzv(i)).zzc(), (zzhg) object);
                                    break;
                                }
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzf(i8, ((Double) zzis.zzf(obj, j)).doubleValue());
                                    break;
                                }
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzo(i8, ((Float) zzis.zzf(obj, j)).floatValue());
                                    break;
                                }
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzt(i8, zzr(obj, j));
                                    break;
                                }
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzL(i8, zzr(obj, j));
                                    break;
                                }
                                break;
                            case 55:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzr(i8, zzm(obj, j));
                                    break;
                                }
                                break;
                            case 56:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzm(i8, zzr(obj, j));
                                    break;
                                }
                                break;
                            case 57:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzk(i8, zzm(obj, j));
                                    break;
                                }
                                break;
                            case 58:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzb(i8, ((Boolean) zzis.zzf(obj, j)).booleanValue());
                                    break;
                                }
                                break;
                            case 59:
                                if (zzM(obj, i8, i)) {
                                    zzP(i8, unsafe.getObject(obj, j), zzjdVar);
                                    break;
                                }
                                break;
                            case 60:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzw(i8, unsafe.getObject(obj, j), zzt(i));
                                    break;
                                }
                                break;
                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzd(i8, (zzfg) unsafe.getObject(obj, j));
                                    break;
                                }
                                break;
                            case 62:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzJ(i8, zzm(obj, j));
                                    break;
                                }
                                break;
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzi(i8, zzm(obj, j));
                                    break;
                                }
                                break;
                            case 64:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzy(i8, zzm(obj, j));
                                    break;
                                }
                                break;
                            case 65:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzA(i8, zzr(obj, j));
                                    break;
                                }
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzC(i8, zzm(obj, j));
                                    break;
                                }
                                break;
                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzE(i8, zzr(obj, j));
                                    break;
                                }
                                break;
                            case 68:
                                if (zzM(obj, i8, i)) {
                                    zzjdVar.zzq(i8, unsafe.getObject(obj, j), zzt(i));
                                    break;
                                }
                                break;
                        }
                        entry3 = entry;
                        i += 3;
                        i6 = i2;
                        entry = entry3;
                        i7 = i3;
                        i5 = 1048575;
                    } else {
                        throw null;
                    }
                }
                entry2 = entry;
                if (entry2 != null) {
                    ((zzgg) obj).zzc.zzl(zzjdVar);
                    return;
                } else {
                    throw null;
                }
            }
        }
        entry = null;
        iArr = this.zzc;
        Unsafe unsafe2 = zzb;
        int i52 = 1048575;
        int i62 = 1048575;
        int i72 = 0;
        i = 0;
        while (i < iArr.length) {
        }
        entry2 = entry;
        if (entry2 != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x01c2, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x001e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01c2 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzj(Object obj, Object obj2) {
        boolean zzE;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzq = zzq(i);
            int zzp = zzp(zzq);
            if (zzp <= 50 || zzp >= 69) {
                long j = zzq & 1048575;
                switch (zzp) {
                    case 0:
                        if (zzG(obj, obj2, i) && Double.doubleToLongBits(zzis.zza(obj, j)) == Double.doubleToLongBits(zzis.zza(obj2, j))) {
                            break;
                        }
                        return false;
                    case 1:
                        if (zzG(obj, obj2, i) && Float.floatToIntBits(zzis.zzb(obj, j)) == Float.floatToIntBits(zzis.zzb(obj2, j))) {
                            break;
                        }
                        return false;
                    case 2:
                        if (zzG(obj, obj2, i) && zzis.zzd(obj, j) == zzis.zzd(obj2, j)) {
                            break;
                        }
                        return false;
                    case 3:
                        if (zzG(obj, obj2, i) && zzis.zzd(obj, j) == zzis.zzd(obj2, j)) {
                            break;
                        }
                        return false;
                    case 4:
                        if (zzG(obj, obj2, i) && zzis.zzc(obj, j) == zzis.zzc(obj2, j)) {
                            break;
                        }
                        return false;
                    case 5:
                        if (zzG(obj, obj2, i) && zzis.zzd(obj, j) == zzis.zzd(obj2, j)) {
                            break;
                        }
                        return false;
                    case 6:
                        if (zzG(obj, obj2, i) && zzis.zzc(obj, j) == zzis.zzc(obj2, j)) {
                            break;
                        }
                        return false;
                    case 7:
                        if (zzG(obj, obj2, i) && zzis.zzw(obj, j) == zzis.zzw(obj2, j)) {
                            break;
                        }
                        return false;
                    case 8:
                        if (zzG(obj, obj2, i) && zzhx.zzE(zzis.zzf(obj, j), zzis.zzf(obj2, j))) {
                            break;
                        }
                        return false;
                    case 9:
                        if (zzG(obj, obj2, i) && zzhx.zzE(zzis.zzf(obj, j), zzis.zzf(obj2, j))) {
                            break;
                        }
                        return false;
                    case 10:
                        if (zzG(obj, obj2, i) && zzhx.zzE(zzis.zzf(obj, j), zzis.zzf(obj2, j))) {
                            break;
                        }
                        return false;
                    case 11:
                        if (zzG(obj, obj2, i) && zzis.zzc(obj, j) == zzis.zzc(obj2, j)) {
                            break;
                        }
                        return false;
                    case 12:
                        if (zzG(obj, obj2, i) && zzis.zzc(obj, j) == zzis.zzc(obj2, j)) {
                            break;
                        }
                        return false;
                    case 13:
                        if (zzG(obj, obj2, i) && zzis.zzc(obj, j) == zzis.zzc(obj2, j)) {
                            break;
                        }
                        return false;
                    case 14:
                        if (zzG(obj, obj2, i) && zzis.zzd(obj, j) == zzis.zzd(obj2, j)) {
                            break;
                        }
                        return false;
                    case 15:
                        if (zzG(obj, obj2, i) && zzis.zzc(obj, j) == zzis.zzc(obj2, j)) {
                            break;
                        }
                        return false;
                    case 16:
                        if (zzG(obj, obj2, i) && zzis.zzd(obj, j) == zzis.zzd(obj2, j)) {
                            break;
                        }
                        return false;
                    case 17:
                        if (zzG(obj, obj2, i) && zzhx.zzE(zzis.zzf(obj, j), zzis.zzf(obj2, j))) {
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
                        zzE = zzhx.zzE(zzis.zzf(obj, j), zzis.zzf(obj2, j));
                        if (zzE) {
                            return false;
                        }
                        break;
                    case 50:
                        zzE = zzhx.zzE(zzis.zzf(obj, j), zzis.zzf(obj2, j));
                        if (zzE) {
                        }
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
                    case 65:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    case 68:
                        if (zzL(obj, obj2, i) && zzhx.zzE(zzis.zzf(obj, j), zzis.zzf(obj2, j))) {
                            break;
                        }
                        return false;
                }
            }
        }
        int i2 = this.zzk;
        while (true) {
            int[] iArr = this.zzi;
            if (i2 < iArr.length) {
                int i3 = iArr[i2];
                if (!zzL(obj, obj2, i3)) {
                    return false;
                }
                if (!zzM(obj, 0, i3)) {
                    long zzq2 = zzq(i3) & 1048575;
                    if (!zzhx.zzE(zzis.zzf(obj, zzq2), zzis.zzf(obj2, zzq2))) {
                        return false;
                    }
                }
                i2++;
            } else {
                if (!((zzgg) obj).zzc.equals(((zzgg) obj2).zzc)) {
                    return false;
                }
                if (this.zzh) {
                    return ((zzgd) obj).zzb.equals(((zzgd) obj2).zzb);
                }
                return true;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhw
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.zzj) {
            int i6 = this.zzi[i4];
            int zzq = zzq(i6);
            int[] iArr = this.zzc;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i5) {
                if (i8 != 1048575) {
                    i3 = zzb.getInt(obj, i8);
                }
                i2 = i3;
                i = i8;
            } else {
                i = i5;
                i2 = i3;
            }
            if ((268435456 & zzq) != 0 && !zzI(obj, i6, i, i2, i9)) {
                return false;
            }
            int zzp = zzp(zzq);
            if (zzp != 9 && zzp != 17) {
                if (zzp != 27) {
                    if (zzp == 60 || zzp == 68) {
                        if (zzM(obj, iArr[i6], i6) && !zzJ(obj, zzq, zzt(i6))) {
                            return false;
                        }
                    } else if (zzp != 49) {
                        if (zzp != 50) {
                            continue;
                        } else {
                            zzhg zzhgVar = (zzhg) zzis.zzf(obj, zzq & 1048575);
                            if (!zzhgVar.isEmpty() && ((zzhf) zzv(i6)).zzc().zzc.zzb() == zzjc.MESSAGE) {
                                zzhw zzhwVar = null;
                                for (Object obj2 : zzhgVar.values()) {
                                    if (zzhwVar == null) {
                                        zzhwVar = zzht.zza().zzb(obj2.getClass());
                                    }
                                    if (!zzhwVar.zzk(obj2)) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
                List list = (List) zzis.zzf(obj, zzq & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzhw zzt = zzt(i6);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!zzt.zzk(list.get(i10))) {
                            return false;
                        }
                    }
                }
            } else if (zzI(obj, i6, i, i2, i9) && !zzJ(obj, zzq, zzt(i6))) {
                return false;
            }
            i4++;
            i5 = i;
            i3 = i2;
        }
        return !this.zzh || ((zzgd) obj).zzb.zzj();
    }
}
