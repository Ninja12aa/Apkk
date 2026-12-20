package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.maps.android.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.apache.commons.io.IOUtils;

/* loaded from: classes2.dex */
public final class zzkk extends zzjz {
    zzkk(zzki zzkiVar) {
        super(zzkiVar);
    }

    static final Object zzA(com.google.android.gms.internal.measurement.zzdc zzdcVar, String str) {
        com.google.android.gms.internal.measurement.zzdg zzz = zzz(zzdcVar, str);
        if (zzz == null) {
            return null;
        }
        if (zzz.zzc()) {
            return zzz.zzd();
        }
        if (zzz.zze()) {
            return Long.valueOf(zzz.zzf());
        }
        if (zzz.zzi()) {
            return Double.valueOf(zzz.zzj());
        }
        if (zzz.zzm() <= 0) {
            return null;
        }
        List<com.google.android.gms.internal.measurement.zzdg> zzk = zzz.zzk();
        ArrayList arrayList = new ArrayList();
        for (com.google.android.gms.internal.measurement.zzdg zzdgVar : zzk) {
            if (zzdgVar != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.zzdg zzdgVar2 : zzdgVar.zzk()) {
                    if (zzdgVar2.zzc()) {
                        bundle.putString(zzdgVar2.zzb(), zzdgVar2.zzd());
                    } else if (zzdgVar2.zze()) {
                        bundle.putLong(zzdgVar2.zzb(), zzdgVar2.zzf());
                    } else if (zzdgVar2.zzi()) {
                        bundle.putDouble(zzdgVar2.zzb(), zzdgVar2.zzj());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final void zzB(StringBuilder sb2, int i10, List<com.google.android.gms.internal.measurement.zzdg> list) {
        if (list == null) {
            return;
        }
        int i11 = i10 + 1;
        for (com.google.android.gms.internal.measurement.zzdg zzdgVar : list) {
            if (zzdgVar != null) {
                zzD(sb2, i11);
                sb2.append("param {\n");
                zzG(sb2, i11, AppMeasurementSdk.ConditionalUserProperty.NAME, zzdgVar.zza() ? this.zzs.zzm().zzd(zzdgVar.zzb()) : null);
                zzG(sb2, i11, "string_value", zzdgVar.zzc() ? zzdgVar.zzd() : null);
                zzG(sb2, i11, "int_value", zzdgVar.zze() ? Long.valueOf(zzdgVar.zzf()) : null);
                zzG(sb2, i11, "double_value", zzdgVar.zzi() ? Double.valueOf(zzdgVar.zzj()) : null);
                if (zzdgVar.zzm() > 0) {
                    zzB(sb2, i11, zzdgVar.zzk());
                }
                zzD(sb2, i11);
                sb2.append("}\n");
            }
        }
    }

    private final void zzC(StringBuilder sb2, int i10, com.google.android.gms.internal.measurement.zzbz zzbzVar) {
        if (zzbzVar == null) {
            return;
        }
        zzD(sb2, i10);
        sb2.append("filter {\n");
        if (zzbzVar.zze()) {
            zzG(sb2, i10, "complement", Boolean.valueOf(zzbzVar.zzf()));
        }
        if (zzbzVar.zzg()) {
            zzG(sb2, i10, "param_name", this.zzs.zzm().zzd(zzbzVar.zzh()));
        }
        if (zzbzVar.zza()) {
            int i11 = i10 + 1;
            com.google.android.gms.internal.measurement.zzcl zzb = zzbzVar.zzb();
            if (zzb != null) {
                zzD(sb2, i11);
                sb2.append("string_filter {\n");
                if (zzb.zza()) {
                    zzG(sb2, i11, "match_type", zzb.zzb().name());
                }
                if (zzb.zzc()) {
                    zzG(sb2, i11, "expression", zzb.zzd());
                }
                if (zzb.zze()) {
                    zzG(sb2, i11, "case_sensitive", Boolean.valueOf(zzb.zzf()));
                }
                if (zzb.zzh() > 0) {
                    zzD(sb2, i10 + 2);
                    sb2.append("expression_list {\n");
                    for (String str : zzb.zzg()) {
                        zzD(sb2, i10 + 3);
                        sb2.append(str);
                        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
                    }
                    sb2.append("}\n");
                }
                zzD(sb2, i11);
                sb2.append("}\n");
            }
        }
        if (zzbzVar.zzc()) {
            zzH(sb2, i10 + 1, "number_filter", zzbzVar.zzd());
        }
        zzD(sb2, i10);
        sb2.append("}\n");
    }

    private static final void zzD(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    private static final String zzE(boolean z10, boolean z11, boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("Dynamic ");
        }
        if (z11) {
            sb2.append("Sequence ");
        }
        if (z12) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    private static final void zzF(StringBuilder sb2, int i10, String str, com.google.android.gms.internal.measurement.zzdr zzdrVar) {
        if (zzdrVar == null) {
            return;
        }
        zzD(sb2, 3);
        sb2.append(str);
        sb2.append(" {\n");
        if (zzdrVar.zzd() != 0) {
            zzD(sb2, 4);
            sb2.append("results: ");
            int i11 = 0;
            for (Long l10 : zzdrVar.zzc()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i11 = i12;
            }
            sb2.append('\n');
        }
        if (zzdrVar.zzb() != 0) {
            zzD(sb2, 4);
            sb2.append("status: ");
            int i13 = 0;
            for (Long l11 : zzdrVar.zza()) {
                int i14 = i13 + 1;
                if (i13 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l11);
                i13 = i14;
            }
            sb2.append('\n');
        }
        if (zzdrVar.zzf() != 0) {
            zzD(sb2, 4);
            sb2.append("dynamic_filter_timestamps: {");
            int i15 = 0;
            for (com.google.android.gms.internal.measurement.zzda zzdaVar : zzdrVar.zze()) {
                int i16 = i15 + 1;
                if (i15 != 0) {
                    sb2.append(", ");
                }
                sb2.append(zzdaVar.zza() ? Integer.valueOf(zzdaVar.zzb()) : null);
                sb2.append(":");
                sb2.append(zzdaVar.zzc() ? Long.valueOf(zzdaVar.zzd()) : null);
                i15 = i16;
            }
            sb2.append("}\n");
        }
        if (zzdrVar.zzi() != 0) {
            zzD(sb2, 4);
            sb2.append("sequence_filter_timestamps: {");
            int i17 = 0;
            for (com.google.android.gms.internal.measurement.zzdt zzdtVar : zzdrVar.zzh()) {
                int i18 = i17 + 1;
                if (i17 != 0) {
                    sb2.append(", ");
                }
                sb2.append(zzdtVar.zza() ? Integer.valueOf(zzdtVar.zzb()) : null);
                sb2.append(": [");
                Iterator<Long> it = zzdtVar.zzc().iterator();
                int i19 = 0;
                while (it.hasNext()) {
                    long longValue = it.next().longValue();
                    int i20 = i19 + 1;
                    if (i19 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(longValue);
                    i19 = i20;
                }
                sb2.append("]");
                i17 = i18;
            }
            sb2.append("}\n");
        }
        zzD(sb2, 3);
        sb2.append("}\n");
    }

    private static final void zzG(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj == null) {
            return;
        }
        zzD(sb2, i10 + 1);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    private static final void zzH(StringBuilder sb2, int i10, String str, com.google.android.gms.internal.measurement.zzce zzceVar) {
        if (zzceVar == null) {
            return;
        }
        zzD(sb2, i10);
        sb2.append(str);
        sb2.append(" {\n");
        if (zzceVar.zza()) {
            zzG(sb2, i10, "comparison_type", zzceVar.zzb().name());
        }
        if (zzceVar.zzc()) {
            zzG(sb2, i10, "match_as_float", Boolean.valueOf(zzceVar.zzd()));
        }
        if (zzceVar.zze()) {
            zzG(sb2, i10, "comparison_value", zzceVar.zzf());
        }
        if (zzceVar.zzg()) {
            zzG(sb2, i10, "min_comparison_value", zzceVar.zzh());
        }
        if (zzceVar.zzi()) {
            zzG(sb2, i10, "max_comparison_value", zzceVar.zzj());
        }
        zzD(sb2, i10);
        sb2.append("}\n");
    }

    static boolean zzl(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static boolean zzm(List<Long> list, int i10) {
        if (i10 < list.size() * 64) {
            return ((1 << (i10 % 64)) & list.get(i10 / 64).longValue()) != 0;
        }
        return false;
    }

    static List<Long> zzn(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = 0;
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = (i10 * 64) + i11;
                if (i12 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i12)) {
                    j10 |= 1 << i11;
                }
            }
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    static <Builder extends com.google.android.gms.internal.measurement.zziv> Builder zzt(Builder builder, byte[] bArr) {
        com.google.android.gms.internal.measurement.zzhd zzb = com.google.android.gms.internal.measurement.zzhd.zzb();
        return zzb != null ? (Builder) builder.zzav(bArr, zzb) : (Builder) builder.zzaw(bArr);
    }

    static int zzu(com.google.android.gms.internal.measurement.zzdj zzdjVar, String str) {
        for (int i10 = 0; i10 < zzdjVar.zzk(); i10++) {
            if (str.equals(zzdjVar.zzl(i10).zzc())) {
                return i10;
            }
        }
        return -1;
    }

    static List<com.google.android.gms.internal.measurement.zzdg> zzv(Bundle[] bundleArr) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : bundleArr) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.zzdf zzn = com.google.android.gms.internal.measurement.zzdg.zzn();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.zzdf zzn2 = com.google.android.gms.internal.measurement.zzdg.zzn();
                    zzn2.zza(str);
                    Object obj = bundle.get(str);
                    if (obj instanceof Long) {
                        zzn2.zzd(((Long) obj).longValue());
                    } else if (obj instanceof String) {
                        zzn2.zzb((String) obj);
                    } else if (obj instanceof Double) {
                        zzn2.zzf(((Double) obj).doubleValue());
                    }
                    zzn.zzi(zzn2);
                }
                if (zzn.zzh() > 0) {
                    arrayList.add(zzn.zzaA());
                }
            }
        }
        return arrayList;
    }

    static final void zzx(com.google.android.gms.internal.measurement.zzdb zzdbVar, String str, Object obj) {
        List<com.google.android.gms.internal.measurement.zzdg> zza = zzdbVar.zza();
        int i10 = 0;
        while (true) {
            if (i10 >= zza.size()) {
                i10 = -1;
                break;
            } else if (str.equals(zza.get(i10).zzb())) {
                break;
            } else {
                i10++;
            }
        }
        com.google.android.gms.internal.measurement.zzdf zzn = com.google.android.gms.internal.measurement.zzdg.zzn();
        zzn.zza(str);
        if (obj instanceof Long) {
            zzn.zzd(((Long) obj).longValue());
        } else if (obj instanceof String) {
            zzn.zzb((String) obj);
        } else if (obj instanceof Double) {
            zzn.zzf(((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            zzn.zzj(zzv((Bundle[]) obj));
        }
        if (i10 >= 0) {
            zzdbVar.zze(i10, zzn);
        } else {
            zzdbVar.zzg(zzn);
        }
    }

    static final boolean zzy(zzas zzasVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzasVar);
        Preconditions.checkNotNull(zzpVar);
        return (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzq)) ? false : true;
    }

    static final com.google.android.gms.internal.measurement.zzdg zzz(com.google.android.gms.internal.measurement.zzdc zzdcVar, String str) {
        for (com.google.android.gms.internal.measurement.zzdg zzdgVar : zzdcVar.zza()) {
            if (zzdgVar.zzb().equals(str)) {
                return zzdgVar;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.zzjz
    protected final boolean zzaA() {
        return false;
    }

    final void zzc(com.google.android.gms.internal.measurement.zzdu zzduVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzduVar.zzd();
        zzduVar.zzf();
        zzduVar.zzh();
        if (obj instanceof String) {
            zzduVar.zzc((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzduVar.zze(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzduVar.zzg(((Double) obj).doubleValue());
        } else {
            this.zzs.zzau().zzb().zzb("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final void zzd(com.google.android.gms.internal.measurement.zzdf zzdfVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzdfVar.zzc();
        zzdfVar.zze();
        zzdfVar.zzg();
        zzdfVar.zzk();
        if (obj instanceof String) {
            zzdfVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzdfVar.zzd(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzdfVar.zzf(((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            zzdfVar.zzj(zzv((Bundle[]) obj));
        } else {
            this.zzs.zzau().zzb().zzb("Ignoring invalid (type) event param value", obj);
        }
    }

    final com.google.android.gms.internal.measurement.zzdc zzf(zzan zzanVar) {
        com.google.android.gms.internal.measurement.zzdb zzk = com.google.android.gms.internal.measurement.zzdc.zzk();
        zzk.zzq(zzanVar.zze);
        zzap zzapVar = new zzap(zzanVar.zzf);
        while (zzapVar.hasNext()) {
            String next = zzapVar.next();
            com.google.android.gms.internal.measurement.zzdf zzn = com.google.android.gms.internal.measurement.zzdg.zzn();
            zzn.zza(next);
            Object zza = zzanVar.zzf.zza(next);
            Preconditions.checkNotNull(zza);
            zzd(zzn, zza);
            zzk.zzg(zzn);
        }
        return zzk.zzaA();
    }

    final String zzh(com.google.android.gms.internal.measurement.zzdi zzdiVar) {
        if (zzdiVar == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nbatch {\n");
        for (com.google.android.gms.internal.measurement.zzdk zzdkVar : zzdiVar.zza()) {
            if (zzdkVar != null) {
                zzD(sb2, 1);
                sb2.append("bundle {\n");
                if (zzdkVar.zza()) {
                    zzG(sb2, 1, "protocol_version", Integer.valueOf(zzdkVar.zzb()));
                }
                zzG(sb2, 1, "platform", zzdkVar.zzt());
                if (zzdkVar.zzC()) {
                    zzG(sb2, 1, "gmp_version", Long.valueOf(zzdkVar.zzD()));
                }
                if (zzdkVar.zzE()) {
                    zzG(sb2, 1, "uploading_gmp_version", Long.valueOf(zzdkVar.zzF()));
                }
                if (zzdkVar.zzae()) {
                    zzG(sb2, 1, "dynamite_version", Long.valueOf(zzdkVar.zzaf()));
                }
                if (zzdkVar.zzW()) {
                    zzG(sb2, 1, "config_version", Long.valueOf(zzdkVar.zzX()));
                }
                zzG(sb2, 1, "gmp_app_id", zzdkVar.zzP());
                zzG(sb2, 1, "admob_app_id", zzdkVar.zzad());
                zzG(sb2, 1, "app_id", zzdkVar.zzA());
                zzG(sb2, 1, "app_version", zzdkVar.zzB());
                if (zzdkVar.zzU()) {
                    zzG(sb2, 1, "app_version_major", Integer.valueOf(zzdkVar.zzV()));
                }
                zzG(sb2, 1, "firebase_instance_id", zzdkVar.zzT());
                if (zzdkVar.zzK()) {
                    zzG(sb2, 1, "dev_cert_hash", Long.valueOf(zzdkVar.zzL()));
                }
                zzG(sb2, 1, "app_store", zzdkVar.zzz());
                if (zzdkVar.zzi()) {
                    zzG(sb2, 1, "upload_timestamp_millis", Long.valueOf(zzdkVar.zzj()));
                }
                if (zzdkVar.zzk()) {
                    zzG(sb2, 1, "start_timestamp_millis", Long.valueOf(zzdkVar.zzm()));
                }
                if (zzdkVar.zzn()) {
                    zzG(sb2, 1, "end_timestamp_millis", Long.valueOf(zzdkVar.zzo()));
                }
                if (zzdkVar.zzp()) {
                    zzG(sb2, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzdkVar.zzq()));
                }
                if (zzdkVar.zzr()) {
                    zzG(sb2, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzdkVar.zzs()));
                }
                zzG(sb2, 1, "app_instance_id", zzdkVar.zzJ());
                zzG(sb2, 1, "resettable_device_id", zzdkVar.zzG());
                zzG(sb2, 1, "ds_id", zzdkVar.zzaa());
                if (zzdkVar.zzH()) {
                    zzG(sb2, 1, "limited_ad_tracking", Boolean.valueOf(zzdkVar.zzI()));
                }
                zzG(sb2, 1, "os_version", zzdkVar.zzu());
                zzG(sb2, 1, "device_model", zzdkVar.zzv());
                zzG(sb2, 1, "user_default_language", zzdkVar.zzw());
                if (zzdkVar.zzx()) {
                    zzG(sb2, 1, "time_zone_offset_minutes", Integer.valueOf(zzdkVar.zzy()));
                }
                if (zzdkVar.zzM()) {
                    zzG(sb2, 1, "bundle_sequential_index", Integer.valueOf(zzdkVar.zzN()));
                }
                if (zzdkVar.zzQ()) {
                    zzG(sb2, 1, "service_upload", Boolean.valueOf(zzdkVar.zzR()));
                }
                zzG(sb2, 1, "health_monitor", zzdkVar.zzO());
                if (!this.zzs.zzc().zzn(null, zzea.zzat) && zzdkVar.zzY() && zzdkVar.zzZ() != 0) {
                    zzG(sb2, 1, "android_id", Long.valueOf(zzdkVar.zzZ()));
                }
                if (zzdkVar.zzab()) {
                    zzG(sb2, 1, "retry_counter", Integer.valueOf(zzdkVar.zzac()));
                }
                if (zzdkVar.zzah()) {
                    zzG(sb2, 1, "consent_signals", zzdkVar.zzai());
                }
                List<com.google.android.gms.internal.measurement.zzdv> zzf = zzdkVar.zzf();
                if (zzf != null) {
                    for (com.google.android.gms.internal.measurement.zzdv zzdvVar : zzf) {
                        if (zzdvVar != null) {
                            zzD(sb2, 2);
                            sb2.append("user_property {\n");
                            zzG(sb2, 2, "set_timestamp_millis", zzdvVar.zza() ? Long.valueOf(zzdvVar.zzb()) : null);
                            zzG(sb2, 2, AppMeasurementSdk.ConditionalUserProperty.NAME, this.zzs.zzm().zze(zzdvVar.zzc()));
                            zzG(sb2, 2, "string_value", zzdvVar.zze());
                            zzG(sb2, 2, "int_value", zzdvVar.zzf() ? Long.valueOf(zzdvVar.zzg()) : null);
                            zzG(sb2, 2, "double_value", zzdvVar.zzh() ? Double.valueOf(zzdvVar.zzi()) : null);
                            zzD(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.zzcy> zzS = zzdkVar.zzS();
                if (zzS != null) {
                    for (com.google.android.gms.internal.measurement.zzcy zzcyVar : zzS) {
                        if (zzcyVar != null) {
                            zzD(sb2, 2);
                            sb2.append("audience_membership {\n");
                            if (zzcyVar.zza()) {
                                zzG(sb2, 2, "audience_id", Integer.valueOf(zzcyVar.zzb()));
                            }
                            if (zzcyVar.zzf()) {
                                zzG(sb2, 2, "new_audience", Boolean.valueOf(zzcyVar.zzg()));
                            }
                            zzF(sb2, 2, "current_data", zzcyVar.zzc());
                            if (zzcyVar.zzd()) {
                                zzF(sb2, 2, "previous_data", zzcyVar.zze());
                            }
                            zzD(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.zzdc> zzc = zzdkVar.zzc();
                if (zzc != null) {
                    for (com.google.android.gms.internal.measurement.zzdc zzdcVar : zzc) {
                        if (zzdcVar != null) {
                            zzD(sb2, 2);
                            sb2.append("event {\n");
                            zzG(sb2, 2, AppMeasurementSdk.ConditionalUserProperty.NAME, this.zzs.zzm().zzc(zzdcVar.zzd()));
                            if (zzdcVar.zze()) {
                                zzG(sb2, 2, "timestamp_millis", Long.valueOf(zzdcVar.zzf()));
                            }
                            if (zzdcVar.zzg()) {
                                zzG(sb2, 2, "previous_timestamp_millis", Long.valueOf(zzdcVar.zzh()));
                            }
                            if (zzdcVar.zzi()) {
                                zzG(sb2, 2, "count", Integer.valueOf(zzdcVar.zzj()));
                            }
                            if (zzdcVar.zzb() != 0) {
                                zzB(sb2, 2, zzdcVar.zza());
                            }
                            zzD(sb2, 2);
                            sb2.append("}\n");
                        }
                    }
                }
                zzD(sb2, 1);
                sb2.append("}\n");
            }
        }
        sb2.append("}\n");
        return sb2.toString();
    }

    final String zzi(com.google.android.gms.internal.measurement.zzbx zzbxVar) {
        if (zzbxVar == null) {
            return BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nevent_filter {\n");
        if (zzbxVar.zza()) {
            zzG(sb2, 0, "filter_id", Integer.valueOf(zzbxVar.zzb()));
        }
        zzG(sb2, 0, "event_name", this.zzs.zzm().zzc(zzbxVar.zzc()));
        String zzE = zzE(zzbxVar.zzi(), zzbxVar.zzj(), zzbxVar.zzm());
        if (!zzE.isEmpty()) {
            zzG(sb2, 0, "filter_type", zzE);
        }
        if (zzbxVar.zzg()) {
            zzH(sb2, 1, "event_count_filter", zzbxVar.zzh());
        }
        if (zzbxVar.zze() > 0) {
            sb2.append("  filters {\n");
            Iterator<com.google.android.gms.internal.measurement.zzbz> it = zzbxVar.zzd().iterator();
            while (it.hasNext()) {
                zzC(sb2, 2, it.next());
            }
        }
        zzD(sb2, 1);
        sb2.append("}\n}\n");
        return sb2.toString();
    }

    final String zzj(com.google.android.gms.internal.measurement.zzcg zzcgVar) {
        if (zzcgVar == null) {
            return BuildConfig.TRAVIS;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nproperty_filter {\n");
        if (zzcgVar.zza()) {
            zzG(sb2, 0, "filter_id", Integer.valueOf(zzcgVar.zzb()));
        }
        zzG(sb2, 0, "property_name", this.zzs.zzm().zze(zzcgVar.zzc()));
        String zzE = zzE(zzcgVar.zze(), zzcgVar.zzf(), zzcgVar.zzh());
        if (!zzE.isEmpty()) {
            zzG(sb2, 0, "filter_type", zzE);
        }
        zzC(sb2, 1, zzcgVar.zzd());
        sb2.append("}\n");
        return sb2.toString();
    }

    final <T extends Parcelable> T zzk(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return creator.createFromParcel(obtain);
        } catch (SafeParcelReader.ParseException unused) {
            this.zzs.zzau().zzb().zza("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }

    final List<Long> zzo(List<Long> list, List<Integer> list2) {
        int i10;
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                this.zzs.zzau().zze().zzb("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    this.zzs.zzau().zze().zzc("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i11 = size2;
            i10 = size;
            size = i11;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i10);
    }

    final boolean zzq(long j10, long j11) {
        return j10 == 0 || j11 <= 0 || Math.abs(this.zzs.zzay().currentTimeMillis() - j10) > j11;
    }

    final long zzr(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        this.zzs.zzl().zzg();
        MessageDigest zzN = zzkp.zzN();
        if (zzN != null) {
            return zzkp.zzO(zzN.digest(bArr));
        }
        this.zzs.zzau().zzb().zza("Failed to get MD5");
        return 0L;
    }

    final byte[] zzs(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            this.zzs.zzau().zzb().zzb("Failed to gzip content", e10);
            throw e10;
        }
    }
}
