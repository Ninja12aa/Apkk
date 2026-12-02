package com.huawei.location.utils;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.secure.android.common.util.SafeBase64;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class yn {
    public static String Vw(IMessageEntity iMessageEntity) {
        String str;
        JSONObject jSONObject = new JSONObject();
        for (Class<?> cls = iMessageEntity.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                for (Field field : cls.getDeclaredFields()) {
                    if (field.isAnnotationPresent(Packed.class)) {
                        boolean isAccessible = field.isAccessible();
                        field.setAccessible(true);
                        String name = field.getName();
                        Object obj = field.get(iMessageEntity);
                        field.setAccessible(isAccessible);
                        yn(name, obj, jSONObject);
                    }
                }
            } catch (IllegalAccessException unused) {
                str = "catch IllegalAccessException";
                LogLocation.e("JsonUtil", str);
                return jSONObject.toString();
            } catch (SecurityException unused2) {
                str = "catch SecurityException";
                LogLocation.e("JsonUtil", str);
                return jSONObject.toString();
            } catch (JSONException unused3) {
                str = "catch JSONException";
                LogLocation.e("JsonUtil", str);
                return jSONObject.toString();
            }
        }
        return jSONObject.toString();
    }

    private static Map Vw(Type type, JSONObject jSONObject) throws JSONException, IllegalAccessException, InstantiationException {
        Class cls = (Class) ((ParameterizedType) type).getActualTypeArguments()[1];
        JSONArray jSONArray = new JSONArray(jSONObject.getString("_map_"));
        HashMap hashMap = new HashMap();
        for (int i = 0; i < jSONArray.length(); i += 2) {
            Object newInstance = cls.newInstance();
            if (newInstance instanceof IMessageEntity) {
                hashMap.put(jSONArray.get(i), yn(jSONArray.getString(i + 1), (IMessageEntity) newInstance));
            } else {
                hashMap.put(jSONArray.get(i), jSONArray.get(i + 1));
            }
        }
        return hashMap;
    }

    public static IMessageEntity yn(String str, IMessageEntity iMessageEntity) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            for (Class<?> cls = iMessageEntity.getClass(); cls != null; cls = cls.getSuperclass()) {
                for (Field field : cls.getDeclaredFields()) {
                    if (field.isAnnotationPresent(Packed.class)) {
                        try {
                            yn(iMessageEntity, field, jSONObject);
                        } catch (IllegalAccessException unused) {
                            LogLocation.e("JsonUtil", "jsonToEntity, set value of the field exception, field name:" + field.getName());
                        }
                    }
                }
            }
        } catch (Exception unused2) {
            LogLocation.e("JsonUtil", "catch Exception when parse jsonString");
        }
        return iMessageEntity;
    }

    private static String yn(IMessageEntity iMessageEntity) throws IllegalAccessException, JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Class<?> cls = iMessageEntity.getClass(); cls != null; cls = cls.getSuperclass()) {
            for (Field field : cls.getDeclaredFields()) {
                if (field.isAnnotationPresent(Packed.class)) {
                    boolean isAccessible = field.isAccessible();
                    field.setAccessible(true);
                    String name = field.getName();
                    Object obj = field.get(iMessageEntity);
                    field.setAccessible(isAccessible);
                    yn(name, obj, jSONObject);
                }
            }
        }
        return jSONObject.toString();
    }

    private static List<Object> yn(Type type, JSONObject jSONObject) throws JSONException, IllegalAccessException, InstantiationException {
        int i = jSONObject.getInt("_list_size_");
        int i2 = jSONObject.getInt("_val_type_");
        ArrayList arrayList = new ArrayList(i);
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = jSONObject.get("_list_item_" + i3);
            if (i2 == 0 && (type instanceof ParameterizedType)) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    Object newInstance = ((Class) type2).newInstance();
                    if ((newInstance instanceof IMessageEntity) && (obj instanceof String)) {
                        obj = yn((String) obj, (IMessageEntity) newInstance);
                        arrayList.add(obj);
                    }
                }
            } else {
                if (i2 != 1) {
                    LogLocation.d("JsonUtil", "readList");
                }
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private static boolean yn(String str, Object obj, JSONObject jSONObject) throws JSONException, IllegalAccessException {
        if (!(obj instanceof String)) {
            if (obj instanceof Integer) {
                jSONObject.put(str, ((Integer) obj).intValue());
            } else if (!(obj instanceof Short) && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Boolean) && !(obj instanceof JSONObject)) {
                if (obj instanceof byte[]) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("_val_type_", 2);
                    jSONObject2.put("_byte_", SafeBase64.encode((byte[]) obj, 2));
                    jSONObject.put(str, jSONObject2);
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("_val_type_", 1);
                    jSONObject3.put("_list_size_", list.size());
                    for (int i = 0; i < list.size(); i++) {
                        yn("_list_item_" + i, list.get(i), jSONObject3);
                        if (list.get(i) instanceof IMessageEntity) {
                            jSONObject3.put("_val_type_", 0);
                        }
                    }
                    jSONObject.put(str, jSONObject3);
                } else if (obj instanceof Map) {
                    JSONArray jSONArray = new JSONArray();
                    for (Object obj2 : ((Map) obj).entrySet()) {
                        if (obj2 instanceof Map.Entry) {
                            Object key = ((Map.Entry) obj2).getKey();
                            if (key instanceof IMessageEntity) {
                                key = yn((IMessageEntity) key);
                            }
                            jSONArray.put(key);
                        }
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("_val_type_", 3);
                    jSONObject4.put("_map_", jSONArray.toString());
                    jSONObject.put(str, jSONObject4);
                } else {
                    if (obj instanceof IMessageEntity) {
                        try {
                            jSONObject.put(str, yn((IMessageEntity) obj));
                        } catch (IllegalAccessException unused) {
                            LogLocation.e("JsonUtil", "IllegalAccessException ");
                        }
                    }
                    return false;
                }
            }
            return true;
        }
        jSONObject.put(str, obj);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void yn(IMessageEntity iMessageEntity, Field field, JSONObject jSONObject) throws JSONException, IllegalAccessException {
        Object obj;
        String name = field.getName();
        Object obj2 = null;
        if (!jSONObject.has(name)) {
            String str = "header";
            if (!jSONObject.has("header") || !jSONObject.getJSONObject("header").has(name)) {
                str = SDKConstants.PARAM_A2U_BODY;
                if (!jSONObject.has(SDKConstants.PARAM_A2U_BODY) || !jSONObject.getJSONObject(SDKConstants.PARAM_A2U_BODY).has(name)) {
                    obj = null;
                    if (obj != null) {
                        try {
                            if (field.getType().getName().startsWith("com.huawei") && (field.getType().newInstance() instanceof IMessageEntity) && (obj instanceof String)) {
                                obj2 = yn((String) obj, (IMessageEntity) field.getType().newInstance());
                            } else if ((obj instanceof JSONObject) && ((JSONObject) obj).has("_val_type_")) {
                                int i = ((JSONObject) obj).getInt("_val_type_");
                                if (i != 1 && i != 0) {
                                    if (i == 2) {
                                        obj2 = SafeBase64.decode(((JSONObject) obj).getString("_byte_"), 2);
                                    } else if (i == 3) {
                                        obj2 = Vw(field.getGenericType(), (JSONObject) obj);
                                    } else {
                                        LogLocation.e("JsonUtil", "cannot support type : " + i);
                                    }
                                }
                                obj2 = yn(field.getGenericType(), (JSONObject) obj);
                            } else {
                                obj2 = obj;
                            }
                        } catch (InstantiationException unused) {
                            LogLocation.e("JsonUtil", "catch InstantiationException");
                        }
                    }
                    if (obj2 == null) {
                        boolean isAccessible = field.isAccessible();
                        field.setAccessible(true);
                        field.set(iMessageEntity, obj2);
                        field.setAccessible(isAccessible);
                        return;
                    }
                    return;
                }
            }
            jSONObject = jSONObject.getJSONObject(str);
        }
        obj = jSONObject.get(name);
        if (obj != null) {
        }
        if (obj2 == null) {
        }
    }
}
