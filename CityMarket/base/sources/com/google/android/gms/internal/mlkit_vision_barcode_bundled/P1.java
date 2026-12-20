package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.huawei.hms.framework.common.BundleUtil;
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

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f19161a;

    static {
        char[] cArr = new char[80];
        f19161a = cArr;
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
        b(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append(BundleUtil.UNDERLINE_TAG);
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(B8.h.y(new G0(((String) obj).getBytes(C2312q1.f19299a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof H0) {
            sb2.append(": \"");
            sb2.append(B8.h.y((H0) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC2272i1) {
            sb2.append(" {");
            c((AbstractC2272i1) obj, sb2, i10 + 2);
            sb2.append("\n");
            b(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        int i12 = i10 + 2;
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(sb2, i12, Constants.KEY, entry.getKey());
        a(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        b(i10, sb2);
        sb2.append("}");
    }

    public static void b(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f19161a, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    public static void c(AbstractC2272i1 abstractC2272i1, StringBuilder sb2, int i10) {
        int i11;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC2272i1.getClass().getDeclaredMethods();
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
                a(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), AbstractC2272i1.g(method2, abstractC2272i1, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), AbstractC2272i1.g(method, abstractC2272i1, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objG = AbstractC2272i1.g(method4, abstractC2272i1, new Object[0]);
                    if (method5 == null) {
                        if (objG instanceof Boolean) {
                            if (((Boolean) objG).booleanValue()) {
                                a(sb2, i10, strSubstring, objG);
                            }
                        } else if (objG instanceof Integer) {
                            if (((Integer) objG).intValue() != 0) {
                                a(sb2, i10, strSubstring, objG);
                            }
                        } else if (objG instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objG).floatValue()) != 0) {
                                a(sb2, i10, strSubstring, objG);
                            }
                        } else if (!(objG instanceof Double)) {
                            if (objG instanceof String) {
                                zEquals = objG.equals("");
                            } else if (objG instanceof H0) {
                                zEquals = objG.equals(H0.f19146b);
                            } else if (objG instanceof N1) {
                                if (objG != ((N1) objG).m()) {
                                    a(sb2, i10, strSubstring, objG);
                                }
                            } else if (!(objG instanceof Enum) || ((Enum) objG).ordinal() != 0) {
                                a(sb2, i10, strSubstring, objG);
                            }
                            if (!zEquals) {
                                a(sb2, i10, strSubstring, objG);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objG).doubleValue()) != 0) {
                            a(sb2, i10, strSubstring, objG);
                        }
                    } else if (((Boolean) AbstractC2272i1.g(method5, abstractC2272i1, new Object[0])).booleanValue()) {
                        a(sb2, i10, strSubstring, objG);
                    }
                }
            }
            i11 = 3;
        }
        if (abstractC2272i1 instanceof AbstractC2257f1) {
            Iterator itC = ((AbstractC2257f1) abstractC2272i1).zzb.c();
            while (itC.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itC.next();
                a(sb2, i10, p183l7.i.h("[", ((C2262g1) entry2.getKey()).f19244a, "]"), entry2.getValue());
            }
        }
        C2327t2 c2327t2 = abstractC2272i1.zzc;
        if (c2327t2 != null) {
            for (int i13 = 0; i13 < c2327t2.f19324a; i13++) {
                a(sb2, i10, String.valueOf(c2327t2.f19325b[i13] >>> 3), c2327t2.f19326c[i13]);
            }
        }
    }
}
