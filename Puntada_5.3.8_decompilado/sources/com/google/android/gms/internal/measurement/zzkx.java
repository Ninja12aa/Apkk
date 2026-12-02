package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzkx implements zzll {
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
    private final zzmf zzp;
    private final zziz zzq;
    private final zzkm zzr;

    private static double zza(Object obj, long j) {
        return ((Double) zzmg.zze(obj, j)).doubleValue();
    }

    private static boolean zzg(int i) {
        return (i & 536870912) != 0;
    }

    private static float zzb(Object obj, long j) {
        return ((Float) zzmg.zze(obj, j)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x005a. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzll
    public final int zza(Object obj) {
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
                    i6 = i12 == i4 ? 0 : unsafe.getInt(obj, i12);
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
            if (i9 >= zzje.zza.zza()) {
                zzje.zzb.zza();
            }
            switch (i9) {
                case 0:
                    if (zza(obj, i7, i, i2, i3)) {
                        zza2 = zzit.zza(i10, 0.0d);
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zza(obj, i7, i, i2, i3)) {
                        zza2 = zzit.zza(i10, 0.0f);
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zza(obj, i7, i, i2, i3)) {
                        zza2 = zzit.zzd(i10, unsafe.getLong(obj, j));
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zza(obj, i7, i, i2, i3)) {
                        zza2 = zzit.zzg(i10, unsafe.getLong(obj, j));
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zza(obj, i7, i, i2, i3)) {
                        zza2 = zzit.zzg(i10, unsafe.getInt(obj, j));
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zza(obj, i7, i, i2, i3)) {
                        zza2 = zzit.zzc(i10, 0L);
                        i8 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza(obj, i7, i, i2, i3)) {
                        zza2 = zzit.zzf(i10, 0);
                        i8 += zza2;
                        break;
                    }
                    break;
                case 7:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzb2 = zzit.zzb(i10, true);
                        i8 += zzb2;
                    }
                    break;
                case 8:
                    if (zza(obj, i7, i, i2, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzia) {
                            zzb2 = zzit.zzc(i10, (zzia) object);
                        } else {
                            zzb2 = zzit.zzb(i10, (String) object);
                        }
                        i8 += zzb2;
                    }
                    break;
                case 9:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzb2 = zzln.zza(i10, unsafe.getObject(obj, j), zze(i7));
                        i8 += zzb2;
                    }
                    break;
                case 10:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzb2 = zzit.zzc(i10, (zzia) unsafe.getObject(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 11:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzb2 = zzit.zzj(i10, unsafe.getInt(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 12:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzb2 = zzit.zze(i10, unsafe.getInt(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 13:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzh = zzit.zzh(i10, 0);
                        i8 += zzh;
                    }
                    break;
                case 14:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzb2 = zzit.zze(i10, 0L);
                        i8 += zzb2;
                    }
                    break;
                case 15:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzb2 = zzit.zzi(i10, unsafe.getInt(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 16:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzb2 = zzit.zzf(i10, unsafe.getLong(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 17:
                    if (zza(obj, i7, i, i2, i3)) {
                        zzb2 = zzit.zzb(i10, (zzkt) unsafe.getObject(obj, j), zze(i7));
                        i8 += zzb2;
                    }
                    break;
                case 18:
                    zzb2 = zzln.zzd(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 19:
                    zzb2 = zzln.zzc(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 20:
                    zzb2 = zzln.zzf(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 21:
                    zzb2 = zzln.zzj(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 22:
                    zzb2 = zzln.zze(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 23:
                    zzb2 = zzln.zzd(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 24:
                    zzb2 = zzln.zzc(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 25:
                    zzb2 = zzln.zza(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 26:
                    zzb2 = zzln.zzb(i10, (List) unsafe.getObject(obj, j));
                    i8 += zzb2;
                    break;
                case 27:
                    zzb2 = zzln.zzb(i10, (List) unsafe.getObject(obj, j), zze(i7));
                    i8 += zzb2;
                    break;
                case 28:
                    zzb2 = zzln.zza(i10, (List) unsafe.getObject(obj, j));
                    i8 += zzb2;
                    break;
                case 29:
                    zzb2 = zzln.zzi(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 30:
                    zzb2 = zzln.zzb(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 31:
                    zzb2 = zzln.zzc(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 32:
                    zzb2 = zzln.zzd(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 33:
                    zzb2 = zzln.zzg(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 34:
                    zzb2 = zzln.zzh(i10, (List) unsafe.getObject(obj, j), false);
                    i8 += zzb2;
                    break;
                case 35:
                    zzd = zzln.zzd((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 36:
                    zzd = zzln.zzc((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 37:
                    zzd = zzln.zzf((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 38:
                    zzd = zzln.zzj((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 39:
                    zzd = zzln.zze((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 40:
                    zzd = zzln.zzd((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 41:
                    zzd = zzln.zzc((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 42:
                    zzd = zzln.zza((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 43:
                    zzd = zzln.zzi((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 44:
                    zzd = zzln.zzb((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 45:
                    zzd = zzln.zzc((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 46:
                    zzd = zzln.zzd((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 47:
                    zzd = zzln.zzg((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 48:
                    zzd = zzln.zzh((List) unsafe.getObject(obj, j));
                    if (zzd > 0) {
                        zzi = zzit.zzi(i10);
                        zzj = zzit.zzj(zzd);
                        zzh = zzi + zzj + zzd;
                        i8 += zzh;
                    }
                    break;
                case 49:
                    zzb2 = zzln.zza(i10, (List) unsafe.getObject(obj, j), zze(i7));
                    i8 += zzb2;
                    break;
                case 50:
                    zzb2 = this.zzr.zza(i10, unsafe.getObject(obj, j), zzf(i7));
                    i8 += zzb2;
                    break;
                case 51:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zza(i10, 0.0d);
                        i8 += zzb2;
                    }
                    break;
                case 52:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zza(i10, 0.0f);
                        i8 += zzb2;
                    }
                    break;
                case 53:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzd(i10, zzd(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 54:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzg(i10, zzd(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 55:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzg(i10, zzc(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 56:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzc(i10, 0L);
                        i8 += zzb2;
                    }
                    break;
                case 57:
                    if (zzc(obj, i10, i7)) {
                        zzh = zzit.zzf(i10, 0);
                        i8 += zzh;
                    }
                    break;
                case 58:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzb(i10, true);
                        i8 += zzb2;
                    }
                    break;
                case 59:
                    if (zzc(obj, i10, i7)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzia) {
                            zzb2 = zzit.zzc(i10, (zzia) object2);
                        } else {
                            zzb2 = zzit.zzb(i10, (String) object2);
                        }
                        i8 += zzb2;
                    }
                    break;
                case 60:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzln.zza(i10, unsafe.getObject(obj, j), zze(i7));
                        i8 += zzb2;
                    }
                    break;
                case 61:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzc(i10, (zzia) unsafe.getObject(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 62:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzj(i10, zzc(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 63:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zze(i10, zzc(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 64:
                    if (zzc(obj, i10, i7)) {
                        zzh = zzit.zzh(i10, 0);
                        i8 += zzh;
                    }
                    break;
                case 65:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zze(i10, 0L);
                        i8 += zzb2;
                    }
                    break;
                case 66:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzi(i10, zzc(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 67:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzf(i10, zzd(obj, j));
                        i8 += zzb2;
                    }
                    break;
                case 68:
                    if (zzc(obj, i10, i7)) {
                        zzb2 = zzit.zzb(i10, (zzkt) unsafe.getObject(obj, j), zze(i7));
                        i8 += zzb2;
                    }
                    break;
            }
            i7 += 3;
            i5 = i;
            i6 = i2;
            i4 = 1048575;
        }
        int i13 = 0;
        zzmf zzmfVar = this.zzp;
        int zza3 = i8 + zzmfVar.zza(zzmfVar.zzd(obj));
        if (!this.zzh) {
            return zza3;
        }
        zzjd zza4 = this.zzq.zza(obj);
        for (int i14 = 0; i14 < zza4.zza.zza(); i14++) {
            Map.Entry zza5 = zza4.zza.zza(i14);
            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zza5.getKey());
            i13 += zzjd.zza((zzjf) null, zza5.getValue());
        }
        for (Map.Entry entry : zza4.zza.zzb()) {
            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(entry.getKey());
            i13 += zzjd.zza((zzjf) null, entry.getValue());
        }
        return zza3 + i13;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001b. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzll
    public final int zzb(Object obj) {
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
                    zza2 = zzjm.zza(Double.doubleToLongBits(zzmg.zza(obj, j)));
                    i2 = i + zza2;
                    break;
                case 1:
                    i = i2 * 53;
                    zza2 = Float.floatToIntBits(zzmg.zzb(obj, j));
                    i2 = i + zza2;
                    break;
                case 2:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(obj, j));
                    i2 = i + zza2;
                    break;
                case 3:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(obj, j));
                    i2 = i + zza2;
                    break;
                case 4:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(obj, j);
                    i2 = i + zza2;
                    break;
                case 5:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(obj, j));
                    i2 = i + zza2;
                    break;
                case 6:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(obj, j);
                    i2 = i + zza2;
                    break;
                case 7:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzh(obj, j));
                    i2 = i + zza2;
                    break;
                case 8:
                    i = i2 * 53;
                    zza2 = ((String) zzmg.zze(obj, j)).hashCode();
                    i2 = i + zza2;
                    break;
                case 9:
                    Object zze = zzmg.zze(obj, j);
                    if (zze != null) {
                        i5 = zze.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    zza2 = zzmg.zze(obj, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 11:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(obj, j);
                    i2 = i + zza2;
                    break;
                case 12:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(obj, j);
                    i2 = i + zza2;
                    break;
                case 13:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(obj, j);
                    i2 = i + zza2;
                    break;
                case 14:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(obj, j));
                    i2 = i + zza2;
                    break;
                case 15:
                    i = i2 * 53;
                    zza2 = zzmg.zzc(obj, j);
                    i2 = i + zza2;
                    break;
                case 16:
                    i = i2 * 53;
                    zza2 = zzjm.zza(zzmg.zzd(obj, j));
                    i2 = i + zza2;
                    break;
                case 17:
                    Object zze2 = zzmg.zze(obj, j);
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
                    zza2 = zzmg.zze(obj, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 50:
                    i = i2 * 53;
                    zza2 = zzmg.zze(obj, j).hashCode();
                    i2 = i + zza2;
                    break;
                case 51:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(Double.doubleToLongBits(zza(obj, j)));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = Float.floatToIntBits(zzb(obj, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(obj, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(obj, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(obj, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(obj, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(obj, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zze(obj, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = ((String) zzmg.zze(obj, j)).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzmg.zze(obj, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzmg.zze(obj, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(obj, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(obj, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(obj, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(obj, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzc(obj, j);
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzjm.zza(zzd(obj, j));
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzc(obj, i4, i3)) {
                        i = i2 * 53;
                        zza2 = zzmg.zze(obj, j).hashCode();
                        i2 = i + zza2;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.zzp.zzd(obj).hashCode();
        return this.zzh ? (hashCode * 53) + this.zzq.zza(obj).hashCode() : hashCode;
    }

    private static int zzc(Object obj, long j) {
        return ((Integer) zzmg.zze(obj, j)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0b8b, code lost:
    
        if (r14 == 1048575) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0b8d, code lost:
    
        r29.putInt(r7, r14, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0b93, code lost:
    
        r12 = r31.zzl;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0b9a, code lost:
    
        if (r12 >= r31.zzm) goto L580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0b9c, code lost:
    
        r3 = (com.google.android.gms.internal.measurement.zzme) zza(r32, r31.zzk[r12], r3, r31.zzp, r32);
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0bb2, code lost:
    
        if (r3 == null) goto L477;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0bb4, code lost:
    
        r31.zzp.zzb(r7, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0bb9, code lost:
    
        if (r9 != 0) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0bbb, code lost:
    
        if (r8 != r10) goto L480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0bc2, code lost:
    
        throw com.google.android.gms.internal.measurement.zzjs.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0bc7, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0bc3, code lost:
    
        if (r8 > r10) goto L485;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0bc5, code lost:
    
        if (r11 != r9) goto L485;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0bcc, code lost:
    
        throw com.google.android.gms.internal.measurement.zzjs.zzg();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:177:0x042b. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:473:0x00ac. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:77:0x08e9. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0b71 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0b18 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(Object obj, byte[] bArr, int i, int i2, int i3, zzhv zzhvVar) {
        Unsafe unsafe;
        int i4;
        int i5;
        int i6;
        int zza2;
        int i7;
        int i8;
        int i9;
        zzhv zzhvVar2;
        int i10;
        int i11;
        int i12;
        zzix zzixVar;
        int i13;
        int i14;
        zzhv zzhvVar3;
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
        int i28;
        int i29;
        zzhv zzhvVar4;
        int i30;
        int zza3;
        int i31;
        int i32;
        int zza4;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int zzd;
        int i40;
        zzhv zzhvVar5;
        int i41;
        Object obj2 = obj;
        int i42 = i2;
        int i43 = i3;
        zzhv zzhvVar6 = zzhvVar;
        zzf(obj);
        Unsafe unsafe3 = zzb;
        int i44 = i;
        int i45 = -1;
        int i46 = 0;
        int i47 = 0;
        int i48 = 0;
        int i49 = 1048575;
        while (true) {
            if (i44 < i42) {
                int i50 = i44 + 1;
                int i51 = bArr[i44];
                if (i51 < 0) {
                    int zza5 = zzhw.zza(i51, bArr, i50, zzhvVar6);
                    i6 = zzhvVar6.zza;
                    i50 = zza5;
                } else {
                    i6 = i51;
                }
                int i52 = i6 >>> 3;
                int i53 = i6 & 7;
                if (i52 > i45) {
                    zza2 = (i52 < this.zze || i52 > this.zzf) ? -1 : zza(i52, i46 / 3);
                } else {
                    zza2 = zza(i52);
                }
                int i54 = zza2;
                if (i54 == -1) {
                    unsafe = unsafe3;
                    i5 = i43;
                    i7 = i49;
                    i46 = 0;
                    i8 = i42;
                    i9 = i52;
                    zzhvVar2 = zzhvVar6;
                    i10 = i50;
                    i47 = i6;
                } else {
                    int[] iArr = this.zzc;
                    int i55 = iArr[i54 + 1];
                    int i56 = (i55 & 267386880) >>> 20;
                    int i57 = i50;
                    int i58 = i6;
                    long j = i55 & 1048575;
                    if (i56 <= 17) {
                        int i59 = iArr[i54 + 2];
                        int i60 = 1 << (i59 >>> 20);
                        int i61 = 1048575;
                        int i62 = i59 & 1048575;
                        if (i62 != i49) {
                            if (i49 != 1048575) {
                                unsafe3.putInt(obj2, i49, i48);
                                i61 = 1048575;
                            }
                            i7 = i62;
                            i13 = i62 == i61 ? 0 : unsafe3.getInt(obj2, i62);
                        } else {
                            i13 = i48;
                            i7 = i49;
                        }
                        switch (i56) {
                            case 0:
                                i14 = i2;
                                i43 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 1) {
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i63 = i14;
                                    i5 = i43;
                                    i8 = i63;
                                    break;
                                } else {
                                    zzmg.zza(obj2, j, zzhw.zza(bArr, i16));
                                    i19 = i16 + 8;
                                    i22 = i13 | i60;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 1:
                                i14 = i2;
                                i43 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 5) {
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i632 = i14;
                                    i5 = i43;
                                    i8 = i632;
                                    break;
                                } else {
                                    zzmg.zza(obj2, j, zzhw.zzb(bArr, i16));
                                    i19 = i16 + 4;
                                    i22 = i13 | i60;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 2:
                            case 3:
                                i14 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 0) {
                                    i43 = i20;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i6322 = i14;
                                    i5 = i43;
                                    i8 = i6322;
                                    break;
                                } else {
                                    int zzd2 = zzhw.zzd(bArr, i16, zzhvVar3);
                                    unsafe2.putLong(obj, j, zzhvVar3.zzb);
                                    i21 = i13 | i60;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i44 = zzd2;
                                    i43 = i20;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i48 = i21;
                                    break;
                                }
                            case 4:
                            case 11:
                                i14 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 0) {
                                    i43 = i20;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i63222 = i14;
                                    i5 = i43;
                                    i8 = i63222;
                                    break;
                                } else {
                                    i19 = zzhw.zzc(bArr, i16, zzhvVar3);
                                    unsafe2.putInt(obj2, j, zzhvVar3.zza);
                                    i22 = i13 | i60;
                                    i43 = i20;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 5:
                            case 14:
                                i14 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 1) {
                                    i43 = i20;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i632222 = i14;
                                    i5 = i43;
                                    i8 = i632222;
                                    break;
                                } else {
                                    unsafe2.putLong(obj, j, zzhw.zzd(bArr, i16));
                                    i19 = i16 + 8;
                                    i22 = i13 | i60;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i43 = i20;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 6:
                            case 13:
                                i14 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 5) {
                                    i43 = i20;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i6322222 = i14;
                                    i5 = i43;
                                    i8 = i6322222;
                                    break;
                                } else {
                                    unsafe2.putInt(obj2, j, zzhw.zzc(bArr, i16));
                                    i19 = i16 + 4;
                                    i22 = i13 | i60;
                                    i43 = i20;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 7:
                                i14 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 0) {
                                    i43 = i20;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i63222222 = i14;
                                    i5 = i43;
                                    i8 = i63222222;
                                    break;
                                } else {
                                    i19 = zzhw.zzd(bArr, i16, zzhvVar3);
                                    zzmg.zzc(obj2, j, zzhvVar3.zzb != 0);
                                    i22 = i13 | i60;
                                    i43 = i20;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 8:
                                i14 = i2;
                                i20 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 2) {
                                    i43 = i20;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i632222222 = i14;
                                    i5 = i43;
                                    i8 = i632222222;
                                    break;
                                } else {
                                    if (zzg(i55)) {
                                        i19 = zzhw.zzb(bArr, i16, zzhvVar3);
                                    } else {
                                        i19 = zzhw.zzc(bArr, i16, zzhvVar3);
                                        int i64 = zzhvVar3.zza;
                                        if (i64 < 0) {
                                            throw zzjs.zzf();
                                        }
                                        if (i64 == 0) {
                                            zzhvVar3.zzc = "";
                                        } else {
                                            zzhvVar3.zzc = new String(bArr, i19, i64, zzjm.zza);
                                            i19 += i64;
                                        }
                                    }
                                    unsafe2.putObject(obj2, j, zzhvVar3.zzc);
                                    i22 = i13 | i60;
                                    i43 = i20;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 9:
                                i14 = i2;
                                i43 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i23 = i58;
                                i16 = i57;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 2) {
                                    i17 = i23;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i6322222222 = i14;
                                    i5 = i43;
                                    i8 = i6322222222;
                                    break;
                                } else {
                                    Object zza6 = zza(obj2, i15);
                                    i17 = i23;
                                    i19 = zzhw.zza(zza6, zze(i15), bArr, i16, i2, zzhvVar);
                                    zza(obj2, i15, zza6);
                                    i22 = i13 | i60;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i43 = i43;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 10:
                                i14 = i2;
                                i43 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i23 = i58;
                                i16 = i57;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 2) {
                                    i17 = i23;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i63222222222 = i14;
                                    i5 = i43;
                                    i8 = i63222222222;
                                    break;
                                } else {
                                    i19 = zzhw.zza(bArr, i16, zzhvVar3);
                                    unsafe2.putObject(obj2, j, zzhvVar3.zzc);
                                    i22 = i13 | i60;
                                    i47 = i23;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 12:
                                i14 = i2;
                                i43 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 0) {
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i632222222222 = i14;
                                    i5 = i43;
                                    i8 = i632222222222;
                                    break;
                                } else {
                                    int zzc = zzhw.zzc(bArr, i16, zzhvVar3);
                                    int i65 = zzhvVar3.zza;
                                    zzjo zzd3 = zzd(i15);
                                    if ((i55 & Integer.MIN_VALUE) == 0 || zzd3 == null || zzd3.zza(i65)) {
                                        unsafe2.putInt(obj2, j, i65);
                                        i47 = i17;
                                        unsafe3 = unsafe2;
                                        i42 = i14;
                                        i46 = i15;
                                        zzhvVar6 = zzhvVar3;
                                        i45 = i18;
                                        i49 = i7;
                                        i48 = i13 | i60;
                                    } else {
                                        zze(obj).zza(i17, Long.valueOf(i65));
                                        i47 = i17;
                                        unsafe3 = unsafe2;
                                        i42 = i14;
                                        i46 = i15;
                                        zzhvVar6 = zzhvVar3;
                                        i45 = i18;
                                        i48 = i13;
                                        i49 = i7;
                                    }
                                    i44 = zzc;
                                    break;
                                }
                            case 15:
                                i14 = i2;
                                i43 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                if (i53 != 0) {
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i6322222222222 = i14;
                                    i5 = i43;
                                    i8 = i6322222222222;
                                    break;
                                } else {
                                    i19 = zzhw.zzc(bArr, i16, zzhvVar3);
                                    unsafe2.putInt(obj2, j, zzio.zze(zzhvVar3.zza));
                                    i22 = i13 | i60;
                                    unsafe3 = unsafe2;
                                    i42 = i14;
                                    i46 = i15;
                                    zzhvVar6 = zzhvVar3;
                                    i45 = i18;
                                    i47 = i17;
                                    i49 = i7;
                                    i44 = i19;
                                    i48 = i22;
                                    break;
                                }
                            case 16:
                                if (i53 != 0) {
                                    zzhvVar3 = zzhvVar6;
                                    unsafe2 = unsafe3;
                                    i15 = i54;
                                    i18 = i52;
                                    i16 = i57;
                                    i14 = i2;
                                    i43 = i3;
                                    i17 = i58;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i63222222222222 = i14;
                                    i5 = i43;
                                    i8 = i63222222222222;
                                    break;
                                } else {
                                    int zzd4 = zzhw.zzd(bArr, i57, zzhvVar6);
                                    unsafe3.putLong(obj, j, zzio.zza(zzhvVar6.zzb));
                                    i21 = i13 | i60;
                                    unsafe3 = unsafe3;
                                    i42 = i2;
                                    i43 = i3;
                                    i46 = i54;
                                    zzhvVar6 = zzhvVar6;
                                    i45 = i52;
                                    i47 = i58;
                                    i49 = i7;
                                    i44 = zzd4;
                                    i48 = i21;
                                    break;
                                }
                            case 17:
                                if (i53 != 3) {
                                    i14 = i2;
                                    i43 = i3;
                                    zzhvVar3 = zzhvVar6;
                                    i15 = i54;
                                    i16 = i57;
                                    i17 = i58;
                                    i18 = i52;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    i10 = i16;
                                    i46 = i15;
                                    zzhvVar2 = zzhvVar3;
                                    i9 = i18;
                                    i47 = i17;
                                    i48 = i13;
                                    int i632222222222222 = i14;
                                    i5 = i43;
                                    i8 = i632222222222222;
                                    break;
                                } else {
                                    Object zza7 = zza(obj2, i54);
                                    i44 = zzhw.zza(zza7, zze(i54), bArr, i57, i2, (i52 << 3) | 4, zzhvVar);
                                    zza(obj2, i54, zza7);
                                    i48 = i13 | i60;
                                    i47 = i58;
                                    i46 = i54;
                                    i45 = i52;
                                    i49 = i7;
                                    i42 = i2;
                                    i43 = i3;
                                    break;
                                }
                            default:
                                i14 = i2;
                                i43 = i3;
                                zzhvVar3 = zzhvVar6;
                                i15 = i54;
                                i16 = i57;
                                i17 = i58;
                                i18 = i52;
                                unsafe2 = unsafe3;
                                unsafe = unsafe2;
                                i10 = i16;
                                i46 = i15;
                                zzhvVar2 = zzhvVar3;
                                i9 = i18;
                                i47 = i17;
                                i48 = i13;
                                int i6322222222222222 = i14;
                                i5 = i43;
                                i8 = i6322222222222222;
                                break;
                        }
                    } else {
                        i43 = i3;
                        int i66 = i48;
                        i7 = i49;
                        zzhv zzhvVar7 = zzhvVar6;
                        int i67 = i57;
                        Unsafe unsafe4 = unsafe3;
                        if (i56 != 27) {
                            if (i56 > 49) {
                                unsafe = unsafe4;
                                i33 = i54;
                                i67 = i67;
                                i34 = i58;
                                if (i56 != 50) {
                                    obj2 = obj;
                                    Unsafe unsafe5 = zzb;
                                    long j2 = iArr[i33 + 2] & 1048575;
                                    switch (i56) {
                                        case 51:
                                            i36 = i33;
                                            zzhvVar2 = zzhvVar7;
                                            i9 = i52;
                                            i8 = i2;
                                            i37 = i34;
                                            i38 = i67;
                                            if (i53 == 1) {
                                                unsafe5.putObject(obj2, j, Double.valueOf(zzhw.zza(bArr, i38)));
                                                i39 = i38 + 8;
                                                unsafe5.putInt(obj2, j2, i9);
                                                zzd = i39;
                                                if (zzd == i38) {
                                                    i47 = i37;
                                                    zzhvVar6 = zzhvVar;
                                                    i44 = zzd;
                                                    i42 = i8;
                                                    i45 = i9;
                                                    i46 = i36;
                                                    i48 = i66;
                                                    i49 = i7;
                                                    unsafe3 = unsafe;
                                                    i43 = i3;
                                                    break;
                                                } else {
                                                    i5 = i3;
                                                    i10 = zzd;
                                                    i46 = i36;
                                                    i47 = i37;
                                                    i48 = i66;
                                                    break;
                                                }
                                            }
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                        case 52:
                                            i36 = i33;
                                            zzhvVar2 = zzhvVar7;
                                            i9 = i52;
                                            i8 = i2;
                                            i37 = i34;
                                            i38 = i67;
                                            if (i53 == 5) {
                                                unsafe5.putObject(obj2, j, Float.valueOf(zzhw.zzb(bArr, i38)));
                                                i39 = i38 + 4;
                                                unsafe5.putInt(obj2, j2, i9);
                                                zzd = i39;
                                                if (zzd == i38) {
                                                }
                                            }
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            i36 = i33;
                                            zzhvVar2 = zzhvVar7;
                                            i9 = i52;
                                            i8 = i2;
                                            i37 = i34;
                                            i38 = i67;
                                            if (i53 == 0) {
                                                zzd = zzhw.zzd(bArr, i38, zzhvVar2);
                                                unsafe5.putObject(obj2, j, Long.valueOf(zzhvVar2.zzb));
                                                unsafe5.putInt(obj2, j2, i9);
                                                if (zzd == i38) {
                                                }
                                            }
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            i36 = i33;
                                            zzhvVar2 = zzhvVar7;
                                            i9 = i52;
                                            i8 = i2;
                                            i37 = i34;
                                            i38 = i67;
                                            if (i53 == 0) {
                                                zzd = zzhw.zzc(bArr, i38, zzhvVar2);
                                                unsafe5.putObject(obj2, j, Integer.valueOf(zzhvVar2.zza));
                                                unsafe5.putInt(obj2, j2, i9);
                                                if (zzd == i38) {
                                                }
                                            }
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            i36 = i33;
                                            zzhvVar2 = zzhvVar7;
                                            i9 = i52;
                                            i8 = i2;
                                            i37 = i34;
                                            i38 = i67;
                                            if (i53 == 1) {
                                                unsafe5.putObject(obj2, j, Long.valueOf(zzhw.zzd(bArr, i38)));
                                                i39 = i38 + 8;
                                                unsafe5.putInt(obj2, j2, i9);
                                                zzd = i39;
                                                if (zzd == i38) {
                                                }
                                            }
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i36 = i33;
                                            zzhvVar2 = zzhvVar7;
                                            i9 = i52;
                                            i8 = i2;
                                            i37 = i34;
                                            i38 = i67;
                                            if (i53 == 5) {
                                                unsafe5.putObject(obj2, j, Integer.valueOf(zzhw.zzc(bArr, i38)));
                                                i39 = i38 + 4;
                                                unsafe5.putInt(obj2, j2, i9);
                                                zzd = i39;
                                                if (zzd == i38) {
                                                }
                                            }
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 58:
                                            i36 = i33;
                                            zzhvVar2 = zzhvVar7;
                                            i9 = i52;
                                            i8 = i2;
                                            i37 = i34;
                                            i38 = i67;
                                            if (i53 == 0) {
                                                zzd = zzhw.zzd(bArr, i38, zzhvVar2);
                                                unsafe5.putObject(obj2, j, Boolean.valueOf(zzhvVar2.zzb != 0));
                                                unsafe5.putInt(obj2, j2, i9);
                                                if (zzd == i38) {
                                                }
                                            }
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 59:
                                            i36 = i33;
                                            zzhvVar2 = zzhvVar7;
                                            i9 = i52;
                                            i8 = i2;
                                            i37 = i34;
                                            i38 = i67;
                                            if (i53 == 2) {
                                                int zzc2 = zzhw.zzc(bArr, i38, zzhvVar2);
                                                int i68 = zzhvVar2.zza;
                                                if (i68 == 0) {
                                                    unsafe5.putObject(obj2, j, "");
                                                } else {
                                                    if ((i55 & 536870912) != 0 && !zzmk.zzc(bArr, zzc2, zzc2 + i68)) {
                                                        throw zzjs.zzd();
                                                    }
                                                    unsafe5.putObject(obj2, j, new String(bArr, zzc2, i68, zzjm.zza));
                                                    zzc2 += i68;
                                                }
                                                unsafe5.putInt(obj2, j2, i9);
                                                zzd = zzc2;
                                                if (zzd == i38) {
                                                }
                                            }
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 60:
                                            i40 = i34;
                                            zzhvVar5 = zzhvVar7;
                                            i41 = i52;
                                            i38 = i67;
                                            if (i53 == 2) {
                                                Object zza8 = zza(obj2, i41, i33);
                                                i37 = i40;
                                                zzd = zzhw.zza(zza8, zze(i33), bArr, i38, i2, zzhvVar);
                                                zza(obj2, i41, i33, zza8);
                                                i8 = i2;
                                                zzhvVar2 = zzhvVar5;
                                                i36 = i33;
                                                i9 = i41;
                                                if (zzd == i38) {
                                                }
                                            }
                                            i37 = i40;
                                            i9 = i41;
                                            i36 = i33;
                                            i8 = i2;
                                            zzhvVar2 = zzhvVar5;
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 61:
                                            i40 = i34;
                                            zzhvVar5 = zzhvVar7;
                                            i41 = i52;
                                            i38 = i67;
                                            if (i53 == 2) {
                                                zzd = zzhw.zza(bArr, i38, zzhvVar5);
                                                unsafe5.putObject(obj2, j, zzhvVar5.zzc);
                                                unsafe5.putInt(obj2, j2, i41);
                                                i37 = i40;
                                                i9 = i41;
                                                i36 = i33;
                                                i8 = i2;
                                                zzhvVar2 = zzhvVar5;
                                                if (zzd == i38) {
                                                }
                                            }
                                            i37 = i40;
                                            i9 = i41;
                                            i36 = i33;
                                            i8 = i2;
                                            zzhvVar2 = zzhvVar5;
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 63:
                                            i40 = i34;
                                            zzhvVar5 = zzhvVar7;
                                            i41 = i52;
                                            i38 = i67;
                                            if (i53 == 0) {
                                                zzd = zzhw.zzc(bArr, i38, zzhvVar5);
                                                int i69 = zzhvVar5.zza;
                                                zzjo zzd5 = zzd(i33);
                                                if (zzd5 == null || zzd5.zza(i69)) {
                                                    unsafe5.putObject(obj2, j, Integer.valueOf(i69));
                                                    unsafe5.putInt(obj2, j2, i41);
                                                } else {
                                                    zze(obj).zza(i40, Long.valueOf(i69));
                                                }
                                                i37 = i40;
                                                i9 = i41;
                                                i36 = i33;
                                                i8 = i2;
                                                zzhvVar2 = zzhvVar5;
                                                if (zzd == i38) {
                                                }
                                            }
                                            i37 = i40;
                                            i9 = i41;
                                            i36 = i33;
                                            i8 = i2;
                                            zzhvVar2 = zzhvVar5;
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 66:
                                            i40 = i34;
                                            zzhvVar5 = zzhvVar7;
                                            i41 = i52;
                                            i38 = i67;
                                            if (i53 == 0) {
                                                zzd = zzhw.zzc(bArr, i38, zzhvVar5);
                                                unsafe5.putObject(obj2, j, Integer.valueOf(zzio.zze(zzhvVar5.zza)));
                                                unsafe5.putInt(obj2, j2, i41);
                                                i37 = i40;
                                                i9 = i41;
                                                i36 = i33;
                                                i8 = i2;
                                                zzhvVar2 = zzhvVar5;
                                                if (zzd == i38) {
                                                }
                                            }
                                            i37 = i40;
                                            i9 = i41;
                                            i36 = i33;
                                            i8 = i2;
                                            zzhvVar2 = zzhvVar5;
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 67:
                                            i40 = i34;
                                            zzhvVar5 = zzhvVar7;
                                            i41 = i52;
                                            i38 = i67;
                                            if (i53 == 0) {
                                                int zzd6 = zzhw.zzd(bArr, i38, zzhvVar5);
                                                unsafe5.putObject(obj2, j, Long.valueOf(zzio.zza(zzhvVar5.zzb)));
                                                unsafe5.putInt(obj2, j2, i41);
                                                zzd = zzd6;
                                                i37 = i40;
                                                i9 = i41;
                                                i36 = i33;
                                                i8 = i2;
                                                zzhvVar2 = zzhvVar5;
                                                if (zzd == i38) {
                                                }
                                            }
                                            i37 = i40;
                                            i9 = i41;
                                            i36 = i33;
                                            i8 = i2;
                                            zzhvVar2 = zzhvVar5;
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                        case 68:
                                            if (i53 == 3) {
                                                Object zza9 = zza(obj2, i52, i33);
                                                zzhvVar5 = zzhvVar7;
                                                int zza10 = zzhw.zza(zza9, zze(i33), bArr, i67, i2, (i34 & (-8)) | 4, zzhvVar);
                                                zza(obj2, i52, i33, zza9);
                                                i37 = i34;
                                                i9 = i52;
                                                i36 = i33;
                                                zzd = zza10;
                                                i8 = i2;
                                                i38 = i67;
                                                zzhvVar2 = zzhvVar5;
                                                if (zzd == i38) {
                                                }
                                            }
                                            break;
                                        default:
                                            i36 = i33;
                                            zzhvVar2 = zzhvVar7;
                                            i9 = i52;
                                            i8 = i2;
                                            i37 = i34;
                                            i38 = i67;
                                            zzd = i38;
                                            if (zzd == i38) {
                                            }
                                            break;
                                    }
                                } else {
                                    if (i53 == 2) {
                                        Unsafe unsafe6 = zzb;
                                        Object zzf = zzf(i33);
                                        Object object = unsafe6.getObject(obj, j);
                                        if (this.zzr.zzf(object)) {
                                            Object zzb2 = this.zzr.zzb(zzf);
                                            this.zzr.zza(zzb2, object);
                                            unsafe6.putObject(obj, j, zzb2);
                                            object = zzb2;
                                        }
                                        this.zzr.zza(zzf);
                                        this.zzr.zze(object);
                                        int zzc3 = zzhw.zzc(bArr, i67, zzhvVar7);
                                        int i70 = zzhvVar7.zza;
                                        if (i70 < 0 || i70 > i2 - zzc3) {
                                            throw zzjs.zzh();
                                        }
                                        throw null;
                                    }
                                    i35 = i2;
                                    obj2 = obj;
                                }
                            } else {
                                long j3 = i55;
                                Unsafe unsafe7 = zzb;
                                zzjt zzjtVar = (zzjt) unsafe7.getObject(obj2, j);
                                if (!zzjtVar.zzc()) {
                                    int size = zzjtVar.size();
                                    zzjtVar = zzjtVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe7.putObject(obj2, j, zzjtVar);
                                }
                                zzjt zzjtVar2 = zzjtVar;
                                switch (i56) {
                                    case 18:
                                    case 35:
                                        i24 = i2;
                                        i25 = i54;
                                        i26 = i67;
                                        i27 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zzjtVar2);
                                            i11 = zzhw.zzc(bArr, i26, zzhvVar7);
                                            int i71 = zzhvVar7.zza + i11;
                                            if (i11 < i71) {
                                                zzhw.zza(bArr, i11);
                                                throw null;
                                            }
                                            if (i11 != i71) {
                                                throw zzjs.zzh();
                                            }
                                            if (i11 != i26) {
                                                i43 = i3;
                                                i42 = i24;
                                                i47 = i27;
                                                i46 = i25;
                                                zzhvVar6 = zzhvVar7;
                                                i45 = i52;
                                                i48 = i66;
                                                i49 = i7;
                                                unsafe3 = unsafe;
                                                obj2 = obj;
                                                i44 = i11;
                                                break;
                                            } else {
                                                i10 = i11;
                                                i8 = i24;
                                                i47 = i27;
                                                i46 = i25;
                                                zzhvVar2 = zzhvVar7;
                                                i9 = i52;
                                                i48 = i66;
                                                obj2 = obj;
                                                i5 = i3;
                                                break;
                                            }
                                        } else {
                                            if (i53 == 1) {
                                                Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zzjtVar2);
                                                zzhw.zza(bArr, i26);
                                                throw null;
                                            }
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                    case 19:
                                    case 36:
                                        i24 = i2;
                                        i25 = i54;
                                        i26 = i67;
                                        i27 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zzjtVar2);
                                            i11 = zzhw.zzc(bArr, i26, zzhvVar7);
                                            int i72 = zzhvVar7.zza + i11;
                                            if (i11 < i72) {
                                                zzhw.zzb(bArr, i11);
                                                throw null;
                                            }
                                            if (i11 != i72) {
                                                throw zzjs.zzh();
                                            }
                                            if (i11 != i26) {
                                            }
                                        } else {
                                            if (i53 == 5) {
                                                Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zzjtVar2);
                                                zzhw.zzb(bArr, i26);
                                                throw null;
                                            }
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i24 = i2;
                                        i25 = i54;
                                        i26 = i67;
                                        i27 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            zzke zzkeVar = (zzke) zzjtVar2;
                                            i11 = zzhw.zzc(bArr, i26, zzhvVar7);
                                            int i73 = zzhvVar7.zza + i11;
                                            while (i11 < i73) {
                                                i11 = zzhw.zzd(bArr, i11, zzhvVar7);
                                                zzkeVar.zza(zzhvVar7.zzb);
                                            }
                                            if (i11 != i73) {
                                                throw zzjs.zzh();
                                            }
                                        } else {
                                            if (i53 == 0) {
                                                zzke zzkeVar2 = (zzke) zzjtVar2;
                                                i11 = zzhw.zzd(bArr, i26, zzhvVar7);
                                                zzkeVar2.zza(zzhvVar7.zzb);
                                                while (i11 < i24) {
                                                    int zzc4 = zzhw.zzc(bArr, i11, zzhvVar7);
                                                    if (i27 == zzhvVar7.zza) {
                                                        i11 = zzhw.zzd(bArr, zzc4, zzhvVar7);
                                                        zzkeVar2.zza(zzhvVar7.zzb);
                                                    }
                                                }
                                            }
                                            i11 = i26;
                                        }
                                        if (i11 != i26) {
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i24 = i2;
                                        i28 = i54;
                                        i29 = i67;
                                        zzhvVar4 = zzhvVar7;
                                        i30 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            zza3 = zzhw.zza(bArr, i29, zzjtVar2, zzhvVar4);
                                            zzhvVar7 = zzhvVar4;
                                            i11 = zza3;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            if (i11 != i26) {
                                            }
                                        } else {
                                            if (i53 == 0) {
                                                zzhvVar7 = zzhvVar4;
                                                i26 = i29;
                                                i27 = i30;
                                                i25 = i28;
                                                i11 = zzhw.zza(i30, bArr, i29, i2, zzjtVar2, zzhvVar);
                                                if (i11 != i26) {
                                                }
                                            }
                                            zzhvVar7 = zzhvVar4;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i24 = i2;
                                        i28 = i54;
                                        i29 = i67;
                                        zzhvVar4 = zzhvVar7;
                                        i30 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            zzke zzkeVar3 = (zzke) zzjtVar2;
                                            zza3 = zzhw.zzc(bArr, i29, zzhvVar4);
                                            int i74 = zzhvVar4.zza + zza3;
                                            while (zza3 < i74) {
                                                zzkeVar3.zza(zzhw.zzd(bArr, zza3));
                                                zza3 += 8;
                                            }
                                            if (zza3 != i74) {
                                                throw zzjs.zzh();
                                            }
                                            zzhvVar7 = zzhvVar4;
                                            i11 = zza3;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            if (i11 != i26) {
                                            }
                                        } else {
                                            if (i53 == 1) {
                                                zzke zzkeVar4 = (zzke) zzjtVar2;
                                                zzkeVar4.zza(zzhw.zzd(bArr, i29));
                                                i31 = i29 + 8;
                                                while (i31 < i24) {
                                                    int zzc5 = zzhw.zzc(bArr, i31, zzhvVar4);
                                                    if (i30 == zzhvVar4.zza) {
                                                        zzkeVar4.zza(zzhw.zzd(bArr, zzc5));
                                                        i31 = zzc5 + 8;
                                                    } else {
                                                        zzhvVar7 = zzhvVar4;
                                                        i26 = i29;
                                                        i27 = i30;
                                                        i25 = i28;
                                                        i11 = i31;
                                                        if (i11 != i26) {
                                                        }
                                                    }
                                                }
                                                zzhvVar7 = zzhvVar4;
                                                i26 = i29;
                                                i27 = i30;
                                                i25 = i28;
                                                i11 = i31;
                                                if (i11 != i26) {
                                                }
                                            }
                                            zzhvVar7 = zzhvVar4;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i24 = i2;
                                        i28 = i54;
                                        i29 = i67;
                                        zzhvVar4 = zzhvVar7;
                                        i30 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            zzjn zzjnVar = (zzjn) zzjtVar2;
                                            zza3 = zzhw.zzc(bArr, i29, zzhvVar4);
                                            int i75 = zzhvVar4.zza + zza3;
                                            while (zza3 < i75) {
                                                zzjnVar.zzd(zzhw.zzc(bArr, zza3));
                                                zza3 += 4;
                                            }
                                            if (zza3 != i75) {
                                                throw zzjs.zzh();
                                            }
                                            zzhvVar7 = zzhvVar4;
                                            i11 = zza3;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            if (i11 != i26) {
                                            }
                                        } else {
                                            if (i53 == 5) {
                                                zzjn zzjnVar2 = (zzjn) zzjtVar2;
                                                zzjnVar2.zzd(zzhw.zzc(bArr, i29));
                                                i31 = i29 + 4;
                                                while (i31 < i24) {
                                                    int zzc6 = zzhw.zzc(bArr, i31, zzhvVar4);
                                                    if (i30 == zzhvVar4.zza) {
                                                        zzjnVar2.zzd(zzhw.zzc(bArr, zzc6));
                                                        i31 = zzc6 + 4;
                                                    } else {
                                                        zzhvVar7 = zzhvVar4;
                                                        i26 = i29;
                                                        i27 = i30;
                                                        i25 = i28;
                                                        i11 = i31;
                                                        if (i11 != i26) {
                                                        }
                                                    }
                                                }
                                                zzhvVar7 = zzhvVar4;
                                                i26 = i29;
                                                i27 = i30;
                                                i25 = i28;
                                                i11 = i31;
                                                if (i11 != i26) {
                                                }
                                            }
                                            zzhvVar7 = zzhvVar4;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i24 = i2;
                                        i28 = i54;
                                        i29 = i67;
                                        zzhvVar4 = zzhvVar7;
                                        i30 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zzjtVar2);
                                            zza3 = zzhw.zzc(bArr, i29, zzhvVar4);
                                            int i76 = zzhvVar4.zza + zza3;
                                            if (zza3 < i76) {
                                                zzhw.zzd(bArr, zza3, zzhvVar4);
                                                throw null;
                                            }
                                            if (zza3 != i76) {
                                                throw zzjs.zzh();
                                            }
                                            zzhvVar7 = zzhvVar4;
                                            i11 = zza3;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            if (i11 != i26) {
                                            }
                                        } else {
                                            if (i53 == 0) {
                                                Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zzjtVar2);
                                                zzhw.zzd(bArr, i29, zzhvVar4);
                                                long j4 = zzhvVar4.zzb;
                                                throw null;
                                            }
                                            zzhvVar7 = zzhvVar4;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                        break;
                                    case 26:
                                        i24 = i2;
                                        i28 = i54;
                                        i29 = i67;
                                        zzhvVar4 = zzhvVar7;
                                        i30 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            if ((j3 & 536870912) == 0) {
                                                zza3 = zzhw.zzc(bArr, i29, zzhvVar4);
                                                int i77 = zzhvVar4.zza;
                                                if (i77 < 0) {
                                                    throw zzjs.zzf();
                                                }
                                                if (i77 == 0) {
                                                    zzjtVar2.add("");
                                                } else {
                                                    zzjtVar2.add(new String(bArr, zza3, i77, zzjm.zza));
                                                    zza3 += i77;
                                                }
                                                while (zza3 < i24) {
                                                    int zzc7 = zzhw.zzc(bArr, zza3, zzhvVar4);
                                                    if (i30 == zzhvVar4.zza) {
                                                        zza3 = zzhw.zzc(bArr, zzc7, zzhvVar4);
                                                        int i78 = zzhvVar4.zza;
                                                        if (i78 < 0) {
                                                            throw zzjs.zzf();
                                                        }
                                                        if (i78 == 0) {
                                                            zzjtVar2.add("");
                                                        } else {
                                                            zzjtVar2.add(new String(bArr, zza3, i78, zzjm.zza));
                                                            zza3 += i78;
                                                        }
                                                    }
                                                }
                                            } else {
                                                zza3 = zzhw.zzc(bArr, i29, zzhvVar4);
                                                int i79 = zzhvVar4.zza;
                                                if (i79 < 0) {
                                                    throw zzjs.zzf();
                                                }
                                                if (i79 == 0) {
                                                    zzjtVar2.add("");
                                                } else {
                                                    int i80 = zza3 + i79;
                                                    if (!zzmk.zzc(bArr, zza3, i80)) {
                                                        throw zzjs.zzd();
                                                    }
                                                    zzjtVar2.add(new String(bArr, zza3, i79, zzjm.zza));
                                                    zza3 = i80;
                                                }
                                                while (zza3 < i24) {
                                                    int zzc8 = zzhw.zzc(bArr, zza3, zzhvVar4);
                                                    if (i30 == zzhvVar4.zza) {
                                                        zza3 = zzhw.zzc(bArr, zzc8, zzhvVar4);
                                                        int i81 = zzhvVar4.zza;
                                                        if (i81 < 0) {
                                                            throw zzjs.zzf();
                                                        }
                                                        if (i81 == 0) {
                                                            zzjtVar2.add("");
                                                        } else {
                                                            int i82 = zza3 + i81;
                                                            if (!zzmk.zzc(bArr, zza3, i82)) {
                                                                throw zzjs.zzd();
                                                            }
                                                            zzjtVar2.add(new String(bArr, zza3, i81, zzjm.zza));
                                                            zza3 = i82;
                                                        }
                                                    }
                                                }
                                            }
                                            zzhvVar7 = zzhvVar4;
                                            i11 = zza3;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            if (i11 != i26) {
                                            }
                                        }
                                        zzhvVar7 = zzhvVar4;
                                        i26 = i29;
                                        i27 = i30;
                                        i25 = i28;
                                        i11 = i26;
                                        if (i11 != i26) {
                                        }
                                        break;
                                    case 27:
                                        i24 = i2;
                                        i32 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            i28 = i54;
                                            i30 = i32;
                                            i29 = i67;
                                            zzhvVar4 = zzhvVar7;
                                            zza3 = zzhw.zza(zze(i54), i32, bArr, i29, i2, zzjtVar2, zzhvVar);
                                            zzhvVar7 = zzhvVar4;
                                            i11 = zza3;
                                            i26 = i29;
                                            i27 = i30;
                                            i25 = i28;
                                            if (i11 != i26) {
                                            }
                                        }
                                        i25 = i54;
                                        i27 = i32;
                                        i26 = i67;
                                        i11 = i26;
                                        if (i11 != i26) {
                                        }
                                        break;
                                    case 28:
                                        i24 = i2;
                                        i32 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            i11 = zzhw.zzc(bArr, i67, zzhvVar7);
                                            int i83 = zzhvVar7.zza;
                                            if (i83 < 0) {
                                                throw zzjs.zzf();
                                            }
                                            if (i83 > bArr.length - i11) {
                                                throw zzjs.zzh();
                                            }
                                            if (i83 == 0) {
                                                zzjtVar2.add(zzia.zza);
                                            } else {
                                                zzjtVar2.add(zzia.zza(bArr, i11, i83));
                                                i11 += i83;
                                            }
                                            while (i11 < i24) {
                                                int zzc9 = zzhw.zzc(bArr, i11, zzhvVar7);
                                                if (i32 == zzhvVar7.zza) {
                                                    i11 = zzhw.zzc(bArr, zzc9, zzhvVar7);
                                                    int i84 = zzhvVar7.zza;
                                                    if (i84 < 0) {
                                                        throw zzjs.zzf();
                                                    }
                                                    if (i84 > bArr.length - i11) {
                                                        throw zzjs.zzh();
                                                    }
                                                    if (i84 == 0) {
                                                        zzjtVar2.add(zzia.zza);
                                                    } else {
                                                        zzjtVar2.add(zzia.zza(bArr, i11, i84));
                                                        i11 += i84;
                                                    }
                                                } else {
                                                    i25 = i54;
                                                    i27 = i32;
                                                    i26 = i67;
                                                    if (i11 != i26) {
                                                    }
                                                }
                                            }
                                            i25 = i54;
                                            i27 = i32;
                                            i26 = i67;
                                            if (i11 != i26) {
                                            }
                                        }
                                        i25 = i54;
                                        i27 = i32;
                                        i26 = i67;
                                        i11 = i26;
                                        if (i11 != i26) {
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i24 = i2;
                                        i32 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            zza4 = zzhw.zza(bArr, i67, zzjtVar2, zzhvVar7);
                                        } else {
                                            if (i53 == 0) {
                                                zza4 = zzhw.zza(i32, bArr, i67, i2, zzjtVar2, zzhvVar);
                                            }
                                            i25 = i54;
                                            i27 = i32;
                                            i26 = i67;
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                        int i85 = zza4;
                                        zzln.zza(obj, i52, zzjtVar2, zzd(i54), null, this.zzp);
                                        i11 = i85;
                                        i25 = i54;
                                        i27 = i32;
                                        i26 = i67;
                                        if (i11 != i26) {
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i24 = i2;
                                        i32 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            zzjn zzjnVar3 = (zzjn) zzjtVar2;
                                            i11 = zzhw.zzc(bArr, i67, zzhvVar7);
                                            int i86 = zzhvVar7.zza + i11;
                                            while (i11 < i86) {
                                                i11 = zzhw.zzc(bArr, i11, zzhvVar7);
                                                zzjnVar3.zzd(zzio.zze(zzhvVar7.zza));
                                            }
                                            if (i11 != i86) {
                                                throw zzjs.zzh();
                                            }
                                        } else {
                                            if (i53 == 0) {
                                                zzjn zzjnVar4 = (zzjn) zzjtVar2;
                                                i11 = zzhw.zzc(bArr, i67, zzhvVar7);
                                                zzjnVar4.zzd(zzio.zze(zzhvVar7.zza));
                                                while (i11 < i24) {
                                                    int zzc10 = zzhw.zzc(bArr, i11, zzhvVar7);
                                                    if (i32 == zzhvVar7.zza) {
                                                        i11 = zzhw.zzc(bArr, zzc10, zzhvVar7);
                                                        zzjnVar4.zzd(zzio.zze(zzhvVar7.zza));
                                                    }
                                                }
                                            }
                                            i25 = i54;
                                            i27 = i32;
                                            i26 = i67;
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                        i25 = i54;
                                        i27 = i32;
                                        i26 = i67;
                                        if (i11 != i26) {
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        i24 = i2;
                                        i32 = i58;
                                        unsafe = unsafe4;
                                        if (i53 == 2) {
                                            zzke zzkeVar5 = (zzke) zzjtVar2;
                                            i11 = zzhw.zzc(bArr, i67, zzhvVar7);
                                            int i87 = zzhvVar7.zza + i11;
                                            while (i11 < i87) {
                                                i11 = zzhw.zzd(bArr, i11, zzhvVar7);
                                                zzkeVar5.zza(zzio.zza(zzhvVar7.zzb));
                                            }
                                            if (i11 != i87) {
                                                throw zzjs.zzh();
                                            }
                                        } else {
                                            if (i53 == 0) {
                                                zzke zzkeVar6 = (zzke) zzjtVar2;
                                                i11 = zzhw.zzd(bArr, i67, zzhvVar7);
                                                zzkeVar6.zza(zzio.zza(zzhvVar7.zzb));
                                                while (i11 < i24) {
                                                    int zzc11 = zzhw.zzc(bArr, i11, zzhvVar7);
                                                    if (i32 == zzhvVar7.zza) {
                                                        i11 = zzhw.zzd(bArr, zzc11, zzhvVar7);
                                                        zzkeVar6.zza(zzio.zza(zzhvVar7.zzb));
                                                    }
                                                }
                                            }
                                            i25 = i54;
                                            i27 = i32;
                                            i26 = i67;
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                        i25 = i54;
                                        i27 = i32;
                                        i26 = i67;
                                        if (i11 != i26) {
                                        }
                                        break;
                                    case 49:
                                        if (i53 == 3) {
                                            zzll zze = zze(i54);
                                            i32 = i58;
                                            int i88 = (i32 & (-8)) | 4;
                                            unsafe = unsafe4;
                                            i24 = i2;
                                            i11 = zzhw.zza(zze, bArr, i67, i2, i88, zzhvVar);
                                            zzjtVar2.add(zzhvVar7.zzc);
                                            while (i11 < i24) {
                                                int zzc12 = zzhw.zzc(bArr, i11, zzhvVar7);
                                                if (i32 == zzhvVar7.zza) {
                                                    i11 = zzhw.zza(zze, bArr, zzc12, i2, i88, zzhvVar);
                                                    zzjtVar2.add(zzhvVar7.zzc);
                                                } else {
                                                    i25 = i54;
                                                    i27 = i32;
                                                    i26 = i67;
                                                    if (i11 != i26) {
                                                    }
                                                }
                                            }
                                            i25 = i54;
                                            i27 = i32;
                                            i26 = i67;
                                            if (i11 != i26) {
                                            }
                                        } else {
                                            i24 = i2;
                                            unsafe = unsafe4;
                                            i25 = i54;
                                            i26 = i67;
                                            i27 = i58;
                                            i11 = i26;
                                            if (i11 != i26) {
                                            }
                                        }
                                        break;
                                    default:
                                        i24 = i2;
                                        i25 = i54;
                                        i26 = i67;
                                        i27 = i58;
                                        unsafe = unsafe4;
                                        i11 = i26;
                                        if (i11 != i26) {
                                        }
                                        break;
                                }
                            }
                        } else if (i53 == 2) {
                            zzjt zzjtVar3 = (zzjt) unsafe4.getObject(obj2, j);
                            if (!zzjtVar3.zzc()) {
                                int size2 = zzjtVar3.size();
                                zzjtVar3 = zzjtVar3.zza(size2 == 0 ? 10 : size2 << 1);
                                unsafe4.putObject(obj2, j, zzjtVar3);
                            }
                            unsafe3 = unsafe4;
                            i44 = zzhw.zza(zze(i54), i58, bArr, i67, i2, zzjtVar3, zzhvVar);
                            i42 = i2;
                            i46 = i54;
                            i45 = i52;
                            i47 = i58;
                            i48 = i66;
                            i49 = i7;
                            zzhvVar6 = zzhvVar7;
                        } else {
                            i35 = i2;
                            unsafe = unsafe4;
                            i33 = i54;
                            i34 = i58;
                        }
                        i5 = i3;
                        i47 = i34;
                        i10 = i67;
                        zzhvVar2 = zzhvVar7;
                        i9 = i52;
                        i48 = i66;
                        i46 = i33;
                        i8 = i35;
                    }
                }
                if (i47 != i5 || i5 == 0) {
                    if (this.zzh && (zzixVar = zzhvVar2.zzd) != zzix.zza) {
                        zzixVar.zza(this.zzg, i9);
                        i12 = i8;
                        i11 = zzhw.zza(i47, bArr, i10, i2, zze(obj), zzhvVar);
                    } else {
                        i12 = i8;
                        i11 = zzhw.zza(i47, bArr, i10, i2, zze(obj), zzhvVar);
                    }
                    zzhvVar6 = zzhvVar;
                    i42 = i12;
                    i43 = i5;
                    i45 = i9;
                    i49 = i7;
                    unsafe3 = unsafe;
                    i44 = i11;
                } else {
                    i44 = i10;
                    i4 = i8;
                    i49 = i7;
                }
            } else {
                unsafe = unsafe3;
                i4 = i42;
                i5 = i43;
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

    private static long zzd(Object obj, long j) {
        return ((Long) zzmg.zze(obj, j)).longValue();
    }

    private final zzjo zzd(int i) {
        return (zzjo) this.zzd[((i / 3) << 1) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:65:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzkx zza(Class cls, zzkr zzkrVar, zzlb zzlbVar, zzkd zzkdVar, zzmf zzmfVar, zziz zzizVar, zzkm zzkmVar) {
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
                            zza3 = zza((Class) cls2, (String) obj);
                            zze[i80] = zza3;
                        }
                        i17 = i5;
                        i22 = (int) unsafe.objectFieldOffset(zza3);
                        int i81 = i80 + 1;
                        obj2 = zze[i81];
                        if (!(obj2 instanceof Field)) {
                            zza4 = (Field) obj2;
                        } else {
                            zza4 = zza((Class) cls2, (String) obj2);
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
                    Field zza5 = zza((Class) cls2, (String) zze[i2]);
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
                            zza2 = zza((Class) cls2, (String) obj3);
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
            return new zzkx(iArr2, objArr, i5, i6, zzljVar3.zza(), zzljVar3.zzb(), false, iArr, i4, i59, zzlbVar, zzkdVar, zzmfVar, zzizVar, zzkmVar);
        }
        Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zzkrVar);
        throw new NoSuchMethodError();
    }

    private final zzll zze(int i) {
        int i2 = (i / 3) << 1;
        zzll zzllVar = (zzll) this.zzd[i2];
        if (zzllVar != null) {
            return zzllVar;
        }
        zzll zza2 = zzlh.zza().zza((Class) this.zzd[i2 + 1]);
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

    private final Object zza(Object obj, int i, Object obj2, zzmf zzmfVar, Object obj3) {
        zzjo zzd;
        int i2 = this.zzc[i];
        Object zze = zzmg.zze(obj, zzc(i) & 1048575);
        return (zze == null || (zzd = zzd(i)) == null) ? obj2 : zza(i, i2, this.zzr.zze(zze), zzd, obj2, zzmfVar, obj3);
    }

    private final Object zza(int i, int i2, Map map, zzjo zzjoVar, Object obj, zzmf zzmfVar, Object obj2) {
        this.zzr.zza(zzf(i));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzjoVar.zza(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = zzmfVar.zzc(obj2);
                }
                zzif zzc = zzia.zzc(zzkl.zza(null, entry.getKey(), entry.getValue()));
                try {
                    zzkl.zza(zzc.zzb(), null, entry.getKey(), entry.getValue());
                    zzmfVar.zza(obj, i2, zzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj;
    }

    private final Object zzf(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private final Object zza(Object obj, int i) {
        zzll zze = zze(i);
        long zzc = zzc(i) & 1048575;
        if (!zzc(obj, i)) {
            return zze.zza();
        }
        Object object = zzb.getObject(obj, zzc);
        if (zzg(object)) {
            return object;
        }
        Object zza2 = zze.zza();
        if (object != null) {
            zze.zza(zza2, object);
        }
        return zza2;
    }

    private final Object zza(Object obj, int i, int i2) {
        zzll zze = zze(i2);
        if (!zzc(obj, i, i2)) {
            return zze.zza();
        }
        Object object = zzb.getObject(obj, zzc(i2) & 1048575);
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
    public final Object zza() {
        return this.zzn.zza(this.zzg);
    }

    private static Field zza(Class cls, String str) {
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

    private zzkx(int[] iArr, Object[] objArr, int i, int i2, zzkt zzktVar, zzle zzleVar, boolean z, int[] iArr2, int i3, int i4, zzlb zzlbVar, zzkd zzkdVar, zzmf zzmfVar, zziz zzizVar, zzkm zzkmVar) {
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

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zzc(Object obj) {
        if (zzg(obj)) {
            if (obj instanceof zzjk) {
                zzjk zzjkVar = (zzjk) obj;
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
                        if (zzc(obj, this.zzc[i], i)) {
                            zze(i).zzc(zzb.getObject(obj, j));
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
                                this.zzo.zzb(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    unsafe.putObject(obj, j, this.zzr.zzc(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                if (zzc(obj, i)) {
                    zze(i).zzc(zzb.getObject(obj, j));
                }
            }
            this.zzp.zzf(obj);
            if (this.zzh) {
                this.zzq.zzc(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zza(Object obj, Object obj2) {
        zzf(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzc = zzc(i);
            long j = 1048575 & zzc;
            int i2 = this.zzc[i];
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zza(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzb(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzd(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzd(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzc(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzd(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzc(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzc(obj2, i)) {
                        zzmg.zzc(obj, j, zzmg.zzh(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zze(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zza(obj, obj2, i);
                    break;
                case 10:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zze(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzc(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzc(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzc(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzd(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzc(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzc(obj2, i)) {
                        zzmg.zza(obj, j, zzmg.zzd(obj2, j));
                        zzb(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zza(obj, obj2, i);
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
                    this.zzo.zza(obj, obj2, j);
                    break;
                case 50:
                    zzln.zza(this.zzr, obj, obj2, j);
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
                    if (zzc(obj2, i2, i)) {
                        zzmg.zza(obj, j, zzmg.zze(obj2, j));
                        zzb(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzb(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc(obj2, i2, i)) {
                        zzmg.zza(obj, j, zzmg.zze(obj2, j));
                        zzb(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(obj, obj2, i);
                    break;
            }
        }
        zzln.zza(this.zzp, obj, obj2);
        if (this.zzh) {
            zzln.zza(this.zzq, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zza(Object obj, byte[] bArr, int i, int i2, zzhv zzhvVar) {
        zza(obj, bArr, i, i2, 0, zzhvVar);
    }

    private final void zza(Object obj, Object obj2, int i) {
        if (zzc(obj2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(obj2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(obj2));
            }
            zzll zze = zze(i);
            if (!zzc(obj, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(obj, zzc, object);
                } else {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(obj, zzc, zza2);
                }
                zzb(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzc);
            if (!zzg(object2)) {
                Object zza3 = zze.zza();
                zze.zza(zza3, object2);
                unsafe.putObject(obj, zzc, zza3);
                object2 = zza3;
            }
            zze.zza(object2, object);
        }
    }

    private final void zzb(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzc(obj2, i2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(obj2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(obj2));
            }
            zzll zze = zze(i);
            if (!zzc(obj, i2, i)) {
                if (!zzg(object)) {
                    unsafe.putObject(obj, zzc, object);
                } else {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(obj, zzc, zza2);
                }
                zzb(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzc);
            if (!zzg(object2)) {
                Object zza3 = zze.zza();
                zze.zza(zza3, object2);
                unsafe.putObject(obj, zzc, zza3);
                object2 = zza3;
            }
            zze.zza(object2, object);
        }
    }

    private final void zzb(Object obj, int i) {
        int zzb2 = zzb(i);
        long j = 1048575 & zzb2;
        if (j == 1048575) {
            return;
        }
        zzmg.zza(obj, j, (1 << (zzb2 >>> 20)) | zzmg.zzc(obj, j));
    }

    private final void zzb(Object obj, int i, int i2) {
        zzmg.zza(obj, zzb(i2) & 1048575, i);
    }

    private final void zza(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzc(i) & 1048575, obj2);
        zzb(obj, i);
    }

    private final void zza(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzc(i2) & 1048575, obj2);
        zzb(obj, i, i2);
    }

    private final void zza(zzna zznaVar, int i, Object obj, int i2) {
        if (obj != null) {
            this.zzr.zza(zzf(i2));
            zznaVar.zza(i, (zzkk) null, this.zzr.zzd(obj));
        }
    }

    private static void zza(int i, Object obj, zzna zznaVar) {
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
    public final void zza(Object obj, zzna zznaVar) {
        Map.Entry entry;
        Iterator it;
        int length;
        int i;
        Iterator it2;
        int i2;
        Map.Entry entry2;
        int i3;
        int i4;
        int i5;
        Map.Entry entry3;
        int i6;
        int i7;
        Unsafe unsafe;
        Iterator it3;
        Map.Entry entry4;
        int length2;
        zzna zznaVar2 = zznaVar;
        int i8 = 267386880;
        int i9 = 1048575;
        if (zznaVar.zza() == 2) {
            zza(this.zzp, obj, zznaVar2);
            if (this.zzh) {
                zzjd zza2 = this.zzq.zza(obj);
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
                                if (zzc(obj, length2)) {
                                    zznaVar2.zza(i10, zzmg.zza(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zza(i10, zzmg.zzb(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zzb(i10, zzmg.zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zze(i10, zzmg.zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zzc(i10, zzmg.zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 5:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zza(i10, zzmg.zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 6:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zzb(i10, zzmg.zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zza(i10, zzmg.zzh(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 8:
                                if (zzc(obj, length2)) {
                                    zza(i10, zzmg.zze(obj, zzc & 1048575), zznaVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zzb(i10, zzmg.zze(obj, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 10:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zza(i10, (zzia) zzmg.zze(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 11:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zzf(i10, zzmg.zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 12:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zza(i10, zzmg.zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 13:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zzd(i10, zzmg.zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 14:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zzc(i10, zzmg.zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 15:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zze(i10, zzmg.zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 16:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zzd(i10, zzmg.zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 17:
                                if (zzc(obj, length2)) {
                                    zznaVar2.zza(i10, zzmg.zze(obj, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 18:
                                zzln.zzb(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 19:
                                zzln.zzf(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 20:
                                zzln.zzh(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 21:
                                zzln.zzn(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 22:
                                zzln.zzg(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 23:
                                zzln.zze(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 24:
                                zzln.zzd(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 25:
                                zzln.zza(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 26:
                                zzln.zzb(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2);
                                break;
                            case 27:
                                zzln.zzb(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, zze(length2));
                                break;
                            case 28:
                                zzln.zza(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2);
                                break;
                            case 29:
                                zzln.zzm(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 30:
                                zzln.zzc(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 31:
                                zzln.zzi(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 32:
                                zzln.zzj(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 33:
                                zzln.zzk(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 34:
                                zzln.zzl(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, false);
                                break;
                            case 35:
                                zzln.zzb(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 36:
                                zzln.zzf(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 37:
                                zzln.zzh(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 38:
                                zzln.zzn(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 39:
                                zzln.zzg(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 40:
                                zzln.zze(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 41:
                                zzln.zzd(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 42:
                                zzln.zza(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 43:
                                zzln.zzm(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 44:
                                zzln.zzc(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 45:
                                zzln.zzi(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 46:
                                zzln.zzj(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 47:
                                zzln.zzk(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 48:
                                zzln.zzl(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, true);
                                break;
                            case 49:
                                zzln.zza(this.zzc[length2], (List) zzmg.zze(obj, zzc & 1048575), zznaVar2, zze(length2));
                                break;
                            case 50:
                                zza(zznaVar2, i10, zzmg.zze(obj, zzc & 1048575), length2);
                                break;
                            case 51:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zza(i10, zza(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 52:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zza(i10, zzb(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zzb(i10, zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zze(i10, zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 55:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zzc(i10, zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 56:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zza(i10, zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 57:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zzb(i10, zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 58:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zza(i10, zze(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 59:
                                if (zzc(obj, i10, length2)) {
                                    zza(i10, zzmg.zze(obj, zzc & 1048575), zznaVar2);
                                    break;
                                } else {
                                    break;
                                }
                            case 60:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zzb(i10, zzmg.zze(obj, zzc & 1048575), zze(length2));
                                    break;
                                } else {
                                    break;
                                }
                            case 61:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zza(i10, (zzia) zzmg.zze(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 62:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zzf(i10, zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 63:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zza(i10, zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 64:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zzd(i10, zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 65:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zzc(i10, zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 66:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zze(i10, zzc(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 67:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zzd(i10, zzd(obj, zzc & 1048575));
                                    break;
                                } else {
                                    break;
                                }
                            case 68:
                                if (zzc(obj, i10, length2)) {
                                    zznaVar2.zza(i10, zzmg.zze(obj, zzc & 1048575), zze(length2));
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
            zzjd zza3 = this.zzq.zza(obj);
            if (!zza3.zza.isEmpty()) {
                Iterator zzd = zza3.zzd();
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
                                i12 = unsafe2.getInt(obj, i16);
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
                            if (!zza(obj, i7, i5, i3, i4)) {
                                break;
                            } else {
                                zznaVar2.zza(i13, zzmg.zza(obj, j));
                                continue;
                            }
                        case 1:
                            i5 = i2;
                            entry3 = entry2;
                            i6 = length;
                            i7 = i;
                            unsafe = unsafe2;
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, zzmg.zzb(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zzb(i13, unsafe.getLong(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zze(i13, unsafe.getLong(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zzc(i13, unsafe.getInt(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, unsafe.getLong(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zzb(i13, unsafe.getInt(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, zzmg.zzh(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zza(i13, unsafe.getObject(obj, j), zznaVar2);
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zzb(i13, unsafe.getObject(obj, j), zze(i7));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, (zzia) unsafe.getObject(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zzf(i13, unsafe.getInt(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zza(i13, unsafe.getInt(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zzd(i13, unsafe.getInt(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zzc(i13, unsafe.getLong(obj, j));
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
                            if (zza(obj, i7, i5, i3, i4)) {
                                zznaVar2.zze(i13, unsafe.getInt(obj, j));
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
                            if (zza(obj, i7, i2, i3, i4)) {
                                zznaVar2.zzd(i13, unsafe.getLong(obj, j));
                                break;
                            } else {
                                continue;
                            }
                        case 17:
                            entry3 = entry2;
                            i7 = i;
                            i6 = length;
                            unsafe = unsafe2;
                            if (zza(obj, i, i2, i3, i4)) {
                                zznaVar2 = zznaVar;
                                zznaVar2.zza(i13, unsafe.getObject(obj, j), zze(i7));
                            } else {
                                zznaVar2 = zznaVar;
                            }
                            i5 = i2;
                            continue;
                        case 18:
                            zzln.zzb(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 19:
                            zzln.zzf(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 20:
                            zzln.zzh(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 21:
                            zzln.zzn(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 22:
                            zzln.zzg(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 23:
                            zzln.zze(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 24:
                            zzln.zzd(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 25:
                            zzln.zza(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 26:
                            zzln.zzb(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2);
                            break;
                        case 27:
                            zzln.zzb(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, zze(i));
                            break;
                        case 28:
                            zzln.zza(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2);
                            break;
                        case 29:
                            zzln.zzm(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 30:
                            zzln.zzc(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 31:
                            zzln.zzi(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 32:
                            zzln.zzj(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 33:
                            zzln.zzk(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 34:
                            zzln.zzl(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, false);
                            break;
                        case 35:
                            zzln.zzb(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 36:
                            zzln.zzf(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 37:
                            zzln.zzh(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 38:
                            zzln.zzn(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 39:
                            zzln.zzg(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 40:
                            zzln.zze(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 41:
                            zzln.zzd(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 42:
                            zzln.zza(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 43:
                            zzln.zzm(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 44:
                            zzln.zzc(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 45:
                            zzln.zzi(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 46:
                            zzln.zzj(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 47:
                            zzln.zzk(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 48:
                            zzln.zzl(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, true);
                            break;
                        case 49:
                            zzln.zza(this.zzc[i], (List) unsafe2.getObject(obj, j), zznaVar2, zze(i));
                            break;
                        case 50:
                            zza(zznaVar2, i13, unsafe2.getObject(obj, j), i);
                            break;
                        case 51:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zza(i13, zza(obj, j));
                                break;
                            }
                            break;
                        case 52:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zza(i13, zzb(obj, j));
                                break;
                            }
                            break;
                        case 53:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zzb(i13, zzd(obj, j));
                                break;
                            }
                            break;
                        case 54:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zze(i13, zzd(obj, j));
                                break;
                            }
                            break;
                        case 55:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zzc(i13, zzc(obj, j));
                                break;
                            }
                            break;
                        case 56:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zza(i13, zzd(obj, j));
                                break;
                            }
                            break;
                        case 57:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zzb(i13, zzc(obj, j));
                                break;
                            }
                            break;
                        case 58:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zza(i13, zze(obj, j));
                                break;
                            }
                            break;
                        case 59:
                            if (zzc(obj, i13, i)) {
                                zza(i13, unsafe2.getObject(obj, j), zznaVar2);
                                break;
                            }
                            break;
                        case 60:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zzb(i13, unsafe2.getObject(obj, j), zze(i));
                                break;
                            }
                            break;
                        case 61:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zza(i13, (zzia) unsafe2.getObject(obj, j));
                                break;
                            }
                            break;
                        case 62:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zzf(i13, zzc(obj, j));
                                break;
                            }
                            break;
                        case 63:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zza(i13, zzc(obj, j));
                                break;
                            }
                            break;
                        case 64:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zzd(i13, zzc(obj, j));
                                break;
                            }
                            break;
                        case 65:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zzc(i13, zzd(obj, j));
                                break;
                            }
                            break;
                        case 66:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zze(i13, zzc(obj, j));
                                break;
                            }
                            break;
                        case 67:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zzd(i13, zzd(obj, j));
                                break;
                            }
                            break;
                        case 68:
                            if (zzc(obj, i13, i)) {
                                zznaVar2.zza(i13, unsafe2.getObject(obj, j), zze(i));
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
                Iterator it4 = it;
                while (entry != null) {
                    this.zzq.zza(zznaVar2, entry);
                    entry = it4.hasNext() ? (Map.Entry) it4.next() : null;
                }
                zza(this.zzp, obj, zznaVar2);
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
        Iterator it42 = it;
        while (entry != null) {
        }
        zza(this.zzp, obj, zznaVar2);
    }

    private static void zza(zzmf zzmfVar, Object obj, zzna zznaVar) {
        zzmfVar.zzb(zzmfVar.zzd(obj), zznaVar);
    }

    private final boolean zzc(Object obj, Object obj2, int i) {
        return zzc(obj, i) == zzc(obj2, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        if (com.google.android.gms.internal.measurement.zzln.zza(com.google.android.gms.internal.measurement.zzmg.zze(r10, r6), com.google.android.gms.internal.measurement.zzmg.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a2, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b3, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d6, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ec, code lost:
    
        if (com.google.android.gms.internal.measurement.zzln.zza(com.google.android.gms.internal.measurement.zzmg.zze(r10, r6), com.google.android.gms.internal.measurement.zzmg.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0102, code lost:
    
        if (com.google.android.gms.internal.measurement.zzln.zza(com.google.android.gms.internal.measurement.zzmg.zze(r10, r6), com.google.android.gms.internal.measurement.zzmg.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0118, code lost:
    
        if (com.google.android.gms.internal.measurement.zzln.zza(com.google.android.gms.internal.measurement.zzmg.zze(r10, r6), com.google.android.gms.internal.measurement.zzmg.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012a, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzh(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzh(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x013c, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0150, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0162, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzc(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzc(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0176, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018a, code lost:
    
        if (com.google.android.gms.internal.measurement.zzmg.zzd(r10, r6) == com.google.android.gms.internal.measurement.zzmg.zzd(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzmg.zzb(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzmg.zzb(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c0, code lost:
    
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzmg.zza(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzmg.zza(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (com.google.android.gms.internal.measurement.zzln.zza(com.google.android.gms.internal.measurement.zzmg.zze(r10, r6), com.google.android.gms.internal.measurement.zzmg.zze(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0017. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzb(Object obj, Object obj2) {
        int length = this.zzc.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int zzc = zzc(i);
                long j = zzc & 1048575;
                switch ((zzc & 267386880) >>> 20) {
                    case 0:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (zzc(obj, obj2, i)) {
                            break;
                        }
                        z = false;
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
                        z = zzln.zza(zzmg.zze(obj, j), zzmg.zze(obj2, j));
                        break;
                    case 50:
                        z = zzln.zza(zzmg.zze(obj, j), zzmg.zze(obj2, j));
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
                        if (zzmg.zzc(obj, zzb2) == zzmg.zzc(obj2, zzb2)) {
                            break;
                        }
                        z = false;
                        break;
                }
                if (!z) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzp.zzd(obj).equals(this.zzp.zzd(obj2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzq.zza(obj).equals(this.zzq.zza(obj2));
                }
                return true;
            }
        }
    }

    private final boolean zzc(Object obj, int i) {
        int zzb2 = zzb(i);
        long j = zzb2 & 1048575;
        if (j != 1048575) {
            return (zzmg.zzc(obj, j) & (1 << (zzb2 >>> 20))) != 0;
        }
        int zzc = zzc(i);
        long j2 = zzc & 1048575;
        switch ((zzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzmg.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmg.zzb(obj, j2)) != 0;
            case 2:
                return zzmg.zzd(obj, j2) != 0;
            case 3:
                return zzmg.zzd(obj, j2) != 0;
            case 4:
                return zzmg.zzc(obj, j2) != 0;
            case 5:
                return zzmg.zzd(obj, j2) != 0;
            case 6:
                return zzmg.zzc(obj, j2) != 0;
            case 7:
                return zzmg.zzh(obj, j2);
            case 8:
                Object zze = zzmg.zze(obj, j2);
                if (zze instanceof String) {
                    return !((String) zze).isEmpty();
                }
                if (zze instanceof zzia) {
                    return !zzia.zza.equals(zze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzmg.zze(obj, j2) != null;
            case 10:
                return !zzia.zza.equals(zzmg.zze(obj, j2));
            case 11:
                return zzmg.zzc(obj, j2) != 0;
            case 12:
                return zzmg.zzc(obj, j2) != 0;
            case 13:
                return zzmg.zzc(obj, j2) != 0;
            case 14:
                return zzmg.zzd(obj, j2) != 0;
            case 15:
                return zzmg.zzc(obj, j2) != 0;
            case 16:
                return zzmg.zzd(obj, j2) != 0;
            case 17:
                return zzmg.zze(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzc(obj, i);
        }
        return (i3 & i4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final boolean zzd(Object obj) {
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
                    i4 = zzb.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i3;
                i2 = i4;
            }
            if ((268435456 & zzc) != 0 && !zza(obj, i6, i, i2, i10)) {
                return false;
            }
            int i11 = (267386880 & zzc) >>> 20;
            if (i11 == 9 || i11 == 17) {
                if (zza(obj, i6, i, i2, i10) && !zza(obj, zzc, zze(i6))) {
                    return false;
                }
            } else {
                if (i11 != 27) {
                    if (i11 == 60 || i11 == 68) {
                        if (zzc(obj, i7, i6) && !zza(obj, zzc, zze(i6))) {
                            return false;
                        }
                    } else if (i11 != 49) {
                        if (i11 == 50 && !this.zzr.zzd(zzmg.zze(obj, zzc & 1048575)).isEmpty()) {
                            this.zzr.zza(zzf(i6));
                            throw null;
                        }
                    }
                }
                List list = (List) zzmg.zze(obj, zzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzll zze = zze(i6);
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
        return !this.zzh || this.zzq.zza(obj).zzg();
    }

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

    private final boolean zzc(Object obj, int i, int i2) {
        return zzmg.zzc(obj, (long) (zzb(i2) & 1048575)) == i;
    }

    private static boolean zze(Object obj, long j) {
        return ((Boolean) zzmg.zze(obj, j)).booleanValue();
    }
}
