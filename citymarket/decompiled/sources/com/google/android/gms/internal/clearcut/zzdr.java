package com.google.android.gms.internal.clearcut;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.android.gms.internal.clearcut.zzcg;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.apache.commons.io.IOUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
final class zzdr {
    static String zza(zzdo zzdoVar, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zza(zzdoVar, sb2, 0);
        return sb2.toString();
    }

    private static final String zzj(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (Character.isUpperCase(charAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(charAt));
        }
        return sb2.toString();
    }

    private static void zza(zzdo zzdoVar, StringBuilder sb2, int i10) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : zzdoVar.getClass().getDeclaredMethods()) {
            hashMap2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                hashMap.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            Object obj = "";
            String replaceFirst = str.replaceFirst("get", "");
            if (replaceFirst.endsWith("List") && !replaceFirst.endsWith("OrBuilderList") && !replaceFirst.equals("List")) {
                String valueOf = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf2 = String.valueOf(replaceFirst.substring(1, replaceFirst.length() - 4));
                String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                Method method2 = (Method) hashMap.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    zza(sb2, i10, zzj(concat), zzcg.zza(method2, zzdoVar, new Object[0]));
                }
            }
            if (replaceFirst.endsWith("Map") && !replaceFirst.equals("Map")) {
                String valueOf3 = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf4 = String.valueOf(replaceFirst.substring(1, replaceFirst.length() - 3));
                String concat2 = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
                Method method3 = (Method) hashMap.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    zza(sb2, i10, zzj(concat2), zzcg.zza(method3, zzdoVar, new Object[0]));
                }
            }
            if (((Method) hashMap2.get(replaceFirst.length() != 0 ? "set".concat(replaceFirst) : new String("set"))) != null) {
                if (replaceFirst.endsWith("Bytes")) {
                    String valueOf5 = String.valueOf(replaceFirst.substring(0, replaceFirst.length() - 5));
                    if (!hashMap.containsKey(valueOf5.length() != 0 ? "get".concat(valueOf5) : new String("get"))) {
                    }
                }
                String valueOf6 = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf7 = String.valueOf(replaceFirst.substring(1));
                String concat3 = valueOf7.length() != 0 ? valueOf6.concat(valueOf7) : new String(valueOf6);
                Method method4 = (Method) hashMap.get(replaceFirst.length() != 0 ? "get".concat(replaceFirst) : new String("get"));
                Method method5 = (Method) hashMap.get(replaceFirst.length() != 0 ? "has".concat(replaceFirst) : new String("has"));
                if (method4 != null) {
                    Object zza = zzcg.zza(method4, zzdoVar, new Object[0]);
                    if (method5 == null) {
                        if (zza instanceof Boolean) {
                            if (((Boolean) zza).booleanValue()) {
                                zza(sb2, i10, zzj(concat3), zza);
                            }
                        } else if (zza instanceof Integer) {
                            if (((Integer) zza).intValue() != 0) {
                                zza(sb2, i10, zzj(concat3), zza);
                            }
                        } else if (zza instanceof Float) {
                            if (((Float) zza).floatValue() != 0.0f) {
                                zza(sb2, i10, zzj(concat3), zza);
                            }
                        } else if (!(zza instanceof Double)) {
                            if (!(zza instanceof String)) {
                                if (zza instanceof zzbb) {
                                    obj = zzbb.zzfi;
                                } else if (!(zza instanceof zzdo)) {
                                    if ((zza instanceof Enum) && ((Enum) zza).ordinal() == 0) {
                                    }
                                    zza(sb2, i10, zzj(concat3), zza);
                                } else if (zza != ((zzdo) zza).zzbe()) {
                                    zza(sb2, i10, zzj(concat3), zza);
                                }
                            }
                            if (!zza.equals(obj)) {
                                zza(sb2, i10, zzj(concat3), zza);
                            }
                        } else if (((Double) zza).doubleValue() != 0.0d) {
                            zza(sb2, i10, zzj(concat3), zza);
                        }
                    } else if (((Boolean) zzcg.zza(method5, zzdoVar, new Object[0])).booleanValue()) {
                        zza(sb2, i10, zzj(concat3), zza);
                    }
                }
            }
        }
        if (zzdoVar instanceof zzcg.zzd) {
            Iterator<Map.Entry<zzcg.zze, Object>> it = ((zzcg.zzd) zzdoVar).zzjv.iterator();
            while (it.hasNext()) {
                Map.Entry<zzcg.zze, Object> next = it.next();
                int i11 = next.getKey().number;
                StringBuilder sb3 = new StringBuilder(13);
                sb3.append("[");
                sb3.append(i11);
                sb3.append("]");
                zza(sb2, i10, sb3.toString(), next.getValue());
            }
        }
        zzey zzeyVar = ((zzcg) zzdoVar).zzjp;
        if (zzeyVar != null) {
            zzeyVar.zza(sb2, i10);
        }
    }

    static final void zza(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zza(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zza(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(PolyshapeWriter.KEY_SEPERATOR);
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(zzet.zzc(zzbb.zzf((String) obj)));
            sb2.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            return;
        }
        if (obj instanceof zzbb) {
            sb2.append(": \"");
            sb2.append(zzet.zzc((zzbb) obj));
            sb2.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            return;
        }
        if (obj instanceof zzcg) {
            sb2.append(" {");
            zza((zzcg) obj, sb2, i10 + 2);
            sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
            while (i11 < i10) {
                sb2.append(PolyshapeWriter.KEY_SEPERATOR);
                i11++;
            }
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj.toString());
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i13 = i10 + 2;
        zza(sb2, i13, "key", entry.getKey());
        zza(sb2, i13, "value", entry.getValue());
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        while (i11 < i10) {
            sb2.append(PolyshapeWriter.KEY_SEPERATOR);
            i11++;
        }
        sb2.append("}");
    }
}
