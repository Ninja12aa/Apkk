package com.google.android.gms.internal.measurement;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1856s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f18324a;

    static {
        char[] cArr = new char[80];
        f18324a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        c(i10, sb2);
        int i11 = 0;
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i12 = 1; i12 < str.length(); i12++) {
                char cCharAt = str.charAt(i12);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append('_');
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (!(obj instanceof String)) {
            if (obj instanceof AbstractC1754m1) {
                sb2.append(": \"");
                String[] strArr = J2.f17496a;
                sb2.append(J2.a(((AbstractC1754m1) obj).q()));
                sb2.append('\"');
                return;
            }
            if (obj instanceof O1) {
                sb2.append(" {");
                b((O1) obj, sb2, i10 + 2);
                sb2.append('\n');
                c(i10, sb2);
                sb2.append('}');
                return;
            }
            if (!(obj instanceof Map.Entry)) {
                sb2.append(": ");
                sb2.append(obj);
                return;
            }
            int i13 = i10 + 2;
            sb2.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            a(sb2, i13, Constants.KEY, entry.getKey());
            a(sb2, i13, "value", entry.getValue());
            sb2.append('\n');
            c(i10, sb2);
            sb2.append('}');
            return;
        }
        sb2.append(": \"");
        String string = (String) obj;
        String[] strArr2 = J2.f17496a;
        int length = string.length();
        StringBuilder sb4 = null;
        int i14 = 0;
        while (i11 < length) {
            char cCharAt2 = string.charAt(i11);
            if (cCharAt2 > 127) {
                string = J2.a(string.getBytes(StandardCharsets.UTF_8));
                sb2.append(string);
                sb2.append('\"');
            }
            int i15 = i11 + 1;
            String str2 = J2.f17496a[cCharAt2];
            if (str2 != null) {
                if (sb4 == null) {
                    sb4 = new StringBuilder(length + 16);
                }
                if (i14 < i11) {
                    sb4.append((CharSequence) string, i14, i11);
                }
                sb4.append(str2);
                i14 = i15;
            }
            i11 = i15;
        }
        if (sb4 != null) {
            if (i14 < length) {
                sb4.append((CharSequence) string, i14, length);
            }
            string = sb4.toString();
        }
        sb2.append(string);
        sb2.append('\"');
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:66:0x017f  */
    public static void b(O1 o10, StringBuilder sb2, int i10) {
        int i11;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = o10.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                a(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), O1.u(method2, o10, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), O1.u(method, o10, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objU = O1.u(method4, o10, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) O1.u(method5, o10, new Object[0])).booleanValue();
                    } else if (objU instanceof Boolean) {
                        if (((Boolean) objU).booleanValue()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (objU instanceof Integer) {
                        if (((Integer) objU).intValue() == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (objU instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) objU).floatValue()) == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!(objU instanceof Double)) {
                        if (objU instanceof String) {
                            zEquals = objU.equals("");
                        } else if (objU instanceof AbstractC1754m1) {
                            zEquals = objU.equals(AbstractC1754m1.f18152b);
                        } else if (!(objU instanceof InterfaceC1806p2) ? !((objU instanceof Enum) && ((Enum) objU).ordinal() == 0) : objU != ((InterfaceC1806p2) objU).a()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (Double.doubleToRawLongBits(((Double) objU).doubleValue()) == 0) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        a(sb2, i10, strSubstring, objU);
                    }
                }
            }
            i11 = 3;
        }
        if (o10 instanceof L1) {
            Iterator itB = ((L1) o10).zzb.b();
            if (itB.hasNext()) {
                throw null;
            }
        }
        M2 m10 = o10.zzc;
        if (m10 != null) {
            for (int i13 = 0; i13 < m10.f17561a; i13++) {
                a(sb2, i10, String.valueOf(m10.f17562b[i13] >>> 3), m10.f17563c[i13]);
            }
        }
    }

    public static void c(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f18324a, 0, i11);
            i10 -= i11;
        }
    }
}
