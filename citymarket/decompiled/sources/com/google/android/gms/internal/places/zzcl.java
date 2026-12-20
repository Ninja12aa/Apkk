package com.google.android.gms.internal.places;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.android.gms.internal.places.zzbc;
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
final class zzcl {
    static String zzb(zzck zzckVar, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zzb(zzckVar, sb2, 0);
        return sb2.toString();
    }

    private static final String zzl(String str) {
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

    private static void zzb(zzck zzckVar, StringBuilder sb2, int i10) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : zzckVar.getClass().getDeclaredMethods()) {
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
                    zzb(sb2, i10, zzl(concat), zzbc.zzb(method2, zzckVar, new Object[0]));
                }
            }
            if (replaceFirst.endsWith("Map") && !replaceFirst.equals("Map")) {
                String valueOf3 = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf4 = String.valueOf(replaceFirst.substring(1, replaceFirst.length() - 3));
                String concat2 = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
                Method method3 = (Method) hashMap.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    zzb(sb2, i10, zzl(concat2), zzbc.zzb(method3, zzckVar, new Object[0]));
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
                    Object zzb = zzbc.zzb(method4, zzckVar, new Object[0]);
                    if (method5 == null) {
                        if (zzb instanceof Boolean) {
                            if (((Boolean) zzb).booleanValue()) {
                                zzb(sb2, i10, zzl(concat3), zzb);
                            }
                        } else if (zzb instanceof Integer) {
                            if (((Integer) zzb).intValue() != 0) {
                                zzb(sb2, i10, zzl(concat3), zzb);
                            }
                        } else if (zzb instanceof Float) {
                            if (((Float) zzb).floatValue() != 0.0f) {
                                zzb(sb2, i10, zzl(concat3), zzb);
                            }
                        } else if (!(zzb instanceof Double)) {
                            if (!(zzb instanceof String)) {
                                if (zzb instanceof zzw) {
                                    obj = zzw.zzeg;
                                } else if (!(zzb instanceof zzck)) {
                                    if ((zzb instanceof Enum) && ((Enum) zzb).ordinal() == 0) {
                                    }
                                    zzb(sb2, i10, zzl(concat3), zzb);
                                } else if (zzb != ((zzck) zzb).zzbg()) {
                                    zzb(sb2, i10, zzl(concat3), zzb);
                                }
                            }
                            if (!zzb.equals(obj)) {
                                zzb(sb2, i10, zzl(concat3), zzb);
                            }
                        } else if (((Double) zzb).doubleValue() != 0.0d) {
                            zzb(sb2, i10, zzl(concat3), zzb);
                        }
                    } else if (((Boolean) zzbc.zzb(method5, zzckVar, new Object[0])).booleanValue()) {
                        zzb(sb2, i10, zzl(concat3), zzb);
                    }
                }
            }
        }
        if (zzckVar instanceof zzbc.zzc) {
            Iterator<Map.Entry<Object, Object>> it = ((zzbc.zzc) zzckVar).zzik.iterator();
            if (it.hasNext()) {
                it.next().getKey();
                throw new NoSuchMethodError();
            }
        }
        zzdr zzdrVar = ((zzbc) zzckVar).zzih;
        if (zzdrVar != null) {
            zzdrVar.zzb(sb2, i10);
        }
    }

    static final void zzb(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb2, i10, str, (Map.Entry) it2.next());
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
            sb2.append(zzdo.zzd(zzw.zzi((String) obj)));
            sb2.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            return;
        }
        if (obj instanceof zzw) {
            sb2.append(": \"");
            sb2.append(zzdo.zzd((zzw) obj));
            sb2.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            return;
        }
        if (obj instanceof zzbc) {
            sb2.append(" {");
            zzb((zzbc) obj, sb2, i10 + 2);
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
        zzb(sb2, i13, "key", entry.getKey());
        zzb(sb2, i13, "value", entry.getValue());
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        while (i11 < i10) {
            sb2.append(PolyshapeWriter.KEY_SEPERATOR);
            i11++;
        }
        sb2.append("}");
    }
}
