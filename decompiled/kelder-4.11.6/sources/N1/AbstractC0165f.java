package N1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: N1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0165f {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f2642a;

    static {
        HashMap hashMap = new HashMap();
        f2642a = hashMap;
        hashMap.put(Boolean.class, new C0164e(0));
        hashMap.put(Integer.class, new C0164e(1));
        hashMap.put(Long.class, new C0164e(2));
        hashMap.put(Double.class, new C0164e(3));
        hashMap.put(String.class, new C0164e(4));
        hashMap.put(String[].class, new C0164e(5));
        hashMap.put(JSONArray.class, new C0164e(6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bundle a(JSONObject jsonObject) {
        kotlin.jvm.internal.l.f(jsonObject, "jsonObject");
        Bundle bundle = new Bundle();
        Iterator<String> keys = jsonObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            Object obj = jsonObject.get(key);
            if (obj != JSONObject.NULL) {
                if (!(obj instanceof JSONObject)) {
                    C0164e c0164e = (C0164e) f2642a.get(obj.getClass());
                    if (c0164e == null) {
                        throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
                    }
                    kotlin.jvm.internal.l.e(key, "key");
                    switch (c0164e.f2641a) {
                        case 0:
                            bundle.putBoolean(key, ((Boolean) obj).booleanValue());
                            break;
                        case 1:
                            bundle.putInt(key, ((Integer) obj).intValue());
                            break;
                        case 2:
                            bundle.putLong(key, ((Long) obj).longValue());
                            break;
                        case 3:
                            bundle.putDouble(key, ((Double) obj).doubleValue());
                            break;
                        case 4:
                            bundle.putString(key, (String) obj);
                            break;
                        case 5:
                            throw new IllegalArgumentException("Unexpected type from JSON");
                        default:
                            JSONArray jSONArray = (JSONArray) obj;
                            ArrayList arrayList = new ArrayList();
                            if (jSONArray.length() == 0) {
                                bundle.putStringArrayList(key, arrayList);
                                break;
                            } else {
                                int length = jSONArray.length();
                                for (int i5 = 0; i5 < length; i5++) {
                                    Object obj2 = jSONArray.get(i5);
                                    if (!(obj2 instanceof String)) {
                                        throw new IllegalArgumentException("Unexpected type in an array: " + obj2.getClass());
                                    }
                                    arrayList.add(obj2);
                                }
                                bundle.putStringArrayList(key, arrayList);
                                break;
                            }
                    }
                } else {
                    bundle.putBundle(key, a((JSONObject) obj));
                }
            }
        }
        return bundle;
    }
}
