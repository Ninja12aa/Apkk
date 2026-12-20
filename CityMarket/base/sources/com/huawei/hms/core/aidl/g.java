package com.huawei.hms.core.aidl;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MessageCodec.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public final void a(f fVar, Field field, Bundle bundle) throws IllegalAccessException {
        String name = field.getName();
        Object objB = bundle.get(name);
        if (objB instanceof Bundle) {
            try {
                Bundle bundle2 = (Bundle) objB;
                int i10 = bundle2.getInt("_val_type_", -1);
                if (i10 == 1) {
                    objB = d(field.getGenericType(), bundle2);
                } else if (i10 == 0) {
                    objB = b((Bundle) objB, (f) field.getType().newInstance());
                }
            } catch (Exception unused) {
                Log.e("MessageCodec", "decode, read value of the field exception, field name: " + name);
                objB = null;
            }
        }
        if (objB != null) {
            boolean zIsAccessible = field.isAccessible();
            field.setAccessible(true);
            field.set(fVar, objB);
            field.setAccessible(zIsAccessible);
        }
    }

    public final f b(Bundle bundle, f fVar) {
        if (bundle == null) {
            return fVar;
        }
        bundle.setClassLoader(getClass().getClassLoader());
        for (Class<?> superclass = fVar.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (field.isAnnotationPresent(p373x8.a.class)) {
                    try {
                        a(fVar, field, bundle);
                    } catch (IllegalAccessException | IllegalArgumentException unused) {
                        Log.e("MessageCodec", "decode, set value of the field exception, field name:" + field.getName());
                    }
                }
            }
        }
        return fVar;
    }

    public final Bundle c(Bundle bundle, f fVar) {
        if (fVar == null) {
            return bundle;
        }
        for (Class<?> superclass = fVar.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (field.isAnnotationPresent(p373x8.a.class)) {
                    try {
                        boolean zIsAccessible = field.isAccessible();
                        field.setAccessible(true);
                        f(bundle, field.get(fVar), field.getName());
                        field.setAccessible(zIsAccessible);
                    } catch (IllegalAccessException | IllegalArgumentException unused) {
                        Log.e("MessageCodec", "encode, get value of the field exception, field name: " + field.getName());
                    }
                }
            }
        }
        return bundle;
    }

    public ArrayList d(Type type, Bundle bundle) throws InstantiationException {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle2 = bundle.getBundle("_next_item_"); bundle2 != null; bundle2 = bundle2.getBundle("_next_item_")) {
            Object obj = bundle2.get("_value_");
            if (obj.getClass().isPrimitive() || (obj instanceof String) || (obj instanceof Serializable)) {
                arrayList.add(obj);
            } else if (obj instanceof Bundle) {
                Bundle bundle3 = (Bundle) obj;
                int i10 = bundle3.getInt("_val_type_", -1);
                if (i10 == 1) {
                    throw new InstantiationException("Nested List can not be supported");
                }
                if (i10 != 0) {
                    throw new InstantiationException("Unknown type can not be supported");
                }
                arrayList.add(b(bundle3, (f) ((Class) ((ParameterizedType) type).getActualTypeArguments()[0]).newInstance()));
            } else {
                continue;
            }
        }
        return arrayList;
    }

    public void e(String str, List list, Bundle bundle) {
        Bundle bundle2 = null;
        for (Object obj : list) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
                bundle.putBundle(str, bundle2);
                bundle2.putInt("_val_type_", 1);
            }
            Bundle bundle3 = new Bundle();
            f(bundle3, obj, "_value_");
            bundle2.putBundle("_next_item_", bundle3);
            bundle2 = bundle3;
        }
    }

    public final void f(Bundle bundle, Object obj, String str) {
        if (obj == null) {
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            bundle.putShort(str, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            bundle.putFloat(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof CharSequence) {
            bundle.putCharSequence(str, (CharSequence) obj);
            return;
        }
        if (obj instanceof Parcelable) {
            bundle.putParcelable(str, (Parcelable) obj);
            return;
        }
        if (obj instanceof byte[]) {
            bundle.putByteArray(str, (byte[]) obj);
            return;
        }
        if (obj instanceof List) {
            e(str, (List) obj, bundle);
            return;
        }
        if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
            return;
        }
        if (!(obj instanceof f)) {
            Log.e("MessageCodec", "cannot support type, " + str);
        } else {
            Bundle bundle2 = new Bundle();
            c(bundle2, (f) obj);
            bundle2.putInt("_val_type_", 0);
            bundle.putBundle(str, bundle2);
        }
    }
}
