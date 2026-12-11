package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0842h {

    /* renamed from: a, reason: collision with root package name */
    public static final C2.d f7343a;

    /* renamed from: b, reason: collision with root package name */
    public static final C2.d f7344b;

    /* renamed from: c, reason: collision with root package name */
    public static final C2.d f7345c;

    /* renamed from: d, reason: collision with root package name */
    public static final C2.d[] f7346d;

    static {
        C2.d dVar = new C2.d("commit_to_configuration_v2_api", -1, 1L, true);
        f7343a = dVar;
        C2.d dVar2 = new C2.d("get_serving_version_api", -1, 1L, true);
        C2.d dVar3 = new C2.d("get_experiment_tokens_api", -1, 1L, true);
        C2.d dVar4 = new C2.d("register_flag_update_listener_api", -1, 2L, true);
        f7344b = dVar4;
        C2.d dVar5 = new C2.d("sync_after_api", -1, 1L, true);
        C2.d dVar6 = new C2.d("sync_after_for_application_api", -1, 1L, true);
        C2.d dVar7 = new C2.d("set_app_wide_properties_api", -1, 1L, true);
        C2.d dVar8 = new C2.d("set_runtime_properties_api", -1, 1L, true);
        C2.d dVar9 = new C2.d("get_storage_info_api", -1, 1L, true);
        f7345c = dVar9;
        f7346d = new C2.d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9};
    }

    public static A2 b(Object obj) {
        if (obj == null) {
            return A2.f6729J;
        }
        if (obj instanceof String) {
            return new D2((String) obj);
        }
        if (obj instanceof Double) {
            return new C0904n1((Double) obj);
        }
        if (obj instanceof Long) {
            return new C0904n1(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C0904n1(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C0((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C0903n0 c0903n0 = new C0903n0();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c0903n0.u(c0903n0.s(), b(it.next()));
            }
            return c0903n0;
        }
        C0994x2 c0994x2 = new C0994x2();
        Map map = (Map) obj;
        for (Object obj2 : map.keySet()) {
            A2 b2 = b(map.get(obj2));
            if (obj2 != null) {
                if (!(obj2 instanceof String)) {
                    obj2 = obj2.toString();
                }
                c0994x2.l((String) obj2, b2);
            }
        }
        return c0994x2;
    }

    public static String c(String str) {
        if (str.length() > 23) {
            int i5 = -1;
            for (int length = str.length() - 1; length >= 0; length--) {
                char charAt = str.charAt(length);
                if (charAt == '.' || charAt == '$') {
                    i5 = length;
                    break;
                }
            }
            str = str.substring(i5 + 1);
        }
        String concat = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING.concat(String.valueOf(str));
        return concat.substring(0, Math.min(concat.length(), 23));
    }

    public static String d(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b2 : bArr) {
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                            break;
                        } else {
                            sb.append((char) b2);
                            break;
                        }
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static void e(boolean z2, String str, Object... objArr) {
        if (!z2) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static int f(Level level) {
        int intValue = level.intValue();
        if (intValue >= Level.SEVERE.intValue()) {
            return 6;
        }
        if (intValue >= Level.WARNING.intValue()) {
            return 5;
        }
        if (intValue >= Level.INFO.intValue()) {
            return 4;
        }
        return intValue >= Level.FINE.intValue() ? 3 : 2;
    }

    public static A2 g(T4 t42) {
        if (t42 == null) {
            return A2.f6728I;
        }
        int B6 = t42.B() - 1;
        if (B6 == 1) {
            return t42.v() ? new D2(t42.w()) : A2.f6735P;
        }
        if (B6 == 2) {
            return t42.z() ? new C0904n1(Double.valueOf(t42.A())) : new C0904n1(null);
        }
        if (B6 == 3) {
            return t42.x() ? new C0(Boolean.valueOf(t42.y())) : new C0(null);
        }
        if (B6 != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List t3 = t42.t();
        ArrayList arrayList = new ArrayList();
        Iterator it = t3.iterator();
        while (it.hasNext()) {
            arrayList.add(g((T4) it.next()));
        }
        return new B2(t42.u(), arrayList);
    }

    public abstract int a();

    public abstract r8 h(int i5);

    public abstract Object i(int i5);

    public abstract Object j(r8 r8Var);
}
