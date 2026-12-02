package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzbb {
    public static zzap zza(String str, zzae zzaeVar, zzg zzgVar, List list) {
        double min;
        Double valueOf = Double.valueOf(-1.0d);
        String str2 = ",";
        double d6 = 0.0d;
        zzai zzaiVar = null;
        int i6 = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    zzh.zzh("toString", 0, list);
                    return new zzat(zzaeVar.zzj(","));
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    zzap zzd = zzaeVar.zzd();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            zzap zzb = zzgVar.zzb((zzap) it.next());
                            if (!(zzb instanceof zzag)) {
                                zzae zzaeVar2 = (zzae) zzd;
                                int zzc = zzaeVar2.zzc();
                                if (zzb instanceof zzae) {
                                    zzae zzaeVar3 = (zzae) zzb;
                                    Iterator zzk = zzaeVar3.zzk();
                                    while (zzk.hasNext()) {
                                        Integer num = (Integer) zzk.next();
                                        zzaeVar2.zzq(num.intValue() + zzc, zzaeVar3.zze(num.intValue()));
                                    }
                                } else {
                                    zzaeVar2.zzq(zzc, zzb);
                                }
                            } else {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                        }
                    }
                    return zzd;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    zzh.zzh("filter", 1, list);
                    zzap zzb2 = zzgVar.zzb((zzap) list.get(0));
                    if (zzb2 instanceof zzao) {
                        if (zzaeVar.zzb() == 0) {
                            return new zzae();
                        }
                        zzap zzd2 = zzaeVar.zzd();
                        zzae zzb3 = zzb(zzaeVar, zzgVar, (zzao) zzb2, null, Boolean.TRUE);
                        zzae zzaeVar4 = new zzae();
                        Iterator zzk2 = zzb3.zzk();
                        while (zzk2.hasNext()) {
                            zzaeVar4.zzq(zzaeVar4.zzc(), ((zzae) zzd2).zze(((Integer) zzk2.next()).intValue()));
                        }
                        return zzaeVar4;
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    return zzc(zzaeVar, zzgVar, list, true);
                }
                break;
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new zzae();
                    }
                    int zza = (int) zzh.zza(zzgVar.zzb((zzap) list.get(0)).zzh().doubleValue());
                    if (zza < 0) {
                        zza = Math.max(0, zza + zzaeVar.zzc());
                    } else if (zza > zzaeVar.zzc()) {
                        zza = zzaeVar.zzc();
                    }
                    int zzc2 = zzaeVar.zzc();
                    zzae zzaeVar5 = new zzae();
                    if (list.size() > 1) {
                        int max = Math.max(0, (int) zzh.zza(zzgVar.zzb((zzap) list.get(1)).zzh().doubleValue()));
                        if (max > 0) {
                            for (int i7 = zza; i7 < Math.min(zzc2, zza + max); i7++) {
                                zzaeVar5.zzq(zzaeVar5.zzc(), zzaeVar.zze(zza));
                                zzaeVar.zzp(zza);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i8 = 2; i8 < list.size(); i8++) {
                                zzap zzb4 = zzgVar.zzb((zzap) list.get(i8));
                                if (!(zzb4 instanceof zzag)) {
                                    zzaeVar.zzo((zza + i8) - 2, zzb4);
                                } else {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                            }
                        }
                    } else {
                        while (zza < zzc2) {
                            zzaeVar5.zzq(zzaeVar5.zzc(), zzaeVar.zze(zza));
                            zzaeVar.zzq(zza, null);
                            zza++;
                        }
                    }
                    return zzaeVar5;
                }
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    zzh.zzh("forEach", 1, list);
                    zzap zzb5 = zzgVar.zzb((zzap) list.get(0));
                    if (zzb5 instanceof zzao) {
                        if (zzaeVar.zzb() == 0) {
                            return zzap.zzf;
                        }
                        zzb(zzaeVar, zzgVar, (zzao) zzb5, null, null);
                        return zzap.zzf;
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    zzh.zzj("lastIndexOf", 2, list);
                    zzap zzapVar = zzap.zzf;
                    if (!list.isEmpty()) {
                        zzapVar = zzgVar.zzb((zzap) list.get(0));
                    }
                    double zzc3 = zzaeVar.zzc() - 1;
                    if (list.size() > 1) {
                        zzap zzb6 = zzgVar.zzb((zzap) list.get(1));
                        zzc3 = Double.isNaN(zzb6.zzh().doubleValue()) ? zzaeVar.zzc() - 1 : zzh.zza(zzb6.zzh().doubleValue());
                        if (zzc3 < 0.0d) {
                            zzc3 += zzaeVar.zzc();
                        }
                    }
                    if (zzc3 < 0.0d) {
                        return new zzah(valueOf);
                    }
                    for (int min2 = (int) Math.min(zzaeVar.zzc(), zzc3); min2 >= 0; min2--) {
                        if (zzaeVar.zzs(min2) && zzh.zzl(zzaeVar.zze(min2), zzapVar)) {
                            return new zzah(Double.valueOf(min2));
                        }
                    }
                    return new zzah(valueOf);
                }
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        zzae zzaeVar6 = new zzae();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            zzap zzb7 = zzgVar.zzb((zzap) it2.next());
                            if (!(zzb7 instanceof zzag)) {
                                zzaeVar6.zzq(zzaeVar6.zzc(), zzb7);
                            } else {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                        }
                        int zzc4 = zzaeVar6.zzc();
                        Iterator zzk3 = zzaeVar.zzk();
                        while (zzk3.hasNext()) {
                            Integer num2 = (Integer) zzk3.next();
                            zzaeVar6.zzq(num2.intValue() + zzc4, zzaeVar.zze(num2.intValue()));
                        }
                        zzaeVar.zzn();
                        Iterator zzk4 = zzaeVar6.zzk();
                        while (zzk4.hasNext()) {
                            Integer num3 = (Integer) zzk4.next();
                            zzaeVar.zzq(num3.intValue(), zzaeVar6.zze(num3.intValue()));
                        }
                    }
                    return new zzah(Double.valueOf(zzaeVar.zzc()));
                }
                break;
            case 107868:
                if (str.equals("map")) {
                    zzh.zzh("map", 1, list);
                    zzap zzb8 = zzgVar.zzb((zzap) list.get(0));
                    if (zzb8 instanceof zzao) {
                        if (zzaeVar.zzc() == 0) {
                            return new zzae();
                        }
                        return zzb(zzaeVar, zzgVar, (zzao) zzb8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                break;
            case 111185:
                if (str.equals("pop")) {
                    zzh.zzh("pop", 0, list);
                    int zzc5 = zzaeVar.zzc();
                    if (zzc5 == 0) {
                        return zzap.zzf;
                    }
                    int i9 = zzc5 - 1;
                    zzap zze = zzaeVar.zze(i9);
                    zzaeVar.zzp(i9);
                    return zze;
                }
                break;
            case 3267882:
                if (str.equals("join")) {
                    zzh.zzj("join", 1, list);
                    if (zzaeVar.zzc() == 0) {
                        return zzap.zzm;
                    }
                    if (!list.isEmpty()) {
                        zzap zzb9 = zzgVar.zzb((zzap) list.get(0));
                        if (!(zzb9 instanceof zzan) && !(zzb9 instanceof zzau)) {
                            str2 = zzb9.zzi();
                        } else {
                            str2 = "";
                        }
                    }
                    return new zzat(zzaeVar.zzj(str2));
                }
                break;
            case 3452698:
                if (str.equals("push")) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            zzaeVar.zzq(zzaeVar.zzc(), zzgVar.zzb((zzap) it3.next()));
                        }
                    }
                    return new zzah(Double.valueOf(zzaeVar.zzc()));
                }
                break;
            case 3536116:
                if (str.equals("some")) {
                    zzh.zzh("some", 1, list);
                    zzap zzb10 = zzgVar.zzb((zzap) list.get(0));
                    if (zzb10 instanceof zzai) {
                        if (zzaeVar.zzc() == 0) {
                            return zzap.zzl;
                        }
                        zzai zzaiVar2 = (zzai) zzb10;
                        Iterator zzk5 = zzaeVar.zzk();
                        while (zzk5.hasNext()) {
                            int intValue = ((Integer) zzk5.next()).intValue();
                            if (zzaeVar.zzs(intValue) && zzaiVar2.zza(zzgVar, Arrays.asList(zzaeVar.zze(intValue), new zzah(Double.valueOf(intValue)), zzaeVar)).zzg().booleanValue()) {
                                return zzap.zzk;
                            }
                        }
                        return zzap.zzl;
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                break;
            case 3536286:
                if (str.equals("sort")) {
                    zzh.zzj("sort", 1, list);
                    if (zzaeVar.zzc() >= 2) {
                        List zzm = zzaeVar.zzm();
                        if (!list.isEmpty()) {
                            zzap zzb11 = zzgVar.zzb((zzap) list.get(0));
                            if (zzb11 instanceof zzai) {
                                zzaiVar = (zzai) zzb11;
                            } else {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                        }
                        Collections.sort(zzm, new zzba(zzaiVar, zzgVar));
                        zzaeVar.zzn();
                        Iterator it4 = zzm.iterator();
                        while (it4.hasNext()) {
                            zzaeVar.zzq(i6, (zzap) it4.next());
                            i6++;
                        }
                    }
                    return zzaeVar;
                }
                break;
            case 96891675:
                if (str.equals("every")) {
                    zzh.zzh("every", 1, list);
                    zzap zzb12 = zzgVar.zzb((zzap) list.get(0));
                    if (zzb12 instanceof zzao) {
                        if (zzaeVar.zzc() == 0) {
                            return zzap.zzk;
                        }
                        if (zzb(zzaeVar, zzgVar, (zzao) zzb12, Boolean.FALSE, Boolean.TRUE).zzc() != zzaeVar.zzc()) {
                            return zzap.zzl;
                        }
                        return zzap.zzk;
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                break;
            case 109407362:
                if (str.equals("shift")) {
                    zzh.zzh("shift", 0, list);
                    if (zzaeVar.zzc() == 0) {
                        return zzap.zzf;
                    }
                    zzap zze2 = zzaeVar.zze(0);
                    zzaeVar.zzp(0);
                    return zze2;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    zzh.zzj("slice", 2, list);
                    if (list.isEmpty()) {
                        return zzaeVar.zzd();
                    }
                    double zzc6 = zzaeVar.zzc();
                    double zza2 = zzh.zza(zzgVar.zzb((zzap) list.get(0)).zzh().doubleValue());
                    if (zza2 < 0.0d) {
                        min = Math.max(zza2 + zzc6, 0.0d);
                    } else {
                        min = Math.min(zza2, zzc6);
                    }
                    if (list.size() == 2) {
                        double zza3 = zzh.zza(zzgVar.zzb((zzap) list.get(1)).zzh().doubleValue());
                        if (zza3 < 0.0d) {
                            zzc6 = Math.max(zzc6 + zza3, 0.0d);
                        } else {
                            zzc6 = Math.min(zzc6, zza3);
                        }
                    }
                    zzae zzaeVar7 = new zzae();
                    for (int i10 = (int) min; i10 < zzc6; i10++) {
                        zzaeVar7.zzq(zzaeVar7.zzc(), zzaeVar.zze(i10));
                    }
                    return zzaeVar7;
                }
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    return zzc(zzaeVar, zzgVar, list, false);
                }
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    zzh.zzh("reverse", 0, list);
                    int zzc7 = zzaeVar.zzc();
                    if (zzc7 != 0) {
                        while (i6 < zzc7 / 2) {
                            if (zzaeVar.zzs(i6)) {
                                zzap zze3 = zzaeVar.zze(i6);
                                zzaeVar.zzq(i6, null);
                                int i11 = (zzc7 - 1) - i6;
                                if (zzaeVar.zzs(i11)) {
                                    zzaeVar.zzq(i6, zzaeVar.zze(i11));
                                }
                                zzaeVar.zzq(i11, zze3);
                            }
                            i6++;
                        }
                    }
                    return zzaeVar;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    zzh.zzj("indexOf", 2, list);
                    zzap zzapVar2 = zzap.zzf;
                    if (!list.isEmpty()) {
                        zzapVar2 = zzgVar.zzb((zzap) list.get(0));
                    }
                    if (list.size() > 1) {
                        double zza4 = zzh.zza(zzgVar.zzb((zzap) list.get(1)).zzh().doubleValue());
                        if (zza4 >= zzaeVar.zzc()) {
                            return new zzah(valueOf);
                        }
                        if (zza4 < 0.0d) {
                            d6 = zzaeVar.zzc() + zza4;
                        } else {
                            d6 = zza4;
                        }
                    }
                    Iterator zzk6 = zzaeVar.zzk();
                    while (zzk6.hasNext()) {
                        int intValue2 = ((Integer) zzk6.next()).intValue();
                        double d7 = intValue2;
                        if (d7 >= d6 && zzh.zzl(zzaeVar.zze(intValue2), zzapVar2)) {
                            return new zzah(Double.valueOf(d7));
                        }
                    }
                    return new zzah(valueOf);
                }
                break;
        }
        throw new IllegalArgumentException("Command not supported");
    }

    private static zzae zzb(zzae zzaeVar, zzg zzgVar, zzai zzaiVar, Boolean bool, Boolean bool2) {
        zzae zzaeVar2 = new zzae();
        Iterator zzk = zzaeVar.zzk();
        while (zzk.hasNext()) {
            int intValue = ((Integer) zzk.next()).intValue();
            if (zzaeVar.zzs(intValue)) {
                zzap zza = zzaiVar.zza(zzgVar, Arrays.asList(zzaeVar.zze(intValue), new zzah(Double.valueOf(intValue)), zzaeVar));
                if (zza.zzg().equals(bool)) {
                    break;
                }
                if (bool2 == null || zza.zzg().equals(bool2)) {
                    zzaeVar2.zzq(intValue, zza);
                }
            }
        }
        return zzaeVar2;
    }

    private static zzap zzc(zzae zzaeVar, zzg zzgVar, List list, boolean z6) {
        zzap zzapVar;
        int i6;
        int i7;
        zzh.zzi("reduce", 1, list);
        zzh.zzj("reduce", 2, list);
        zzap zzb = zzgVar.zzb((zzap) list.get(0));
        if (zzb instanceof zzai) {
            if (list.size() == 2) {
                zzapVar = zzgVar.zzb((zzap) list.get(1));
                if (zzapVar instanceof zzag) {
                    throw new IllegalArgumentException("Failed to parse initial value");
                }
            } else if (zzaeVar.zzc() != 0) {
                zzapVar = null;
            } else {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            zzai zzaiVar = (zzai) zzb;
            int zzc = zzaeVar.zzc();
            if (z6) {
                i6 = 0;
            } else {
                i6 = zzc - 1;
            }
            int i8 = -1;
            if (z6) {
                i7 = zzc - 1;
            } else {
                i7 = 0;
            }
            if (true == z6) {
                i8 = 1;
            }
            if (zzapVar == null) {
                zzapVar = zzaeVar.zze(i6);
                i6 += i8;
            }
            while ((i7 - i6) * i8 >= 0) {
                if (zzaeVar.zzs(i6)) {
                    zzapVar = zzaiVar.zza(zzgVar, Arrays.asList(zzapVar, zzaeVar.zze(i6), new zzah(Double.valueOf(i6)), zzaeVar));
                    if (zzapVar instanceof zzag) {
                        throw new IllegalStateException("Reduce operation failed");
                    }
                    i6 += i8;
                } else {
                    i6 += i8;
                }
            }
            return zzapVar;
        }
        throw new IllegalArgumentException("Callback should be a method");
    }
}
