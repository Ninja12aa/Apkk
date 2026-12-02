package com.google.crypto.tink.shaded.protobuf;

import O2.AbstractC0410z6;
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
/* loaded from: classes.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f6979a;

    static {
        char[] cArr = new char[80];
        f6979a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i6, StringBuilder sb) {
        while (i6 > 0) {
            int i7 = 80;
            if (i6 <= 80) {
                i7 = i6;
            }
            sb.append(f6979a, 0, i7);
            i6 -= i7;
        }
    }

    public static void b(StringBuilder sb, int i6, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb, i6, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb, i6, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        a(i6, sb);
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
            C0879g c0879g = AbstractC0880h.f7017L;
            sb.append(AbstractC0410z6.a(new C0879g(((String) obj).getBytes(F.f6965a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC0880h) {
            sb.append(": \"");
            sb.append(AbstractC0410z6.a((AbstractC0880h) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof A) {
            sb.append(" {");
            c((A) obj, sb, i6 + 2);
            sb.append("\n");
            a(i6, sb);
            sb.append("}");
            return;
        }
        if (obj instanceof Map.Entry) {
            sb.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            int i8 = i6 + 2;
            b(sb, i8, "key", entry.getKey());
            b(sb, i8, "value", entry.getValue());
            sb.append("\n");
            a(i6, sb);
            sb.append("}");
            return;
        }
        sb.append(": ");
        sb.append(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x019a, code lost:
    
        if (((java.lang.Integer) r7).intValue() == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019c, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01af, code lost:
    
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c5, code lost:
    
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(A a6, StringBuilder sb, int i6) {
        int i7;
        int i8;
        boolean booleanValue;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = a6.getClass().getDeclaredMethods();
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
                    b(sb, i6, substring.substring(0, substring.length() - 4), A.l(method2, a6, new Object[0]));
                    i7 = i8;
                }
            } else {
                i8 = i7;
            }
            if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                b(sb, i6, substring.substring(0, substring.length() - 3), A.l(method, a6, new Object[0]));
            } else if (hashSet.contains("set".concat(substring))) {
                if (substring.endsWith("Bytes")) {
                    if (treeMap.containsKey("get" + substring.substring(0, substring.length() - 5))) {
                    }
                }
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object l4 = A.l(method4, a6, new Object[0]);
                    if (method5 == null) {
                        booleanValue = true;
                        if (l4 instanceof Boolean) {
                            equals = !((Boolean) l4).booleanValue();
                        } else if (!(l4 instanceof Integer)) {
                            if (!(l4 instanceof Float)) {
                                if (!(l4 instanceof Double)) {
                                    if (l4 instanceof String) {
                                        equals = l4.equals("");
                                    } else if (l4 instanceof AbstractC0880h) {
                                        equals = l4.equals(AbstractC0880h.f7017L);
                                    } else {
                                        equals = !(l4 instanceof AbstractC0873a) ? false : false;
                                    }
                                }
                            }
                        }
                        if (equals) {
                            booleanValue = false;
                        }
                    } else {
                        booleanValue = ((Boolean) A.l(method5, a6, new Object[0])).booleanValue();
                    }
                    if (booleanValue) {
                        b(sb, i6, substring, l4);
                    }
                }
            }
            i7 = i8;
        }
        l0 l0Var = a6.unknownFields;
        if (l0Var != null) {
            for (int i10 = 0; i10 < l0Var.f7049a; i10++) {
                b(sb, i6, String.valueOf(l0Var.f7050b[i10] >>> 3), l0Var.f7051c[i10]);
            }
        }
    }
}
