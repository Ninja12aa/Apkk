package com.google.android.gms.internal.measurement;

import com.huawei.hms.ml.scan.HmsScanBase;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@22.1.2 */
/* loaded from: classes2.dex */
public final class zzlg<T> implements zzlu<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzml.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlc zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlk zzn;
    private final zzkm zzo;
    private final zzmk<?, ?> zzp;
    private final zzji<?> zzq;
    private final zzkv zzr;

    private static <T> double zza(T t, long j) {
        return ((Double) zzml.zze(t, j)).doubleValue();
    }

    private static boolean zzg(int i) {
        return (i & 536870912) != 0;
    }

    private static <T> float zzb(T t, long j) {
        return ((Float) zzml.zze(t, j)).floatValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
    private static int zza(byte[] bArr, int i, int i2, zzms zzmsVar, Class<?> cls, zzij zzijVar) throws IOException {
        switch (zzlf.zza[zzmsVar.ordinal()]) {
            case 1:
                int zzd = zzig.zzd(bArr, i, zzijVar);
                zzijVar.zzc = Boolean.valueOf(zzijVar.zzb != 0);
                return zzd;
            case 2:
                return zzig.zza(bArr, i, zzijVar);
            case 3:
                zzijVar.zzc = Double.valueOf(zzig.zza(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzijVar.zzc = Integer.valueOf(zzig.zzc(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzijVar.zzc = Long.valueOf(zzig.zzd(bArr, i));
                return i + 8;
            case 8:
                zzijVar.zzc = Float.valueOf(zzig.zzb(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int zzc = zzig.zzc(bArr, i, zzijVar);
                zzijVar.zzc = Integer.valueOf(zzijVar.zza);
                return zzc;
            case 12:
            case 13:
                int zzd2 = zzig.zzd(bArr, i, zzijVar);
                zzijVar.zzc = Long.valueOf(zzijVar.zzb);
                return zzd2;
            case 14:
                return zzig.zza(zzlq.zza().zza((Class) cls), bArr, i, i2, zzijVar);
            case 15:
                int zzc2 = zzig.zzc(bArr, i, zzijVar);
                zzijVar.zzc = Integer.valueOf(zziw.zza(zzijVar.zza));
                return zzc2;
            case 16:
                int zzd3 = zzig.zzd(bArr, i, zzijVar);
                zzijVar.zzc = Long.valueOf(zziw.zza(zzijVar.zzb));
                return zzd3;
            case 17:
                return zzig.zzb(bArr, i, zzijVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x005a. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v19 */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(T t) {
        int i;
        int i2;
        int i3;
        boolean z;
        int zza2;
        int zzb2;
        int zzd;
        int zzd2;
        int zzi;
        int zzj;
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
            if (i9 >= zzjn.DOUBLE_LIST_PACKED.zza()) {
                zzjn.SINT64_LIST_PACKED.zza();
            }
            int i13 = i3;
            switch (i9) {
                case 0:
                    z = r9;
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjc.zza(i10, 0.0d);
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    z = r9;
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjc.zza(i10, 0.0f);
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    z = r9;
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjc.zzd(i10, unsafe.getLong(t, j));
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    z = r9;
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjc.zzg(i10, unsafe.getLong(t, j));
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    z = r9;
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjc.zzg(i10, unsafe.getInt(t, j));
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    z = r9;
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zza2 = zzjc.zzc(i10, 0L);
                        i7 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        z = false;
                        zza2 = zzjc.zzf(i10, 0);
                        i7 += zza2;
                        break;
                    }
                    z = false;
                    break;
                case 7:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zzb2 = zzjc.zzb(i10, true);
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 8:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zzik) {
                            zzb2 = zzjc.zzc(i10, (zzik) object);
                        } else {
                            zzb2 = zzjc.zzb(i10, (String) object);
                        }
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 9:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zzb2 = zzlw.zza(i10, unsafe.getObject(t, j), (zzlu<?>) zze(i6));
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 10:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zzb2 = zzjc.zzc(i10, (zzik) unsafe.getObject(t, j));
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 11:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zzb2 = zzjc.zzj(i10, unsafe.getInt(t, j));
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 12:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zzb2 = zzjc.zze(i10, unsafe.getInt(t, j));
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 13:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        i7 += zzjc.zzh(i10, 0);
                    }
                    z = false;
                    break;
                case 14:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zzb2 = zzjc.zze(i10, 0L);
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 15:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zzb2 = zzjc.zzi(i10, unsafe.getInt(t, j));
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 16:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zzb2 = zzjc.zzf(i10, unsafe.getLong(t, j));
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 17:
                    if (zza((zzlg<T>) t, i6, i, i2, i13)) {
                        zzb2 = zzjc.zzb(i10, (zzlc) unsafe.getObject(t, j), zze(i6));
                        i7 += zzb2;
                    }
                    z = false;
                    break;
                case 18:
                    zzd = zzlw.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 19:
                    zzd = zzlw.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 20:
                    zzd = zzlw.zzf(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 21:
                    zzd = zzlw.zzj(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 22:
                    zzd = zzlw.zze(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 23:
                    zzd = zzlw.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 24:
                    zzd = zzlw.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 25:
                    zzd = zzlw.zza(i10, (List<?>) unsafe.getObject(t, j), (boolean) r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 26:
                    zzd = zzlw.zzb(i10, (List) unsafe.getObject(t, j));
                    i7 += zzd;
                    z = r9;
                    break;
                case 27:
                    zzd = zzlw.zzb(i10, (List<?>) unsafe.getObject(t, j), (zzlu<?>) zze(i6));
                    i7 += zzd;
                    z = r9;
                    break;
                case 28:
                    zzd = zzlw.zza(i10, (List<zzik>) unsafe.getObject(t, j));
                    i7 += zzd;
                    z = r9;
                    break;
                case 29:
                    zzd = zzlw.zzi(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 30:
                    zzd = zzlw.zzb(i10, (List<Integer>) unsafe.getObject(t, j), (boolean) r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 31:
                    zzd = zzlw.zzc(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 32:
                    zzd = zzlw.zzd(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 33:
                    zzd = zzlw.zzg(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 34:
                    zzd = zzlw.zzh(i10, (List) unsafe.getObject(t, j), r9);
                    i7 += zzd;
                    z = r9;
                    break;
                case 35:
                    zzd2 = zzlw.zzd((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 36:
                    zzd2 = zzlw.zzc((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 37:
                    zzd2 = zzlw.zzf((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 38:
                    zzd2 = zzlw.zzj((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 39:
                    zzd2 = zzlw.zze((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 40:
                    zzd2 = zzlw.zzd((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 41:
                    zzd2 = zzlw.zzc((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 42:
                    zzd2 = zzlw.zza((List<?>) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 43:
                    zzd2 = zzlw.zzi((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 44:
                    zzd2 = zzlw.zzb((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 45:
                    zzd2 = zzlw.zzc((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 46:
                    zzd2 = zzlw.zzd((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 47:
                    zzd2 = zzlw.zzg((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 48:
                    zzd2 = zzlw.zzh((List) unsafe.getObject(t, j));
                    if (zzd2 > 0) {
                        zzi = zzjc.zzi(i10);
                        zzj = zzjc.zzj(zzd2);
                        i7 += zzi + zzj + zzd2;
                    }
                    z = r9;
                    break;
                case 49:
                    zzd = zzlw.zza(i10, (List<zzlc>) unsafe.getObject(t, j), (zzlu<?>) zze(i6));
                    i7 += zzd;
                    z = r9;
                    break;
                case 50:
                    zzd = this.zzr.zza(i10, unsafe.getObject(t, j), zzf(i6));
                    i7 += zzd;
                    z = r9;
                    break;
                case 51:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zza(i10, 0.0d);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 52:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zza(i10, 0.0f);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 53:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzd(i10, zzd(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 54:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzg(i10, zzd(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 55:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzg(i10, zzc(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 56:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzc(i10, 0L);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 57:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzf(i10, (int) r9);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 58:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzb(i10, true);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 59:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzik) {
                            zzd = zzjc.zzc(i10, (zzik) object2);
                        } else {
                            zzd = zzjc.zzb(i10, (String) object2);
                        }
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 60:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzlw.zza(i10, unsafe.getObject(t, j), (zzlu<?>) zze(i6));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 61:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzc(i10, (zzik) unsafe.getObject(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 62:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzj(i10, zzc(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 63:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zze(i10, zzc(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 64:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzh(i10, (int) r9);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 65:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zze(i10, 0L);
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 66:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzi(i10, zzc(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 67:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzf(i10, zzd(t, j));
                        i7 += zzd;
                    }
                    z = r9;
                    break;
                case 68:
                    if (zzc((zzlg<T>) t, i10, i6)) {
                        zzd = zzjc.zzb(i10, (zzlc) unsafe.getObject(t, j), zze(i6));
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
        zzmk<?, ?> zzmkVar = this.zzp;
        int zza3 = i7 + zzmkVar.zza((zzmk<?, ?>) zzmkVar.zzd(t));
        if (!this.zzh) {
            return zza3;
        }
        zzjm<?> zza4 = this.zzq.zza(t);
        int zza5 = zza4.zza.zza();
        for (int i15 = i14; i15 < zza5; i15++) {
            Map.Entry<?, Object> zza6 = zza4.zza.zza(i15);
            i14 += zzjm.zza((zzjo<?>) zza6.getKey(), zza6.getValue());
        }
        for (Map.Entry<?, Object> entry : zza4.zza.zzb()) {
            i14 += zzjm.zza((zzjo<?>) entry.getKey(), entry.getValue());
        }
        return zza3 + i14;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001b. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzlu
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
                    zza2 = zzjv.zza(Double.doubleToLongBits(zzml.zza(t, j)));
                    i2 = i + zza2;
                    break;
                case 1:
                    i = i2 * 53;
                    zza2 = Float.floatToIntBits(zzml.zzb(t, j));
                    i2 = i + zza2;
                    break;
                case 2:
                    i = i2 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 3:
                    i = i2 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 4:
                    i = i2 * 53;
                    zza2 = zzml.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 5:
                    i = i2 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 6:
                    i = i2 * 53;
                    zza2 = zzml.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 7:
                    i = i2 * 53;
                    zza2 = zzjv.zza(zzml.zzh(t, j));
                    i2 = i + zza2;
                    break;
                case 8:
                    i = i2 * 53;
                    zza2 = ((String) zzml.zze(t, j)).hashCode();
                    i2 = i + zza2;
                    break;
                case 9:
                    Object zze = zzml.zze(t, j);
                    if (zze != null) {
                        i5 = zze.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    zza2 = zzml.zze(t, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 11:
                    i = i2 * 53;
                    zza2 = zzml.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 12:
                    i = i2 * 53;
                    zza2 = zzml.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 13:
                    i = i2 * 53;
                    zza2 = zzml.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 14:
                    i = i2 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 15:
                    i = i2 * 53;
                    zza2 = zzml.zzc(t, j);
                    i2 = i + zza2;
                    break;
                case 16:
                    i = i2 * 53;
                    zza2 = zzjv.zza(zzml.zzd(t, j));
                    i2 = i + zza2;
                    break;
                case 17:
                    Object zze2 = zzml.zze(t, j);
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
                    zza2 = zzml.zze(t, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 50:
                    i = i2 * 53;
                    zza2 = zzml.zze(t, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 51:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjv.zza(Double.doubleToLongBits(zza(t, j)));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = Float.floatToIntBits(zzb(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjv.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjv.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjv.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjv.zza(zze(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = ((String) zzml.zze(t, j)).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzml.zze(t, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzml.zze(t, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjv.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(t, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjv.zza(zzd(t, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzc((zzlg<T>) t, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzml.zze(t, j).hashCode();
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
        return ((Integer) zzml.zze(t, j)).intValue();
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
    
        throw com.google.android.gms.internal.measurement.zzkb.zzi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0d52, code lost:
    
        if (r6 >= r11.zzm) goto L647;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0d54, code lost:
    
        r3 = (com.google.android.gms.internal.measurement.zzmj) zza((java.lang.Object) r32, r11.zzk[r6], (int) r3, (com.google.android.gms.internal.measurement.zzmk<UT, int>) r11.zzp, (java.lang.Object) r32);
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
    
        throw com.google.android.gms.internal.measurement.zzkb.zzg();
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
    
        throw com.google.android.gms.internal.measurement.zzkb.zzg();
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
    public final int zza(T t, byte[] bArr, int i, int i2, int i3, zzij zzijVar) throws IOException {
        Unsafe unsafe;
        int i4;
        zzlg<T> zzlgVar;
        int i5;
        int zza2;
        int i6;
        zzlg<T> zzlgVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        zzij zzijVar2;
        int i12;
        zzij zzijVar3;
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
        zzij zzijVar4;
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
        zzkc zzkcVar;
        int i31;
        zzij zzijVar5;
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
        zzij zzijVar6;
        int i42;
        int i43;
        Unsafe unsafe7;
        zzkc zzkcVar2;
        int i44;
        zzij zzijVar7;
        int i45;
        int i46;
        zzij zzijVar8;
        zzkc zzkcVar3;
        int zza4;
        zzlg<T> zzlgVar3 = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i47 = i2;
        int i48 = i3;
        zzij zzijVar9 = zzijVar;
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
                    int zza5 = zzig.zza(b, bArr2, i55, zzijVar9);
                    i5 = zzijVar9.zza;
                    i55 = zza5;
                } else {
                    i5 = b;
                }
                int i56 = i5 >>> 3;
                int i57 = i5 & 7;
                if (i56 > i53) {
                    zza2 = (i56 < zzlgVar3.zze || i56 > zzlgVar3.zzf) ? -1 : zzlgVar3.zza(i56, i50 / 3);
                } else {
                    zza2 = zzlgVar3.zza(i56);
                }
                int i58 = zza2;
                if (i58 != -1) {
                    int[] iArr = zzlgVar3.zzc;
                    int i59 = iArr[i58 + 1];
                    int i60 = (i59 & 267386880) >>> 20;
                    int i61 = i55;
                    int i62 = i5;
                    long j = i59 & 1048575;
                    if (i60 > 17) {
                        i9 = i52;
                        i10 = i54;
                        zzij zzijVar10 = zzijVar9;
                        int i63 = i62;
                        Unsafe unsafe9 = unsafe8;
                        if (i60 != 27) {
                            if (i60 > 49) {
                                Unsafe unsafe10 = unsafe9;
                                i50 = i58;
                                i23 = i61;
                                int i64 = i63;
                                if (i60 != 50) {
                                    zzijVar2 = zzijVar10;
                                    unsafe = unsafe10;
                                    t2 = t;
                                    Unsafe unsafe11 = zzb;
                                    long j2 = iArr[i50 + 2] & 1048575;
                                    switch (i60) {
                                        case 51:
                                            zzlgVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 1) {
                                                unsafe11.putObject(t2, j, Double.valueOf(zzig.zza(bArr2, i25)));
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
                                                    zzijVar9 = zzijVar2;
                                                    i53 = i66;
                                                    i50 = i11;
                                                    i51 = i65;
                                                    i52 = i9;
                                                    i54 = i10;
                                                    unsafe8 = unsafe;
                                                    zzlgVar3 = zzlgVar2;
                                                    i48 = i3;
                                                }
                                            }
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                        case 52:
                                            zzlgVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 5) {
                                                unsafe11.putObject(t2, j, Float.valueOf(zzig.zzb(bArr2, i25)));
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
                                        case 53:
                                        case 54:
                                            zzlgVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zzd = zzig.zzd(bArr2, i25, zzijVar2);
                                                unsafe11.putObject(t2, j, Long.valueOf(zzijVar2.zzb));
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
                                            zzlgVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zzd = zzig.zzc(bArr2, i25, zzijVar2);
                                                unsafe11.putObject(t2, j, Integer.valueOf(zzijVar2.zza));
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
                                            zzlgVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 1) {
                                                unsafe11.putObject(t2, j, Long.valueOf(zzig.zzd(bArr2, i25)));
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
                                            zzlgVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 5) {
                                                unsafe11.putObject(t2, j, Integer.valueOf(zzig.zzc(bArr2, i25)));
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
                                            zzlgVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zzd = zzig.zzd(bArr2, i25, zzijVar2);
                                                unsafe11.putObject(t2, j, Boolean.valueOf(zzijVar2.zzb != 0));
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
                                            zzlgVar2 = this;
                                            i25 = i23;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 2) {
                                                int zzc = zzig.zzc(bArr2, i25, zzijVar2);
                                                int i67 = zzijVar2.zza;
                                                if (i67 == 0) {
                                                    unsafe11.putObject(t2, j, "");
                                                } else {
                                                    if ((i59 & 536870912) != 0 && !zzmp.zzc(bArr2, zzc, zzc + i67)) {
                                                        throw zzkb.zzd();
                                                    }
                                                    unsafe11.putObject(t2, j, new String(bArr2, zzc, i67, zzjv.zza));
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
                                            zzlgVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 2) {
                                                Object zza6 = zzlgVar2.zza((zzlg<T>) t2, i7, i28);
                                                int zza7 = zzig.zza(zza6, zzlgVar2.zze(i28), bArr, i27, i2, zzijVar);
                                                zzlgVar2.zza((zzlg<T>) t2, i7, i28, zza6);
                                                i49 = zza7;
                                                i11 = i28;
                                                i25 = i27;
                                                i7 = i7;
                                                zzlgVar2 = zzlgVar2;
                                                if (i49 != i25) {
                                                }
                                            }
                                            i11 = i28;
                                            i25 = i27;
                                            i49 = i25;
                                            if (i49 != i25) {
                                            }
                                            break;
                                        case 61:
                                            zzlgVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 2) {
                                                zza3 = zzig.zza(bArr2, i27, zzijVar2);
                                                unsafe11.putObject(t2, j, zzijVar2.zzc);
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
                                        case 63:
                                            zzlgVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zza3 = zzig.zzc(bArr2, i27, zzijVar2);
                                                int i68 = zzijVar2.zza;
                                                zzjx zzd2 = zzlgVar2.zzd(i28);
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
                                        case 66:
                                            zzlgVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                zza3 = zzig.zzc(bArr2, i27, zzijVar2);
                                                unsafe11.putObject(t2, j, Integer.valueOf(zziw.zza(zzijVar2.zza)));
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
                                        case 67:
                                            zzlgVar2 = this;
                                            i27 = i23;
                                            i28 = i50;
                                            i7 = i56;
                                            i8 = i64;
                                            if (i57 == 0) {
                                                int zzd3 = zzig.zzd(bArr2, i27, zzijVar2);
                                                unsafe11.putObject(t2, j, Long.valueOf(zziw.zza(zzijVar2.zzb)));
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
                                                zzlgVar2 = this;
                                                i7 = i56;
                                                Object zza8 = zzlgVar2.zza((zzlg<T>) t2, i7, i50);
                                                i49 = zzig.zza(zza8, zzlgVar2.zze(i50), bArr, i23, i2, (i64 & (-8)) | 4, zzijVar);
                                                zzlgVar2.zza((zzlg<T>) t2, i7, i50, zza8);
                                                i11 = i50;
                                                i25 = i23;
                                                i8 = i64;
                                                if (i49 != i25) {
                                                }
                                            }
                                            break;
                                        default:
                                            zzlgVar2 = this;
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
                                    Object zzf = zzlgVar3.zzf(i50);
                                    zzijVar4 = zzijVar10;
                                    t2 = t;
                                    Object object = unsafe12.getObject(t2, j);
                                    if (zzlgVar3.zzr.zzf(object)) {
                                        Object zzb2 = zzlgVar3.zzr.zzb(zzf);
                                        zzlgVar3.zzr.zza(zzb2, object);
                                        unsafe12.putObject(t2, j, zzb2);
                                        object = zzb2;
                                    }
                                    zzkt<?, ?> zza9 = zzlgVar3.zzr.zza(zzf);
                                    Map<?, ?> zze = zzlgVar3.zzr.zze(object);
                                    int zzc2 = zzig.zzc(bArr2, i23, zzijVar4);
                                    int i69 = zzijVar4.zza;
                                    if (i69 >= 0 && i69 <= i2 - zzc2) {
                                        int i70 = zzc2 + i69;
                                        Object obj2 = zza9.zzb;
                                        Object obj3 = zza9.zzd;
                                        Object obj4 = obj2;
                                        while (zzc2 < i70) {
                                            int i71 = zzc2 + 1;
                                            byte b2 = bArr2[zzc2];
                                            if (b2 < 0) {
                                                i71 = zzig.zza(b2, bArr2, i71, zzijVar4);
                                                b2 = zzijVar4.zza;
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
                                                    zzc2 = zza(bArr, i71, i2, zza9.zza, (Class<?>) null, zzijVar);
                                                    obj4 = zzijVar4.zzc;
                                                    i70 = i29;
                                                    obj3 = obj5;
                                                    i64 = i30;
                                                    unsafe10 = unsafe3;
                                                }
                                            } else if (i72 == 2) {
                                                if (i73 == zza9.zzc.zza()) {
                                                    zzc2 = zza(bArr, i71, i2, zza9.zzc, zza9.zzd.getClass(), zzijVar);
                                                    obj3 = zzijVar4.zzc;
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
                                                zzc2 = zzig.zza(b2, bArr2, i71, i2, zzijVar4);
                                                i70 = i29;
                                                obj4 = obj;
                                                i64 = i30;
                                                unsafe10 = unsafe3;
                                            }
                                            obj3 = obj5;
                                            zzc2 = zzig.zza(b2, bArr2, i71, i2, zzijVar4);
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
                                            throw zzkb.zzg();
                                        }
                                        zze.put(obj7, obj3);
                                        if (i74 == i23) {
                                            zzlgVar2 = this;
                                            i6 = i3;
                                            i12 = i74;
                                            zzijVar2 = zzijVar4;
                                            i11 = i50;
                                            i7 = i56;
                                            i8 = i24;
                                        } else {
                                            i48 = i3;
                                            i49 = i74;
                                            zzijVar9 = zzijVar4;
                                            i47 = i2;
                                            i53 = i56;
                                            i52 = i9;
                                            i51 = i24;
                                            i54 = i10;
                                            unsafe8 = unsafe;
                                            zzlgVar3 = this;
                                        }
                                    }
                                } else {
                                    i24 = i64;
                                    zzijVar4 = zzijVar10;
                                    unsafe = unsafe10;
                                    t2 = t;
                                    zzlgVar2 = this;
                                    i6 = i3;
                                    i12 = i23;
                                    zzijVar2 = zzijVar4;
                                    i11 = i50;
                                    i7 = i56;
                                    i8 = i24;
                                }
                            } else {
                                long j3 = i59;
                                Unsafe unsafe13 = zzb;
                                zzkc zzkcVar4 = (zzkc) unsafe13.getObject(t2, j);
                                if (zzkcVar4.zzc()) {
                                    unsafe4 = unsafe9;
                                    zzkcVar = zzkcVar4;
                                } else {
                                    unsafe4 = unsafe9;
                                    zzkcVar = zzkcVar4.zza(zzkcVar4.size() << 1);
                                    unsafe13.putObject(t2, j, zzkcVar);
                                }
                                switch (i60) {
                                    case 18:
                                    case 35:
                                        i31 = i3;
                                        i50 = i58;
                                        zzijVar5 = zzijVar10;
                                        i32 = i61;
                                        i33 = i63;
                                        unsafe5 = unsafe4;
                                        i34 = i2;
                                        if (i57 == 2) {
                                            zzje zzjeVar = (zzje) zzkcVar;
                                            i35 = zzig.zzc(bArr2, i32, zzijVar5);
                                            int i75 = zzijVar5.zza;
                                            int i76 = i35 + i75;
                                            if (i76 > bArr2.length) {
                                                throw zzkb.zzi();
                                            }
                                            zzjeVar.zzc(zzjeVar.size() + (i75 / 8));
                                            while (i35 < i76) {
                                                zzjeVar.zza(zzig.zza(bArr2, i35));
                                                i35 += 8;
                                            }
                                            if (i35 != i76) {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i57 == 1) {
                                                zzje zzjeVar2 = (zzje) zzkcVar;
                                                zzjeVar2.zza(zzig.zza(bArr2, i32));
                                                i35 = i32 + 8;
                                                while (i35 < i34) {
                                                    int zzc3 = zzig.zzc(bArr2, i35, zzijVar5);
                                                    if (i33 == zzijVar5.zza) {
                                                        zzjeVar2.zza(zzig.zza(bArr2, zzc3));
                                                        i35 = zzc3 + 8;
                                                    }
                                                }
                                            }
                                            i36 = i32;
                                            if (i36 == i32) {
                                                i12 = i36;
                                                zzlgVar2 = zzlgVar3;
                                                i6 = i31;
                                                i11 = i50;
                                                unsafe = unsafe5;
                                                i8 = i33;
                                                zzijVar2 = zzijVar5;
                                                i7 = i56;
                                                t2 = t;
                                                break;
                                            } else {
                                                i49 = i36;
                                                i48 = i31;
                                                unsafe8 = unsafe5;
                                                i51 = i33;
                                                i47 = i34;
                                                zzijVar9 = zzijVar5;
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
                                        zzijVar5 = zzijVar10;
                                        i32 = i61;
                                        i33 = i63;
                                        unsafe5 = unsafe4;
                                        i34 = i2;
                                        if (i57 == 2) {
                                            zzjs zzjsVar = (zzjs) zzkcVar;
                                            i35 = zzig.zzc(bArr2, i32, zzijVar5);
                                            int i77 = zzijVar5.zza;
                                            int i78 = i35 + i77;
                                            if (i78 > bArr2.length) {
                                                throw zzkb.zzi();
                                            }
                                            zzjsVar.zzc(zzjsVar.size() + (i77 / 4));
                                            while (i35 < i78) {
                                                zzjsVar.zza(zzig.zzb(bArr2, i35));
                                                i35 += 4;
                                            }
                                            if (i35 != i78) {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i57 == 5) {
                                                zzjs zzjsVar2 = (zzjs) zzkcVar;
                                                zzjsVar2.zza(zzig.zzb(bArr2, i32));
                                                i35 = i32 + 4;
                                                while (i35 < i34) {
                                                    int zzc4 = zzig.zzc(bArr2, i35, zzijVar5);
                                                    if (i33 == zzijVar5.zza) {
                                                        zzjsVar2.zza(zzig.zzb(bArr2, zzc4));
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
                                        zzijVar5 = zzijVar10;
                                        i32 = i61;
                                        i33 = i63;
                                        unsafe5 = unsafe4;
                                        i34 = i2;
                                        if (i57 == 2) {
                                            zzkn zzknVar = (zzkn) zzkcVar;
                                            i35 = zzig.zzc(bArr2, i32, zzijVar5);
                                            int i79 = zzijVar5.zza + i35;
                                            while (i35 < i79) {
                                                i35 = zzig.zzd(bArr2, i35, zzijVar5);
                                                zzknVar.zza(zzijVar5.zzb);
                                            }
                                            if (i35 != i79) {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i57 == 0) {
                                                zzkn zzknVar2 = (zzkn) zzkcVar;
                                                i35 = zzig.zzd(bArr2, i32, zzijVar5);
                                                zzknVar2.zza(zzijVar5.zzb);
                                                while (i35 < i34) {
                                                    int zzc5 = zzig.zzc(bArr2, i35, zzijVar5);
                                                    if (i33 == zzijVar5.zza) {
                                                        i35 = zzig.zzd(bArr2, zzc5, zzijVar5);
                                                        zzknVar2.zza(zzijVar5.zzb);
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
                                    case 29:
                                    case 39:
                                    case 43:
                                        i50 = i58;
                                        zzijVar5 = zzijVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            i36 = zzig.zza(bArr2, i37, (zzkc<?>) zzkcVar, zzijVar5);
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
                                                i35 = zzig.zza(i33, bArr, i32, i2, (zzkc<?>) zzkcVar, zzijVar);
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
                                        zzijVar5 = zzijVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            zzkn zzknVar3 = (zzkn) zzkcVar;
                                            i36 = zzig.zzc(bArr2, i37, zzijVar5);
                                            int i80 = zzijVar5.zza;
                                            int i81 = i36 + i80;
                                            if (i81 > bArr2.length) {
                                                throw zzkb.zzi();
                                            }
                                            zzknVar3.zzd(zzknVar3.size() + (i80 / 8));
                                            while (i36 < i81) {
                                                zzknVar3.zza(zzig.zzd(bArr2, i36));
                                                i36 += 8;
                                            }
                                            if (i36 != i81) {
                                                throw zzkb.zzi();
                                            }
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            if (i36 == i32) {
                                            }
                                        } else {
                                            if (i57 == 1) {
                                                zzkn zzknVar4 = (zzkn) zzkcVar;
                                                zzknVar4.zza(zzig.zzd(bArr2, i37));
                                                i39 = i37 + 8;
                                                while (i39 < i34) {
                                                    int zzc6 = zzig.zzc(bArr2, i39, zzijVar5);
                                                    if (i33 == zzijVar5.zza) {
                                                        zzknVar4.zza(zzig.zzd(bArr2, zzc6));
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
                                    case 31:
                                    case 41:
                                    case 45:
                                        i50 = i58;
                                        zzijVar5 = zzijVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            zzjw zzjwVar = (zzjw) zzkcVar;
                                            i36 = zzig.zzc(bArr2, i37, zzijVar5);
                                            int i82 = zzijVar5.zza;
                                            int i83 = i36 + i82;
                                            if (i83 > bArr2.length) {
                                                throw zzkb.zzi();
                                            }
                                            zzjwVar.zze(zzjwVar.size() + (i82 / 4));
                                            while (i36 < i83) {
                                                zzjwVar.zzd(zzig.zzc(bArr2, i36));
                                                i36 += 4;
                                            }
                                            if (i36 != i83) {
                                                throw zzkb.zzi();
                                            }
                                            i32 = i37;
                                            i31 = i38;
                                            unsafe5 = unsafe6;
                                            if (i36 == i32) {
                                            }
                                        } else {
                                            if (i57 == 5) {
                                                zzjw zzjwVar2 = (zzjw) zzkcVar;
                                                zzjwVar2.zzd(zzig.zzc(bArr2, i37));
                                                i39 = i37 + 4;
                                                while (i39 < i34) {
                                                    int zzc7 = zzig.zzc(bArr2, i39, zzijVar5);
                                                    if (i33 == zzijVar5.zza) {
                                                        zzjwVar2.zzd(zzig.zzc(bArr2, zzc7));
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
                                        zzijVar5 = zzijVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            zzii zziiVar = (zzii) zzkcVar;
                                            i36 = zzig.zzc(bArr2, i37, zzijVar5);
                                            int i84 = zzijVar5.zza + i36;
                                            while (i36 < i84) {
                                                i36 = zzig.zzd(bArr2, i36, zzijVar5);
                                                zziiVar.zza(zzijVar5.zzb != 0);
                                            }
                                            if (i36 != i84) {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i57 == 0) {
                                                zzii zziiVar2 = (zzii) zzkcVar;
                                                i36 = zzig.zzd(bArr2, i37, zzijVar5);
                                                zziiVar2.zza(zzijVar5.zzb != 0);
                                                while (i36 < i34) {
                                                    int zzc8 = zzig.zzc(bArr2, i36, zzijVar5);
                                                    if (i33 == zzijVar5.zza) {
                                                        i36 = zzig.zzd(bArr2, zzc8, zzijVar5);
                                                        zziiVar2.zza(zzijVar5.zzb != 0);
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
                                        zzijVar5 = zzijVar10;
                                        i37 = i61;
                                        i33 = i63;
                                        unsafe6 = unsafe4;
                                        i34 = i2;
                                        i38 = i3;
                                        if (i57 == 2) {
                                            if ((j3 & 536870912) == 0) {
                                                i36 = zzig.zzc(bArr2, i37, zzijVar5);
                                                int i85 = zzijVar5.zza;
                                                if (i85 < 0) {
                                                    throw zzkb.zzf();
                                                }
                                                if (i85 == 0) {
                                                    zzkcVar.add("");
                                                } else {
                                                    zzkcVar.add(new String(bArr2, i36, i85, zzjv.zza));
                                                    i36 += i85;
                                                }
                                                while (i36 < i34) {
                                                    int zzc9 = zzig.zzc(bArr2, i36, zzijVar5);
                                                    if (i33 == zzijVar5.zza) {
                                                        i36 = zzig.zzc(bArr2, zzc9, zzijVar5);
                                                        int i86 = zzijVar5.zza;
                                                        if (i86 < 0) {
                                                            throw zzkb.zzf();
                                                        }
                                                        if (i86 == 0) {
                                                            zzkcVar.add("");
                                                        } else {
                                                            zzkcVar.add(new String(bArr2, i36, i86, zzjv.zza));
                                                            i36 += i86;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i36 = zzig.zzc(bArr2, i37, zzijVar5);
                                                int i87 = zzijVar5.zza;
                                                if (i87 < 0) {
                                                    throw zzkb.zzf();
                                                }
                                                if (i87 == 0) {
                                                    zzkcVar.add("");
                                                } else {
                                                    int i88 = i36 + i87;
                                                    if (!zzmp.zzc(bArr2, i36, i88)) {
                                                        throw zzkb.zzd();
                                                    }
                                                    zzkcVar.add(new String(bArr2, i36, i87, zzjv.zza));
                                                    i36 = i88;
                                                }
                                                while (i36 < i34) {
                                                    int zzc10 = zzig.zzc(bArr2, i36, zzijVar5);
                                                    if (i33 == zzijVar5.zza) {
                                                        i36 = zzig.zzc(bArr2, zzc10, zzijVar5);
                                                        int i89 = zzijVar5.zza;
                                                        if (i89 < 0) {
                                                            throw zzkb.zzf();
                                                        }
                                                        if (i89 == 0) {
                                                            zzkcVar.add("");
                                                        } else {
                                                            int i90 = i36 + i89;
                                                            if (!zzmp.zzc(bArr2, i36, i90)) {
                                                                throw zzkb.zzd();
                                                            }
                                                            zzkcVar.add(new String(bArr2, i36, i89, zzjv.zza));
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
                                        zzijVar6 = zzijVar10;
                                        i42 = i61;
                                        i43 = i63;
                                        unsafe7 = unsafe4;
                                        if (i57 == 2) {
                                            zzijVar5 = zzijVar6;
                                            int zzb3 = zzig.zzb(zzlgVar3.zze(i41), i43, bArr, i42, i2, zzkcVar, zzijVar);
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
                                        zzijVar5 = zzijVar6;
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
                                        zzkc zzkcVar5 = zzkcVar;
                                        i41 = i58;
                                        zzijVar6 = zzijVar10;
                                        i42 = i61;
                                        i43 = i63;
                                        unsafe7 = unsafe4;
                                        if (i57 == 2) {
                                            int zzc11 = zzig.zzc(bArr2, i42, zzijVar6);
                                            int i91 = zzijVar6.zza;
                                            if (i91 < 0) {
                                                throw zzkb.zzf();
                                            }
                                            if (i91 > bArr2.length - zzc11) {
                                                throw zzkb.zzi();
                                            }
                                            if (i91 == 0) {
                                                zzkcVar2 = zzkcVar5;
                                                zzkcVar2.add(zzik.zza);
                                            } else {
                                                zzkcVar2 = zzkcVar5;
                                                zzkcVar2.add(zzik.zza(bArr2, zzc11, i91));
                                                zzc11 += i91;
                                            }
                                            while (zzc11 < i40) {
                                                int zzc12 = zzig.zzc(bArr2, zzc11, zzijVar6);
                                                if (i43 == zzijVar6.zza) {
                                                    zzc11 = zzig.zzc(bArr2, zzc12, zzijVar6);
                                                    int i92 = zzijVar6.zza;
                                                    if (i92 < 0) {
                                                        throw zzkb.zzf();
                                                    }
                                                    if (i92 > bArr2.length - zzc11) {
                                                        throw zzkb.zzi();
                                                    }
                                                    if (i92 == 0) {
                                                        zzkcVar2.add(zzik.zza);
                                                    } else {
                                                        zzkcVar2.add(zzik.zza(bArr2, zzc11, i92));
                                                        zzc11 += i92;
                                                    }
                                                } else {
                                                    i36 = zzc11;
                                                    zzijVar5 = zzijVar6;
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
                                            zzijVar5 = zzijVar6;
                                            i33 = i43;
                                            i34 = i40;
                                            unsafe5 = unsafe7;
                                            i32 = i42;
                                            i50 = i41;
                                            if (i36 == i32) {
                                            }
                                        }
                                        zzijVar5 = zzijVar6;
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
                                        zzijVar7 = zzijVar10;
                                        i45 = i61;
                                        i46 = i63;
                                        if (i57 == 2) {
                                            i31 = i3;
                                            zzijVar8 = zzijVar7;
                                            zza4 = zzig.zza(bArr2, i45, (zzkc<?>) zzkcVar, zzijVar7);
                                            i41 = i44;
                                            i40 = i2;
                                            i42 = i45;
                                            zzkcVar3 = zzkcVar;
                                            unsafe7 = unsafe4;
                                        } else {
                                            if (i57 == 0) {
                                                zzijVar8 = zzijVar7;
                                                i41 = i44;
                                                i40 = i2;
                                                i42 = i45;
                                                i31 = i3;
                                                zzkcVar3 = zzkcVar;
                                                unsafe7 = unsafe4;
                                                zza4 = zzig.zza(i46, bArr, i45, i2, (zzkc<?>) zzkcVar, zzijVar);
                                            }
                                            i31 = i3;
                                            zzijVar5 = zzijVar7;
                                            i50 = i44;
                                            i32 = i45;
                                            i33 = i46;
                                            unsafe5 = unsafe4;
                                            i34 = i2;
                                            i36 = i32;
                                            if (i36 == i32) {
                                            }
                                        }
                                        zzlw.zza(t, i56, zzkcVar3, zzlgVar3.zzd(i41), null, zzlgVar3.zzp);
                                        zzijVar5 = zzijVar8;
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
                                        zzijVar7 = zzijVar10;
                                        i45 = i61;
                                        i46 = i63;
                                        if (i57 == 2) {
                                            zzjw zzjwVar3 = (zzjw) zzkcVar;
                                            i36 = zzig.zzc(bArr2, i45, zzijVar7);
                                            int i93 = zzijVar7.zza + i36;
                                            while (i36 < i93) {
                                                i36 = zzig.zzc(bArr2, i36, zzijVar7);
                                                zzjwVar3.zzd(zziw.zza(zzijVar7.zza));
                                            }
                                            if (i36 != i93) {
                                                throw zzkb.zzi();
                                            }
                                        } else {
                                            if (i57 == 0) {
                                                zzjw zzjwVar4 = (zzjw) zzkcVar;
                                                i36 = zzig.zzc(bArr2, i45, zzijVar7);
                                                zzjwVar4.zzd(zziw.zza(zzijVar7.zza));
                                                while (i36 < i2) {
                                                    int zzc13 = zzig.zzc(bArr2, i36, zzijVar7);
                                                    if (i46 == zzijVar7.zza) {
                                                        i36 = zzig.zzc(bArr2, zzc13, zzijVar7);
                                                        zzjwVar4.zzd(zziw.zza(zzijVar7.zza));
                                                    }
                                                }
                                            }
                                            i31 = i3;
                                            zzijVar5 = zzijVar7;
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
                                        zzijVar5 = zzijVar7;
                                        i50 = i44;
                                        i32 = i45;
                                        i33 = i46;
                                        unsafe5 = unsafe4;
                                        i34 = i2;
                                        if (i36 == i32) {
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        i44 = i58;
                                        zzijVar7 = zzijVar10;
                                        i45 = i61;
                                        if (i57 == 2) {
                                            zzkn zzknVar5 = (zzkn) zzkcVar;
                                            i36 = zzig.zzc(bArr2, i45, zzijVar7);
                                            int i94 = zzijVar7.zza + i36;
                                            while (i36 < i94) {
                                                i36 = zzig.zzd(bArr2, i36, zzijVar7);
                                                zzknVar5.zza(zziw.zza(zzijVar7.zzb));
                                            }
                                            if (i36 != i94) {
                                                throw zzkb.zzi();
                                            }
                                            i31 = i3;
                                            zzijVar5 = zzijVar7;
                                            i50 = i44;
                                            i34 = i2;
                                            i32 = i45;
                                            i33 = i63;
                                            unsafe5 = unsafe4;
                                            if (i36 == i32) {
                                            }
                                        } else if (i57 == 0) {
                                            zzkn zzknVar6 = (zzkn) zzkcVar;
                                            i36 = zzig.zzd(bArr2, i45, zzijVar7);
                                            zzknVar6.zza(zziw.zza(zzijVar7.zzb));
                                            while (true) {
                                                if (i36 < i2) {
                                                    int zzc14 = zzig.zzc(bArr2, i36, zzijVar7);
                                                    i46 = i63;
                                                    if (i46 == zzijVar7.zza) {
                                                        i36 = zzig.zzd(bArr2, zzc14, zzijVar7);
                                                        zzknVar6.zza(zziw.zza(zzijVar7.zzb));
                                                        i63 = i46;
                                                    }
                                                } else {
                                                    i46 = i63;
                                                }
                                            }
                                            i31 = i3;
                                            zzijVar5 = zzijVar7;
                                            i50 = i44;
                                            i32 = i45;
                                            i33 = i46;
                                            unsafe5 = unsafe4;
                                            i34 = i2;
                                            if (i36 == i32) {
                                            }
                                        } else {
                                            i31 = i3;
                                            zzijVar5 = zzijVar7;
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
                                    case 49:
                                        if (i57 == 3) {
                                            i45 = i61;
                                            i44 = i58;
                                            zzijVar7 = zzijVar10;
                                            i36 = zzig.zza(zzlgVar3.zze(i58), i63, bArr, i45, i2, (zzkc<?>) zzkcVar, zzijVar);
                                            i31 = i3;
                                            zzijVar5 = zzijVar7;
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
                                        zzijVar5 = zzijVar10;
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
                            zzkc zzkcVar6 = (zzkc) unsafe9.getObject(t2, j);
                            if (!zzkcVar6.zzc()) {
                                int size = zzkcVar6.size();
                                zzkcVar6 = zzkcVar6.zza(size == 0 ? 10 : size << 1);
                                unsafe9.putObject(t2, j, zzkcVar6);
                            }
                            i49 = zzig.zzb(zzlgVar3.zze(i58), i63, bArr, i61, i2, zzkcVar6, zzijVar);
                            zzijVar9 = zzijVar10;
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
                            zzijVar4 = zzijVar10;
                            i24 = i63;
                            zzlgVar2 = this;
                            i6 = i3;
                            i12 = i23;
                            zzijVar2 = zzijVar4;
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
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 1) {
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    zzml.zza(t2, j, zzig.zza(bArr2, i14));
                                    i18 = i14 + 8;
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 1:
                                i15 = i2;
                                i48 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 5) {
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    zzml.zza((Object) t2, j, zzig.zzb(bArr2, i14));
                                    i18 = i14 + 4;
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 2:
                            case 3:
                                i19 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    int zzd4 = zzig.zzd(bArr2, i14, zzijVar3);
                                    unsafe2.putLong(t, j, zzijVar3.zzb);
                                    i20 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i2;
                                    i49 = zzd4;
                                    i48 = i19;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i52 = i20;
                                }
                            case 4:
                            case 11:
                                i15 = i2;
                                i19 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    i18 = zzig.zzc(bArr2, i14, zzijVar3);
                                    unsafe2.putInt(t2, j, zzijVar3.zza);
                                    i21 = i9 | i96;
                                    i48 = i19;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 5:
                            case 14:
                                i19 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 1) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    unsafe2.putLong(t, j, zzig.zzd(bArr2, i14));
                                    i18 = i14 + 8;
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i2;
                                    i48 = i19;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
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
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 5) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    unsafe2.putInt(t2, j, zzig.zzc(bArr2, i14));
                                    i18 = i14 + 4;
                                    i21 = i9 | i96;
                                    i48 = i19;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 7:
                                i15 = i2;
                                i19 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    i18 = zzig.zzd(bArr2, i14, zzijVar3);
                                    zzml.zzc(t2, j, zzijVar3.zzb != 0);
                                    i21 = i9 | i96;
                                    i48 = i19;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 8:
                                i15 = i2;
                                i19 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 2) {
                                    i48 = i19;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    if (zzg(i59)) {
                                        i18 = zzig.zzb(bArr2, i14, zzijVar3);
                                    } else {
                                        i18 = zzig.zzc(bArr2, i14, zzijVar3);
                                        int i99 = zzijVar3.zza;
                                        if (i99 < 0) {
                                            throw zzkb.zzf();
                                        }
                                        if (i99 == 0) {
                                            zzijVar3.zzc = "";
                                        } else {
                                            zzijVar3.zzc = new String(bArr2, i18, i99, zzjv.zza);
                                            i18 += i99;
                                        }
                                    }
                                    unsafe2.putObject(t2, j, zzijVar3.zzc);
                                    i21 = i9 | i96;
                                    i48 = i19;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 9:
                                i48 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i22 = i62;
                                i14 = i61;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 2) {
                                    i16 = i22;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    Object zza10 = zzlgVar3.zza((zzlg<T>) t2, i13);
                                    i16 = i22;
                                    i18 = zzig.zza(zza10, zzlgVar3.zze(i13), bArr, i14, i2, zzijVar);
                                    zzlgVar3.zza((zzlg<T>) t2, i13, zza10);
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i2;
                                    i48 = i48;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 10:
                                i48 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i22 = i62;
                                i14 = i61;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 2) {
                                    i16 = i22;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    i18 = zzig.zza(bArr2, i14, zzijVar3);
                                    unsafe2.putObject(t2, j, zzijVar3.zzc);
                                    i21 = i9 | i96;
                                    i51 = i22;
                                    unsafe8 = unsafe2;
                                    i47 = i2;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 12:
                                i48 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    int zzc15 = zzig.zzc(bArr2, i14, zzijVar3);
                                    int i100 = zzijVar3.zza;
                                    zzjx zzd5 = zzlgVar3.zzd(i13);
                                    if ((i59 & Integer.MIN_VALUE) == 0 || zzd5 == null || zzd5.zza(i100)) {
                                        unsafe2.putInt(t2, j, i100);
                                        i51 = i16;
                                        unsafe8 = unsafe2;
                                        i47 = i2;
                                        i50 = i13;
                                        zzijVar9 = zzijVar3;
                                        i53 = i17;
                                        i54 = i10;
                                        i52 = i9 | i96;
                                    } else {
                                        zzc(t).zza(i16, Long.valueOf(i100));
                                        i51 = i16;
                                        unsafe8 = unsafe2;
                                        i47 = i2;
                                        i50 = i13;
                                        zzijVar9 = zzijVar3;
                                        i53 = i17;
                                        i52 = i9;
                                        i54 = i10;
                                    }
                                    i49 = zzc15;
                                }
                            case 15:
                                i15 = i2;
                                i48 = i3;
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                if (i57 != 0) {
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    i18 = zzig.zzc(bArr2, i14, zzijVar3);
                                    unsafe2.putInt(t2, j, zziw.zza(zzijVar3.zza));
                                    i21 = i9 | i96;
                                    unsafe8 = unsafe2;
                                    i47 = i15;
                                    i50 = i13;
                                    zzijVar9 = zzijVar3;
                                    i53 = i17;
                                    i51 = i16;
                                    i54 = i10;
                                    i49 = i18;
                                    i52 = i21;
                                }
                            case 16:
                                if (i57 != 0) {
                                    zzijVar3 = zzijVar9;
                                    unsafe2 = unsafe8;
                                    i13 = i58;
                                    i17 = i56;
                                    i14 = i61;
                                    i48 = i3;
                                    i16 = i62;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    int zzd6 = zzig.zzd(bArr2, i61, zzijVar9);
                                    unsafe8.putLong(t, j, zziw.zza(zzijVar9.zzb));
                                    i20 = i9 | i96;
                                    unsafe8 = unsafe8;
                                    i47 = i2;
                                    i48 = i3;
                                    i50 = i58;
                                    zzijVar9 = zzijVar9;
                                    i53 = i56;
                                    i51 = i62;
                                    i54 = i10;
                                    i49 = zzd6;
                                    i52 = i20;
                                }
                            case 17:
                                if (i57 != 3) {
                                    i48 = i3;
                                    zzijVar3 = zzijVar9;
                                    i13 = i58;
                                    i14 = i61;
                                    i16 = i62;
                                    i17 = i56;
                                    unsafe2 = unsafe8;
                                    i6 = i48;
                                    zzlgVar2 = zzlgVar3;
                                    unsafe = unsafe2;
                                    i12 = i14;
                                    i11 = i13;
                                    zzijVar2 = zzijVar3;
                                    i7 = i17;
                                    i8 = i16;
                                    break;
                                } else {
                                    Object zza11 = zzlgVar3.zza((zzlg<T>) t2, i58);
                                    i49 = zzig.zza(zza11, zzlgVar3.zze(i58), bArr, i61, i2, (i56 << 3) | 4, zzijVar);
                                    zzlgVar3.zza((zzlg<T>) t2, i58, zza11);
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
                                zzijVar3 = zzijVar9;
                                i13 = i58;
                                i14 = i61;
                                i16 = i62;
                                i17 = i56;
                                unsafe2 = unsafe8;
                                i6 = i48;
                                zzlgVar2 = zzlgVar3;
                                unsafe = unsafe2;
                                i12 = i14;
                                i11 = i13;
                                zzijVar2 = zzijVar3;
                                i7 = i17;
                                i8 = i16;
                                break;
                        }
                    }
                } else {
                    unsafe = unsafe8;
                    i6 = i48;
                    zzlgVar2 = zzlgVar3;
                    i7 = i56;
                    i8 = i5;
                    i9 = i52;
                    i10 = i54;
                    i11 = 0;
                    zzijVar2 = zzijVar9;
                    i12 = i55;
                }
                if (i8 != i6 || i6 == 0) {
                    if (zzlgVar2.zzh && zzijVar2.zzd != zzjg.zza) {
                        int i101 = i8;
                        i49 = zzig.zza(i8, bArr, i12, i2, t, zzlgVar2.zzg, zzlgVar2.zzp, zzijVar);
                        bArr2 = bArr;
                        i53 = i7;
                        zzijVar9 = zzijVar2;
                        i50 = i11;
                        i51 = i101;
                        i52 = i9;
                        i54 = i10;
                        i47 = i2;
                        zzlgVar3 = zzlgVar2;
                        i48 = i6;
                    } else {
                        int i102 = i8;
                        int i103 = i7;
                        zzlg<T> zzlgVar4 = zzlgVar2;
                        i49 = zzig.zza(i102, bArr, i12, i2, zzc(t), zzijVar);
                        bArr2 = bArr;
                        i47 = i2;
                        zzijVar9 = zzijVar2;
                        i48 = i6;
                        i53 = i103;
                        zzlgVar3 = zzlgVar4;
                        i50 = i11;
                        i51 = i102;
                        i52 = i9;
                        i54 = i10;
                    }
                    unsafe8 = unsafe;
                } else {
                    i49 = i12;
                    i4 = i6;
                    zzlgVar = zzlgVar2;
                    i51 = i8;
                    i52 = i9;
                    i54 = i10;
                }
            } else {
                unsafe = unsafe8;
                i4 = i48;
                zzlgVar = zzlgVar3;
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
        return ((Long) zzml.zze(t, j)).longValue();
    }

    private final zzjx zzd(int i) {
        return (zzjx) this.zzd[((i / 3) << 1) + 1];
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
    public static <T> zzlg<T> zza(Class<T> cls, zzla zzlaVar, zzlk zzlkVar, zzkm zzkmVar, zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzkv zzkvVar) {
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
        zzls zzlsVar;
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
        if (zzlaVar instanceof zzls) {
            zzls zzlsVar2 = (zzls) zzlaVar;
            String zzd = zzlsVar2.zzd();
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
                int i34 = charAt16 & HmsScanBase.ALL_SCAN_TYPE;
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
                    int i37 = charAt17 & HmsScanBase.ALL_SCAN_TYPE;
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
                    int i40 = charAt18 & HmsScanBase.ALL_SCAN_TYPE;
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
                    int i43 = charAt19 & HmsScanBase.ALL_SCAN_TYPE;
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
                    int i46 = charAt20 & HmsScanBase.ALL_SCAN_TYPE;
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
                    int i49 = charAt & HmsScanBase.ALL_SCAN_TYPE;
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
                    int i52 = charAt2 & HmsScanBase.ALL_SCAN_TYPE;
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
                    int i55 = charAt21 & HmsScanBase.ALL_SCAN_TYPE;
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
                    int i58 = charAt22 & HmsScanBase.ALL_SCAN_TYPE;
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
            Object[] zze = zzlsVar2.zze();
            Class<?> cls2 = zzlsVar2.zza().getClass();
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
                    int i67 = charAt23 & HmsScanBase.ALL_SCAN_TYPE;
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
                    int i71 = charAt24 & HmsScanBase.ALL_SCAN_TYPE;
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
                        int i78 = charAt25 & HmsScanBase.ALL_SCAN_TYPE;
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
                    } else if (i80 == 12 && (zzlsVar2.zzb().equals(zzln.PROTO2) || (charAt24 & 2048) != 0)) {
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
                        zzlsVar = zzlsVar2;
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
                    zzlsVar = zzlsVar2;
                    i18 = charAt23;
                    i22 = i81;
                } else {
                    int i85 = i6 + 1;
                    Field zza5 = zza(cls2, (String) zze[i6]);
                    i18 = charAt23;
                    if (i74 == 9 || i74 == 17) {
                        zzlsVar = zzlsVar2;
                        objArr[((i64 / 3) << 1) + 1] = zza5.getType();
                    } else {
                        if (i74 == 27 || i74 == 49) {
                            zzlsVar = zzlsVar2;
                            i25 = i6 + 2;
                            objArr[((i64 / 3) << 1) + 1] = zze[i85];
                        } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                            zzlsVar = zzlsVar2;
                            if (zzlsVar2.zzb() == zzln.PROTO2 || (charAt24 & 2048) != 0) {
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
                                zzlsVar = zzlsVar2;
                                i62 = i86;
                            } else {
                                i62 = i86;
                                zzlsVar = zzlsVar2;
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
                                        int i89 = charAt26 & HmsScanBase.ALL_SCAN_TYPE;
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
                            zzlsVar = zzlsVar2;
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
                zzlsVar2 = zzlsVar;
                length = i16;
                i5 = i76;
                cls2 = cls3;
                i33 = i94;
                c = 55296;
            }
            return new zzlg<>(iArr3, objArr, i5, i4, zzlsVar2.zza(), false, iArr, i3, i61, zzlkVar, zzkmVar, zzmkVar, zzjiVar, zzkvVar);
        }
        throw new NoSuchMethodError();
    }

    private final zzlu zze(int i) {
        int i2 = (i / 3) << 1;
        zzlu zzluVar = (zzlu) this.zzd[i2];
        if (zzluVar != null) {
            return zzluVar;
        }
        zzlu<T> zza2 = zzlq.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zza2;
        return zza2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzmj zzc(Object obj) {
        zzjt zzjtVar = (zzjt) obj;
        zzmj zzmjVar = zzjtVar.zzb;
        if (zzmjVar != zzmj.zzc()) {
            return zzmjVar;
        }
        zzmj zzd = zzmj.zzd();
        zzjtVar.zzb = zzd;
        return zzd;
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzmk<UT, UB> zzmkVar, Object obj2) {
        zzjx zzd;
        int i2 = this.zzc[i];
        Object zze = zzml.zze(obj, zzc(i) & 1048575);
        return (zze == null || (zzd = zzd(i)) == null) ? ub : (UB) zza(i, i2, this.zzr.zze(zze), zzd, (zzjx) ub, (zzmk<UT, zzjx>) zzmkVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzjx zzjxVar, UB ub, zzmk<UT, UB> zzmkVar, Object obj) {
        zzkt<?, ?> zza2 = this.zzr.zza(zzf(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzjxVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmkVar.zzc(obj);
                }
                zzit zzc = zzik.zzc(zzku.zza(zza2, next.getKey(), next.getValue()));
                try {
                    zzku.zza(zzc.zzb(), zza2, next.getKey(), next.getValue());
                    zzmkVar.zza((zzmk<UT, UB>) ub, i2, zzc.zza());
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
        zzlu zze = zze(i);
        long zzc = zzc(i) & 1048575;
        if (!zzc((zzlg<T>) t, i)) {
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
        zzlu zze = zze(i2);
        if (!zzc((zzlg<T>) t, i, i2)) {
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

    @Override // com.google.android.gms.internal.measurement.zzlu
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

    private zzlg(int[] iArr, Object[] objArr, int i, int i2, zzlc zzlcVar, boolean z, int[] iArr2, int i3, int i4, zzlk zzlkVar, zzkm zzkmVar, zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzkv zzkvVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzlcVar instanceof zzjt;
        this.zzh = zzjiVar != null && zzjiVar.zza(zzlcVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i3;
        this.zzm = i4;
        this.zzn = zzlkVar;
        this.zzo = zzkmVar;
        this.zzp = zzmkVar;
        this.zzq = zzjiVar;
        this.zzg = zzlcVar;
        this.zzr = zzkvVar;
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzd(T t) {
        if (zzg(t)) {
            if (t instanceof zzjt) {
                zzjt zzjtVar = (zzjt) t;
                zzjtVar.zzc(Integer.MAX_VALUE);
                zzjtVar.zza = 0;
                zzjtVar.zzcm();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int zzc = zzc(i);
                long j = 1048575 & zzc;
                int i2 = (zzc & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 == 60 || i2 == 68) {
                        if (zzc((zzlg<T>) t, this.zzc[i], i)) {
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
                if (zzc((zzlg<T>) t, i)) {
                    zze(i).zzd(zzb.getObject(t, j));
                }
            }
            this.zzp.zzf(t);
            if (this.zzh) {
                this.zzq.zzc(t);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzc = zzc(i);
            long j = 1048575 & zzc;
            int i2 = this.zzc[i];
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza(t, j, zzml.zza(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzb(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzd(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzd(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzc(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzd(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzc(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zzc(t, j, zzml.zzh(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza(t, j, zzml.zze(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza(t, j, zzml.zze(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzc(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzc(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzc(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzd(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzc(t2, j));
                        zzb((zzlg<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzc((zzlg<T>) t2, i)) {
                        zzml.zza((Object) t, j, zzml.zzd(t2, j));
                        zzb((zzlg<T>) t, i);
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
                    this.zzo.zza(t, t2, j);
                    break;
                case 50:
                    zzlw.zza(this.zzr, t, t2, j);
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
                    if (zzc((zzlg<T>) t2, i2, i)) {
                        zzml.zza(t, j, zzml.zze(t2, j));
                        zzb((zzlg<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc((zzlg<T>) t2, i2, i)) {
                        zzml.zza(t, j, zzml.zze(t2, j));
                        zzb((zzlg<T>) t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzlw.zza(this.zzp, t, t2);
        if (this.zzh) {
            zzlw.zza(this.zzq, t, t2);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x00be. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:219:0x065b A[LOOP:3: B:217:0x0657->B:219:0x065b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0625 A[Catch: all -> 0x0297, TryCatch #3 {all -> 0x0297, blocks: (B:201:0x05f6, B:35:0x0620, B:37:0x0625, B:38:0x062a, B:29:0x00cc, B:52:0x00de, B:54:0x00f0, B:56:0x0102, B:58:0x0113, B:60:0x0124, B:62:0x012e, B:65:0x0135, B:66:0x013b, B:68:0x0148, B:70:0x0159, B:72:0x0166, B:74:0x0177, B:76:0x0182, B:78:0x0193, B:80:0x01a4, B:82:0x01b5, B:84:0x01c6, B:86:0x01d7, B:88:0x01e8, B:90:0x01f9, B:92:0x020b, B:94:0x021b, B:95:0x023c, B:96:0x0225, B:98:0x022d, B:100:0x024d, B:102:0x025f, B:104:0x026d, B:106:0x027b, B:108:0x0289), top: B:200:0x05f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0630 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.measurement.zzlr] */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t, zzlr zzlrVar, zzjg zzjgVar) throws IOException {
        zzmk zzmkVar;
        T t2;
        int i;
        zzmk zzmkVar2;
        T t3;
        zzji<?> zzjiVar;
        zzjg zzjgVar2;
        Object obj;
        Object obj2;
        T t4 = t;
        zzjg zzjgVar3 = zzjgVar;
        zzjgVar.getClass();
        zzf(t);
        zzmk zzmkVar3 = this.zzp;
        zzji<?> zzjiVar2 = this.zzq;
        Object obj3 = null;
        zzjm<?> zzjmVar = null;
        while (true) {
            try {
                int zzc = zzlrVar.zzc();
                int zza2 = zza(zzc);
                if (zza2 < 0) {
                    if (zzc == Integer.MAX_VALUE) {
                        for (int i2 = this.zzl; i2 < this.zzm; i2++) {
                            obj3 = zza((Object) t, this.zzk[i2], (int) obj3, (zzmk<UT, int>) zzmkVar3, (Object) t);
                        }
                        if (obj3 != null) {
                            zzmkVar3.zzb((Object) t4, (T) obj3);
                            return;
                        }
                        return;
                    }
                    try {
                        Object zza3 = !this.zzh ? null : zzjiVar2.zza(zzjgVar3, this.zzg, zzc);
                        if (zza3 != null) {
                            if (zzjmVar == null) {
                                zzjmVar = zzjiVar2.zzb(t4);
                            }
                            zzjm<?> zzjmVar2 = zzjmVar;
                            zzmkVar2 = zzmkVar3;
                            t3 = t4;
                            try {
                                obj3 = zzjiVar2.zza(t, zzlrVar, zza3, zzjgVar, zzjmVar2, obj3, zzmkVar2);
                                zzjmVar = zzjmVar2;
                            } catch (Throwable th) {
                                th = th;
                                t2 = t3;
                                zzmkVar = zzmkVar2;
                                for (i = this.zzl; i < this.zzm; i++) {
                                    obj3 = zza((Object) t, this.zzk[i], (int) obj3, (zzmk<UT, int>) zzmkVar, (Object) t);
                                }
                                if (obj3 != null) {
                                    zzmkVar.zzb((Object) t2, (T) obj3);
                                }
                                throw th;
                            }
                        } else {
                            zzmkVar2 = zzmkVar3;
                            t3 = t4;
                            zzmkVar2.zza((zzlr) zzlrVar);
                            if (obj3 == null) {
                                obj3 = zzmkVar2.zzc(t3);
                            }
                            if (!zzmkVar2.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                int i3 = this.zzl;
                                while (i3 < this.zzm) {
                                    zzmk zzmkVar4 = zzmkVar2;
                                    obj3 = zza((Object) t, this.zzk[i3], (int) obj3, (zzmk<UT, int>) zzmkVar4, (Object) t);
                                    i3++;
                                    t3 = t3;
                                    zzmkVar2 = zzmkVar4;
                                }
                                Object obj4 = t3;
                                zzmk zzmkVar5 = zzmkVar2;
                                if (obj3 != null) {
                                    zzmkVar5.zzb(obj4, obj3);
                                    return;
                                }
                                return;
                            }
                        }
                        t4 = t3;
                        zzmkVar3 = zzmkVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        zzmkVar = zzmkVar3;
                        t2 = t4;
                    }
                } else {
                    zzmkVar = zzmkVar3;
                    t2 = t4;
                    try {
                        int zzc2 = zzc(zza2);
                        switch ((267386880 & zzc2) >>> 20) {
                            case 0:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza(t2, zzc2 & 1048575, zzlrVar.zza());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 1:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzb());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 2:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzl());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 3:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzo());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 4:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzg());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 5:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzk());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 6:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzf());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 7:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zzc(t2, zzc2 & 1048575, zzlrVar.zzs());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 8:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zza((Object) t2, zzc2, (zzlr) zzlrVar);
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 9:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlc zzlcVar = (zzlc) zza((zzlg<T>) t2, zza2);
                                zzlrVar.zzb(zzlcVar, zze(zza2), zzjgVar2);
                                zza((zzlg<T>) t2, zza2, zzlcVar);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 10:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza(t2, zzc2 & 1048575, zzlrVar.zzp());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 11:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzj());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 12:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                int zze = zzlrVar.zze();
                                zzjx zzd = zzd(zza2);
                                if (zzd != null && !zzd.zza(zze)) {
                                    obj3 = zzlw.zza(t2, zzc, zze, obj2, zzmkVar);
                                    zzmkVar3 = zzmkVar;
                                    zzjiVar2 = zzjiVar;
                                    zzjgVar3 = zzjgVar2;
                                    t4 = t2;
                                    break;
                                }
                                zzml.zza((Object) t2, zzc2 & 1048575, zze);
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 13:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzh());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 14:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzm());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 15:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzi());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 16:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzml.zza((Object) t2, zzc2 & 1048575, zzlrVar.zzn());
                                zzb((zzlg<T>) t2, zza2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 17:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlc zzlcVar2 = (zzlc) zza((zzlg<T>) t2, zza2);
                                zzlrVar.zza(zzlcVar2, zze(zza2), zzjgVar2);
                                zza((zzlg<T>) t2, zza2, zzlcVar2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 18:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzc(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 19:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzg(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 20:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzi(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 21:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzq(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 22:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzh(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 23:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzf(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 24:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zze(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 25:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zza(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 26:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                if (zzg(zzc2)) {
                                    zzlrVar.zzo(this.zzo.zza(t2, zzc2 & 1048575));
                                } else {
                                    zzlrVar.zzn(this.zzo.zza(t2, zzc2 & 1048575));
                                }
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 27:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzb(this.zzo.zza(t2, zzc2 & 1048575), zze(zza2), zzjgVar2);
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 28:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzb(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 29:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzp(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 30:
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                List zza4 = this.zzo.zza(t2, zzc2 & 1048575);
                                zzlrVar.zzd(zza4);
                                obj3 = zzlw.zza(t, zzc, zza4, zzd(zza2), obj3, zzmkVar);
                                zzmkVar3 = zzmkVar;
                                zzjiVar2 = zzjiVar;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                break;
                            case 31:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzj(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 32:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzk(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 33:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzl(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 34:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzm(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 35:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzc(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 36:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzg(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 37:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzi(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 38:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzq(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 39:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzh(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 40:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzf(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 41:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zze(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 42:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zza(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 43:
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzlrVar.zzp(this.zzo.zza(t2, zzc2 & 1048575));
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 44:
                                List zza5 = this.zzo.zza(t2, zzc2 & 1048575);
                                zzlrVar.zzd(zza5);
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                obj3 = zzlw.zza(t, zzc, zza5, zzd(zza2), obj3, zzmkVar);
                                zzmkVar3 = zzmkVar;
                                zzjiVar2 = zzjiVar;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                break;
                            case 45:
                                zzlrVar.zzj(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 46:
                                zzlrVar.zzk(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 47:
                                zzlrVar.zzl(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 48:
                                zzlrVar.zzm(this.zzo.zza(t2, zzc2 & 1048575));
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 49:
                                zzlrVar.zza(this.zzo.zza(t2, zzc2 & 1048575), zze(zza2), zzjgVar3);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 50:
                                Object zzf = zzf(zza2);
                                long zzc3 = zzc(zza2) & 1048575;
                                Object zze2 = zzml.zze(t2, zzc3);
                                if (zze2 == null) {
                                    zze2 = this.zzr.zzb(zzf);
                                    zzml.zza(t2, zzc3, zze2);
                                } else if (this.zzr.zzf(zze2)) {
                                    Object zzb2 = this.zzr.zzb(zzf);
                                    this.zzr.zza(zzb2, zze2);
                                    zzml.zza(t2, zzc3, zzb2);
                                    zze2 = zzb2;
                                }
                                zzlrVar.zza(this.zzr.zze(zze2), this.zzr.zza(zzf), zzjgVar3);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 51:
                                zzml.zza(t2, zzc2 & 1048575, Double.valueOf(zzlrVar.zza()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 52:
                                zzml.zza(t2, zzc2 & 1048575, Float.valueOf(zzlrVar.zzb()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 53:
                                zzml.zza(t2, zzc2 & 1048575, Long.valueOf(zzlrVar.zzl()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 54:
                                zzml.zza(t2, zzc2 & 1048575, Long.valueOf(zzlrVar.zzo()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 55:
                                zzml.zza(t2, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzg()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 56:
                                zzml.zza(t2, zzc2 & 1048575, Long.valueOf(zzlrVar.zzk()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 57:
                                zzml.zza(t2, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzf()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 58:
                                zzml.zza(t2, zzc2 & 1048575, Boolean.valueOf(zzlrVar.zzs()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 59:
                                zza((Object) t2, zzc2, (zzlr) zzlrVar);
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 60:
                                zzlc zzlcVar3 = (zzlc) zza((zzlg<T>) t2, zzc, zza2);
                                zzlrVar.zzb(zzlcVar3, zze(zza2), zzjgVar3);
                                zza((zzlg<T>) t2, zzc, zza2, zzlcVar3);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 61:
                                zzml.zza(t2, zzc2 & 1048575, zzlrVar.zzp());
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 62:
                                zzml.zza(t2, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzj()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 63:
                                int zze3 = zzlrVar.zze();
                                zzjx zzd2 = zzd(zza2);
                                if (zzd2 != null && !zzd2.zza(zze3)) {
                                    obj3 = zzlw.zza(t2, zzc, zze3, obj3, zzmkVar);
                                    t4 = t2;
                                    zzmkVar3 = zzmkVar;
                                    break;
                                }
                                zzml.zza(t2, zzc2 & 1048575, Integer.valueOf(zze3));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 64:
                                zzml.zza(t2, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzh()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 65:
                                zzml.zza(t2, zzc2 & 1048575, Long.valueOf(zzlrVar.zzm()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 66:
                                zzml.zza(t2, zzc2 & 1048575, Integer.valueOf(zzlrVar.zzi()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 67:
                                zzml.zza(t2, zzc2 & 1048575, Long.valueOf(zzlrVar.zzn()));
                                zzb((zzlg<T>) t2, zzc, zza2);
                                obj2 = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                zzjiVar2 = zzjiVar;
                                obj3 = obj2;
                                zzjgVar3 = zzjgVar2;
                                t4 = t2;
                                zzmkVar3 = zzmkVar;
                                break;
                            case 68:
                                try {
                                    zzlc zzlcVar4 = (zzlc) zza((zzlg<T>) t2, zzc, zza2);
                                    zzlrVar.zza(zzlcVar4, zze(zza2), zzjgVar3);
                                    zza((zzlg<T>) t2, zzc, zza2, zzlcVar4);
                                    obj2 = obj3;
                                    zzjiVar = zzjiVar2;
                                    zzjgVar2 = zzjgVar3;
                                    zzjiVar2 = zzjiVar;
                                    obj3 = obj2;
                                    zzjgVar3 = zzjgVar2;
                                    t4 = t2;
                                    zzmkVar3 = zzmkVar;
                                } catch (zzke unused) {
                                    obj = obj3;
                                    zzjiVar = zzjiVar2;
                                    zzjgVar2 = zzjgVar3;
                                    obj3 = obj;
                                    zzmkVar.zza((zzlr) zzlrVar);
                                    if (obj3 == null) {
                                    }
                                    if (!zzmkVar.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                    }
                                    zzmkVar3 = zzmkVar;
                                    zzjiVar2 = zzjiVar;
                                    zzjgVar3 = zzjgVar2;
                                    t4 = t2;
                                }
                                break;
                            default:
                                obj = obj3;
                                zzjiVar = zzjiVar2;
                                zzjgVar2 = zzjgVar3;
                                if (obj == null) {
                                    try {
                                        obj3 = zzmkVar.zzc(t2);
                                    } catch (zzke unused2) {
                                        obj3 = obj;
                                        zzmkVar.zza((zzlr) zzlrVar);
                                        if (obj3 == null) {
                                        }
                                        if (!zzmkVar.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                        }
                                        zzmkVar3 = zzmkVar;
                                        zzjiVar2 = zzjiVar;
                                        zzjgVar3 = zzjgVar2;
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
                                        if (!zzmkVar.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                            for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                                                obj3 = zza((Object) t, this.zzk[i4], (int) obj3, (zzmk<UT, int>) zzmkVar, (Object) t);
                                            }
                                            if (obj3 != null) {
                                                zzmkVar.zzb((Object) t2, (T) obj3);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (zzke unused3) {
                                        zzmkVar.zza((zzlr) zzlrVar);
                                        if (obj3 == null) {
                                            obj3 = zzmkVar.zzc(t2);
                                        }
                                        if (!zzmkVar.zza((zzmk) obj3, (zzlr) zzlrVar, 0)) {
                                            for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                                                obj3 = zza((Object) t, this.zzk[i5], (int) obj3, (zzmk<UT, int>) zzmkVar, (Object) t);
                                            }
                                            if (obj3 != null) {
                                                zzmkVar.zzb((Object) t2, (T) obj3);
                                                return;
                                            }
                                            return;
                                        }
                                        zzmkVar3 = zzmkVar;
                                        zzjiVar2 = zzjiVar;
                                        zzjgVar3 = zzjgVar2;
                                        t4 = t2;
                                    }
                                    zzmkVar3 = zzmkVar;
                                    zzjiVar2 = zzjiVar;
                                    zzjgVar3 = zzjgVar2;
                                    t4 = t2;
                                } catch (Throwable th4) {
                                    th = th4;
                                    while (i < this.zzm) {
                                    }
                                    if (obj3 != null) {
                                    }
                                    throw th;
                                }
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
                zzmkVar = zzmkVar3;
                t2 = t4;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t, byte[] bArr, int i, int i2, zzij zzijVar) throws IOException {
        zza((zzlg<T>) t, bArr, i, i2, 0, zzijVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i) {
        if (zzc((zzlg<T>) t2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzlu zze = zze(i);
            if (!zzc((zzlg<T>) t, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, zzc, object);
                } else {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(t, zzc, zza2);
                }
                zzb((zzlg<T>) t, i);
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
        if (zzc((zzlg<T>) t2, i2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzlu zze = zze(i);
            if (!zzc((zzlg<T>) t, i2, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(t, zzc, object);
                } else {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(t, zzc, zza2);
                }
                zzb((zzlg<T>) t, i2, i);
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

    private final void zza(Object obj, int i, zzlr zzlrVar) throws IOException {
        if (zzg(i)) {
            zzml.zza(obj, i & 1048575, zzlrVar.zzr());
        } else if (this.zzi) {
            zzml.zza(obj, i & 1048575, zzlrVar.zzq());
        } else {
            zzml.zza(obj, i & 1048575, zzlrVar.zzp());
        }
    }

    private final void zzb(T t, int i) {
        int zzb2 = zzb(i);
        long j = 1048575 & zzb2;
        if (j == 1048575) {
            return;
        }
        zzml.zza((Object) t, j, (1 << (zzb2 >>> 20)) | zzml.zzc(t, j));
    }

    private final void zzb(T t, int i, int i2) {
        zzml.zza((Object) t, zzb(i2) & 1048575, i);
    }

    private final void zza(T t, int i, Object obj) {
        zzb.putObject(t, zzc(i) & 1048575, obj);
        zzb((zzlg<T>) t, i);
    }

    private final void zza(T t, int i, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb((zzlg<T>) t, i, i2);
    }

    private final <K, V> void zza(zznb zznbVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zznbVar.zza(i, this.zzr.zza(zzf(i2)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i, Object obj, zznb zznbVar) throws IOException {
        if (obj instanceof String) {
            zznbVar.zza(i, (String) obj);
        } else {
            zznbVar.zza(i, (zzik) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:320:0x05b5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0b8e  */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(T t, zznb zznbVar) throws IOException {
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
        zznb zznbVar2 = zznbVar;
        int i8 = 267386880;
        int i9 = 1048575;
        if (zznbVar.zza() == 2) {
            zza(this.zzp, t, zznbVar2);
            if (this.zzh) {
                zzjm<?> zza2 = this.zzq.zza(t);
                if (!zza2.zza.isEmpty()) {
                    it3 = zza2.zzc();
                    entry4 = (Map.Entry) it3.next();
                    for (length2 = this.zzc.length - 3; length2 >= 0; length2 -= 3) {
                        int zzc = zzc(length2);
                        int i10 = this.zzc[length2];
                        while (entry4 != null && this.zzq.zza(entry4) > i10) {
                            this.zzq.zza(zznbVar2, entry4);
                            entry4 = it3.hasNext() ? (Map.Entry) it3.next() : null;
                        }
                        switch ((zzc & 267386880) >>> 20) {
                            case 0:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zza(i10, zzml.zza(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zza(i10, zzml.zzb(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zzb(i10, zzml.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zze(i10, zzml.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zzc(i10, zzml.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zza(i10, zzml.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zzb(i10, zzml.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zza(i10, zzml.zzh(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zza(i10, zzml.zze(t, zzc & 1048575), zznbVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zzb(i10, zzml.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 10:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zza(i10, (zzik) zzml.zze(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 11:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zzf(i10, zzml.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zza(i10, zzml.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zzd(i10, zzml.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zzc(i10, zzml.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zze(i10, zzml.zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zzd(i10, zzml.zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (zzc((zzlg<T>) t, length2)) {
                                    zznbVar2.zza(i10, zzml.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 18:
                                zzlw.zzb(this.zzc[length2], (List<Double>) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 19:
                                zzlw.zzf(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 20:
                                zzlw.zzh(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 21:
                                zzlw.zzn(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 22:
                                zzlw.zzg(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 23:
                                zzlw.zze(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 24:
                                zzlw.zzd(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 25:
                                zzlw.zza(this.zzc[length2], (List<Boolean>) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 26:
                                zzlw.zzb(this.zzc[length2], (List<String>) zzml.zze(t, zzc & 1048575), zznbVar2);
                                break;
                            case 27:
                                zzlw.zzb(this.zzc[length2], (List<?>) zzml.zze(t, zzc & 1048575), zznbVar2, (zzlu<?>) zze(length2));
                                break;
                            case 28:
                                zzlw.zza(this.zzc[length2], (List<zzik>) zzml.zze(t, zzc & 1048575), zznbVar2);
                                break;
                            case 29:
                                zzlw.zzm(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 30:
                                zzlw.zzc(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 31:
                                zzlw.zzi(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 32:
                                zzlw.zzj(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 33:
                                zzlw.zzk(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 34:
                                zzlw.zzl(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, false);
                                break;
                            case 35:
                                zzlw.zzb(this.zzc[length2], (List<Double>) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 36:
                                zzlw.zzf(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 37:
                                zzlw.zzh(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 38:
                                zzlw.zzn(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 39:
                                zzlw.zzg(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 40:
                                zzlw.zze(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 41:
                                zzlw.zzd(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 42:
                                zzlw.zza(this.zzc[length2], (List<Boolean>) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 43:
                                zzlw.zzm(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 44:
                                zzlw.zzc(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 45:
                                zzlw.zzi(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 46:
                                zzlw.zzj(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 47:
                                zzlw.zzk(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 48:
                                zzlw.zzl(this.zzc[length2], (List) zzml.zze(t, zzc & 1048575), zznbVar2, true);
                                break;
                            case 49:
                                zzlw.zza(this.zzc[length2], (List<?>) zzml.zze(t, zzc & 1048575), zznbVar2, (zzlu<?>) zze(length2));
                                break;
                            case 50:
                                zza(zznbVar2, i10, zzml.zze(t, zzc & 1048575), length2);
                                break;
                            case 51:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zza(i10, zza(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 52:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zza(i10, zzb(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zzb(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zze(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zzc(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zza(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zzb(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zza(i10, zze(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zza(i10, zzml.zze(t, zzc & 1048575), zznbVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 60:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zzb(i10, zzml.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 61:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zza(i10, (zzik) zzml.zze(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 62:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zzf(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 63:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zza(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zzd(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 65:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zzc(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 66:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zze(i10, zzc(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 67:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zzd(i10, zzd(t, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (zzc((zzlg<T>) t, i10, length2)) {
                                    zznbVar2.zza(i10, zzml.zze(t, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                    while (entry4 != null) {
                        this.zzq.zza(zznbVar2, entry4);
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
            zzjm<?> zza3 = this.zzq.zza(t);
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
                        this.zzq.zza(zznbVar2, entry2);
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zza(i13, zzml.zza(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zza(i13, zzml.zzb(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zzb(i13, unsafe.getLong(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zze(i13, unsafe.getLong(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zzc(i13, unsafe.getInt(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zza(i13, unsafe.getLong(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zzb(i13, unsafe.getInt(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zza(i13, zzml.zzh(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zza(i13, unsafe.getObject(t, j), zznbVar2);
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zzb(i13, unsafe.getObject(t, j), zze(i7));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zza(i13, (zzik) unsafe.getObject(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zzf(i13, unsafe.getInt(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zza(i13, unsafe.getInt(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zzd(i13, unsafe.getInt(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zzc(i13, unsafe.getLong(t, j));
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
                            if (zza((zzlg<T>) t, i7, i5, i3, i4)) {
                                zznbVar2.zze(i13, unsafe.getInt(t, j));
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
                            if (zza((zzlg<T>) t, i7, i2, i3, i4)) {
                                zznbVar2.zzd(i13, unsafe.getLong(t, j));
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
                            if (zza((zzlg<T>) t, i, i2, i3, i4)) {
                                zznbVar2 = zznbVar;
                                zznbVar2.zza(i13, unsafe.getObject(t, j), zze(i7));
                            } else {
                                zznbVar2 = zznbVar;
                            }
                            i5 = i2;
                            break;
                        case 18:
                            z2 = false;
                            zzlw.zzb(this.zzc[i], (List<Double>) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 19:
                            z2 = false;
                            zzlw.zzf(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 20:
                            z2 = false;
                            zzlw.zzh(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 21:
                            z2 = false;
                            zzlw.zzn(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 22:
                            z2 = false;
                            zzlw.zzg(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 23:
                            z2 = false;
                            zzlw.zze(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 24:
                            z2 = false;
                            zzlw.zzd(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 25:
                            z2 = false;
                            zzlw.zza(this.zzc[i], (List<Boolean>) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 26:
                            zzlw.zzb(this.zzc[i], (List<String>) unsafe2.getObject(t, j), zznbVar2);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 27:
                            zzlw.zzb(this.zzc[i], (List<?>) unsafe2.getObject(t, j), zznbVar2, (zzlu<?>) zze(i));
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 28:
                            zzlw.zza(this.zzc[i], (List<zzik>) unsafe2.getObject(t, j), zznbVar2);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 29:
                            z2 = false;
                            zzlw.zzm(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 30:
                            z2 = false;
                            zzlw.zzc(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 31:
                            z2 = false;
                            zzlw.zzi(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 32:
                            z2 = false;
                            zzlw.zzj(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 33:
                            z2 = false;
                            zzlw.zzk(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 34:
                            z2 = false;
                            zzlw.zzl(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, false);
                            i5 = i2;
                            entry3 = entry2;
                            z = z2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 35:
                            zzlw.zzb(this.zzc[i], (List<Double>) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 36:
                            zzlw.zzf(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 37:
                            zzlw.zzh(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 38:
                            zzlw.zzn(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 39:
                            zzlw.zzg(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 40:
                            zzlw.zze(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 41:
                            zzlw.zzd(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 42:
                            zzlw.zza(this.zzc[i], (List<Boolean>) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 43:
                            zzlw.zzm(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 44:
                            zzlw.zzc(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 45:
                            zzlw.zzi(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 46:
                            zzlw.zzj(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 47:
                            zzlw.zzk(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 48:
                            zzlw.zzl(this.zzc[i], (List) unsafe2.getObject(t, j), zznbVar2, true);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 49:
                            zzlw.zza(this.zzc[i], (List<?>) unsafe2.getObject(t, j), zznbVar2, (zzlu<?>) zze(i));
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 50:
                            zza(zznbVar2, i13, unsafe2.getObject(t, j), i);
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 51:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zza(i13, zza(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 52:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zza(i13, zzb(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 53:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zzb(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 54:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zze(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 55:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zzc(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 56:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zza(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 57:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zzb(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 58:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zza(i13, zze(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 59:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zza(i13, unsafe2.getObject(t, j), zznbVar2);
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 60:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zzb(i13, unsafe2.getObject(t, j), zze(i));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 61:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zza(i13, (zzik) unsafe2.getObject(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 62:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zzf(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 63:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zza(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 64:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zzd(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 65:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zzc(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 66:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zze(i13, zzc(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 67:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zzd(i13, zzd(t, j));
                            }
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            z = false;
                            i7 = i;
                            unsafe = unsafe2;
                            break;
                        case 68:
                            if (zzc((zzlg<T>) t, i13, i)) {
                                zznbVar2.zza(i13, unsafe2.getObject(t, j), zze(i));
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
                    this.zzq.zza(zznbVar2, entry);
                    entry = it4.hasNext() ? (Map.Entry) it4.next() : null;
                }
                zza(this.zzp, t, zznbVar2);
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
        zza(this.zzp, t, zznbVar2);
    }

    private static <UT, UB> void zza(zzmk<UT, UB> zzmkVar, T t, zznb zznbVar) throws IOException {
        zzmkVar.zzb((zzmk<UT, UB>) zzmkVar.zzd(t), zznbVar);
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzc((zzlg<T>) t, i) == zzc((zzlg<T>) t2, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzh(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzh(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0178, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018b, code lost:
    
        if (com.google.android.gms.internal.measurement.zzml.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzml.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzml.zzb(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzml.zzb(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bf, code lost:
    
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzml.zza(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzml.zza(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (com.google.android.gms.internal.measurement.zzlw.zza(com.google.android.gms.internal.measurement.zzml.zze(r10, r6), com.google.android.gms.internal.measurement.zzml.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c5 A[LOOP:0: B:2:0x0005->B:86:0x01c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c4 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzlu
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
                        z = zzlw.zza(zzml.zze(t, j), zzml.zze(t2, j));
                        if (z) {
                        }
                        break;
                    case 50:
                        z = zzlw.zza(zzml.zze(t, j), zzml.zze(t2, j));
                        if (z) {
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
                        long zzb2 = zzb(i) & 1048575;
                        if (zzml.zzc(t, zzb2) == zzml.zzc(t2, zzb2)) {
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
            return (zzml.zzc(t, j) & (1 << (zzb2 >>> 20))) != 0;
        }
        int zzc = zzc(i);
        long j2 = zzc & 1048575;
        switch ((zzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzml.zza(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzml.zzb(t, j2)) != 0;
            case 2:
                return zzml.zzd(t, j2) != 0;
            case 3:
                return zzml.zzd(t, j2) != 0;
            case 4:
                return zzml.zzc(t, j2) != 0;
            case 5:
                return zzml.zzd(t, j2) != 0;
            case 6:
                return zzml.zzc(t, j2) != 0;
            case 7:
                return zzml.zzh(t, j2);
            case 8:
                Object zze = zzml.zze(t, j2);
                if (zze instanceof String) {
                    return !((String) zze).isEmpty();
                }
                if (zze instanceof zzik) {
                    return !zzik.zza.equals(zze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzml.zze(t, j2) != null;
            case 10:
                return !zzik.zza.equals(zzml.zze(t, j2));
            case 11:
                return zzml.zzc(t, j2) != 0;
            case 12:
                return zzml.zzc(t, j2) != 0;
            case 13:
                return zzml.zzc(t, j2) != 0;
            case 14:
                return zzml.zzd(t, j2) != 0;
            case 15:
                return zzml.zzc(t, j2) != 0;
            case 16:
                return zzml.zzd(t, j2) != 0;
            case 17:
                return zzml.zze(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzc((zzlg<T>) t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzlu] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzlu] */
    @Override // com.google.android.gms.internal.measurement.zzlu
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
            if ((268435456 & zzc) != 0 && !zza((zzlg<T>) t, i6, i, i2, i10)) {
                return false;
            }
            int i11 = (267386880 & zzc) >>> 20;
            if (i11 == 9 || i11 == 17) {
                if (zza((zzlg<T>) t, i6, i, i2, i10) && !zza((Object) t, zzc, zze(i6))) {
                    return false;
                }
            } else {
                if (i11 != 27) {
                    if (i11 == 60 || i11 == 68) {
                        if (zzc((zzlg<T>) t, i7, i6) && !zza((Object) t, zzc, zze(i6))) {
                            return false;
                        }
                    } else if (i11 != 49) {
                        if (i11 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzd = this.zzr.zzd(zzml.zze(t, zzc & 1048575));
                            if (zzd.isEmpty()) {
                                continue;
                            } else if (this.zzr.zza(zzf(i6)).zzc.zzb() == zzmz.MESSAGE) {
                                ?? r1 = 0;
                                for (Object obj : zzd.values()) {
                                    r1 = r1;
                                    if (r1 == 0) {
                                        r1 = zzlq.zza().zza((Class) obj.getClass());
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
                List list = (List) zzml.zze(t, zzc & 1048575);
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
    private static boolean zza(Object obj, int i, zzlu zzluVar) {
        return zzluVar.zze(zzml.zze(obj, i & 1048575));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzjt) {
            return ((zzjt) obj).zzco();
        }
        return true;
    }

    private final boolean zzc(T t, int i, int i2) {
        return zzml.zzc(t, (long) (zzb(i2) & 1048575)) == i;
    }

    private static <T> boolean zze(T t, long j) {
        return ((Boolean) zzml.zze(t, j)).booleanValue();
    }
}
