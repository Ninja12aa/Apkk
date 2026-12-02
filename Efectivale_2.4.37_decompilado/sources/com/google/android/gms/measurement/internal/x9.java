package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzaa;
import com.google.android.gms.internal.measurement.zzej;
import com.google.android.gms.internal.measurement.zzel;
import com.google.android.gms.internal.measurement.zzes;
import com.google.android.gms.internal.measurement.zzex;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfq;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzfv;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzga;
import com.google.android.gms.internal.measurement.zzgb;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgh;
import com.google.android.gms.internal.measurement.zzgj;
import com.google.android.gms.internal.measurement.zzgk;
import com.google.android.gms.internal.measurement.zzgl;
import com.google.android.gms.internal.measurement.zzjq;
import com.google.android.gms.internal.measurement.zzlk;
import com.google.android.gms.internal.measurement.zzoz;
import com.onesignal.outcomes.OSOutcomeConstants;
import com.onesignal.shortcutbadger.impl.NewHtcHomeBadger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import u1.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class x9 extends i9 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public x9(u9 u9Var) {
        super(u9Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzlk C(zzlk zzlkVar, byte[] bArr) {
        zzjq zza = zzjq.zza();
        if (zza != null) {
            return zzlkVar.zzaA(bArr, zza);
        }
        return zzlkVar.zzaz(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List H(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i6 = 0; i6 < length; i6++) {
            long j6 = 0;
            for (int i7 = 0; i7 < 64; i7++) {
                int i8 = (i6 * 64) + i7;
                if (i8 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i8)) {
                    j6 |= 1 << i7;
                }
            }
            arrayList.add(Long.valueOf(j6));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean L(List list, int i6) {
        if (i6 < list.size() * 64) {
            if (((1 << (i6 % 64)) & ((Long) list.get(i6 / 64)).longValue()) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean N(String str) {
        if (str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void P(zzfr zzfrVar, String str, Object obj) {
        List zzp = zzfrVar.zzp();
        int i6 = 0;
        while (true) {
            if (i6 < zzp.size()) {
                if (str.equals(((zzfw) zzp.get(i6)).zzg())) {
                    break;
                } else {
                    i6++;
                }
            } else {
                i6 = -1;
                break;
            }
        }
        zzfv zze = zzfw.zze();
        zze.zzj(str);
        if (obj instanceof Long) {
            zze.zzi(((Long) obj).longValue());
        }
        if (i6 >= 0) {
            zzfrVar.zzj(i6, zze);
        } else {
            zzfrVar.zze(zze);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final boolean m(zzaw zzawVar, zzq zzqVar) {
        t1.e.m(zzawVar);
        t1.e.m(zzqVar);
        if (TextUtils.isEmpty(zzqVar.f8912e) && TextUtils.isEmpty(zzqVar.f8927t)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final zzfw n(zzfs zzfsVar, String str) {
        for (zzfw zzfwVar : zzfsVar.zzi()) {
            if (zzfwVar.zzg().equals(str)) {
                return zzfwVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Object o(zzfs zzfsVar, String str) {
        zzfw n6 = n(zzfsVar, str);
        if (n6 != null) {
            if (n6.zzy()) {
                return n6.zzh();
            }
            if (n6.zzw()) {
                return Long.valueOf(n6.zzd());
            }
            if (n6.zzu()) {
                return Double.valueOf(n6.zza());
            }
            if (n6.zzc() > 0) {
                List<zzfw> zzi = n6.zzi();
                ArrayList arrayList = new ArrayList();
                for (zzfw zzfwVar : zzi) {
                    if (zzfwVar != null) {
                        Bundle bundle = new Bundle();
                        for (zzfw zzfwVar2 : zzfwVar.zzi()) {
                            if (zzfwVar2.zzy()) {
                                bundle.putString(zzfwVar2.zzg(), zzfwVar2.zzh());
                            } else if (zzfwVar2.zzw()) {
                                bundle.putLong(zzfwVar2.zzg(), zzfwVar2.zzd());
                            } else if (zzfwVar2.zzu()) {
                                bundle.putDouble(zzfwVar2.zzg(), zzfwVar2.zza());
                            }
                        }
                        if (!bundle.isEmpty()) {
                            arrayList.add(bundle);
                        }
                    }
                }
                return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
            }
            return null;
        }
        return null;
    }

    private final void p(StringBuilder sb, int i6, List list) {
        String str;
        String str2;
        Long l6;
        if (list != null) {
            int i7 = i6 + 1;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzfw zzfwVar = (zzfw) it.next();
                if (zzfwVar != null) {
                    r(sb, i7);
                    sb.append("param {\n");
                    Double d6 = null;
                    if (zzfwVar.zzx()) {
                        str = this.f8546a.D().e(zzfwVar.zzg());
                    } else {
                        str = null;
                    }
                    u(sb, i7, "name", str);
                    if (zzfwVar.zzy()) {
                        str2 = zzfwVar.zzh();
                    } else {
                        str2 = null;
                    }
                    u(sb, i7, "string_value", str2);
                    if (zzfwVar.zzw()) {
                        l6 = Long.valueOf(zzfwVar.zzd());
                    } else {
                        l6 = null;
                    }
                    u(sb, i7, "int_value", l6);
                    if (zzfwVar.zzu()) {
                        d6 = Double.valueOf(zzfwVar.zza());
                    }
                    u(sb, i7, "double_value", d6);
                    if (zzfwVar.zzc() > 0) {
                        p(sb, i7, zzfwVar.zzi());
                    }
                    r(sb, i7);
                    sb.append("}\n");
                }
            }
        }
    }

    private final void q(StringBuilder sb, int i6, zzel zzelVar) {
        String str;
        if (zzelVar == null) {
            return;
        }
        r(sb, i6);
        sb.append("filter {\n");
        if (zzelVar.zzh()) {
            u(sb, i6, "complement", Boolean.valueOf(zzelVar.zzg()));
        }
        if (zzelVar.zzj()) {
            u(sb, i6, "param_name", this.f8546a.D().e(zzelVar.zze()));
        }
        if (zzelVar.zzk()) {
            int i7 = i6 + 1;
            zzex zzd = zzelVar.zzd();
            if (zzd != null) {
                r(sb, i7);
                sb.append("string_filter {\n");
                if (zzd.zzi()) {
                    switch (zzd.zzj()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    u(sb, i7, "match_type", str);
                }
                if (zzd.zzh()) {
                    u(sb, i7, "expression", zzd.zzd());
                }
                if (zzd.zzg()) {
                    u(sb, i7, "case_sensitive", Boolean.valueOf(zzd.zzf()));
                }
                if (zzd.zza() > 0) {
                    r(sb, i6 + 2);
                    sb.append("expression_list {\n");
                    for (String str2 : zzd.zze()) {
                        r(sb, i6 + 3);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                r(sb, i7);
                sb.append("}\n");
            }
        }
        if (zzelVar.zzi()) {
            v(sb, i6 + 1, "number_filter", zzelVar.zzc());
        }
        r(sb, i6);
        sb.append("}\n");
    }

    private static final void r(StringBuilder sb, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            sb.append("  ");
        }
    }

    private static final String s(boolean z6, boolean z7, boolean z8) {
        StringBuilder sb = new StringBuilder();
        if (z6) {
            sb.append("Dynamic ");
        }
        if (z7) {
            sb.append("Sequence ");
        }
        if (z8) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    private static final void t(StringBuilder sb, int i6, String str, zzgh zzghVar) {
        Integer num;
        Integer num2;
        Long l6;
        if (zzghVar == null) {
            return;
        }
        r(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (zzghVar.zzb() != 0) {
            r(sb, 4);
            sb.append("results: ");
            int i7 = 0;
            for (Long l7 : zzghVar.zzk()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(l7);
                i7 = i8;
            }
            sb.append('\n');
        }
        if (zzghVar.zzd() != 0) {
            r(sb, 4);
            sb.append("status: ");
            int i9 = 0;
            for (Long l8 : zzghVar.zzn()) {
                int i10 = i9 + 1;
                if (i9 != 0) {
                    sb.append(", ");
                }
                sb.append(l8);
                i9 = i10;
            }
            sb.append('\n');
        }
        if (zzghVar.zza() != 0) {
            r(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i11 = 0;
            for (zzfq zzfqVar : zzghVar.zzj()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb.append(", ");
                }
                if (zzfqVar.zzh()) {
                    num2 = Integer.valueOf(zzfqVar.zza());
                } else {
                    num2 = null;
                }
                sb.append(num2);
                sb.append(":");
                if (zzfqVar.zzg()) {
                    l6 = Long.valueOf(zzfqVar.zzb());
                } else {
                    l6 = null;
                }
                sb.append(l6);
                i11 = i12;
            }
            sb.append("}\n");
        }
        if (zzghVar.zzc() != 0) {
            r(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i13 = 0;
            for (zzgj zzgjVar : zzghVar.zzm()) {
                int i14 = i13 + 1;
                if (i13 != 0) {
                    sb.append(", ");
                }
                if (zzgjVar.zzi()) {
                    num = Integer.valueOf(zzgjVar.zzb());
                } else {
                    num = null;
                }
                sb.append(num);
                sb.append(": [");
                Iterator it = zzgjVar.zzf().iterator();
                int i15 = 0;
                while (it.hasNext()) {
                    long longValue = ((Long) it.next()).longValue();
                    int i16 = i15 + 1;
                    if (i15 != 0) {
                        sb.append(", ");
                    }
                    sb.append(longValue);
                    i15 = i16;
                }
                sb.append("]");
                i13 = i14;
            }
            sb.append("}\n");
        }
        r(sb, 3);
        sb.append("}\n");
    }

    private static final void u(StringBuilder sb, int i6, String str, Object obj) {
        if (obj == null) {
            return;
        }
        r(sb, i6 + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private static final void v(StringBuilder sb, int i6, String str, com.google.android.gms.internal.measurement.zzeq zzeqVar) {
        String str2;
        if (zzeqVar == null) {
            return;
        }
        r(sb, i6);
        sb.append(str);
        sb.append(" {\n");
        if (zzeqVar.zzg()) {
            int zzm = zzeqVar.zzm();
            if (zzm != 1) {
                if (zzm != 2) {
                    if (zzm != 3) {
                        if (zzm != 4) {
                            str2 = "BETWEEN";
                        } else {
                            str2 = "EQUAL";
                        }
                    } else {
                        str2 = "GREATER_THAN";
                    }
                } else {
                    str2 = "LESS_THAN";
                }
            } else {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            }
            u(sb, i6, "comparison_type", str2);
        }
        if (zzeqVar.zzi()) {
            u(sb, i6, "match_as_float", Boolean.valueOf(zzeqVar.zzf()));
        }
        if (zzeqVar.zzh()) {
            u(sb, i6, "comparison_value", zzeqVar.zzc());
        }
        if (zzeqVar.zzk()) {
            u(sb, i6, "min_comparison_value", zzeqVar.zze());
        }
        if (zzeqVar.zzj()) {
            u(sb, i6, "max_comparison_value", zzeqVar.zzd());
        }
        r(sb, i6);
        sb.append("}\n");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int w(zzgb zzgbVar, String str) {
        if (zzgbVar != null) {
            for (int i6 = 0; i6 < zzgbVar.zzb(); i6++) {
                if (str.equals(zzgbVar.zzao(i6).zzf())) {
                    return i6;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzaw A(zzaa zzaaVar) {
        String str;
        Object obj;
        Bundle y6 = y(zzaaVar.zze(), true);
        if (y6.containsKey("_o") && (obj = y6.get("_o")) != null) {
            str = obj.toString();
        } else {
            str = "app";
        }
        String str2 = str;
        String b7 = s5.b(zzaaVar.zzd());
        if (b7 == null) {
            b7 = zzaaVar.zzd();
        }
        return new zzaw(b7, new zzau(y6), str2, zzaaVar.zza());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzfs B(q qVar) {
        zzfr zze = zzfs.zze();
        zze.zzl(qVar.f8564e);
        s sVar = new s(qVar.f8565f);
        while (sVar.hasNext()) {
            String next = sVar.next();
            zzfv zze2 = zzfw.zze();
            zze2.zzj(next);
            Object y02 = qVar.f8565f.y0(next);
            t1.e.m(y02);
            J(zze2, y02);
            zze.zze(zze2);
        }
        return (zzfs) zze.zzaE();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String D(zzga zzgaVar) {
        Long l6;
        Long l7;
        Double d6;
        if (zzgaVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (zzgc zzgcVar : zzgaVar.zzd()) {
            if (zzgcVar != null) {
                r(sb, 1);
                sb.append("bundle {\n");
                if (zzgcVar.zzbj()) {
                    u(sb, 1, "protocol_version", Integer.valueOf(zzgcVar.zzd()));
                }
                zzoz.zzc();
                if (this.f8546a.z().B(null, b3.f8101t0) && zzgcVar.zzbm()) {
                    u(sb, 1, "session_stitching_token", zzgcVar.zzK());
                }
                u(sb, 1, "platform", zzgcVar.zzI());
                if (zzgcVar.zzbf()) {
                    u(sb, 1, "gmp_version", Long.valueOf(zzgcVar.zzm()));
                }
                if (zzgcVar.zzbq()) {
                    u(sb, 1, "uploading_gmp_version", Long.valueOf(zzgcVar.zzr()));
                }
                if (zzgcVar.zzbd()) {
                    u(sb, 1, "dynamite_version", Long.valueOf(zzgcVar.zzj()));
                }
                if (zzgcVar.zzba()) {
                    u(sb, 1, "config_version", Long.valueOf(zzgcVar.zzh()));
                }
                u(sb, 1, "gmp_app_id", zzgcVar.zzF());
                u(sb, 1, "admob_app_id", zzgcVar.zzw());
                u(sb, 1, OSOutcomeConstants.APP_ID, zzgcVar.zzx());
                u(sb, 1, "app_version", zzgcVar.zzA());
                if (zzgcVar.zzaY()) {
                    u(sb, 1, "app_version_major", Integer.valueOf(zzgcVar.zza()));
                }
                u(sb, 1, "firebase_instance_id", zzgcVar.zzE());
                if (zzgcVar.zzbc()) {
                    u(sb, 1, "dev_cert_hash", Long.valueOf(zzgcVar.zzi()));
                }
                u(sb, 1, "app_store", zzgcVar.zzz());
                if (zzgcVar.zzbp()) {
                    u(sb, 1, "upload_timestamp_millis", Long.valueOf(zzgcVar.zzq()));
                }
                if (zzgcVar.zzbn()) {
                    u(sb, 1, "start_timestamp_millis", Long.valueOf(zzgcVar.zzp()));
                }
                if (zzgcVar.zzbe()) {
                    u(sb, 1, "end_timestamp_millis", Long.valueOf(zzgcVar.zzk()));
                }
                if (zzgcVar.zzbi()) {
                    u(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzgcVar.zzo()));
                }
                if (zzgcVar.zzbh()) {
                    u(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzgcVar.zzn()));
                }
                u(sb, 1, "app_instance_id", zzgcVar.zzy());
                u(sb, 1, "resettable_device_id", zzgcVar.zzJ());
                u(sb, 1, "ds_id", zzgcVar.zzD());
                if (zzgcVar.zzbg()) {
                    u(sb, 1, "limited_ad_tracking", Boolean.valueOf(zzgcVar.zzaW()));
                }
                u(sb, 1, "os_version", zzgcVar.zzH());
                u(sb, 1, "device_model", zzgcVar.zzC());
                u(sb, 1, "user_default_language", zzgcVar.zzL());
                if (zzgcVar.zzbo()) {
                    u(sb, 1, "time_zone_offset_minutes", Integer.valueOf(zzgcVar.zzf()));
                }
                if (zzgcVar.zzaZ()) {
                    u(sb, 1, "bundle_sequential_index", Integer.valueOf(zzgcVar.zzb()));
                }
                if (zzgcVar.zzbl()) {
                    u(sb, 1, "service_upload", Boolean.valueOf(zzgcVar.zzaX()));
                }
                u(sb, 1, "health_monitor", zzgcVar.zzG());
                if (zzgcVar.zzbk()) {
                    u(sb, 1, "retry_counter", Integer.valueOf(zzgcVar.zze()));
                }
                if (zzgcVar.zzbb()) {
                    u(sb, 1, "consent_signals", zzgcVar.zzB());
                }
                List<zzgl> zzO = zzgcVar.zzO();
                if (zzO != null) {
                    for (zzgl zzglVar : zzO) {
                        if (zzglVar != null) {
                            r(sb, 2);
                            sb.append("user_property {\n");
                            if (zzglVar.zzs()) {
                                l6 = Long.valueOf(zzglVar.zzc());
                            } else {
                                l6 = null;
                            }
                            u(sb, 2, "set_timestamp_millis", l6);
                            u(sb, 2, "name", this.f8546a.D().f(zzglVar.zzf()));
                            u(sb, 2, "string_value", zzglVar.zzg());
                            if (zzglVar.zzr()) {
                                l7 = Long.valueOf(zzglVar.zzb());
                            } else {
                                l7 = null;
                            }
                            u(sb, 2, "int_value", l7);
                            if (zzglVar.zzq()) {
                                d6 = Double.valueOf(zzglVar.zza());
                            } else {
                                d6 = null;
                            }
                            u(sb, 2, "double_value", d6);
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzfo> zzM = zzgcVar.zzM();
                if (zzM != null) {
                    for (zzfo zzfoVar : zzM) {
                        if (zzfoVar != null) {
                            r(sb, 2);
                            sb.append("audience_membership {\n");
                            if (zzfoVar.zzk()) {
                                u(sb, 2, "audience_id", Integer.valueOf(zzfoVar.zza()));
                            }
                            if (zzfoVar.zzm()) {
                                u(sb, 2, "new_audience", Boolean.valueOf(zzfoVar.zzj()));
                            }
                            t(sb, 2, "current_data", zzfoVar.zzd());
                            if (zzfoVar.zzn()) {
                                t(sb, 2, "previous_data", zzfoVar.zze());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzfs> zzN = zzgcVar.zzN();
                if (zzN != null) {
                    for (zzfs zzfsVar : zzN) {
                        if (zzfsVar != null) {
                            r(sb, 2);
                            sb.append("event {\n");
                            u(sb, 2, "name", this.f8546a.D().d(zzfsVar.zzh()));
                            if (zzfsVar.zzu()) {
                                u(sb, 2, "timestamp_millis", Long.valueOf(zzfsVar.zzd()));
                            }
                            if (zzfsVar.zzt()) {
                                u(sb, 2, "previous_timestamp_millis", Long.valueOf(zzfsVar.zzc()));
                            }
                            if (zzfsVar.zzs()) {
                                u(sb, 2, NewHtcHomeBadger.COUNT, Integer.valueOf(zzfsVar.zza()));
                            }
                            if (zzfsVar.zzb() != 0) {
                                p(sb, 2, zzfsVar.zzi());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                r(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String E(zzej zzejVar) {
        if (zzejVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (zzejVar.zzp()) {
            u(sb, 0, "filter_id", Integer.valueOf(zzejVar.zzb()));
        }
        u(sb, 0, "event_name", this.f8546a.D().d(zzejVar.zzg()));
        String s6 = s(zzejVar.zzk(), zzejVar.zzm(), zzejVar.zzn());
        if (!s6.isEmpty()) {
            u(sb, 0, "filter_type", s6);
        }
        if (zzejVar.zzo()) {
            v(sb, 1, "event_count_filter", zzejVar.zzf());
        }
        if (zzejVar.zza() > 0) {
            sb.append("  filters {\n");
            Iterator it = zzejVar.zzh().iterator();
            while (it.hasNext()) {
                q(sb, 2, (zzel) it.next());
            }
        }
        r(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String F(zzes zzesVar) {
        if (zzesVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (zzesVar.zzj()) {
            u(sb, 0, "filter_id", Integer.valueOf(zzesVar.zza()));
        }
        u(sb, 0, "property_name", this.f8546a.D().f(zzesVar.zze()));
        String s6 = s(zzesVar.zzg(), zzesVar.zzh(), zzesVar.zzi());
        if (!s6.isEmpty()) {
            u(sb, 0, "filter_type", s6);
        }
        q(sb, 1, zzesVar.zzb());
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List G(List list, List list2) {
        int i6;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f8546a.b().w().b("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    this.f8546a.b().w().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i7 = size2;
            i6 = size;
            size = i7;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i6);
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
    
        if (r7 >= r4) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r8 = r3[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r5.add(I((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r0.put(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if ((r3 instanceof java.util.ArrayList) == false) goto L31;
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
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        r5.add(I((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if ((r3 instanceof android.os.Bundle) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        r5.add(I((android.os.Bundle) r3, false));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map I(Bundle bundle, boolean z6) {
        HashMap hashMap = new HashMap();
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            Object obj = bundle.get(next);
            boolean z7 = obj instanceof Parcelable[];
            if (!z7 && !(obj instanceof ArrayList) && !(obj instanceof Bundle)) {
                if (obj != null) {
                    hashMap.put(next, obj);
                }
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void J(zzfv zzfvVar, Object obj) {
        t1.e.m(obj);
        zzfvVar.zzg();
        zzfvVar.zze();
        zzfvVar.zzd();
        zzfvVar.zzf();
        if (obj instanceof String) {
            zzfvVar.zzk((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzfvVar.zzi(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzfvVar.zzh(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            ArrayList arrayList = new ArrayList();
            for (Bundle bundle : (Bundle[]) obj) {
                if (bundle != null) {
                    zzfv zze = zzfw.zze();
                    for (String str : bundle.keySet()) {
                        zzfv zze2 = zzfw.zze();
                        zze2.zzj(str);
                        Object obj2 = bundle.get(str);
                        if (obj2 instanceof Long) {
                            zze2.zzi(((Long) obj2).longValue());
                        } else if (obj2 instanceof String) {
                            zze2.zzk((String) obj2);
                        } else if (obj2 instanceof Double) {
                            zze2.zzh(((Double) obj2).doubleValue());
                        }
                        zze.zzc(zze2);
                    }
                    if (zze.zza() > 0) {
                        arrayList.add((zzfw) zze.zzaE());
                    }
                }
            }
            zzfvVar.zzb(arrayList);
            return;
        }
        this.f8546a.b().r().b("Ignoring invalid (type) event param value", obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void K(zzgk zzgkVar, Object obj) {
        t1.e.m(obj);
        zzgkVar.zzc();
        zzgkVar.zzb();
        zzgkVar.zza();
        if (obj instanceof String) {
            zzgkVar.zzh((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzgkVar.zze(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzgkVar.zzd(((Double) obj).doubleValue());
        } else {
            this.f8546a.b().r().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean M(long j6, long j7) {
        if (j6 != 0 && j7 > 0 && Math.abs(this.f8546a.c().a() - j6) <= j7) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final byte[] O(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e6) {
            this.f8546a.b().r().b("Failed to gzip content", e6);
            throw e6;
        }
    }

    @Override // com.google.android.gms.measurement.internal.i9
    protected final boolean l() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long x(byte[] bArr) {
        t1.e.m(bArr);
        this.f8546a.N().h();
        MessageDigest t6 = ba.t();
        if (t6 == null) {
            this.f8546a.b().r().a("Failed to get MD5");
            return 0L;
        }
        return ba.q0(t6.digest(bArr));
    }

    final Bundle y(Map map, boolean z6) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof ArrayList) {
                if (z6) {
                    ArrayList arrayList = (ArrayList) obj;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        arrayList2.add(y((Map) arrayList.get(i6), false));
                    }
                    bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
                }
            } else {
                bundle.putString(str, obj.toString());
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Parcelable z(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(obtain);
        } catch (a.C0170a unused) {
            this.f8546a.b().r().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }
}
