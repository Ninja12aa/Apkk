package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjk;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.text.Typography;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.0.2 */
/* loaded from: classes3.dex */
final class zzku {
    private static final char[] zza;

    static String zza(zzkt zzktVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        zza(zzktVar, sb, 0);
        return sb.toString();
    }

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    private static void zza(int i, StringBuilder sb) {
        while (i > 0) {
            char[] cArr = zza;
            int length = i > cArr.length ? cArr.length : i;
            sb.append(cArr, 0, length);
            i -= length;
        }
    }

    static void zza(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zza(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zza(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        zza(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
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
            sb.append(zzmb.zza(zzia.zza((String) obj)));
            sb.append(Typography.quote);
            return;
        }
        if (obj instanceof zzia) {
            sb.append(": \"");
            sb.append(zzmb.zza((zzia) obj));
            sb.append(Typography.quote);
            return;
        }
        if (obj instanceof zzjk) {
            sb.append(" {");
            zza((zzjk) obj, sb, i + 2);
            sb.append("\n");
            zza(i, sb);
            sb.append("}");
            return;
        }
        if (obj instanceof Map.Entry) {
            sb.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            int i3 = i + 2;
            zza(sb, i3, "key", entry.getKey());
            zza(sb, i3, "value", entry.getValue());
            sb.append("\n");
            zza(i, sb);
            sb.append("}");
            return;
        }
        sb.append(": ");
        sb.append(obj);
    }

    private static void zza(zzkt zzktVar, StringBuilder sb, int i) {
        int i2;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzktVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (true) {
            i2 = 3;
            if (i3 >= length) {
                break;
            }
            Method method3 = declaredMethods[i3];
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
            i3++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i2);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                zza(sb, i, substring.substring(0, substring.length() - 4), zzjk.zza(method2, zzktVar, new Object[0]));
            } else if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zza(sb, i, substring.substring(0, substring.length() - 3), zzjk.zza(method, zzktVar, new Object[0]));
            } else {
                if (hashSet.contains("set" + substring)) {
                    if (substring.endsWith("Bytes")) {
                        if (treeMap.containsKey("get" + substring.substring(0, substring.length() - 5))) {
                        }
                    }
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has" + substring);
                    if (method4 != null) {
                        Object zza2 = zzjk.zza(method4, zzktVar, new Object[0]);
                        if (method5 == null) {
                            if (zza2 instanceof Boolean) {
                                if (!((Boolean) zza2).booleanValue()) {
                                }
                                zza(sb, i, substring, zza2);
                            } else if (zza2 instanceof Integer) {
                                if (((Integer) zza2).intValue() == 0) {
                                }
                                zza(sb, i, substring, zza2);
                            } else if (zza2 instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) zza2).floatValue()) == 0) {
                                }
                                zza(sb, i, substring, zza2);
                            } else if (!(zza2 instanceof Double)) {
                                if (zza2 instanceof String) {
                                    equals = zza2.equals("");
                                } else if (zza2 instanceof zzia) {
                                    equals = zza2.equals(zzia.zza);
                                } else if (zza2 instanceof zzkt) {
                                    if (zza2 == ((zzkt) zza2).zzcj()) {
                                    }
                                    zza(sb, i, substring, zza2);
                                } else {
                                    if ((zza2 instanceof Enum) && ((Enum) zza2).ordinal() == 0) {
                                    }
                                    zza(sb, i, substring, zza2);
                                }
                                if (equals) {
                                }
                                zza(sb, i, substring, zza2);
                            } else {
                                if (Double.doubleToRawLongBits(((Double) zza2).doubleValue()) == 0) {
                                }
                                zza(sb, i, substring, zza2);
                            }
                        } else {
                            if (!((Boolean) zzjk.zza(method5, zzktVar, new Object[0])).booleanValue()) {
                            }
                            zza(sb, i, substring, zza2);
                        }
                    }
                }
            }
            i2 = 3;
        }
        if (zzktVar instanceof zzjk.zzd) {
            Iterator<Map.Entry<zzjk.zzc, Object>> zzd = ((zzjk.zzd) zzktVar).zzc.zzd();
            if (zzd.hasNext()) {
                zzd.next().getKey();
                throw new NoSuchMethodError();
            }
        }
        zzjk zzjkVar = (zzjk) zzktVar;
        if (zzjkVar.zzb != null) {
            zzjkVar.zzb.zza(sb, i);
        }
    }
}
