package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.IOException;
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
final class zzamg<T> implements zzamv<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzanp.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzamc zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzamk zzn;
    private final zzalm zzo;
    private final zzano<?, ?> zzp;
    private final zzakm<?> zzq;
    private final zzalz zzr;

    private zzamg(int[] iArr, Object[] objArr, int i9, int i10, zzamc zzamcVar, boolean z8, int[] iArr2, int i11, int i12, zzamk zzamkVar, zzalm zzalmVar, zzano<?, ?> zzanoVar, zzakm<?> zzakmVar, zzalz zzalzVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i9;
        this.zzf = i10;
        this.zzi = zzamcVar instanceof zzaky;
        this.zzh = zzakmVar != null && zzakmVar.zza(zzamcVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i11;
        this.zzm = i12;
        this.zzn = zzamkVar;
        this.zzo = zzalmVar;
        this.zzp = zzanoVar;
        this.zzq = zzakmVar;
        this.zzg = zzamcVar;
        this.zzr = zzalzVar;
    }

    private static <T> double zza(T t5, long j9) {
        return ((Double) zzanp.zze(t5, j9)).doubleValue();
    }

    private static <T> float zzb(T t5, long j9) {
        return ((Float) zzanp.zze(t5, j9)).floatValue();
    }

    private static <T> int zzc(T t5, long j9) {
        return ((Integer) zzanp.zze(t5, j9)).intValue();
    }

    private static <T> long zzd(T t5, long j9) {
        return ((Long) zzanp.zze(t5, j9)).longValue();
    }

    private final zzamv zze(int i9) {
        int i10 = (i9 / 3) << 1;
        zzamv zzamvVar = (zzamv) this.zzd[i10];
        if (zzamvVar != null) {
            return zzamvVar;
        }
        zzamv<T> zza2 = zzamr.zza().zza((Class) this.zzd[i10 + 1]);
        this.zzd[i10] = zza2;
        return zza2;
    }

    private final Object zzf(int i9) {
        return this.zzd[(i9 / 3) << 1];
    }

    private static boolean zzg(int i9) {
        return (i9 & 536870912) != 0;
    }

    private static int zza(byte[] bArr, int i9, int i10, zzanw zzanwVar, Class<?> cls, zzajk zzajkVar) {
        switch (zzamj.zza[zzanwVar.ordinal()]) {
            case 1:
                int zzd = zzajl.zzd(bArr, i9, zzajkVar);
                zzajkVar.zzc = Boolean.valueOf(zzajkVar.zzb != 0);
                return zzd;
            case 2:
                return zzajl.zza(bArr, i9, zzajkVar);
            case 3:
                zzajkVar.zzc = Double.valueOf(zzajl.zza(bArr, i9));
                return i9 + 8;
            case 4:
            case 5:
                zzajkVar.zzc = Integer.valueOf(zzajl.zzc(bArr, i9));
                return i9 + 4;
            case 6:
            case 7:
                zzajkVar.zzc = Long.valueOf(zzajl.zzd(bArr, i9));
                return i9 + 8;
            case 8:
                zzajkVar.zzc = Float.valueOf(zzajl.zzb(bArr, i9));
                return i9 + 4;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
            case 10:
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                int zzc = zzajl.zzc(bArr, i9, zzajkVar);
                zzajkVar.zzc = Integer.valueOf(zzajkVar.zza);
                return zzc;
            case 12:
            case 13:
                int zzd2 = zzajl.zzd(bArr, i9, zzajkVar);
                zzajkVar.zzc = Long.valueOf(zzajkVar.zzb);
                return zzd2;
            case 14:
                return zzajl.zza(zzamr.zza().zza((Class) cls), bArr, i9, i10, zzajkVar);
            case 15:
                int zzc2 = zzajl.zzc(bArr, i9, zzajkVar);
                zzajkVar.zzc = Integer.valueOf(zzakb.zze(zzajkVar.zza));
                return zzc2;
            case 16:
                int zzd3 = zzajl.zzd(bArr, i9, zzajkVar);
                zzajkVar.zzc = Long.valueOf(zzakb.zza(zzajkVar.zzb));
                return zzd3;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return zzajl.zzb(bArr, i9, zzajkVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final int zzc(int i9) {
        return this.zzc[i9 + 1];
    }

    private final zzald zzd(int i9) {
        return (zzald) this.zzd[((i9 / 3) << 1) + 1];
    }

    private static void zzf(Object obj) {
        if (!zzg(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzaky) {
            return ((zzaky) obj).zzu();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    public final int zzb(T t5) {
        int i9;
        int zza2;
        int i10;
        int zzc;
        int length = this.zzc.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int zzc2 = zzc(i12);
            int i13 = this.zzc[i12];
            long j9 = 1048575 & zzc2;
            int i14 = 37;
            switch ((zzc2 & 267386880) >>> 20) {
                case 0:
                    i9 = i11 * 53;
                    zza2 = zzalb.zza(Double.doubleToLongBits(zzanp.zza(t5, j9)));
                    i11 = zza2 + i9;
                    break;
                case 1:
                    i9 = i11 * 53;
                    zza2 = Float.floatToIntBits(zzanp.zzb(t5, j9));
                    i11 = zza2 + i9;
                    break;
                case 2:
                    i9 = i11 * 53;
                    zza2 = zzalb.zza(zzanp.zzd(t5, j9));
                    i11 = zza2 + i9;
                    break;
                case 3:
                    i9 = i11 * 53;
                    zza2 = zzalb.zza(zzanp.zzd(t5, j9));
                    i11 = zza2 + i9;
                    break;
                case 4:
                    i10 = i11 * 53;
                    zzc = zzanp.zzc(t5, j9);
                    i11 = i10 + zzc;
                    break;
                case 5:
                    i9 = i11 * 53;
                    zza2 = zzalb.zza(zzanp.zzd(t5, j9));
                    i11 = zza2 + i9;
                    break;
                case 6:
                    i10 = i11 * 53;
                    zzc = zzanp.zzc(t5, j9);
                    i11 = i10 + zzc;
                    break;
                case 7:
                    i9 = i11 * 53;
                    zza2 = zzalb.zza(zzanp.zzh(t5, j9));
                    i11 = zza2 + i9;
                    break;
                case 8:
                    i9 = i11 * 53;
                    zza2 = ((String) zzanp.zze(t5, j9)).hashCode();
                    i11 = zza2 + i9;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    Object zze = zzanp.zze(t5, j9);
                    if (zze != null) {
                        i14 = zze.hashCode();
                    }
                    i11 = (i11 * 53) + i14;
                    break;
                case 10:
                    i9 = i11 * 53;
                    zza2 = zzanp.zze(t5, j9).hashCode();
                    i11 = zza2 + i9;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    i10 = i11 * 53;
                    zzc = zzanp.zzc(t5, j9);
                    i11 = i10 + zzc;
                    break;
                case 12:
                    i10 = i11 * 53;
                    zzc = zzanp.zzc(t5, j9);
                    i11 = i10 + zzc;
                    break;
                case 13:
                    i10 = i11 * 53;
                    zzc = zzanp.zzc(t5, j9);
                    i11 = i10 + zzc;
                    break;
                case 14:
                    i9 = i11 * 53;
                    zza2 = zzalb.zza(zzanp.zzd(t5, j9));
                    i11 = zza2 + i9;
                    break;
                case 15:
                    i10 = i11 * 53;
                    zzc = zzanp.zzc(t5, j9);
                    i11 = i10 + zzc;
                    break;
                case 16:
                    i9 = i11 * 53;
                    zza2 = zzalb.zza(zzanp.zzd(t5, j9));
                    i11 = zza2 + i9;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    Object zze2 = zzanp.zze(t5, j9);
                    if (zze2 != null) {
                        i14 = zze2.hashCode();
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
                    i9 = i11 * 53;
                    zza2 = zzanp.zze(t5, j9).hashCode();
                    i11 = zza2 + i9;
                    break;
                case 50:
                    i9 = i11 * 53;
                    zza2 = zzanp.zze(t5, j9).hashCode();
                    i11 = zza2 + i9;
                    break;
                case 51:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzalb.zza(Double.doubleToLongBits(zza(t5, j9)));
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = Float.floatToIntBits(zzb(t5, j9));
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzalb.zza(zzd(t5, j9));
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzalb.zza(zzd(t5, j9));
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i10 = i11 * 53;
                        zzc = zzc(t5, j9);
                        i11 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzalb.zza(zzd(t5, j9));
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i10 = i11 * 53;
                        zzc = zzc(t5, j9);
                        i11 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzalb.zza(zze(t5, j9));
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = ((String) zzanp.zze(t5, j9)).hashCode();
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzanp.zze(t5, j9).hashCode();
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzanp.zze(t5, j9).hashCode();
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i10 = i11 * 53;
                        zzc = zzc(t5, j9);
                        i11 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i10 = i11 * 53;
                        zzc = zzc(t5, j9);
                        i11 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i10 = i11 * 53;
                        zzc = zzc(t5, j9);
                        i11 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzalb.zza(zzd(t5, j9));
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i10 = i11 * 53;
                        zzc = zzc(t5, j9);
                        i11 = i10 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzalb.zza(zzd(t5, j9));
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzc((zzamg<T>) t5, i13, i12)) {
                        i9 = i11 * 53;
                        zza2 = zzanp.zze(t5, j9).hashCode();
                        i11 = zza2 + i9;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = this.zzp.zzd(t5).hashCode() + (i11 * 53);
        return this.zzh ? (hashCode * 53) + this.zzq.zza(t5).hashCode() : hashCode;
    }

    public static zzann zzc(Object obj) {
        zzaky zzakyVar = (zzaky) obj;
        zzann zzannVar = zzakyVar.zzb;
        if (zzannVar != zzann.zzc()) {
            return zzannVar;
        }
        zzann zzd = zzann.zzd();
        zzakyVar.zzb = zzd;
        return zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    public final void zzd(T t5) {
        if (zzg(t5)) {
            if (t5 instanceof zzaky) {
                zzaky zzakyVar = (zzaky) t5;
                zzakyVar.zzb(f.API_PRIORITY_OTHER);
                zzakyVar.zza = 0;
                zzakyVar.zzt();
            }
            int length = this.zzc.length;
            for (int i9 = 0; i9 < length; i9 += 3) {
                int zzc = zzc(i9);
                long j9 = 1048575 & zzc;
                int i10 = (zzc & 267386880) >>> 20;
                if (i10 != 9) {
                    if (i10 != 60 && i10 != 68) {
                        switch (i10) {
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
                                this.zzo.zzb(t5, j9);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t5, j9);
                                if (object != null) {
                                    unsafe.putObject(t5, j9, this.zzr.zzc(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzc((zzamg<T>) t5, this.zzc[i9], i9)) {
                        zze(i9).zzd(zzb.getObject(t5, j9));
                    }
                }
                if (zzc((zzamg<T>) t5, i9)) {
                    zze(i9).zzd(zzb.getObject(t5, j9));
                }
            }
            this.zzp.zzf(t5);
            if (this.zzh) {
                this.zzq.zzc(t5);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.google.android.gms.internal.firebase-auth-api.zzamv] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25, types: [com.google.android.gms.internal.firebase-auth-api.zzamv] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    public final boolean zze(T t5) {
        int i9;
        int i10;
        zzamg<T> zzamgVar;
        T t6;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i12 < this.zzl) {
            int i14 = this.zzk[i12];
            int i15 = this.zzc[i14];
            int zzc = zzc(i14);
            int i16 = this.zzc[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i11) {
                if (i17 != 1048575) {
                    i13 = zzb.getInt(t5, i17);
                }
                i10 = i13;
                i9 = i17;
            } else {
                i9 = i11;
                i10 = i13;
            }
            if ((268435456 & zzc) != 0) {
                zzamgVar = this;
                t6 = t5;
                if (!zzamgVar.zza((zzamg<T>) t6, i14, i9, i10, i18)) {
                    return false;
                }
            } else {
                zzamgVar = this;
                t6 = t5;
            }
            int i19 = (267386880 & zzc) >>> 20;
            if (i19 != 9 && i19 != 17) {
                if (i19 != 27) {
                    if (i19 == 60 || i19 == 68) {
                        if (zzc((zzamg<T>) t6, i15, i14) && !zza((Object) t6, zzc, zze(i14))) {
                            return false;
                        }
                    } else if (i19 != 49) {
                        if (i19 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzd = zzamgVar.zzr.zzd(zzanp.zze(t6, zzc & 1048575));
                            if (zzd.isEmpty()) {
                                continue;
                            } else if (zzamgVar.zzr.zza(zzf(i14)).zzc.zzb() == zzaod.MESSAGE) {
                                ?? r32 = 0;
                                for (Object obj : zzd.values()) {
                                    r32 = r32;
                                    if (r32 == 0) {
                                        r32 = zzamr.zza().zza((Class) obj.getClass());
                                    }
                                    if (!r32.zze(obj)) {
                                        return false;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                List list = (List) zzanp.zze(t6, zzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    ?? zze = zze(i14);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zze.zze(list.get(i20))) {
                            return false;
                        }
                    }
                }
            } else if (zzamgVar.zza((zzamg<T>) t6, i14, i9, i10, i18) && !zza((Object) t6, zzc, zze(i14))) {
                return false;
            }
            i12++;
            t5 = t6;
            i11 = i9;
            i13 = i10;
        }
        return !this.zzh || this.zzq.zza(t5).zzg();
    }

    private final boolean zzc(T t5, T t6, int i9) {
        return zzc((zzamg<T>) t5, i9) == zzc((zzamg<T>) t6, i9);
    }

    private final boolean zzc(T t5, int i9) {
        int zzb2 = zzb(i9);
        long j9 = zzb2 & 1048575;
        if (j9 != 1048575) {
            return (zzanp.zzc(t5, j9) & (1 << (zzb2 >>> 20))) != 0;
        }
        int zzc = zzc(i9);
        long j10 = zzc & 1048575;
        switch ((zzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzanp.zza(t5, j10)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzanp.zzb(t5, j10)) != 0;
            case 2:
                return zzanp.zzd(t5, j10) != 0;
            case 3:
                return zzanp.zzd(t5, j10) != 0;
            case 4:
                return zzanp.zzc(t5, j10) != 0;
            case 5:
                return zzanp.zzd(t5, j10) != 0;
            case 6:
                return zzanp.zzc(t5, j10) != 0;
            case 7:
                return zzanp.zzh(t5, j10);
            case 8:
                Object zze = zzanp.zze(t5, j10);
                if (zze instanceof String) {
                    return !((String) zze).isEmpty();
                }
                if (zze instanceof zzajp) {
                    return !zzajp.zza.equals(zze);
                }
                throw new IllegalArgumentException();
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return zzanp.zze(t5, j10) != null;
            case 10:
                return !zzajp.zza.equals(zzanp.zze(t5, j10));
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return zzanp.zzc(t5, j10) != 0;
            case 12:
                return zzanp.zzc(t5, j10) != 0;
            case 13:
                return zzanp.zzc(t5, j10) != 0;
            case 14:
                return zzanp.zzd(t5, j10) != 0;
            case 15:
                return zzanp.zzc(t5, j10) != 0;
            case 16:
                return zzanp.zzd(t5, j10) != 0;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return zzanp.zze(t5, j10) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    public final int zza(T t5) {
        int i9;
        int zza2;
        int zza3;
        int zzb2;
        int zza4;
        int zzd;
        int zzi;
        int zzj;
        zzamg<T> zzamgVar = this;
        T t6 = t5;
        Unsafe unsafe = zzb;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i11 < zzamgVar.zzc.length) {
            int zzc = zzamgVar.zzc(i11);
            int i15 = (267386880 & zzc) >>> 20;
            int[] iArr = zzamgVar.zzc;
            int i16 = iArr[i11];
            int i17 = iArr[i11 + 2];
            int i18 = i17 & i10;
            if (i15 <= 17) {
                if (i18 != i14) {
                    i12 = i18 == i10 ? 0 : unsafe.getInt(t6, i18);
                    i14 = i18;
                }
                i9 = 1 << (i17 >>> 20);
            } else {
                i9 = 0;
            }
            long j9 = zzc & i10;
            if (i15 >= zzaks.zza.zza()) {
                zzaks.zzb.zza();
            }
            int i19 = i13;
            switch (i15) {
                case 0:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zza2 = zzakg.zza(i16, 0.0d);
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 1:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zza3 = zzakg.zza(i16, 0.0f);
                        i13 = zza3 + i19;
                        zzamgVar = this;
                        t6 = t5;
                        break;
                    }
                    zzamgVar = this;
                    t6 = t5;
                    i13 = i19;
                    break;
                case 2:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zzb2 = zzakg.zzb(i16, unsafe.getLong(t6, j9));
                        i13 = zzb2 + i19;
                        zzamgVar = this;
                        break;
                    }
                    zzamgVar = this;
                    i13 = i19;
                    break;
                case 3:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zzb2 = zzakg.zze(i16, unsafe.getLong(t6, j9));
                        i13 = zzb2 + i19;
                        zzamgVar = this;
                        break;
                    }
                    zzamgVar = this;
                    i13 = i19;
                    break;
                case 4:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zzb2 = zzakg.zzd(i16, unsafe.getInt(t6, j9));
                        i13 = zzb2 + i19;
                        zzamgVar = this;
                        break;
                    }
                    zzamgVar = this;
                    i13 = i19;
                    break;
                case 5:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zza3 = zzakg.zza(i16, 0L);
                        i13 = zza3 + i19;
                        zzamgVar = this;
                        t6 = t5;
                        break;
                    }
                    zzamgVar = this;
                    t6 = t5;
                    i13 = i19;
                    break;
                case 6:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zza3 = zzakg.zzc(i16, 0);
                        i13 = zza3 + i19;
                        zzamgVar = this;
                        t6 = t5;
                        break;
                    }
                    zzamgVar = this;
                    t6 = t5;
                    i13 = i19;
                    break;
                case 7:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zza3 = zzakg.zza(i16, true);
                        i13 = zza3 + i19;
                        zzamgVar = this;
                        t6 = t5;
                        break;
                    }
                    zzamgVar = this;
                    t6 = t5;
                    i13 = i19;
                    break;
                case 8:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        Object object = unsafe.getObject(t6, j9);
                        if (object instanceof zzajp) {
                            zzb2 = zzakg.zza(i16, (zzajp) object);
                        } else {
                            zzb2 = zzakg.zza(i16, (String) object);
                        }
                        i13 = zzb2 + i19;
                        zzamgVar = this;
                        break;
                    }
                    zzamgVar = this;
                    i13 = i19;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zza4 = zzamx.zza(i16, unsafe.getObject(t6, j9), (zzamv<?>) zzamgVar.zze(i11));
                        i13 = i19 + zza4;
                        break;
                    }
                    i13 = i19;
                    break;
                case 10:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zzb2 = zzakg.zza(i16, (zzajp) unsafe.getObject(t6, j9));
                        i13 = zzb2 + i19;
                        zzamgVar = this;
                        break;
                    }
                    zzamgVar = this;
                    i13 = i19;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zzb2 = zzakg.zzg(i16, unsafe.getInt(t6, j9));
                        i13 = zzb2 + i19;
                        zzamgVar = this;
                        break;
                    }
                    zzamgVar = this;
                    i13 = i19;
                    break;
                case 12:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zzb2 = zzakg.zzb(i16, unsafe.getInt(t6, j9));
                        i13 = zzb2 + i19;
                        zzamgVar = this;
                        break;
                    }
                    zzamgVar = this;
                    i13 = i19;
                    break;
                case 13:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zza3 = zzakg.zze(i16, 0);
                        i13 = zza3 + i19;
                        zzamgVar = this;
                        t6 = t5;
                        break;
                    }
                    zzamgVar = this;
                    t6 = t5;
                    i13 = i19;
                    break;
                case 14:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zza3 = zzakg.zzc(i16, 0L);
                        i13 = zza3 + i19;
                        zzamgVar = this;
                        t6 = t5;
                        break;
                    }
                    zzamgVar = this;
                    t6 = t5;
                    i13 = i19;
                    break;
                case 15:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zzb2 = zzakg.zzf(i16, unsafe.getInt(t6, j9));
                        i13 = zzb2 + i19;
                        zzamgVar = this;
                        break;
                    }
                    zzamgVar = this;
                    i13 = i19;
                    break;
                case 16:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zzb2 = zzakg.zzd(i16, unsafe.getLong(t6, j9));
                        i13 = zzb2 + i19;
                        zzamgVar = this;
                        break;
                    }
                    zzamgVar = this;
                    i13 = i19;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    if (zzamgVar.zza((zzamg<T>) t6, i11, i14, i12, i9)) {
                        zza2 = zzakg.zza(i16, (zzamc) unsafe.getObject(t6, j9), zzamgVar.zze(i11));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 18:
                    zza4 = zzamx.zzd(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 19:
                    zza4 = zzamx.zzc(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    zza4 = zzamx.zzf(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 21:
                    zza4 = zzamx.zzj(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 22:
                    zza4 = zzamx.zze(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 23:
                    zza4 = zzamx.zzd(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 24:
                    zza4 = zzamx.zzc(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 25:
                    zza4 = zzamx.zza(i16, (List<?>) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 26:
                    zza4 = zzamx.zzb(i16, (List) unsafe.getObject(t6, j9));
                    i13 = i19 + zza4;
                    break;
                case 27:
                    zza4 = zzamx.zzb(i16, (List<?>) unsafe.getObject(t6, j9), (zzamv<?>) zzamgVar.zze(i11));
                    i13 = i19 + zza4;
                    break;
                case 28:
                    zza4 = zzamx.zza(i16, (List<zzajp>) unsafe.getObject(t6, j9));
                    i13 = i19 + zza4;
                    break;
                case 29:
                    zza4 = zzamx.zzi(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 30:
                    zza4 = zzamx.zzb(i16, (List<Integer>) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 31:
                    zza4 = zzamx.zzc(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 32:
                    zza4 = zzamx.zzd(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 33:
                    zza4 = zzamx.zzg(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 34:
                    zza4 = zzamx.zzh(i16, (List) unsafe.getObject(t6, j9), false);
                    i13 = i19 + zza4;
                    break;
                case 35:
                    zzd = zzamx.zzd((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 36:
                    zzd = zzamx.zzc((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 37:
                    zzd = zzamx.zzf((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 38:
                    zzd = zzamx.zzj((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 39:
                    zzd = zzamx.zze((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 40:
                    zzd = zzamx.zzd((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 41:
                    zzd = zzamx.zzc((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 42:
                    zzd = zzamx.zza((List<?>) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 43:
                    zzd = zzamx.zzi((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 44:
                    zzd = zzamx.zzb((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 45:
                    zzd = zzamx.zzc((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 46:
                    zzd = zzamx.zzd((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 47:
                    zzd = zzamx.zzg((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 48:
                    zzd = zzamx.zzh((List) unsafe.getObject(t6, j9));
                    if (zzd > 0) {
                        zzi = zzakg.zzi(i16);
                        zzj = zzakg.zzj(zzd);
                        i13 = zzj + zzi + zzd + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 49:
                    zza4 = zzamx.zza(i16, (List<zzamc>) unsafe.getObject(t6, j9), (zzamv<?>) zzamgVar.zze(i11));
                    i13 = i19 + zza4;
                    break;
                case 50:
                    zza4 = zzamgVar.zzr.zza(i16, unsafe.getObject(t6, j9), zzamgVar.zzf(i11));
                    i13 = i19 + zza4;
                    break;
                case 51:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zza(i16, 0.0d);
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 52:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zza(i16, 0.0f);
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 53:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zzb(i16, zzd(t6, j9));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 54:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zze(i16, zzd(t6, j9));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 55:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zzd(i16, zzc(t6, j9));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 56:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zza(i16, 0L);
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 57:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zzc(i16, 0);
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 58:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zza(i16, true);
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 59:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        Object object2 = unsafe.getObject(t6, j9);
                        if (object2 instanceof zzajp) {
                            zza2 = zzakg.zza(i16, (zzajp) object2);
                        } else {
                            zza2 = zzakg.zza(i16, (String) object2);
                        }
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza4 = zzamx.zza(i16, unsafe.getObject(t6, j9), (zzamv<?>) zzamgVar.zze(i11));
                        i13 = i19 + zza4;
                        break;
                    }
                    i13 = i19;
                    break;
                case 61:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zza(i16, (zzajp) unsafe.getObject(t6, j9));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 62:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zzg(i16, zzc(t6, j9));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 63:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zzb(i16, zzc(t6, j9));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 64:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zze(i16, 0);
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 65:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zzc(i16, 0L);
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 66:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zzf(i16, zzc(t6, j9));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 67:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zzd(i16, zzd(t6, j9));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                case 68:
                    if (zzamgVar.zzc((zzamg<T>) t6, i16, i11)) {
                        zza2 = zzakg.zza(i16, (zzamc) unsafe.getObject(t6, j9), zzamgVar.zze(i11));
                        i13 = zza2 + i19;
                        break;
                    }
                    i13 = i19;
                    break;
                default:
                    i13 = i19;
                    break;
            }
            i11 += 3;
            i10 = 1048575;
        }
        zzano<?, ?> zzanoVar = zzamgVar.zzp;
        int zza5 = i13 + zzanoVar.zza((zzano<?, ?>) zzanoVar.zzd(t6));
        if (!zzamgVar.zzh) {
            return zza5;
        }
        zzakr<?> zza6 = zzamgVar.zzq.zza(t6);
        int zza7 = zza6.zza.zza();
        int i20 = 0;
        for (int i21 = 0; i21 < zza7; i21++) {
            Map.Entry<?, Object> zza8 = zza6.zza.zza(i21);
            i20 += zzakr.zza((zzakt<?>) zza8.getKey(), zza8.getValue());
        }
        for (Map.Entry<?, Object> entry : zza6.zza.zzb()) {
            i20 += zzakr.zza((zzakt<?>) entry.getKey(), entry.getValue());
        }
        return zza5 + i20;
    }

    private static <T> boolean zze(T t5, long j9) {
        return ((Boolean) zzanp.zze(t5, j9)).booleanValue();
    }

    private final boolean zzc(T t5, int i9, int i10) {
        return zzanp.zzc(t5, (long) (zzb(i10) & 1048575)) == i9;
    }

    private final int zzb(int i9) {
        return this.zzc[i9 + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t5, T t6, int i9) {
        int i10 = this.zzc[i9];
        if (zzc((zzamg<T>) t6, i10, i9)) {
            long zzc = zzc(i9) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t6, zzc);
            if (object != null) {
                zzamv zze = zze(i9);
                if (!zzc((zzamg<T>) t5, i10, i9)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t5, zzc, object);
                    } else {
                        Object zza2 = zze.zza();
                        zze.zza(zza2, object);
                        unsafe.putObject(t5, zzc, zza2);
                    }
                    zzb((zzamg<T>) t5, i10, i9);
                    return;
                }
                Object object2 = unsafe.getObject(t5, zzc);
                if (!zzg(object2)) {
                    Object zza3 = zze.zza();
                    zze.zza(zza3, object2);
                    unsafe.putObject(t5, zzc, zza3);
                    object2 = zza3;
                }
                zze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i9] + " is present but null: " + String.valueOf(t6));
        }
    }

    private final void zzb(T t5, int i9) {
        int zzb2 = zzb(i9);
        long j9 = 1048575 & zzb2;
        if (j9 == 1048575) {
            return;
        }
        zzanp.zza((Object) t5, j9, (1 << (zzb2 >>> 20)) | zzanp.zzc(t5, j9));
    }

    private final void zzb(T t5, int i9, int i10) {
        zzanp.zza((Object) t5, zzb(i10) & 1048575, i9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a2, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b3, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d6, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ec, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0102, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0118, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012a, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzh(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzh(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x013c, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0150, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0162, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0176, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018a, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzb(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.p002firebaseauthapi.zzanp.zzb(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c0, code lost:
    
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.p002firebaseauthapi.zzanp.zza(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.p002firebaseauthapi.zzanp.zza(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (com.google.android.gms.internal.p002firebaseauthapi.zzamx.zza(com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzanp.zze(r11, r6)) != false) goto L105;
     */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzb(T t5, T t6) {
        int length = this.zzc.length;
        int i9 = 0;
        while (true) {
            boolean z8 = true;
            if (i9 < length) {
                int zzc = zzc(i9);
                long j9 = zzc & 1048575;
                switch ((zzc & 267386880) >>> 20) {
                    case 0:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 1:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 2:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 3:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 4:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 5:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 6:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 7:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 8:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 10:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 12:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 13:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 14:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 15:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case 16:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
                        break;
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        if (zzc(t5, t6, i9)) {
                            break;
                        }
                        z8 = false;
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
                        z8 = zzamx.zza(zzanp.zze(t5, j9), zzanp.zze(t6, j9));
                        break;
                    case 50:
                        z8 = zzamx.zza(zzanp.zze(t5, j9), zzanp.zze(t6, j9));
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
                        long zzb2 = zzb(i9) & 1048575;
                        if (zzanp.zzc(t5, zzb2) == zzanp.zzc(t6, zzb2)) {
                            break;
                        }
                        z8 = false;
                        break;
                }
                if (!z8) {
                    return false;
                }
                i9 += 3;
            } else {
                if (!this.zzp.zzd(t5).equals(this.zzp.zzd(t6))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzq.zza(t5).equals(this.zzq.zza(t6));
                }
                return true;
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zza(T r30, byte[] r31, int r32, int r33, int r34, com.google.android.gms.internal.p002firebaseauthapi.zzajk r35) {
        /*
            Method dump skipped, instructions count: 3628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzamg.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.firebase-auth-api.zzajk):int");
    }

    private final int zza(int i9) {
        if (i9 < this.zze || i9 > this.zzf) {
            return -1;
        }
        return zza(i9, 0);
    }

    private final int zza(int i9, int i10) {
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

    /* JADX WARN: Removed duplicated region for block: B:65:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0271  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> zzamg<T> zza(Class<T> cls, zzama zzamaVar, zzamk zzamkVar, zzalm zzalmVar, zzano<?, ?> zzanoVar, zzakm<?> zzakmVar, zzalz zzalzVar) {
        int i9;
        int charAt;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr;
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
        zzamt zzamtVar;
        int i25;
        int[] iArr2;
        int i26;
        String str;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        Field zza2;
        int i32;
        char charAt10;
        int i33;
        int i34;
        Object obj;
        Field zza3;
        Object obj2;
        Field zza4;
        int i35;
        char charAt11;
        int i36;
        char charAt12;
        int i37;
        char charAt13;
        int i38;
        char charAt14;
        if (zzamaVar instanceof zzamt) {
            zzamt zzamtVar2 = (zzamt) zzamaVar;
            String zzd = zzamtVar2.zzd();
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
                i11 = 0;
                i13 = 0;
                charAt = 0;
                i10 = 0;
                i12 = 0;
                i15 = 0;
                iArr = zza;
                i14 = 0;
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
                int[] iArr3 = new int[charAt22 + charAt20 + charAt21];
                int i67 = (charAt16 << 1) + charAt17;
                int i68 = charAt20;
                i10 = charAt18;
                i11 = i68;
                i12 = charAt19;
                i13 = i67;
                iArr = iArr3;
                i14 = charAt16;
                i15 = charAt22;
                i40 = i64;
            }
            Unsafe unsafe = zzb;
            Object[] zze = zzamtVar2.zze();
            Class<?> cls2 = zzamtVar2.zza().getClass();
            int[] iArr4 = new int[charAt * 3];
            Object[] objArr = new Object[charAt << 1];
            int i69 = i15 + i11;
            int i70 = i15;
            int i71 = i69;
            int i72 = 0;
            int i73 = 0;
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
                        zzamtVar = zzamtVar2;
                        if (charAt12 < 55296) {
                            break;
                        }
                        i79 |= (charAt12 & 8191) << i81;
                        i81 += 13;
                        i80 = i36;
                        zzamtVar2 = zzamtVar;
                    }
                    charAt24 = i79 | (charAt12 << i81);
                    i25 = i36;
                } else {
                    zzamtVar = zzamtVar2;
                    i25 = i78;
                }
                int i82 = charAt24 & 255;
                int i83 = length;
                if ((charAt24 & 1024) != 0) {
                    iArr[i73] = i72;
                    i73++;
                }
                int i84 = charAt23;
                if (i82 >= 51) {
                    i29 = i25 + 1;
                    int charAt25 = zzd.charAt(i25);
                    char c9 = 55296;
                    if (charAt25 >= 55296) {
                        int i85 = charAt25 & 8191;
                        int i86 = 13;
                        while (true) {
                            i35 = i29 + 1;
                            charAt11 = zzd.charAt(i29);
                            if (charAt11 < c9) {
                                break;
                            }
                            i85 |= (charAt11 & 8191) << i86;
                            i86 += 13;
                            i29 = i35;
                            c9 = 55296;
                        }
                        charAt25 = i85 | (charAt11 << i86);
                        i29 = i35;
                    }
                    int i87 = i82 - 51;
                    int i88 = charAt25;
                    if (i87 != 9 && i87 != 17) {
                        if (i87 == 12 && (zzamtVar.zzb().equals(zzamo.PROTO2) || (charAt24 & 2048) != 0)) {
                            i34 = i13 + 1;
                            objArr[((i72 / 3) << 1) + 1] = zze[i13];
                        }
                        int i89 = i88 << 1;
                        obj = zze[i89];
                        if (!(obj instanceof Field)) {
                            zza3 = (Field) obj;
                        } else {
                            zza3 = zza(cls2, (String) obj);
                            zze[i89] = zza3;
                        }
                        iArr2 = iArr4;
                        i26 = i14;
                        i30 = (int) unsafe.objectFieldOffset(zza3);
                        int i90 = i89 + 1;
                        obj2 = zze[i90];
                        if (!(obj2 instanceof Field)) {
                            zza4 = (Field) obj2;
                        } else {
                            zza4 = zza(cls2, (String) obj2);
                            zze[i90] = zza4;
                        }
                        i31 = (int) unsafe.objectFieldOffset(zza4);
                        str = zzd;
                        i28 = 0;
                    } else {
                        i34 = i13 + 1;
                        objArr[((i72 / 3) << 1) + 1] = zze[i13];
                    }
                    i13 = i34;
                    int i892 = i88 << 1;
                    obj = zze[i892];
                    if (!(obj instanceof Field)) {
                    }
                    iArr2 = iArr4;
                    i26 = i14;
                    i30 = (int) unsafe.objectFieldOffset(zza3);
                    int i902 = i892 + 1;
                    obj2 = zze[i902];
                    if (!(obj2 instanceof Field)) {
                    }
                    i31 = (int) unsafe.objectFieldOffset(zza4);
                    str = zzd;
                    i28 = 0;
                } else {
                    iArr2 = iArr4;
                    i26 = i14;
                    int i91 = i13 + 1;
                    Field zza5 = zza(cls2, (String) zze[i13]);
                    if (i82 == 9 || i82 == 17) {
                        objArr[((i72 / 3) << 1) + 1] = zza5.getType();
                    } else {
                        if (i82 == 27 || i82 == 49) {
                            i33 = i13 + 2;
                            objArr[((i72 / 3) << 1) + 1] = zze[i91];
                        } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                            if (zzamtVar.zzb() == zzamo.PROTO2 || (charAt24 & 2048) != 0) {
                                i33 = i13 + 2;
                                objArr[((i72 / 3) << 1) + 1] = zze[i91];
                            }
                        } else if (i82 == 50) {
                            int i92 = i70 + 1;
                            iArr[i70] = i72;
                            int i93 = (i72 / 3) << 1;
                            int i94 = i13 + 2;
                            objArr[i93] = zze[i91];
                            if ((charAt24 & 2048) != 0) {
                                i91 = i13 + 3;
                                objArr[i93 + 1] = zze[i94];
                                i70 = i92;
                            } else {
                                i70 = i92;
                                i91 = i94;
                            }
                        }
                        i91 = i33;
                    }
                    int objectFieldOffset = (int) unsafe.objectFieldOffset(zza5);
                    if ((charAt24 & 4096) == 0 || i82 > 17) {
                        str = zzd;
                        i27 = 1048575;
                        i28 = 0;
                    } else {
                        int i95 = i25 + 1;
                        int charAt26 = zzd.charAt(i25);
                        if (charAt26 >= 55296) {
                            int i96 = charAt26 & 8191;
                            int i97 = 13;
                            while (true) {
                                i32 = i95 + 1;
                                charAt10 = zzd.charAt(i95);
                                if (charAt10 < 55296) {
                                    break;
                                }
                                i96 |= (charAt10 & 8191) << i97;
                                i97 += 13;
                                i95 = i32;
                            }
                            charAt26 = i96 | (charAt10 << i97);
                            i95 = i32;
                        }
                        int i98 = (charAt26 / 32) + (i26 << 1);
                        Object obj3 = zze[i98];
                        if (obj3 instanceof Field) {
                            zza2 = (Field) obj3;
                        } else {
                            zza2 = zza(cls2, (String) obj3);
                            zze[i98] = zza2;
                        }
                        str = zzd;
                        i28 = charAt26 % 32;
                        int i99 = i95;
                        i27 = (int) unsafe.objectFieldOffset(zza2);
                        i25 = i99;
                    }
                    if (i82 >= 18 && i82 <= 49) {
                        iArr[i71] = objectFieldOffset;
                        i71++;
                    }
                    i13 = i91;
                    i29 = i25;
                    i30 = objectFieldOffset;
                    i31 = i27;
                }
                int i100 = i72 + 1;
                iArr2[i72] = i84;
                int i101 = i72 + 2;
                iArr2[i100] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i82 << 20) | i30;
                i72 += 3;
                iArr2[i101] = (i28 << 20) | i31;
                i40 = i29;
                zzd = str;
                length = i83;
                zzamtVar2 = zzamtVar;
                i14 = i26;
                iArr4 = iArr2;
                c3 = 55296;
            }
            return new zzamg<>(iArr4, objArr, i10, i12, zzamtVar2.zza(), false, iArr, i15, i69, zzamkVar, zzalmVar, zzanoVar, zzakmVar, zzalzVar);
        }
        throw new NoSuchMethodError();
    }

    private final <UT, UB> UB zza(Object obj, int i9, UB ub, zzano<UT, UB> zzanoVar, Object obj2) {
        zzald zzd;
        int i10 = this.zzc[i9];
        Object zze = zzanp.zze(obj, zzc(i9) & 1048575);
        return (zze == null || (zzd = zzd(i9)) == null) ? ub : (UB) zza(i9, i10, this.zzr.zze(zze), zzd, (zzald) ub, (zzano<UT, zzald>) zzanoVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i9, int i10, Map<K, V> map, zzald zzaldVar, UB ub, zzano<UT, UB> zzanoVar, Object obj) {
        zzalx<?, ?> zza2 = this.zzr.zza(zzf(i9));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzaldVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzanoVar.zzc(obj);
                }
                zzaju zzc = zzajp.zzc(zzalu.zza(zza2, next.getKey(), next.getValue()));
                try {
                    zzalu.zza(zzc.zzb(), zza2, next.getKey(), next.getValue());
                    zzanoVar.zza((zzano<UT, UB>) ub, i10, zzc.zza());
                    it.remove();
                } catch (IOException e9) {
                    throw new RuntimeException(e9);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t5, int i9) {
        zzamv zze = zze(i9);
        long zzc = zzc(i9) & 1048575;
        if (!zzc((zzamg<T>) t5, i9)) {
            return zze.zza();
        }
        Object object = zzb.getObject(t5, zzc);
        if (zzg(object)) {
            return object;
        }
        Object zza2 = zze.zza();
        if (object != null) {
            zze.zza(zza2, object);
        }
        return zza2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t5, int i9, int i10) {
        zzamv zze = zze(i10);
        if (!zzc((zzamg<T>) t5, i9, i10)) {
            return zze.zza();
        }
        Object object = zzb.getObject(t5, zzc(i10) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object zza2 = zze.zza();
        if (object != null) {
            zze.zza(zza2, object);
        }
        return zza2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e9) {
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
            throw new RuntimeException(f9.toString(), e9);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    public final void zza(T t5, T t6) {
        zzf(t5);
        t6.getClass();
        for (int i9 = 0; i9 < this.zzc.length; i9 += 3) {
            int zzc = zzc(i9);
            long j9 = 1048575 & zzc;
            int i10 = this.zzc[i9];
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza(t5, j9, zzanp.zza(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzb(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzd(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzd(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzc(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzd(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzc(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zzc(t5, j9, zzanp.zzh(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza(t5, j9, zzanp.zze(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    zza(t5, t6, i9);
                    break;
                case 10:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza(t5, j9, zzanp.zze(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzc(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzc(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzc(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzd(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzc(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzc((zzamg<T>) t6, i9)) {
                        zzanp.zza((Object) t5, j9, zzanp.zzd(t6, j9));
                        zzb((zzamg<T>) t5, i9);
                        break;
                    } else {
                        break;
                    }
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    zza(t5, t6, i9);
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
                    this.zzo.zza(t5, t6, j9);
                    break;
                case 50:
                    zzamx.zza(this.zzr, t5, t6, j9);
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
                    if (zzc((zzamg<T>) t6, i10, i9)) {
                        zzanp.zza(t5, j9, zzanp.zze(t6, j9));
                        zzb((zzamg<T>) t5, i10, i9);
                        break;
                    } else {
                        break;
                    }
                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                    zzb(t5, t6, i9);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc((zzamg<T>) t6, i10, i9)) {
                        zzanp.zza(t5, j9, zzanp.zze(t6, j9));
                        zzb((zzamg<T>) t5, i10, i9);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t5, t6, i9);
                    break;
            }
        }
        zzamx.zza(this.zzp, t5, t6);
        if (this.zzh) {
            zzamx.zza(this.zzq, t5, t6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0775 A[Catch: all -> 0x0062, TryCatch #3 {all -> 0x0062, blocks: (B:37:0x0058, B:115:0x0770, B:117:0x0775, B:118:0x077a, B:134:0x013a, B:137:0x014c, B:138:0x0164, B:139:0x017c, B:140:0x0194, B:141:0x01ac, B:143:0x01bc, B:146:0x01c3, B:147:0x01c9, B:148:0x01d7, B:149:0x01ef, B:150:0x0203, B:151:0x021b, B:152:0x0229, B:153:0x0241, B:154:0x0259, B:155:0x0271, B:156:0x0289, B:157:0x02a1, B:158:0x02b9, B:159:0x02d1, B:160:0x02e9, B:162:0x02ff, B:163:0x0320, B:164:0x0309, B:166:0x0311, B:167:0x0331, B:168:0x0349, B:169:0x035d, B:170:0x0371, B:171:0x0385, B:172:0x0399, B:183:0x03cc, B:184:0x03da, B:185:0x03ee, B:186:0x0402, B:187:0x0416, B:188:0x042a, B:189:0x043e, B:190:0x0452, B:191:0x0466, B:192:0x047a, B:193:0x048e, B:194:0x04a2, B:195:0x04b6, B:196:0x04ca, B:201:0x04f1, B:202:0x04ff, B:203:0x0513, B:204:0x052b, B:206:0x0537, B:207:0x0545, B:208:0x0553, B:209:0x0567, B:210:0x057b, B:211:0x058f, B:212:0x05a3, B:213:0x05b7, B:214:0x05cb, B:215:0x05df, B:216:0x05f3, B:217:0x060b, B:218:0x0620, B:219:0x0634, B:220:0x0648, B:221:0x065c, B:223:0x066b, B:226:0x0672, B:227:0x0678, B:228:0x0682, B:229:0x0696, B:230:0x06aa, B:231:0x06c2, B:232:0x06d0, B:233:0x06e4, B:234:0x06f8, B:235:0x070c, B:236:0x0720, B:237:0x0734, B:238:0x0748, B:239:0x075c), top: B:36:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0781 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x07ae A[LOOP:1: B:27:0x07aa->B:29:0x07ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x07c1  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t5, zzams zzamsVar, zzakk zzakkVar) {
        T t6;
        int i9;
        Object obj;
        int zzc;
        int zza2;
        zzakm<?> zzakmVar;
        zzakk zzakkVar2;
        zzano zzanoVar;
        T t8;
        zzamg<T> zzamgVar;
        Object zza3;
        T t9;
        zzano zzanoVar2;
        zzano zzanoVar3;
        zzamg<T> zzamgVar2;
        zzamg<T> zzamgVar3 = this;
        zzakk zzakkVar3 = zzakkVar;
        zzakkVar3.getClass();
        zzf(t5);
        zzano zzanoVar4 = zzamgVar3.zzp;
        zzakm<?> zzakmVar2 = zzamgVar3.zzq;
        Object obj2 = null;
        zzakr<?> zzakrVar = null;
        while (true) {
            try {
                zzc = zzamsVar.zzc();
                zza2 = zzamgVar3.zza(zzc);
            } catch (Throwable th) {
                th = th;
                t6 = t5;
            }
            if (zza2 >= 0) {
                zzakmVar = zzakmVar2;
                zzakkVar2 = zzakkVar3;
                zzanoVar = zzanoVar4;
                t8 = t5;
                try {
                    int zzc2 = zzamgVar3.zzc(zza2);
                    switch ((267386880 & zzc2) >>> 20) {
                        case 0:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, zzamsVar.zza());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 1:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzb());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 2:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzl());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 3:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzo());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 4:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzg());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 5:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzk());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 6:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzf());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 7:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zzc(t8, zzc2 & 1048575, zzamsVar.zzs());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 8:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamgVar.zza((Object) t8, zzc2, zzamsVar);
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamc zzamcVar = (zzamc) zzamgVar.zza((zzamg<T>) t8, zza2);
                            zzamsVar.zzb((zzams) zzamcVar, (zzamv<zzams>) zzamgVar.zze(zza2), zzakkVar2);
                            zzamgVar.zza((zzamg<T>) t8, zza2, zzamcVar);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 10:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, zzamsVar.zzp());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzj());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 12:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            int zze = zzamsVar.zze();
                            zzald zzd = zzamgVar.zzd(zza2);
                            if (zzd != null && !zzd.zza(zze)) {
                                obj2 = zzamx.zza(t8, zzc, zze, obj2, zzanoVar4);
                                zzamgVar3 = zzamgVar;
                                break;
                            }
                            zzanp.zza((Object) t8, zzc2 & 1048575, zze);
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 13:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzh());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 14:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzm());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 15:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzi());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 16:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza((Object) t8, zzc2 & 1048575, zzamsVar.zzn());
                            zzamgVar.zzb((zzamg<T>) t8, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamc zzamcVar2 = (zzamc) zzamgVar.zza((zzamg<T>) t8, zza2);
                            zzamsVar.zza((zzams) zzamcVar2, (zzamv<zzams>) zzamgVar.zze(zza2), zzakkVar2);
                            zzamgVar.zza((zzamg<T>) t8, zza2, zzamcVar2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 18:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzc(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 19:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzg(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzi(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 21:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzq(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 22:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzh(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 23:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzf(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 24:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zze(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 25:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zza(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 26:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            if (zzg(zzc2)) {
                                zzamsVar.zzo(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            } else {
                                zzamsVar.zzn(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            }
                            zzamgVar3 = zzamgVar;
                            break;
                        case 27:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzb((List) zzamgVar.zzo.zza(t8, zzc2 & 1048575), (zzamv) zzamgVar.zze(zza2), zzakkVar2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 28:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzb(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 29:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzp(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 30:
                            zzamgVar = zzamgVar3;
                            List<Integer> zza4 = zzamgVar.zzo.zza(t8, zzc2 & 1048575);
                            zzamsVar.zzd(zza4);
                            zza3 = zzamx.zza(t8, zzc, zza4, zzamgVar.zzd(zza2), obj2, zzanoVar);
                            zzanoVar4 = zzanoVar;
                            obj2 = zza3;
                            zzamgVar3 = zzamgVar;
                            break;
                        case 31:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzj(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 32:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzk(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 33:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzl(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 34:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzm(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 35:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzc(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 36:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzg(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 37:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzi(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 38:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzq(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 39:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzh(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 40:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzf(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 41:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zze(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 42:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zza(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 43:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzp(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 44:
                            zzamgVar = zzamgVar3;
                            t9 = t8;
                            List<Integer> zza5 = zzamgVar.zzo.zza(t9, zzc2 & 1048575);
                            zzamsVar.zzd(zza5);
                            zzald zzd2 = zzamgVar.zzd(zza2);
                            Object obj3 = obj2;
                            try {
                                zza3 = zzamx.zza(t9, zzc, zza5, zzd2, obj3, zzanoVar);
                                zzanoVar4 = zzanoVar;
                                obj2 = zza3;
                            } catch (zzale unused) {
                                zzanoVar3 = zzanoVar;
                                obj2 = obj3;
                                zzanoVar4 = zzanoVar3;
                                zzanoVar4.zza(zzamsVar);
                                if (obj2 == null) {
                                }
                                if (!zzanoVar4.zza((zzano) obj2, zzamsVar, 0)) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                zzanoVar2 = zzanoVar;
                                obj2 = obj3;
                                zzanoVar4 = zzanoVar2;
                                t6 = t9;
                                zzamgVar3 = zzamgVar;
                                i9 = zzamgVar3.zzl;
                                obj = obj2;
                                while (i9 < zzamgVar3.zzm) {
                                }
                                T t10 = t6;
                                if (obj != null) {
                                }
                                throw th;
                            }
                            zzamgVar3 = zzamgVar;
                            break;
                        case 45:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzj(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 46:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzk(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 47:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzl(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 48:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zzm(zzamgVar.zzo.zza(t8, zzc2 & 1048575));
                            zzamgVar3 = zzamgVar;
                            break;
                        case 49:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamsVar.zza((List) zzamgVar.zzo.zza(t8, zzc2 & 1048575), (zzamv) zzamgVar.zze(zza2), zzakkVar2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 50:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            Object zzf = zzamgVar.zzf(zza2);
                            long zzc3 = zzamgVar.zzc(zza2) & 1048575;
                            Object zze2 = zzanp.zze(t8, zzc3);
                            if (zze2 == null) {
                                zze2 = zzamgVar.zzr.zzb(zzf);
                                zzanp.zza(t8, zzc3, zze2);
                            } else if (zzamgVar.zzr.zzf(zze2)) {
                                Object zzb2 = zzamgVar.zzr.zzb(zzf);
                                zzamgVar.zzr.zza(zzb2, zze2);
                                zzanp.zza(t8, zzc3, zzb2);
                                zze2 = zzb2;
                            }
                            zzamsVar.zza(zzamgVar.zzr.zze(zze2), zzamgVar.zzr.zza(zzf), zzakkVar2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 51:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Double.valueOf(zzamsVar.zza()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 52:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Float.valueOf(zzamsVar.zzb()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 53:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Long.valueOf(zzamsVar.zzl()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 54:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Long.valueOf(zzamsVar.zzo()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 55:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Integer.valueOf(zzamsVar.zzg()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 56:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Long.valueOf(zzamsVar.zzk()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 57:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Integer.valueOf(zzamsVar.zzf()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 58:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Boolean.valueOf(zzamsVar.zzs()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 59:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamgVar.zza((Object) t8, zzc2, zzamsVar);
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzamc zzamcVar3 = (zzamc) zzamgVar.zza((zzamg<T>) t8, zzc, zza2);
                            zzamsVar.zzb((zzams) zzamcVar3, (zzamv<zzams>) zzamgVar.zze(zza2), zzakkVar2);
                            zzamgVar.zza((zzamg<T>) t8, zzc, zza2, zzamcVar3);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 61:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, zzamsVar.zzp());
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 62:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Integer.valueOf(zzamsVar.zzj()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 63:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            int zze3 = zzamsVar.zze();
                            zzald zzd3 = zzamgVar.zzd(zza2);
                            if (zzd3 != null && !zzd3.zza(zze3)) {
                                obj2 = zzamx.zza(t8, zzc, zze3, obj2, zzanoVar4);
                                zzamgVar3 = zzamgVar;
                                break;
                            }
                            zzanp.zza(t8, zzc2 & 1048575, Integer.valueOf(zze3));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 64:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Integer.valueOf(zzamsVar.zzh()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 65:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Long.valueOf(zzamsVar.zzm()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 66:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Integer.valueOf(zzamsVar.zzi()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 67:
                            zzamgVar = zzamgVar3;
                            zzanoVar4 = zzanoVar;
                            zzanp.zza(t8, zzc2 & 1048575, Long.valueOf(zzamsVar.zzn()));
                            zzamgVar.zzb((zzamg<T>) t8, zzc, zza2);
                            zzamgVar3 = zzamgVar;
                            break;
                        case 68:
                            zzamgVar = zzamgVar3;
                            t9 = t8;
                            zzanoVar4 = zzanoVar;
                            try {
                                zzamc zzamcVar4 = (zzamc) zzamgVar.zza((zzamg<T>) t9, zzc, zza2);
                                zzamsVar.zza((zzams) zzamcVar4, (zzamv<zzams>) zzamgVar.zze(zza2), zzakkVar2);
                                zzamgVar.zza((zzamg<T>) t9, zzc, zza2, zzamcVar4);
                            } catch (zzale unused2) {
                                zzanoVar4.zza(zzamsVar);
                                if (obj2 == null) {
                                    obj2 = zzanoVar4.zzc(t9);
                                }
                                if (!zzanoVar4.zza((zzano) obj2, zzamsVar, 0)) {
                                    int i10 = zzamgVar.zzl;
                                    Object obj4 = obj2;
                                    while (i10 < zzamgVar.zzm) {
                                        T t11 = t9;
                                        obj4 = zzamgVar.zza((Object) t11, zzamgVar.zzk[i10], (int) obj4, (zzano<UT, int>) zzanoVar4, (Object) t5);
                                        i10++;
                                        t9 = t11;
                                    }
                                    T t12 = t9;
                                    if (obj4 != null) {
                                        zzanoVar4.zzb((Object) t12, (T) obj4);
                                        return;
                                    }
                                    return;
                                }
                                zzamgVar3 = zzamgVar;
                                zzakkVar3 = zzakkVar2;
                                zzakmVar2 = zzakmVar;
                            }
                            zzamgVar3 = zzamgVar;
                        default:
                            if (obj2 == null) {
                                try {
                                    obj2 = zzanoVar.zzc(t8);
                                } catch (zzale unused3) {
                                    zzanoVar3 = zzanoVar;
                                    zzamgVar = zzamgVar3;
                                    t9 = t8;
                                    zzanoVar4 = zzanoVar3;
                                    zzanoVar4.zza(zzamsVar);
                                    if (obj2 == null) {
                                    }
                                    if (!zzanoVar4.zza((zzano) obj2, zzamsVar, 0)) {
                                    }
                                }
                            }
                            try {
                                if (!zzanoVar.zza((zzano) obj2, zzamsVar, 0)) {
                                    int i11 = zzamgVar3.zzl;
                                    Object obj5 = obj2;
                                    while (i11 < zzamgVar3.zzm) {
                                        T t13 = t8;
                                        zzano zzanoVar5 = zzanoVar;
                                        obj5 = zzamgVar3.zza((Object) t13, zzamgVar3.zzk[i11], (int) obj5, (zzano<UT, int>) zzanoVar5, (Object) t5);
                                        i11++;
                                        t8 = t13;
                                        zzamgVar3 = zzamgVar3;
                                        zzanoVar = zzanoVar5;
                                    }
                                    zzano zzanoVar6 = zzanoVar;
                                    zzamgVar2 = zzamgVar3;
                                    T t14 = t8;
                                    if (obj5 != null) {
                                        zzanoVar6.zzb((Object) t14, (T) obj5);
                                        break;
                                    }
                                } else {
                                    zzamgVar = zzamgVar3;
                                    zzanoVar4 = zzanoVar;
                                    zzamgVar3 = zzamgVar;
                                    break;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                zzanoVar2 = zzanoVar;
                                zzamgVar = zzamgVar3;
                                t9 = t8;
                                zzanoVar4 = zzanoVar2;
                                t6 = t9;
                                zzamgVar3 = zzamgVar;
                                i9 = zzamgVar3.zzl;
                                obj = obj2;
                                while (i9 < zzamgVar3.zzm) {
                                }
                                T t102 = t6;
                                if (obj != null) {
                                }
                                throw th;
                            }
                            break;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    t6 = t8;
                    zzanoVar4 = zzanoVar;
                    i9 = zzamgVar3.zzl;
                    obj = obj2;
                    while (i9 < zzamgVar3.zzm) {
                    }
                    T t1022 = t6;
                    if (obj != null) {
                    }
                    throw th;
                }
            } else if (zzc == Integer.MAX_VALUE) {
                int i12 = zzamgVar3.zzl;
                Object obj6 = obj2;
                while (i12 < zzamgVar3.zzm) {
                    obj6 = zzamgVar3.zza((Object) t5, zzamgVar3.zzk[i12], (int) obj6, (zzano<UT, int>) zzanoVar4, (Object) t5);
                    i12++;
                    zzamgVar3 = zzamgVar3;
                }
                zzamgVar2 = zzamgVar3;
                if (obj6 != null) {
                    zzanoVar4.zzb((Object) t5, (T) obj6);
                }
            } else {
                zzamgVar = zzamgVar3;
                t9 = t5;
                try {
                    Object zza6 = !zzamgVar.zzh ? null : zzakmVar2.zza(zzakkVar3, zzamgVar.zzg, zzc);
                    if (zza6 != null) {
                        if (zzakrVar == null) {
                            try {
                                zzakrVar = zzakmVar2.zzb(t9);
                            } catch (Throwable th5) {
                                th = th5;
                                t6 = t9;
                                zzamgVar3 = zzamgVar;
                                i9 = zzamgVar3.zzl;
                                obj = obj2;
                                while (i9 < zzamgVar3.zzm) {
                                }
                                T t10222 = t6;
                                if (obj != null) {
                                }
                                throw th;
                            }
                        }
                        zzakr<?> zzakrVar2 = zzakrVar;
                        zzano zzanoVar7 = zzanoVar4;
                        try {
                            obj2 = zzakmVar2.zza(t9, zzamsVar, zza6, zzakkVar3, zzakrVar2, obj2, zzanoVar7);
                            zzakrVar = zzakrVar2;
                            zzanoVar4 = zzanoVar7;
                            zzakmVar = zzakmVar2;
                            zzakkVar2 = zzakkVar3;
                            zzamgVar3 = zzamgVar;
                        } catch (Throwable th6) {
                            th = th6;
                            t6 = t9;
                            zzanoVar4 = zzanoVar7;
                        }
                    } else {
                        zzakmVar = zzakmVar2;
                        t6 = t9;
                        zzakkVar2 = zzakkVar3;
                        try {
                            zzanoVar4.zza(zzamsVar);
                            if (obj2 == null) {
                                try {
                                    obj2 = zzanoVar4.zzc(t6);
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            }
                            if (!zzanoVar4.zza((zzano) obj2, zzamsVar, 0)) {
                                int i13 = zzamgVar.zzl;
                                Object obj7 = obj2;
                                while (i13 < zzamgVar.zzm) {
                                    zzamg<T> zzamgVar4 = zzamgVar;
                                    obj7 = zzamgVar4.zza((Object) t6, zzamgVar.zzk[i13], (int) obj7, (zzano<UT, int>) zzanoVar4, (Object) t5);
                                    i13++;
                                    zzanoVar4 = zzanoVar4;
                                    zzamgVar = zzamgVar4;
                                }
                                zzano zzanoVar8 = zzanoVar4;
                                if (obj7 != null) {
                                    zzanoVar8.zzb((Object) t6, (T) obj7);
                                    return;
                                }
                                return;
                            }
                            zzamgVar3 = zzamgVar;
                            zzanoVar4 = zzanoVar4;
                        } catch (Throwable th8) {
                            th = th8;
                            zzamgVar3 = zzamgVar;
                            zzanoVar = zzanoVar4;
                            zzanoVar4 = zzanoVar;
                            i9 = zzamgVar3.zzl;
                            obj = obj2;
                            while (i9 < zzamgVar3.zzm) {
                            }
                            T t102222 = t6;
                            if (obj != null) {
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    zzano zzanoVar9 = zzanoVar4;
                    t8 = t9;
                    zzamgVar3 = zzamgVar;
                    zzanoVar = zzanoVar9;
                    t6 = t8;
                    zzanoVar4 = zzanoVar;
                    i9 = zzamgVar3.zzl;
                    obj = obj2;
                    while (i9 < zzamgVar3.zzm) {
                    }
                    T t1022222 = t6;
                    if (obj != null) {
                    }
                    throw th;
                }
                zzamgVar3 = zzamgVar;
                i9 = zzamgVar3.zzl;
                obj = obj2;
                while (i9 < zzamgVar3.zzm) {
                    obj = zzamgVar3.zza((Object) t6, zzamgVar3.zzk[i9], (int) obj, (zzano<UT, int>) zzanoVar4, (Object) t5);
                    i9++;
                    zzamgVar3 = this;
                }
                T t10222222 = t6;
                if (obj != null) {
                    zzanoVar4.zzb((Object) t10222222, (T) obj);
                }
                throw th;
            }
            zzakkVar3 = zzakkVar2;
            zzakmVar2 = zzakmVar;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    public final void zza(T t5, byte[] bArr, int i9, int i10, zzajk zzajkVar) {
        zza((zzamg<T>) t5, bArr, i9, i10, 0, zzajkVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t5, T t6, int i9) {
        if (zzc((zzamg<T>) t6, i9)) {
            long zzc = zzc(i9) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t6, zzc);
            if (object != null) {
                zzamv zze = zze(i9);
                if (!zzc((zzamg<T>) t5, i9)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t5, zzc, object);
                    } else {
                        Object zza2 = zze.zza();
                        zze.zza(zza2, object);
                        unsafe.putObject(t5, zzc, zza2);
                    }
                    zzb((zzamg<T>) t5, i9);
                    return;
                }
                Object object2 = unsafe.getObject(t5, zzc);
                if (!zzg(object2)) {
                    Object zza3 = zze.zza();
                    zze.zza(zza3, object2);
                    unsafe.putObject(t5, zzc, zza3);
                    object2 = zza3;
                }
                zze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i9] + " is present but null: " + String.valueOf(t6));
        }
    }

    private final void zza(Object obj, int i9, zzams zzamsVar) {
        if (zzg(i9)) {
            zzanp.zza(obj, i9 & 1048575, zzamsVar.zzr());
        } else if (this.zzi) {
            zzanp.zza(obj, i9 & 1048575, zzamsVar.zzq());
        } else {
            zzanp.zza(obj, i9 & 1048575, zzamsVar.zzp());
        }
    }

    private final void zza(T t5, int i9, Object obj) {
        zzb.putObject(t5, zzc(i9) & 1048575, obj);
        zzb((zzamg<T>) t5, i9);
    }

    private final void zza(T t5, int i9, int i10, Object obj) {
        zzb.putObject(t5, zzc(i10) & 1048575, obj);
        zzb((zzamg<T>) t5, i9, i10);
    }

    private final <K, V> void zza(zzaof zzaofVar, int i9, Object obj, int i10) {
        if (obj != null) {
            zzaofVar.zza(i9, this.zzr.zza(zzf(i10)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i9, Object obj, zzaof zzaofVar) {
        if (obj instanceof String) {
            zzaofVar.zza(i9, (String) obj);
        } else {
            zzaofVar.zza(i9, (zzajp) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0a60  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t5, zzaof zzaofVar) {
        Map.Entry<?, ?> entry;
        Iterator<Map.Entry<?, Object>> it;
        int length;
        int i9;
        Map.Entry<?, ?> entry2;
        int i10;
        int i11;
        int i12;
        int i13;
        Iterator<Map.Entry<?, Object>> it2;
        Map.Entry<?, ?> entry3;
        int length2;
        zzamg<T> zzamgVar = this;
        int i14 = 267386880;
        int i15 = 1;
        int i16 = 1048575;
        if (zzaofVar.zza() == 2) {
            zza(zzamgVar.zzp, t5, zzaofVar);
            if (zzamgVar.zzh) {
                zzakr<?> zza2 = zzamgVar.zzq.zza(t5);
                if (!zza2.zza.isEmpty()) {
                    it2 = zza2.zzc();
                    entry3 = it2.next();
                    for (length2 = zzamgVar.zzc.length - 3; length2 >= 0; length2 -= 3) {
                        int zzc = zzamgVar.zzc(length2);
                        int i17 = zzamgVar.zzc[length2];
                        while (entry3 != null && zzamgVar.zzq.zza(entry3) > i17) {
                            zzamgVar.zzq.zza(zzaofVar, entry3);
                            entry3 = it2.hasNext() ? it2.next() : null;
                        }
                        switch ((zzc & 267386880) >>> 20) {
                            case 0:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zza(i17, zzanp.zza(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zza(i17, zzanp.zzb(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zzb(i17, zzanp.zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zze(i17, zzanp.zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zzc(i17, zzanp.zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zza(i17, zzanp.zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zzb(i17, zzanp.zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zza(i17, zzanp.zzh(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zza(i17, zzanp.zze(t5, zzc & 1048575), zzaofVar);
                                    break;
                                } else {
                                    break;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zzb(i17, zzanp.zze(t5, zzc & 1048575), zzamgVar.zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 10:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zza(i17, (zzajp) zzanp.zze(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zzf(i17, zzanp.zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zza(i17, zzanp.zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zzd(i17, zzanp.zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zzc(i17, zzanp.zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zze(i17, zzanp.zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zzd(i17, zzanp.zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                if (zzamgVar.zzc((zzamg<T>) t5, length2)) {
                                    zzaofVar.zza(i17, zzanp.zze(t5, zzc & 1048575), zzamgVar.zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 18:
                                zzamx.zzb(zzamgVar.zzc[length2], (List<Double>) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 19:
                                zzamx.zzf(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                zzamx.zzh(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 21:
                                zzamx.zzn(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 22:
                                zzamx.zzg(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 23:
                                zzamx.zze(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 24:
                                zzamx.zzd(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 25:
                                zzamx.zza(zzamgVar.zzc[length2], (List<Boolean>) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 26:
                                zzamx.zzb(zzamgVar.zzc[length2], (List<String>) zzanp.zze(t5, zzc & 1048575), zzaofVar);
                                break;
                            case 27:
                                zzamx.zzb(zzamgVar.zzc[length2], (List<?>) zzanp.zze(t5, zzc & 1048575), zzaofVar, (zzamv<?>) zzamgVar.zze(length2));
                                break;
                            case 28:
                                zzamx.zza(zzamgVar.zzc[length2], (List<zzajp>) zzanp.zze(t5, zzc & 1048575), zzaofVar);
                                break;
                            case 29:
                                zzamx.zzm(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 30:
                                zzamx.zzc(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 31:
                                zzamx.zzi(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 32:
                                zzamx.zzj(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 33:
                                zzamx.zzk(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 34:
                                zzamx.zzl(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, false);
                                break;
                            case 35:
                                zzamx.zzb(zzamgVar.zzc[length2], (List<Double>) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 36:
                                zzamx.zzf(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 37:
                                zzamx.zzh(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 38:
                                zzamx.zzn(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 39:
                                zzamx.zzg(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 40:
                                zzamx.zze(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 41:
                                zzamx.zzd(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 42:
                                zzamx.zza(zzamgVar.zzc[length2], (List<Boolean>) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 43:
                                zzamx.zzm(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 44:
                                zzamx.zzc(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 45:
                                zzamx.zzi(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 46:
                                zzamx.zzj(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 47:
                                zzamx.zzk(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 48:
                                zzamx.zzl(zzamgVar.zzc[length2], (List) zzanp.zze(t5, zzc & 1048575), zzaofVar, true);
                                break;
                            case 49:
                                zzamx.zza(zzamgVar.zzc[length2], (List<?>) zzanp.zze(t5, zzc & 1048575), zzaofVar, (zzamv<?>) zzamgVar.zze(length2));
                                break;
                            case 50:
                                zzamgVar.zza(zzaofVar, i17, zzanp.zze(t5, zzc & 1048575), length2);
                                break;
                            case 51:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zza(i17, zza(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 52:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zza(i17, zzb(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zzb(i17, zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zze(i17, zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zzc(i17, zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zza(i17, zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zzb(i17, zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zza(i17, zze(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zza(i17, zzanp.zze(t5, zzc & 1048575), zzaofVar);
                                    break;
                                } else {
                                    break;
                                }
                            case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zzb(i17, zzanp.zze(t5, zzc & 1048575), zzamgVar.zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 61:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zza(i17, (zzajp) zzanp.zze(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 62:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zzf(i17, zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 63:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zza(i17, zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zzd(i17, zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 65:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zzc(i17, zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 66:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zze(i17, zzc(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 67:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zzd(i17, zzd(t5, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (zzamgVar.zzc((zzamg<T>) t5, i17, length2)) {
                                    zzaofVar.zza(i17, zzanp.zze(t5, zzc & 1048575), zzamgVar.zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                    while (entry3 != null) {
                        zzamgVar.zzq.zza(zzaofVar, entry3);
                        entry3 = it2.hasNext() ? it2.next() : null;
                    }
                    return;
                }
            }
            it2 = null;
            entry3 = null;
            while (length2 >= 0) {
            }
            while (entry3 != null) {
            }
            return;
        }
        if (zzamgVar.zzh) {
            zzakr<?> zza3 = zzamgVar.zzq.zza(t5);
            if (!zza3.zza.isEmpty()) {
                Iterator<Map.Entry<?, Object>> zzd = zza3.zzd();
                entry = (Map.Entry) zzd.next();
                it = zzd;
                length = zzamgVar.zzc.length;
                Unsafe unsafe = zzb;
                i9 = 0;
                int i18 = 0;
                int i19 = 1048575;
                while (i9 < length) {
                    int zzc2 = zzamgVar.zzc(i9);
                    int i20 = i14;
                    int[] iArr = zzamgVar.zzc;
                    int i21 = iArr[i9];
                    int i22 = (zzc2 & i20) >>> 20;
                    int i23 = i15;
                    if (i22 <= 17) {
                        int i24 = iArr[i9 + 2];
                        int i25 = i24 & i16;
                        if (i25 != i19) {
                            i18 = i25 == i16 ? 0 : unsafe.getInt(t5, i25);
                            i19 = i25;
                        }
                        int i26 = i23 << (i24 >>> 20);
                        entry2 = entry;
                        i10 = i19;
                        i11 = i18;
                        i12 = i26;
                    } else {
                        entry2 = entry;
                        i10 = i19;
                        i11 = i18;
                        i12 = 0;
                    }
                    while (entry2 != null && zzamgVar.zzq.zza(entry2) <= i21) {
                        zzamgVar.zzq.zza(zzaofVar, entry2);
                        entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                    }
                    Iterator<Map.Entry<?, Object>> it3 = it;
                    long j9 = zzc2 & i16;
                    switch (i22) {
                        case 0:
                            i13 = i23;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zza(i21, zzanp.zza(t5, j9));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            int i27 = i23;
                            i13 = i27;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zza(i21, zzanp.zzb(t5, j9));
                                i13 = i27;
                            }
                            zzamgVar = this;
                            break;
                        case 2:
                            int i28 = i23;
                            i13 = i28;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zzb(i21, unsafe.getLong(t5, j9));
                                i13 = i28;
                            }
                            zzamgVar = this;
                            break;
                        case 3:
                            int i29 = i23;
                            i13 = i29;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zze(i21, unsafe.getLong(t5, j9));
                                i13 = i29;
                            }
                            zzamgVar = this;
                            break;
                        case 4:
                            int i30 = i23;
                            i13 = i30;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zzc(i21, unsafe.getInt(t5, j9));
                                i13 = i30;
                            }
                            zzamgVar = this;
                            break;
                        case 5:
                            int i31 = i23;
                            i13 = i31;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zza(i21, unsafe.getLong(t5, j9));
                                i13 = i31;
                            }
                            zzamgVar = this;
                            break;
                        case 6:
                            int i32 = i23;
                            i13 = i32;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zzb(i21, unsafe.getInt(t5, j9));
                                i13 = i32;
                            }
                            zzamgVar = this;
                            break;
                        case 7:
                            int i33 = i23;
                            i13 = i33;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zza(i21, zzanp.zzh(t5, j9));
                                i13 = i33;
                            }
                            zzamgVar = this;
                            break;
                        case 8:
                            int i34 = i23;
                            i13 = i34;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zza(i21, unsafe.getObject(t5, j9), zzaofVar);
                                i13 = i34;
                            }
                            zzamgVar = this;
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            i13 = i23;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zzb(i21, unsafe.getObject(t5, j9), zzamgVar.zze(i9));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            int i35 = i23;
                            i13 = i35;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zza(i21, (zzajp) unsafe.getObject(t5, j9));
                                i13 = i35;
                            }
                            zzamgVar = this;
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            int i36 = i23;
                            i13 = i36;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zzf(i21, unsafe.getInt(t5, j9));
                                i13 = i36;
                            }
                            zzamgVar = this;
                            break;
                        case 12:
                            int i37 = i23;
                            i13 = i37;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zza(i21, unsafe.getInt(t5, j9));
                                i13 = i37;
                            }
                            zzamgVar = this;
                            break;
                        case 13:
                            int i38 = i23;
                            i13 = i38;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zzd(i21, unsafe.getInt(t5, j9));
                                i13 = i38;
                            }
                            zzamgVar = this;
                            break;
                        case 14:
                            int i39 = i23;
                            i13 = i39;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zzc(i21, unsafe.getLong(t5, j9));
                                i13 = i39;
                            }
                            zzamgVar = this;
                            break;
                        case 15:
                            int i40 = i23;
                            i13 = i40;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zze(i21, unsafe.getInt(t5, j9));
                                i13 = i40;
                            }
                            zzamgVar = this;
                            break;
                        case 16:
                            int i41 = i23;
                            i13 = i41;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zzd(i21, unsafe.getLong(t5, j9));
                                i13 = i41;
                            }
                            zzamgVar = this;
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            i13 = i23;
                            if (zzamgVar.zza((zzamg<T>) t5, i9, i10, i11, i12)) {
                                zzaofVar.zza(i21, unsafe.getObject(t5, j9), zzamgVar.zze(i9));
                                break;
                            } else {
                                break;
                            }
                        case 18:
                            i13 = i23;
                            zzamx.zzb(zzamgVar.zzc[i9], (List<Double>) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 19:
                            i13 = i23;
                            zzamx.zzf(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            i13 = i23;
                            zzamx.zzh(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 21:
                            i13 = i23;
                            zzamx.zzn(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 22:
                            i13 = i23;
                            zzamx.zzg(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 23:
                            i13 = i23;
                            zzamx.zze(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 24:
                            i13 = i23;
                            zzamx.zzd(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 25:
                            i13 = i23;
                            zzamx.zza(zzamgVar.zzc[i9], (List<Boolean>) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 26:
                            i13 = i23;
                            zzamx.zzb(zzamgVar.zzc[i9], (List<String>) unsafe.getObject(t5, j9), zzaofVar);
                            break;
                        case 27:
                            i13 = i23;
                            zzamx.zzb(zzamgVar.zzc[i9], (List<?>) unsafe.getObject(t5, j9), zzaofVar, (zzamv<?>) zzamgVar.zze(i9));
                            break;
                        case 28:
                            i13 = i23;
                            zzamx.zza(zzamgVar.zzc[i9], (List<zzajp>) unsafe.getObject(t5, j9), zzaofVar);
                            break;
                        case 29:
                            i13 = i23;
                            zzamx.zzm(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 30:
                            i13 = i23;
                            zzamx.zzc(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 31:
                            i13 = i23;
                            zzamx.zzi(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 32:
                            i13 = i23;
                            zzamx.zzj(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 33:
                            i13 = i23;
                            zzamx.zzk(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 34:
                            i13 = i23;
                            zzamx.zzl(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, false);
                            break;
                        case 35:
                            boolean z8 = i23;
                            zzamx.zzb(zzamgVar.zzc[i9], (List<Double>) unsafe.getObject(t5, j9), zzaofVar, z8);
                            i13 = z8;
                            break;
                        case 36:
                            boolean z9 = i23;
                            zzamx.zzf(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z9);
                            i13 = z9;
                            break;
                        case 37:
                            boolean z10 = i23;
                            zzamx.zzh(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z10);
                            i13 = z10;
                            break;
                        case 38:
                            boolean z11 = i23;
                            zzamx.zzn(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z11);
                            i13 = z11;
                            break;
                        case 39:
                            boolean z12 = i23;
                            zzamx.zzg(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z12);
                            i13 = z12;
                            break;
                        case 40:
                            boolean z13 = i23;
                            zzamx.zze(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z13);
                            i13 = z13;
                            break;
                        case 41:
                            boolean z14 = i23;
                            zzamx.zzd(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z14);
                            i13 = z14;
                            break;
                        case 42:
                            boolean z15 = i23;
                            zzamx.zza(zzamgVar.zzc[i9], (List<Boolean>) unsafe.getObject(t5, j9), zzaofVar, z15);
                            i13 = z15;
                            break;
                        case 43:
                            boolean z16 = i23;
                            zzamx.zzm(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z16);
                            i13 = z16;
                            break;
                        case 44:
                            boolean z17 = i23;
                            zzamx.zzc(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z17);
                            i13 = z17;
                            break;
                        case 45:
                            boolean z18 = i23;
                            zzamx.zzi(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z18);
                            i13 = z18;
                            break;
                        case 46:
                            boolean z19 = i23;
                            zzamx.zzj(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z19);
                            i13 = z19;
                            break;
                        case 47:
                            boolean z20 = i23;
                            zzamx.zzk(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z20);
                            i13 = z20;
                            break;
                        case 48:
                            boolean z21 = i23;
                            zzamx.zzl(zzamgVar.zzc[i9], (List) unsafe.getObject(t5, j9), zzaofVar, z21);
                            i13 = z21;
                            break;
                        case 49:
                            zzamx.zza(zzamgVar.zzc[i9], (List<?>) unsafe.getObject(t5, j9), zzaofVar, (zzamv<?>) zzamgVar.zze(i9));
                            i13 = i23;
                            break;
                        case 50:
                            zzamgVar.zza(zzaofVar, i21, unsafe.getObject(t5, j9), i9);
                            i13 = i23;
                            break;
                        case 51:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zza(i21, zza(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 52:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zza(i21, zzb(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 53:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zzb(i21, zzd(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 54:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zze(i21, zzd(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 55:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zzc(i21, zzc(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 56:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zza(i21, zzd(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 57:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zzb(i21, zzc(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 58:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zza(i21, zze(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 59:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zza(i21, unsafe.getObject(t5, j9), zzaofVar);
                            }
                            i13 = i23;
                            break;
                        case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zzb(i21, unsafe.getObject(t5, j9), zzamgVar.zze(i9));
                            }
                            i13 = i23;
                            break;
                        case 61:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zza(i21, (zzajp) unsafe.getObject(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 62:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zzf(i21, zzc(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 63:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zza(i21, zzc(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 64:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zzd(i21, zzc(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 65:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zzc(i21, zzd(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 66:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zze(i21, zzc(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 67:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zzd(i21, zzd(t5, j9));
                            }
                            i13 = i23;
                            break;
                        case 68:
                            if (zzamgVar.zzc((zzamg<T>) t5, i21, i9)) {
                                zzaofVar.zza(i21, unsafe.getObject(t5, j9), zzamgVar.zze(i9));
                            }
                            i13 = i23;
                            break;
                        default:
                            i13 = i23;
                            break;
                    }
                    i9 += 3;
                    i18 = i11;
                    it = it3;
                    i16 = 1048575;
                    i19 = i10;
                    entry = entry2;
                    i14 = i20;
                    i15 = i13;
                }
                Iterator<Map.Entry<?, Object>> it4 = it;
                while (entry != null) {
                    zzamgVar.zzq.zza(zzaofVar, entry);
                    entry = it4.hasNext() ? (Map.Entry) it4.next() : null;
                }
                zza(zzamgVar.zzp, t5, zzaofVar);
            }
        }
        entry = null;
        it = null;
        length = zzamgVar.zzc.length;
        Unsafe unsafe2 = zzb;
        i9 = 0;
        int i182 = 0;
        int i192 = 1048575;
        while (i9 < length) {
        }
        Iterator<Map.Entry<?, Object>> it42 = it;
        while (entry != null) {
        }
        zza(zzamgVar.zzp, t5, zzaofVar);
    }

    private static <UT, UB> void zza(zzano<UT, UB> zzanoVar, T t5, zzaof zzaofVar) {
        zzanoVar.zzb((zzano<UT, UB>) zzanoVar.zzd(t5), zzaofVar);
    }

    private final boolean zza(T t5, int i9, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return zzc((zzamg<T>) t5, i9);
        }
        return (i11 & i12) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i9, zzamv zzamvVar) {
        return zzamvVar.zze(zzanp.zze(obj, i9 & 1048575));
    }
}
