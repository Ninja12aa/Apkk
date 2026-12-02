package androidx.work;

import android.util.Log;
import j$.util.DesugarCollections;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    private static final String f4972b = i.f("Data");

    /* renamed from: c, reason: collision with root package name */
    public static final d f4973c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    Map f4974a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Map f4975a = new HashMap();

        public d a() {
            d dVar = new d(this.f4975a);
            d.n(dVar);
            return dVar;
        }

        public a b(String str, Object obj) {
            if (obj == null) {
                this.f4975a.put(str, null);
                return this;
            }
            Class<?> cls = obj.getClass();
            if (cls != Boolean.class && cls != Byte.class && cls != Integer.class && cls != Long.class && cls != Float.class && cls != Double.class && cls != String.class && cls != Boolean[].class && cls != Byte[].class && cls != Integer[].class && cls != Long[].class && cls != Float[].class && cls != Double[].class && cls != String[].class) {
                if (cls == boolean[].class) {
                    this.f4975a.put(str, d.a((boolean[]) obj));
                    return this;
                }
                if (cls == byte[].class) {
                    this.f4975a.put(str, d.b((byte[]) obj));
                    return this;
                }
                if (cls == int[].class) {
                    this.f4975a.put(str, d.e((int[]) obj));
                    return this;
                }
                if (cls == long[].class) {
                    this.f4975a.put(str, d.f((long[]) obj));
                    return this;
                }
                if (cls == float[].class) {
                    this.f4975a.put(str, d.d((float[]) obj));
                    return this;
                }
                if (cls == double[].class) {
                    this.f4975a.put(str, d.c((double[]) obj));
                    return this;
                }
                throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
            }
            this.f4975a.put(str, obj);
            return this;
        }

        public a c(d dVar) {
            d(dVar.f4974a);
            return this;
        }

        public a d(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                b((String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        public a e(String str, boolean z6) {
            this.f4975a.put(str, Boolean.valueOf(z6));
            return this;
        }

        public a f(String str, int i6) {
            this.f4975a.put(str, Integer.valueOf(i6));
            return this;
        }

        public a g(String str, long j6) {
            this.f4975a.put(str, Long.valueOf(j6));
            return this;
        }

        public a h(String str, String str2) {
            this.f4975a.put(str, str2);
            return this;
        }
    }

    public d(d dVar) {
        this.f4974a = new HashMap(dVar.f4974a);
    }

    public static Boolean[] a(boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i6 = 0; i6 < zArr.length; i6++) {
            boolArr[i6] = Boolean.valueOf(zArr[i6]);
        }
        return boolArr;
    }

    public static Byte[] b(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i6 = 0; i6 < bArr.length; i6++) {
            bArr2[i6] = Byte.valueOf(bArr[i6]);
        }
        return bArr2;
    }

    public static Double[] c(double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i6 = 0; i6 < dArr.length; i6++) {
            dArr2[i6] = Double.valueOf(dArr[i6]);
        }
        return dArr2;
    }

    public static Float[] d(float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i6 = 0; i6 < fArr.length; i6++) {
            fArr2[i6] = Float.valueOf(fArr[i6]);
        }
        return fArr2;
    }

    public static Integer[] e(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            numArr[i6] = Integer.valueOf(iArr[i6]);
        }
        return numArr;
    }

    public static Long[] f(long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i6 = 0; i6 < jArr.length; i6++) {
            lArr[i6] = Long.valueOf(jArr[i6]);
        }
        return lArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        if (r3 != null) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d g(byte[] bArr) {
        Throwable th;
        ObjectInputStream objectInputStream;
        Throwable e6;
        if (bArr.length <= 10240) {
            HashMap hashMap = new HashMap();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream2 = null;
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        for (int readInt = objectInputStream.readInt(); readInt > 0; readInt--) {
                            hashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                        }
                    } catch (IOException e7) {
                        e6 = e7;
                        Log.e(f4972b, "Error in Data#fromByteArray: ", e6);
                    } catch (ClassNotFoundException e8) {
                        e6 = e8;
                        Log.e(f4972b, "Error in Data#fromByteArray: ", e6);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException e9) {
                            Log.e(f4972b, "Error in Data#fromByteArray: ", e9);
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e10) {
                        Log.e(f4972b, "Error in Data#fromByteArray: ", e10);
                        throw th;
                    }
                }
            } catch (IOException e11) {
                e = e11;
                Throwable th3 = e;
                objectInputStream = null;
                e6 = th3;
                Log.e(f4972b, "Error in Data#fromByteArray: ", e6);
            } catch (ClassNotFoundException e12) {
                e = e12;
                Throwable th32 = e;
                objectInputStream = null;
                e6 = th32;
                Log.e(f4972b, "Error in Data#fromByteArray: ", e6);
            } catch (Throwable th4) {
                th = th4;
                if (0 != 0) {
                }
                byteArrayInputStream.close();
                throw th;
            }
            try {
                objectInputStream.close();
            } catch (IOException e13) {
                Log.e(f4972b, "Error in Data#fromByteArray: ", e13);
            }
            try {
                byteArrayInputStream.close();
            } catch (IOException e14) {
                Log.e(f4972b, "Error in Data#fromByteArray: ", e14);
            }
            return new d(hashMap);
        }
        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
    }

    public static byte[] n(d dVar) {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e6) {
            e = e6;
        }
        try {
            objectOutputStream.writeInt(dVar.m());
            for (Map.Entry entry : dVar.f4974a.entrySet()) {
                objectOutputStream.writeUTF((String) entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            try {
                objectOutputStream.close();
            } catch (IOException e7) {
                Log.e(f4972b, "Error in Data#toByteArray: ", e7);
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e8) {
                Log.e(f4972b, "Error in Data#toByteArray: ", e8);
            }
            if (byteArrayOutputStream.size() <= 10240) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        } catch (IOException e9) {
            e = e9;
            objectOutputStream2 = objectOutputStream;
            Log.e(f4972b, "Error in Data#toByteArray: ", e);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e10) {
                    Log.e(f4972b, "Error in Data#toByteArray: ", e10);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e11) {
                Log.e(f4972b, "Error in Data#toByteArray: ", e11);
            }
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream2 = objectOutputStream;
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e12) {
                    Log.e(f4972b, "Error in Data#toByteArray: ", e12);
                }
            }
            try {
                byteArrayOutputStream.close();
                throw th;
            } catch (IOException e13) {
                Log.e(f4972b, "Error in Data#toByteArray: ", e13);
                throw th;
            }
        }
    }

    public boolean equals(Object obj) {
        boolean z6;
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        Set<String> keySet = this.f4974a.keySet();
        if (!keySet.equals(dVar.f4974a.keySet())) {
            return false;
        }
        for (String str : keySet) {
            Object obj2 = this.f4974a.get(str);
            Object obj3 = dVar.f4974a.get(str);
            if (obj2 != null && obj3 != null) {
                if ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) {
                    z6 = Arrays.deepEquals((Object[]) obj2, (Object[]) obj3);
                } else {
                    z6 = obj2.equals(obj3);
                }
            } else if (obj2 == obj3) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z6) {
                return false;
            }
        }
        return true;
    }

    public boolean h(String str, boolean z6) {
        Object obj = this.f4974a.get(str);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return z6;
    }

    public int hashCode() {
        return this.f4974a.hashCode() * 31;
    }

    public int i(String str, int i6) {
        Object obj = this.f4974a.get(str);
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return i6;
    }

    public Map j() {
        return DesugarCollections.unmodifiableMap(this.f4974a);
    }

    public long k(String str, long j6) {
        Object obj = this.f4974a.get(str);
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        return j6;
    }

    public String l(String str) {
        Object obj = this.f4974a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public int m() {
        return this.f4974a.size();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        if (!this.f4974a.isEmpty()) {
            for (String str : this.f4974a.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = this.f4974a.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public d(Map map) {
        this.f4974a = new HashMap(map);
    }
}
