package com.google.android.gms.internal.measurement;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes3.dex */
public final class zzlq<T> implements zzme<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmz.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlm zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlu zzn;
    private final zzkw zzo;
    private final zzmu<?, ?> zzp;
    private final zzjv<?> zzq;
    private final zzlj zzr;

    private static <T> double zza(T t, long j) {
        return ((Double) zzmz.zze(t, j)).doubleValue();
    }

    private static boolean zzg(int i) {
        return (i & 536870912) != 0;
    }

    private static <T> float zzb(T t, long j) {
        return ((Float) zzmz.zze(t, j)).floatValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
    private static int zza(byte[] bArr, int i, int i2, zzng zzngVar, Class<?> cls, zzit zzitVar) throws IOException {
        switch (zzlt.zza[zzngVar.ordinal()]) {
            case 1:
                int zzd = zziu.zzd(bArr, i, zzitVar);
                zzitVar.zzc = Boolean.valueOf(zzitVar.zzb != 0);
                return zzd;
            case 2:
                return zziu.zza(bArr, i, zzitVar);
            case 3:
                zzitVar.zzc = Double.valueOf(zziu.zza(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzitVar.zzc = Integer.valueOf(zziu.zzc(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzitVar.zzc = Long.valueOf(zziu.zzd(bArr, i));
                return i + 8;
            case 8:
                zzitVar.zzc = Float.valueOf(zziu.zzb(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int zzc = zziu.zzc(bArr, i, zzitVar);
                zzitVar.zzc = Integer.valueOf(zzitVar.zza);
                return zzc;
            case 12:
            case 13:
                int zzd2 = zziu.zzd(bArr, i, zzitVar);
                zzitVar.zzc = Long.valueOf(zzitVar.zzb);
                return zzd2;
            case 14:
                return zziu.zza(zzma.zza().zza((Class) cls), bArr, i, i2, zzitVar);
            case 15:
                int zzc2 = zziu.zzc(bArr, i, zzitVar);
                zzitVar.zzc = Integer.valueOf(zzjk.zze(zzitVar.zza));
                return zzc2;
            case 16:
                int zzd3 = zziu.zzd(bArr, i, zzitVar);
                zzitVar.zzc = Long.valueOf(zzjk.zza(zzitVar.zzb));
                return zzd3;
            case 17:
                return zziu.zzb(bArr, i, zzitVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x005a. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r9v19 */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zza(T t) {
        int i;
        int i2;
        int i3;
        boolean z;
        int zza2;
        int zza3;
        int zzd;
        int zzd2;
        int zzf;
        int zzg;
        Unsafe unsafe = zzb;
        ?? r9 = 0;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (i6 < this.zzc.length) {
            int zzc = zzc(i6);
            int i9 = (267386880 & zzc) >>> 20;
            int[] iArr = this.zzc;
            int i10 = iArr[i6];
            int i11 = iArr[i6 + 2];
            int i12 = i11 & i4;
            if (i9 <= 17) {
                if (i12 != i8) {
                    i5 = i12 == i4 ? r9 : unsafe.getInt(t, i12);
                    i8 = i12;
                }
                i = i8;
                i2 = i5;
                i3 = 1 << (i11 >>> 20);
            } else {
                i = i8;
                i2 = i5;
                i3 = r9;
            }
            long j = zzc & i4;
            if (i9 >= zzkb.DOUBLE_LIST_PACKED.zza()) {
                zzkb.SINT64_LIST_PACKED.zza();
            }
            int i13 = i3;
            switch (i9) {
                case 0:
                    z = r9;
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjn.zza(i10, 0.0d);
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    z = r9;
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjn.zza(i10, 0.0f);
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    z = r9;
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjn.zzb(i10, unsafe.getLong(t, j));
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    z = r9;
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjn.zze(i10, unsafe.getLong(t, j));
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    z = r9;
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjn.zzc(i10, unsafe.getInt(t, j));
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    z = r9;
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjn.zza(i10, 0L);
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        z = false;
                        zza2 = zzjn.zzb(i10, 0);
                        i7 += zza2;
                        break;
                    }
                    z = false;
                    break;
                case 7:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza3 = zzjn.zza(i10, true);
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 8:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zziy) {
                            zza3 = zzjn.zza(i10, (zziy) object);
                        } else {
                            zza3 = zzjn.zza(i10, (String) object);
                        }
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 9:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza3 = zzmg.zza(i10, unsafe.getObject(t, j), (zzme<?>) zze(i6));
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 10:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza3 = zzjn.zza(i10, (zziy) unsafe.getObject(t, j));
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 11:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza3 = zzjn.zzf(i10, unsafe.getInt(t, j));
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 12:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza3 = zzjn.zza(i10, unsafe.getInt(t, j));
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 13:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        i7 += zzjn.zzd(i10, 0);
                    }
                    z = false;
                    break;
                case 14:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza3 = zzjn.zzc(i10, 0L);
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 15:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza3 = zzjn.zze(i10, unsafe.getInt(t, j));
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 16:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza3 = zzjn.zzd(i10, unsafe.getLong(t, j));
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 17:
                    if (zza((zzlq<T>) t, i6, i, i2, i13)) {
                        zza3 = zzjn.zza(i10, (zzlm) unsafe.getObject(t, j), zze(i6));
                        i7 += zza3;
                    }
                    z = false;
                    break;
                case 18:
                    zzd = zzmg.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 19:
                    zzd = zzmg.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 20:
                    zzd = zzmg.zzf(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 21:
                    zzd = zzmg.zzj(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 22:
                    zzd = zzmg.zze(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 23:
                    zzd = zzmg.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 24:
                    zzd = zzmg.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 25:
                    zzd = zzmg.zza(i10, (List<?>) unsafe.getObject(t, j), (boolean) r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 26:
                    zzd = zzmg.zzb(i10, (List) unsafe.getObject(t, j));
                    i7 += zzd;
                    z = r9;
                    break;
                case 27:
                    zzd = zzmg.zzb(i10, (List<?>) unsafe.getObject(t, j), (zzme<?>) zze(i6));
                    i7 += zzd;
                    z = r9;
                    break;
                case 28:
                    zzd = zzmg.zza(i10, (List<zziy>) unsafe.getObject(t, j));
                    i7 += zzd;
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    zzd = zzmg.zzi(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 30:
                    zzd = zzmg.zzb(i10, (List<Integer>) unsafe.getObject(t, j), (boolean) r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    zzd = zzmg.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 32:
                    zzd = zzmg.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 33:
                    zzd = zzmg.zzg(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 34:
                    zzd = zzmg.zzh(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 35:
                    zzd2 = zzmg.zzd((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 36:
                    zzd2 = zzmg.zzc((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 37:
                    zzd2 = zzmg.zzf((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 38:
                    zzd2 = zzmg.zzj((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 39:
                    zzd2 = zzmg.zze((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 40:
                    zzd2 = zzmg.zzd((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 41:
                    zzd2 = zzmg.zzc((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 42:
                    zzd2 = zzmg.zza((List<?>) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 43:
                    zzd2 = zzmg.zzi((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 44:
                    zzd2 = zzmg.zzb((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 45:
                    zzd2 = zzmg.zzc((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 46:
                    zzd2 = zzmg.zzd((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case 47:
                    zzd2 = zzmg.zzg((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                    zzd2 = zzmg.zzh((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzf = zzjn.zzf(i10);
                        zzg = zzjn.zzg(zzd2);
                        i7 += zzf + zzg + zzd2;
                    }
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    zzd = zzmg.zza(i10, (List<zzlm>) unsafe.getObject(t, j), (zzme<?>) zze(i6));
                    i7 += zzd;
                    z = r9;
                    break;
                case 50:
                    zzd = this.zzr.zza(i10, unsafe.getObject(t, j), zzf(i6));
                    i7 += zzd;
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zza(i10, 0.0d);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zza(i10, 0.0f);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zzb(i10, zzd(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zze(i10, zzd(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 55:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zzc(i10, zzc(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 56:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zza(i10, 0L);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 57:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zzb(i10, (int) r9);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 58:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zza(i10, true);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 59:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zziy) {
                            zzd = zzjn.zza(i10, (zziy) object2);
                        } else {
                            zzd = zzjn.zza(i10, (String) object2);
                        }
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 60:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzmg.zza(i10, unsafe.getObject(t, j), (zzme<?>) zze(i6));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zza(i10, (zziy) unsafe.getObject(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 62:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zzf(i10, zzc(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zza(i10, zzc(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 64:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zzd(i10, (int) r9);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 65:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zzc(i10, 0L);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zze(i10, zzc(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zzd(i10, zzd(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 68:
                    if (zzc((zzlq<T>) t, i10, i6)) {
                        zzd = zzjn.zza(i10, (zzlm) unsafe.getObject(t, j), zze(i6));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                default:
                    z = r9;
                    break;
            }
            i6 += 3;
            i8 = i;
            r9 = z;
            i5 = i2;
            i4 = 1048575;
        }
        int i14 = r9;
        zzmu<?, ?> zzmuVar = this.zzp;
        int zza4 = i7 + zzmuVar.zza((zzmu<?, ?>) zzmuVar.zzd(t));
        if (!this.zzh) {
            return zza4;
        }
        zzjw<?> zza5 = this.zzq.zza(t);
        int zzb2 = zza5.zza.zzb();
        for (int i15 = i14; i15 < zzb2; i15++) {
            Map.Entry<?, Object> zza6 = zza5.zza.zza(i15);
            i14 += zzjw.zza((zzjy<?>) zza6.getKey(), zza6.getValue());
        }
        for (Map.Entry<?, Object> entry : zza5.zza.zzc()) {
            i14 += zzjw.zza((zzjy<?>) entry.getKey(), entry.getValue());
        }
        return zza4 + i14;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001b. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzme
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
                    zza2 = zzkj.zza(Double.doubleToLongBits(zzmz.zza(t, j)));
                    i2 = i + zza2;
                    break;
                case 1:
                    i = i2 * 53;
                    zza2 = Float.floatToIntBits(zzmz.zzb(t, j));
                    i2 = i + zza2;
                    break;
                case 2:
                    i = i2 * 53;
                    zza2 = zzkj.zza(zzmz.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 3:
                    i = i2 * 53;
                    zza2 = zzkj.zza(zzmz.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 4:
                    i = i2 * 53;
                    zza2 = zzmz.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 5:
                    i = i2 * 53;
                    zza2 = zzkj.zza(zzmz.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 6:
                    i = i2 * 53;
                    zza2 = zzmz.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 7:
                    i = i2 * 53;
                    zza2 = zzkj.zza(zzmz.zzh(t, j));
                    i2 = i + zza2;
                    break;
                case 8:
                    i = i2 * 53;
                    zza2 = ((String) zzmz.zze(t, j)).hashCode();
                    i2 = i + zza2;
                    break;
                case 9:
                    Object zze = zzmz.zze(t, j);
                    if (zze != null) {
                        i5 = zze.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    zza2 = zzmz.zze(t, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 11:
                    i = i2 * 53;
                    zza2 = zzmz.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 12:
                    i = i2 * 53;
                    zza2 = zzmz.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 13:
                    i = i2 * 53;
                    zza2 = zzmz.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 14:
                    i = i2 * 53;
                    zza2 = zzkj.zza(zzmz.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 15:
                    i = i2 * 53;
                    zza2 = zzmz.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 16:
                    i = i2 * 53;
                    zza2 = zzkj.zza(zzmz.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 17:
                    Object zze2 = zzmz.zze(t, j);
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
                    zza2 = zzmz.zze(t, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 50:
                    i = i2 * 53;
                    zza2 = zzmz.zze(t, j).hashCode();
                    i2 = i + zza2;
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzkj.zza(Double.doubleToLongBits(zza(t, j)));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = Float.floatToIntBits(zzb(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzkj.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzkj.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzkj.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzkj.zza(zze(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = ((String) zzmz.zze(t, j)).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzmz.zze(t, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzmz.zze(t, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzkj.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzkj.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzc((zzlq<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzmz.zze(t, j).hashCode();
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
        return ((Integer) zzmz.zze(t, j)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0d43, code lost:
    
        if (r13 == 1048575) goto L529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0d45, code lost:
    
        r28.putInt(r15, r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0d4b, code lost:
    
        r6 = r11.zzl;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0a76, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkp.zzi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0d52, code lost:
    
        if (r6 >= r11.zzm) goto L647;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0d54, code lost:
    
        r3 = (com.google.android.gms.internal.measurement.zzmx) zza((java.lang.Object) r32, r11.zzk[r6], (int) r3, (com.google.android.gms.internal.measurement.zzmu<UT, int>) r11.zzp, (java.lang.Object) r32);
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0d6a, code lost:
    
        if (r3 == null) goto L535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0d6c, code lost:
    
        r11.zzp.zzb((java.lang.Object) r15, (T) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0d71, code lost:
    
        if (r8 != 0) goto L541;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0d75, code lost:
    
        if (r7 != r35) goto L539;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0d7c, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkp.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0d83, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0d7f, code lost:
    
        if (r7 > r35) goto L545;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0d81, code lost:
    
        if (r10 != r8) goto L545;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0d88, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkp.zzg();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x041f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:458:0x0a9e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:557:0x00af. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x094b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x093c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0d22 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0cb7 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v59, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(T t, byte[] bArr, int i, int i2, int i3, zzit zzitVar) throws IOException {
        Unsafe unsafe;
        int i4;
        zzlq<T> zzlqVar;
        int i5;
        int zza2;
        int i6;
        zzlq<T> zzlqVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        zzit zzitVar2;
        int i12;
        zzit zzitVar3;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Unsafe unsafe2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        zzit zzitVar4;
        int i24;
        int i25;
        int i26;
        int zzd;
        int i27;
        int i28;
        int zza3;
        int i29;
        int i30;
        Object obj;
        Unsafe unsafe3;
        Unsafe unsafe4;
        zzkm zzkmVar;
        int i31;
        zzit zzitVar5;
        int i32;
        int i33;
        Unsafe unsafe5;
        int i34;
        int i35;
        int i36;
        int i37;
        Unsafe unsafe6;
        int i38;
        int i39;
        int i40;
        int i41;
        zzit zzitVar6;
        int i42;
        int i43;
        Unsafe unsafe7;
        zzkm zzkmVar2;
        int i44;
        zzit zzitVar7;
        int i45;
        int i46;
        zzit zzitVar8;
        zzkm zzkmVar3;
        int zza4;
        zzlq<T> zzlqVar3 = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i47 = i2;
        int i48 = i3;
        zzit zzitVar9 = zzitVar;
        zzf(t);
        Unsafe unsafe8 = zzb;
        int i49 = i;
        int i50 = 0;
        int i51 = 0;
        int i52 = 0;
        int i53 = -1;
        int i54 = 1048575;
        while (true) {
            if (i49 < i47) {
                int i55 = i49 + 1;
                byte b = bArr2[i49];
                if (b < 0) {
                    int zza5 = zziu.zza(b, bArr2, i55, zzitVar9);
                    i5 = zzitVar9.zza;
                    i55 = zza5;
                } else {
                    i5 = b;
                }
                int i56 = i5 >>> 3;
                int i57 = i5 & 7;
                if (i56 > i53) {
                    zza2 = (i56 < zzlqVar3.zze || i56 > zzlqVar3.zzf) ? -1 : zzlqVar3.zza(i56, i50 / 3);
                } else {
                    zza2 = zzlqVar3.zza(i56);
                }
                int i58 = zza2;
                if (i58 != -1) {
                    int[] iArr = zzlqVar3.zzc;
                    int i59 = iArr[i58 + 1];
                    int i60 = (i59 & 267386880) >>> 20;
                    int i61 = i55;
                    int i62 = i5;
                    long j = i59 & 1048575;
                    if (i60 > 17) {
                        i9 = i52;
                        i10 = i54;
                        zzit zzitVar10 = zzitVar9;
                        int i63 = i62;
                        Unsafe unsafe9 = unsafe8;
                        if (i60 != 27) {
                            if (i60 > 49) {
                                Unsafe unsafe10 = unsafe9;
                                i50 = i58;
                                i23 = i61;
                                int i64 = i63;
                                if (i60 != 50) {
                                    zzitVar2 = zzitVar10;
                                    unsafe = unsafe10;
                                    t2 = t;
                                    Unsafe unsafe11 = zzb;
                                    long j2 = iArr[i50 + 2] & 1048575;
                                    switch (i60) {
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                            zzlqVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 1) {
                                                unsafe11.putObject(t2, j, Double.valueOf(zziu.zza(bArr2, i25)));
                                                i26 = i25 + 8;
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = i26;
                                                if (i49 != i25) {
                                                    i6 = i3;
                                                    i12 = i49;
                                                    break;
                                                } else {
                                                    int i65 = i8;
                                                    int i66 = i7;
                                                    bArr2 = bArr;
                                                    i47 = i2;
                                                    zzitVar9 = zzitVar2;
                                                    i53 = i66;
                                                    i50 = i11;
                                                    i51 = i65;
                                                    i52 = i9;
                                                    i54 = i10;
                                                    unsafe8 = unsafe;
                                                    zzlqVar3 = zzlqVar2;
                                                    i48 = i3;
                                                }
                                            }
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                            zzlqVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 5) {
                                                unsafe11.putObject(t2, j, Float.valueOf(zziu.zzb(bArr2, i25)));
                                                i26 = i25 + 4;
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = i26;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                            zzlqVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zzd = zziu.zzd(bArr2, i25, zzitVar2);
                                                unsafe11.putObject(t2, j, Long.valueOf(zzitVar2.zzb));
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = zzd;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            zzlqVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zzd = zziu.zzc(bArr2, i25, zzitVar2);
                                                unsafe11.putObject(t2, j, Integer.valueOf(zzitVar2.zza));
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = zzd;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            zzlqVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 1) {
                                                unsafe11.putObject(t2, j, Long.valueOf(zziu.zzd(bArr2, i25)));
                                                i26 = i25 + 8;
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = i26;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            zzlqVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 5) {
                                                unsafe11.putObject(t2, j, Integer.valueOf(zziu.zzc(bArr2, i25)));
                                                i26 = i25 + 4;
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = i26;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case 58:
                                            zzlqVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zzd = zziu.zzd(bArr2, i25, zzitVar2);
                                                unsafe11.putObject(t2, j, Boolean.valueOf(zzitVar2.zzb != 0));
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = zzd;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case 59:
                                            zzlqVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 2) {
                                                int zzc = zziu.zzc(bArr2, i25, zzitVar2);
                                                int i67 = zzitVar2.zza;
                                                if (i67 == 0) {
                                                    unsafe11.putObject(t2, j, "");
                                                } else {
                                                    if ((i59 & 536870912) != 0 && !zzna.zzc(bArr2, zzc, zzc + i67)) {
                                                        throw zzkp.zzd();
                                                    }
                                                    unsafe11.putObject(t2, j, new String(bArr2, zzc, i67, zzkj.zza));
                                                    zzc += i67;
                                                }
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = zzc;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case 60:
                                            zzlqVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 2) {
                                                Object zza6 = zzlqVar2.zza((zzlq<T>) t2, i7, i28);
                                                int zza7 = zziu.zza(zza6, zzlqVar2.zze(i28), bArr, i27, i2, zzitVar);
                                                zzlqVar2.zza((zzlq<T>) t2, i7, i28, zza6);
                                                i49 = zza7;
                                                i11 = i28;
                                                i25 = i27;
                                                i7 = i7;
                                                zzlqVar2 = zzlqVar2;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i11 = i28;
                                            i25 = i27;
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                            zzlqVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 2) {
                                                zza3 = zziu.zza(bArr2, i27, zzitVar2);
                                                unsafe11.putObject(t2, j, zzitVar2.zzc);
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = zza3;
                                                i11 = i28;
                                                i25 = i27;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i11 = i28;
                                            i25 = i27;
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                            zzlqVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zza3 = zziu.zzc(bArr2, i27, zzitVar2);
                                                int i68 = zzitVar2.zza;
                                                zzkl zzd2 = zzlqVar2.zzd(i28);
                                                if (zzd2 == null || zzd2.zza(i68)) {
                                                    unsafe11.putObject(t2, j, Integer.valueOf(i68));
                                                    unsafe11.putInt(t2, j2, i7);
                                                } else {
                                                    zzc(t).zza(i8, Long.valueOf(i68));
                                                }
                                                i49 = zza3;
                                                i11 = i28;
                                                i25 = i27;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i11 = i28;
                                            i25 = i27;
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                            zzlqVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zza3 = zziu.zzc(bArr2, i27, zzitVar2);
                                                unsafe11.putObject(t2, j, Integer.valueOf(zzjk.zze(zzitVar2.zza)));
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = zza3;
                                                i11 = i28;
                                                i25 = i27;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i11 = i28;
                                            i25 = i27;
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                            zzlqVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                int zzd3 = zziu.zzd(bArr2, i27, zzitVar2);
                                                unsafe11.putObject(t2, j, Long.valueOf(zzjk.zza(zzitVar2.zzb)));
                                                unsafe11.putInt(t2, j2, i7);
                                                i49 = zzd3;
                                                i11 = i28;
                                                i25 = i27;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i11 = i28;
                                            i25 = i27;
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case 68:
                                            if (i57 == 3) {
                                                zzlqVar2 = this;
                                                i7 = i56;
                                                Object zza8 = zzlqVar2.zza((zzlq<T>) t2, i7, i50);
                                                i49 = zziu.zza(zza8, zzlqVar2.zze(i50), bArr, i23, i2, (i64 & (-8)) | 4, zzitVar);
                                                zzlqVar2.zza((zzlq<T>) t2, i7, i50, zza8);
                                                i11 = i50;
                                                i25 = i23;
                                                i8 = i64;
                                                if (i49 != i25) {
                                                }
                                            }
                                            break;
                                        default:
                                            zzlqVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                    }
                                } else if (i57 == 2) {
                                    Unsafe unsafe12 = zzb;
                                    Object zzf = zzlqVar3.zzf(i50);
                                    zzitVar4 = zzitVar10;
                                    t2 = t;
                                    Object object = unsafe12.getObject(t2, j);
                                    if (zzlqVar3.zzr.zzf(object)) {
                                        Object zzb2 = zzlqVar3.zzr.zzb(zzf);
                                        zzlqVar3.zzr.zza(zzb2, object);
                                        unsafe12.putObject(t2, j, zzb2);
                                        object = zzb2;
                                    }
                                    zzlh<?, ?> zza9 = zzlqVar3.zzr.zza(zzf);
                                    Map<?, ?> zze = zzlqVar3.zzr.zze(object);
                                    int zzc2 = zziu.zzc(bArr2, i23, zzitVar4);
                                    int i69 = zzitVar4.zza;
                                    if (i69 >= 0 && i69 <= i2 - zzc2) {
                                        int i70 = zzc2 + i69;
                                        Object obj2 = zza9.zzb;
                                        Object obj3 = zza9.zzd;
                                        Object obj4 = obj2;
                                        while (zzc2 < i70) {
                                            int i71 = zzc2 + 1;
                                            byte b2 = bArr2[zzc2];
                                            if (b2 < 0) {
                                                i71 = zziu.zza(b2, bArr2, i71, zzitVar4);
                                                b2 = zzitVar4.zza;
                                            }
                                            Object obj5 = obj3;
                                            int i72 = b2 >>> 3;
                                            Object obj6 = obj4;
                                            int i73 = b2 & 7;
                                            if (i72 == 1) {
                                                i29 = i70;
                                                i30 = i64;
                                                obj = obj6;
                                                unsafe3 = unsafe10;
                                                if (i73 == zza9.zza.zza()) {
                                                    zzc2 = zza(bArr, i71, i2, zza9.zza, (Class<?>) null, zzitVar);
                                                    obj4 = zzitVar4.zzc;
                                                    i70 = i29;
                                                    obj3 = obj5;
                                                    i64 = i30;
                                                    unsafe10 = unsafe3;
                                                }
                                            } else if (i72 == 2) {
                                                if (i73 == zza9.zzc.zza()) {
                                                    zzc2 = zza(bArr, i71, i2, zza9.zzc, zza9.zzd.getClass(), zzitVar);
                                                    obj3 = zzitVar4.zzc;
                                                    i70 = i70;
                                                    obj4 = obj6;
                                                    i64 = i64;
                                                } else {
                                                    i29 = i70;
                                                    i30 = i64;
                                                    obj = obj6;
                                                    unsafe3 = unsafe10;
                                                }
                                            } else {
                                                obj3 = obj5;
                                                i29 = i70;
                                                i30 = i64;
                                                obj = obj6;
                                                unsafe3 = unsafe10;
                                                zzc2 = zziu.zza(b2, bArr2, i71, i2, zzitVar4);
                                                i70 = i29;
                                                obj4 = obj;
                                                i64 = i30;
                                                unsafe10 = unsafe3;
                                            }
                                            obj3 = obj5;
                                            zzc2 = zziu.zza(b2, bArr2, i71, i2, zzitVar4);
                                            i70 = i29;
                                            obj4 = obj;
                                            i64 = i30;
                                            unsafe10 = unsafe3;
                                        }
                                        int i74 = i70;
                                        i24 = i64;
                                        unsafe = unsafe10;
                                        Object obj7 = obj4;
                                        if (zzc2 != i74) {
                                            throw zzkp.zzg();
                                        }
                                        zze.put(obj7, obj3);
                                        if (i74 == i23) {
                                            zzlqVar2 = this;
                                            i6 = i3;
                                            i12 = i74;
                                            zzitVar2 = zzitVar4;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i24;
                                        } else {
                                            i48 = i3;
                                            i49 = i74;
                                            zzitVar9 = zzitVar4;
                                            i47 = i2;
                                            i53 = i56;
                                            i52 = i9;
                                            i51 = i24;
                                            i54 = i10;
                                            unsafe8 = unsafe;
                                            zzlqVar3 = this;
                                        }
                                    }
                                } else {
                                    i24 = i64;
                                    zzitVar4 = zzitVar10;
                                    unsafe = unsafe10;
                                    t2 = t;
                                    zzlqVar2 = this;
                                    i6 = i3;
                                    i12 = i23;
                                    zzitVar2 = zzitVar4;
                                    i11 = i50;
                                    i7 = i56;
                                    i8 = i24;
                                }
                            } else {
                                long j3 = i59;
                                Unsafe unsafe13 = zzb;
                                zzkm zzkmVar4 = (zzkm) unsafe13.getObject(t2, j);
                                if (zzkmVar4.zzc()) {
                                    unsafe4 = unsafe9;
                                    zzkmVar = zzkmVar4;
                                } else {
                                    unsafe4 = unsafe9;
                                    zzkmVar = zzkmVar4.zza(zzkmVar4.size() << 1);
                                    unsafe13.putObject(t2, j, zzkmVar);
                                }
                                switch (i60) {
                                    case 18:
                                    case 35:
                                        i31 = i3;
                                        i50 = i58;
                                        zzitVar5 = zzitVar10;
                                        i32 = i61;
                                        i33 = i63;
                                        unsafe5 = unsafe4;
                                        i34 = i2;
                                        if (i57 == 2) {
                                            zzjs zzjsVar = (zzjs) zzkmVar;
                                            i35 = zziu.zzc(bArr2, i32, zzitVar5);
                                            int i75 = zzitVar5.zza;
                                            int i76 = i35 + i75;
                                            if (i76 > bArr2.length) {
                                                throw zzkp.zzi();
                                            }
                                            zzjsVar.zzc(zzjsVar.size() + (i75 / 8));
                                            while (i35 < i76) {
                                                zzjsVar.zza(zziu.zza(bArr2, i35));
                                                i35 += 8;
                                            }
                                            if (i35 != i76) {
                                                throw zzkp.zzi();
                                            }
                                        } else {
                                            if (i57 == 1) {
                                                zzjs zzjsVar2 = (zzjs) zzkmVar;
                                                zzjsVar2.zza(zziu.zza(bArr2, i32));
                                                i35 = i32 + 8;
                                                while (i35 < i34) {
                                                    int zzc3 = zziu.zzc(bArr2, i35, zzitVar5);
                                                    if (i33 == zzitVar5.zza) {
                                                        zzjsVar2.zza(zziu.zza(bArr2, zzc3));
                                                        i35 = zzc3 + 8;
                                                    }
                                                }
                                            }
                                            i36 = i32;
                                            if (i36 == i32) {
                                                i12 = i36;
                                                zzlqVar2 = zzlqVar3;
                                                i6 = i31;
                                                i11 = i50;
                                                unsafe = unsafe5;
                                                i8 = i33;
                                                zzitVar2 = zzitVar5;
                                                i7 = i56;
                                                t2 = t;
                                                break;
                                            } else {
                                                i49 = i36;
                                                i48 = i31;
                                                unsafe8 = unsafe5;
                                                i51 = i33;
                                                i47 = i34;
                                                zzitVar9 = zzitVar5;
                                                i53 = i56;
                                                i52 = i9;
                                                i54 = i10;
                                                t2 = t;
                                            }
                                        }
                                        i36 = i35;
                                        if (i36 == i32) {
                                        }
                                    case 19:
                                    case 36:
                                        i31 = i3;
                                        i50 = i58;
                                        zzitVar5 = zzitVar10;
                                        i32 = i61;
                                        i33 = i63;
                                        unsafe5 = unsafe4;
                                        i34 = i2;
                                        if (i57 == 2) {
                                            zzkc zzkcVar = (zzkc) zzkmVar;
                                            i35 = zziu.zzc(bArr2, i32, zzitVar5);
                                            int i77 = zzitVar5.zza;
                                            int i78 = i35 + i77;
                                            if (i78 > bArr2.length) {
                                                throw zzkp.zzi();
                                            }
                                            zzkcVar.zzc(zzkcVar.size() + (i77 / 4));
                                            while (i35 < i78) {
                                                zzkcVar.zza(zziu.zzb(bArr2, i35));
                                                i35 += 4;
                                            }
                                            if (i35 != i78) {
                                                throw zzkp.zzi();
                                            }
                                        } else {
                                            if (i57 == 5) {
                                                zzkc zzkcVar2 = (zzkc) zzkmVar;
                                                zzkcVar2.zza(zziu.zzb(bArr2, i32));
                                                i35 = i32 + 4;
                                                while (i35 < i34) {
                                                    int zzc4 = zziu.zzc(bArr2, i35, zzitVar5);
                                                    if (i33 == zzitVar5.zza) {
                                                        zzkcVar2.zza(zziu.zzb(bArr2, zzc4));
                                                        i35 = zzc4 + 4;
                                                    }
                                                }
                                            }
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        i36 = i35;
                                        if (i36 == i32) {
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i31 = i3;
                                        i50 = i58;
                                        zzitVar5 = zzitVar10;
                                        i32 = i61;
                                        i33 = i63;
                                        unsafe5 = unsafe4;
                                        i34 = i2;
                                        if (i57 == 2) {
                                            zzlb zzlbVar = (zzlb) zzkmVar;
                                            i35 = zziu.zzc(bArr2, i32, zzitVar5);
                                            int i79 = zzitVar5.zza + i35;
                                            while (i35 < i79) {
                                                i35 = zziu.zzd(bArr2, i35, zzitVar5);
                                                zzlbVar.zza(zzitVar5.zzb);
                                            }
                                            if (i35 != i79) {
                                                throw zzkp.zzi();
                                            }
                                        } else {
                                            if (i57 == 0) {
                                                zzlb zzlbVar2 = (zzlb) zzkmVar;
                                                i35 = zziu.zzd(bArr2, i32, zzitVar5);
                                                zzlbVar2.zza(zzitVar5.zzb);
                                                while (i35 < i34) {
                                                    int zzc5 = zziu.zzc(bArr2, i35, zzitVar5);
                                                    if (i33 == zzitVar5.zza) {
                                                        i35 = zziu.zzd(bArr2, zzc5, zzitVar5);
                                                        zzlbVar2.zza(zzitVar5.zzb);
                                                    }
                                                }
                                            }
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        i36 = i35;
                                        if (i36 == i32) {
                                        }
                                        break;
                                    case 22:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                    case 39:
                                    case 43:
                                        i50 = i58;
                                        zzitVar5 = zzitVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            i36 = zziu.zza(bArr2, i37, (zzkm<?>) zzkmVar, zzitVar5);
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            if (i36 == i32) {
                                            }
                                        } else {
                                            if (i57 == 0) {
                                                i32 = i37;
                                                i31 = i38;
                                                unsafe5 = unsafe6;
                                                i35 = zziu.zza(i33, bArr, i32, i2, (zzkm<?>) zzkmVar, zzitVar);
                                                i36 = i35;
                                                if (i36 == i32) {
                                                }
                                            }
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i50 = i58;
                                        zzitVar5 = zzitVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            zzlb zzlbVar3 = (zzlb) zzkmVar;
                                            i36 = zziu.zzc(bArr2, i37, zzitVar5);
                                            int i80 = zzitVar5.zza;
                                            int i81 = i36 + i80;
                                            if (i81 > bArr2.length) {
                                                throw zzkp.zzi();
                                            }
                                            zzlbVar3.zzd(zzlbVar3.size() + (i80 / 8));
                                            while (i36 < i81) {
                                                zzlbVar3.zza(zziu.zzd(bArr2, i36));
                                                i36 += 8;
                                            }
                                            if (i36 != i81) {
                                                throw zzkp.zzi();
                                            }
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            if (i36 == i32) {
                                            }
                                        } else {
                                            if (i57 == 1) {
                                                zzlb zzlbVar4 = (zzlb) zzkmVar;
                                                zzlbVar4.zza(zziu.zzd(bArr2, i37));
                                                i39 = i37 + 8;
                                                while (i39 < i34) {
                                                    int zzc6 = zziu.zzc(bArr2, i39, zzitVar5);
                                                    if (i33 == zzitVar5.zza) {
                                                        zzlbVar4.zza(zziu.zzd(bArr2, zzc6));
                                                        i39 = zzc6 + 8;
                                                    } else {
                                                        i32 = i37;
                                                        i31 = i38;
                                                        i36 = i39;
                                                        unsafe5 = unsafe6;
                                                        if (i36 == i32) {
                                                        }
                                                    }
                                                }
                                                i32 = i37;
                                                i31 = i38;
                                                i36 = i39;
                                                unsafe5 = unsafe6;
                                                if (i36 == i32) {
                                                }
                                            }
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        break;
                                    case 24:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                    case 41:
                                    case 45:
                                        i50 = i58;
                                        zzitVar5 = zzitVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            zzkh zzkhVar = (zzkh) zzkmVar;
                                            i36 = zziu.zzc(bArr2, i37, zzitVar5);
                                            int i82 = zzitVar5.zza;
                                            int i83 = i36 + i82;
                                            if (i83 > bArr2.length) {
                                                throw zzkp.zzi();
                                            }
                                            zzkhVar.zze(zzkhVar.size() + (i82 / 4));
                                            while (i36 < i83) {
                                                zzkhVar.zzd(zziu.zzc(bArr2, i36));
                                                i36 += 4;
                                            }
                                            if (i36 != i83) {
                                                throw zzkp.zzi();
                                            }
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            if (i36 == i32) {
                                            }
                                        } else {
                                            if (i57 == 5) {
                                                zzkh zzkhVar2 = (zzkh) zzkmVar;
                                                zzkhVar2.zzd(zziu.zzc(bArr2, i37));
                                                i39 = i37 + 4;
                                                while (i39 < i34) {
                                                    int zzc7 = zziu.zzc(bArr2, i39, zzitVar5);
                                                    if (i33 == zzitVar5.zza) {
                                                        zzkhVar2.zzd(zziu.zzc(bArr2, zzc7));
                                                        i39 = zzc7 + 4;
                                                    } else {
                                                        i32 = i37;
                                                        i31 = i38;
                                                        i36 = i39;
                                                        unsafe5 = unsafe6;
                                                        if (i36 == i32) {
                                                        }
                                                    }
                                                }
                                                i32 = i37;
                                                i31 = i38;
                                                i36 = i39;
                                                unsafe5 = unsafe6;
                                                if (i36 == i32) {
                                                }
                                            }
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i50 = i58;
                                        zzitVar5 = zzitVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            zziw zziwVar = (zziw) zzkmVar;
                                            i36 = zziu.zzc(bArr2, i37, zzitVar5);
                                            int i84 = zzitVar5.zza + i36;
                                            while (i36 < i84) {
                                                i36 = zziu.zzd(bArr2, i36, zzitVar5);
                                                zziwVar.zza(zzitVar5.zzb != 0);
                                            }
                                            if (i36 != i84) {
                                                throw zzkp.zzi();
                                            }
                                        } else {
                                            if (i57 == 0) {
                                                zziw zziwVar2 = (zziw) zzkmVar;
                                                i36 = zziu.zzd(bArr2, i37, zzitVar5);
                                                zziwVar2.zza(zzitVar5.zzb != 0);
                                                while (i36 < i34) {
                                                    int zzc8 = zziu.zzc(bArr2, i36, zzitVar5);
                                                    if (i33 == zzitVar5.zza) {
                                                        i36 = zziu.zzd(bArr2, zzc8, zzitVar5);
                                                        zziwVar2.zza(zzitVar5.zzb != 0);
                                                    }
                                                }
                                            }
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        i32 = i37;
                                        i31 = i38;
                                        unsafe5 = unsafe6;
                                        if (i36 == i32) {
                                        }
                                        break;
                                    case 26:
                                        i50 = i58;
                                        zzitVar5 = zzitVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            if ((j3 & 536870912) == 0) {
                                                i36 = zziu.zzc(bArr2, i37, zzitVar5);
                                                int i85 = zzitVar5.zza;
                                                if (i85 < 0) {
                                                    throw zzkp.zzf();
                                                }
                                                if (i85 == 0) {
                                                    zzkmVar.add("");
                                                } else {
                                                    zzkmVar.add(new String(bArr2, i36, i85, zzkj.zza));
                                                    i36 += i85;
                                                }
                                                while (i36 < i34) {
                                                    int zzc9 = zziu.zzc(bArr2, i36, zzitVar5);
                                                    if (i33 == zzitVar5.zza) {
                                                        i36 = zziu.zzc(bArr2, zzc9, zzitVar5);
                                                        int i86 = zzitVar5.zza;
                                                        if (i86 < 0) {
                                                            throw zzkp.zzf();
                                                        }
                                                        if (i86 == 0) {
                                                            zzkmVar.add("");
                                                        } else {
                                                            zzkmVar.add(new String(bArr2, i36, i86, zzkj.zza));
                                                            i36 += i86;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i36 = zziu.zzc(bArr2, i37, zzitVar5);
                                                int i87 = zzitVar5.zza;
                                                if (i87 < 0) {
                                                    throw zzkp.zzf();
                                                }
                                                if (i87 == 0) {
                                                    zzkmVar.add("");
                                                } else {
                                                    int i88 = i36 + i87;
                                                    if (!zzna.zzc(bArr2, i36, i88)) {
                                                        throw zzkp.zzd();
                                                    }
                                                    zzkmVar.add(new String(bArr2, i36, i87, zzkj.zza));
                                                    i36 = i88;
                                                }
                                                while (i36 < i34) {
                                                    int zzc10 = zziu.zzc(bArr2, i36, zzitVar5);
                                                    if (i33 == zzitVar5.zza) {
                                                        i36 = zziu.zzc(bArr2, zzc10, zzitVar5);
                                                        int i89 = zzitVar5.zza;
                                                        if (i89 < 0) {
                                                            throw zzkp.zzf();
                                                        }
                                                        if (i89 == 0) {
                                                            zzkmVar.add("");
                                                        } else {
                                                            int i90 = i36 + i89;
                                                            if (!zzna.zzc(bArr2, i36, i90)) {
                                                                throw zzkp.zzd();
                                                            }
                                                            zzkmVar.add(new String(bArr2, i36, i89, zzkj.zza));
                                                            i36 = i90;
                                                        }
                                                    }
                                                }
                                            }
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            if (i36 == i32) {
                                            }
                                        }
                                        i32 = i37;
                                        i31 = i38;
                                        unsafe5 = unsafe6;
                                        i36 = i32;
                                        if (i36 == i32) {
                                        }
                                        break;
                                    case 27:
                                        i31 = i3;
                                        i40 = i2;
                                        i41 = i58;
                                        zzitVar6 = zzitVar10;
                                        i42 = i61;
                                        i43 = i63;
                                        unsafe7 = unsafe4;
                                        if (i57 == 2) {
                                            zzitVar5 = zzitVar6;
                                            int zzb3 = zziu.zzb(zzlqVar3.zze(i41), i43, bArr, i42, i2, zzkmVar, zzitVar);
                                            i34 = i40;
                                            i50 = i41;
                                            i31 = i31;
                                            unsafe5 = unsafe7;
                                            i33 = i43;
                                            i36 = zzb3;
                                            i32 = i42;
                                            if (i36 == i32) {
                                            }
                                        }
                                        zzitVar5 = zzitVar6;
                                        i33 = i43;
                                        i34 = i40;
                                        unsafe5 = unsafe7;
                                        i32 = i42;
                                        i50 = i41;
                                        i36 = i32;
                                        if (i36 == i32) {
                                        }
                                        break;
                                    case 28:
                                        i31 = i3;
                                        i40 = i2;
                                        zzkm zzkmVar5 = zzkmVar;
                                        i41 = i58;
                                        zzitVar6 = zzitVar10;
                                        i42 = i61;
                                        i43 = i63;
                                        unsafe7 = unsafe4;
                                        if (i57 == 2) {
                                            int zzc11 = zziu.zzc(bArr2, i42, zzitVar6);
                                            int i91 = zzitVar6.zza;
                                            if (i91 < 0) {
                                                throw zzkp.zzf();
                                            }
                                            if (i91 > bArr2.length - zzc11) {
                                                throw zzkp.zzi();
                                            }
                                            if (i91 == 0) {
                                                zzkmVar2 = zzkmVar5;
                                                zzkmVar2.add(zziy.zza);
                                            } else {
                                                zzkmVar2 = zzkmVar5;
                                                zzkmVar2.add(zziy.zza(bArr2, zzc11, i91));
                                                zzc11 += i91;
                                            }
                                            while (zzc11 < i40) {
                                                int zzc12 = zziu.zzc(bArr2, zzc11, zzitVar6);
                                                if (i43 == zzitVar6.zza) {
                                                    zzc11 = zziu.zzc(bArr2, zzc12, zzitVar6);
                                                    int i92 = zzitVar6.zza;
                                                    if (i92 < 0) {
                                                        throw zzkp.zzf();
                                                    }
                                                    if (i92 > bArr2.length - zzc11) {
                                                        throw zzkp.zzi();
                                                    }
                                                    if (i92 == 0) {
                                                        zzkmVar2.add(zziy.zza);
                                                    } else {
                                                        zzkmVar2.add(zziy.zza(bArr2, zzc11, i92));
                                                        zzc11 += i92;
                                                    }
                                                } else {
                                                    i36 = zzc11;
                                                    zzitVar5 = zzitVar6;
                                                    i33 = i43;
                                                    i34 = i40;
                                                    unsafe5 = unsafe7;
                                                    i32 = i42;
                                                    i50 = i41;
                                                    if (i36 == i32) {
                                                    }
                                                }
                                            }
                                            i36 = zzc11;
                                            zzitVar5 = zzitVar6;
                                            i33 = i43;
                                            i34 = i40;
                                            unsafe5 = unsafe7;
                                            i32 = i42;
                                            i50 = i41;
                                            if (i36 == i32) {
                                            }
                                        }
                                        zzitVar5 = zzitVar6;
                                        i33 = i43;
                                        i34 = i40;
                                        unsafe5 = unsafe7;
                                        i32 = i42;
                                        i50 = i41;
                                        i36 = i32;
                                        if (i36 == i32) {
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i44 = i58;
                                        zzitVar7 = zzitVar10;
                                        i45 = i61;
                                        i46 = i63;
                                        if (i57 == 2) {
                                            i31 = i3;
                                            zzitVar8 = zzitVar7;
                                            zza4 = zziu.zza(bArr2, i45, (zzkm<?>) zzkmVar, zzitVar7);
                                            i41 = i44;
                                            i40 = i2;
                                            i42 = i45;
                                            zzkmVar3 = zzkmVar;
                                            unsafe7 = unsafe4;
                                        } else {
                                            if (i57 == 0) {
                                                zzitVar8 = zzitVar7;
                                                i41 = i44;
                                                i40 = i2;
                                                i42 = i45;
                                                i31 = i3;
                                                zzkmVar3 = zzkmVar;
                                                unsafe7 = unsafe4;
                                                zza4 = zziu.zza(i46, bArr, i45, i2, (zzkm<?>) zzkmVar, zzitVar);
                                            }
                                            i31 = i3;
                                            zzitVar5 = zzitVar7;
                                            i50 = i44;
                                            i32 = i45;
                                            i33 = i46;
                                            unsafe5 = unsafe4;
                                            i34 = i2;
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        zzmg.zza(t, i56, zzkmVar3, zzlqVar3.zzd(i41), null, zzlqVar3.zzp);
                                        zzitVar5 = zzitVar8;
                                        i33 = i46;
                                        i36 = zza4;
                                        i34 = i40;
                                        unsafe5 = unsafe7;
                                        i32 = i42;
                                        i50 = i41;
                                        if (i36 == i32) {
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i44 = i58;
                                        zzitVar7 = zzitVar10;
                                        i45 = i61;
                                        i46 = i63;
                                        if (i57 == 2) {
                                            zzkh zzkhVar3 = (zzkh) zzkmVar;
                                            i36 = zziu.zzc(bArr2, i45, zzitVar7);
                                            int i93 = zzitVar7.zza + i36;
                                            while (i36 < i93) {
                                                i36 = zziu.zzc(bArr2, i36, zzitVar7);
                                                zzkhVar3.zzd(zzjk.zze(zzitVar7.zza));
                                            }
                                            if (i36 != i93) {
                                                throw zzkp.zzi();
                                            }
                                        } else {
                                            if (i57 == 0) {
                                                zzkh zzkhVar4 = (zzkh) zzkmVar;
                                                i36 = zziu.zzc(bArr2, i45, zzitVar7);
                                                zzkhVar4.zzd(zzjk.zze(zzitVar7.zza));
                                                while (i36 < i2) {
                                                    int zzc13 = zziu.zzc(bArr2, i36, zzitVar7);
                                                    if (i46 == zzitVar7.zza) {
                                                        i36 = zziu.zzc(bArr2, zzc13, zzitVar7);
                                                        zzkhVar4.zzd(zzjk.zze(zzitVar7.zza));
                                                    }
                                                }
                                            }
                                            i31 = i3;
                                            zzitVar5 = zzitVar7;
                                            i50 = i44;
                                            i32 = i45;
                                            i33 = i46;
                                            unsafe5 = unsafe4;
                                            i34 = i2;
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        i31 = i3;
                                        zzitVar5 = zzitVar7;
                                        i50 = i44;
                                        i32 = i45;
                                        i33 = i46;
                                        unsafe5 = unsafe4;
                                        i34 = i2;
                                        if (i36 == i32) {
                                        }
                                        break;
                                    case 34:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                                        i44 = i58;
                                        zzitVar7 = zzitVar10;
                                        i45 = i61;
                                        if (i57 == 2) {
                                            zzlb zzlbVar5 = (zzlb) zzkmVar;
                                            i36 = zziu.zzc(bArr2, i45, zzitVar7);
                                            int i94 = zzitVar7.zza + i36;
                                            while (i36 < i94) {
                                                i36 = zziu.zzd(bArr2, i36, zzitVar7);
                                                zzlbVar5.zza(zzjk.zza(zzitVar7.zzb));
                                            }
                                            if (i36 != i94) {
                                                throw zzkp.zzi();
                                            }
                                            i31 = i3;
                                            zzitVar5 = zzitVar7;
                                            i50 = i44;
                                            i34 = i2;
                                            i32 = i45;
                                            i33 = i63;
                                            unsafe5 = unsafe4;
                                            if (i36 == i32) {
                                            }
                                        } else if (i57 == 0) {
                                            zzlb zzlbVar6 = (zzlb) zzkmVar;
                                            i36 = zziu.zzd(bArr2, i45, zzitVar7);
                                            zzlbVar6.zza(zzjk.zza(zzitVar7.zzb));
                                            while (true) {
                                                if (i36 < i2) {
                                                    int zzc14 = zziu.zzc(bArr2, i36, zzitVar7);
                                                    i46 = i63;
                                                    if (i46 == zzitVar7.zza) {
                                                        i36 = zziu.zzd(bArr2, zzc14, zzitVar7);
                                                        zzlbVar6.zza(zzjk.zza(zzitVar7.zzb));
                                                        i63 = i46;
                                                    }
                                                } else {
                                                    i46 = i63;
                                                }
                                            }
                                            i31 = i3;
                                            zzitVar5 = zzitVar7;
                                            i50 = i44;
                                            i32 = i45;
                                            i33 = i46;
                                            unsafe5 = unsafe4;
                                            i34 = i2;
                                            if (i36 == i32) {
                                            }
                                        } else {
                                            i31 = i3;
                                            zzitVar5 = zzitVar7;
                                            i50 = i44;
                                            i34 = i2;
                                            i32 = i45;
                                            i33 = i63;
                                            unsafe5 = unsafe4;
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        break;
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                        if (i57 == 3) {
                                            i45 = i61;
                                            i44 = i58;
                                            zzitVar7 = zzitVar10;
                                            i36 = zziu.zza((zzme<?>) zzlqVar3.zze(i58), i63, bArr, i45, i2, (zzkm<Object>) zzkmVar, zzitVar);
                                            i31 = i3;
                                            zzitVar5 = zzitVar7;
                                            i50 = i44;
                                            i34 = i2;
                                            i32 = i45;
                                            i33 = i63;
                                            unsafe5 = unsafe4;
                                            if (i36 == i32) {
                                            }
                                        }
                                        break;
                                    default:
                                        i31 = i3;
                                        i50 = i58;
                                        zzitVar5 = zzitVar10;
                                        i32 = i61;
                                        i33 = i63;
                                        unsafe5 = unsafe4;
                                        i34 = i2;
                                        i36 = i32;
                                        if (i36 == i32) {
                                        }
                                        break;
                                }
                            }
                        } else if (i57 == 2) {
                            zzkm zzkmVar6 = (zzkm) unsafe9.getObject(t2, j);
                            if (!zzkmVar6.zzc()) {
                                int size = zzkmVar6.size();
                                zzkmVar6 = zzkmVar6.zza(size == 0 ? 10 : size << 1);
                                unsafe9.putObject(t2, j, zzkmVar6);
                            }
                            i49 = zziu.zzb(zzlqVar3.zze(i58), i63, bArr, i61, i2, zzkmVar6, zzitVar);
                            zzitVar9 = zzitVar10;
                            i50 = i58;
                            i47 = i2;
                            unsafe8 = unsafe9;
                            i53 = i56;
                            i51 = i63;
                            i52 = i9;
                            i54 = i10;
                            i48 = i3;
                        } else {
                            unsafe = unsafe9;
                            i23 = i61;
                            i50 = i58;
                            zzitVar4 = zzitVar10;
                            i24 = i63;
                            zzlqVar2 = this;
                            i6 = i3;
                            i12 = i23;
                            zzitVar2 = zzitVar4;
                            i11 = i50;
                            i7 = i56;
                            i8 = i24;
                        }
                    } else {
                        int i95 = iArr[i58 + 2];
                        int i96 = 1 << (i95 >>> 20);
                        int i97 = 1048575;
                        int i98 = i95 & 1048575;
                        if (i98 != i54) {
                            if (i54 != 1048575) {
                                unsafe8.putInt(t2, i54, i52);
                                i97 = 1048575;
                            }
                            i10 = i98;
                            i9 = i98 == i97 ? 0 : unsafe8.getInt(t2, i98);
                        } else {
                            i9 = i52;
                            i10 = i54;
                        }
                        switch (i60) {
                            case 0:
                                i15 = i2;
                                i48 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 1) {
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    zzmz.zza(t2, j, zziu.zza(bArr2, i14));
                                    i18 = i14 + 8;
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 1:
                                i15 = i2;
                                i48 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 5) {
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    zzmz.zza((Object) t2, j, zziu.zzb(bArr2, i14));
                                    i18 = i14 + 4;
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 2:
                            case 3:
                                i19 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    int zzd4 = zziu.zzd(bArr2, i14, zzitVar3);
                                    unsafe2.putLong(t, j, zzitVar3.zzb);
                                    i20 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i2;
                                    i49 = zzd4;
                                    i48 = i19;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i52 = i20;
                                }
                            case 4:
                            case 11:
                                i15 = i2;
                                i19 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    i18 = zziu.zzc(bArr2, i14, zzitVar3);
                                    unsafe2.putInt(t2, j, zzitVar3.zza);
                                    i21 = i9 | i96;
                                    i48 = i19;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 5:
                            case 14:
                                i19 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 1) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    unsafe2.putLong(t, j, zziu.zzd(bArr2, i14));
                                    i18 = i14 + 8;
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i2;
                                    i48 = i19;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 6:
                            case 13:
                                i15 = i2;
                                i19 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 5) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    unsafe2.putInt(t2, j, zziu.zzc(bArr2, i14));
                                    i18 = i14 + 4;
                                    i21 = i9 | i96;
                                    i48 = i19;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 7:
                                i15 = i2;
                                i19 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    i18 = zziu.zzd(bArr2, i14, zzitVar3);
                                    zzmz.zzc(t2, j, zzitVar3.zzb != 0);
                                    i21 = i9 | i96;
                                    i48 = i19;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 8:
                                i15 = i2;
                                i19 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 2) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    if (zzg(i59)) {
                                        i18 = zziu.zzb(bArr2, i14, zzitVar3);
                                    } else {
                                        i18 = zziu.zzc(bArr2, i14, zzitVar3);
                                        int i99 = zzitVar3.zza;
                                        if (i99 < 0) {
                                            throw zzkp.zzf();
                                        }
                                        if (i99 == 0) {
                                            zzitVar3.zzc = "";
                                        } else {
                                            zzitVar3.zzc = new String(bArr2, i18, i99, zzkj.zza);
                                            i18 += i99;
                                        }
                                    }
                                    unsafe2.putObject(t2, j, zzitVar3.zzc);
                                    i21 = i9 | i96;
                                    i48 = i19;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 9:
                                i48 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i22 = i62;
                                i14 = i61;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 2) {
                                    i16 = i22;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    Object zza10 = zzlqVar3.zza((zzlq<T>) t2, i13);
                                    i16 = i22;
                                    i18 = zziu.zza(zza10, zzlqVar3.zze(i13), bArr, i14, i2, zzitVar);
                                    zzlqVar3.zza((zzlq<T>) t2, i13, zza10);
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i2;
                                    i48 = i48;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 10:
                                i48 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i22 = i62;
                                i14 = i61;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 2) {
                                    i16 = i22;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    i18 = zziu.zza(bArr2, i14, zzitVar3);
                                    unsafe2.putObject(t2, j, zzitVar3.zzc);
                                    i21 = i9 | i96;
                                    i51 = i22;
                                    unsafe8 = unsafe2;
                                    i47 = i2;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 12:
                                i48 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    int zzc15 = zziu.zzc(bArr2, i14, zzitVar3);
                                    int i100 = zzitVar3.zza;
                                    zzkl zzd5 = zzlqVar3.zzd(i13);
                                    if ((i59 & Integer.MIN_VALUE) == 0 || zzd5 == null || zzd5.zza(i100)) {
                                        unsafe2.putInt(t2, j, i100);
                                        i51 = i16;
                                        unsafe8 = unsafe2;
                                        i47 = i2;
                                        i50 = i13;
                                        zzitVar9 = zzitVar3;
                                        i53 = i17;
                                        i54 = i10;
                                        i52 = i9 | i96;
                                    } else {
                                        zzc(t).zza(i16, Long.valueOf(i100));
                                        i51 = i16;
                                        unsafe8 = unsafe2;
                                        i47 = i2;
                                        i50 = i13;
                                        zzitVar9 = zzitVar3;
                                        i53 = i17;
                                        i52 = i9;
                                        i54 = i10;
                                    }
                                    i49 = zzc15;
                                }
                            case 15:
                                i15 = i2;
                                i48 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    i18 = zziu.zzc(bArr2, i14, zzitVar3);
                                    unsafe2.putInt(t2, j, zzjk.zze(zzitVar3.zza));
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzitVar9 = zzitVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 16:
                                if (i57 != 0) {
                                    zzitVar3 = zzitVar9;
                                    unsafe2 = unsafe8;
                                    i13 = i58;
                                    i17 = i56;
                                    i14 = i61;
                                    i48 = i3;
                                    i16 = i62;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    int zzd6 = zziu.zzd(bArr2, i61, zzitVar9);
                                    unsafe8.putLong(t, j, zzjk.zza(zzitVar9.zzb));
                                    i20 = i9 | i96;
                                    unsafe8 = unsafe8;
                                    i47 = i2;
                                    i48 = i3;
                                    i50 = i58;
                                    zzitVar9 = zzitVar9;
                                    i53 = i56;
                                    i51 = i62;
                                    i54 = i10;
                                    i49 = zzd6;
                                    i52 = i20;
                                }
                            case 17:
                                if (i57 != 3) {
                                    i48 = i3;
                                    zzitVar3 = zzitVar9;
                                    i13 = i58;
                                    i14 = i61;
                                    i16 = i62;
                                    i17 = i56;
                                    unsafe2 = unsafe8;
                                    i6 = i48;
                                    zzlqVar2 = zzlqVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzitVar2 = zzitVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    Object zza11 = zzlqVar3.zza((zzlq<T>) t2, i58);
                                    i49 = zziu.zza(zza11, zzlqVar3.zze(i58), bArr, i61, i2, (i56 << 3) | 4, zzitVar);
                                    zzlqVar3.zza((zzlq<T>) t2, i58, zza11);
                                    i52 = i9 | i96;
                                    i51 = i62;
                                    i50 = i58;
                                    i53 = i56;
                                    i54 = i10;
                                    i47 = i2;
                                    i48 = i3;
                                }
                            default:
                                i48 = i3;
                                zzitVar3 = zzitVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                i6 = i48;
                                zzlqVar2 = zzlqVar3;
                                unsafe = unsafe2;
                                i12 = i14;
                                i11 = i13;
                                zzitVar2 = zzitVar3;
                                i7 = i17;
                                i8 = i16;
                                break;
                        }
                    }
                } else {
                    unsafe = unsafe8;
                    i6 = i48;
                    zzlqVar2 = zzlqVar3;
                    i7 = i56;
                    i8 = i5;
                    i9 = i52;
                    i10 = i54;
                    i11 = 0;
                    zzitVar2 = zzitVar9;
                    i12 = i55;
                }
                if (i8 != i6 || i6 == 0) {
                    if (zzlqVar2.zzh && zzitVar2.zzd != zzjt.zza) {
                        int i101 = i8;
                        i49 = zziu.zza(i8, bArr, i12, i2, t, zzlqVar2.zzg, zzlqVar2.zzp, zzitVar);
                        bArr2 = bArr;
                        i53 = i7;
                        zzitVar9 = zzitVar2;
                        i50 = i11;
                        i51 = i101;
                        i52 = i9;
                        i54 = i10;
                        i47 = i2;
                        zzlqVar3 = zzlqVar2;
                        i48 = i6;
                    } else {
                        int i102 = i8;
                        int i103 = i7;
                        zzlq<T> zzlqVar4 = zzlqVar2;
                        i49 = zziu.zza(i102, bArr, i12, i2, zzc(t), zzitVar);
                        bArr2 = bArr;
                        i47 = i2;
                        zzitVar9 = zzitVar2;
                        i48 = i6;
                        i53 = i103;
                        zzlqVar3 = zzlqVar4;
                        i50 = i11;
                        i51 = i102;
                        i52 = i9;
                        i54 = i10;
                    }
                    unsafe8 = unsafe;
                } else {
                    i49 = i12;
                    i4 = i6;
                    zzlqVar = zzlqVar2;
                    i51 = i8;
                    i52 = i9;
                    i54 = i10;
                }
            } else {
                unsafe = unsafe8;
                i4 = i48;
                zzlqVar = zzlqVar3;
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
        return ((Long) zzmz.zze(t, j)).longValue();
    }

    private final zzkl zzd(int i) {
        return (zzkl) this.zzd[((i / 3) << 1) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:111:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> zzlq<T> zza(Class<T> cls, zzlk zzlkVar, zzlu zzluVar, zzkw zzkwVar, zzmu<?, ?> zzmuVar, zzjv<?> zzjvVar, zzlj zzljVar) {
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
        zzmc zzmcVar;
        int i19;
        int objectFieldOffset;
        int i20;
        String str;
        int i21;
        int i22;
        int i23;
        Field zza2;
        int i24;
        char charAt11;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field zza3;
        Object obj2;
        Field zza4;
        int i28;
        char charAt12;
        int i29;
        char charAt13;
        int i30;
        char charAt14;
        int i31;
        char charAt15;
        if (zzlkVar instanceof zzmc) {
            zzmc zzmcVar2 = (zzmc) zzlkVar;
            String zzd = zzmcVar2.zzd();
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
            int charAt16 = zzd.charAt(i);
            if (charAt16 >= 55296) {
                int i34 = charAt16 & 8191;
                int i35 = 13;
                while (true) {
                    i31 = i33 + 1;
                    charAt15 = zzd.charAt(i33);
                    if (charAt15 < 55296) {
                        break;
                    }
                    i34 |= (charAt15 & 8191) << i35;
                    i35 += 13;
                    i33 = i31;
                }
                charAt16 = i34 | (charAt15 << i35);
                i33 = i31;
            }
            if (charAt16 == 0) {
                i6 = 0;
                charAt = 0;
                charAt2 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 0;
                iArr = zza;
                i2 = 0;
            } else {
                int i36 = i33 + 1;
                int charAt17 = zzd.charAt(i33);
                if (charAt17 >= 55296) {
                    int i37 = charAt17 & 8191;
                    int i38 = 13;
                    while (true) {
                        i14 = i36 + 1;
                        charAt10 = zzd.charAt(i36);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i37 |= (charAt10 & 8191) << i38;
                        i38 += 13;
                        i36 = i14;
                    }
                    charAt17 = i37 | (charAt10 << i38);
                    i36 = i14;
                }
                int i39 = i36 + 1;
                int charAt18 = zzd.charAt(i36);
                if (charAt18 >= 55296) {
                    int i40 = charAt18 & 8191;
                    int i41 = 13;
                    while (true) {
                        i13 = i39 + 1;
                        charAt9 = zzd.charAt(i39);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i40 |= (charAt9 & 8191) << i41;
                        i41 += 13;
                        i39 = i13;
                    }
                    charAt18 = i40 | (charAt9 << i41);
                    i39 = i13;
                }
                int i42 = i39 + 1;
                int charAt19 = zzd.charAt(i39);
                if (charAt19 >= 55296) {
                    int i43 = charAt19 & 8191;
                    int i44 = 13;
                    while (true) {
                        i12 = i42 + 1;
                        charAt8 = zzd.charAt(i42);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i43 |= (charAt8 & 8191) << i44;
                        i44 += 13;
                        i42 = i12;
                    }
                    charAt19 = i43 | (charAt8 << i44);
                    i42 = i12;
                }
                int i45 = i42 + 1;
                int charAt20 = zzd.charAt(i42);
                if (charAt20 >= 55296) {
                    int i46 = charAt20 & 8191;
                    int i47 = 13;
                    while (true) {
                        i11 = i45 + 1;
                        charAt7 = zzd.charAt(i45);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i46 |= (charAt7 & 8191) << i47;
                        i47 += 13;
                        i45 = i11;
                    }
                    charAt20 = i46 | (charAt7 << i47);
                    i45 = i11;
                }
                int i48 = i45 + 1;
                charAt = zzd.charAt(i45);
                if (charAt >= 55296) {
                    int i49 = charAt & 8191;
                    int i50 = 13;
                    while (true) {
                        i10 = i48 + 1;
                        charAt6 = zzd.charAt(i48);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i49 |= (charAt6 & 8191) << i50;
                        i50 += 13;
                        i48 = i10;
                    }
                    charAt = i49 | (charAt6 << i50);
                    i48 = i10;
                }
                int i51 = i48 + 1;
                charAt2 = zzd.charAt(i48);
                if (charAt2 >= 55296) {
                    int i52 = charAt2 & 8191;
                    int i53 = 13;
                    while (true) {
                        i9 = i51 + 1;
                        charAt5 = zzd.charAt(i51);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i52 |= (charAt5 & 8191) << i53;
                        i53 += 13;
                        i51 = i9;
                    }
                    charAt2 = i52 | (charAt5 << i53);
                    i51 = i9;
                }
                int i54 = i51 + 1;
                int charAt21 = zzd.charAt(i51);
                if (charAt21 >= 55296) {
                    int i55 = charAt21 & 8191;
                    int i56 = 13;
                    while (true) {
                        i8 = i54 + 1;
                        charAt4 = zzd.charAt(i54);
                        if (charAt4 < 55296) {
                            break;
                        }
                        i55 |= (charAt4 & 8191) << i56;
                        i56 += 13;
                        i54 = i8;
                    }
                    charAt21 = i55 | (charAt4 << i56);
                    i54 = i8;
                }
                int i57 = i54 + 1;
                int charAt22 = zzd.charAt(i54);
                if (charAt22 >= 55296) {
                    int i58 = charAt22 & 8191;
                    int i59 = 13;
                    while (true) {
                        i7 = i57 + 1;
                        charAt3 = zzd.charAt(i57);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i58 |= (charAt3 & 8191) << i59;
                        i59 += 13;
                        i57 = i7;
                    }
                    charAt22 = i58 | (charAt3 << i59);
                    i57 = i7;
                }
                int[] iArr2 = new int[charAt22 + charAt2 + charAt21];
                int i60 = (charAt17 << 1) + charAt18;
                i2 = charAt17;
                i3 = charAt22;
                i33 = i57;
                i4 = charAt20;
                i5 = charAt19;
                i6 = i60;
                iArr = iArr2;
            }
            Unsafe unsafe = zzb;
            Object[] zze = zzmcVar2.zze();
            Class<?> cls2 = zzmcVar2.zza().getClass();
            int[] iArr3 = new int[charAt * 3];
            Object[] objArr = new Object[charAt << 1];
            int i61 = i3 + charAt2;
            int i62 = i3;
            int i63 = i61;
            int i64 = 0;
            int i65 = 0;
            while (i33 < length) {
                int i66 = i33 + 1;
                int charAt23 = zzd.charAt(i33);
                if (charAt23 >= c) {
                    int i67 = charAt23 & 8191;
                    int i68 = i66;
                    int i69 = 13;
                    while (true) {
                        i30 = i68 + 1;
                        charAt14 = zzd.charAt(i68);
                        if (charAt14 < c) {
                            break;
                        }
                        i67 |= (charAt14 & 8191) << i69;
                        i69 += 13;
                        i68 = i30;
                    }
                    charAt23 = i67 | (charAt14 << i69);
                    i15 = i30;
                } else {
                    i15 = i66;
                }
                int i70 = i15 + 1;
                int charAt24 = zzd.charAt(i15);
                if (charAt24 >= c) {
                    int i71 = charAt24 & 8191;
                    int i72 = i70;
                    int i73 = 13;
                    while (true) {
                        i29 = i72 + 1;
                        charAt13 = zzd.charAt(i72);
                        i16 = length;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i71 |= (charAt13 & 8191) << i73;
                        i73 += 13;
                        i72 = i29;
                        length = i16;
                    }
                    charAt24 = i71 | (charAt13 << i73);
                    i17 = i29;
                } else {
                    i16 = length;
                    i17 = i70;
                }
                int i74 = charAt24 & 255;
                int i75 = i4;
                if ((charAt24 & 1024) != 0) {
                    iArr[i65] = i64;
                    i65++;
                }
                int i76 = i5;
                if (i74 >= 51) {
                    int i77 = i17 + 1;
                    int charAt25 = zzd.charAt(i17);
                    char c2 = 55296;
                    if (charAt25 >= 55296) {
                        int i78 = charAt25 & 8191;
                        int i79 = 13;
                        while (true) {
                            i28 = i77 + 1;
                            charAt12 = zzd.charAt(i77);
                            if (charAt12 < c2) {
                                break;
                            }
                            i78 |= (charAt12 & 8191) << i79;
                            i79 += 13;
                            i77 = i28;
                            c2 = 55296;
                        }
                        charAt25 = i78 | (charAt12 << i79);
                        i77 = i28;
                    }
                    int i80 = i74 - 51;
                    int i81 = i77;
                    if (i80 == 9 || i80 == 17) {
                        i26 = 1;
                        i27 = i6 + 1;
                        objArr[((i64 / 3) << 1) + 1] = zze[i6];
                    } else if (i80 == 12 && (zzmcVar2.zzb().equals(zzmb.PROTO2) || (charAt24 & 2048) != 0)) {
                        i26 = 1;
                        i27 = i6 + 1;
                        objArr[((i64 / 3) << 1) + 1] = zze[i6];
                    } else {
                        i26 = 1;
                        int i82 = charAt25 << i26;
                        obj = zze[i82];
                        if (!(obj instanceof Field)) {
                            zza3 = (Field) obj;
                        } else {
                            zza3 = zza(cls2, (String) obj);
                            zze[i82] = zza3;
                        }
                        int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zza3);
                        int i83 = i82 + 1;
                        obj2 = zze[i83];
                        int i84 = i6;
                        if (!(obj2 instanceof Field)) {
                            zza4 = (Field) obj2;
                        } else {
                            zza4 = zza(cls2, (String) obj2);
                            zze[i83] = zza4;
                        }
                        i21 = (int) unsafe.objectFieldOffset(zza4);
                        str = zzd;
                        objectFieldOffset = objectFieldOffset2;
                        i20 = i84;
                        i23 = 0;
                        zzmcVar = zzmcVar2;
                        i18 = charAt23;
                        i22 = i81;
                    }
                    i6 = i27;
                    int i822 = charAt25 << i26;
                    obj = zze[i822];
                    if (!(obj instanceof Field)) {
                    }
                    int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zza3);
                    int i832 = i822 + 1;
                    obj2 = zze[i832];
                    int i842 = i6;
                    if (!(obj2 instanceof Field)) {
                    }
                    i21 = (int) unsafe.objectFieldOffset(zza4);
                    str = zzd;
                    objectFieldOffset = objectFieldOffset22;
                    i20 = i842;
                    i23 = 0;
                    zzmcVar = zzmcVar2;
                    i18 = charAt23;
                    i22 = i81;
                } else {
                    int i85 = i6 + 1;
                    Field zza5 = zza(cls2, (String) zze[i6]);
                    i18 = charAt23;
                    if (i74 == 9 || i74 == 17) {
                        zzmcVar = zzmcVar2;
                        objArr[((i64 / 3) << 1) + 1] = zza5.getType();
                    } else {
                        if (i74 == 27 || i74 == 49) {
                            zzmcVar = zzmcVar2;
                            i25 = i6 + 2;
                            objArr[((i64 / 3) << 1) + 1] = zze[i85];
                        } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                            zzmcVar = zzmcVar2;
                            if (zzmcVar2.zzb() == zzmb.PROTO2 || (charAt24 & 2048) != 0) {
                                i25 = i6 + 2;
                                objArr[((i64 / 3) << 1) + 1] = zze[i85];
                            }
                        } else if (i74 == 50) {
                            int i86 = i62 + 1;
                            iArr[i62] = i64;
                            int i87 = (i64 / 3) << 1;
                            int i88 = i6 + 2;
                            objArr[i87] = zze[i85];
                            if ((charAt24 & 2048) != 0) {
                                i85 = i6 + 3;
                                objArr[i87 + 1] = zze[i88];
                                zzmcVar = zzmcVar2;
                                i62 = i86;
                            } else {
                                i62 = i86;
                                zzmcVar = zzmcVar2;
                                i19 = i88;
                                objectFieldOffset = (int) unsafe.objectFieldOffset(zza5);
                                if ((charAt24 & 4096) != 0 || i74 > 17) {
                                    i20 = i19;
                                    str = zzd;
                                    i21 = 1048575;
                                    i22 = i17;
                                    i23 = 0;
                                } else {
                                    i22 = i17 + 1;
                                    int charAt26 = zzd.charAt(i17);
                                    if (charAt26 >= 55296) {
                                        int i89 = charAt26 & 8191;
                                        int i90 = 13;
                                        while (true) {
                                            i24 = i22 + 1;
                                            charAt11 = zzd.charAt(i22);
                                            if (charAt11 < 55296) {
                                                break;
                                            }
                                            i89 |= (charAt11 & 8191) << i90;
                                            i90 += 13;
                                            i22 = i24;
                                        }
                                        charAt26 = i89 | (charAt11 << i90);
                                        i22 = i24;
                                    }
                                    int i91 = (i2 << 1) + (charAt26 / 32);
                                    Object obj3 = zze[i91];
                                    if (obj3 instanceof Field) {
                                        zza2 = (Field) obj3;
                                    } else {
                                        zza2 = zza(cls2, (String) obj3);
                                        zze[i91] = zza2;
                                    }
                                    i20 = i19;
                                    str = zzd;
                                    i23 = charAt26 % 32;
                                    i21 = (int) unsafe.objectFieldOffset(zza2);
                                }
                                if (i74 >= 18 && i74 <= 49) {
                                    iArr[i63] = objectFieldOffset;
                                    i63++;
                                }
                            }
                        } else {
                            zzmcVar = zzmcVar2;
                        }
                        i19 = i25;
                        objectFieldOffset = (int) unsafe.objectFieldOffset(zza5);
                        if ((charAt24 & 4096) != 0) {
                        }
                        i20 = i19;
                        str = zzd;
                        i21 = 1048575;
                        i22 = i17;
                        i23 = 0;
                        if (i74 >= 18) {
                            iArr[i63] = objectFieldOffset;
                            i63++;
                        }
                    }
                    i19 = i85;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zza5);
                    if ((charAt24 & 4096) != 0) {
                    }
                    i20 = i19;
                    str = zzd;
                    i21 = 1048575;
                    i22 = i17;
                    i23 = 0;
                    if (i74 >= 18) {
                    }
                }
                int i92 = i64 + 1;
                iArr3[i64] = i18;
                int i93 = i64 + 2;
                Class<?> cls3 = cls2;
                int i94 = i22;
                iArr3[i92] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & 256) != 0 ? 268435456 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | objectFieldOffset;
                i64 += 3;
                iArr3[i93] = (i23 << 20) | i21;
                zzd = str;
                i4 = i75;
                i6 = i20;
                zzmcVar2 = zzmcVar;
                length = i16;
                i5 = i76;
                cls2 = cls3;
                i33 = i94;
                c = 55296;
            }
            return new zzlq<>(iArr3, objArr, i5, i4, zzmcVar2.zza(), false, iArr, i3, i61, zzluVar, zzkwVar, zzmuVar, zzjvVar, zzljVar);
        }
        throw new NoSuchMethodError();
    }

    private final zzme zze(int i) {
        int i2 = (i / 3) << 1;
        zzme zzmeVar = (zzme) this.zzd[i2];
        if (zzmeVar != null) {
            return zzmeVar;
        }
        zzme<T> zza2 = zzma.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zza2;
        return zza2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzmx zzc(Object obj) {
        zzkg zzkgVar = (zzkg) obj;
        zzmx zzmxVar = zzkgVar.zzb;
        if (zzmxVar != zzmx.zzc()) {
            return zzmxVar;
        }
        zzmx zzd = zzmx.zzd();
        zzkgVar.zzb = zzd;
        return zzd;
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzmu<UT, UB> zzmuVar, Object obj2) {
        zzkl zzd;
        int i2 = this.zzc[i];
        Object zze = zzmz.zze(obj, zzc(i) & 1048575);
        return (zze == null || (zzd = zzd(i)) == null) ? ub : (UB) zza(i, i2, this.zzr.zze(zze), zzd, (zzkl) ub, (zzmu<UT, zzkl>) zzmuVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzkl zzklVar, UB ub, zzmu<UT, UB> zzmuVar, Object obj) {
        zzlh<?, ?> zza2 = this.zzr.zza(zzf(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzklVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmuVar.zzc(obj);
                }
                zzjd zzc = zziy.zzc(zzle.zza(zza2, next.getKey(), next.getValue()));
                try {
                    zzle.zza(zzc.zzb(), zza2, next.getKey(), next.getValue());
                    zzmuVar.zza((zzmu<UT, UB>) ub, i2, zzc.zza());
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
        zzme zze = zze(i);
        long zzc = zzc(i) & 1048575;
        if (!zzc((zzlq<T>) t, i)) {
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
        zzme zze = zze(i2);
        if (!zzc((zzlq<T>) t, i, i2)) {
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

    @Override // com.google.android.gms.internal.measurement.zzme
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

    private zzlq(int[] iArr, Object[] objArr, int i, int i2, zzlm zzlmVar, boolean z, int[] iArr2, int i3, int i4, zzlu zzluVar, zzkw zzkwVar, zzmu<?, ?> zzmuVar, zzjv<?> zzjvVar, zzlj zzljVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzlmVar instanceof zzkg;
        this.zzh = zzjvVar != null && zzjvVar.zza(zzlmVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i3;
        this.zzm = i4;
        this.zzn = zzluVar;
        this.zzo = zzkwVar;
        this.zzp = zzmuVar;
        this.zzq = zzjvVar;
        this.zzg = zzlmVar;
        this.zzr = zzljVar;
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zzd(T t) {
        if (zzg(t)) {
            if (t instanceof zzkg) {
                zzkg zzkgVar = (zzkg) t;
                zzkgVar.zzc(Integer.MAX_VALUE);
                zzkgVar.zza = 0;
                zzkgVar.zzcp();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int zzc = zzc(i);
                long j = 1048575 & zzc;
                int i2 = (zzc & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 == 60 || i2 == 68) {
                        if (zzc((zzlq<T>) t, this.zzc[i], i)) {
                            zze(i).zzd(zzb.getObject(t, j));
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
                if (zzc((zzlq<T>) t, i)) {
                    zze(i).zzd(zzb.getObject(t, j));
                }
            }
            this.zzp.zzf(t);
            if (this.zzh) {
                this.zzq.zzc(t);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzc = zzc(i);
            long j = 1048575 & zzc;
            int i2 = this.zzc[i];
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza(t, j, zzmz.zza(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzb(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zzc(t, j, zzmz.zzh(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza(t, j, zzmz.zze(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza(t, j, zzmz.zze(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzc(t2, j));
                        zzb((zzlq<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzc((zzlq<T>) t2, i)) {
                        zzmz.zza((Object) t, j, zzmz.zzd(t2, j));
                        zzb((zzlq<T>) t, i);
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
                    zzmg.zza(this.zzr, t, t2, j);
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
                    if (zzc((zzlq<T>) t2, i2, i)) {
                        zzmz.zza(t, j, zzmz.zze(t2, j));
                        zzb((zzlq<T>) t, i2, i);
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
                case 65:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                    if (zzc((zzlq<T>) t2, i2, i)) {
                        zzmz.zza(t, j, zzmz.zze(t2, j));
                        zzb((zzlq<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzmg.zza(this.zzp, t, t2);
        if (this.zzh) {
            zzmg.zza(this.zzq, t, t2);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x00be. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:218:0x065b A[LOOP:3: B:216:0x0657->B:218:0x065b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0625 A[Catch: all -> 0x0297, TryCatch #3 {all -> 0x0297, blocks: (B:201:0x05f6, B:35:0x0620, B:37:0x0625, B:38:0x062a, B:29:0x00cc, B:52:0x00de, B:54:0x00f0, B:56:0x0102, B:58:0x0113, B:60:0x0124, B:62:0x012e, B:65:0x0135, B:66:0x013b, B:68:0x0148, B:70:0x0159, B:72:0x0166, B:74:0x0177, B:76:0x0182, B:78:0x0193, B:80:0x01a4, B:82:0x01b5, B:84:0x01c6, B:86:0x01d7, B:88:0x01e8, B:90:0x01f9, B:92:0x020b, B:94:0x021b, B:95:0x023c, B:96:0x0225, B:98:0x022d, B:100:0x024d, B:102:0x025f, B:104:0x026d, B:106:0x027b, B:108:0x0289), top: B:200:0x05f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0630 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.measurement.zzmf] */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t, zzmf zzmfVar, zzjt zzjtVar) throws IOException {
        zzmu zzmuVar;
        T t2;
        int i;
        zzmu zzmuVar2;
        T t3;
        zzjv<?> zzjvVar;
        zzjt zzjtVar2;
        Object obj;
        Object obj2;
        T t4 = t;
        zzjt zzjtVar3 = zzjtVar;
        zzjtVar.getClass();
        zzf(t);
        zzmu zzmuVar3 = this.zzp;
        zzjv<?> zzjvVar2 = this.zzq;
        Object obj3 = null;
        zzjw<?> zzjwVar = null;
        while (true) {
            try {
                int zzc = zzmfVar.zzc();
                int zza2 = zza(zzc);
                if (zza2 < 0) {
                    if (zzc == Integer.MAX_VALUE) {
                        for (int i2 = this.zzl; i2 < this.zzm; i2++) {
                            obj3 = zza((Object) t, this.zzk[i2], (int) obj3, (zzmu<UT, int>) zzmuVar3, (Object) t);
                        }
                        if (obj3 != null) {
                            zzmuVar3.zzb((Object) t4, (T) obj3);
                            return;
                        }
                        return;
                    }
                    try {
                        Object zza3 = !this.zzh ? null : zzjvVar2.zza(zzjtVar3, this.zzg, zzc);
                        if (zza3 != null) {
                            if (zzjwVar == null) {
                                zzjwVar = zzjvVar2.zzb(t4);
                            }
                            zzjw<?> zzjwVar2 = zzjwVar;
                            zzmuVar2 = zzmuVar3;
                            t3 = t4;
                            try {
                                obj3 = zzjvVar2.zza(t, zzmfVar, zza3, zzjtVar, zzjwVar2, obj3, zzmuVar2);
                                zzjwVar = zzjwVar2;
                            } catch (Throwable th) {
                                th = th;
                                t2 = t3;
                                zzmuVar = zzmuVar2;
                                for (i = this.zzl; i < this.zzm; i++) {
                                    obj3 = zza((Object) t, this.zzk[i], (int) obj3, (zzmu<UT, int>) zzmuVar, (Object) t);
                                }
                                if (obj3 != null) {
                                    zzmuVar.zzb((Object) t2, (T) obj3);
                                }
                                throw th;
                            }
                        } else {
                            zzmuVar2 = zzmuVar3;
                            t3 = t4;
                            zzmuVar2.zza((zzmf) zzmfVar);
                            if (obj3 == null) {
                                obj3 = zzmuVar2.zzc(t3);
                            }
                            if (!zzmuVar2.zza((zzmu) obj3, (zzmf) zzmfVar, 0)) {
                                int i3 = this.zzl;
                                while (i3 < this.zzm) {
                                    zzmu zzmuVar4 = zzmuVar2;
                                    obj3 = zza((Object) t, this.zzk[i3], (int) obj3, (zzmu<UT, int>) zzmuVar4, (Object) t);
                                    i3++;
                                    t3 = t3;
                                    zzmuVar2 = zzmuVar4;
                                }
                                Object obj4 = t3;
                                zzmu zzmuVar5 = zzmuVar2;
                                if (obj3 != null) {
                                    zzmuVar5.zzb(obj4, obj3);
                                    return;
                                }
                                return;
                            }
                        }
                        t4 = t3;
                        zzmuVar3 = zzmuVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        zzmuVar = zzmuVar3;
                        t2 = t4;
                    }
                } else {
                    zzmuVar = zzmuVar3;
                    t2 = t4;
                    try {
                        int zzc2 = zzc(zza2);
                        switch ((267386880 & zzc2) >>> 20) {
                            case 0:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza(t2, zzc2 & 1048575, zzmfVar.zza());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 1:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzb());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 2:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzl());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 3:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzo());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 4:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzg());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 5:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzk());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 6:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzf());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 7:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zzc(t2, zzc2 & 1048575, zzmfVar.zzs());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 8:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zza((Object) t2, zzc2, (zzmf) zzmfVar);
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 9:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzlm zzlmVar = (zzlm) zza((zzlq<T>) t2, zza2);
                                zzmfVar.zzb(zzlmVar, zze(zza2), zzjtVar2);
                                zza((zzlq<T>) t2, zza2, zzlmVar);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 10:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza(t2, zzc2 & 1048575, zzmfVar.zzp());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 11:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzj());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 12:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                int zze = zzmfVar.zze();
                                zzkl zzd = zzd(zza2);
                                if (zzd != null && !zzd.zza(zze)) {
                                    obj3 = zzmg.zza(t2, zzc, zze, obj2, zzmuVar);
                                    zzmuVar3 = zzmuVar;
                                    zzjvVar2 = zzjvVar;
                                    zzjtVar3 = zzjtVar2;
                                    t4 = t2;
                                    break;
                                }
                                zzmz.zza((Object) t2, zzc2 & 1048575, zze);
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 13:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzh());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 14:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzm());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 15:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzi());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 16:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmz.zza((Object) t2, zzc2 & 1048575, zzmfVar.zzn());
                                zzb((zzlq<T>) t2, zza2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 17:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzlm zzlmVar2 = (zzlm) zza((zzlq<T>) t2, zza2);
                                zzmfVar.zza(zzlmVar2, zze(zza2), zzjtVar2);
                                zza((zzlq<T>) t2, zza2, zzlmVar2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 18:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzc(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 19:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzg(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 20:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzi(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 21:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzq(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 22:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzh(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 23:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzf(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 24:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zze(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 25:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zza(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 26:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                if (zzg(zzc2)) {
                                    zzmfVar.zzo(this.zzo.zza(t2, zzc2 & 1048575));
                                } else {
                                    zzmfVar.zzn(this.zzo.zza(t2, zzc2 & 1048575));
                                }
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 27:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzb(this.zzo.zza(t2, zzc2 & 1048575), zze(zza2), zzjtVar2);
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 28:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzb(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzp(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 30:
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                List zza4 = this.zzo.zza(t2, zzc2 & 1048575);
                                zzmfVar.zzd(zza4);
                                obj3 = zzmg.zza(t, zzc, zza4, zzd(zza2), obj3, zzmuVar);
                                zzmuVar3 = zzmuVar;
                                zzjvVar2 = zzjvVar;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzj(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 32:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzk(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 33:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzl(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 34:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzm(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 35:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzc(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 36:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzg(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 37:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzi(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 38:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzq(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 39:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzh(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 40:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzf(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 41:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zze(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 42:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zza(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 43:
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzmfVar.zzp(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 44:
                                List zza5 = this.zzo.zza(t2, zzc2 & 1048575);
                                zzmfVar.zzd(zza5);
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                obj3 = zzmg.zza(t, zzc, zza5, zzd(zza2), obj3, zzmuVar);
                                zzmuVar3 = zzmuVar;
                                zzjvVar2 = zzjvVar;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                break;
                            case 45:
                                zzmfVar.zzj(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 46:
                                zzmfVar.zzk(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 47:
                                zzmfVar.zzl(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                                zzmfVar.zzm(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                zzmfVar.zza(this.zzo.zza(t2, zzc2 & 1048575), zze(zza2), zzjtVar3);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 50:
                                Object zzf = zzf(zza2);
                                long zzc3 = zzc(zza2) & 1048575;
                                Object zze2 = zzmz.zze(t2, zzc3);
                                if (zze2 == null) {
                                    zze2 = this.zzr.zzb(zzf);
                                    zzmz.zza(t2, zzc3, zze2);
                                } else if (this.zzr.zzf(zze2)) {
                                    Object zzb2 = this.zzr.zzb(zzf);
                                    this.zzr.zza(zzb2, zze2);
                                    zzmz.zza(t2, zzc3, zzb2);
                                    zze2 = zzb2;
                                }
                                zzmfVar.zza(this.zzr.zze(zze2), this.zzr.zza(zzf), zzjtVar3);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                zzmz.zza(t2, zzc2 & 1048575, Double.valueOf(zzmfVar.zza()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                zzmz.zza(t2, zzc2 & 1048575, Float.valueOf(zzmfVar.zzb()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                zzmz.zza(t2, zzc2 & 1048575, Long.valueOf(zzmfVar.zzl()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                zzmz.zza(t2, zzc2 & 1048575, Long.valueOf(zzmfVar.zzo()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 55:
                                zzmz.zza(t2, zzc2 & 1048575, Integer.valueOf(zzmfVar.zzg()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 56:
                                zzmz.zza(t2, zzc2 & 1048575, Long.valueOf(zzmfVar.zzk()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 57:
                                zzmz.zza(t2, zzc2 & 1048575, Integer.valueOf(zzmfVar.zzf()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 58:
                                zzmz.zza(t2, zzc2 & 1048575, Boolean.valueOf(zzmfVar.zzs()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 59:
                                zza((Object) t2, zzc2, (zzmf) zzmfVar);
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 60:
                                zzlm zzlmVar3 = (zzlm) zza((zzlq<T>) t2, zzc, zza2);
                                zzmfVar.zzb(zzlmVar3, zze(zza2), zzjtVar3);
                                zza((zzlq<T>) t2, zzc, zza2, zzlmVar3);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                zzmz.zza(t2, zzc2 & 1048575, zzmfVar.zzp());
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 62:
                                zzmz.zza(t2, zzc2 & 1048575, Integer.valueOf(zzmfVar.zzj()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                int zze3 = zzmfVar.zze();
                                zzkl zzd2 = zzd(zza2);
                                if (zzd2 != null && !zzd2.zza(zze3)) {
                                    obj3 = zzmg.zza(t2, zzc, zze3, obj3, zzmuVar);
                                    t4 = t2;
                                    zzmuVar3 = zzmuVar;
                                    break;
                                }
                                zzmz.zza(t2, zzc2 & 1048575, Integer.valueOf(zze3));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 64:
                                zzmz.zza(t2, zzc2 & 1048575, Integer.valueOf(zzmfVar.zzh()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 65:
                                zzmz.zza(t2, zzc2 & 1048575, Long.valueOf(zzmfVar.zzm()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                zzmz.zza(t2, zzc2 & 1048575, Integer.valueOf(zzmfVar.zzi()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                zzmz.zza(t2, zzc2 & 1048575, Long.valueOf(zzmfVar.zzn()));
                                zzb((zzlq<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                zzjvVar2 = zzjvVar;
                                obj3 = obj2;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                zzmuVar3 = zzmuVar;
                                break;
                            case 68:
                                try {
                                    zzlm zzlmVar4 = (zzlm) zza((zzlq<T>) t2, zzc, zza2);
                                    zzmfVar.zza(zzlmVar4, zze(zza2), zzjtVar3);
                                    zza((zzlq<T>) t2, zzc, zza2, zzlmVar4);
                                    obj2 = obj3;
                                    zzjvVar = zzjvVar2;
                                    zzjtVar2 = zzjtVar3;
                                    zzjvVar2 = zzjvVar;
                                    obj3 = obj2;
                                    zzjtVar3 = zzjtVar2;
                                    t4 = t2;
                                    zzmuVar3 = zzmuVar;
                                } catch (zzko unused) {
                                    obj = obj3;
                                    zzjvVar = zzjvVar2;
                                    zzjtVar2 = zzjtVar3;
                                    obj3 = obj;
                                    zzmuVar.zza((zzmf) zzmfVar);
                                    if (obj3 == null) {
                                        obj3 = zzmuVar.zzc(t2);
                                    }
                                    if (!zzmuVar.zza((zzmu) obj3, (zzmf) zzmfVar, 0)) {
                                        for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                                            obj3 = zza((Object) t, this.zzk[i4], (int) obj3, (zzmu<UT, int>) zzmuVar, (Object) t);
                                        }
                                        if (obj3 != null) {
                                            zzmuVar.zzb((Object) t2, (T) obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    zzmuVar3 = zzmuVar;
                                    zzjvVar2 = zzjvVar;
                                    zzjtVar3 = zzjtVar2;
                                    t4 = t2;
                                }
                            default:
                                obj = obj3;
                                zzjvVar = zzjvVar2;
                                zzjtVar2 = zzjtVar3;
                                if (obj == null) {
                                    try {
                                        obj3 = zzmuVar.zzc(t2);
                                    } catch (zzko unused2) {
                                        obj3 = obj;
                                        zzmuVar.zza((zzmf) zzmfVar);
                                        if (obj3 == null) {
                                        }
                                        if (!zzmuVar.zza((zzmu) obj3, (zzmf) zzmfVar, 0)) {
                                        }
                                        zzmuVar3 = zzmuVar;
                                        zzjvVar2 = zzjvVar;
                                        zzjtVar3 = zzjtVar2;
                                        t4 = t2;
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
                                        if (!zzmuVar.zza((zzmu) obj3, (zzmf) zzmfVar, 0)) {
                                            for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                                                obj3 = zza((Object) t, this.zzk[i5], (int) obj3, (zzmu<UT, int>) zzmuVar, (Object) t);
                                            }
                                            if (obj3 != null) {
                                                zzmuVar.zzb((Object) t2, (T) obj3);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        while (i < this.zzm) {
                                        }
                                        if (obj3 != null) {
                                        }
                                        throw th;
                                    }
                                } catch (zzko unused3) {
                                    zzmuVar.zza((zzmf) zzmfVar);
                                    if (obj3 == null) {
                                    }
                                    if (!zzmuVar.zza((zzmu) obj3, (zzmf) zzmfVar, 0)) {
                                    }
                                    zzmuVar3 = zzmuVar;
                                    zzjvVar2 = zzjvVar;
                                    zzjtVar3 = zzjtVar2;
                                    t4 = t2;
                                }
                                zzmuVar3 = zzmuVar;
                                zzjvVar2 = zzjvVar;
                                zzjtVar3 = zzjtVar2;
                                t4 = t2;
                                break;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        while (i < this.zzm) {
                        }
                        if (obj3 != null) {
                        }
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                zzmuVar = zzmuVar3;
                t2 = t4;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, byte[] bArr, int i, int i2, zzit zzitVar) throws IOException {
        zza((zzlq<T>) t, bArr, i, i2, 0, zzitVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i) {
        if (zzc((zzlq<T>) t2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzme zze = zze(i);
            if (!zzc((zzlq<T>) t, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, zzc, object);
                } else {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(t, zzc, zza2);
                }
                zzb((zzlq<T>) t, i);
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
        if (zzc((zzlq<T>) t2, i2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzme zze = zze(i);
            if (!zzc((zzlq<T>) t, i2, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, zzc, object);
                } else {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(t, zzc, zza2);
                }
                zzb((zzlq<T>) t, i2, i);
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

    private final void zza(Object obj, int i, zzmf zzmfVar) throws IOException {
        if (zzg(i)) {
            zzmz.zza(obj, i & 1048575, zzmfVar.zzr());
        } else if (this.zzi) {
            zzmz.zza(obj, i & 1048575, zzmfVar.zzq());
        } else {
            zzmz.zza(obj, i & 1048575, zzmfVar.zzp());
        }
    }

    private final void zzb(T t, int i) {
        int zzb2 = zzb(i);
        long j = 1048575 & zzb2;
        if (j == 1048575) {
            return;
        }
        zzmz.zza((Object) t, j, (1 << (zzb2 >>> 20)) | zzmz.zzc(t, j));
    }

    private final void zzb(T t, int i, int i2) {
        zzmz.zza((Object) t, zzb(i2) & 1048575, i);
    }

    private final void zza(T t, int i, Object obj) {
        zzb.putObject(t, zzc(i) & 1048575, obj);
        zzb((zzlq<T>) t, i);
    }

    private final void zza(T t, int i, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb((zzlq<T>) t, i, i2);
    }

    private final <K, V> void zza(zznl zznlVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zznlVar.zza(i, this.zzr.zza(zzf(i2)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i, Object obj, zznl zznlVar) throws IOException {
        if (obj instanceof String) {
            zznlVar.zza(i, (String) obj);
        } else {
            zznlVar.zza(i, (zziy) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:320:0x05b5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0b8e  */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t, zznl zznlVar) throws IOException {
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
        boolean z;
        int i7;
        Unsafe unsafe;
        boolean z2;
        Iterator<Map.Entry<?, Object>> it3;
        Map.Entry<?, ?> entry4;
        int length2;
        zznl zznlVar2 = zznlVar;
        int i8 = 267386880;
        int i9 = 1048575;
        if (zznlVar.zza() == 2) {
            zza(this.zzp, t, zznlVar2);
            if (this.zzh) {
                zzjw<?> zza2 = this.zzq.zza(t);
                if (!zza2.zza.isEmpty()) {
                    it3 = zza2.zzc();
                    entry4 = (Map.Entry) it3.next();
                    for (length2 = this.zzc.length - 3; length2 >= 0; length2 -= 3) {
                        int zzc = zzc(length2);
                        int i10 = this.zzc[length2];
                        while (entry4 != null && this.zzq.zza(entry4) > i10) {
                            this.zzq.zza(zznlVar2, entry4);
                            entry4 = it3.hasNext() ? (Map.Entry) it3.next() : null;
                        }
                        switch ((zzc & 267386880) >>> 20) {
                            case 0:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zza(i10, zzmz.zza(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zza(i10, zzmz.zzb(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zzb(i10, zzmz.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zze(i10, zzmz.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zzc(i10, zzmz.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zza(i10, zzmz.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zzb(i10, zzmz.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zza(i10, zzmz.zzh(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zza(i10, zzmz.zze(t, zzc & 1048575), zznlVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zzb(i10, zzmz.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 10:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zza(i10, (zziy) zzmz.zze(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 11:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zzf(i10, zzmz.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zza(i10, zzmz.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zzd(i10, zzmz.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zzc(i10, zzmz.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zze(i10, zzmz.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zzd(i10, zzmz.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (zzc((zzlq<T>) t, length2)) {
                                    zznlVar2.zza(i10, zzmz.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 18:
                                zzmg.zzb(this.zzc[length2], (List<Double>) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 19:
                                zzmg.zzf(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 20:
                                zzmg.zzh(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 21:
                                zzmg.zzn(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 22:
                                zzmg.zzg(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 23:
                                zzmg.zze(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 24:
                                zzmg.zzd(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 25:
                                zzmg.zza(this.zzc[length2], (List<Boolean>) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 26:
                                zzmg.zzb(this.zzc[length2], (List<String>) zzmz.zze(t, zzc & 1048575), zznlVar2);
                                break;
                            case 27:
                                zzmg.zzb(this.zzc[length2], (List<?>) zzmz.zze(t, zzc & 1048575), zznlVar2, (zzme<?>) zze(length2));
                                break;
                            case 28:
                                zzmg.zza(this.zzc[length2], (List<zziy>) zzmz.zze(t, zzc & 1048575), zznlVar2);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                zzmg.zzm(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 30:
                                zzmg.zzc(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                zzmg.zzi(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 32:
                                zzmg.zzj(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 33:
                                zzmg.zzk(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 34:
                                zzmg.zzl(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, false);
                                break;
                            case 35:
                                zzmg.zzb(this.zzc[length2], (List<Double>) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 36:
                                zzmg.zzf(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 37:
                                zzmg.zzh(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 38:
                                zzmg.zzn(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 39:
                                zzmg.zzg(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 40:
                                zzmg.zze(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 41:
                                zzmg.zzd(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 42:
                                zzmg.zza(this.zzc[length2], (List<Boolean>) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 43:
                                zzmg.zzm(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 44:
                                zzmg.zzc(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 45:
                                zzmg.zzi(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 46:
                                zzmg.zzj(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case 47:
                                zzmg.zzk(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                                zzmg.zzl(this.zzc[length2], (List) zzmz.zze(t, zzc & 1048575), zznlVar2, true);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                                zzmg.zza(this.zzc[length2], (List<?>) zzmz.zze(t, zzc & 1048575), zznlVar2, (zzme<?>) zze(length2));
                                break;
                            case 50:
                                zza(zznlVar2, i10, zzmz.zze(t, zzc & 1048575), length2);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zza(i10, zza(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zza(i10, zzb(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zzb(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zze(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zzc(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zza(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zzb(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zza(i10, zze(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zza(i10, zzmz.zze(t, zzc & 1048575), zznlVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 60:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zzb(i10, zzmz.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zza(i10, (zziy) zzmz.zze(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 62:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zzf(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zza(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zzd(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 65:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zzc(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zze(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zzd(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (zzc((zzlq<T>) t, i10, length2)) {
                                    zznlVar2.zza(i10, zzmz.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                    while (entry4 != null) {
                        this.zzq.zza(zznlVar2, entry4);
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
            zzjw<?> zza3 = this.zzq.zza(t);
            if (!zza3.zza.isEmpty()) {
                Iterator<Map.Entry<?, Object>> zzd = zza3.zzd();
                entry = (Map.Entry) zzd.next();
                it = zzd;
                length = this.zzc.length;
                Unsafe unsafe2 = zzb;
                int i11 = 0;
                i = 0;
                int i12 = 1048575;
                while (i < length) {
                    int zzc2 = zzc(i);
                    int[] iArr = this.zzc;
                    int i13 = iArr[i];
                    int i14 = (zzc2 & i8) >>> 20;
                    if (i14 <= 17) {
                        int i15 = iArr[i + 2];
                        int i16 = i15 & i9;
                        if (i16 != i12) {
                            if (i16 == i9) {
                                it2 = it;
                                i11 = 0;
                            } else {
                                it2 = it;
                                i11 = unsafe2.getInt(t, i16);
                            }
                            i12 = i16;
                        } else {
                            it2 = it;
                        }
                        entry2 = entry;
                        i3 = i11;
                        i4 = 1 << (i15 >>> 20);
                        i2 = i12;
                    } else {
                        it2 = it;
                        i2 = i12;
                        entry2 = entry;
                        i3 = i11;
                        i4 = 0;
                    }
                    while (entry2 != null && this.zzq.zza(entry2) <= i13) {
                        this.zzq.zza(zznlVar2, entry2);
                        entry2 = it2.hasNext() ? (Map.Entry) it2.next() : null;
                    }
                    long j = zzc2 & 1048575;
                    switch (i14) {
                        case 0:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zza(i13, zzmz.zza(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zza(i13, zzmz.zzb(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zzb(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zze(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zzc(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zza(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zzb(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zza(i13, zzmz.zzh(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zza(i13, unsafe.getObject(t, j), zznlVar2);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zzb(i13, unsafe.getObject(t, j), zze(i7));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zza(i13, (zziy) unsafe.getObject(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zzf(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zza(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zzd(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zzc(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i7, i5, i3, i4)) {
                                zznlVar2.zze(i13, unsafe.getInt(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            i5 = i2;
                            if (zza((zzlq<T>) t, i7, i2, i3, i4)) {
                                zznlVar2.zzd(i13, unsafe.getLong(t, j));
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            z = false;
                            entry3 = entry2;
                            i7 = i;
                            i6 = length;
                            unsafe = unsafe2;
                            if (zza((zzlq<T>) t, i, i2, i3, i4)) {
                                zznlVar2 = zznlVar;
                                zznlVar2.zza(i13, unsafe.getObject(t, j), zze(i7));
                            } else {
                                zznlVar2 = zznlVar;
                            }
                            i5 = i2;
                            break;
                        case 18:
                            z2 = false;
                            zzmg.zzb(this.zzc[i], (List<Double>) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 19:
                            z2 = false;
                            zzmg.zzf(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 20:
                            z2 = false;
                            zzmg.zzh(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 21:
                            z2 = false;
                            zzmg.zzn(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 22:
                            z2 = false;
                            zzmg.zzg(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 23:
                            z2 = false;
                            zzmg.zze(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 24:
                            z2 = false;
                            zzmg.zzd(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 25:
                            z2 = false;
                            zzmg.zza(this.zzc[i], (List<Boolean>) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 26:
                            zzmg.zzb(this.zzc[i], (List<String>) unsafe2.getObject(t, j), zznlVar2);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 27:
                            zzmg.zzb(this.zzc[i], (List<?>) unsafe2.getObject(t, j), zznlVar2, (zzme<?>) zze(i));
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 28:
                            zzmg.zza(this.zzc[i], (List<zziy>) unsafe2.getObject(t, j), zznlVar2);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                            z2 = false;
                            zzmg.zzm(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 30:
                            z2 = false;
                            zzmg.zzc(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                            z2 = false;
                            zzmg.zzi(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 32:
                            z2 = false;
                            zzmg.zzj(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 33:
                            z2 = false;
                            zzmg.zzk(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 34:
                            z2 = false;
                            zzmg.zzl(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 35:
                            zzmg.zzb(this.zzc[i], (List<Double>) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 36:
                            zzmg.zzf(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 37:
                            zzmg.zzh(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 38:
                            zzmg.zzn(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 39:
                            zzmg.zzg(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 40:
                            zzmg.zze(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 41:
                            zzmg.zzd(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 42:
                            zzmg.zza(this.zzc[i], (List<Boolean>) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 43:
                            zzmg.zzm(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 44:
                            zzmg.zzc(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 45:
                            zzmg.zzi(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 46:
                            zzmg.zzj(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 47:
                            zzmg.zzk(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                            zzmg.zzl(this.zzc[i], (List) unsafe2.getObject(t, j), zznlVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                            zzmg.zza(this.zzc[i], (List<?>) unsafe2.getObject(t, j), zznlVar2, (zzme<?>) zze(i));
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 50:
                            zza(zznlVar2, i13, unsafe2.getObject(t, j), i);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zza(i13, zza(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zza(i13, zzb(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zzb(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zze(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 55:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zzc(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 56:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zza(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 57:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zzb(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 58:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zza(i13, zze(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 59:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zza(i13, unsafe2.getObject(t, j), zznlVar2);
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 60:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zzb(i13, unsafe2.getObject(t, j), zze(i));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zza(i13, (zziy) unsafe2.getObject(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 62:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zzf(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zza(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 64:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zzd(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 65:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zzc(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zze(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zzd(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 68:
                            if (zzc((zzlq<T>) t, i13, i)) {
                                zznlVar2.zza(i13, unsafe2.getObject(t, j), zze(i));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        default:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                    }
                    i = i7 + 3;
                    i11 = i3;
                    unsafe2 = unsafe;
                    i9 = 1048575;
                    it = it2;
                    entry = entry3;
                    length = i6;
                    i12 = i5;
                    i8 = 267386880;
                }
                Iterator<Map.Entry<?, Object>> it4 = it;
                while (entry != null) {
                    this.zzq.zza(zznlVar2, entry);
                    entry = it4.hasNext() ? (Map.Entry) it4.next() : null;
                }
                zza(this.zzp, t, zznlVar2);
            }
        }
        entry = null;
        it = null;
        length = this.zzc.length;
        Unsafe unsafe22 = zzb;
        int i112 = 0;
        i = 0;
        int i122 = 1048575;
        while (i < length) {
        }
        Iterator<Map.Entry<?, Object>> it42 = it;
        while (entry != null) {
        }
        zza(this.zzp, t, zznlVar2);
    }

    private static <UT, UB> void zza(zzmu<UT, UB> zzmuVar, T t, zznl zznlVar) throws IOException {
        zzmuVar.zzb((zzmu<UT, UB>) zzmuVar.zzd(t), zznlVar);
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzc((zzlq<T>) t, i) == zzc((zzlq<T>) t2, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zza(com.google.android.gms.internal.measurement.zzmz.zze(r10, r6), com.google.android.gms.internal.measurement.zzmz.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zza(com.google.android.gms.internal.measurement.zzmz.zze(r10, r6), com.google.android.gms.internal.measurement.zzmz.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zza(com.google.android.gms.internal.measurement.zzmz.zze(r10, r6), com.google.android.gms.internal.measurement.zzmz.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zza(com.google.android.gms.internal.measurement.zzmz.zze(r10, r6), com.google.android.gms.internal.measurement.zzmz.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzh(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzh(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0178, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018b, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmz.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmz.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzmz.zzb(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzmz.zzb(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bf, code lost:
    
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzmz.zza(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzmz.zza(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zza(com.google.android.gms.internal.measurement.zzmz.zze(r10, r6), com.google.android.gms.internal.measurement.zzmz.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c5 A[LOOP:0: B:2:0x0005->B:86:0x01c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c4 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzb(T t, T t2) {
        int length = this.zzc.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int zzc = zzc(i);
                long j = zzc & 1048575;
                switch ((zzc & 267386880) >>> 20) {
                    case 0:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                            return false;
                        }
                        i += 3;
                    case 1:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 2:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 3:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 4:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 5:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 6:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 7:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 8:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 9:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 10:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 11:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 12:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 13:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 14:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 15:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 16:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    case 17:
                        if (zzc(t, t2, i)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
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
                        z = zzmg.zza(zzmz.zze(t, j), zzmz.zze(t2, j));
                        if (z) {
                        }
                        break;
                    case 50:
                        z = zzmg.zza(zzmz.zze(t, j), zzmz.zze(t2, j));
                        if (z) {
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
                        long zzb2 = zzb(i) & 1048575;
                        if (zzmz.zzc(t, zzb2) == zzmz.zzc(t2, zzb2)) {
                            break;
                        }
                        z = false;
                        if (z) {
                        }
                        break;
                    default:
                        if (z) {
                        }
                        break;
                }
            } else {
                if (!this.zzp.zzd(t).equals(this.zzp.zzd(t2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzq.zza(t).equals(this.zzq.zza(t2));
                }
                return true;
            }
        }
    }

    private final boolean zzc(T t, int i) {
        int zzb2 = zzb(i);
        long j = zzb2 & 1048575;
        if (j != 1048575) {
            return (zzmz.zzc(t, j) & (1 << (zzb2 >>> 20))) != 0;
        }
        int zzc = zzc(i);
        long j2 = zzc & 1048575;
        switch ((zzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzmz.zza(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmz.zzb(t, j2)) != 0;
            case 2:
                return zzmz.zzd(t, j2) != 0;
            case 3:
                return zzmz.zzd(t, j2) != 0;
            case 4:
                return zzmz.zzc(t, j2) != 0;
            case 5:
                return zzmz.zzd(t, j2) != 0;
            case 6:
                return zzmz.zzc(t, j2) != 0;
            case 7:
                return zzmz.zzh(t, j2);
            case 8:
                Object zze = zzmz.zze(t, j2);
                if (zze instanceof String) {
                    return !((String) zze).isEmpty();
                }
                if (zze instanceof zziy) {
                    return !zziy.zza.equals(zze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzmz.zze(t, j2) != null;
            case 10:
                return !zziy.zza.equals(zzmz.zze(t, j2));
            case 11:
                return zzmz.zzc(t, j2) != 0;
            case 12:
                return zzmz.zzc(t, j2) != 0;
            case 13:
                return zzmz.zzc(t, j2) != 0;
            case 14:
                return zzmz.zzd(t, j2) != 0;
            case 15:
                return zzmz.zzc(t, j2) != 0;
            case 16:
                return zzmz.zzd(t, j2) != 0;
            case 17:
                return zzmz.zze(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzc((zzlq<T>) t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzme] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzme] */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final boolean zze(T t) {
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
            if ((268435456 & zzc) != 0 && !zza((zzlq<T>) t, i6, i, i2, i10)) {
                return false;
            }
            int i11 = (267386880 & zzc) >>> 20;
            if (i11 == 9 || i11 == 17) {
                if (zza((zzlq<T>) t, i6, i, i2, i10) && !zza((Object) t, zzc, zze(i6))) {
                    return false;
                }
            } else {
                if (i11 != 27) {
                    if (i11 == 60 || i11 == 68) {
                        if (zzc((zzlq<T>) t, i7, i6) && !zza((Object) t, zzc, zze(i6))) {
                            return false;
                        }
                    } else if (i11 != 49) {
                        if (i11 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzd = this.zzr.zzd(zzmz.zze(t, zzc & 1048575));
                            if (zzd.isEmpty()) {
                                continue;
                            } else if (this.zzr.zza(zzf(i6)).zzc.zzb() == zznj.MESSAGE) {
                                ?? r1 = 0;
                                for (Object obj : zzd.values()) {
                                    r1 = r1;
                                    if (r1 == 0) {
                                        r1 = zzma.zza().zza((Class) obj.getClass());
                                    }
                                    if (!r1.zze(obj)) {
                                        return false;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                List list = (List) zzmz.zze(t, zzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    ?? zze = zze(i6);
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (!zze.zze(list.get(i12))) {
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
    private static boolean zza(Object obj, int i, zzme zzmeVar) {
        return zzmeVar.zze(zzmz.zze(obj, i & 1048575));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzkg) {
            return ((zzkg) obj).zzcq();
        }
        return true;
    }

    private final boolean zzc(T t, int i, int i2) {
        return zzmz.zzc(t, (long) (zzb(i2) & 1048575)) == i;
    }

    private static <T> boolean zze(T t, long j) {
        return ((Boolean) zzmz.zze(t, j)).booleanValue();
    }
}
