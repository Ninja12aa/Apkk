package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import X2.AbstractC0221b4;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public abstract class Q5 {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f7759a;

    static {
        char[] cArr = new char[80];
        f7759a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i5, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i5, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i5, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        b(i5, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i6 = 1; i6 < str.length(); i6++) {
                char charAt = str.charAt(i6);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(AbstractC0221b4.a(new C1088i5(((String) obj).getBytes(F5.f7706a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1096j5) {
            sb.append(": \"");
            sb.append(AbstractC0221b4.a((AbstractC1096j5) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1208y5) {
            sb.append(" {");
            c((AbstractC1208y5) obj, sb, i5 + 2);
            sb.append("\n");
            b(i5, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i7 = i5 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(sb, i7, Constants.KEY, entry.getKey());
        a(sb, i7, "value", entry.getValue());
        sb.append("\n");
        b(i5, sb);
        sb.append("}");
    }

    public static void b(int i5, StringBuilder sb) {
        while (i5 > 0) {
            int i6 = 80;
            if (i5 <= 80) {
                i6 = i5;
            }
            sb.append(f7759a, 0, i6);
            i5 -= i6;
        }
    }

    public static void c(AbstractC1208y5 abstractC1208y5, StringBuilder sb, int i5) {
        int i6;
        int i7;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC1208y5.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i8 = 0;
        while (true) {
            i6 = 3;
            if (i8 >= length) {
                break;
            }
            Method method3 = declaredMethods[i8];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i8++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i6);
            if (!substring.endsWith("List") || substring.endsWith("OrBuilderList") || substring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i7 = i6;
            } else {
                i7 = i6;
                if (method2.getReturnType().equals(List.class)) {
                    a(sb, i5, substring.substring(0, substring.length() - 4), AbstractC1208y5.n(method2, abstractC1208y5, new Object[0]));
                    i6 = i7;
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i5, substring.substring(0, substring.length() - 3), AbstractC1208y5.n(method, abstractC1208y5, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object n4 = AbstractC1208y5.n(method4, abstractC1208y5, new Object[0]);
                    if (method5 != null) {
                        if (!((Boolean) AbstractC1208y5.n(method5, abstractC1208y5, new Object[0])).booleanValue()) {
                        }
                        a(sb, i5, substring, n4);
                    } else if (n4 instanceof Boolean) {
                        if (!((Boolean) n4).booleanValue()) {
                        }
                        a(sb, i5, substring, n4);
                    } else if (n4 instanceof Integer) {
                        if (((Integer) n4).intValue() == 0) {
                        }
                        a(sb, i5, substring, n4);
                    } else if (n4 instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) n4).floatValue()) == 0) {
                        }
                        a(sb, i5, substring, n4);
                    } else if (n4 instanceof Double) {
                        if (Double.doubleToRawLongBits(((Double) n4).doubleValue()) == 0) {
                        }
                        a(sb, i5, substring, n4);
                    } else {
                        if (n4 instanceof String) {
                            equals = n4.equals(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                        } else if (n4 instanceof AbstractC1096j5) {
                            equals = n4.equals(AbstractC1096j5.f7893T);
                        } else if (n4 instanceof AbstractC1032b5) {
                            if (n4 == ((AbstractC1208y5) ((AbstractC1208y5) ((AbstractC1032b5) n4)).i(6, null))) {
                            }
                            a(sb, i5, substring, n4);
                        } else {
                            if ((n4 instanceof Enum) && ((Enum) n4).ordinal() == 0) {
                            }
                            a(sb, i5, substring, n4);
                        }
                        if (equals) {
                        }
                        a(sb, i5, substring, n4);
                    }
                }
            }
            i6 = i7;
        }
        if (abstractC1208y5 instanceof AbstractC1187v5) {
            Iterator c6 = ((AbstractC1187v5) abstractC1208y5).zbb.c();
            while (c6.hasNext()) {
                Map.Entry entry2 = (Map.Entry) c6.next();
                a(sb, i5, "[32149011]", entry2.getValue());
            }
        }
        C1049d6 c1049d6 = abstractC1208y5.zbc;
        if (c1049d6 != null) {
            for (int i9 = 0; i9 < c1049d6.f7858a; i9++) {
                a(sb, i5, String.valueOf(c1049d6.f7859b[i9] >>> 3), c1049d6.f7860c[i9]);
            }
        }
    }
}
