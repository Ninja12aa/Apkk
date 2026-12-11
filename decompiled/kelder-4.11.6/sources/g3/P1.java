package g3;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.internal.measurement.A4;
import com.google.android.gms.internal.measurement.AbstractC0843h0;
import com.google.android.gms.internal.measurement.B4;
import com.google.android.gms.internal.measurement.C0782b;
import com.google.android.gms.internal.measurement.C0783b0;
import com.google.android.gms.internal.measurement.C0887l4;
import com.google.android.gms.internal.measurement.C0916o4;
import com.google.android.gms.internal.measurement.C0934q4;
import com.google.android.gms.internal.measurement.C0960t4;
import com.google.android.gms.internal.measurement.C0969u4;
import com.google.android.gms.internal.measurement.C0987w4;
import com.google.android.gms.internal.measurement.C0996x4;
import com.google.android.gms.internal.measurement.C1001y0;
import com.google.android.gms.internal.measurement.C1005y4;
import com.google.android.gms.internal.measurement.E4;
import com.google.android.gms.internal.measurement.F4;
import com.google.android.gms.internal.measurement.G4;
import com.google.android.gms.internal.measurement.InterfaceC0947s0;
import com.google.android.gms.internal.measurement.InterfaceC0956t0;
import com.google.android.gms.internal.measurement.J4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.N4;
import com.google.android.gms.internal.measurement.O3;
import com.google.android.gms.internal.measurement.O4;
import com.google.android.gms.internal.measurement.P4;
import com.google.android.gms.internal.measurement.Q3;
import com.google.android.gms.internal.measurement.S3;
import com.google.android.gms.internal.measurement.T3;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
public final class P1 extends G1 {

    /* renamed from: V, reason: collision with root package name */
    public long f9285V;

    /* renamed from: W, reason: collision with root package name */
    public long f9286W;

    public static C1406u G(C0782b c0782b) {
        Object obj;
        Bundle H5 = H(c0782b.f7247c, true);
        String obj2 = (!H5.containsKey("_o") || (obj = H5.get("_o")) == null) ? "app" : obj.toString();
        String g2 = D0.g(c0782b.f7245a, D0.f9032a, D0.f9037f);
        if (g2 == null) {
            g2 = c0782b.f7245a;
        }
        return new C1406u(g2, new C1403t(H5), obj2, c0782b.f7246b, 0L);
    }

