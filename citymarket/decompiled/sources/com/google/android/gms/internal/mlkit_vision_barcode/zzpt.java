package com.google.android.gms.internal.mlkit_vision_barcode;

import com.fasterxml.jackson.core.JsonFactory;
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
final class zzpt {
    static String zza(zzpr zzprVar, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zzc(zzprVar, sb2, 0);
        return sb2.toString();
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
            sb2.append(zzqo.zza(zzns.zzj((String) obj)));
            sb2.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            return;
        }
        if (obj instanceof zzns) {
            sb2.append(": \"");
            sb2.append(zzqo.zza((zzns) obj));
            sb2.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            return;
        }
        if (obj instanceof zzon) {
            sb2.append(" {");
            zzc((zzon) obj, sb2, i10 + 2);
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

    private static void zzc(zzpr zzprVar, StringBuilder sb2, int i10) {
        Object obj;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : zzprVar.getClass().getDeclaredMethods()) {
            hashMap2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                hashMap.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String substring = str.startsWith("get") ? str.substring(3) : str;
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List")) {
                String valueOf = String.valueOf(substring.substring(0, 1).toLowerCase());
                String valueOf2 = String.valueOf(substring.substring(1, substring.length() - 4));
                String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                Method method2 = (Method) hashMap.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    zzb(sb2, i10, zzd(concat), zzon.zzl(method2, zzprVar, new Object[0]));
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map")) {
                String valueOf3 = String.valueOf(substring.substring(0, 1).toLowerCase());
                String valueOf4 = String.valueOf(substring.substring(1, substring.length() - 3));
                String concat2 = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
                Method method3 = (Method) hashMap.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    zzb(sb2, i10, zzd(concat2), zzon.zzl(method3, zzprVar, new Object[0]));
                }
            }
            if (((Method) hashMap2.get(substring.length() != 0 ? "set".concat(substring) : new String("set"))) != null) {
                if (substring.endsWith("Bytes")) {
                    String valueOf5 = String.valueOf(substring.substring(0, substring.length() - 5));
                    if (!hashMap.containsKey(valueOf5.length() != 0 ? "get".concat(valueOf5) : new String("get"))) {
                    }
                }
                String valueOf6 = String.valueOf(substring.substring(0, 1).toLowerCase());
                String valueOf7 = String.valueOf(substring.substring(1));
                String concat3 = valueOf7.length() != 0 ? valueOf6.concat(valueOf7) : new String(valueOf6);
                Method method4 = (Method) hashMap.get(substring.length() != 0 ? "get".concat(substring) : new String("get"));
                Method method5 = (Method) hashMap.get(substring.length() != 0 ? "has".concat(substring) : new String("has"));
                if (method4 != null) {
                    Object zzl = zzon.zzl(method4, zzprVar, new Object[0]);
                    if (method5 == null) {
                        if (zzl instanceof Boolean) {
                            if (((Boolean) zzl).booleanValue()) {
                                zzb(sb2, i10, zzd(concat3), zzl);
                            }
                        } else if (zzl instanceof Integer) {
                            if (((Integer) zzl).intValue() != 0) {
                                zzb(sb2, i10, zzd(concat3), zzl);
                            }
                        } else if (zzl instanceof Float) {
                            if (((Float) zzl).floatValue() != 0.0f) {
                                zzb(sb2, i10, zzd(concat3), zzl);
                            }
                        } else if (!(zzl instanceof Double)) {
                            if (zzl instanceof String) {
                                obj = "";
                            } else if (zzl instanceof zzns) {
                                obj = zzns.zzb;
                            } else if (!(zzl instanceof zzpr)) {
                                if ((zzl instanceof Enum) && ((Enum) zzl).ordinal() == 0) {
                                }
                                zzb(sb2, i10, zzd(concat3), zzl);
                            } else if (zzl != ((zzpr) zzl).zzi()) {
                                zzb(sb2, i10, zzd(concat3), zzl);
                            }
                            if (!zzl.equals(obj)) {
                                zzb(sb2, i10, zzd(concat3), zzl);
                            }
                        } else if (((Double) zzl).doubleValue() != 0.0d) {
                            zzb(sb2, i10, zzd(concat3), zzl);
                        }
                    } else if (((Boolean) zzon.zzl(method5, zzprVar, new Object[0])).booleanValue()) {
                        zzb(sb2, i10, zzd(concat3), zzl);
                    }
                }
            }
        }
        if (zzprVar instanceof zzol) {
            throw null;
        }
        zzqq zzqqVar = ((zzon) zzprVar).zzc;
        if (zzqqVar != null) {
            zzqqVar.zze(sb2, i10);
        }
    }

    private static final String zzd(String str) {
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
}
