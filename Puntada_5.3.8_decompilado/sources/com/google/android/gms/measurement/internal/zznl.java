package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzff$zzb;
import com.google.android.gms.internal.measurement.zzff$zzc;
import com.google.android.gms.internal.measurement.zzff$zzd;
import com.google.android.gms.internal.measurement.zzff$zze;
import com.google.android.gms.internal.measurement.zzff$zzf;
import com.google.android.gms.internal.measurement.zzfn$zza;
import com.google.android.gms.internal.measurement.zzfn$zzc;
import com.google.android.gms.internal.measurement.zzfn$zzd;
import com.google.android.gms.internal.measurement.zzfn$zze;
import com.google.android.gms.internal.measurement.zzfn$zzf;
import com.google.android.gms.internal.measurement.zzfn$zzh;
import com.google.android.gms.internal.measurement.zzfn$zzj;
import com.google.android.gms.internal.measurement.zzfn$zzk;
import com.google.android.gms.internal.measurement.zzfn$zzm;
import com.google.android.gms.internal.measurement.zzfn$zzn;
import com.google.android.gms.internal.measurement.zzfn$zzo;
import com.google.android.gms.internal.measurement.zzoj;
import com.google.android.gms.internal.measurement.zzpg;
import com.google.android.gms.internal.measurement.zzph;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.measurement.internal.zzin;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
public final class zznl extends zzmx {
    @Override // com.google.android.gms.measurement.internal.zzmx
    protected final boolean zzc() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(zzfn$zzk.zza zzaVar, String str) {
        if (zzaVar == null) {
            return -1;
        }
        for (int i = 0; i < zzaVar.zzd(); i++) {
            if (str.equals(zzaVar.zzk(i).zzg())) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long zza(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return zza(str.getBytes(Charset.forName("UTF-8")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long zza(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        zzq().zzt();
        MessageDigest zzu = zznp.zzu();
        if (zzu == null) {
            zzj().zzg().zza("Failed to get MD5");
            return 0L;
        }
        return zznp.zza(zzu.digest(bArr));
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle zza(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfn$zzh zzfn_zzh = (zzfn$zzh) it.next();
            String zzg = zzfn_zzh.zzg();
            if (zzfn_zzh.zzj()) {
                bundle.putDouble(zzg, zzfn_zzh.zza());
            } else if (zzfn_zzh.zzk()) {
                bundle.putFloat(zzg, zzfn_zzh.zzb());
            } else if (zzfn_zzh.zzn()) {
                bundle.putString(zzg, zzfn_zzh.zzh());
            } else if (zzfn_zzh.zzl()) {
                bundle.putLong(zzg, zzfn_zzh.zzd());
            }
        }
        return bundle;
    }

    private final Bundle zza(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(zza((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Parcelable zza(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(obtain);
        } catch (SafeParcelReader.ParseException unused) {
            zzj().zzg().zza("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzmy
    public final /* bridge */ /* synthetic */ zzu zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    public final /* bridge */ /* synthetic */ zzab zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ zzag zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzmy
    public final /* bridge */ /* synthetic */ zzal zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ zzax zzf() {
        return super.zzf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzbd zza(com.google.android.gms.internal.measurement.zzad zzadVar) {
        String str;
        Object obj;
        Bundle zza = zza(zzadVar.zzc(), true);
        if (zza.containsKey("_o") && (obj = zza.get("_o")) != null) {
            str = obj.toString();
        } else {
            str = "app";
        }
        String str2 = str;
        String zzb = zziq.zzb(zzadVar.zzb());
        if (zzb == null) {
            zzb = zzadVar.zzb();
        }
        return new zzbd(zzb, new zzbc(zza), str2, zzadVar.zza());
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ zzfr zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    public final /* bridge */ /* synthetic */ zzfw zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ zzgh zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzmy
    public final /* bridge */ /* synthetic */ zzgt zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzij, com.google.android.gms.measurement.internal.zzil
    public final /* bridge */ /* synthetic */ zzhc zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzmy
    public final /* bridge */ /* synthetic */ zzmc zzn() {
        return super.zzn();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzmu zza(String str, zzfn$zzk.zza zzaVar, zzfn$zzf.zza zzaVar2, String str2) {
        int indexOf;
        if (!zzpg.zza() || !zze().zze(str, zzbf.zzbz)) {
            return null;
        }
        long currentTimeMillis = zzb().currentTimeMillis();
        String[] split = zze().zzd(str, zzbf.zzbe).split(",");
        HashSet hashSet = new HashSet(split.length);
        for (String str3 : split) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                throw new IllegalArgumentException("duplicate element: " + ((Object) str3));
            }
        }
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        zzna zzo = zzo();
        String zzf = zzo.zzm().zzf(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(zzo.zze().zzd(str, zzbf.zzax));
        if (!TextUtils.isEmpty(zzf)) {
            builder.authority(zzf + "." + zzo.zze().zzd(str, zzbf.zzay));
        } else {
            builder.authority(zzo.zze().zzd(str, zzbf.zzay));
        }
        builder.path(zzo.zze().zzd(str, zzbf.zzaz));
        zza(builder, "gmp_app_id", zzaVar.zzx(), unmodifiableSet);
        zza(builder, "gmp_version", "97001", unmodifiableSet);
        String zzu = zzaVar.zzu();
        zzag zze = zze();
        zzfj zzfjVar = zzbf.zzcc;
        if (zze.zze(str, zzfjVar) && zzm().zzp(str)) {
            zzu = "";
        }
        zza(builder, "app_instance_id", zzu, unmodifiableSet);
        zza(builder, "rdid", zzaVar.zzz(), unmodifiableSet);
        zza(builder, "bundle_id", zzaVar.zzt(), unmodifiableSet);
        String zze2 = zzaVar2.zze();
        String zza = zziq.zza(zze2);
        if (!TextUtils.isEmpty(zza)) {
            zze2 = zza;
        }
        zza(builder, "app_event_name", zze2, unmodifiableSet);
        zza(builder, "app_version", String.valueOf(zzaVar.zzb()), unmodifiableSet);
        String zzy = zzaVar.zzy();
        if (zze().zze(str, zzfjVar) && zzm().zzt(str) && !TextUtils.isEmpty(zzy) && (indexOf = zzy.indexOf(".")) != -1) {
            zzy = zzy.substring(0, indexOf);
        }
        zza(builder, "os_version", zzy, unmodifiableSet);
        zza(builder, "timestamp", String.valueOf(zzaVar2.zzc()), unmodifiableSet);
        if (zzaVar.zzad()) {
            zza(builder, "lat", "1", unmodifiableSet);
        }
        zza(builder, "privacy_sandbox_version", String.valueOf(zzaVar.zza()), unmodifiableSet);
        zza(builder, "trigger_uri_source", "1", unmodifiableSet);
        zza(builder, "trigger_uri_timestamp", String.valueOf(currentTimeMillis), unmodifiableSet);
        zza(builder, "request_uuid", str2, unmodifiableSet);
        List<zzfn$zzh> zzf2 = zzaVar2.zzf();
        Bundle bundle = new Bundle();
        for (zzfn$zzh zzfn_zzh : zzf2) {
            String zzg = zzfn_zzh.zzg();
            if (zzfn_zzh.zzj()) {
                bundle.putString(zzg, String.valueOf(zzfn_zzh.zza()));
            } else if (zzfn_zzh.zzk()) {
                bundle.putString(zzg, String.valueOf(zzfn_zzh.zzb()));
            } else if (zzfn_zzh.zzn()) {
                bundle.putString(zzg, zzfn_zzh.zzh());
            } else if (zzfn_zzh.zzl()) {
                bundle.putString(zzg, String.valueOf(zzfn_zzh.zzd()));
            }
        }
        zza(builder, zze().zzd(str, zzbf.zzbd).split("\\|"), bundle, unmodifiableSet);
        List<zzfn$zzo> zzab = zzaVar.zzab();
        Bundle bundle2 = new Bundle();
        for (zzfn$zzo zzfn_zzo : zzab) {
            String zzg2 = zzfn_zzo.zzg();
            if (zzfn_zzo.zzi()) {
                bundle2.putString(zzg2, String.valueOf(zzfn_zzo.zza()));
            } else if (zzfn_zzo.zzj()) {
                bundle2.putString(zzg2, String.valueOf(zzfn_zzo.zzb()));
            } else if (zzfn_zzo.zzm()) {
                bundle2.putString(zzg2, zzfn_zzo.zzh());
            } else if (zzfn_zzo.zzk()) {
                bundle2.putString(zzg2, String.valueOf(zzfn_zzo.zzc()));
            }
        }
        zza(builder, zze().zzd(str, zzbf.zzbc).split("\\|"), bundle2, unmodifiableSet);
        zza(builder, "dma", zzaVar.zzac() ? "1" : "0", unmodifiableSet);
        if (!zzaVar.zzw().isEmpty()) {
            zza(builder, "dma_cps", zzaVar.zzw(), unmodifiableSet);
        }
        if (zze().zza(zzbf.zzce) && zzaVar.zzae()) {
            zzfn$zza zzg3 = zzaVar.zzg();
            if (!zzg3.zzh().isEmpty()) {
                zza(builder, "dl_gclid", zzg3.zzh(), unmodifiableSet);
            }
            if (!zzg3.zzg().isEmpty()) {
                zza(builder, "dl_gbraid", zzg3.zzg(), unmodifiableSet);
            }
            if (!zzg3.zzf().isEmpty()) {
                zza(builder, "dl_gs", zzg3.zzf(), unmodifiableSet);
            }
            if (zzg3.zza() > 0) {
                zza(builder, "dl_ss_ts", String.valueOf(zzg3.zza()), unmodifiableSet);
            }
            if (!zzg3.zzk().isEmpty()) {
                zza(builder, "mr_gclid", zzg3.zzk(), unmodifiableSet);
            }
            if (!zzg3.zzj().isEmpty()) {
                zza(builder, "mr_gbraid", zzg3.zzj(), unmodifiableSet);
            }
            if (!zzg3.zzi().isEmpty()) {
                zza(builder, "mr_gs", zzg3.zzi(), unmodifiableSet);
            }
            if (zzg3.zzb() > 0) {
                zza(builder, "mr_click_ts", String.valueOf(zzg3.zzb()), unmodifiableSet);
            }
        }
        return new zzmu(builder.build().toString(), currentTimeMillis, 1);
    }

    @Override // com.google.android.gms.measurement.internal.zzmy
    public final /* bridge */ /* synthetic */ zzna zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzmy
    public final /* bridge */ /* synthetic */ zznl g_() {
        return super.g_();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ zznp zzq() {
        return super.zzq();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzfn$zzf zza(zzba zzbaVar) {
        zzfn$zzf.zza zza = zzfn$zzf.zze().zza(zzbaVar.zzd);
        Iterator it = zzbaVar.zze.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            zzfn$zzh.zza zza2 = zzfn$zzh.zze().zza(str);
            Object zzc = zzbaVar.zze.zzc(str);
            Preconditions.checkNotNull(zzc);
            zza(zza2, zzc);
            zza.zza(zza2);
        }
        return (zzfn$zzf) ((com.google.android.gms.internal.measurement.zzjk) zza.zzai());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzfn$zzh zza(zzfn$zzf zzfn_zzf, String str) {
        for (zzfn$zzh zzfn_zzh : zzfn_zzf.zzh()) {
            if (zzfn_zzh.zzg().equals(str)) {
                return zzfn_zzh;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.google.android.gms.internal.measurement.zzks zza(com.google.android.gms.internal.measurement.zzks zzksVar, byte[] bArr) {
        com.google.android.gms.internal.measurement.zzix zza = com.google.android.gms.internal.measurement.zzix.zza();
        if (zza != null) {
            return zzksVar.zza(bArr, zza);
        }
        return zzksVar.zza(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzb(zzfn$zzf zzfn_zzf, String str) {
        zzfn$zzh zza = zza(zzfn_zzf, str);
        if (zza == null) {
            return null;
        }
        if (zza.zzn()) {
            return zza.zzh();
        }
        if (zza.zzl()) {
            return Long.valueOf(zza.zzd());
        }
        if (zza.zzj()) {
            return Double.valueOf(zza.zza());
        }
        if (zza.zzc() <= 0) {
            return null;
        }
        List<zzfn$zzh> zzi = zza.zzi();
        ArrayList arrayList = new ArrayList();
        for (zzfn$zzh zzfn_zzh : zzi) {
            if (zzfn_zzh != null) {
                Bundle bundle = new Bundle();
                for (zzfn$zzh zzfn_zzh2 : zzfn_zzh.zzi()) {
                    if (zzfn_zzh2.zzn()) {
                        bundle.putString(zzfn_zzh2.zzg(), zzfn_zzh2.zzh());
                    } else if (zzfn_zzh2.zzl()) {
                        bundle.putLong(zzfn_zzh2.zzg(), zzfn_zzh2.zzd());
                    } else if (zzfn_zzh2.zzj()) {
                        bundle.putDouble(zzfn_zzh2.zzg(), zzfn_zzh2.zza());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zza(zzfn$zzf zzfn_zzf, String str, Object obj) {
        Object zzb = zzb(zzfn_zzf, str);
        return zzb == null ? obj : zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zza(zzfn$zzj zzfn_zzj) {
        zzfn$zzc zzv;
        if (zzfn_zzj == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (zzpn.zza() && zze().zza(zzbf.zzbs) && zzfn_zzj.zza() > 0) {
            zzq();
            if (zznp.zzf(zzfn_zzj.zza(0).zzz()) && zzfn_zzj.zzf()) {
                zza(sb, 0, "UploadSubdomain", zzfn_zzj.zzd());
            }
        }
        for (zzfn$zzk zzfn_zzk : zzfn_zzj.zze()) {
            if (zzfn_zzk != null) {
                zza(sb, 1);
                sb.append("bundle {\n");
                if (zzfn_zzk.zzbo()) {
                    zza(sb, 1, "protocol_version", Integer.valueOf(zzfn_zzk.zzf()));
                }
                if (zzph.zza() && zze().zze(zzfn_zzk.zzz(), zzbf.zzbr) && zzfn_zzk.zzbr()) {
                    zza(sb, 1, "session_stitching_token", zzfn_zzk.zzao());
                }
                zza(sb, 1, "platform", zzfn_zzk.zzam());
                if (zzfn_zzk.zzbj()) {
                    zza(sb, 1, "gmp_version", Long.valueOf(zzfn_zzk.zzn()));
                }
                if (zzfn_zzk.zzbw()) {
                    zza(sb, 1, "uploading_gmp_version", Long.valueOf(zzfn_zzk.zzt()));
                }
                if (zzfn_zzk.zzbh()) {
                    zza(sb, 1, "dynamite_version", Long.valueOf(zzfn_zzk.zzl()));
                }
                if (zzfn_zzk.zzbb()) {
                    zza(sb, 1, "config_version", Long.valueOf(zzfn_zzk.zzj()));
                }
                zza(sb, 1, "gmp_app_id", zzfn_zzk.zzaj());
                zza(sb, 1, "admob_app_id", zzfn_zzk.zzy());
                zza(sb, 1, "app_id", zzfn_zzk.zzz());
                zza(sb, 1, "app_version", zzfn_zzk.zzac());
                if (zzfn_zzk.zzay()) {
                    zza(sb, 1, "app_version_major", Integer.valueOf(zzfn_zzk.zzb()));
                }
                zza(sb, 1, "firebase_instance_id", zzfn_zzk.zzai());
                if (zzfn_zzk.zzbg()) {
                    zza(sb, 1, "dev_cert_hash", Long.valueOf(zzfn_zzk.zzk()));
                }
                zza(sb, 1, "app_store", zzfn_zzk.zzab());
                if (zzfn_zzk.zzbv()) {
                    zza(sb, 1, "upload_timestamp_millis", Long.valueOf(zzfn_zzk.zzs()));
                }
                if (zzfn_zzk.zzbs()) {
                    zza(sb, 1, "start_timestamp_millis", Long.valueOf(zzfn_zzk.zzq()));
                }
                if (zzfn_zzk.zzbi()) {
                    zza(sb, 1, "end_timestamp_millis", Long.valueOf(zzfn_zzk.zzm()));
                }
                if (zzfn_zzk.zzbn()) {
                    zza(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzfn_zzk.zzp()));
                }
                if (zzfn_zzk.zzbm()) {
                    zza(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzfn_zzk.zzo()));
                }
                zza(sb, 1, "app_instance_id", zzfn_zzk.zzaa());
                zza(sb, 1, "resettable_device_id", zzfn_zzk.zzan());
                zza(sb, 1, "ds_id", zzfn_zzk.zzah());
                if (zzfn_zzk.zzbl()) {
                    zza(sb, 1, "limited_ad_tracking", Boolean.valueOf(zzfn_zzk.zzav()));
                }
                zza(sb, 1, "os_version", zzfn_zzk.zzal());
                zza(sb, 1, "device_model", zzfn_zzk.zzag());
                zza(sb, 1, "user_default_language", zzfn_zzk.zzap());
                if (zzfn_zzk.zzbu()) {
                    zza(sb, 1, "time_zone_offset_minutes", Integer.valueOf(zzfn_zzk.zzh()));
                }
                if (zzfn_zzk.zzba()) {
                    zza(sb, 1, "bundle_sequential_index", Integer.valueOf(zzfn_zzk.zzc()));
                }
                if (zzpn.zza()) {
                    zzq();
                    if (zznp.zzf(zzfn_zzk.zzz()) && zze().zza(zzbf.zzbs) && zzfn_zzk.zzbf()) {
                        zza(sb, 1, "delivery_index", Integer.valueOf(zzfn_zzk.zzd()));
                    }
                }
                if (zzfn_zzk.zzbq()) {
                    zza(sb, 1, "service_upload", Boolean.valueOf(zzfn_zzk.zzaw()));
                }
                zza(sb, 1, "health_monitor", zzfn_zzk.zzak());
                if (zzfn_zzk.zzbp()) {
                    zza(sb, 1, "retry_counter", Integer.valueOf(zzfn_zzk.zzg()));
                }
                if (zzfn_zzk.zzbd()) {
                    zza(sb, 1, "consent_signals", zzfn_zzk.zzae());
                }
                if (zzfn_zzk.zzbk()) {
                    zza(sb, 1, "is_dma_region", Boolean.valueOf(zzfn_zzk.zzau()));
                }
                if (zzfn_zzk.zzbe()) {
                    zza(sb, 1, "core_platform_services", zzfn_zzk.zzaf());
                }
                if (zzfn_zzk.zzbc()) {
                    zza(sb, 1, "consent_diagnostics", zzfn_zzk.zzad());
                }
                if (zzfn_zzk.zzbt()) {
                    zza(sb, 1, "target_os_version", Long.valueOf(zzfn_zzk.zzr()));
                }
                if (zzpg.zza() && zze().zze(zzfn_zzk.zzz(), zzbf.zzbz)) {
                    zza(sb, 1, "ad_services_version", Integer.valueOf(zzfn_zzk.zza()));
                    if (zzfn_zzk.zzaz() && (zzv = zzfn_zzk.zzv()) != null) {
                        zza(sb, 2);
                        sb.append("attribution_eligibility_status {\n");
                        zza(sb, 2, "eligible", Boolean.valueOf(zzv.zzf()));
                        zza(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(zzv.zzh()));
                        zza(sb, 2, "pre_r", Boolean.valueOf(zzv.zzi()));
                        zza(sb, 2, "r_extensions_too_old", Boolean.valueOf(zzv.zzj()));
                        zza(sb, 2, "adservices_extension_too_old", Boolean.valueOf(zzv.zze()));
                        zza(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(zzv.zzd()));
                        zza(sb, 2, "measurement_manager_disabled", Boolean.valueOf(zzv.zzg()));
                        zza(sb, 2);
                        sb.append("}\n");
                    }
                }
                if (zzoj.zza() && zze().zza(zzbf.zzcm) && zzfn_zzk.zzax()) {
                    zza(sb, 1, "ad_campaign_info", zzfn_zzk.zzu());
                }
                List<zzfn$zzo> zzas = zzfn_zzk.zzas();
                if (zzas != null) {
                    for (zzfn$zzo zzfn_zzo : zzas) {
                        if (zzfn_zzo != null) {
                            zza(sb, 2);
                            sb.append("user_property {\n");
                            zza(sb, 2, "set_timestamp_millis", zzfn_zzo.zzl() ? Long.valueOf(zzfn_zzo.zzd()) : null);
                            zza(sb, 2, "name", zzi().zzc(zzfn_zzo.zzg()));
                            zza(sb, 2, "string_value", zzfn_zzo.zzh());
                            zza(sb, 2, "int_value", zzfn_zzo.zzk() ? Long.valueOf(zzfn_zzo.zzc()) : null);
                            zza(sb, 2, "double_value", zzfn_zzo.zzi() ? Double.valueOf(zzfn_zzo.zza()) : null);
                            zza(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzfn$zzd> zzaq = zzfn_zzk.zzaq();
                zzfn_zzk.zzz();
                if (zzaq != null) {
                    for (zzfn$zzd zzfn_zzd : zzaq) {
                        if (zzfn_zzd != null) {
                            zza(sb, 2);
                            sb.append("audience_membership {\n");
                            if (zzfn_zzd.zzg()) {
                                zza(sb, 2, "audience_id", Integer.valueOf(zzfn_zzd.zza()));
                            }
                            if (zzfn_zzd.zzh()) {
                                zza(sb, 2, "new_audience", Boolean.valueOf(zzfn_zzd.zzf()));
                            }
                            zza(sb, 2, "current_data", zzfn_zzd.zzd());
                            if (zzfn_zzd.zzi()) {
                                zza(sb, 2, "previous_data", zzfn_zzd.zze());
                            }
                            zza(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzfn$zzf> zzar = zzfn_zzk.zzar();
                if (zzar != null) {
                    for (zzfn$zzf zzfn_zzf : zzar) {
                        if (zzfn_zzf != null) {
                            zza(sb, 2);
                            sb.append("event {\n");
                            zza(sb, 2, "name", zzi().zza(zzfn_zzf.zzg()));
                            if (zzfn_zzf.zzk()) {
                                zza(sb, 2, "timestamp_millis", Long.valueOf(zzfn_zzf.zzd()));
                            }
                            if (zzfn_zzf.zzj()) {
                                zza(sb, 2, "previous_timestamp_millis", Long.valueOf(zzfn_zzf.zzc()));
                            }
                            if (zzfn_zzf.zzi()) {
                                zza(sb, 2, "count", Integer.valueOf(zzfn_zzf.zza()));
                            }
                            if (zzfn_zzf.zzb() != 0) {
                                zza(sb, 2, zzfn_zzf.zzh());
                            }
                            zza(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                zza(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zza(zzff$zzb zzff_zzb) {
        if (zzff_zzb == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (zzff_zzb.zzl()) {
            zza(sb, 0, "filter_id", Integer.valueOf(zzff_zzb.zzb()));
        }
        zza(sb, 0, "event_name", zzi().zza(zzff_zzb.zzf()));
        String zza = zza(zzff_zzb.zzh(), zzff_zzb.zzi(), zzff_zzb.zzj());
        if (!zza.isEmpty()) {
            zza(sb, 0, "filter_type", zza);
        }
        if (zzff_zzb.zzk()) {
            zza(sb, 1, "event_count_filter", zzff_zzb.zze());
        }
        if (zzff_zzb.zza() > 0) {
            sb.append("  filters {\n");
            Iterator it = zzff_zzb.zzg().iterator();
            while (it.hasNext()) {
                zza(sb, 2, (zzff$zzc) it.next());
            }
        }
        zza(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    private static String zza(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zza(zzff$zze zzff_zze) {
        if (zzff_zze == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (zzff_zze.zzi()) {
            zza(sb, 0, "filter_id", Integer.valueOf(zzff_zze.zza()));
        }
        zza(sb, 0, "property_name", zzi().zzc(zzff_zze.zze()));
        String zza = zza(zzff_zze.zzf(), zzff_zze.zzg(), zzff_zze.zzh());
        if (!zza.isEmpty()) {
            zza(sb, 0, "filter_type", zza);
        }
        zza(sb, 1, zzff_zze.zzb());
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List zza(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                zzj().zzu().zza("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    zzj().zzu().zza("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List zzu() {
        Map zza = zzbf.zza(this.zzf.zza());
        if (zza == null || zza.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int intValue = ((Integer) zzbf.zzap.zza(null)).intValue();
        for (Map.Entry entry : zza.entrySet()) {
            if (((String) entry.getKey()).startsWith("measurement.id.")) {
                try {
                    int parseInt = Integer.parseInt((String) entry.getValue());
                    if (parseInt != 0) {
                        arrayList.add(Integer.valueOf(parseInt));
                        if (arrayList.size() >= intValue) {
                            zzj().zzu().zza("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e) {
                    zzj().zzu().zza("Experiment ID NumberFormatException", e);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List zza(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i << 6) + i2;
                if (i3 < bitSet.length()) {
                    if (bitSet.get(i3)) {
                        j |= 1 << i2;
                    }
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r5 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r4 == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        r3 = (android.os.Parcelable[]) r3;
        r4 = r3.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r7 >= r4) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r8 = r3[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r5.add(zza((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r0.put(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if ((r3 instanceof java.util.ArrayList) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        r3 = (java.util.ArrayList) r3;
        r4 = r3.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r7 >= r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        r8 = r3.get(r7);
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        r5.add(zza((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if ((r3 instanceof android.os.Bundle) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r5.add(zza((android.os.Bundle) r3, false));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map zza(Bundle bundle, boolean z) {
        HashMap hashMap = new HashMap();
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            Object obj = bundle.get(next);
            boolean z2 = obj instanceof Parcelable[];
            if (!z2 && !(obj instanceof ArrayList) && !(obj instanceof Bundle)) {
                if (obj != null) {
                    hashMap.put(next, obj);
                }
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zznl(zznc zzncVar) {
        super(zzncVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzfn$zzf.zza zzaVar, String str, Object obj) {
        List zzf = zzaVar.zzf();
        int i = 0;
        while (true) {
            if (i >= zzf.size()) {
                i = -1;
                break;
            } else if (str.equals(((zzfn$zzh) zzf.get(i)).zzg())) {
                break;
            } else {
                i++;
            }
        }
        zzfn$zzh.zza zza = zzfn$zzh.zze().zza(str);
        if (obj instanceof Long) {
            zza.zza(((Long) obj).longValue());
        } else if (obj instanceof String) {
            zza.zzb((String) obj);
        } else if (obj instanceof Double) {
            zza.zza(((Double) obj).doubleValue());
        }
        if (i >= 0) {
            zzaVar.zza(i, zza);
        } else {
            zzaVar.zza(zza);
        }
    }

    private static void zza(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] split = str.split(",");
            String str2 = split[0];
            String str3 = split[split.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                zza(builder, str3, string, set);
            }
        }
    }

    private static void zza(StringBuilder sb, int i, String str, zzfn$zzm zzfn_zzm) {
        if (zzfn_zzm == null) {
            return;
        }
        zza(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (zzfn_zzm.zzb() != 0) {
            zza(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : zzfn_zzm.zzi()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (zzfn_zzm.zzd() != 0) {
            zza(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : zzfn_zzm.zzk()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (zzfn_zzm.zza() != 0) {
            zza(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (zzfn$zze zzfn_zze : zzfn_zzm.zzh()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(zzfn_zze.zzf() ? Integer.valueOf(zzfn_zze.zza()) : null);
                sb.append(":");
                sb.append(zzfn_zze.zze() ? Long.valueOf(zzfn_zze.zzb()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (zzfn_zzm.zzc() != 0) {
            zza(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (zzfn$zzn zzfn_zzn : zzfn_zzm.zzj()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(zzfn_zzn.zzf() ? Integer.valueOf(zzfn_zzn.zzb()) : null);
                sb.append(": [");
                Iterator it = zzfn_zzn.zze().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long longValue = ((Long) it.next()).longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(longValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        zza(sb, 3);
        sb.append("}\n");
    }

    private final void zza(StringBuilder sb, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfn$zzh zzfn_zzh = (zzfn$zzh) it.next();
            if (zzfn_zzh != null) {
                zza(sb, i2);
                sb.append("param {\n");
                zza(sb, i2, "name", zzfn_zzh.zzm() ? zzi().zzb(zzfn_zzh.zzg()) : null);
                zza(sb, i2, "string_value", zzfn_zzh.zzn() ? zzfn_zzh.zzh() : null);
                zza(sb, i2, "int_value", zzfn_zzh.zzl() ? Long.valueOf(zzfn_zzh.zzd()) : null);
                zza(sb, i2, "double_value", zzfn_zzh.zzj() ? Double.valueOf(zzfn_zzh.zza()) : null);
                if (zzfn_zzh.zzc() > 0) {
                    zza(sb, i2, zzfn_zzh.zzi());
                }
                zza(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private final void zza(StringBuilder sb, int i, zzff$zzc zzff_zzc) {
        if (zzff_zzc == null) {
            return;
        }
        zza(sb, i);
        sb.append("filter {\n");
        if (zzff_zzc.zzg()) {
            zza(sb, i, "complement", Boolean.valueOf(zzff_zzc.zzf()));
        }
        if (zzff_zzc.zzi()) {
            zza(sb, i, "param_name", zzi().zzb(zzff_zzc.zze()));
        }
        if (zzff_zzc.zzj()) {
            int i2 = i + 1;
            zzff$zzf zzd = zzff_zzc.zzd();
            if (zzd != null) {
                zza(sb, i2);
                sb.append("string_filter");
                sb.append(" {\n");
                if (zzd.zzj()) {
                    zza(sb, i2, "match_type", zzd.zzb().name());
                }
                if (zzd.zzi()) {
                    zza(sb, i2, "expression", zzd.zze());
                }
                if (zzd.zzh()) {
                    zza(sb, i2, "case_sensitive", Boolean.valueOf(zzd.zzg()));
                }
                if (zzd.zza() > 0) {
                    zza(sb, i + 2);
                    sb.append("expression_list {\n");
                    for (String str : zzd.zzf()) {
                        zza(sb, i + 3);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                zza(sb, i2);
                sb.append("}\n");
            }
        }
        if (zzff_zzc.zzh()) {
            zza(sb, i + 1, "number_filter", zzff_zzc.zzc());
        }
        zza(sb, i);
        sb.append("}\n");
    }

    private static void zza(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    private static void zza(StringBuilder sb, int i, String str, zzff$zzd zzff_zzd) {
        if (zzff_zzd == null) {
            return;
        }
        zza(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (zzff_zzd.zzh()) {
            zza(sb, i, "comparison_type", zzff_zzd.zza().name());
        }
        if (zzff_zzd.zzj()) {
            zza(sb, i, "match_as_float", Boolean.valueOf(zzff_zzd.zzg()));
        }
        if (zzff_zzd.zzi()) {
            zza(sb, i, "comparison_value", zzff_zzd.zzd());
        }
        if (zzff_zzd.zzl()) {
            zza(sb, i, "min_comparison_value", zzff_zzd.zzf());
        }
        if (zzff_zzd.zzk()) {
            zza(sb, i, "max_comparison_value", zzff_zzd.zze());
        }
        zza(sb, i);
        sb.append("}\n");
    }

    private static void zza(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    private static void zza(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        zza(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ void zzr() {
        super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ void zzs() {
        super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzij
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(zzfn$zzk.zza zzaVar) {
        zzj().zzp().zza("Checking account type status for ad personalization signals");
        if (zzc(zzaVar.zzt())) {
            zzj().zzc().zza("Turning off ad personalization due to account type");
            zzfn$zzo zzfn_zzo = (zzfn$zzo) ((com.google.android.gms.internal.measurement.zzjk) zzfn$zzo.zze().zza("_npa").zzb(zzf().zzc()).zza(1L).zzai());
            int i = 0;
            while (true) {
                if (i < zzaVar.zzd()) {
                    if ("_npa".equals(zzaVar.zzk(i).zzg())) {
                        zzaVar.zza(i, zzfn_zzo);
                        break;
                    }
                    i++;
                } else {
                    zzaVar.zza(zzfn_zzo);
                    break;
                }
            }
            zzah zza = zzah.zza(zzaVar.zzv());
            zza.zza(zzin.zza.AD_PERSONALIZATION, zzak.CHILD_ACCOUNT);
            zzaVar.zzf(zza.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(zzfn$zzh.zza zzaVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzaVar.zze().zzc().zzb().zzd();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            ArrayList arrayList = new ArrayList();
            for (Bundle bundle : (Bundle[]) obj) {
                if (bundle != null) {
                    zzfn$zzh.zza zze = zzfn$zzh.zze();
                    for (String str : bundle.keySet()) {
                        zzfn$zzh.zza zza = zzfn$zzh.zze().zza(str);
                        Object obj2 = bundle.get(str);
                        if (obj2 instanceof Long) {
                            zza.zza(((Long) obj2).longValue());
                        } else if (obj2 instanceof String) {
                            zza.zzb((String) obj2);
                        } else if (obj2 instanceof Double) {
                            zza.zza(((Double) obj2).doubleValue());
                        }
                        zze.zza(zza);
                    }
                    if (zze.zza() > 0) {
                        arrayList.add((zzfn$zzh) ((com.google.android.gms.internal.measurement.zzjk) zze.zzai()));
                    }
                }
            }
            zzaVar.zza(arrayList);
            return;
        }
        zzj().zzg().zza("Ignoring invalid (type) event param value", obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(zzfn$zzo.zza zzaVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzaVar.zzc().zzb().zza();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
        } else {
            zzj().zzg().zza("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zza(zzbd zzbdVar, zzo zzoVar) {
        Preconditions.checkNotNull(zzbdVar);
        Preconditions.checkNotNull(zzoVar);
        return (TextUtils.isEmpty(zzoVar.zzb) && TextUtils.isEmpty(zzoVar.zzp)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zza(List list, int i) {
        if (i < (list.size() << 6)) {
            return ((1 << (i % 64)) & ((Long) list.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(zzb().currentTimeMillis() - j) > j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzb(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzc(String str) {
        if (com.google.android.gms.internal.measurement.zznq.zza() && zze().zza(zzbf.zzco)) {
            return false;
        }
        Preconditions.checkNotNull(str);
        zzg zze = zzh().zze(str);
        return zze != null && zzf().zzn() && zze.zzaq() && zzm().zzk(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final byte[] zzb(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            zzj().zzg().zza("Failed to gzip content", e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final byte[] zzc(byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = gZIPInputStream.read(bArr2);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            zzj().zzg().zza("Failed to ungzip content", e);
            throw e;
        }
    }
}
