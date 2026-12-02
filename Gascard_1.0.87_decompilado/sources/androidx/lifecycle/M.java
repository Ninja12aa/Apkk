package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import s5.C1678f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M {

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f5996f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f5997a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f5998b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f5999c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f6000d;

    /* renamed from: e, reason: collision with root package name */
    public final M0.d f6001e;

    public M(HashMap hashMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f5997a = linkedHashMap;
        this.f5998b = new LinkedHashMap();
        this.f5999c = new LinkedHashMap();
        this.f6000d = new LinkedHashMap();
        this.f6001e = new B0.N(1, this);
        linkedHashMap.putAll(hashMap);
    }

    public static Bundle a(M m6) {
        LinkedHashMap linkedHashMap = m6.f5997a;
        Iterator it = t5.s.h(m6.f5998b).entrySet().iterator();
        while (true) {
            D d6 = null;
            int i6 = 0;
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                Bundle a6 = ((M0.d) entry.getValue()).a();
                G5.i.f("key", str);
                if (a6 != null) {
                    while (i6 < 29) {
                        Class cls = f5996f[i6];
                        G5.i.c(cls);
                        if (!cls.isInstance(a6)) {
                            i6++;
                        }
                    }
                    throw new IllegalArgumentException("Can't put value with type " + a6.getClass() + " into saved state");
                }
                Object obj = m6.f5999c.get(str);
                if (obj instanceof D) {
                    d6 = (D) obj;
                }
                if (d6 != null) {
                    d6.l(a6);
                } else {
                    linkedHashMap.put(str, a6);
                }
                S5.q qVar = (S5.q) m6.f6000d.get(str);
                if (qVar != null) {
                    ((S5.s) qVar).a(a6);
                }
            } else {
                Set<String> keySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(keySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str2 : keySet) {
                    arrayList.add(str2);
                    arrayList2.add(linkedHashMap.get(str2));
                }
                C1678f[] c1678fArr = {new C1678f("keys", arrayList), new C1678f("values", arrayList2)};
                Bundle bundle = new Bundle(2);
                while (i6 < 2) {
                    C1678f c1678f = c1678fArr[i6];
                    String str3 = (String) c1678f.f12839H;
                    Object obj2 = c1678f.f12840L;
                    if (obj2 == null) {
                        bundle.putString(str3, null);
                    } else if (obj2 instanceof Boolean) {
                        bundle.putBoolean(str3, ((Boolean) obj2).booleanValue());
                    } else if (obj2 instanceof Byte) {
                        bundle.putByte(str3, ((Number) obj2).byteValue());
                    } else if (obj2 instanceof Character) {
                        bundle.putChar(str3, ((Character) obj2).charValue());
                    } else if (obj2 instanceof Double) {
                        bundle.putDouble(str3, ((Number) obj2).doubleValue());
                    } else if (obj2 instanceof Float) {
                        bundle.putFloat(str3, ((Number) obj2).floatValue());
                    } else if (obj2 instanceof Integer) {
                        bundle.putInt(str3, ((Number) obj2).intValue());
                    } else if (obj2 instanceof Long) {
                        bundle.putLong(str3, ((Number) obj2).longValue());
                    } else if (obj2 instanceof Short) {
                        bundle.putShort(str3, ((Number) obj2).shortValue());
                    } else if (obj2 instanceof Bundle) {
                        bundle.putBundle(str3, (Bundle) obj2);
                    } else if (obj2 instanceof CharSequence) {
                        bundle.putCharSequence(str3, (CharSequence) obj2);
                    } else if (obj2 instanceof Parcelable) {
                        bundle.putParcelable(str3, (Parcelable) obj2);
                    } else if (obj2 instanceof boolean[]) {
                        bundle.putBooleanArray(str3, (boolean[]) obj2);
                    } else if (obj2 instanceof byte[]) {
                        bundle.putByteArray(str3, (byte[]) obj2);
                    } else if (obj2 instanceof char[]) {
                        bundle.putCharArray(str3, (char[]) obj2);
                    } else if (obj2 instanceof double[]) {
                        bundle.putDoubleArray(str3, (double[]) obj2);
                    } else if (obj2 instanceof float[]) {
                        bundle.putFloatArray(str3, (float[]) obj2);
                    } else if (obj2 instanceof int[]) {
                        bundle.putIntArray(str3, (int[]) obj2);
                    } else if (obj2 instanceof long[]) {
                        bundle.putLongArray(str3, (long[]) obj2);
                    } else if (obj2 instanceof short[]) {
                        bundle.putShortArray(str3, (short[]) obj2);
                    } else if (obj2 instanceof Object[]) {
                        Class<?> componentType = obj2.getClass().getComponentType();
                        G5.i.c(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str3, (Parcelable[]) obj2);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str3, (String[]) obj2);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str3, (CharSequence[]) obj2);
                        } else if (Serializable.class.isAssignableFrom(componentType)) {
                            bundle.putSerializable(str3, (Serializable) obj2);
                        } else {
                            throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str3 + '\"');
                        }
                    } else if (obj2 instanceof Serializable) {
                        bundle.putSerializable(str3, (Serializable) obj2);
                    } else if (obj2 instanceof IBinder) {
                        bundle.putBinder(str3, (IBinder) obj2);
                    } else if (obj2 instanceof Size) {
                        bundle.putSize(str3, (Size) obj2);
                    } else if (obj2 instanceof SizeF) {
                        bundle.putSizeF(str3, (SizeF) obj2);
                    } else {
                        throw new IllegalArgumentException("Illegal value type " + obj2.getClass().getCanonicalName() + " for key \"" + str3 + '\"');
                    }
                    i6++;
                }
                return bundle;
            }
        }
    }

    public M() {
        this.f5997a = new LinkedHashMap();
        this.f5998b = new LinkedHashMap();
        this.f5999c = new LinkedHashMap();
        this.f6000d = new LinkedHashMap();
        this.f6001e = new B0.N(1, this);
    }
}
