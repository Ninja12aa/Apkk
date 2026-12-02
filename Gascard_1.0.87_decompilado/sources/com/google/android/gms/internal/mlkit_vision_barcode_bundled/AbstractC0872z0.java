package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0872z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f6916a;

    static {
        char[] cArr = new char[80];
        f6916a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i6, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i6, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i6, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        b(i6, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i7 = 1; i7 < str.length(); i7++) {
                char charAt = str.charAt(i7);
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
            sb.append(N.b(new S(((String) obj).getBytes(AbstractC0851o0.f6879a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof T) {
            sb.append(": \"");
            sb.append(N.b((T) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC0837h0) {
            sb.append(" {");
            c((AbstractC0837h0) obj, sb, i6 + 2);
            sb.append("\n");
            b(i6, sb);
            sb.append("}");
            return;
        }
        if (obj instanceof Map.Entry) {
            int i8 = i6 + 2;
            sb.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            a(sb, i8, "key", entry.getKey());
            a(sb, i8, "value", entry.getValue());
            sb.append("\n");
            b(i6, sb);
            sb.append("}");
            return;
        }
        sb.append(": ");
        sb.append(obj);
    }

    public static void b(int i6, StringBuilder sb) {
        while (i6 > 0) {
            int i7 = 80;
            if (i6 <= 80) {
                i7 = i6;
            }
            sb.append(f6916a, 0, i7);
            i6 -= i7;
        }
    }

    public static void c(AbstractC0837h0 abstractC0837h0, StringBuilder sb, int i6) {
        int i7;
        int i8;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC0837h0.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i9 = 0;
        while (true) {
            i7 = 3;
            if (i9 >= length) {
                break;
            }
            Method method3 = declaredMethods[i9];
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
            i9++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i7);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null) {
                i8 = i7;
                if (method2.getReturnType().equals(List.class)) {
                    a(sb, i6, substring.substring(0, substring.length() - 4), AbstractC0837h0.f(method2, abstractC0837h0, new Object[0]));
                    i7 = i8;
                }
            } else {
                i8 = i7;
            }
            if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i6, substring.substring(0, substring.length() - 3), AbstractC0837h0.f(method, abstractC0837h0, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object f2 = AbstractC0837h0.f(method4, abstractC0837h0, new Object[0]);
                    if (method5 == null) {
                        if (f2 instanceof Boolean) {
                            if (!((Boolean) f2).booleanValue()) {
                            }
                            a(sb, i6, substring, f2);
                        } else if (f2 instanceof Integer) {
                            if (((Integer) f2).intValue() == 0) {
                            }
                            a(sb, i6, substring, f2);
                        } else if (f2 instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) f2).floatValue()) == 0) {
                            }
                            a(sb, i6, substring, f2);
                        } else if (f2 instanceof Double) {
                            if (Double.doubleToRawLongBits(((Double) f2).doubleValue()) == 0) {
                            }
                            a(sb, i6, substring, f2);
                        } else {
                            if (f2 instanceof String) {
                                equals = f2.equals("");
                            } else if (f2 instanceof T) {
                                equals = f2.equals(T.f6768L);
                            } else if (f2 instanceof J) {
                                if (f2 == ((AbstractC0837h0) ((AbstractC0837h0) ((J) f2)).m(6, null))) {
                                }
                                a(sb, i6, substring, f2);
                            } else {
                                if ((f2 instanceof Enum) && ((Enum) f2).ordinal() == 0) {
                                }
                                a(sb, i6, substring, f2);
                            }
                            if (equals) {
                            }
                            a(sb, i6, substring, f2);
                        }
                    } else {
                        if (!((Boolean) AbstractC0837h0.f(method5, abstractC0837h0, new Object[0])).booleanValue()) {
                        }
                        a(sb, i6, substring, f2);
                    }
                }
            }
            i7 = i8;
        }
        if (abstractC0837h0 instanceof AbstractC0831e0) {
            Iterator c6 = ((AbstractC0831e0) abstractC0837h0).zzb.c();
            while (c6.hasNext()) {
                Map.Entry entry2 = (Map.Entry) c6.next();
                ((AbstractC0833f0) entry2.getKey()).getClass();
                a(sb, i6, AbstractC0025m0.k("[", 0, "]"), entry2.getValue());
            }
        }
        O0 o02 = abstractC0837h0.zzc;
        if (o02 != null) {
            for (int i10 = 0; i10 < o02.f6759a; i10++) {
                a(sb, i6, String.valueOf(o02.f6760b[i10] >>> 3), o02.f6761c[i10]);
            }
        }
    }
}
