package com.huawei.hms.utils;

import android.text.TextUtils;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.support.log.common.Base64;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class JsonUtil {

    /* JADX INFO: renamed from: com.huawei.hms.utils.JsonUtil$1, reason: invalid class name */
    class AnonymousClass1 implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Field f23057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f23058b;

        public AnonymousClass1(Field field, boolean z10) {
            this.f23057a = field;
            this.f23058b = z10;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            this.f23057a.setAccessible(this.f23058b);
            return null;
        }
    }

    public static String a(f fVar) throws IllegalAccessException, JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Class<?> superclass = fVar.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (field.isAnnotationPresent(a.class)) {
                    boolean zIsAccessible = field.isAccessible();
                    AccessController.doPrivileged(new AnonymousClass1(field, true));
                    String name = field.getName();
                    Object obj = field.get(fVar);
                    AccessController.doPrivileged(new AnonymousClass1(field, zIsAccessible));
                    d(obj, name, jSONObject);
                }
            }
        }
        return jSONObject.toString();
    }

    public static ArrayList b(Type type, JSONObject jSONObject) throws JSONException {
        int i10 = jSONObject.getInt("_list_size_");
        int i11 = jSONObject.getInt("_val_type_");
        ArrayList arrayList = new ArrayList(i10);
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = jSONObject.get("_list_item_" + i12);
            if (i11 == 0) {
                arrayList.add(jsonToEntity((String) obj, (f) ((Class) ((ParameterizedType) type).getActualTypeArguments()[0]).newInstance()));
            } else if (i11 == 1) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void c(f fVar, Field field, JSONObject jSONObject) throws JSONException, IllegalAccessException {
        Object obj;
        String name = field.getName();
        Object objB = null;
        if (jSONObject.has(name)) {
            obj = jSONObject.get(name);
        } else if (jSONObject.has("header") && jSONObject.getJSONObject("header").has(name)) {
            obj = jSONObject.getJSONObject("header").get(name);
        } else {
            obj = (jSONObject.has("body") && jSONObject.getJSONObject("body").has(name)) ? jSONObject.getJSONObject("body").get(name) : null;
        }
        if (obj != null) {
            try {
                if (field.getType().getName().startsWith("com.huawei") && (field.getType().newInstance() instanceof f)) {
                    objB = jsonToEntity((String) obj, (f) field.getType().newInstance());
                } else if ((obj instanceof JSONObject) && ((JSONObject) obj).has("_val_type_")) {
                    int i10 = ((JSONObject) obj).getInt("_val_type_");
                    if (i10 == 1 || i10 == 0) {
                        objB = b(field.getGenericType(), (JSONObject) obj);
                    } else if (i10 == 2) {
                        try {
                            objB = Base64.decode(((JSONObject) obj).getString("_byte_"));
                        } catch (IllegalArgumentException e10) {
                            HMSLog.e("JsonUtil", "readByte failed : " + e10.getMessage());
                        }
                    } else if (i10 == 3) {
                        objB = e(field.getGenericType(), (JSONObject) obj);
                    } else {
                        HMSLog.e("JsonUtil", "cannot support type : " + i10);
                    }
                } else {
                    objB = obj;
                }
            } catch (InstantiationException unused) {
                HMSLog.e("JsonUtil", "InstantiationException  ");
            }
        }
        if (objB != null) {
            boolean zIsAccessible = field.isAccessible();
            AccessController.doPrivileged(new AnonymousClass1(field, true));
            field.set(fVar, objB);
            AccessController.doPrivileged(new AnonymousClass1(field, zIsAccessible));
        }
    }

    @Deprecated
    public static String createJsonString(f fVar) {
        if (fVar == null) {
            HMSLog.e("JsonUtil", "createJsonString error, the input IMessageEntity is null");
            return "";
        }
        try {
            return a(fVar);
        } catch (IllegalAccessException e10) {
            HMSLog.e("JsonUtil", "catch IllegalAccessException " + e10.getMessage());
            return "";
        } catch (JSONException e11) {
            HMSLog.e("JsonUtil", "catch JSONException " + e11.getMessage());
            return "";
        }
    }

    public static void d(Object obj, String str, JSONObject jSONObject) throws JSONException {
        if (obj instanceof String) {
            jSONObject.put(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            jSONObject.put(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            jSONObject.put(str, (Short) obj);
            return;
        }
        if (obj instanceof Long) {
            jSONObject.put(str, (Long) obj);
            return;
        }
        if (obj instanceof Float) {
            jSONObject.put(str, (Float) obj);
            return;
        }
        if (obj instanceof Double) {
            jSONObject.put(str, (Double) obj);
            return;
        }
        if (obj instanceof Boolean) {
            jSONObject.put(str, (Boolean) obj);
            return;
        }
        if (obj instanceof JSONObject) {
            jSONObject.put(str, (JSONObject) obj);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("_val_type_", 2);
            try {
                jSONObject2.put("_byte_", Base64.encode(bArr));
            } catch (IllegalArgumentException e10) {
                HMSLog.e("JsonUtil", "writeByte failed : " + e10.getMessage());
            }
            jSONObject.put(str, jSONObject2);
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("_val_type_", 1);
            jSONObject3.put("_list_size_", list.size());
            for (int i10 = 0; i10 < list.size(); i10++) {
                d(list.get(i10), Dc.a.k(i10, "_list_item_"), jSONObject3);
                if (list.get(i10) instanceof f) {
                    jSONObject3.put("_val_type_", 0);
                }
            }
            jSONObject.put(str, jSONObject3);
            return;
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof f) {
                try {
                    jSONObject.put(str, a((f) obj));
                    return;
                } catch (IllegalAccessException e11) {
                    HMSLog.e("JsonUtil", "IllegalAccessException , " + e11);
                    return;
                }
            }
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof f) {
                jSONArray.put(a((f) key));
            } else {
                jSONArray.put(key);
            }
            if (value instanceof f) {
                jSONArray.put(a((f) value));
            } else {
                jSONArray.put(value);
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("_val_type_", 3);
        jSONObject4.put("_map_", jSONArray.toString());
        jSONObject.put(str, jSONObject4);
    }

    public static HashMap e(Type type, JSONObject jSONObject) {
        Class cls = (Class) ((ParameterizedType) type).getActualTypeArguments()[1];
        JSONArray jSONArray = new JSONArray(jSONObject.getString("_map_"));
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < jSONArray.length(); i10 += 2) {
            if (cls.newInstance() instanceof f) {
                map.put(jSONArray.get(i10), jsonToEntity(jSONArray.getString(i10 + 1), (f) cls.newInstance()));
            } else {
                map.put(jSONArray.get(i10), jSONArray.get(i10 + 1));
            }
        }
        return map;
    }

    public static Object getInfoFromJsonobject(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.has(str2)) {
                    return null;
                }
                Object obj = jSONObject.get(str2);
                if (obj instanceof String) {
                    return obj;
                }
            } catch (JSONException unused) {
                HMSLog.e("JsonUtil", "getInfoFromJsonobject:parser json error :" + str2);
            }
        }
        return null;
    }

    public static int getIntValue(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return -1;
        }
        return jSONObject.getInt(str);
    }

    public static String getStringValue(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }

    @Deprecated
    public static f jsonToEntity(String str, f fVar) {
        Class<? super Object> superclass;
        if (fVar == null) {
            return null;
        }
        try {
            Class<?> cls = fVar.getClass();
            JSONObject jSONObject = new JSONObject(str);
            while (cls != null) {
                Field[] declaredFields = cls.getDeclaredFields();
                if (declaredFields == null) {
                    superclass = cls.getSuperclass();
                } else {
                    for (Field field : declaredFields) {
                        if (field.isAnnotationPresent(a.class)) {
                            try {
                                c(fVar, field, jSONObject);
                            } catch (IllegalAccessException unused) {
                                HMSLog.e("JsonUtil", "jsonToEntity, set value of the field exception, field name:" + field.getName());
                            }
                        }
                    }
                    superclass = cls.getSuperclass();
                }
                cls = superclass;
            }
        } catch (JSONException e10) {
            HMSLog.e("JsonUtil", "catch JSONException when parse jsonString" + e10.getMessage());
        }
        return fVar;
    }
}
