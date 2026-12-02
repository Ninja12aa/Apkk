package M1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0134f {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f2073a;

    static {
        HashMap hashMap = new HashMap();
        f2073a = hashMap;
        hashMap.put(Boolean.class, new C0133e(0));
        hashMap.put(Integer.class, new C0133e(1));
        hashMap.put(Long.class, new C0133e(2));
        hashMap.put(Double.class, new C0133e(3));
        hashMap.put(String.class, new C0133e(4));
        hashMap.put(String[].class, new C0133e(5));
        hashMap.put(JSONArray.class, new C0133e(6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bundle a(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj != JSONObject.NULL) {
                if (obj instanceof JSONObject) {
                    bundle.putBundle(next, a((JSONObject) obj));
                } else {
                    C0133e c0133e = (C0133e) f2073a.get(obj.getClass());
                    if (c0133e != null) {
                        G5.i.e("key", next);
                        switch (c0133e.f2072a) {
                            case 0:
                                bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                                break;
                            case 1:
                                bundle.putInt(next, ((Integer) obj).intValue());
                                break;
                            case 2:
                                bundle.putLong(next, ((Long) obj).longValue());
                                break;
                            case 3:
                                bundle.putDouble(next, ((Double) obj).doubleValue());
                                break;
                            case 4:
                                bundle.putString(next, (String) obj);
                                break;
                            case 5:
                                throw new IllegalArgumentException("Unexpected type from JSON");
                            default:
                                JSONArray jSONArray = (JSONArray) obj;
                                ArrayList arrayList = new ArrayList();
                                if (jSONArray.length() == 0) {
                                    bundle.putStringArrayList(next, arrayList);
                                    break;
                                } else {
                                    int length = jSONArray.length();
                                    for (int i6 = 0; i6 < length; i6++) {
                                        Object obj2 = jSONArray.get(i6);
                                        if (obj2 instanceof String) {
                                            arrayList.add(obj2);
                                        } else {
                                            throw new IllegalArgumentException("Unexpected type in an array: " + obj2.getClass());
                                        }
                                    }
                                    bundle.putStringArrayList(next, arrayList);
                                    break;
                                }
                        }
                    } else {
                        throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
                    }
                }
            }
        }
        return bundle;
    }
}
