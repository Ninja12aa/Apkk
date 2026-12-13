package com.google.android.gms.internal.measurement;

import androidx.camera.video.AudioStats;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import com.google.android.gms.internal.measurement.zzjk;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.0.2 */
/* loaded from: classes3.dex */
final class zzkx<T> implements zzll<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmg.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzkt zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlb zzn;
    private final zzkd zzo;
    private final zzmf<?, ?> zzp;
    private final zziz<?> zzq;
    private final zzkm zzr;

    private static <T> double zza(T t, long j) {
        return ((Double) zzmg.zze(t, j)).doubleValue();
    }

    private static boolean zzg(int i) {
        return (i & 536870912) != 0;
    }

    private static <T> float zzb(T t, long j) {
        return ((Float) zzmg.zze(t, j)).floatValue();
    }

    private static int zza(byte[] bArr, int i, int i2, zzmn zzmnVar, Class<?> cls, zzhv zzhvVar) throws IOException {
        switch (zzkw.zza[zzmnVar.ordinal()]) {
            case 1:
                int zzd = zzhw.zzd(bArr, i, zzhvVar);
                zzhvVar.zzc = Boolean.valueOf(zzhvVar.zzb != 0);
                return zzd;
            case 2:
                return zzhw.zza(bArr, i, zzhvVar);
            case 3:
                zzhvVar.zzc = Double.valueOf(zzhw.zza(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzhvVar.zzc = Integer.valueOf(zzhw.zzc(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzhvVar.zzc = Long.valueOf(zzhw.zzd(bArr, i));
                return i + 8;
            case 8:
                zzhvVar.zzc = Float.valueOf(zzhw.zzb(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int zzc = zzhw.zzc(bArr, i, zzhvVar);
                zzhvVar.zzc = Integer.valueOf(zzhvVar.zza);
                return zzc;
            case 12:
            case 13:
                int zzd2 = zzhw.zzd(bArr, i, zzhvVar);
                zzhvVar.zzc = Long.valueOf(zzhvVar.zzb);
                return zzd2;
            case 14:
                return zzhw.zza(zzlh.zza().zza((Class) cls), bArr, i, i2, zzhvVar);
            case 15:
                int zzc2 = zzhw.zzc(bArr, i, zzhvVar);
                zzhvVar.zzc = Integer.valueOf(zzio.zze(zzhvVar.zza));
                return zzc2;
            case 16:
                int zzd3 = zzhw.zzd(bArr, i, zzhvVar);
                zzhvVar.zzc = Long.valueOf(zzio.zza(zzhvVar.zzb));
                return zzd3;
            case 17:
                return zzhw.zzb(bArr, i, zzhvVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v11 */
    @Override // com.google.android.gms.internal.measurement.zzll
    public final int zza(T t) {
        int i;
        int i2;
        int i3;
        int zza2;
        int zzb2;
        int zzh;
        int zzd;
        int zzi;
        int zzj;
        Unsafe unsafe = zzb;
        ?? r9 = 0;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < this.zzc.length) {
            int zzc = zzc(i7);
            int i9 = (267386880 & zzc) >>> 20;
            int[] iArr = this.zzc;
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i4;
            if (i9 <= 17) {
                if (i12 != i5) {
                    i6 = i12 == i4 ? 0 : unsafe.getInt(t, i12);
                    i5 = i12;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i11 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            long j = zzc & i4;
            if (i9 >= zzje.DOUBLE_LIST_PACKED.zza()) {
                zzje.SINT64_LIST_PACKED.zza();
            }
            int i13 = i3;
            switch (i9) {
                case 0:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zza2 = zzit.zza(i10, AudioStats.AUDIO_AMPLITUDE_NONE);
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zza2 = zzit.zza(i10, 0.0f);
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zza2 = zzit.zzd(i10, unsafe.getLong(t, j));
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zza2 = zzit.zzg(i10, unsafe.getLong(t, j));
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zza2 = zzit.zzg(i10, unsafe.getInt(t, j));
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zza2 = zzit.zzc(i10, 0L);
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zza2 = zzit.zzf(i10, 0);
                        i8 += zza2;
                        break;
                    }
                    break;
                case 7:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzb2 = zzit.zzb(i10, true);
                        i8 += zzb2;
                    }
                    break;
                case 8:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zzia) {
                            zzb2 = zzit.zzc(i10, (zzia) object);
                        } else {
                            zzb2 = zzit.zzb(i10, (String) object);
                        }
                        i8 += zzb2;
                    }
                    break;
                case 9:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzb2 = zzln.zza(i10, unsafe.getObject(t, j), zze(i7));
                        i8 += zzb2;
                    }
                    break;
                case 10:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzb2 = zzit.zzc(i10, (zzia) unsafe.getObject(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 11:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzb2 = zzit.zzj(i10, unsafe.getInt(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 12:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzb2 = zzit.zze(i10, unsafe.getInt(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 13:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzh = zzit.zzh(i10, 0);
                        i8 += zzh;
                    }
                    break;
                case 14:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzb2 = zzit.zze(i10, 0L);
                        i8 += zzb2;
                    }
                    break;
                case 15:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzb2 = zzit.zzi(i10, unsafe.getInt(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 16:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzb2 = zzit.zzf(i10, unsafe.getLong(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 17:
                    if (zza((zzkx<T>) t, i7, i, i2, i13)) {
                        zzb2 = zzit.zzb(i10, (zzkt) unsafe.getObject(t, j), zze(i7));
                        i8 += zzb2;
                    }
                    break;
                case 18:
                    zzb2 = zzln.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 19:
                    zzb2 = zzln.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 20:
                    zzb2 = zzln.zzf(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 21:
                    zzb2 = zzln.zzj(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 22:
                    zzb2 = zzln.zze(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 23:
                    zzb2 = zzln.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 24:
                    zzb2 = zzln.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 25:
                    zzb2 = zzln.zza(i10, (List<?>) unsafe.getObject(t, j), (boolean) r9);
                    i8 += zzb2;
                    break;
                case 26:
                    zzb2 = zzln.zzb(i10, (List) unsafe.getObject(t, j));
                    i8 += zzb2;
                    break;
                case 27:
                    zzb2 = zzln.zzb(i10, (List<?>) unsafe.getObject(t, j), zze(i7));
                    i8 += zzb2;
                    break;
                case 28:
                    zzb2 = zzln.zza(i10, (List<zzia>) unsafe.getObject(t, j));
                    i8 += zzb2;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    zzb2 = zzln.zzi(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 30:
                    zzb2 = zzln.zzb(i10, (List<Integer>) unsafe.getObject(t, j), (boolean) r9);
                    i8 += zzb2;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    zzb2 = zzln.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 32:
                    zzb2 = zzln.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 33:
                    zzb2 = zzln.zzg(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 34:
                    zzb2 = zzln.zzh(i10, (List) unsafe.getObject(t, j), r9);
                    i8 += zzb2;
                    break;
                case 35:
                    zzd = zzln.zzd((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 36:
                    zzd = zzln.zzc((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 37:
                    zzd = zzln.zzf((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 38:
                    zzd = zzln.zzj((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 39:
                    zzd = zzln.zze((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 40:
                    zzd = zzln.zzd((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 41:
                    zzd = zzln.zzc((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 42:
                    zzd = zzln.zza((List<?>) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 43:
                    zzd = zzln.zzi((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 44:
                    zzd = zzln.zzb((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 45:
                    zzd = zzln.zzc((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 46:
                    zzd = zzln.zzd((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 47:
                    zzd = zzln.zzg((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                    zzd = zzln.zzh((List) unsafe.getObject(t, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    zzb2 = zzln.zza(i10, (List<zzkt>) unsafe.getObject(t, j), zze(i7));
                    i8 += zzb2;
                    break;
                case 50:
                    zzb2 = this.zzr.zza(i10, unsafe.getObject(t, j), zzf(i7));
                    i8 += zzb2;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zza(i10, AudioStats.AUDIO_AMPLITUDE_NONE);
                        i8 += zzb2;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zza(i10, 0.0f);
                        i8 += zzb2;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzd(i10, zzd(t, j));
                        i8 += zzb2;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzg(i10, zzd(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 55:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzg(i10, zzc(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 56:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzc(i10, 0L);
                        i8 += zzb2;
                    }
                    break;
                case 57:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzf(i10, (int) r9);
                        i8 += zzb2;
                    }
                    break;
                case 58:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzb(i10, true);
                        i8 += zzb2;
                    }
                    break;
                case 59:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzia) {
                            zzb2 = zzit.zzc(i10, (zzia) object2);
                        } else {
                            zzb2 = zzit.zzb(i10, (String) object2);
                        }
                        i8 += zzb2;
                    }
                    break;
                case 60:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzln.zza(i10, unsafe.getObject(t, j), zze(i7));
                        i8 += zzb2;
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzc(i10, (zzia) unsafe.getObject(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 62:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzj(i10, zzc(t, j));
                        i8 += zzb2;
                    }
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zze(i10, zzc(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 64:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzh(i10, (int) r9);
                        i8 += zzb2;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zze(i10, 0L);
                        i8 += zzb2;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzi(i10, zzc(t, j));
                        i8 += zzb2;
                    }
                    break;
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzf(i10, zzd(t, j));
                        i8 += zzb2;
                    }
                    break;
                case 68:
                    if (zzc((zzkx<T>) t, i10, i7)) {
                        zzb2 = zzit.zzb(i10, (zzkt) unsafe.getObject(t, j), zze(i7));
                        i8 += zzb2;
                    }
                    break;
            }
            i7 += 3;
            i5 = i;
            i6 = i2;
            r9 = 0;
            i4 = 1048575;
        }
        int i14 = 0;
        zzmf<?, ?> zzmfVar = this.zzp;
        int zza3 = i8 + zzmfVar.zza((zzmf<?, ?>) zzmfVar.zzd(t));
        if (!this.zzh) {
            return zza3;
        }
        zzjd<?> zza4 = this.zzq.zza(t);
        for (int i15 = 0; i15 < zza4.zza.zza(); i15++) {
            Map.Entry<?, Object> zza5 = zza4.zza.zza(i15);
            i14 += zzjd.zza((zzjf<?>) zza5.getKey(), zza5.getValue());
        }
        for (Map.Entry<?, Object> entry : zza4.zza.zzb()) {
            i14 += zzjd.zza((zzjf<?>) entry.getKey(), entry.getValue());
        }
        return zza3 + i14;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final int zzb(T t) {
        int i;
        int zza2;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int zzc = zzc(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & zzc;
            int i5 = 37;
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    zza2 = zzjm.zza(Double.doubleToLongBits(zzmg.zza(t, j)));
                    i2 = i + zza2;
                    break;
                case 1:
                    i = i2 * 53;
                    zza2 = Float.floatToIntBits(zzmg.zzb(t, j));
                    i2 = i + zza2;
                    break;
                case 2:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 3:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 4:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 5:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 6:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 7:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzh(t, j));
                    i2 = i + zza2;
                    break;
                case 8:
                    i = i2 * 53;
                    zza2 = ((String) zzmg.zze(t, j)).hashCode();
                    i2 = i + zza2;
                    break;
                case 9:
                    Object zze = zzmg.zze(t, j);
                    if (zze != null) {
                        i5 = zze.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    zza2 = zzmg.zze(t, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 11:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 12:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 13:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 14:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 15:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 16:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 17:
                    Object zze2 = zzmg.zze(t, j);
                    if (zze2 != null) {
                        i5 = zze2.hashCode();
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
                    i = i2 * 53;
                    zza2 = zzmg.zze(t, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 50:
                    i = i2 * 53;
                    zza2 = zzmg.zze(t, j).hashCode();
                    i2 = i + zza2;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(Double.doubleToLongBits(zza(t, j)));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = Float.floatToIntBits(zzb(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zze(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = ((String) zzmg.zze(t, j)).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzmg.zze(t, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzmg.zze(t, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzc((zzkx<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzmg.zze(t, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.zzp.zzd(t).hashCode();
        return this.zzh ? (hashCode * 53) + this.zzq.zza(t).hashCode() : hashCode;
    }

    private static <T> int zzc(T t, long j) {
        return ((Integer) zzmg.zze(t, j)).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x09d5, code lost:
    
        throw com.google.android.gms.internal.measurement.zzjs.zzh();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0ce3, code lost:
    
        if (r14 == r0) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0ce5, code lost:
    
        r27.putInt(r7, r14, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0ceb, code lost:
    
        r10 = r9.zzl;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0cf2, code lost:
    
        if (r10 >= r9.zzm) goto L641;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0cf4, code lost:
    
        r3 = (com.google.android.gms.internal.measurement.zzme) zza((java.lang.Object) r31, r9.zzk[r10], (int) r3, (com.google.android.gms.internal.measurement.zzmf<UT, int>) r9.zzp, (java.lang.Object) r31);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0d0a, code lost:
    
        if (r3 == null) goto L530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0d0c, code lost:
    
        r9.zzp.zzb((java.lang.Object) r7, (T) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0d11, code lost:
    
        if (r6 != 0) goto L536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0d15, code lost:
    
        if (r8 != r34) goto L534;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0d1c, code lost:
    
        throw com.google.android.gms.internal.measurement.zzjs.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0d23, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0d1f, code lost:
    
        if (r8 > r34) goto L540;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0d21, code lost:
    
        if (r11 != r6) goto L540;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0d28, code lost:
    
        throw com.google.android.gms.internal.measurement.zzjs.zzg();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0c58  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0cc6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x08ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x08ac A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v135, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zza(T t, byte[] bArr, int i, int i2, int i3, zzhv zzhvVar) throws IOException {
        Unsafe unsafe;
        zzkx<T> zzkxVar;
        int i4;
        int i5;
        int i6;
        int zza2;
        int i7;
        int i8;
        int i9;
        int i10;
        byte[] bArr2;
        zzhv zzhvVar2;
        int i11;
        zzkx<T> zzkxVar2;
        int i12;
        int i13;
        zzkx<T> zzkxVar3;
        zzhv zzhvVar3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Unsafe unsafe2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int zzc;
        int i28;
        int i29;
        int i30;
        int zza3;
        int i31;
        int zzc2;
        int zza4;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        Object obj;
        Object obj2;
        zzkx<T> zzkxVar4 = this;
        T t2 = t;
        byte[] bArr3 = bArr;
        int i39 = i2;
        int i40 = i3;
        zzhv zzhvVar4 = zzhvVar;
        zzf(t);
        Unsafe unsafe3 = zzb;
        int i41 = i;
        int i42 = -1;
        int i43 = 0;
        int i44 = 0;
        int i45 = 0;
        int i46 = 1048575;
        while (true) {
            if (i41 < i39) {
                int i47 = i41 + 1;
                byte b = bArr3[i41];
                if (b < 0) {
                    int zza5 = zzhw.zza(b, bArr3, i47, zzhvVar4);
                    i6 = zzhvVar4.zza;
                    i47 = zza5;
                } else {
                    i6 = b;
                }
                int i48 = i6 >>> 3;
                int i49 = i6 & 7;
                if (i48 > i42) {
                    zza2 = (i48 < zzkxVar4.zze || i48 > zzkxVar4.zzf) ? -1 : zzkxVar4.zza(i48, i43 / 3);
                } else {
                    zza2 = zzkxVar4.zza(i48);
                }
                int i50 = zza2;
                if (i50 == -1) {
                    unsafe = unsafe3;
                    i7 = i48;
                    i8 = i6;
                    i9 = i45;
                    i10 = i46;
                    bArr2 = bArr3;
                    i43 = 0;
                    zzhvVar2 = zzhvVar4;
                    i11 = i47;
                } else {
                    int[] iArr = zzkxVar4.zzc;
                    int i51 = iArr[i50 + 1];
                    int i52 = (i51 & 267386880) >>> 20;
                    int i53 = i47;
                    int i54 = i6;
                    long j = i51 & 1048575;
                    if (i52 <= 17) {
                        int i55 = iArr[i50 + 2];
                        int i56 = 1 << (i55 >>> 20);
                        int i57 = 1048575;
                        int i58 = i55 & 1048575;
                        if (i58 != i46) {
                            if (i46 != 1048575) {
                                unsafe3.putInt(t2, i46, i45);
                                i57 = 1048575;
                            }
                            i10 = i58;
                            i9 = i58 == i57 ? 0 : unsafe3.getInt(t2, i58);
                        } else {
                            i9 = i45;
                            i10 = i46;
                        }
                        switch (i52) {
                            case 0:
                                i16 = i2;
                                i40 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 1) {
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    zzmg.zza(t2, j, zzhw.zza(bArr3, i15));
                                    i19 = i15 + 8;
                                    i22 = i9 | i56;
                                    unsafe3 = unsafe2;
                                    i39 = i16;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 1:
                                i16 = i2;
                                i40 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 5) {
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    zzmg.zza((Object) t2, j, zzhw.zzb(bArr3, i15));
                                    i19 = i15 + 4;
                                    i22 = i9 | i56;
                                    unsafe3 = unsafe2;
                                    i39 = i16;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 2:
                            case 3:
                                i20 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 0) {
                                    i40 = i20;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    int zzd = zzhw.zzd(bArr3, i15, zzhvVar3);
                                    unsafe2.putLong(t, j, zzhvVar3.zzb);
                                    i21 = i9 | i56;
                                    unsafe3 = unsafe2;
                                    i39 = i2;
                                    i41 = zzd;
                                    i40 = i20;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i45 = i21;
                                    break;
                                }
                            case 4:
                            case 11:
                                i16 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 0) {
                                    i40 = i20;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    i19 = zzhw.zzc(bArr3, i15, zzhvVar3);
                                    unsafe2.putInt(t2, j, zzhvVar3.zza);
                                    i22 = i9 | i56;
                                    i40 = i20;
                                    unsafe3 = unsafe2;
                                    i39 = i16;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 5:
                            case 14:
                                i20 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 1) {
                                    i40 = i20;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    unsafe2.putLong(t, j, zzhw.zzd(bArr3, i15));
                                    i19 = i15 + 8;
                                    i22 = i9 | i56;
                                    unsafe3 = unsafe2;
                                    i39 = i2;
                                    i40 = i20;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 6:
                            case 13:
                                i16 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 5) {
                                    i40 = i20;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    unsafe2.putInt(t2, j, zzhw.zzc(bArr3, i15));
                                    i19 = i15 + 4;
                                    i22 = i9 | i56;
                                    i40 = i20;
                                    unsafe3 = unsafe2;
                                    i39 = i16;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 7:
                                i16 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 0) {
                                    i40 = i20;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    i19 = zzhw.zzd(bArr3, i15, zzhvVar3);
                                    zzmg.zzc(t2, j, zzhvVar3.zzb != 0);
                                    i22 = i9 | i56;
                                    i40 = i20;
                                    unsafe3 = unsafe2;
                                    i39 = i16;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 8:
                                i16 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 2) {
                                    i40 = i20;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    if (zzg(i51)) {
                                        i19 = zzhw.zzb(bArr3, i15, zzhvVar3);
                                    } else {
                                        i19 = zzhw.zzc(bArr3, i15, zzhvVar3);
                                        int i59 = zzhvVar3.zza;
                                        if (i59 < 0) {
                                            throw zzjs.zzf();
                                        }
                                        if (i59 == 0) {
                                            zzhvVar3.zzc = "";
                                        } else {
                                            zzhvVar3.zzc = new String(bArr3, i19, i59, zzjm.zza);
                                            i19 += i59;
                                        }
                                    }
                                    unsafe2.putObject(t2, j, zzhvVar3.zzc);
                                    i22 = i9 | i56;
                                    i40 = i20;
                                    unsafe3 = unsafe2;
                                    i39 = i16;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 9:
                                i40 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i23 = i54;
                                i15 = i53;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 2) {
                                    i17 = i23;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    Object zza6 = zzkxVar4.zza((zzkx<T>) t2, i14);
                                    i17 = i23;
                                    i19 = zzhw.zza(zza6, zzkxVar4.zze(i14), bArr, i15, i2, zzhvVar);
                                    zzkxVar4.zza((zzkx<T>) t2, i14, zza6);
                                    i22 = i9 | i56;
                                    unsafe3 = unsafe2;
                                    i39 = i2;
                                    i40 = i40;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 10:
                                i40 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i23 = i54;
                                i15 = i53;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 2) {
                                    i17 = i23;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    i19 = zzhw.zza(bArr3, i15, zzhvVar3);
                                    unsafe2.putObject(t2, j, zzhvVar3.zzc);
                                    i22 = i9 | i56;
                                    i44 = i23;
                                    unsafe3 = unsafe2;
                                    i39 = i2;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 12:
                                i40 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 0) {
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    int zzc3 = zzhw.zzc(bArr3, i15, zzhvVar3);
                                    int i60 = zzhvVar3.zza;
                                    zzjo zzd2 = zzkxVar4.zzd(i14);
                                    if ((i51 & Integer.MIN_VALUE) == 0 || zzd2 == null || zzd2.zza(i60)) {
                                        unsafe2.putInt(t2, j, i60);
                                        i44 = i17;
                                        unsafe3 = unsafe2;
                                        i39 = i2;
                                        i43 = i14;
                                        zzhvVar4 = zzhvVar3;
                                        i42 = i18;
                                        i46 = i10;
                                        i45 = i9 | i56;
                                    } else {
                                        zze(t).zza(i17, Long.valueOf(i60));
                                        i44 = i17;
                                        unsafe3 = unsafe2;
                                        i39 = i2;
                                        i43 = i14;
                                        zzhvVar4 = zzhvVar3;
                                        i42 = i18;
                                        i45 = i9;
                                        i46 = i10;
                                    }
                                    i41 = zzc3;
                                    break;
                                }
                            case 15:
                                i16 = i2;
                                i40 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                if (i49 != 0) {
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    i19 = zzhw.zzc(bArr3, i15, zzhvVar3);
                                    unsafe2.putInt(t2, j, zzio.zze(zzhvVar3.zza));
                                    i22 = i9 | i56;
                                    unsafe3 = unsafe2;
                                    i39 = i16;
                                    i43 = i14;
                                    zzhvVar4 = zzhvVar3;
                                    i42 = i18;
                                    i44 = i17;
                                    i46 = i10;
                                    i41 = i19;
                                    i45 = i22;
                                    break;
                                }
                            case 16:
                                if (i49 != 0) {
                                    zzhvVar3 = zzhvVar4;
                                    unsafe2 = unsafe3;
                                    i14 = i50;
                                    i18 = i48;
                                    i15 = i53;
                                    i40 = i3;
                                    i17 = i54;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    int zzd3 = zzhw.zzd(bArr3, i53, zzhvVar4);
                                    unsafe3.putLong(t, j, zzio.zza(zzhvVar4.zzb));
                                    i21 = i9 | i56;
                                    unsafe3 = unsafe3;
                                    i39 = i2;
                                    i40 = i3;
                                    i43 = i50;
                                    zzhvVar4 = zzhvVar4;
                                    i42 = i48;
                                    i44 = i54;
                                    i46 = i10;
                                    i41 = zzd3;
                                    i45 = i21;
                                    break;
                                }
                            case 17:
                                if (i49 != 3) {
                                    i40 = i3;
                                    zzhvVar3 = zzhvVar4;
                                    i14 = i50;
                                    i15 = i53;
                                    i17 = i54;
                                    i18 = i48;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    i11 = i15;
                                    i43 = i14;
                                    zzhvVar2 = zzhvVar3;
                                    bArr2 = bArr3;
                                    i7 = i18;
                                    i8 = i17;
                                    break;
                                } else {
                                    Object zza7 = zzkxVar4.zza((zzkx<T>) t2, i50);
                                    i41 = zzhw.zza(zza7, zzkxVar4.zze(i50), bArr, i53, i2, (i48 << 3) | 4, zzhvVar);
                                    zzkxVar4.zza((zzkx<T>) t2, i50, zza7);
                                    i45 = i9 | i56;
                                    i44 = i54;
                                    i43 = i50;
                                    i42 = i48;
                                    i46 = i10;
                                    i39 = i2;
                                    i40 = i3;
                                    break;
                                }
                            default:
                                i40 = i3;
                                zzhvVar3 = zzhvVar4;
                                i14 = i50;
                                i15 = i53;
                                i17 = i54;
                                i18 = i48;
                                unsafe2 = unsafe3;
                                unsafe = unsafe2;
                                i11 = i15;
                                i43 = i14;
                                zzhvVar2 = zzhvVar3;
                                bArr2 = bArr3;
                                i7 = i18;
                                i8 = i17;
                                break;
                        }
                    } else {
                        i40 = i3;
                        i9 = i45;
                        i10 = i46;
                        zzhv zzhvVar5 = zzhvVar4;
                        int i61 = i50;
                        int i62 = i53;
                        Unsafe unsafe4 = unsafe3;
                        if (i52 != 27) {
                            if (i52 > 49) {
                                unsafe = unsafe4;
                                int i63 = i54;
                                if (i52 != 50) {
                                    t2 = t;
                                    Unsafe unsafe5 = zzb;
                                    long j2 = iArr[i61 + 2] & 1048575;
                                    switch (i52) {
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                            zzkxVar2 = this;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            i33 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            if (i49 == 1) {
                                                unsafe5.putObject(t2, j, Double.valueOf(zzhw.zza(bArr2, i32)));
                                                i34 = i32 + 8;
                                                unsafe5.putInt(t2, j2, i7);
                                                i12 = i34;
                                                if (i12 != i32) {
                                                    int i64 = i7;
                                                    i39 = i2;
                                                    zzkxVar4 = zzkxVar2;
                                                    i42 = i64;
                                                    zzhvVar4 = zzhvVar2;
                                                    bArr3 = bArr2;
                                                    i43 = i33;
                                                    i45 = i9;
                                                    i46 = i10;
                                                    unsafe3 = unsafe;
                                                    i40 = i3;
                                                    i44 = i8;
                                                    i41 = i12;
                                                    break;
                                                } else {
                                                    i4 = i3;
                                                    i11 = i12;
                                                    i43 = i33;
                                                    break;
                                                }
                                            }
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                            zzkxVar2 = this;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            i33 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            if (i49 == 5) {
                                                unsafe5.putObject(t2, j, Float.valueOf(zzhw.zzb(bArr2, i32)));
                                                i34 = i32 + 4;
                                                unsafe5.putInt(t2, j2, i7);
                                                i12 = i34;
                                                if (i12 != i32) {
                                                }
                                            }
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                            zzkxVar2 = this;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            i33 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            if (i49 == 0) {
                                                i12 = zzhw.zzd(bArr2, i32, zzhvVar2);
                                                unsafe5.putObject(t2, j, Long.valueOf(zzhvVar2.zzb));
                                                unsafe5.putInt(t2, j2, i7);
                                                if (i12 != i32) {
                                                }
                                            }
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            zzkxVar2 = this;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            i33 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            if (i49 == 0) {
                                                i12 = zzhw.zzc(bArr2, i32, zzhvVar2);
                                                unsafe5.putObject(t2, j, Integer.valueOf(zzhvVar2.zza));
                                                unsafe5.putInt(t2, j2, i7);
                                                if (i12 != i32) {
                                                }
                                            }
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case 56:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                                            zzkxVar2 = this;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            i33 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            if (i49 == 1) {
                                                unsafe5.putObject(t2, j, Long.valueOf(zzhw.zzd(bArr2, i32)));
                                                i34 = i32 + 8;
                                                unsafe5.putInt(t2, j2, i7);
                                                i12 = i34;
                                                if (i12 != i32) {
                                                }
                                            }
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            zzkxVar2 = this;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            i33 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            if (i49 == 5) {
                                                unsafe5.putObject(t2, j, Integer.valueOf(zzhw.zzc(bArr2, i32)));
                                                i34 = i32 + 4;
                                                unsafe5.putInt(t2, j2, i7);
                                                i12 = i34;
                                                if (i12 != i32) {
                                                }
                                            }
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case 58:
                                            zzkxVar2 = this;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            i33 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            if (i49 == 0) {
                                                i12 = zzhw.zzd(bArr2, i32, zzhvVar2);
                                                unsafe5.putObject(t2, j, Boolean.valueOf(zzhvVar2.zzb != 0));
                                                unsafe5.putInt(t2, j2, i7);
                                                if (i12 != i32) {
                                                }
                                            }
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case 59:
                                            zzkxVar2 = this;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            i33 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            if (i49 == 2) {
                                                int zzc4 = zzhw.zzc(bArr2, i32, zzhvVar2);
                                                int i65 = zzhvVar2.zza;
                                                if (i65 == 0) {
                                                    unsafe5.putObject(t2, j, "");
                                                } else {
                                                    if ((i51 & 536870912) != 0 && !zzmk.zzc(bArr2, zzc4, zzc4 + i65)) {
                                                        throw zzjs.zzd();
                                                    }
                                                    unsafe5.putObject(t2, j, new String(bArr2, zzc4, i65, zzjm.zza));
                                                    zzc4 += i65;
                                                }
                                                unsafe5.putInt(t2, j2, i7);
                                                i12 = zzc4;
                                                if (i12 != i32) {
                                                }
                                            }
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case 60:
                                            zzkxVar2 = this;
                                            i35 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            if (i49 == 2) {
                                                Object zza8 = zzkxVar2.zza((zzkx<T>) t2, i7, i35);
                                                i12 = zzhw.zza(zza8, zzkxVar2.zze(i35), bArr, i32, i2, zzhvVar);
                                                zzkxVar2.zza((zzkx<T>) t2, i7, i35, zza8);
                                                i33 = i35;
                                                i7 = i7;
                                                zzkxVar2 = zzkxVar2;
                                                if (i12 != i32) {
                                                }
                                            }
                                            i33 = i35;
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                            zzkxVar2 = this;
                                            i35 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            if (i49 == 2) {
                                                i12 = zzhw.zza(bArr2, i32, zzhvVar2);
                                                unsafe5.putObject(t2, j, zzhvVar2.zzc);
                                                unsafe5.putInt(t2, j2, i7);
                                                i33 = i35;
                                                if (i12 != i32) {
                                                }
                                            }
                                            i33 = i35;
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                            zzkxVar2 = this;
                                            i35 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            i7 = i48;
                                            i32 = i62;
                                            i36 = i63;
                                            if (i49 == 0) {
                                                i12 = zzhw.zzc(bArr2, i32, zzhvVar2);
                                                int i66 = zzhvVar2.zza;
                                                zzjo zzd4 = zzkxVar2.zzd(i35);
                                                if (zzd4 == null || zzd4.zza(i66)) {
                                                    i8 = i36;
                                                    unsafe5.putObject(t2, j, Integer.valueOf(i66));
                                                    unsafe5.putInt(t2, j2, i7);
                                                } else {
                                                    i8 = i36;
                                                    zze(t).zza(i8, Long.valueOf(i66));
                                                }
                                                i33 = i35;
                                                if (i12 != i32) {
                                                }
                                            }
                                            i8 = i36;
                                            i33 = i35;
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                            zzkxVar2 = this;
                                            i35 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            i7 = i48;
                                            i32 = i62;
                                            i36 = i63;
                                            if (i49 == 0) {
                                                bArr2 = bArr;
                                                i12 = zzhw.zzc(bArr2, i32, zzhvVar2);
                                                unsafe5.putObject(t2, j, Integer.valueOf(zzio.zze(zzhvVar2.zza)));
                                                unsafe5.putInt(t2, j2, i7);
                                                i8 = i36;
                                                i33 = i35;
                                                if (i12 != i32) {
                                                }
                                            }
                                            bArr2 = bArr;
                                            i8 = i36;
                                            i33 = i35;
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                            zzkxVar2 = this;
                                            i35 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            i7 = i48;
                                            i32 = i62;
                                            i36 = i63;
                                            if (i49 == 0) {
                                                i12 = zzhw.zzd(bArr3, i32, zzhvVar2);
                                                unsafe5.putObject(t2, j, Long.valueOf(zzio.zza(zzhvVar2.zzb)));
                                                unsafe5.putInt(t2, j2, i7);
                                                bArr2 = bArr;
                                                i8 = i36;
                                                i33 = i35;
                                                if (i12 != i32) {
                                                }
                                            }
                                            bArr2 = bArr;
                                            i8 = i36;
                                            i33 = i35;
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                        case 68:
                                            if (i49 == 3) {
                                                zzkxVar2 = this;
                                                i7 = i48;
                                                Object zza9 = zzkxVar2.zza((zzkx<T>) t2, i7, i61);
                                                i32 = i62;
                                                i36 = i63;
                                                i35 = i61;
                                                int zza10 = zzhw.zza(zza9, zzkxVar2.zze(i61), bArr, i62, i2, (i63 & (-8)) | 4, zzhvVar);
                                                zzkxVar2.zza((zzkx<T>) t2, i7, i35, zza9);
                                                zzhvVar2 = zzhvVar5;
                                                i12 = zza10;
                                                bArr2 = bArr3;
                                                i8 = i36;
                                                i33 = i35;
                                                if (i12 != i32) {
                                                }
                                            } else {
                                                i7 = i48;
                                                i32 = i62;
                                                zzkxVar2 = this;
                                                i33 = i61;
                                                zzhvVar2 = zzhvVar5;
                                                bArr2 = bArr3;
                                                i8 = i63;
                                                i12 = i32;
                                                if (i12 != i32) {
                                                }
                                            }
                                            break;
                                        default:
                                            zzkxVar2 = this;
                                            i7 = i48;
                                            i32 = i62;
                                            i8 = i63;
                                            i33 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            i12 = i32;
                                            if (i12 != i32) {
                                            }
                                            break;
                                    }
                                } else if (i49 == 2) {
                                    Unsafe unsafe6 = zzb;
                                    Object zzf = zzkxVar4.zzf(i61);
                                    t2 = t;
                                    Object object = unsafe6.getObject(t2, j);
                                    if (zzkxVar4.zzr.zzf(object)) {
                                        Object zzb2 = zzkxVar4.zzr.zzb(zzf);
                                        zzkxVar4.zzr.zza(zzb2, object);
                                        unsafe6.putObject(t2, j, zzb2);
                                        object = zzb2;
                                    }
                                    zzkk<?, ?> zza11 = zzkxVar4.zzr.zza(zzf);
                                    Map<?, ?> zze = zzkxVar4.zzr.zze(object);
                                    int zzc5 = zzhw.zzc(bArr3, i62, zzhvVar5);
                                    int i67 = zzhvVar5.zza;
                                    if (i67 >= 0 && i67 <= i2 - zzc5) {
                                        int i68 = zzc5 + i67;
                                        Object obj3 = zza11.zzb;
                                        Object obj4 = zza11.zzd;
                                        while (zzc5 < i68) {
                                            int i69 = zzc5 + 1;
                                            byte b2 = bArr3[zzc5];
                                            if (b2 < 0) {
                                                i69 = zzhw.zza(b2, bArr3, i69, zzhvVar5);
                                                b2 = zzhvVar5.zza;
                                            }
                                            int i70 = b2 >>> 3;
                                            Object obj5 = obj4;
                                            int i71 = b2 & 7;
                                            int i72 = i68;
                                            if (i70 == 1) {
                                                i37 = i63;
                                                i38 = i72;
                                                obj = obj3;
                                                if (i71 == zza11.zza.zza()) {
                                                    zzc5 = zza(bArr, i69, i2, zza11.zza, (Class<?>) null, zzhvVar);
                                                    obj3 = zzhvVar5.zzc;
                                                    i68 = i38;
                                                    obj4 = obj5;
                                                    i63 = i37;
                                                }
                                            } else if (i70 == 2) {
                                                if (i71 == zza11.zzc.zza()) {
                                                    i37 = i63;
                                                    obj = obj3;
                                                    i38 = i72;
                                                    zzc5 = zza(bArr, i69, i2, zza11.zzc, zza11.zzd.getClass(), zzhvVar);
                                                    obj4 = zzhvVar5.zzc;
                                                    i68 = i38;
                                                    obj3 = obj;
                                                    i63 = i37;
                                                } else {
                                                    i37 = i63;
                                                    i38 = i72;
                                                    obj = obj3;
                                                }
                                            } else {
                                                obj2 = obj5;
                                                i37 = i63;
                                                i38 = i72;
                                                obj = obj3;
                                                zzc5 = zzhw.zza(b2, bArr3, i69, i2, zzhvVar5);
                                                obj4 = obj2;
                                                i68 = i38;
                                                obj3 = obj;
                                                i63 = i37;
                                            }
                                            obj2 = obj5;
                                            zzc5 = zzhw.zza(b2, bArr3, i69, i2, zzhvVar5);
                                            obj4 = obj2;
                                            i68 = i38;
                                            obj3 = obj;
                                            i63 = i37;
                                        }
                                        Object obj6 = obj4;
                                        int i73 = i68;
                                        int i74 = i63;
                                        Object obj7 = obj3;
                                        if (zzc5 != i73) {
                                            throw zzjs.zzg();
                                        }
                                        zze.put(obj7, obj6);
                                        if (i73 == i62) {
                                            zzkxVar2 = this;
                                            i11 = i73;
                                            i43 = i61;
                                            zzhvVar2 = zzhvVar5;
                                            bArr2 = bArr3;
                                            i7 = i48;
                                            i8 = i74;
                                            i4 = i3;
                                        } else {
                                            i40 = i3;
                                            i41 = i73;
                                            i39 = i2;
                                            i43 = i61;
                                            zzhvVar4 = zzhvVar5;
                                            i42 = i48;
                                            i45 = i9;
                                            i44 = i74;
                                            i46 = i10;
                                            unsafe3 = unsafe;
                                            zzkxVar4 = this;
                                        }
                                    }
                                } else {
                                    i24 = i63;
                                    t2 = t;
                                    zzkxVar2 = this;
                                    i4 = i3;
                                    i11 = i62;
                                    i43 = i61;
                                    zzhvVar2 = zzhvVar5;
                                    bArr2 = bArr3;
                                    i7 = i48;
                                    i8 = i24;
                                }
                            } else {
                                long j3 = i51;
                                Unsafe unsafe7 = zzb;
                                zzjt zzjtVar = (zzjt) unsafe7.getObject(t2, j);
                                if (!zzjtVar.zzc()) {
                                    int size = zzjtVar.size();
                                    zzjtVar = zzjtVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe7.putObject(t2, j, zzjtVar);
                                }
                                zzjt zzjtVar2 = zzjtVar;
                                switch (i52) {
                                    case 18:
                                    case 35:
                                        i25 = i2;
                                        i26 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zziv zzivVar = (zziv) zzjtVar2;
                                            zzc = zzhw.zzc(bArr3, i62, zzhvVar5);
                                            int i75 = zzhvVar5.zza + zzc;
                                            while (zzc < i75) {
                                                zzivVar.zza(zzhw.zza(bArr3, zzc));
                                                zzc += 8;
                                            }
                                            if (zzc != i75) {
                                                throw zzjs.zzh();
                                            }
                                            i41 = zzc;
                                            if (i41 == i62) {
                                                i40 = i3;
                                                i39 = i25;
                                                i44 = i26;
                                                i43 = i61;
                                                zzhvVar4 = zzhvVar5;
                                                i42 = i48;
                                                i45 = i9;
                                                i46 = i10;
                                                unsafe3 = unsafe;
                                                t2 = t;
                                                break;
                                            } else {
                                                t2 = t;
                                                zzkxVar2 = zzkxVar4;
                                                i11 = i41;
                                                i8 = i26;
                                                i43 = i61;
                                                zzhvVar2 = zzhvVar5;
                                                bArr2 = bArr3;
                                                i7 = i48;
                                                i4 = i3;
                                                break;
                                            }
                                        } else {
                                            if (i49 == 1) {
                                                zziv zzivVar2 = (zziv) zzjtVar2;
                                                zzivVar2.zza(zzhw.zza(bArr3, i62));
                                                i27 = i62 + 8;
                                                while (i27 < i25) {
                                                    int zzc6 = zzhw.zzc(bArr3, i27, zzhvVar5);
                                                    if (i26 == zzhvVar5.zza) {
                                                        zzivVar2.zza(zzhw.zza(bArr3, zzc6));
                                                        i27 = zzc6 + 8;
                                                    } else {
                                                        i41 = i27;
                                                        if (i41 == i62) {
                                                        }
                                                    }
                                                }
                                                i41 = i27;
                                                if (i41 == i62) {
                                                }
                                            }
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                    case 19:
                                    case 36:
                                        i25 = i2;
                                        i26 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zzjj zzjjVar = (zzjj) zzjtVar2;
                                            zzc = zzhw.zzc(bArr3, i62, zzhvVar5);
                                            int i76 = zzhvVar5.zza + zzc;
                                            while (zzc < i76) {
                                                zzjjVar.zza(zzhw.zzb(bArr3, zzc));
                                                zzc += 4;
                                            }
                                            if (zzc != i76) {
                                                throw zzjs.zzh();
                                            }
                                            i41 = zzc;
                                            if (i41 == i62) {
                                            }
                                        } else {
                                            if (i49 == 5) {
                                                zzjj zzjjVar2 = (zzjj) zzjtVar2;
                                                zzjjVar2.zza(zzhw.zzb(bArr3, i62));
                                                i27 = i62 + 4;
                                                while (i27 < i25) {
                                                    int zzc7 = zzhw.zzc(bArr3, i27, zzhvVar5);
                                                    if (i26 == zzhvVar5.zza) {
                                                        zzjjVar2.zza(zzhw.zzb(bArr3, zzc7));
                                                        i27 = zzc7 + 4;
                                                    } else {
                                                        i41 = i27;
                                                        if (i41 == i62) {
                                                        }
                                                    }
                                                }
                                                i41 = i27;
                                                if (i41 == i62) {
                                                }
                                            }
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i25 = i2;
                                        i26 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zzke zzkeVar = (zzke) zzjtVar2;
                                            zzc = zzhw.zzc(bArr3, i62, zzhvVar5);
                                            int i77 = zzhvVar5.zza + zzc;
                                            while (zzc < i77) {
                                                zzc = zzhw.zzd(bArr3, zzc, zzhvVar5);
                                                zzkeVar.zza(zzhvVar5.zzb);
                                            }
                                            if (zzc != i77) {
                                                throw zzjs.zzh();
                                            }
                                        } else {
                                            if (i49 == 0) {
                                                zzke zzkeVar2 = (zzke) zzjtVar2;
                                                zzc = zzhw.zzd(bArr3, i62, zzhvVar5);
                                                zzkeVar2.zza(zzhvVar5.zzb);
                                                while (zzc < i25) {
                                                    int zzc8 = zzhw.zzc(bArr3, zzc, zzhvVar5);
                                                    if (i26 == zzhvVar5.zza) {
                                                        zzc = zzhw.zzd(bArr3, zzc8, zzhvVar5);
                                                        zzkeVar2.zza(zzhvVar5.zzb);
                                                    }
                                                }
                                            }
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        i41 = zzc;
                                        if (i41 == i62) {
                                        }
                                        break;
                                    case 22:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                    case 39:
                                    case 43:
                                        i25 = i2;
                                        i28 = i62;
                                        i29 = i61;
                                        i30 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zza3 = zzhw.zza(bArr3, i28, (zzjt<?>) zzjtVar2, zzhvVar5);
                                            i61 = i29;
                                            i41 = zza3;
                                            i62 = i28;
                                            i26 = i30;
                                            if (i41 == i62) {
                                            }
                                        } else {
                                            if (i49 == 0) {
                                                i61 = i29;
                                                i62 = i28;
                                                i26 = i30;
                                                zzc = zzhw.zza(i30, bArr, i28, i2, (zzjt<?>) zzjtVar2, zzhvVar);
                                                i41 = zzc;
                                                if (i41 == i62) {
                                                }
                                            }
                                            i61 = i29;
                                            i62 = i28;
                                            i26 = i30;
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i25 = i2;
                                        i28 = i62;
                                        i29 = i61;
                                        i30 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zzke zzkeVar3 = (zzke) zzjtVar2;
                                            zza3 = zzhw.zzc(bArr3, i28, zzhvVar5);
                                            int i78 = zzhvVar5.zza + zza3;
                                            while (zza3 < i78) {
                                                zzkeVar3.zza(zzhw.zzd(bArr3, zza3));
                                                zza3 += 8;
                                            }
                                            if (zza3 != i78) {
                                                throw zzjs.zzh();
                                            }
                                            i61 = i29;
                                            i41 = zza3;
                                            i62 = i28;
                                            i26 = i30;
                                            if (i41 == i62) {
                                            }
                                        } else {
                                            if (i49 == 1) {
                                                zzke zzkeVar4 = (zzke) zzjtVar2;
                                                zzkeVar4.zza(zzhw.zzd(bArr3, i28));
                                                i27 = i28 + 8;
                                                while (i27 < i25) {
                                                    int zzc9 = zzhw.zzc(bArr3, i27, zzhvVar5);
                                                    if (i30 == zzhvVar5.zza) {
                                                        zzkeVar4.zza(zzhw.zzd(bArr3, zzc9));
                                                        i27 = zzc9 + 8;
                                                    } else {
                                                        i61 = i29;
                                                        i62 = i28;
                                                        i26 = i30;
                                                        i41 = i27;
                                                        if (i41 == i62) {
                                                        }
                                                    }
                                                }
                                                i61 = i29;
                                                i62 = i28;
                                                i26 = i30;
                                                i41 = i27;
                                                if (i41 == i62) {
                                                }
                                            }
                                            i61 = i29;
                                            i62 = i28;
                                            i26 = i30;
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        break;
                                    case 24:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                    case 41:
                                    case 45:
                                        i25 = i2;
                                        i28 = i62;
                                        i29 = i61;
                                        i30 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zzjn zzjnVar = (zzjn) zzjtVar2;
                                            zza3 = zzhw.zzc(bArr3, i28, zzhvVar5);
                                            int i79 = zzhvVar5.zza + zza3;
                                            while (zza3 < i79) {
                                                zzjnVar.zzd(zzhw.zzc(bArr3, zza3));
                                                zza3 += 4;
                                            }
                                            if (zza3 != i79) {
                                                throw zzjs.zzh();
                                            }
                                            i61 = i29;
                                            i41 = zza3;
                                            i62 = i28;
                                            i26 = i30;
                                            if (i41 == i62) {
                                            }
                                        } else {
                                            if (i49 == 5) {
                                                zzjn zzjnVar2 = (zzjn) zzjtVar2;
                                                zzjnVar2.zzd(zzhw.zzc(bArr3, i28));
                                                i27 = i28 + 4;
                                                while (i27 < i25) {
                                                    int zzc10 = zzhw.zzc(bArr3, i27, zzhvVar5);
                                                    if (i30 == zzhvVar5.zza) {
                                                        zzjnVar2.zzd(zzhw.zzc(bArr3, zzc10));
                                                        i27 = zzc10 + 4;
                                                    } else {
                                                        i61 = i29;
                                                        i62 = i28;
                                                        i26 = i30;
                                                        i41 = i27;
                                                        if (i41 == i62) {
                                                        }
                                                    }
                                                }
                                                i61 = i29;
                                                i62 = i28;
                                                i26 = i30;
                                                i41 = i27;
                                                if (i41 == i62) {
                                                }
                                            }
                                            i61 = i29;
                                            i62 = i28;
                                            i26 = i30;
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i25 = i2;
                                        i28 = i62;
                                        i29 = i61;
                                        i30 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zzhy zzhyVar = (zzhy) zzjtVar2;
                                            zza3 = zzhw.zzc(bArr3, i28, zzhvVar5);
                                            int i80 = zzhvVar5.zza + zza3;
                                            while (zza3 < i80) {
                                                zza3 = zzhw.zzd(bArr3, zza3, zzhvVar5);
                                                zzhyVar.zza(zzhvVar5.zzb != 0);
                                            }
                                            if (zza3 != i80) {
                                                throw zzjs.zzh();
                                            }
                                        } else {
                                            if (i49 == 0) {
                                                zzhy zzhyVar2 = (zzhy) zzjtVar2;
                                                zza3 = zzhw.zzd(bArr3, i28, zzhvVar5);
                                                zzhyVar2.zza(zzhvVar5.zzb != 0);
                                                while (zza3 < i25) {
                                                    int zzc11 = zzhw.zzc(bArr3, zza3, zzhvVar5);
                                                    if (i30 == zzhvVar5.zza) {
                                                        zza3 = zzhw.zzd(bArr3, zzc11, zzhvVar5);
                                                        zzhyVar2.zza(zzhvVar5.zzb != 0);
                                                    }
                                                }
                                            }
                                            i61 = i29;
                                            i62 = i28;
                                            i26 = i30;
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        i61 = i29;
                                        i41 = zza3;
                                        i62 = i28;
                                        i26 = i30;
                                        if (i41 == i62) {
                                        }
                                        break;
                                    case 26:
                                        i25 = i2;
                                        i28 = i62;
                                        i29 = i61;
                                        i30 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            if ((j3 & 536870912) == 0) {
                                                zza3 = zzhw.zzc(bArr3, i28, zzhvVar5);
                                                int i81 = zzhvVar5.zza;
                                                if (i81 < 0) {
                                                    throw zzjs.zzf();
                                                }
                                                if (i81 == 0) {
                                                    zzjtVar2.add("");
                                                } else {
                                                    zzjtVar2.add(new String(bArr3, zza3, i81, zzjm.zza));
                                                    zza3 += i81;
                                                }
                                                while (zza3 < i25) {
                                                    int zzc12 = zzhw.zzc(bArr3, zza3, zzhvVar5);
                                                    if (i30 == zzhvVar5.zza) {
                                                        zza3 = zzhw.zzc(bArr3, zzc12, zzhvVar5);
                                                        int i82 = zzhvVar5.zza;
                                                        if (i82 < 0) {
                                                            throw zzjs.zzf();
                                                        }
                                                        if (i82 == 0) {
                                                            zzjtVar2.add("");
                                                        } else {
                                                            zzjtVar2.add(new String(bArr3, zza3, i82, zzjm.zza));
                                                            zza3 += i82;
                                                        }
                                                    }
                                                }
                                            } else {
                                                zza3 = zzhw.zzc(bArr3, i28, zzhvVar5);
                                                int i83 = zzhvVar5.zza;
                                                if (i83 < 0) {
                                                    throw zzjs.zzf();
                                                }
                                                if (i83 == 0) {
                                                    zzjtVar2.add("");
                                                } else {
                                                    int i84 = zza3 + i83;
                                                    if (!zzmk.zzc(bArr3, zza3, i84)) {
                                                        throw zzjs.zzd();
                                                    }
                                                    zzjtVar2.add(new String(bArr3, zza3, i83, zzjm.zza));
                                                    zza3 = i84;
                                                }
                                                while (zza3 < i25) {
                                                    int zzc13 = zzhw.zzc(bArr3, zza3, zzhvVar5);
                                                    if (i30 == zzhvVar5.zza) {
                                                        zza3 = zzhw.zzc(bArr3, zzc13, zzhvVar5);
                                                        int i85 = zzhvVar5.zza;
                                                        if (i85 < 0) {
                                                            throw zzjs.zzf();
                                                        }
                                                        if (i85 == 0) {
                                                            zzjtVar2.add("");
                                                        } else {
                                                            int i86 = zza3 + i85;
                                                            if (!zzmk.zzc(bArr3, zza3, i86)) {
                                                                throw zzjs.zzd();
                                                            }
                                                            zzjtVar2.add(new String(bArr3, zza3, i85, zzjm.zza));
                                                            zza3 = i86;
                                                        }
                                                    }
                                                }
                                            }
                                            i61 = i29;
                                            i41 = zza3;
                                            i62 = i28;
                                            i26 = i30;
                                            if (i41 == i62) {
                                            }
                                        }
                                        i61 = i29;
                                        i62 = i28;
                                        i26 = i30;
                                        i41 = i62;
                                        if (i41 == i62) {
                                        }
                                        break;
                                    case 27:
                                        i25 = i2;
                                        i31 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            i28 = i62;
                                            i30 = i31;
                                            int zza12 = zzhw.zza((zzll<?>) zzkxVar4.zze(i61), i31, bArr, i28, i2, (zzjt<?>) zzjtVar2, zzhvVar);
                                            i61 = i61;
                                            zzhvVar5 = zzhvVar5;
                                            i41 = zza12;
                                            i62 = i28;
                                            i26 = i30;
                                            if (i41 == i62) {
                                            }
                                        }
                                        i26 = i31;
                                        i41 = i62;
                                        if (i41 == i62) {
                                        }
                                        break;
                                    case 28:
                                        i25 = i2;
                                        i31 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zzc2 = zzhw.zzc(bArr3, i62, zzhvVar5);
                                            int i87 = zzhvVar5.zza;
                                            if (i87 < 0) {
                                                throw zzjs.zzf();
                                            }
                                            if (i87 > bArr3.length - zzc2) {
                                                throw zzjs.zzh();
                                            }
                                            if (i87 == 0) {
                                                zzjtVar2.add(zzia.zza);
                                            } else {
                                                zzjtVar2.add(zzia.zza(bArr3, zzc2, i87));
                                                zzc2 += i87;
                                            }
                                            while (zzc2 < i25) {
                                                int zzc14 = zzhw.zzc(bArr3, zzc2, zzhvVar5);
                                                if (i31 == zzhvVar5.zza) {
                                                    zzc2 = zzhw.zzc(bArr3, zzc14, zzhvVar5);
                                                    int i88 = zzhvVar5.zza;
                                                    if (i88 < 0) {
                                                        throw zzjs.zzf();
                                                    }
                                                    if (i88 > bArr3.length - zzc2) {
                                                        throw zzjs.zzh();
                                                    }
                                                    if (i88 == 0) {
                                                        zzjtVar2.add(zzia.zza);
                                                    } else {
                                                        zzjtVar2.add(zzia.zza(bArr3, zzc2, i88));
                                                        zzc2 += i88;
                                                    }
                                                } else {
                                                    i41 = zzc2;
                                                    i26 = i31;
                                                    if (i41 == i62) {
                                                    }
                                                }
                                            }
                                            i41 = zzc2;
                                            i26 = i31;
                                            if (i41 == i62) {
                                            }
                                        }
                                        i26 = i31;
                                        i41 = i62;
                                        if (i41 == i62) {
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i25 = i2;
                                        i31 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zza4 = zzhw.zza(bArr3, i62, (zzjt<?>) zzjtVar2, zzhvVar5);
                                        } else {
                                            if (i49 == 0) {
                                                zza4 = zzhw.zza(i31, bArr, i62, i2, (zzjt<?>) zzjtVar2, zzhvVar);
                                            }
                                            i26 = i31;
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        i41 = zza4;
                                        zzln.zza(t, i48, zzjtVar2, zzkxVar4.zzd(i61), null, zzkxVar4.zzp);
                                        i26 = i31;
                                        if (i41 == i62) {
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i25 = i2;
                                        i31 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zzjn zzjnVar3 = (zzjn) zzjtVar2;
                                            zzc2 = zzhw.zzc(bArr3, i62, zzhvVar5);
                                            int i89 = zzhvVar5.zza + zzc2;
                                            while (zzc2 < i89) {
                                                zzc2 = zzhw.zzc(bArr3, zzc2, zzhvVar5);
                                                zzjnVar3.zzd(zzio.zze(zzhvVar5.zza));
                                            }
                                            if (zzc2 != i89) {
                                                throw zzjs.zzh();
                                            }
                                        } else {
                                            if (i49 == 0) {
                                                zzjn zzjnVar4 = (zzjn) zzjtVar2;
                                                zzc2 = zzhw.zzc(bArr3, i62, zzhvVar5);
                                                zzjnVar4.zzd(zzio.zze(zzhvVar5.zza));
                                                while (zzc2 < i25) {
                                                    int zzc15 = zzhw.zzc(bArr3, zzc2, zzhvVar5);
                                                    if (i31 == zzhvVar5.zza) {
                                                        zzc2 = zzhw.zzc(bArr3, zzc15, zzhvVar5);
                                                        zzjnVar4.zzd(zzio.zze(zzhvVar5.zza));
                                                    }
                                                }
                                            }
                                            i26 = i31;
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        i41 = zzc2;
                                        i26 = i31;
                                        if (i41 == i62) {
                                        }
                                        break;
                                    case 34:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                                        i25 = i2;
                                        i31 = i54;
                                        unsafe = unsafe4;
                                        if (i49 == 2) {
                                            zzke zzkeVar5 = (zzke) zzjtVar2;
                                            zzc2 = zzhw.zzc(bArr3, i62, zzhvVar5);
                                            int i90 = zzhvVar5.zza + zzc2;
                                            while (zzc2 < i90) {
                                                zzc2 = zzhw.zzd(bArr3, zzc2, zzhvVar5);
                                                zzkeVar5.zza(zzio.zza(zzhvVar5.zzb));
                                            }
                                            if (zzc2 != i90) {
                                                throw zzjs.zzh();
                                            }
                                        } else {
                                            if (i49 == 0) {
                                                zzke zzkeVar6 = (zzke) zzjtVar2;
                                                zzc2 = zzhw.zzd(bArr3, i62, zzhvVar5);
                                                zzkeVar6.zza(zzio.zza(zzhvVar5.zzb));
                                                while (zzc2 < i25) {
                                                    int zzc16 = zzhw.zzc(bArr3, zzc2, zzhvVar5);
                                                    if (i31 == zzhvVar5.zza) {
                                                        zzc2 = zzhw.zzd(bArr3, zzc16, zzhvVar5);
                                                        zzkeVar6.zza(zzio.zza(zzhvVar5.zzb));
                                                    }
                                                }
                                            }
                                            i26 = i31;
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        i41 = zzc2;
                                        i26 = i31;
                                        if (i41 == i62) {
                                        }
                                        break;
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                        if (i49 == 3) {
                                            zzll zze2 = zzkxVar4.zze(i61);
                                            i31 = i54;
                                            int i91 = (i31 & (-8)) | 4;
                                            unsafe = unsafe4;
                                            i25 = i2;
                                            zzc2 = zzhw.zza(zze2, bArr, i62, i2, i91, zzhvVar);
                                            zzjtVar2.add(zzhvVar5.zzc);
                                            while (zzc2 < i25) {
                                                int zzc17 = zzhw.zzc(bArr3, zzc2, zzhvVar5);
                                                if (i31 == zzhvVar5.zza) {
                                                    zzc2 = zzhw.zza(zze2, bArr, zzc17, i2, i91, zzhvVar);
                                                    zzjtVar2.add(zzhvVar5.zzc);
                                                } else {
                                                    i41 = zzc2;
                                                    i26 = i31;
                                                    if (i41 == i62) {
                                                    }
                                                }
                                            }
                                            i41 = zzc2;
                                            i26 = i31;
                                            if (i41 == i62) {
                                            }
                                        } else {
                                            i25 = i2;
                                            unsafe = unsafe4;
                                            i26 = i54;
                                            i41 = i62;
                                            if (i41 == i62) {
                                            }
                                        }
                                        break;
                                    default:
                                        i25 = i2;
                                        i26 = i54;
                                        unsafe = unsafe4;
                                        i41 = i62;
                                        if (i41 == i62) {
                                        }
                                        break;
                                }
                            }
                        } else if (i49 == 2) {
                            zzjt zzjtVar3 = (zzjt) unsafe4.getObject(t2, j);
                            if (!zzjtVar3.zzc()) {
                                int size2 = zzjtVar3.size();
                                zzjtVar3 = zzjtVar3.zza(size2 == 0 ? 10 : size2 << 1);
                                unsafe4.putObject(t2, j, zzjtVar3);
                            }
                            unsafe3 = unsafe4;
                            i41 = zzhw.zza((zzll<?>) zzkxVar4.zze(i61), i54, bArr, i62, i2, (zzjt<?>) zzjtVar3, zzhvVar);
                            i39 = i2;
                            i43 = i61;
                            i42 = i48;
                            i44 = i54;
                            i45 = i9;
                            i46 = i10;
                            zzhvVar4 = zzhvVar5;
                        } else {
                            unsafe = unsafe4;
                            i24 = i54;
                            zzkxVar2 = this;
                            i4 = i3;
                            i11 = i62;
                            i43 = i61;
                            zzhvVar2 = zzhvVar5;
                            bArr2 = bArr3;
                            i7 = i48;
                            i8 = i24;
                        }
                        if (i8 == i4 || i4 == 0) {
                            if (!zzkxVar2.zzh && zzhvVar2.zzd != zzix.zza) {
                                if (zzhvVar2.zzd.zza(zzkxVar2.zzg, i7) == null) {
                                    i13 = i7;
                                    zzkxVar3 = zzkxVar2;
                                    i12 = zzhw.zza(i8, bArr, i11, i2, zze(t), zzhvVar);
                                } else {
                                    zzjk.zzd zzdVar = (zzjk.zzd) t2;
                                    zzdVar.zza();
                                    zzjd<zzjk.zzc> zzjdVar = zzdVar.zzc;
                                    throw new NoSuchMethodError();
                                }
                            } else {
                                i13 = i7;
                                zzkxVar3 = zzkxVar2;
                                i12 = zzhw.zza(i8, bArr, i11, i2, zze(t), zzhvVar);
                            }
                            i39 = i2;
                            i40 = i4;
                            zzkxVar4 = zzkxVar3;
                            i42 = i13;
                            zzhvVar4 = zzhvVar2;
                            bArr3 = bArr2;
                            i45 = i9;
                            i46 = i10;
                            unsafe3 = unsafe;
                            i44 = i8;
                            i41 = i12;
                        } else {
                            zzkxVar = zzkxVar2;
                            i44 = i8;
                            i45 = i9;
                            i46 = i10;
                            i5 = 1048575;
                            i41 = i11;
                        }
                    }
                }
                zzkx<T> zzkxVar5 = zzkxVar4;
                i4 = i40;
                zzkxVar2 = zzkxVar5;
                if (i8 == i4) {
                }
                if (!zzkxVar2.zzh) {
                }
                i13 = i7;
                zzkxVar3 = zzkxVar2;
                i12 = zzhw.zza(i8, bArr, i11, i2, zze(t), zzhvVar);
                i39 = i2;
                i40 = i4;
                zzkxVar4 = zzkxVar3;
                i42 = i13;
                zzhvVar4 = zzhvVar2;
                bArr3 = bArr2;
                i45 = i9;
                i46 = i10;
                unsafe3 = unsafe;
                i44 = i8;
                i41 = i12;
            } else {
                unsafe = unsafe3;
                zzkxVar = zzkxVar4;
                i4 = i40;
                i5 = 1048575;
            }
        }
    }

    private final int zza(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zza(i, 0);
    }

    private final int zzb(int i) {
        return this.zzc[i + 2];
    }

    private final int zza(int i, int i2) {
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

    private final int zzc(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzd(T t, long j) {
        return ((Long) zzmg.zze(t, j)).longValue();
    }

    private final zzjo zzd(int i) {
        return (zzjo) this.zzd[((i / 3) << 1) + 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <T> zzkx<T> zza(Class<T> cls, zzkr zzkrVar, zzlb zzlbVar, zzkd zzkdVar, zzmf<?, ?> zzmfVar, zziz<?> zzizVar, zzkm zzkmVar) {
        int i;
        int charAt;
        int charAt2;
        int i2;
        int i3;
        int[] iArr;
        int i4;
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
        zzlj zzljVar;
        String str;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Field zza2;
        int i24;
        char charAt11;
        int i25;
        int i26;
        Object obj;
        Field zza3;
        Object obj2;
        Field zza4;
        int i27;
        char charAt12;
        int i28;
        char charAt13;
        int i29;
        char charAt14;
        int i30;
        char charAt15;
        if (zzkrVar instanceof zzlj) {
            zzlj zzljVar2 = (zzlj) zzkrVar;
            String zzd = zzljVar2.zzd();
            int length = zzd.length();
            char c = 55296;
            if (zzd.charAt(0) >= 55296) {
                int i31 = 1;
                while (true) {
                    i = i31 + 1;
                    if (zzd.charAt(i31) < 55296) {
                        break;
                    }
                    i31 = i;
                }
            } else {
                i = 1;
            }
            int i32 = i + 1;
            int charAt16 = zzd.charAt(i);
            if (charAt16 >= 55296) {
                int i33 = charAt16 & 8191;
                int i34 = 13;
                while (true) {
                    i30 = i32 + 1;
                    charAt15 = zzd.charAt(i32);
                    if (charAt15 < 55296) {
                        break;
                    }
                    i33 |= (charAt15 & 8191) << i34;
                    i34 += 13;
                    i32 = i30;
                }
                charAt16 = i33 | (charAt15 << i34);
                i32 = i30;
            }
            if (charAt16 == 0) {
                iArr = zza;
                i3 = 0;
                charAt = 0;
                charAt2 = 0;
                i5 = 0;
                i6 = 0;
                i2 = 0;
                i4 = 0;
            } else {
                int i35 = i32 + 1;
                int charAt17 = zzd.charAt(i32);
                if (charAt17 >= 55296) {
                    int i36 = charAt17 & 8191;
                    int i37 = 13;
                    while (true) {
                        i14 = i35 + 1;
                        charAt10 = zzd.charAt(i35);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i36 |= (charAt10 & 8191) << i37;
                        i37 += 13;
                        i35 = i14;
                    }
                    charAt17 = i36 | (charAt10 << i37);
                    i35 = i14;
                }
                int i38 = i35 + 1;
                int charAt18 = zzd.charAt(i35);
                if (charAt18 >= 55296) {
                    int i39 = charAt18 & 8191;
                    int i40 = 13;
                    while (true) {
                        i13 = i38 + 1;
                        charAt9 = zzd.charAt(i38);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i39 |= (charAt9 & 8191) << i40;
                        i40 += 13;
                        i38 = i13;
                    }
                    charAt18 = i39 | (charAt9 << i40);
                    i38 = i13;
                }
                int i41 = i38 + 1;
                int charAt19 = zzd.charAt(i38);
                if (charAt19 >= 55296) {
                    int i42 = charAt19 & 8191;
                    int i43 = 13;
                    while (true) {
                        i12 = i41 + 1;
                        charAt8 = zzd.charAt(i41);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i42 |= (charAt8 & 8191) << i43;
                        i43 += 13;
                        i41 = i12;
                    }
                    charAt19 = i42 | (charAt8 << i43);
                    i41 = i12;
                }
                int i44 = i41 + 1;
                int charAt20 = zzd.charAt(i41);
                if (charAt20 >= 55296) {
                    int i45 = charAt20 & 8191;
                    int i46 = 13;
                    while (true) {
                        i11 = i44 + 1;
                        charAt7 = zzd.charAt(i44);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i45 |= (charAt7 & 8191) << i46;
                        i46 += 13;
                        i44 = i11;
                    }
                    charAt20 = i45 | (charAt7 << i46);
                    i44 = i11;
                }
                int i47 = i44 + 1;
                charAt = zzd.charAt(i44);
                if (charAt >= 55296) {
                    int i48 = charAt & 8191;
                    int i49 = 13;
                    while (true) {
                        i10 = i47 + 1;
                        charAt6 = zzd.charAt(i47);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i48 |= (charAt6 & 8191) << i49;
                        i49 += 13;
                        i47 = i10;
                    }
                    charAt = i48 | (charAt6 << i49);
                    i47 = i10;
                }
                int i50 = i47 + 1;
                charAt2 = zzd.charAt(i47);
                if (charAt2 >= 55296) {
                    int i51 = charAt2 & 8191;
                    int i52 = 13;
                    while (true) {
                        i9 = i50 + 1;
                        charAt5 = zzd.charAt(i50);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i51 |= (charAt5 & 8191) << i52;
                        i52 += 13;
                        i50 = i9;
                    }
                    charAt2 = i51 | (charAt5 << i52);
                    i50 = i9;
                }
                int i53 = i50 + 1;
                int charAt21 = zzd.charAt(i50);
                if (charAt21 >= 55296) {
                    int i54 = charAt21 & 8191;
                    int i55 = 13;
                    while (true) {
                        i8 = i53 + 1;
                        charAt4 = zzd.charAt(i53);
                        if (charAt4 < 55296) {
                            break;
                        }
                        i54 |= (charAt4 & 8191) << i55;
                        i55 += 13;
                        i53 = i8;
                    }
                    charAt21 = i54 | (charAt4 << i55);
                    i53 = i8;
                }
                int i56 = i53 + 1;
                int charAt22 = zzd.charAt(i53);
                if (charAt22 >= 55296) {
                    int i57 = charAt22 & 8191;
                    int i58 = 13;
                    while (true) {
                        i7 = i56 + 1;
                        charAt3 = zzd.charAt(i56);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i57 |= (charAt3 & 8191) << i58;
                        i58 += 13;
                        i56 = i7;
                    }
                    charAt22 = i57 | (charAt3 << i58);
                    i56 = i7;
                }
                i2 = (charAt17 << 1) + charAt18;
                i3 = charAt17;
                iArr = new int[charAt22 + charAt2 + charAt21];
                i4 = charAt22;
                i32 = i56;
                i5 = charAt19;
                i6 = charAt20;
            }
            Unsafe unsafe = zzb;
            Object[] zze = zzljVar2.zze();
            Class<?> cls2 = zzljVar2.zza().getClass();
            int[] iArr2 = new int[charAt * 3];
            Object[] objArr = new Object[charAt << 1];
            int i59 = i4 + charAt2;
            int i60 = i4;
            int i61 = i59;
            int i62 = 0;
            int i63 = 0;
            while (i32 < length) {
                int i64 = i32 + 1;
                int charAt23 = zzd.charAt(i32);
                if (charAt23 >= c) {
                    int i65 = charAt23 & 8191;
                    int i66 = i64;
                    int i67 = 13;
                    while (true) {
                        i29 = i66 + 1;
                        charAt14 = zzd.charAt(i66);
                        if (charAt14 < c) {
                            break;
                        }
                        i65 |= (charAt14 & 8191) << i67;
                        i67 += 13;
                        i66 = i29;
                    }
                    charAt23 = i65 | (charAt14 << i67);
                    i15 = i29;
                } else {
                    i15 = i64;
                }
                int i68 = i15 + 1;
                int charAt24 = zzd.charAt(i15);
                if (charAt24 >= c) {
                    int i69 = charAt24 & 8191;
                    int i70 = i68;
                    int i71 = 13;
                    while (true) {
                        i28 = i70 + 1;
                        charAt13 = zzd.charAt(i70);
                        if (charAt13 < c) {
                            break;
                        }
                        i69 |= (charAt13 & 8191) << i71;
                        i71 += 13;
                        i70 = i28;
                    }
                    charAt24 = i69 | (charAt13 << i71);
                    i16 = i28;
                } else {
                    i16 = i68;
                }
                int i72 = charAt24 & 255;
                int i73 = length;
                if ((charAt24 & 1024) != 0) {
                    iArr[i63] = i62;
                    i63++;
                }
                int i74 = i6;
                if (i72 >= 51) {
                    int i75 = i16 + 1;
                    int charAt25 = zzd.charAt(i16);
                    char c2 = 55296;
                    if (charAt25 >= 55296) {
                        int i76 = charAt25 & 8191;
                        int i77 = 13;
                        while (true) {
                            i27 = i75 + 1;
                            charAt12 = zzd.charAt(i75);
                            if (charAt12 < c2) {
                                break;
                            }
                            i76 |= (charAt12 & 8191) << i77;
                            i77 += 13;
                            i75 = i27;
                            c2 = 55296;
                        }
                        charAt25 = i76 | (charAt12 << i77);
                        i75 = i27;
                    }
                    int i78 = i72 - 51;
                    int i79 = i75;
                    if (i78 == 9 || i78 == 17) {
                        i26 = i2 + 1;
                        objArr[((i62 / 3) << 1) + 1] = zze[i2];
                    } else if (i78 == 12 && (zzljVar2.zzb().equals(zzle.PROTO2) || (charAt24 & 2048) != 0)) {
                        i26 = i2 + 1;
                        objArr[((i62 / 3) << 1) + 1] = zze[i2];
                    } else {
                        int i80 = charAt25 << 1;
                        obj = zze[i80];
                        if (!(obj instanceof Field)) {
                            zza3 = (Field) obj;
                        } else {
                            zza3 = zza(cls2, (String) obj);
                            zze[i80] = zza3;
                        }
                        i17 = i5;
                        i22 = (int) unsafe.objectFieldOffset(zza3);
                        int i81 = i80 + 1;
                        obj2 = zze[i81];
                        if (!(obj2 instanceof Field)) {
                            zza4 = (Field) obj2;
                        } else {
                            zza4 = zza(cls2, (String) obj2);
                            zze[i81] = zza4;
                        }
                        i20 = (int) unsafe.objectFieldOffset(zza4);
                        zzljVar = zzljVar2;
                        str = zzd;
                        i18 = i2;
                        i19 = i79;
                        i23 = 0;
                    }
                    i2 = i26;
                    int i802 = charAt25 << 1;
                    obj = zze[i802];
                    if (!(obj instanceof Field)) {
                    }
                    i17 = i5;
                    i22 = (int) unsafe.objectFieldOffset(zza3);
                    int i812 = i802 + 1;
                    obj2 = zze[i812];
                    if (!(obj2 instanceof Field)) {
                    }
                    i20 = (int) unsafe.objectFieldOffset(zza4);
                    zzljVar = zzljVar2;
                    str = zzd;
                    i18 = i2;
                    i19 = i79;
                    i23 = 0;
                } else {
                    i17 = i5;
                    int i82 = i2 + 1;
                    Field zza5 = zza(cls2, (String) zze[i2]);
                    if (i72 == 9 || i72 == 17) {
                        zzljVar = zzljVar2;
                        objArr[((i62 / 3) << 1) + 1] = zza5.getType();
                    } else {
                        if (i72 == 27 || i72 == 49) {
                            zzljVar = zzljVar2;
                            i25 = i2 + 2;
                            objArr[((i62 / 3) << 1) + 1] = zze[i82];
                        } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                            zzljVar = zzljVar2;
                            if (zzljVar2.zzb() == zzle.PROTO2 || (charAt24 & 2048) != 0) {
                                i25 = i2 + 2;
                                objArr[((i62 / 3) << 1) + 1] = zze[i82];
                            }
                        } else {
                            if (i72 == 50) {
                                int i83 = i60 + 1;
                                iArr[i60] = i62;
                                int i84 = (i62 / 3) << 1;
                                int i85 = i2 + 2;
                                objArr[i84] = zze[i82];
                                if ((charAt24 & 2048) != 0) {
                                    i82 = i2 + 3;
                                    objArr[i84 + 1] = zze[i85];
                                    zzljVar = zzljVar2;
                                    i60 = i83;
                                } else {
                                    i60 = i83;
                                    i82 = i85;
                                }
                            }
                            zzljVar = zzljVar2;
                        }
                        i82 = i25;
                    }
                    int objectFieldOffset = (int) unsafe.objectFieldOffset(zza5);
                    if ((charAt24 & 4096) == 0 || i72 > 17) {
                        str = zzd;
                        i18 = i82;
                        i19 = i16;
                        i20 = 1048575;
                        i21 = 0;
                    } else {
                        i19 = i16 + 1;
                        int charAt26 = zzd.charAt(i16);
                        if (charAt26 >= 55296) {
                            int i86 = charAt26 & 8191;
                            int i87 = 13;
                            while (true) {
                                i24 = i19 + 1;
                                charAt11 = zzd.charAt(i19);
                                if (charAt11 < 55296) {
                                    break;
                                }
                                i86 |= (charAt11 & 8191) << i87;
                                i87 += 13;
                                i19 = i24;
                            }
                            charAt26 = i86 | (charAt11 << i87);
                            i19 = i24;
                        }
                        int i88 = (i3 << 1) + (charAt26 / 32);
                        Object obj3 = zze[i88];
                        str = zzd;
                        if (obj3 instanceof Field) {
                            zza2 = (Field) obj3;
                        } else {
                            zza2 = zza(cls2, (String) obj3);
                            zze[i88] = zza2;
                        }
                        i18 = i82;
                        i20 = (int) unsafe.objectFieldOffset(zza2);
                        i21 = charAt26 % 32;
                    }
                    if (i72 >= 18 && i72 <= 49) {
                        iArr[i61] = objectFieldOffset;
                        i61++;
                    }
                    int i89 = i21;
                    i22 = objectFieldOffset;
                    i23 = i89;
                }
                int i90 = i62 + 1;
                iArr2[i62] = charAt23;
                int i91 = i62 + 2;
                int i92 = i3;
                iArr2[i90] = (i72 << 20) | ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | i22;
                i62 += 3;
                iArr2[i91] = (i23 << 20) | i20;
                i32 = i19;
                i2 = i18;
                length = i73;
                zzljVar2 = zzljVar;
                zzd = str;
                i6 = i74;
                i3 = i92;
                i5 = i17;
                c = 55296;
            }
            zzlj zzljVar3 = zzljVar2;
            return new zzkx<>(iArr2, objArr, i5, i6, zzljVar3.zza(), zzljVar3.zzb(), false, iArr, i4, i59, zzlbVar, zzkdVar, zzmfVar, zzizVar, zzkmVar);
        }
        throw new NoSuchMethodError();
    }

    private final zzll zze(int i) {
        int i2 = (i / 3) << 1;
        zzll zzllVar = (zzll) this.zzd[i2];
        if (zzllVar != null) {
            return zzllVar;
        }
        zzll<T> zza2 = zzlh.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zza2;
        return zza2;
    }

    private static zzme zze(Object obj) {
        zzjk zzjkVar = (zzjk) obj;
        zzme zzmeVar = zzjkVar.zzb;
        if (zzmeVar != zzme.zzc()) {
            return zzmeVar;
        }
        zzme zzd = zzme.zzd();
        zzjkVar.zzb = zzd;
        return zzd;
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzmf<UT, UB> zzmfVar, Object obj2) {
        zzjo zzd;
        int i2 = this.zzc[i];
        Object zze = zzmg.zze(obj, zzc(i) & 1048575);
        return (zze == null || (zzd = zzd(i)) == null) ? ub : (UB) zza(i, i2, this.zzr.zze(zze), zzd, (zzjo) ub, (zzmf<UT, zzjo>) zzmfVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzjo zzjoVar, UB ub, zzmf<UT, UB> zzmfVar, Object obj) {
        zzkk<?, ?> zza2 = this.zzr.zza(zzf(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzjoVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmfVar.zzc(obj);
                }
                zzif zzc = zzia.zzc(zzkl.zza(zza2, next.getKey(), next.getValue()));
                try {
                    zzkl.zza(zzc.zzb(), zza2, next.getKey(), next.getValue());
                    zzmfVar.zza((zzmf<UT, UB>) ub, i2, zzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private final Object zzf(int i) {
        return this.zzd[(i / 3) << 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i) {
        zzll zze = zze(i);
        long zzc = zzc(i) & 1048575;
        if (!zzc((zzkx<T>) t, i)) {
            return zze.zza();
        }
        Object object = zzb.getObject(t, zzc);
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
    private final Object zza(T t, int i, int i2) {
        zzll zze = zze(i2);
        if (!zzc((zzkx<T>) t, i, i2)) {
            return zze.zza();
        }
        Object object = zzb.getObject(t, zzc(i2) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object zza2 = zze.zza();
        if (object != null) {
            zze.zza(zza2, object);
        }
        return zza2;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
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

    private zzkx(int[] iArr, Object[] objArr, int i, int i2, zzkt zzktVar, zzle zzleVar, boolean z, int[] iArr2, int i3, int i4, zzlb zzlbVar, zzkd zzkdVar, zzmf<?, ?> zzmfVar, zziz<?> zzizVar, zzkm zzkmVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzktVar instanceof zzjk;
        this.zzh = zzizVar != null && zzizVar.zza(zzktVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i3;
        this.zzm = i4;
        this.zzn = zzlbVar;
        this.zzo = zzkdVar;
        this.zzp = zzmfVar;
        this.zzq = zzizVar;
        this.zzg = zzktVar;
        this.zzr = zzkmVar;
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zzc(T t) {
        if (zzg(t)) {
            if (t instanceof zzjk) {
                zzjk zzjkVar = (zzjk) t;
                zzjkVar.zzc(Integer.MAX_VALUE);
                zzjkVar.zza = 0;
                zzjkVar.zzcl();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int zzc = zzc(i);
                long j = 1048575 & zzc;
                int i2 = (zzc & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 == 60 || i2 == 68) {
                        if (zzc((zzkx<T>) t, this.zzc[i], i)) {
                            zze(i).zzc(zzb.getObject(t, j));
                        }
                    } else {
                        switch (i2) {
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
                                this.zzo.zzb(t, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t, j);
                                if (object != null) {
                                    unsafe.putObject(t, j, this.zzr.zzc(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                if (zzc((zzkx<T>) t, i)) {
                    zze(i).zzc(zzb.getObject(t, j));
                }
            }
            this.zzp.zzf(t);
            if (this.zzh) {
                this.zzq.zzc(t);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzc = zzc(i);
            long j = 1048575 & zzc;
            int i2 = this.zzc[i];
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza(t, j, zzmg.zza(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzb(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzd(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzd(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzc(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzd(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzc(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zzc(t, j, zzmg.zzh(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza(t, j, zzmg.zze(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza(t, j, zzmg.zze(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzc(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzc(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzc(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzd(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzc(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzc((zzkx<T>) t2, i)) {
                        zzmg.zza((Object) t, j, zzmg.zzd(t2, j));
                        zzb((zzkx<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zza(t, t2, i);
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
                    this.zzo.zza(t, t2, j);
                    break;
                case 50:
                    zzln.zza(this.zzr, t, t2, j);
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
                    if (zzc((zzkx<T>) t2, i2, i)) {
                        zzmg.zza(t, j, zzmg.zze(t2, j));
                        zzb((zzkx<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzb(t, t2, i);
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case 62:
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                case 64:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzc((zzkx<T>) t2, i2, i)) {
                        zzmg.zza(t, j, zzmg.zze(t2, j));
                        zzb((zzkx<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzln.zza(this.zzp, t, t2);
        if (this.zzh) {
            zzln.zza(this.zzq, t, t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0657 A[LOOP:2: B:36:0x0653->B:38:0x0657, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0620 A[Catch: all -> 0x0295, TryCatch #1 {all -> 0x0295, blocks: (B:15:0x05f4, B:44:0x061b, B:46:0x0620, B:47:0x0625, B:160:0x00c9, B:66:0x00db, B:69:0x00ed, B:70:0x00ff, B:71:0x0110, B:72:0x0121, B:74:0x012b, B:77:0x0132, B:78:0x0139, B:79:0x0146, B:80:0x0157, B:81:0x0164, B:82:0x0175, B:83:0x0180, B:84:0x0191, B:85:0x01a2, B:86:0x01b3, B:87:0x01c4, B:88:0x01d5, B:89:0x01e6, B:90:0x01f7, B:91:0x0209, B:93:0x0219, B:94:0x023a, B:95:0x0223, B:97:0x022b, B:98:0x024b, B:99:0x025d, B:100:0x026b, B:101:0x0279, B:102:0x0287), top: B:14:0x05f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x062b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.measurement.zzli] */
    @Override // com.google.android.gms.internal.measurement.zzll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t, zzli zzliVar, zzix zzixVar) throws IOException {
        zzmf zzmfVar;
        T t2;
        int i;
        zzmf zzmfVar2;
        T t3;
        Object obj;
        zziz<?> zzizVar;
        zzix zzixVar2;
        Object obj2;
        T t4 = t;
        zzix zzixVar3 = zzixVar;
        zzixVar.getClass();
        zzf(t);
        zzmf zzmfVar3 = this.zzp;
        zziz<?> zzizVar2 = this.zzq;
        Object obj3 = null;
        zzjd<?> zzjdVar = null;
        while (true) {
            try {
                int zzc = zzliVar.zzc();
                int zza2 = zza(zzc);
                if (zza2 < 0) {
                    if (zzc == Integer.MAX_VALUE) {
                        for (int i2 = this.zzl; i2 < this.zzm; i2++) {
                            obj3 = zza((Object) t, this.zzk[i2], (int) obj3, (zzmf<UT, int>) zzmfVar3, (Object) t);
                        }
                        if (obj3 != null) {
                            zzmfVar3.zzb((Object) t4, (T) obj3);
                            return;
                        }
                        return;
                    }
                    try {
                        Object zza3 = !this.zzh ? null : zzizVar2.zza(zzixVar3, this.zzg, zzc);
                        if (zza3 != null) {
                            if (zzjdVar == null) {
                                zzjdVar = zzizVar2.zzb(t4);
                            }
                            zzjd<?> zzjdVar2 = zzjdVar;
                            zzmfVar2 = zzmfVar3;
                            t3 = t4;
                            try {
                                obj3 = zzizVar2.zza(t, zzliVar, zza3, zzixVar, zzjdVar2, obj3, zzmfVar2);
                                zzjdVar = zzjdVar2;
                            } catch (Throwable th) {
                                th = th;
                                t2 = t3;
                                zzmfVar = zzmfVar2;
                                while (i < this.zzm) {
                                }
                                if (obj3 != null) {
                                }
                                throw th;
                            }
                        } else {
                            zzmfVar2 = zzmfVar3;
                            t3 = t4;
                            zzmfVar2.zza((zzli) zzliVar);
                            if (obj3 == null) {
                                obj3 = zzmfVar2.zzc(t3);
                            }
                            if (!zzmfVar2.zza((zzmf) obj3, (zzli) zzliVar)) {
                                int i3 = this.zzl;
                                while (i3 < this.zzm) {
                                    zzmf zzmfVar4 = zzmfVar2;
                                    obj3 = zza((Object) t, this.zzk[i3], (int) obj3, (zzmf<UT, int>) zzmfVar4, (Object) t);
                                    i3++;
                                    t3 = t3;
                                    zzmfVar2 = zzmfVar4;
                                }
                                Object obj4 = t3;
                                zzmf zzmfVar5 = zzmfVar2;
                                if (obj3 != null) {
                                    zzmfVar5.zzb(obj4, obj3);
                                    return;
                                }
                                return;
                            }
                        }
                        t4 = t3;
                        zzmfVar3 = zzmfVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        zzmfVar = zzmfVar3;
                        t2 = t4;
                        while (i < this.zzm) {
                        }
                        if (obj3 != null) {
                        }
                        throw th;
                    }
                } else {
                    zzmfVar = zzmfVar3;
                    t2 = t4;
                    try {
                        int zzc2 = zzc(zza2);
                        switch ((267386880 & zzc2) >>> 20) {
                            case 0:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza(t2, zzc2 & 1048575, zzliVar.zza());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 1:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzb());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 2:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzl());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 3:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzo());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 4:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzg());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 5:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzk());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 6:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzf());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 7:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zzc(t2, zzc2 & 1048575, zzliVar.zzs());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 8:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zza((Object) t2, zzc2, (zzli) zzliVar);
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 9:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzkt zzktVar = (zzkt) zza((zzkx<T>) t2, zza2);
                                zzliVar.zzb(zzktVar, zze(zza2), zzixVar2);
                                zza((zzkx<T>) t2, zza2, zzktVar);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 10:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza(t2, zzc2 & 1048575, zzliVar.zzp());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 11:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzj());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 12:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                int zze = zzliVar.zze();
                                zzjo zzd = zzd(zza2);
                                if (zzd != null && !zzd.zza(zze)) {
                                    obj3 = zzln.zza(t2, zzc, zze, obj2, zzmfVar);
                                    t4 = t2;
                                    zzizVar2 = zzizVar;
                                    zzixVar3 = zzixVar2;
                                    zzmfVar3 = zzmfVar;
                                    break;
                                }
                                zzmg.zza((Object) t2, zzc2 & 1048575, zze);
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 13:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzh());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 14:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzm());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 15:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzi());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 16:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzmg.zza((Object) t2, zzc2 & 1048575, zzliVar.zzn());
                                zzb((zzkx<T>) t2, zza2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 17:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzkt zzktVar2 = (zzkt) zza((zzkx<T>) t2, zza2);
                                zzliVar.zza(zzktVar2, zze(zza2), zzixVar2);
                                zza((zzkx<T>) t2, zza2, zzktVar2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 18:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzc(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 19:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzg(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 20:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzi(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 21:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzq(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 22:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzh(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 23:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzf(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 24:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zze(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 25:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zza(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 26:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                if (zzg(zzc2)) {
                                    zzliVar.zzo(this.zzo.zza(t2, zzc2 & 1048575));
                                } else {
                                    zzliVar.zzn(this.zzo.zza(t2, zzc2 & 1048575));
                                }
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 27:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzb(this.zzo.zza(t2, zzc2 & 1048575), zze(zza2), zzixVar2);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 28:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzb(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzp(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 30:
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                List zza4 = this.zzo.zza(t2, zzc2 & 1048575);
                                zzliVar.zzd(zza4);
                                obj3 = zzln.zza(t, zzc, zza4, zzd(zza2), obj3, zzmfVar);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzj(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 32:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzk(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 33:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzl(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 34:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzm(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 35:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzc(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 36:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzg(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 37:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzi(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 38:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzq(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 39:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzh(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 40:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzf(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 41:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zze(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 42:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zza(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 43:
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                zzliVar.zzp(this.zzo.zza(t2, zzc2 & 1048575));
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 44:
                                List zza5 = this.zzo.zza(t2, zzc2 & 1048575);
                                zzliVar.zzd(zza5);
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                obj3 = zzln.zza(t, zzc, zza5, zzd(zza2), obj3, zzmfVar);
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 45:
                                zzliVar.zzj(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 46:
                                zzliVar.zzk(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 47:
                                zzliVar.zzl(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                                zzliVar.zzm(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                zzliVar.zza(this.zzo.zza(t2, zzc2 & 1048575), zze(zza2), zzixVar3);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 50:
                                Object zzf = zzf(zza2);
                                long zzc3 = zzc(zza2) & 1048575;
                                Object zze2 = zzmg.zze(t2, zzc3);
                                if (zze2 == null) {
                                    zze2 = this.zzr.zzb(zzf);
                                    zzmg.zza(t2, zzc3, zze2);
                                } else if (this.zzr.zzf(zze2)) {
                                    Object zzb2 = this.zzr.zzb(zzf);
                                    this.zzr.zza(zzb2, zze2);
                                    zzmg.zza(t2, zzc3, zzb2);
                                    zze2 = zzb2;
                                }
                                zzliVar.zza(this.zzr.zze(zze2), this.zzr.zza(zzf), zzixVar3);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                zzmg.zza(t2, zzc2 & 1048575, Double.valueOf(zzliVar.zza()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                zzmg.zza(t2, zzc2 & 1048575, Float.valueOf(zzliVar.zzb()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                zzmg.zza(t2, zzc2 & 1048575, Long.valueOf(zzliVar.zzl()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                zzmg.zza(t2, zzc2 & 1048575, Long.valueOf(zzliVar.zzo()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 55:
                                zzmg.zza(t2, zzc2 & 1048575, Integer.valueOf(zzliVar.zzg()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 56:
                                zzmg.zza(t2, zzc2 & 1048575, Long.valueOf(zzliVar.zzk()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 57:
                                zzmg.zza(t2, zzc2 & 1048575, Integer.valueOf(zzliVar.zzf()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 58:
                                zzmg.zza(t2, zzc2 & 1048575, Boolean.valueOf(zzliVar.zzs()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 59:
                                zza((Object) t2, zzc2, (zzli) zzliVar);
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 60:
                                zzkt zzktVar3 = (zzkt) zza((zzkx<T>) t2, zzc, zza2);
                                zzliVar.zzb(zzktVar3, zze(zza2), zzixVar3);
                                zza((zzkx<T>) t2, zzc, zza2, zzktVar3);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                zzmg.zza(t2, zzc2 & 1048575, zzliVar.zzp());
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 62:
                                zzmg.zza(t2, zzc2 & 1048575, Integer.valueOf(zzliVar.zzj()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                int zze3 = zzliVar.zze();
                                zzjo zzd2 = zzd(zza2);
                                if (zzd2 != null && !zzd2.zza(zze3)) {
                                    obj3 = zzln.zza(t2, zzc, zze3, obj3, zzmfVar);
                                    t4 = t2;
                                    zzmfVar3 = zzmfVar;
                                    break;
                                }
                                zzmg.zza(t2, zzc2 & 1048575, Integer.valueOf(zze3));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 64:
                                zzmg.zza(t2, zzc2 & 1048575, Integer.valueOf(zzliVar.zzh()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                                zzmg.zza(t2, zzc2 & 1048575, Long.valueOf(zzliVar.zzm()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                zzmg.zza(t2, zzc2 & 1048575, Integer.valueOf(zzliVar.zzi()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                zzmg.zza(t2, zzc2 & 1048575, Long.valueOf(zzliVar.zzn()));
                                zzb((zzkx<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                obj3 = obj2;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            case 68:
                                try {
                                    zzkt zzktVar4 = (zzkt) zza((zzkx<T>) t2, zzc, zza2);
                                    zzliVar.zza(zzktVar4, zze(zza2), zzixVar3);
                                    zza((zzkx<T>) t2, zzc, zza2, zzktVar4);
                                    obj2 = obj3;
                                    zzizVar = zzizVar2;
                                    zzixVar2 = zzixVar3;
                                    t4 = t2;
                                    zzizVar2 = zzizVar;
                                    obj3 = obj2;
                                } catch (zzjv unused) {
                                    obj = obj3;
                                    zzizVar = zzizVar2;
                                    zzixVar2 = zzixVar3;
                                    obj3 = obj;
                                    zzmfVar.zza((zzli) zzliVar);
                                    if (obj3 == null) {
                                    }
                                    if (!zzmfVar.zza((zzmf) obj3, (zzli) zzliVar)) {
                                    }
                                    t4 = t2;
                                    zzizVar2 = zzizVar;
                                    zzixVar3 = zzixVar2;
                                    zzmfVar3 = zzmfVar;
                                }
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                                break;
                            default:
                                obj = obj3;
                                zzizVar = zzizVar2;
                                zzixVar2 = zzixVar3;
                                if (obj == null) {
                                    try {
                                        obj3 = zzmfVar.zzc(t2);
                                    } catch (zzjv unused2) {
                                        obj3 = obj;
                                        zzmfVar.zza((zzli) zzliVar);
                                        if (obj3 == null) {
                                        }
                                        if (!zzmfVar.zza((zzmf) obj3, (zzli) zzliVar)) {
                                        }
                                        t4 = t2;
                                        zzizVar2 = zzizVar;
                                        zzixVar3 = zzixVar2;
                                        zzmfVar3 = zzmfVar;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj3 = obj;
                                        while (i < this.zzm) {
                                        }
                                        if (obj3 != null) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    obj3 = obj;
                                }
                                try {
                                    try {
                                        if (!zzmfVar.zza((zzmf) obj3, (zzli) zzliVar)) {
                                            for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                                                obj3 = zza((Object) t, this.zzk[i4], (int) obj3, (zzmf<UT, int>) zzmfVar, (Object) t);
                                            }
                                            if (obj3 != null) {
                                                zzmfVar.zzb((Object) t2, (T) obj3);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        for (i = this.zzl; i < this.zzm; i++) {
                                            obj3 = zza((Object) t, this.zzk[i], (int) obj3, (zzmf<UT, int>) zzmfVar, (Object) t);
                                        }
                                        if (obj3 != null) {
                                            zzmfVar.zzb((Object) t2, (T) obj3);
                                        }
                                        throw th;
                                    }
                                } catch (zzjv unused3) {
                                    zzmfVar.zza((zzli) zzliVar);
                                    if (obj3 == null) {
                                        obj3 = zzmfVar.zzc(t2);
                                    }
                                    if (!zzmfVar.zza((zzmf) obj3, (zzli) zzliVar)) {
                                        for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                                            obj3 = zza((Object) t, this.zzk[i5], (int) obj3, (zzmf<UT, int>) zzmfVar, (Object) t);
                                        }
                                        if (obj3 != null) {
                                            zzmfVar.zzb((Object) t2, (T) obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    t4 = t2;
                                    zzizVar2 = zzizVar;
                                    zzixVar3 = zzixVar2;
                                    zzmfVar3 = zzmfVar;
                                }
                                t4 = t2;
                                zzizVar2 = zzizVar;
                                zzixVar3 = zzixVar2;
                                zzmfVar3 = zzmfVar;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zza(T t, byte[] bArr, int i, int i2, zzhv zzhvVar) throws IOException {
        zza((zzkx<T>) t, bArr, i, i2, 0, zzhvVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i) {
        if (zzc((zzkx<T>) t2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzll zze = zze(i);
            if (!zzc((zzkx<T>) t, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, zzc, object);
                } else {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(t, zzc, zza2);
                }
                zzb((zzkx<T>) t, i);
                return;
            }
            Object object2 = unsafe.getObject(t, zzc);
            if (!zzg(object2)) {
                Object zza3 = zze.zza();
                zze.zza(zza3, object2);
                unsafe.putObject(t, zzc, zza3);
                object2 = zza3;
            }
            zze.zza(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t, T t2, int i) {
        int i2 = this.zzc[i];
        if (zzc((zzkx<T>) t2, i2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzll zze = zze(i);
            if (!zzc((zzkx<T>) t, i2, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, zzc, object);
                } else {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(t, zzc, zza2);
                }
                zzb((zzkx<T>) t, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(t, zzc);
            if (!zzg(object2)) {
                Object zza3 = zze.zza();
                zze.zza(zza3, object2);
                unsafe.putObject(t, zzc, zza3);
                object2 = zza3;
            }
            zze.zza(object2, object);
        }
    }

    private final void zza(Object obj, int i, zzli zzliVar) throws IOException {
        if (zzg(i)) {
            zzmg.zza(obj, i & 1048575, zzliVar.zzr());
        } else if (this.zzi) {
            zzmg.zza(obj, i & 1048575, zzliVar.zzq());
        } else {
            zzmg.zza(obj, i & 1048575, zzliVar.zzp());
        }
    }

    private final void zzb(T t, int i) {
        int zzb2 = zzb(i);
        long j = 1048575 & zzb2;
        if (j == 1048575) {
            return;
        }
        zzmg.zza((Object) t, j, (1 << (zzb2 >>> 20)) | zzmg.zzc(t, j));
    }

    private final void zzb(T t, int i, int i2) {
        zzmg.zza((Object) t, zzb(i2) & 1048575, i);
    }

    private final void zza(T t, int i, Object obj) {
        zzb.putObject(t, zzc(i) & 1048575, obj);
        zzb((zzkx<T>) t, i);
    }

    private final void zza(T t, int i, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb((zzkx<T>) t, i, i2);
    }

    private final <K, V> void zza(zzna zznaVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zznaVar.zza(i, this.zzr.zza(zzf(i2)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i, Object obj, zzna zznaVar) throws IOException {
        if (obj instanceof String) {
            zznaVar.zza(i, (String) obj);
        } else {
            zznaVar.zza(i, (zzia) obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0b8f  */
    @Override // com.google.android.gms.internal.measurement.zzll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t, zzna zznaVar) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator<Map.Entry<?, Object>> it;
        int length;
        int i;
        Iterator<Map.Entry<?, Object>> it2;
        int i2;
        Map.Entry<?, ?> entry2;
        int i3;
        int i4;
        int i5;
        Map.Entry<?, ?> entry3;
        int i6;
        int i7;
        Unsafe unsafe;
        Iterator<Map.Entry<?, Object>> it3;
        Map.Entry<?, ?> entry4;
        int length2;
        zzna zznaVar2 = zznaVar;
        int i8 = 267386880;
        int i9 = 1048575;
        if (zznaVar.zza() == 2) {
            zza(this.zzp, t, zznaVar2);
            if (this.zzh) {
                zzjd<?> zza2 = this.zzq.zza(t);
                if (!zza2.zza.isEmpty()) {
                    it3 = zza2.zzc();
                    entry4 = (Map.Entry) it3.next();
                    for (length2 = this.zzc.length - 3; length2 >= 0; length2 -= 3) {
                        int zzc = zzc(length2);
                        int i10 = this.zzc[length2];
                        while (entry4 != null && this.zzq.zza(entry4) > i10) {
                            this.zzq.zza(zznaVar2, entry4);
                            entry4 = it3.hasNext() ? (Map.Entry) it3.next() : null;
                        }
                        switch ((zzc & 267386880) >>> 20) {
                            case 0:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zza(i10, zzmg.zza(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zza(i10, zzmg.zzb(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zzb(i10, zzmg.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zze(i10, zzmg.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zzc(i10, zzmg.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zza(i10, zzmg.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zzb(i10, zzmg.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zza(i10, zzmg.zzh(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zza(i10, zzmg.zze(t, zzc & 1048575), zznaVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zzb(i10, zzmg.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 10:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zza(i10, (zzia) zzmg.zze(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 11:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zzf(i10, zzmg.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zza(i10, zzmg.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zzd(i10, zzmg.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zzc(i10, zzmg.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zze(i10, zzmg.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zzd(i10, zzmg.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (zzc((zzkx<T>) t, length2)) {
                                    zznaVar2.zza(i10, zzmg.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 18:
                                zzln.zzb(this.zzc[length2], (List<Double>) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 19:
                                zzln.zzf(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 20:
                                zzln.zzh(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 21:
                                zzln.zzn(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 22:
                                zzln.zzg(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 23:
                                zzln.zze(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 24:
                                zzln.zzd(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 25:
                                zzln.zza(this.zzc[length2], (List<Boolean>) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 26:
                                zzln.zzb(this.zzc[length2], (List<String>) zzmg.zze(t, zzc & 1048575), zznaVar2);
                                break;
                            case 27:
                                zzln.zzb(this.zzc[length2], (List<?>) zzmg.zze(t, zzc & 1048575), zznaVar2, zze(length2));
                                break;
                            case 28:
                                zzln.zza(this.zzc[length2], (List<zzia>) zzmg.zze(t, zzc & 1048575), zznaVar2);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                zzln.zzm(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 30:
                                zzln.zzc(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                zzln.zzi(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 32:
                                zzln.zzj(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 33:
                                zzln.zzk(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 34:
                                zzln.zzl(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, false);
                                break;
                            case 35:
                                zzln.zzb(this.zzc[length2], (List<Double>) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 36:
                                zzln.zzf(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 37:
                                zzln.zzh(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 38:
                                zzln.zzn(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 39:
                                zzln.zzg(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 40:
                                zzln.zze(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 41:
                                zzln.zzd(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 42:
                                zzln.zza(this.zzc[length2], (List<Boolean>) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 43:
                                zzln.zzm(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 44:
                                zzln.zzc(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 45:
                                zzln.zzi(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 46:
                                zzln.zzj(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case 47:
                                zzln.zzk(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                                zzln.zzl(this.zzc[length2], (List) zzmg.zze(t, zzc & 1048575), zznaVar2, true);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                zzln.zza(this.zzc[length2], (List<?>) zzmg.zze(t, zzc & 1048575), zznaVar2, zze(length2));
                                break;
                            case 50:
                                zza(zznaVar2, i10, zzmg.zze(t, zzc & 1048575), length2);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zza(i10, zza(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zza(i10, zzb(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zzb(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zze(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zzc(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zza(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zzb(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zza(i10, zze(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zza(i10, zzmg.zze(t, zzc & 1048575), zznaVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 60:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zzb(i10, zzmg.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zza(i10, (zzia) zzmg.zze(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 62:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zzf(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zza(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zzd(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zzc(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zze(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zzd(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (zzc((zzkx<T>) t, i10, length2)) {
                                    zznaVar2.zza(i10, zzmg.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                    while (entry4 != null) {
                        this.zzq.zza(zznaVar2, entry4);
                        entry4 = it3.hasNext() ? (Map.Entry) it3.next() : null;
                    }
                    return;
                }
            }
            it3 = null;
            entry4 = null;
            while (length2 >= 0) {
            }
            while (entry4 != null) {
            }
            return;
        }
        if (this.zzh) {
            zzjd<?> zza3 = this.zzq.zza(t);
            if (!zza3.zza.isEmpty()) {
                Iterator<Map.Entry<?, Object>> zzd = zza3.zzd();
                entry = (Map.Entry) zzd.next();
                it = zzd;
                length = this.zzc.length;
                Unsafe unsafe2 = zzb;
                int i11 = 1048575;
                int i12 = 0;
                i = 0;
                while (i < length) {
                    int zzc2 = zzc(i);
                    int[] iArr = this.zzc;
                    int i13 = iArr[i];
                    int i14 = (zzc2 & i8) >>> 20;
                    if (i14 <= 17) {
                        int i15 = iArr[i + 2];
                        int i16 = i15 & i9;
                        if (i16 != i11) {
                            if (i16 == i9) {
                                it2 = it;
                                i12 = 0;
                            } else {
                                it2 = it;
                                i12 = unsafe2.getInt(t, i16);
                            }
                            i11 = i16;
                        } else {
                            it2 = it;
                        }
                        entry2 = entry;
                        i3 = i12;
                        i4 = 1 << (i15 >>> 20);
                        i2 = i11;
                    } else {
                        it2 = it;
                        i2 = i11;
                        entry2 = entry;
                        i3 = i12;
                        i4 = 0;
                    }
                    while (entry2 != null && this.zzq.zza(entry2) <= i13) {
                        this.zzq.zza(zznaVar2, entry2);
                        entry2 = it2.hasNext() ? (Map.Entry) it2.next() : null;
                    }
                    long j = zzc2 & 1048575;
                    switch (i14) {
                        case 0:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (!zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                break;
                            } else {
                                zznaVar2.zza(i13, zzmg.zza(t, j));
                                continue;
                            }
                        case 1:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, zzmg.zzb(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zzb(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 3:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zze(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 4:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zzc(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 5:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 6:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zzb(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 7:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, zzmg.zzh(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 8:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zza(i13, unsafe.getObject(t, j), zznaVar2);
                                break;
                            } else {
                                continue;
                            }
                        case 9:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zzb(i13, unsafe.getObject(t, j), zze(i7));
                                break;
                            } else {
                                continue;
                            }
                        case 10:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, (zzia) unsafe.getObject(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 11:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zzf(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 12:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 13:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zzd(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 14:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zzc(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 15:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i7, i5, i3, i4)) {
                                zznaVar2.zze(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 16:
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            i5 = i2;
                            if (zza((zzkx<T>) t, i7, i2, i3, i4)) {
                                zznaVar2.zzd(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                continue;
                            }
                        case 17:
                            entry3 = entry2;
                            i7 = i;
                            i6 = length;
                            unsafe = unsafe2;
                            if (zza((zzkx<T>) t, i, i2, i3, i4)) {
                                zznaVar2 = zznaVar;
                                zznaVar2.zza(i13, unsafe.getObject(t, j), zze(i7));
                            } else {
                                zznaVar2 = zznaVar;
                            }
                            i5 = i2;
                            continue;
                        case 18:
                            zzln.zzb(this.zzc[i], (List<Double>) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 19:
                            zzln.zzf(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 20:
                            zzln.zzh(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 21:
                            zzln.zzn(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 22:
                            zzln.zzg(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 23:
                            zzln.zze(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 24:
                            zzln.zzd(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 25:
                            zzln.zza(this.zzc[i], (List<Boolean>) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 26:
                            zzln.zzb(this.zzc[i], (List<String>) unsafe2.getObject(t, j), zznaVar2);
                            break;
                        case 27:
                            zzln.zzb(this.zzc[i], (List<?>) unsafe2.getObject(t, j), zznaVar2, zze(i));
                            break;
                        case 28:
                            zzln.zza(this.zzc[i], (List<zzia>) unsafe2.getObject(t, j), zznaVar2);
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                            zzln.zzm(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 30:
                            zzln.zzc(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                            zzln.zzi(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 32:
                            zzln.zzj(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 33:
                            zzln.zzk(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 34:
                            zzln.zzl(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, false);
                            break;
                        case 35:
                            zzln.zzb(this.zzc[i], (List<Double>) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 36:
                            zzln.zzf(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 37:
                            zzln.zzh(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 38:
                            zzln.zzn(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 39:
                            zzln.zzg(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 40:
                            zzln.zze(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 41:
                            zzln.zzd(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 42:
                            zzln.zza(this.zzc[i], (List<Boolean>) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 43:
                            zzln.zzm(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 44:
                            zzln.zzc(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 45:
                            zzln.zzi(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 46:
                            zzln.zzj(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case 47:
                            zzln.zzk(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                            zzln.zzl(this.zzc[i], (List) unsafe2.getObject(t, j), zznaVar2, true);
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                            zzln.zza(this.zzc[i], (List<?>) unsafe2.getObject(t, j), zznaVar2, zze(i));
                            break;
                        case 50:
                            zza(zznaVar2, i13, unsafe2.getObject(t, j), i);
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zza(i13, zza(t, j));
                                break;
                            }
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zza(i13, zzb(t, j));
                                break;
                            }
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zzb(i13, zzd(t, j));
                                break;
                            }
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zze(i13, zzd(t, j));
                                break;
                            }
                            break;
                        case 55:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zzc(i13, zzc(t, j));
                                break;
                            }
                            break;
                        case 56:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zza(i13, zzd(t, j));
                                break;
                            }
                            break;
                        case 57:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zzb(i13, zzc(t, j));
                                break;
                            }
                            break;
                        case 58:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zza(i13, zze(t, j));
                                break;
                            }
                            break;
                        case 59:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zza(i13, unsafe2.getObject(t, j), zznaVar2);
                                break;
                            }
                            break;
                        case 60:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zzb(i13, unsafe2.getObject(t, j), zze(i));
                                break;
                            }
                            break;
                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zza(i13, (zzia) unsafe2.getObject(t, j));
                                break;
                            }
                            break;
                        case 62:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zzf(i13, zzc(t, j));
                                break;
                            }
                            break;
                        case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zza(i13, zzc(t, j));
                                break;
                            }
                            break;
                        case 64:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zzd(i13, zzc(t, j));
                                break;
                            }
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zzc(i13, zzd(t, j));
                                break;
                            }
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zze(i13, zzc(t, j));
                                break;
                            }
                            break;
                        case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zzd(i13, zzd(t, j));
                                break;
                            }
                            break;
                        case 68:
                            if (zzc((zzkx<T>) t, i13, i)) {
                                zznaVar2.zza(i13, unsafe2.getObject(t, j), zze(i));
                                break;
                            }
                            break;
                    }
                    i5 = i2;
                    entry3 = entry2;
                    i6 = length;
                    i7 = i;
                    unsafe = unsafe2;
                    i = i7 + 3;
                    i12 = i3;
                    unsafe2 = unsafe;
                    it = it2;
                    entry = entry3;
                    length = i6;
                    i11 = i5;
                    i8 = 267386880;
                    i9 = 1048575;
                }
                Iterator<Map.Entry<?, Object>> it4 = it;
                while (entry != null) {
                    this.zzq.zza(zznaVar2, entry);
                    entry = it4.hasNext() ? (Map.Entry) it4.next() : null;
                }
                zza(this.zzp, t, zznaVar2);
            }
        }
        entry = null;
        it = null;
        length = this.zzc.length;
        Unsafe unsafe22 = zzb;
        int i112 = 1048575;
        int i122 = 0;
        i = 0;
        while (i < length) {
        }
        Iterator<Map.Entry<?, Object>> it42 = it;
        while (entry != null) {
        }
        zza(this.zzp, t, zznaVar2);
    }

    private static <UT, UB> void zza(zzmf<UT, UB> zzmfVar, T t, zzna zznaVar) throws IOException {
        zzmfVar.zzb((zzmf<UT, UB>) zzmfVar.zzd(t), zznaVar);
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzc((zzkx<T>) t, i) == zzc((zzkx<T>) t2, i);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final boolean zzb(T t, T t2) {
        boolean zza2;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int zzc = zzc(i);
            long j = zzc & 1048575;
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc(t, t2, i) && Double.doubleToLongBits(zzmg.zza(t, j)) == Double.doubleToLongBits(zzmg.zza(t2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzc(t, t2, i) && Float.floatToIntBits(zzmg.zzb(t, j)) == Float.floatToIntBits(zzmg.zzb(t2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzc(t, t2, i) && zzmg.zzd(t, j) == zzmg.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzc(t, t2, i) && zzmg.zzd(t, j) == zzmg.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzc(t, t2, i) && zzmg.zzc(t, j) == zzmg.zzc(t2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzc(t, t2, i) && zzmg.zzd(t, j) == zzmg.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzc(t, t2, i) && zzmg.zzc(t, j) == zzmg.zzc(t2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzc(t, t2, i) && zzmg.zzh(t, j) == zzmg.zzh(t2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzc(t, t2, i) && zzln.zza(zzmg.zze(t, j), zzmg.zze(t2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zzc(t, t2, i) && zzln.zza(zzmg.zze(t, j), zzmg.zze(t2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzc(t, t2, i) && zzln.zza(zzmg.zze(t, j), zzmg.zze(t2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzc(t, t2, i) && zzmg.zzc(t, j) == zzmg.zzc(t2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzc(t, t2, i) && zzmg.zzc(t, j) == zzmg.zzc(t2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzc(t, t2, i) && zzmg.zzc(t, j) == zzmg.zzc(t2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzc(t, t2, i) && zzmg.zzd(t, j) == zzmg.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzc(t, t2, i) && zzmg.zzc(t, j) == zzmg.zzc(t2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzc(t, t2, i) && zzmg.zzd(t, j) == zzmg.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzc(t, t2, i) && zzln.zza(zzmg.zze(t, j), zzmg.zze(t2, j))) {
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
                    zza2 = zzln.zza(zzmg.zze(t, j), zzmg.zze(t2, j));
                    break;
                case 50:
                    zza2 = zzln.zza(zzmg.zze(t, j), zzmg.zze(t2, j));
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
                    long zzb2 = zzb(i) & 1048575;
                    if (zzmg.zzc(t, zzb2) == zzmg.zzc(t2, zzb2) && zzln.zza(zzmg.zze(t, j), zzmg.zze(t2, j))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zza2) {
                return false;
            }
        }
        if (!this.zzp.zzd(t).equals(this.zzp.zzd(t2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzq.zza(t).equals(this.zzq.zza(t2));
        }
        return true;
    }

    private final boolean zzc(T t, int i) {
        int zzb2 = zzb(i);
        long j = zzb2 & 1048575;
        if (j != 1048575) {
            return (zzmg.zzc(t, j) & (1 << (zzb2 >>> 20))) != 0;
        }
        int zzc = zzc(i);
        long j2 = zzc & 1048575;
        switch ((zzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzmg.zza(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmg.zzb(t, j2)) != 0;
            case 2:
                return zzmg.zzd(t, j2) != 0;
            case 3:
                return zzmg.zzd(t, j2) != 0;
            case 4:
                return zzmg.zzc(t, j2) != 0;
            case 5:
                return zzmg.zzd(t, j2) != 0;
            case 6:
                return zzmg.zzc(t, j2) != 0;
            case 7:
                return zzmg.zzh(t, j2);
            case 8:
                Object zze = zzmg.zze(t, j2);
                if (zze instanceof String) {
                    return !((String) zze).isEmpty();
                }
                if (zze instanceof zzia) {
                    return !zzia.zza.equals(zze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzmg.zze(t, j2) != null;
            case 10:
                return !zzia.zza.equals(zzmg.zze(t, j2));
            case 11:
                return zzmg.zzc(t, j2) != 0;
            case 12:
                return zzmg.zzc(t, j2) != 0;
            case 13:
                return zzmg.zzc(t, j2) != 0;
            case 14:
                return zzmg.zzd(t, j2) != 0;
            case 15:
                return zzmg.zzc(t, j2) != 0;
            case 16:
                return zzmg.zzd(t, j2) != 0;
            case 17:
                return zzmg.zze(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzc((zzkx<T>) t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzll] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzll] */
    @Override // com.google.android.gms.internal.measurement.zzll
    public final boolean zzd(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzl) {
            int i6 = this.zzk[i5];
            int i7 = this.zzc[i6];
            int zzc = zzc(i6);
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
            if ((268435456 & zzc) != 0 && !zza((zzkx<T>) t, i6, i, i2, i10)) {
                return false;
            }
            int i11 = (267386880 & zzc) >>> 20;
            if (i11 == 9 || i11 == 17) {
                if (zza((zzkx<T>) t, i6, i, i2, i10) && !zza((Object) t, zzc, zze(i6))) {
                    return false;
                }
            } else {
                if (i11 != 27) {
                    if (i11 == 60 || i11 == 68) {
                        if (zzc((zzkx<T>) t, i7, i6) && !zza((Object) t, zzc, zze(i6))) {
                            return false;
                        }
                    } else if (i11 != 49) {
                        if (i11 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzd = this.zzr.zzd(zzmg.zze(t, zzc & 1048575));
                            if (zzd.isEmpty()) {
                                continue;
                            } else if (this.zzr.zza(zzf(i6)).zzc.zzb() == zzmx.MESSAGE) {
                                ?? r1 = 0;
                                for (Object obj : zzd.values()) {
                                    r1 = r1;
                                    if (r1 == 0) {
                                        r1 = zzlh.zza().zza((Class) obj.getClass());
                                    }
                                    if (!r1.zzd(obj)) {
                                        return false;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                List list = (List) zzmg.zze(t, zzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    ?? zze = zze(i6);
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (!zze.zzd(list.get(i12))) {
                            return false;
                        }
                    }
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return !this.zzh || this.zzq.zza(t).zzg();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzll zzllVar) {
        return zzllVar.zzd(zzmg.zze(obj, i & 1048575));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzjk) {
            return ((zzjk) obj).zzcn();
        }
        return true;
    }

    private final boolean zzc(T t, int i, int i2) {
        return zzmg.zzc(t, (long) (zzb(i2) & 1048575)) == i;
    }

    private static <T> boolean zze(T t, long j) {
        return ((Boolean) zzmg.zze(t, j)).booleanValue();
    }
}
