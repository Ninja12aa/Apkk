package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzaz extends zzaw {
    /* JADX INFO: Access modifiers changed from: protected */
    public zzaz() {
        this.zza.add(zzbl.APPLY);
        this.zza.add(zzbl.BLOCK);
        this.zza.add(zzbl.BREAK);
        this.zza.add(zzbl.CASE);
        this.zza.add(zzbl.DEFAULT);
        this.zza.add(zzbl.CONTINUE);
        this.zza.add(zzbl.DEFINE_FUNCTION);
        this.zza.add(zzbl.FN);
        this.zza.add(zzbl.IF);
        this.zza.add(zzbl.QUOTE);
        this.zza.add(zzbl.RETURN);
        this.zza.add(zzbl.SWITCH);
        this.zza.add(zzbl.TERNARY);
    }

    private static zzap zzc(zzg zzgVar, List list) {
        zzh.zzi(zzbl.FN.name(), 2, list);
        zzap zzb = zzgVar.zzb((zzap) list.get(0));
        zzap zzb2 = zzgVar.zzb((zzap) list.get(1));
        if (zzb2 instanceof zzae) {
            List zzm = ((zzae) zzb2).zzm();
            List arrayList = new ArrayList();
            if (list.size() > 2) {
                arrayList = list.subList(2, list.size());
            }
            return new zzao(zzb.zzi(), zzm, arrayList, zzgVar);
        }
        throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", zzb2.getClass().getCanonicalName()));
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String str, zzg zzgVar, List list) {
        zzap zzapVar;
        zzap zzapVar2;
        zzbl zzblVar = zzbl.ADD;
        int ordinal = zzh.zze(str).ordinal();
        if (ordinal != 2) {
            if (ordinal != 15) {
                if (ordinal != 25) {
                    if (ordinal != 41) {
                        if (ordinal != 54) {
                            if (ordinal != 57) {
                                if (ordinal != 19) {
                                    if (ordinal != 20) {
                                        if (ordinal != 60) {
                                            if (ordinal != 61) {
                                                switch (ordinal) {
                                                    case 11:
                                                        return zzgVar.zza().zzc(new zzae(list));
                                                    case 12:
                                                        zzh.zzh(zzbl.BREAK.name(), 0, list);
                                                        return zzap.zzi;
                                                    case 13:
                                                        break;
                                                    default:
                                                        return super.zzb(str);
                                                }
                                            } else {
                                                zzh.zzh(zzbl.TERNARY.name(), 3, list);
                                                if (zzgVar.zzb((zzap) list.get(0)).zzg().booleanValue()) {
                                                    return zzgVar.zzb((zzap) list.get(1));
                                                }
                                                return zzgVar.zzb((zzap) list.get(2));
                                            }
                                        } else {
                                            zzh.zzh(zzbl.SWITCH.name(), 3, list);
                                            zzap zzb = zzgVar.zzb((zzap) list.get(0));
                                            zzap zzb2 = zzgVar.zzb((zzap) list.get(1));
                                            zzap zzb3 = zzgVar.zzb((zzap) list.get(2));
                                            if (zzb2 instanceof zzae) {
                                                if (zzb3 instanceof zzae) {
                                                    zzae zzaeVar = (zzae) zzb2;
                                                    zzae zzaeVar2 = (zzae) zzb3;
                                                    boolean z6 = false;
                                                    for (int i6 = 0; i6 < zzaeVar.zzc(); i6++) {
                                                        if (!z6 && !zzb.equals(zzgVar.zzb(zzaeVar.zze(i6)))) {
                                                            z6 = false;
                                                        } else {
                                                            zzap zzb4 = zzgVar.zzb(zzaeVar2.zze(i6));
                                                            if (zzb4 instanceof zzag) {
                                                                if (((zzag) zzb4).zzc().equals("break")) {
                                                                    return zzap.zzf;
                                                                }
                                                                return zzb4;
                                                            }
                                                            z6 = true;
                                                        }
                                                    }
                                                    if (zzaeVar.zzc() + 1 == zzaeVar2.zzc()) {
                                                        zzap zzb5 = zzgVar.zzb(zzaeVar2.zze(zzaeVar.zzc()));
                                                        if (zzb5 instanceof zzag) {
                                                            String zzc = ((zzag) zzb5).zzc();
                                                            if (zzc.equals("return") || zzc.equals("continue")) {
                                                                return zzb5;
                                                            }
                                                        }
                                                    }
                                                    return zzap.zzf;
                                                }
                                                throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                                            }
                                            throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                                        }
                                    } else {
                                        zzh.zzi(zzbl.DEFINE_FUNCTION.name(), 2, list);
                                        zzap zzc2 = zzc(zzgVar, list);
                                        zzai zzaiVar = (zzai) zzc2;
                                        if (zzaiVar.zzc() == null) {
                                            zzgVar.zzg("", zzc2);
                                            return zzc2;
                                        }
                                        zzgVar.zzg(zzaiVar.zzc(), zzc2);
                                        return zzc2;
                                    }
                                }
                                if (list.isEmpty()) {
                                    return zzap.zzf;
                                }
                                zzap zzb6 = zzgVar.zzb((zzap) list.get(0));
                                if (zzb6 instanceof zzae) {
                                    return zzgVar.zzc((zzae) zzb6);
                                }
                                return zzap.zzf;
                            }
                            if (list.isEmpty()) {
                                return zzap.zzj;
                            }
                            zzh.zzh(zzbl.RETURN.name(), 1, list);
                            return new zzag("return", zzgVar.zzb((zzap) list.get(0)));
                        }
                        return new zzae(list);
                    }
                    zzh.zzi(zzbl.IF.name(), 2, list);
                    zzap zzb7 = zzgVar.zzb((zzap) list.get(0));
                    zzap zzb8 = zzgVar.zzb((zzap) list.get(1));
                    if (list.size() > 2) {
                        zzapVar = zzgVar.zzb((zzap) list.get(2));
                    } else {
                        zzapVar = null;
                    }
                    zzap zzapVar3 = zzap.zzf;
                    if (zzb7.zzg().booleanValue()) {
                        zzapVar2 = zzgVar.zzc((zzae) zzb8);
                    } else if (zzapVar != null) {
                        zzapVar2 = zzgVar.zzc((zzae) zzapVar);
                    } else {
                        zzapVar2 = zzapVar3;
                    }
                    if (zzapVar2 instanceof zzag) {
                        return zzapVar2;
                    }
                    return zzapVar3;
                }
                return zzc(zzgVar, list);
            }
            zzh.zzh(zzbl.BREAK.name(), 0, list);
            return zzap.zzh;
        }
        zzh.zzh(zzbl.APPLY.name(), 3, list);
        zzap zzb9 = zzgVar.zzb((zzap) list.get(0));
        String zzi = zzgVar.zzb((zzap) list.get(1)).zzi();
        zzap zzb10 = zzgVar.zzb((zzap) list.get(2));
        if (zzb10 instanceof zzae) {
            if (!zzi.isEmpty()) {
                return zzb9.zzbN(zzi, zzgVar, ((zzae) zzb10).zzm());
            }
            throw new IllegalArgumentException("Function name for apply is undefined");
        }
        throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", zzb10.getClass().getCanonicalName()));
    }
}