    public static Bundle H(Map map, boolean z2) {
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
            } else if (z2) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList2.add(H((Map) arrayList.get(i5), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void K(C0996x4 c0996x4, String str, Long l6) {
        List k6 = c0996x4.k();
        int i5 = 0;
        while (true) {
            if (i5 >= k6.size()) {
                i5 = -1;
                break;
            } else if (str.equals(((B4) k6.get(i5)).u())) {
                break;
            } else {
                i5++;
            }
        }
        A4 F5 = B4.F();
        F5.k(str);
        F5.m(l6.longValue());
        if (i5 < 0) {
            c0996x4.o(F5);
        } else {
            c0996x4.e();
            ((C1005y4) c0996x4.f7348T).K(i5, (B4) F5.h());
        }
    }

    public static final Bundle L(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            B4 b4 = (B4) it.next();
            String u3 = b4.u();
            if (b4.B()) {
                bundle.putDouble(u3, b4.C());
            } else if (b4.z()) {
                bundle.putFloat(u3, b4.A());
            } else if (b4.v()) {
                bundle.putString(u3, b4.w());
            } else if (b4.x()) {
                bundle.putLong(u3, b4.y());
            }
        }
        return bundle;
    }

    public static final B4 M(C1005y4 c1005y4, String str) {
        for (B4 b4 : c1005y4.v()) {
            if (b4.u().equals(str)) {
                return b4;
            }
        }
        return null;
    }

    public static final String N(Map map, String str) {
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

    public static final Serializable O(C1005y4 c1005y4, String str) {
        B4 M5 = M(c1005y4, str);
        if (M5 == null) {
            return null;
        }
        return U(M5);
    }

    public static final void R(int i5, StringBuilder sb) {
        for (int i6 = 0; i6 < i5; i6++) {
            sb.append("  ");
        }
    }

    public static final void S(Uri.Builder builder, String str, String str2, HashSet hashSet) {
        if (hashSet.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static final String T(boolean z2, boolean z6, boolean z7) {
        StringBuilder sb = new StringBuilder();
        if (z2) {
            sb.append("Dynamic ");
        }
        if (z6) {
            sb.append("Sequence ");
        }
        if (z7) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable U(B4 b4) {
        if (b4.v()) {
            return b4.w();
        }
        if (b4.x()) {
            return Long.valueOf(b4.y());
        }
        if (b4.B()) {
            return Double.valueOf(b4.C());
        }
        if (b4.E() > 0) {
            return p0(b4.D());
        }
        return null;
    }

    public static final void V(Uri.Builder builder, String[] strArr, Bundle bundle, HashSet hashSet) {
        for (String str : strArr) {
            String[] split = str.split(",");
            String str2 = split[0];
            String str3 = split[split.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                S(builder, str3, string, hashSet);
            }
        }
    }

    public static final void W(StringBuilder sb, String str, J4 j42) {
        if (j42 == null) {
            return;
        }
        R(3, sb);
        sb.append(str);
        sb.append(" {\n");
        if (j42.w() != 0) {
            R(4, sb);
            sb.append("results: ");
            int i5 = 0;
            for (Long l6 : j42.v()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(l6);
                i5 = i6;
            }
            sb.append('\n');
        }
        if (j42.u() != 0) {
            R(4, sb);
            sb.append("status: ");
            int i7 = 0;
            for (Long l7 : j42.t()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(l7);
                i7 = i8;
            }
            sb.append('\n');
        }
        if (j42.y() != 0) {
            R(4, sb);
            sb.append("dynamic_filter_timestamps: {");
            int i9 = 0;
            for (C0987w4 c0987w4 : j42.x()) {
                int i10 = i9 + 1;
                if (i9 != 0) {
                    sb.append(", ");
                }
                sb.append(c0987w4.t() ? Integer.valueOf(c0987w4.u()) : null);
                sb.append(":");
                sb.append(c0987w4.v() ? Long.valueOf(c0987w4.w()) : null);
                i9 = i10;
            }
            sb.append("}\n");
        }
        if (j42.A() != 0) {
            R(4, sb);
            sb.append("sequence_filter_timestamps: {");
            int i11 = 0;
            for (L4 l42 : j42.z()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb.append(", ");
                }
                sb.append(l42.t() ? Integer.valueOf(l42.u()) : null);
                sb.append(": [");
                Iterator it = l42.v().iterator();
                int i13 = 0;
                while (it.hasNext()) {
                    long longValue = ((Long) it.next()).longValue();
                    int i14 = i13 + 1;
                    if (i13 != 0) {
                        sb.append(", ");
                    }
                    sb.append(longValue);
                    i13 = i14;
                }
                sb.append("]");
                i11 = i12;
            }
            sb.append("}\n");
        }
        R(3, sb);
        sb.append("}\n");
    }

    public static final void X(StringBuilder sb, int i5, String str, Object obj) {
        if (obj == null) {
            return;
        }
        R(i5 + 1, sb);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static final void Y(StringBuilder sb, int i5, String str, Q3 q32) {
        if (q32 == null) {
            return;
        }
        R(i5, sb);
        sb.append(str);
        sb.append(" {\n");
        if (q32.t()) {
            int D5 = q32.D();
            X(sb, i5, "comparison_type", D5 != 1 ? D5 != 2 ? D5 != 3 ? D5 != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (q32.u()) {
            X(sb, i5, "match_as_float", Boolean.valueOf(q32.v()));
        }
        if (q32.w()) {
            X(sb, i5, "comparison_value", q32.x());
        }
        if (q32.y()) {
            X(sb, i5, "min_comparison_value", q32.z());
        }
        if (q32.A()) {
            X(sb, i5, "max_comparison_value", q32.B());
        }
        R(i5, sb);
        sb.append("}\n");
    }

    public static boolean g0(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean h0(InterfaceC0947s0 interfaceC0947s0, int i5) {
        if (i5 < ((C1001y0) interfaceC0947s0).f7673U * 64) {
            return ((1 << (i5 % 64)) & ((Long) ((C1001y0) interfaceC0947s0).get(i5 / 64)).longValue()) != 0;
        }
        return false;
    }

    public static ArrayList i0(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i5 = 0; i5 < length; i5++) {
            long j = 0;
            for (int i6 = 0; i6 < 64; i6++) {
                int i7 = (i5 * 64) + i6;
                if (i7 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i7)) {
                    j |= 1 << i6;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static AbstractC0843h0 n0(AbstractC0843h0 abstractC0843h0, byte[] bArr) {
        C0783b0 a3 = C0783b0.a();
        if (a3 != null) {
            abstractC0843h0.getClass();
            abstractC0843h0.j(bArr, bArr.length, a3);
            return abstractC0843h0;
        }
        abstractC0843h0.getClass();
        int length = bArr.length;
        int i5 = com.google.android.gms.internal.measurement.O.f7054a;
        abstractC0843h0.j(bArr, length, C0783b0.f7249b);
        return abstractC0843h0;
    }

    public static int o0(F4 f42, String str) {
        for (int i5 = 0; i5 < ((G4) f42.f7348T).a2(); i5++) {
            if (str.equals(((G4) f42.f7348T).b2(i5).v())) {
                return i5;
            }
        }
        return -1;
    }

    public static Bundle[] p0(InterfaceC0956t0 interfaceC0956t0) {
        ArrayList arrayList = new ArrayList();
        Iterator it = interfaceC0956t0.iterator();
        while (it.hasNext()) {
            B4 b4 = (B4) it.next();
            if (b4 != null) {
                Bundle bundle = new Bundle();
                for (B4 b42 : b4.D()) {
                    if (b42.v()) {
                        bundle.putString(b42.u(), b42.w());
                    } else if (b42.x()) {
                        bundle.putLong(b42.u(), b42.y());
                    } else if (b42.B()) {
                        bundle.putDouble(b42.u(), b42.C());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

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
    
        r5.add(q0((android.os.Bundle) r8, false));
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
    
        r5.add(q0((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if ((r3 instanceof android.os.Bundle) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        r5.add(q0((android.os.Bundle) r3, false));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap q0(android.os.Bundle r10, boolean r11) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r1 = r10.keySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r10.get(r2)
            boolean r4 = r3 instanceof android.os.Parcelable[]
            if (r4 != 0) goto L30
            boolean r5 = r3 instanceof java.util.ArrayList
            if (r5 != 0) goto L30
            boolean r5 = r3 instanceof android.os.Bundle
            if (r5 == 0) goto L2a
            goto L30
        L2a:
            if (r3 == 0) goto Ld
            r0.put(r2, r3)
            goto Ld
        L30:
            if (r11 == 0) goto Ld
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            if (r4 == 0) goto L52
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            int r4 = r3.length
            r7 = r6
        L3e:
            if (r7 >= r4) goto L80
            r8 = r3[r7]
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L4f
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.HashMap r8 = q0(r8, r6)
            r5.add(r8)
        L4f:
            int r7 = r7 + 1
            goto L3e
        L52:
            boolean r4 = r3 instanceof java.util.ArrayList
            if (r4 == 0) goto L73
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r3.size()
            r7 = r6
        L5d:
            if (r7 >= r4) goto L80
            java.lang.Object r8 = r3.get(r7)
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L70
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.HashMap r8 = q0(r8, r6)
            r5.add(r8)
        L70:
            int r7 = r7 + 1
            goto L5d
        L73:
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L80
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.HashMap r3 = q0(r3, r6)
            r5.add(r3)
        L80:
            r0.put(r2, r5)
            goto Ld
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.P1.q0(android.os.Bundle, boolean):java.util.HashMap");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I(java.util.Map r10) {
        /*
            r9 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L50
            java.lang.String r2 = "Date"
            java.lang.String r10 = N(r10, r2)
            boolean r2 = android.text.TextUtils.isEmpty(r10)
            if (r2 != 0) goto L50
            java.lang.Object r2 = r9.f2277S
            g3.q0 r2 = (g3.C1396q0) r2
            r3 = 0
            if (r0 < r1) goto L35
            java.time.format.DateTimeFormatter r0 = java.time.format.DateTimeFormatter.RFC_1123_DATE_TIME     // Catch: java.time.format.DateTimeParseException -> L29
            java.time.ZonedDateTime r0 = java.time.ZonedDateTime.parse(r10, r0)     // Catch: java.time.format.DateTimeParseException -> L29
            java.time.Instant r0 = r0.toInstant()     // Catch: java.time.format.DateTimeParseException -> L29
            long r0 = r0.toEpochMilli()     // Catch: java.time.format.DateTimeParseException -> L29
            goto L36
        L29:
            g3.X r0 = r2.f9713X
            g3.C1396q0.i(r0)
            java.lang.String r1 = "Unable to parse header time, time"
            g3.V r0 = r0.f9398a0
            r0.b(r10, r1)
        L35:
            r0 = r3
        L36:
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 <= 0) goto L50
            L2.c r10 = r2.f9718c0
            r10.getClass()
            long r5 = android.os.SystemClock.elapsedRealtime()
            r9.C()
            long r7 = r9.f9286W
            int r10 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r10 != 0) goto L50
            r9.f9285V = r5
            r9.f9286W = r0
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.P1.I(java.util.Map):void");
    }

    public final long J(long j) {
        C();
        long j6 = this.f9286W;
        if (j6 == 0 || j == 0) {
            return 0L;
        }
        return (j6 - this.f9285V) + j;
    }

    public final void P(StringBuilder sb, int i5, InterfaceC0956t0 interfaceC0956t0) {
        if (interfaceC0956t0 == null) {
            return;
        }
        int i6 = i5 + 1;
        Iterator it = interfaceC0956t0.iterator();
        while (it.hasNext()) {
            B4 b4 = (B4) it.next();
            if (b4 != null) {
                R(i6, sb);
                sb.append("param {\n");
                X(sb, i6, Constants.NAME, b4.t() ? ((C1396q0) this.f2277S).f9717b0.b(b4.u()) : null);
                X(sb, i6, "string_value", b4.v() ? b4.w() : null);
                X(sb, i6, "int_value", b4.x() ? Long.valueOf(b4.y()) : null);
                X(sb, i6, "double_value", b4.B() ? Double.valueOf(b4.C()) : null);
                if (b4.E() > 0) {
                    P(sb, i6, b4.D());
                }
                R(i6, sb);
                sb.append("}\n");
            }
        }
    }

    public final void Q(StringBuilder sb, int i5, O3 o32) {
        String str;
        if (o32 == null) {
            return;
        }
        R(i5, sb);
        sb.append("filter {\n");
        if (o32.x()) {
            X(sb, i5, "complement", Boolean.valueOf(o32.y()));
        }
        if (o32.z()) {
            X(sb, i5, "param_name", ((C1396q0) this.f2277S).f9717b0.b(o32.A()));
        }
        if (o32.t()) {
            int i6 = i5 + 1;
            T3 u3 = o32.u();
            if (u3 != null) {
                R(i6, sb);
                sb.append("string_filter {\n");
                if (u3.t()) {
                    switch (u3.B()) {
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
                    X(sb, i6, "match_type", str);
                }
                if (u3.u()) {
                    X(sb, i6, "expression", u3.v());
                }
                if (u3.w()) {
                    X(sb, i6, "case_sensitive", Boolean.valueOf(u3.x()));
                }
                if (u3.z() > 0) {
                    R(i5 + 2, sb);
                    sb.append("expression_list {\n");
                    for (String str2 : u3.y()) {
                        R(i5 + 3, sb);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                R(i6, sb);
                sb.append("}\n");
            }
        }
        if (o32.v()) {
            Y(sb, i5 + 1, "number_filter", o32.w());
        }
        R(i5, sb);
        sb.append("}\n");
    }

    public final void Z(O4 o42, Object obj) {
        F2.C.h(obj);
        o42.e();
        ((P4) o42.f7348T).I();
        o42.e();
        ((P4) o42.f7348T).K();
        o42.e();
        ((P4) o42.f7348T).M();
        if (obj instanceof String) {
            o42.e();
            ((P4) o42.f7348T).H((String) obj);
        } else if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            o42.e();
            ((P4) o42.f7348T).J(longValue);
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            o42.e();
            ((P4) o42.f7348T).L(doubleValue);
        } else {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    public final void a0(A4 a42, Object obj) {
        a42.e();
        ((B4) a42.f7348T).I();
        a42.e();
        ((B4) a42.f7348T).K();
        a42.e();
        ((B4) a42.f7348T).M();
        a42.e();
        ((B4) a42.f7348T).P();
        if (obj instanceof String) {
            a42.l((String) obj);
            return;
        }
        if (obj instanceof Long) {
            a42.m(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            a42.e();
            ((B4) a42.f7348T).L(doubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                A4 F5 = B4.F();
                for (String str : bundle.keySet()) {
                    A4 F6 = B4.F();
                    F6.k(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        F6.m(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        F6.l((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double doubleValue2 = ((Double) obj2).doubleValue();
                        F6.e();
                        ((B4) F6.f7348T).L(doubleValue2);
                    }
                    F5.e();
                    ((B4) F5.f7348T).N((B4) F6.h());
                }
                if (((B4) F5.f7348T).E() > 0) {
                    arrayList.add((B4) F5.h());
                }
            }
        }
        a42.e();
        ((B4) a42.f7348T).O(arrayList);
    }

    public final A1 b0(String str, F4 f42, C0996x4 c0996x4, String str2) {
        int indexOf;
        com.google.android.gms.internal.measurement.U1.a();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (!c1396q0.f9711V.N(str, G.f9088O0)) {
            return null;
        }
        c1396q0.f9718c0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        F f6 = G.f9155t0;
        C1365g c1365g = c1396q0.f9711V;
        HashSet hashSet = new HashSet(Arrays.asList(c1365g.J(str, f6).split(",")));
        N1 n12 = this.f9019T;
        I1 i12 = n12.f9227b0;
        C1378k0 c1378k0 = i12.f9019T.f9218S;
        N1.T(c1378k0);
        String P5 = c1378k0.P(str);
        Uri.Builder builder = new Uri.Builder();
        C1396q0 c1396q02 = (C1396q0) i12.f2277S;
        builder.scheme(c1396q02.f9711V.J(str, G.m0));
        boolean isEmpty = TextUtils.isEmpty(P5);
        C1365g c1365g2 = c1396q02.f9711V;
        if (isEmpty) {
            builder.authority(c1365g2.J(str, G.f9145n0));
        } else {
            String J5 = c1365g2.J(str, G.f9145n0);
            StringBuilder sb = new StringBuilder(String.valueOf(P5).length() + 1 + String.valueOf(J5).length());
            sb.append(P5);
            sb.append(".");
            sb.append(J5);
            builder.authority(sb.toString());
        }
        builder.path(c1365g2.J(str, G.f9147o0));
        S(builder, "gmp_app_id", ((G4) f42.f7348T).I(), hashSet);
        c1365g.I();
        S(builder, "gmp_version", String.valueOf(161000L), hashSet);
        String C4 = ((G4) f42.f7348T).C();
        F f7 = G.f9094R0;
        boolean N5 = c1365g.N(str, f7);
        C1378k0 c1378k02 = n12.f9218S;
        if (N5) {
            N1.T(c1378k02);
            if (c1378k02.W(str)) {
                C4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
        }
        S(builder, "app_instance_id", C4, hashSet);
        S(builder, "rdid", ((G4) f42.f7348T).z(), hashSet);
        S(builder, "bundle_id", f42.r(), hashSet);
        String q2 = c0996x4.q();
        String g2 = D0.g(q2, D0.f9037f, D0.f9032a);
        if (true != TextUtils.isEmpty(g2)) {
            q2 = g2;
        }
        S(builder, "app_event_name", q2, hashSet);
        S(builder, "app_version", String.valueOf(((G4) f42.f7348T).O()), hashSet);
        String n22 = ((G4) f42.f7348T).n2();
        if (c1365g.N(str, f7)) {
            N1.T(c1378k02);
            if (c1378k02.V(str) && !TextUtils.isEmpty(n22) && (indexOf = n22.indexOf(".")) != -1) {
                n22 = n22.substring(0, indexOf);
            }
        }
        S(builder, "os_version", n22, hashSet);
        S(builder, io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, String.valueOf(c0996x4.s()), hashSet);
        boolean B6 = ((G4) f42.f7348T).B();
        String str3 = AppEventsConstants.EVENT_PARAM_VALUE_YES;
        if (B6) {
            S(builder, "lat", AppEventsConstants.EVENT_PARAM_VALUE_YES, hashSet);
        }
        S(builder, "privacy_sandbox_version", String.valueOf(((G4) f42.f7348T).K0()), hashSet);
        S(builder, "trigger_uri_source", AppEventsConstants.EVENT_PARAM_VALUE_YES, hashSet);
        S(builder, "trigger_uri_timestamp", String.valueOf(currentTimeMillis), hashSet);
        S(builder, "request_uuid", str2, hashSet);
        List<B4> k6 = c0996x4.k();
        Bundle bundle = new Bundle();
        for (B4 b4 : k6) {
            String u3 = b4.u();
            if (b4.B()) {
                bundle.putString(u3, String.valueOf(b4.C()));
            } else if (b4.z()) {
                bundle.putString(u3, String.valueOf(b4.A()));
            } else if (b4.v()) {
                bundle.putString(u3, b4.w());
            } else if (b4.x()) {
                bundle.putString(u3, String.valueOf(b4.y()));
            }
        }
        V(builder, c1365g.J(str, G.f9153s0).split("\\|"), bundle, hashSet);
        List<P4> unmodifiableList = Collections.unmodifiableList(((G4) f42.f7348T).Z1());
        Bundle bundle2 = new Bundle();
        for (P4 p42 : unmodifiableList) {
            String v3 = p42.v();
            if (p42.C()) {
                bundle2.putString(v3, String.valueOf(p42.D()));
            } else if (p42.A()) {
                bundle2.putString(v3, String.valueOf(p42.B()));
            } else if (p42.w()) {
                bundle2.putString(v3, p42.x());
            } else if (p42.y()) {
                bundle2.putString(v3, String.valueOf(p42.z()));
            }
        }
        V(builder, c1365g.J(str, G.f9151r0).split("\\|"), bundle2, hashSet);
        if (true != ((G4) f42.f7348T).H0()) {
            str3 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        S(builder, "dma", str3, hashSet);
        if (!((G4) f42.f7348T).J0().isEmpty()) {
            S(builder, "dma_cps", ((G4) f42.f7348T).J0(), hashSet);
        }
        if (((G4) f42.f7348T).P0()) {
            C0887l4 Q02 = ((G4) f42.f7348T).Q0();
            if (!Q02.H().isEmpty()) {
                S(builder, "dl_gclid", Q02.H(), hashSet);
            }
            if (!Q02.J().isEmpty()) {
                S(builder, "dl_gbraid", Q02.J(), hashSet);
            }
            if (!Q02.L().isEmpty()) {
                S(builder, "dl_gs", Q02.L(), hashSet);
            }
            if (Q02.N() > 0) {
                S(builder, "dl_ss_ts", String.valueOf(Q02.N()), hashSet);
            }
            if (!Q02.P().isEmpty()) {
                S(builder, "mr_gclid", Q02.P(), hashSet);
            }
            if (!Q02.R().isEmpty()) {
                S(builder, "mr_gbraid", Q02.R(), hashSet);
            }
            if (!Q02.T().isEmpty()) {
                S(builder, "mr_gs", Q02.T(), hashSet);
            }
            if (Q02.V() > 0) {
                S(builder, "mr_click_ts", String.valueOf(Q02.V()), hashSet);
            }
        }
        return new A1(currentTimeMillis, builder.build().toString(), 1);
    }

    public final C1005y4 c0(C1395q c1395q) {
        C0996x4 J5 = C1005y4.J();
        J5.e();
        ((C1005y4) J5.f7348T).R(c1395q.f9705f);
        J5.e();
        ((C1005y4) J5.f7348T).t(c1395q.f9704e);
        C1403t c1403t = c1395q.f9706g;
        Objects.requireNonNull(c1403t);
        Bundle bundle = c1403t.f9763S;
        for (String str : bundle.keySet()) {
            A4 F5 = B4.F();
            F5.k(str);
            Object obj = bundle.get(str);
            F2.C.h(obj);
            a0(F5, obj);
            J5.o(F5);
        }
        String str2 = c1395q.f9702c;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            A4 F6 = B4.F();
            F6.k("_o");
            F6.l(str2);
            J5.n((B4) F6.h());
        }
        return (C1005y4) J5.h();
    }

    public final String d0(E4 e42) {
        C0916o4 M02;
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (e42.y()) {
            X(sb, 0, "upload_subdomain", e42.z());
        }
        if (e42.w()) {
            X(sb, 0, "sgtm_join_id", e42.x());
        }
        for (G4 g42 : e42.t()) {
            if (g42 != null) {
                R(1, sb);
                sb.append("bundle {\n");
                if (g42.T()) {
                    X(sb, 1, "protocol_version", Integer.valueOf(g42.T0()));
                }
                C1396q0 c1396q0 = (C1396q0) this.f2277S;
                if (c1396q0.f9711V.N(g42.t(), G.f9084M0) && g42.z0()) {
                    X(sb, 1, "session_stitching_token", g42.A0());
                }
                X(sb, 1, "platform", g42.m2());
                if (g42.v()) {
                    X(sb, 1, "gmp_version", Long.valueOf(g42.w()));
                }
                if (g42.x()) {
                    X(sb, 1, "uploading_gmp_version", Long.valueOf(g42.y()));
                }
                if (g42.v0()) {
                    X(sb, 1, "dynamite_version", Long.valueOf(g42.w0()));
                }
                if (g42.P()) {
                    X(sb, 1, "config_version", Long.valueOf(g42.Q()));
                }
                X(sb, 1, "gmp_app_id", g42.I());
                X(sb, 1, "app_id", g42.t());
                X(sb, 1, "app_version", g42.u());
                if (g42.N()) {
                    X(sb, 1, "app_version_major", Integer.valueOf(g42.O()));
                }
                X(sb, 1, "firebase_instance_id", g42.M());
                if (g42.D()) {
                    X(sb, 1, "dev_cert_hash", Long.valueOf(g42.E()));
                }
                X(sb, 1, "app_store", g42.s2());
                if (g42.c2()) {
                    X(sb, 1, "upload_timestamp_millis", Long.valueOf(g42.d2()));
                }
                if (g42.e2()) {
                    X(sb, 1, "start_timestamp_millis", Long.valueOf(g42.f2()));
                }
                if (g42.g2()) {
                    X(sb, 1, "end_timestamp_millis", Long.valueOf(g42.h2()));
                }
                if (g42.i2()) {
                    X(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(g42.j2()));
                }
                if (g42.k2()) {
                    X(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(g42.l2()));
                }
                X(sb, 1, "app_instance_id", g42.C());
                X(sb, 1, "resettable_device_id", g42.z());
                X(sb, 1, "ds_id", g42.S());
                if (g42.A()) {
                    X(sb, 1, "limited_ad_tracking", Boolean.valueOf(g42.B()));
                }
                X(sb, 1, "os_version", g42.n2());
                X(sb, 1, "device_model", g42.o2());
                X(sb, 1, "user_default_language", g42.p2());
                if (g42.q2()) {
                    X(sb, 1, "time_zone_offset_minutes", Integer.valueOf(g42.r2()));
                }
                if (g42.F()) {
                    X(sb, 1, "bundle_sequential_index", Integer.valueOf(g42.G()));
                }
                if (g42.N0()) {
                    X(sb, 1, "delivery_index", Integer.valueOf(g42.O0()));
                }
                if (g42.J()) {
                    X(sb, 1, "service_upload", Boolean.valueOf(g42.K()));
                }
                X(sb, 1, "health_monitor", g42.H());
                if (g42.t0()) {
                    X(sb, 1, "retry_counter", Integer.valueOf(g42.u0()));
                }
                if (g42.x0()) {
                    X(sb, 1, "consent_signals", g42.y0());
                }
                if (g42.G0()) {
                    X(sb, 1, "is_dma_region", Boolean.valueOf(g42.H0()));
                }
                if (g42.I0()) {
                    X(sb, 1, "core_platform_services", g42.J0());
                }
                if (g42.E0()) {
                    X(sb, 1, "consent_diagnostics", g42.F0());
                }
                if (g42.B0()) {
                    X(sb, 1, "target_os_version", Long.valueOf(g42.C0()));
                }
                com.google.android.gms.internal.measurement.U1.a();
                String t3 = g42.t();
                F f6 = G.f9088O0;
                C1365g c1365g = c1396q0.f9711V;
                if (c1365g.N(t3, f6)) {
                    X(sb, 1, "ad_services_version", Integer.valueOf(g42.K0()));
                    if (g42.L0() && (M02 = g42.M0()) != null) {
                        R(2, sb);
                        sb.append("attribution_eligibility_status {\n");
                        X(sb, 2, "eligible", Boolean.valueOf(M02.t()));
                        X(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(M02.u()));
                        X(sb, 2, "pre_r", Boolean.valueOf(M02.v()));
                        X(sb, 2, "r_extensions_too_old", Boolean.valueOf(M02.w()));
                        X(sb, 2, "adservices_extension_too_old", Boolean.valueOf(M02.x()));
                        X(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(M02.y()));
                        X(sb, 2, "measurement_manager_disabled", Boolean.valueOf(M02.z()));
                        R(2, sb);
                        sb.append("}\n");
                    }
                }
                if (g42.P0()) {
                    C0887l4 Q02 = g42.Q0();
                    R(2, sb);
                    sb.append("ad_campaign_info {\n");
                    if (Q02.G()) {
                        X(sb, 2, "deep_link_gclid", Q02.H());
                    }
                    if (Q02.I()) {
                        X(sb, 2, "deep_link_gbraid", Q02.J());
                    }
                    if (Q02.K()) {
                        X(sb, 2, "deep_link_gad_source", Q02.L());
                    }
                    if (Q02.W()) {
                        X(sb, 2, "deep_link_url", Q02.X());
                    }
                    if (Q02.M()) {
                        X(sb, 2, "deep_link_session_millis", Long.valueOf(Q02.N()));
                    }
                    if (Q02.O()) {
                        X(sb, 2, "market_referrer_gclid", Q02.P());
                    }
                    if (Q02.Q()) {
                        X(sb, 2, "market_referrer_gbraid", Q02.R());
                    }
                    if (Q02.S()) {
                        X(sb, 2, "market_referrer_gad_source", Q02.T());
                    }
                    if (Q02.U()) {
                        X(sb, 2, "market_referrer_click_millis", Long.valueOf(Q02.V()));
                    }
                    R(2, sb);
                    sb.append("}\n");
                }
                if (g42.U()) {
                    X(sb, 1, "batching_timestamp_millis", Long.valueOf(g42.V()));
                }
                if (g42.R0()) {
                    N4 S02 = g42.S0();
                    R(2, sb);
                    sb.append("sgtm_diagnostics {\n");
                    int x6 = S02.x();
                    X(sb, 2, "upload_type", x6 != 1 ? x6 != 2 ? x6 != 3 ? x6 != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD" : "SDK_CLIENT_UPLOAD" : "GA_UPLOAD" : "UPLOAD_TYPE_UNKNOWN");
                    X(sb, 2, "client_upload_eligibility", android.support.v4.media.session.a.w(S02.t()));
                    int y6 = S02.y();
                    X(sb, 2, "service_upload_eligibility", y6 != 1 ? y6 != 2 ? y6 != 3 ? y6 != 4 ? y6 != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO" : "MISSING_SGTM_SETTINGS" : "NOT_IN_ROLLOUT" : "SERVICE_UPLOAD_ELIGIBLE" : "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN");
                    R(2, sb);
                    sb.append("}\n");
                }
                if (g42.W()) {
                    C0969u4 X5 = g42.X();
                    R(2, sb);
                    sb.append("consent_info_extra {\n");
                    for (C0960t4 c0960t4 : X5.t()) {
                        R(3, sb);
                        sb.append("limited_data_modes {\n");
                        int u3 = c0960t4.u();
                        X(sb, 3, com.facebook.appevents.internal.Constants.GP_IAP_TYPE, u3 != 1 ? u3 != 2 ? u3 != 3 ? u3 != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA" : "ANALYTICS_STORAGE" : "AD_STORAGE" : "CONSENT_TYPE_UNSPECIFIED");
                        int v3 = c0960t4.v();
                        X(sb, 3, "mode", v3 != 1 ? v3 != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        R(3, sb);
                        sb.append("}\n");
                    }
                    R(2, sb);
                    sb.append("}\n");
                }
                InterfaceC0956t0<P4> Z12 = g42.Z1();
                S s6 = c1396q0.f9717b0;
                if (Z12 != null) {
                    for (P4 p42 : Z12) {
                        if (p42 != null) {
                            R(2, sb);
                            sb.append("user_property {\n");
                            X(sb, 2, "set_timestamp_millis", p42.t() ? Long.valueOf(p42.u()) : null);
                            X(sb, 2, Constants.NAME, s6.c(p42.v()));
                            X(sb, 2, "string_value", p42.x());
                            X(sb, 2, "int_value", p42.y() ? Long.valueOf(p42.z()) : null);
                            X(sb, 2, "double_value", p42.C() ? Double.valueOf(p42.D()) : null);
                            R(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                InterfaceC0956t0<C0934q4> L5 = g42.L();
                if (L5 != null) {
                    for (C0934q4 c0934q4 : L5) {
                        if (c0934q4 != null) {
                            R(2, sb);
                            sb.append("audience_membership {\n");
                            if (c0934q4.t()) {
                                X(sb, 2, "audience_id", Integer.valueOf(c0934q4.u()));
                            }
                            if (c0934q4.y()) {
                                X(sb, 2, "new_audience", Boolean.valueOf(c0934q4.z()));
                            }
                            W(sb, "current_data", c0934q4.v());
                            if (c0934q4.w()) {
                                W(sb, "previous_data", c0934q4.x());
                            }
                            R(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                List<C1005y4> T12 = g42.T1();
                if (T12 != null) {
                    for (C1005y4 c1005y4 : T12) {
                        if (c1005y4 != null) {
                            R(2, sb);
                            sb.append("event {\n");
                            X(sb, 2, Constants.NAME, s6.a(c1005y4.y()));
                            if (c1005y4.z()) {
                                X(sb, 2, "timestamp_millis", Long.valueOf(c1005y4.A()));
                            }
                            if (c1365g.N(null, G.f9124e1) && c1005y4.F()) {
                                X(sb, 2, "corrected_timestamp_millis", Long.valueOf(c1005y4.G()));
                            }
                            if (c1005y4.B()) {
                                X(sb, 2, "previous_timestamp_millis", Long.valueOf(c1005y4.C()));
                            }
                            if (c1005y4.D()) {
                                X(sb, 2, "count", Integer.valueOf(c1005y4.E()));
                            }
                            if (c1005y4.w() != 0) {
                                P(sb, 2, (InterfaceC0956t0) c1005y4.v());
                            }
                            R(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                R(1, sb);
                sb.append("}\n");
            }
        }
        sb.append("} // End-of-batch\n");
        return sb.toString();
    }

    public final String e0(S3 s32) {
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (s32.t()) {
            X(sb, 0, "filter_id", Integer.valueOf(s32.u()));
        }
        X(sb, 0, "property_name", ((C1396q0) this.f2277S).f9717b0.c(s32.v()));
        String T4 = T(s32.x(), s32.y(), s32.A());
        if (!T4.isEmpty()) {
            X(sb, 0, "filter_type", T4);
        }
        Q(sb, 1, s32.w());
        sb.append("}\n");
        return sb.toString();
    }

    public final Parcelable f0(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            try {
                obtain.unmarshall(bArr, 0, bArr.length);
                obtain.setDataPosition(0);
                parcelable = (Parcelable) creator.createFromParcel(obtain);
            } catch (G2.b unused) {
                X x6 = ((C1396q0) this.f2277S).f9713X;
                C1396q0.i(x6);
                x6.f9395X.a("Failed to load parcelable from buffer");
            }
            return parcelable;
        } finally {
            obtain.recycle();
        }
    }

    public final List j0(InterfaceC0947s0 interfaceC0947s0, List list) {
        int i5;
        ArrayList arrayList = new ArrayList(interfaceC0947s0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            C1396q0 c1396q0 = (C1396q0) this.f2277S;
            if (intValue < 0) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9398a0.b(num, "Ignoring negative bit index to be cleared");
            } else {
                int intValue2 = num.intValue() / 64;
                if (intValue2 >= arrayList.size()) {
                    X x7 = c1396q0.f9713X;
                    C1396q0.i(x7);
                    x7.f9398a0.c(num, "Ignoring bit index greater than bitSet size", Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue2, Long.valueOf(((Long) arrayList.get(intValue2)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i6 = size2;
            i5 = size;
            size = i6;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i5);
    }

    public final boolean k0(long j, long j6) {
        if (j == 0 || j6 <= 0) {
            return true;
        }
        ((C1396q0) this.f2277S).f9718c0.getClass();
        return Math.abs(System.currentTimeMillis() - j) > j6;
    }

    public final long l0(byte[] bArr) {
        F2.C.h(bArr);
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        T1 t12 = c1396q0.f9716a0;
        C1396q0.g(t12);
        t12.C();
        MessageDigest V5 = T1.V();
        if (V5 != null) {
            return T1.W(V5.digest(bArr));
        }
        X x6 = c1396q0.f9713X;
        C1396q0.i(x6);
        x6.f9395X.a("Failed to get MD5");
        return 0L;
    }

    public final byte[] m0(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(e6, "Failed to gzip content");
            throw e6;
        }
    }

    @Override // g3.G1
    public final void F() {
    }
}
