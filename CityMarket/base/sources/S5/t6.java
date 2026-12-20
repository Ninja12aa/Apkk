package S5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.B7;
import com.google.android.gms.internal.measurement.B8;
import com.google.android.gms.internal.measurement.C1566b;
import com.google.android.gms.internal.measurement.C1605d4;
import com.google.android.gms.internal.measurement.C1610d9;
import com.google.android.gms.internal.measurement.C1627e9;
import com.google.android.gms.internal.measurement.C1644f9;
import com.google.android.gms.internal.measurement.C1812p8;
import com.google.android.gms.internal.measurement.C1879t8;
import com.google.android.gms.internal.measurement.C1913v8;
import com.google.android.gms.internal.measurement.C1981z8;
import com.google.android.gms.internal.measurement.D8;
import com.google.android.gms.internal.measurement.E7;
import com.google.android.gms.internal.measurement.E8;
import com.google.android.gms.internal.measurement.F8;
import com.google.android.gms.internal.measurement.G7;
import com.google.android.gms.internal.measurement.I8;
import com.google.android.gms.internal.measurement.InterfaceC1622e4;
import com.google.android.gms.internal.measurement.J7;
import com.google.android.gms.internal.measurement.J8;
import com.google.android.gms.internal.measurement.N8;
import com.google.android.gms.internal.measurement.P8;
import com.google.android.gms.internal.measurement.Q8;
import com.google.android.gms.internal.measurement.R8;
import com.google.android.gms.internal.measurement.W8;
import com.google.android.gms.internal.measurement.Y8;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class t6 extends Z5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7639e;

    public t6(p6 p6Var) {
        super(p6Var);
    }

    public static final String A(boolean z10, boolean z11, boolean z12) {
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

    /* JADX WARN: Type inference failed for: r2v4, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable B(J8 j10) {
        if (j10.A()) {
            return j10.B();
        }
        if (j10.C()) {
            return Long.valueOf(j10.D());
        }
        if (j10.G()) {
            return Double.valueOf(j10.H());
        }
        if (j10.J() > 0) {
            return l((com.google.android.gms.internal.measurement.Y1) j10.I());
        }
        return null;
    }

    public static final void C(StringBuilder sb2, String str, W8 w10) {
        if (w10 == null) {
            return;
        }
        z(3, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (w10.B() != 0) {
            z(4, sb2);
            sb2.append("results: ");
            int i10 = 0;
            for (Long l9 : w10.A()) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l9);
                i10 = i11;
            }
            sb2.append('\n');
        }
        if (w10.z() != 0) {
            z(4, sb2);
            sb2.append("status: ");
            int i12 = 0;
            for (Long l10 : w10.y()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i12 = i13;
            }
            sb2.append('\n');
        }
        if (w10.D() != 0) {
            z(4, sb2);
            sb2.append("dynamic_filter_timestamps: {");
            int i14 = 0;
            for (D8 d10 : w10.C()) {
                int i15 = i14 + 1;
                if (i14 != 0) {
                    sb2.append(", ");
                }
                sb2.append(d10.y() ? Integer.valueOf(d10.z()) : null);
                sb2.append(':');
                sb2.append(d10.A() ? Long.valueOf(d10.B()) : null);
                i14 = i15;
            }
            sb2.append("}\n");
        }
        if (w10.F() != 0) {
            z(4, sb2);
            sb2.append("sequence_filter_timestamps: {");
            int i16 = 0;
            for (Y8 y10 : w10.E()) {
                int i17 = i16 + 1;
                if (i16 != 0) {
                    sb2.append(", ");
                }
                sb2.append(y10.y() ? Integer.valueOf(y10.z()) : null);
                sb2.append(": [");
                Iterator it = y10.A().iterator();
                int i18 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i19 = i18 + 1;
                    if (i18 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(jLongValue);
                    i18 = i19;
                }
                sb2.append(']');
                i16 = i17;
            }
            sb2.append("}\n");
        }
        z(3, sb2);
        sb2.append("}\n");
    }

    public static final void D(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj == null) {
            return;
        }
        z(i10 + 1, sb2);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    public static final void E(StringBuilder sb2, int i10, String str, E7 e10) {
        String str2;
        if (e10 == null) {
            return;
        }
        z(i10, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (e10.y()) {
            int iJ = e10.J();
            if (iJ == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iJ == 2) {
                str2 = "LESS_THAN";
            } else if (iJ != 3) {
                str2 = iJ != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            D(sb2, i10, "comparison_type", str2);
        }
        if (e10.z()) {
            D(sb2, i10, "match_as_float", Boolean.valueOf(e10.A()));
        }
        if (e10.B()) {
            D(sb2, i10, "comparison_value", e10.C());
        }
        if (e10.D()) {
            D(sb2, i10, "min_comparison_value", e10.E());
        }
        if (e10.F()) {
            D(sb2, i10, "max_comparison_value", e10.G());
        }
        z(i10, sb2);
        sb2.append("}\n");
    }

    public static boolean M(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean N(com.google.android.gms.internal.measurement.X1 x10, int i10) {
        if (i10 < x10.size() * 64) {
            return ((1 << (i10 % 64)) & ((Long) x10.get(i10 / 64)).longValue()) != 0;
        }
        return false;
    }

    public static ArrayList O(BitSet bitSet) {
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

    public static com.google.android.gms.internal.measurement.Y0 T(com.google.android.gms.internal.measurement.J1 j10, byte[] bArr) {
        com.google.android.gms.internal.measurement.A1 a1A = com.google.android.gms.internal.measurement.A1.a();
        if (a1A != null) {
            j10.getClass();
            j10.l(bArr, bArr.length, a1A);
            return j10;
        }
        j10.getClass();
        j10.k(bArr.length, bArr);
        return j10;
    }

    public static int U(Q8 q10, String str) {
        for (int i10 = 0; i10 < ((R8) q10.f17495b).d2(); i10++) {
            if (str.equals(((R8) q10.f17495b).e2(i10).A())) {
                return i10;
            }
        }
        return -1;
    }

    public static Bundle[] l(com.google.android.gms.internal.measurement.Y1 y10) {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = y10.iterator();
        while (it.hasNext()) {
            J8 j10 = (J8) it.next();
            if (j10 != null) {
                Bundle bundle = new Bundle();
                for (J8 j11 : j10.I()) {
                    if (j11.A()) {
                        bundle.putString(j11.z(), j11.B());
                    } else if (j11.C()) {
                        bundle.putLong(j11.z(), j11.D());
                    } else if (j11.G()) {
                        bundle.putDouble(j11.z(), j11.H());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static HashMap m(Bundle bundle, boolean z10) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z11 = obj instanceof Parcelable[];
            if (z11 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z10) {
                    ArrayList arrayList = new ArrayList();
                    if (z11) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(m((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            Object obj2 = arrayList2.get(i10);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(m((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(m((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static C n(C1566b c1566b) {
        Object obj;
        Bundle bundleO = o(c1566b.f17890c, true);
        String string = (!bundleO.containsKey("_o") || (obj = bundleO.get("_o")) == null) ? "app" : obj.toString();
        String strB = Z3.b(c1566b.f17888a, Z3.f7173a, Z3.f7176d);
        if (strB == null) {
            strB = c1566b.f17888a;
        }
        return new C(strB, new C1223z(bundleO), string, c1566b.f17889b, 0L);
    }

    public static Bundle o(Map map, boolean z10) {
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
            } else if (z10) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList2.add(o((Map) arrayList.get(i10), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void s(E8 e10, String str, Long l9) {
        List listS = e10.s();
        int i10 = 0;
        while (true) {
            if (i10 >= listS.size()) {
                i10 = -1;
                break;
            } else if (str.equals(((J8) listS.get(i10)).z())) {
                break;
            } else {
                i10++;
            }
        }
        I8 i8K = J8.K();
        i8K.s(str);
        i8K.u(l9.longValue());
        if (i10 < 0) {
            e10.w(i8K);
        } else {
            e10.m();
            ((F8) e10.f17495b).Q(i10, (J8) i8K.p());
        }
    }

    public static final Bundle t(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            J8 j10 = (J8) it.next();
            String strZ = j10.z();
            if (j10.G()) {
                bundle.putDouble(strZ, j10.H());
            } else if (j10.E()) {
                bundle.putFloat(strZ, j10.F());
            } else if (j10.A()) {
                bundle.putString(strZ, j10.B());
            } else if (j10.C()) {
                bundle.putLong(strZ, j10.D());
            }
        }
        return bundle;
    }

    public static final J8 u(F8 f10, String str) {
        for (J8 j10 : f10.B()) {
            if (j10.z().equals(str)) {
                return j10;
            }
        }
        return null;
    }

    public static final String v(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (entry.getValue() == null || ((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    public static final Serializable w(F8 f10, String str) {
        J8 j8U = u(f10, str);
        if (j8U == null) {
            return null;
        }
        return B(j8U);
    }

    public static final void z(int i10, StringBuilder sb2) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    public final void F(C1627e9 c1627e9, Object obj) {
        C3247p.h(obj);
        c1627e9.m();
        ((C1644f9) c1627e9.f17495b).L();
        c1627e9.m();
        ((C1644f9) c1627e9.f17495b).N();
        c1627e9.m();
        ((C1644f9) c1627e9.f17495b).P();
        if (obj instanceof String) {
            c1627e9.m();
            ((C1644f9) c1627e9.f17495b).K((String) obj);
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            c1627e9.m();
            ((C1644f9) c1627e9.f17495b).M(jLongValue);
        } else if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            c1627e9.m();
            ((C1644f9) c1627e9.f17495b).O(dDoubleValue);
        } else {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    public final void G(I8 i10, Object obj) {
        i10.m();
        ((J8) i10.f17495b).N();
        i10.m();
        ((J8) i10.f17495b).P();
        i10.m();
        ((J8) i10.f17495b).R();
        i10.m();
        ((J8) i10.f17495b).U();
        if (obj instanceof String) {
            i10.t((String) obj);
            return;
        }
        if (obj instanceof Long) {
            i10.u(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            i10.m();
            ((J8) i10.f17495b).Q(dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                I8 i8K = J8.K();
                for (String str : bundle.keySet()) {
                    I8 i8K2 = J8.K();
                    i8K2.s(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        i8K2.u(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        i8K2.t((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        i8K2.m();
                        ((J8) i8K2.f17495b).Q(dDoubleValue2);
                    }
                    i8K.m();
                    ((J8) i8K.f17495b).S((J8) i8K2.p());
                }
                if (((J8) i8K.f17495b).J() > 0) {
                    arrayList.add((J8) i8K.p());
                }
            }
        }
        i10.m();
        ((J8) i10.f17495b).T(arrayList);
    }

    public final F8 H(C1202w c1202w) {
        E8 e8P = F8.P();
        e8P.m();
        ((F8) e8P.f17495b).X(c1202w.f7794f);
        e8P.m();
        ((F8) e8P.f17495b).y(c1202w.f7793e);
        C1223z c1223z = c1202w.f7795g;
        C1216y c1216y = new C1216y(c1223z);
        while (true) {
            Iterator it = c1216y.f7828a;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            I8 i8K = J8.K();
            i8K.s(str);
            Object obj = c1223z.f7839a.get(str);
            C3247p.h(obj);
            G(i8K, obj);
            e8P.w(i8K);
        }
        String str2 = c1202w.f7791c;
        if (!TextUtils.isEmpty(str2) && c1223z.f7839a.get("_o") == null) {
            I8 i8K2 = J8.K();
            i8K2.s("_o");
            i8K2.t(str2);
            e8P.v((J8) i8K2.p());
        }
        return (F8) e8P.p();
    }

    public final int I(String str, byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        try {
            Iterator it = ((P8) ((N8) T(P8.F(), bArr)).p()).y().iterator();
            int iA2 = 0;
            while (it.hasNext()) {
                iA2 += ((R8) it.next()).a2();
            }
            return iA2;
        } catch (IOException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6995f.c(str, e10, "Failed to parse MeasurementBatch for diagnostics. appId");
            return 0;
        }
    }

    public final String J(P8 p10) {
        String str;
        String str2;
        String str3;
        C1879t8 c1879t8S0;
        if (p10 == null) {
            return "";
        }
        StringBuilder sbN = android.support.v4.media.session.c.n("\nbatch {\n");
        if (p10.D()) {
            D(sbN, 0, "upload_subdomain", p10.E());
        }
        if (p10.B()) {
            D(sbN, 0, "sgtm_join_id", p10.C());
        }
        for (R8 r10 : p10.y()) {
            if (r10 != null) {
                z(1, sbN);
                sbN.append("bundle {\n");
                if (r10.Y()) {
                    D(sbN, 1, "protocol_version", Integer.valueOf(r10.Y0()));
                }
                ((InterfaceC1622e4) C1605d4.f17956b.f17957a.f20515a).getClass();
                C1178s3 c1178s3 = this.f7124a;
                if (c1178s3.f7578d.q(r10.y(), C1198v2.f7685L0) && r10.G0()) {
                    D(sbN, 1, "session_stitching_token", r10.H0());
                }
                D(sbN, 1, "platform", r10.p2());
                if (r10.A()) {
                    D(sbN, 1, "gmp_version", Long.valueOf(r10.B()));
                }
                if (r10.C()) {
                    D(sbN, 1, "uploading_gmp_version", Long.valueOf(r10.D()));
                }
                if (r10.C0()) {
                    D(sbN, 1, "dynamite_version", Long.valueOf(r10.D0()));
                }
                if (r10.U()) {
                    D(sbN, 1, "config_version", Long.valueOf(r10.V()));
                }
                D(sbN, 1, "gmp_app_id", r10.N());
                D(sbN, 1, HiAnalyticsConstant.BI_KEY_APP_ID, r10.y());
                D(sbN, 1, "app_version", r10.z());
                if (r10.S()) {
                    D(sbN, 1, "app_version_major", Integer.valueOf(r10.T()));
                }
                D(sbN, 1, "firebase_instance_id", r10.R());
                if (r10.I()) {
                    D(sbN, 1, "dev_cert_hash", Long.valueOf(r10.J()));
                }
                D(sbN, 1, "app_store", r10.v2());
                if (r10.f2()) {
                    D(sbN, 1, "upload_timestamp_millis", Long.valueOf(r10.g2()));
                }
                if (r10.h2()) {
                    D(sbN, 1, "start_timestamp_millis", Long.valueOf(r10.i2()));
                }
                if (r10.j2()) {
                    D(sbN, 1, "end_timestamp_millis", Long.valueOf(r10.k2()));
                }
                if (r10.l2()) {
                    D(sbN, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(r10.m2()));
                }
                if (r10.n2()) {
                    D(sbN, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(r10.o2()));
                }
                D(sbN, 1, "app_instance_id", r10.H());
                D(sbN, 1, "resettable_device_id", r10.E());
                D(sbN, 1, "ds_id", r10.X());
                if (r10.F()) {
                    D(sbN, 1, "limited_ad_tracking", Boolean.valueOf(r10.G()));
                }
                if (r10.B0() > 0) {
                    String strJoin = TextUtils.join(", ", r10.A0());
                    StringBuilder sb2 = new StringBuilder(p183l7.i.e(2, strJoin));
                    sb2.append('[');
                    sb2.append(strJoin);
                    sb2.append(']');
                    D(sbN, 1, "config_flags", sb2.toString());
                }
                D(sbN, 1, "os_version", r10.q2());
                D(sbN, 1, "device_model", r10.r2());
                D(sbN, 1, "user_default_language", r10.s2());
                if (r10.t2()) {
                    D(sbN, 1, "time_zone_offset_minutes", Integer.valueOf(r10.u2()));
                }
                if (r10.K()) {
                    D(sbN, 1, "bundle_sequential_index", Integer.valueOf(r10.L()));
                }
                if (r10.T0()) {
                    D(sbN, 1, "delivery_index", Integer.valueOf(r10.U0()));
                }
                if (r10.O()) {
                    D(sbN, 1, "service_upload", Boolean.valueOf(r10.P()));
                }
                D(sbN, 1, "health_monitor", r10.M());
                if (r10.y0()) {
                    D(sbN, 1, "retry_counter", Integer.valueOf(r10.z0()));
                }
                if (r10.E0()) {
                    D(sbN, 1, "consent_signals", r10.F0());
                }
                if (r10.M0()) {
                    D(sbN, 1, "is_dma_region", Boolean.valueOf(r10.N0()));
                }
                if (r10.O0()) {
                    D(sbN, 1, "core_platform_services", r10.P0());
                }
                if (r10.K0()) {
                    D(sbN, 1, "consent_diagnostics", r10.L0());
                }
                if (r10.I0()) {
                    D(sbN, 1, "target_os_version", Long.valueOf(r10.J0()));
                }
                com.google.android.gms.internal.measurement.U3.f17731b.get().getClass();
                if (c1178s3.f7578d.q(r10.y(), C1198v2.f7687M0)) {
                    D(sbN, 1, "ad_services_version", Integer.valueOf(r10.Q0()));
                    if (r10.R0() && (c1879t8S0 = r10.S0()) != null) {
                        z(2, sbN);
                        sbN.append("attribution_eligibility_status {\n");
                        D(sbN, 2, "eligible", Boolean.valueOf(c1879t8S0.y()));
                        D(sbN, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(c1879t8S0.z()));
                        D(sbN, 2, "pre_r", Boolean.valueOf(c1879t8S0.A()));
                        D(sbN, 2, "r_extensions_too_old", Boolean.valueOf(c1879t8S0.B()));
                        D(sbN, 2, "adservices_extension_too_old", Boolean.valueOf(c1879t8S0.C()));
                        D(sbN, 2, "ad_storage_not_allowed", Boolean.valueOf(c1879t8S0.D()));
                        D(sbN, 2, "measurement_manager_disabled", Boolean.valueOf(c1879t8S0.E()));
                        z(2, sbN);
                        sbN.append("}\n");
                    }
                }
                if (r10.V0()) {
                    C1812p8 c1812p8W0 = r10.W0();
                    z(2, sbN);
                    sbN.append("ad_campaign_info {\n");
                    if (c1812p8W0.M()) {
                        D(sbN, 2, "deep_link_gclid", c1812p8W0.N());
                    }
                    if (c1812p8W0.O()) {
                        D(sbN, 2, "deep_link_gbraid", c1812p8W0.P());
                    }
                    if (c1812p8W0.Q()) {
                        D(sbN, 2, "deep_link_gad_source", c1812p8W0.R());
                    }
                    if (c1812p8W0.c0()) {
                        D(sbN, 2, "deep_link_url", c1812p8W0.d0());
                    }
                    if (c1812p8W0.S()) {
                        D(sbN, 2, "deep_link_session_millis", Long.valueOf(c1812p8W0.T()));
                    }
                    if (c1812p8W0.U()) {
                        D(sbN, 2, "market_referrer_gclid", c1812p8W0.V());
                    }
                    if (c1812p8W0.W()) {
                        D(sbN, 2, "market_referrer_gbraid", c1812p8W0.X());
                    }
                    if (c1812p8W0.Y()) {
                        D(sbN, 2, "market_referrer_gad_source", c1812p8W0.Z());
                    }
                    if (c1812p8W0.a0()) {
                        D(sbN, 2, "market_referrer_click_millis", Long.valueOf(c1812p8W0.b0()));
                    }
                    z(2, sbN);
                    sbN.append("}\n");
                }
                if (r10.a0()) {
                    D(sbN, 1, "batching_timestamp_millis", Long.valueOf(r10.b0()));
                }
                if (r10.X0()) {
                    C1610d9 c1610d9Z = r10.Z();
                    z(2, sbN);
                    sbN.append("sgtm_diagnostics {\n");
                    int iD = c1610d9Z.D();
                    if (iD == 1) {
                        str2 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (iD == 2) {
                        str2 = "GA_UPLOAD";
                    } else if (iD != 3) {
                        str2 = iD != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD";
                    } else {
                        str2 = "SDK_CLIENT_UPLOAD";
                    }
                    D(sbN, 2, "upload_type", str2);
                    D(sbN, 2, "client_upload_eligibility", c1610d9Z.y().name());
                    int iE = c1610d9Z.E();
                    if (iE == 1) {
                        str3 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (iE == 2) {
                        str3 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (iE == 3) {
                        str3 = "NOT_IN_ROLLOUT";
                    } else if (iE != 4) {
                        str3 = iE != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO";
                    } else {
                        str3 = "MISSING_SGTM_SETTINGS";
                    }
                    D(sbN, 2, "service_upload_eligibility", str3);
                    z(2, sbN);
                    sbN.append("}\n");
                }
                if (r10.c0()) {
                    B8 b8D0 = r10.d0();
                    z(2, sbN);
                    sbN.append("consent_info_extra {\n");
                    for (C1981z8 c1981z8 : b8D0.y()) {
                        z(3, sbN);
                        sbN.append("limited_data_modes {\n");
                        int iZ = c1981z8.z();
                        if (iZ == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (iZ == 2) {
                            str = "AD_STORAGE";
                        } else if (iZ != 3) {
                            str = iZ != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA";
                        } else {
                            str = "ANALYTICS_STORAGE";
                        }
                        D(sbN, 3, com.medallia.digital.mobilesdk.S0.f24292a, str);
                        int iA = c1981z8.A();
                        D(sbN, 3, "mode", iA != 1 ? iA != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        z(3, sbN);
                        sbN.append("}\n");
                    }
                    z(2, sbN);
                    sbN.append("}\n");
                }
                com.google.android.gms.internal.measurement.Y1<C1644f9> y1C2 = r10.c2();
                F2 f10 = c1178s3.f7584j;
                if (y1C2 != null) {
                    for (C1644f9 c1644f9 : y1C2) {
                        if (c1644f9 != null) {
                            z(2, sbN);
                            sbN.append("user_property {\n");
                            D(sbN, 2, "set_timestamp_millis", c1644f9.y() ? Long.valueOf(c1644f9.z()) : null);
                            D(sbN, 2, Constants.NAME, f10.c(c1644f9.A()));
                            D(sbN, 2, "string_value", c1644f9.C());
                            D(sbN, 2, "int_value", c1644f9.D() ? Long.valueOf(c1644f9.E()) : null);
                            D(sbN, 2, "double_value", c1644f9.F() ? Double.valueOf(c1644f9.G()) : null);
                            z(2, sbN);
                            sbN.append("}\n");
                        }
                    }
                }
                com.google.android.gms.internal.measurement.Y1<C1913v8> y1Q = r10.Q();
                if (y1Q != null) {
                    for (C1913v8 c1913v8 : y1Q) {
                        if (c1913v8 != null) {
                            z(2, sbN);
                            sbN.append("audience_membership {\n");
                            if (c1913v8.y()) {
                                D(sbN, 2, "audience_id", Integer.valueOf(c1913v8.z()));
                            }
                            if (c1913v8.D()) {
                                D(sbN, 2, "new_audience", Boolean.valueOf(c1913v8.E()));
                            }
                            C(sbN, "current_data", c1913v8.A());
                            if (c1913v8.B()) {
                                C(sbN, "previous_data", c1913v8.C());
                            }
                            z(2, sbN);
                            sbN.append("}\n");
                        }
                    }
                }
                List<F8> listX1 = r10.X1();
                if (listX1 != null) {
                    for (F8 f11 : listX1) {
                        if (f11 != null) {
                            z(2, sbN);
                            sbN.append("event {\n");
                            D(sbN, 2, Constants.NAME, f10.a(f11.E()));
                            if (f11.F()) {
                                D(sbN, 2, "timestamp_millis", Long.valueOf(f11.G()));
                            }
                            if (f11.L()) {
                                D(sbN, 2, "corrected_timestamp_millis", Long.valueOf(f11.M()));
                            }
                            if (f11.H()) {
                                D(sbN, 2, "previous_timestamp_millis", Long.valueOf(f11.I()));
                            }
                            if (f11.J()) {
                                D(sbN, 2, "count", Integer.valueOf(f11.K()));
                            }
                            if (f11.C() != 0) {
                                x(sbN, 2, (com.google.android.gms.internal.measurement.Y1) f11.B());
                            }
                            z(2, sbN);
                            sbN.append("}\n");
                        }
                    }
                }
                z(1, sbN);
                sbN.append("}\n");
            }
        }
        sbN.append("} // End-of-batch\n");
        return sbN.toString();
    }

    public final String K(G7 g10) {
        StringBuilder sbN = android.support.v4.media.session.c.n("\nproperty_filter {\n");
        if (g10.y()) {
            D(sbN, 0, "filter_id", Integer.valueOf(g10.z()));
        }
        D(sbN, 0, "property_name", this.f7124a.f7584j.c(g10.A()));
        String strA = A(g10.C(), g10.D(), g10.F());
        if (!strA.isEmpty()) {
            D(sbN, 0, "filter_type", strA);
        }
        y(sbN, 1, g10.B());
        sbN.append("}\n");
        return sbN.toString();
    }

    public final Parcelable L(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (s5.b.a unused) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Failed to load parcelable from buffer");
        } finally {
            parcelObtain.recycle();
        }
        return parcelable;
    }

    public final List P(com.google.android.gms.internal.measurement.X1 x10, List list) {
        int i10;
        ArrayList arrayList = new ArrayList(x10);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            C1178s3 c1178s3 = this.f7124a;
            if (iIntValue < 0) {
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6998i.b(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue2 = num.intValue() / 64;
                if (iIntValue2 >= arrayList.size()) {
                    N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f6998i.c(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(iIntValue2, Long.valueOf(((Long) arrayList.get(iIntValue2)).longValue() & (~(1 << (num.intValue() % 64)))));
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

    public final boolean Q(long j10, long j11) {
        if (j10 == 0 || j11 <= 0) {
            return true;
        }
        this.f7124a.f7585k.getClass();
        return Math.abs(System.currentTimeMillis() - j10) > j11;
    }

    public final long R(byte[] bArr) {
        C3247p.h(bArr);
        C1178s3 c1178s3 = this.f7124a;
        z6 z6Var = c1178s3.f7583i;
        C1178s3.k(z6Var);
        z6Var.g();
        MessageDigest messageDigestB = z6.B();
        if (messageDigestB != null) {
            return z6.C(messageDigestB.digest(bArr));
        }
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f6995f.a("Failed to get MD5");
        return 0L;
    }

    public final byte[] S(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(e10, "Failed to gzip content");
            throw e10;
        }
    }

    @Override // S5.Z5
    public final void k() {
    }

    public final void p(Map map) {
        long epochMilli;
        C1178s3 c1178s3 = this.f7124a;
        String strV = v("Date", map);
        if (TextUtils.isEmpty(strV)) {
            return;
        }
        try {
            epochMilli = ZonedDateTime.parse(strV, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli();
        } catch (DateTimeParseException unused) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(strV, "Unable to parse header time, time");
            epochMilli = 0;
        }
        if (epochMilli > 0) {
            c1178s3.f7585k.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            g();
            if (this.f7639e == 0) {
                this.f7638d = jElapsedRealtime;
                this.f7639e = epochMilli;
            }
        }
    }

    public final long q(long j10) {
        g();
        long j11 = this.f7639e;
        if (j11 == 0 || j10 == 0) {
            return 0L;
        }
        return (j11 - this.f7638d) + j10;
    }

    public final void r(long j10, String str) {
        g();
        C1178s3 c1178s3 = this.f7124a;
        p6 p6Var = this.f7088b;
        if (j10 == 0) {
            if (c1178s3.f7578d.q(null, C1198v2.f7699S0)) {
                p6Var.f7515k.b(1, str, "gct_zero_elapsed", null);
                return;
            }
            com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
            p6.V(g10);
            g10.R(str, "gct_zero_elapsed", "", 1L, 0L);
            return;
        }
        if (this.f7639e == 0) {
            if (c1178s3.f7578d.q(null, C1198v2.f7699S0)) {
                p6Var.f7515k.b(1, str, "gct_zero_reference", null);
                return;
            }
            com.google.android.gms.internal.measurement.G6 g11 = p6Var.f7507c;
            p6.V(g11);
            g11.R(str, "gct_zero_reference", "", 1L, 0L);
        }
    }

    public final void x(StringBuilder sb2, int i10, com.google.android.gms.internal.measurement.Y1 y10) {
        if (y10 == null) {
            return;
        }
        int i11 = i10 + 1;
        Iterator<E> it = y10.iterator();
        while (it.hasNext()) {
            J8 j10 = (J8) it.next();
            if (j10 != null) {
                z(i11, sb2);
                sb2.append("param {\n");
                D(sb2, i11, Constants.NAME, j10.y() ? this.f7124a.f7584j.b(j10.z()) : null);
                D(sb2, i11, "string_value", j10.A() ? j10.B() : null);
                D(sb2, i11, "int_value", j10.C() ? Long.valueOf(j10.D()) : null);
                D(sb2, i11, "double_value", j10.G() ? Double.valueOf(j10.H()) : null);
                if (j10.J() > 0) {
                    x(sb2, i11, (com.google.android.gms.internal.measurement.Y1) j10.I());
                }
                z(i11, sb2);
                sb2.append("}\n");
            }
        }
    }

    public final void y(StringBuilder sb2, int i10, B7 b10) {
        String str;
        if (b10 == null) {
            return;
        }
        z(i10, sb2);
        sb2.append("filter {\n");
        if (b10.C()) {
            D(sb2, i10, "complement", Boolean.valueOf(b10.D()));
        }
        if (b10.E()) {
            D(sb2, i10, "param_name", this.f7124a.f7584j.b(b10.F()));
        }
        if (b10.y()) {
            int i11 = i10 + 1;
            J7 j7Z = b10.z();
            if (j7Z != null) {
                z(i11, sb2);
                sb2.append("string_filter {\n");
                if (j7Z.y()) {
                    switch (j7Z.H()) {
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
                    D(sb2, i11, "match_type", str);
                }
                if (j7Z.z()) {
                    D(sb2, i11, "expression", j7Z.A());
                }
                if (j7Z.B()) {
                    D(sb2, i11, "case_sensitive", Boolean.valueOf(j7Z.C()));
                }
                if (j7Z.E() > 0) {
                    z(i10 + 2, sb2);
                    sb2.append("expression_list {\n");
                    for (String str2 : j7Z.D()) {
                        z(i10 + 3, sb2);
                        sb2.append(str2);
                        sb2.append('\n');
                    }
                    sb2.append("}\n");
                }
                z(i11, sb2);
                sb2.append("}\n");
            }
        }
        if (b10.A()) {
            E(sb2, i10 + 1, "number_filter", b10.B());
        }
        z(i10, sb2);
        sb2.append("}\n");
    }
}
