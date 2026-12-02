package D3;

import B.AbstractC0025m0;
import O2.R6;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.T;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f747a;

    /* renamed from: b, reason: collision with root package name */
    public Object f748b;

    public /* synthetic */ b(char c6, int i6) {
        this.f747a = i6;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, D3.b] */
    public static b b() {
        ?? obj = new Object();
        obj.f748b = e.DEFAULT;
        return obj;
    }

    public a a() {
        return new a(this.f747a, (e) this.f748b);
    }

    public HashMap c(ILogger iLogger, Map map) {
        HashMap hashMap = new HashMap();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                hashMap.put(obj.toString(), d(iLogger, obj2));
            } else {
                hashMap.put(obj.toString(), null);
            }
        }
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    public Object d(ILogger iLogger, Object obj) {
        Object h6;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return obj.toString();
        }
        if (obj instanceof Number) {
            return obj;
        }
        if (obj instanceof Boolean) {
            return obj;
        }
        if (obj instanceof String) {
            return obj;
        }
        if (obj instanceof Locale) {
            return obj.toString();
        }
        if (obj instanceof AtomicIntegerArray) {
            return io.sentry.util.e.a((AtomicIntegerArray) obj);
        }
        if (obj instanceof AtomicBoolean) {
            return Boolean.valueOf(((AtomicBoolean) obj).get());
        }
        if (obj instanceof URI) {
            return obj.toString();
        }
        if (obj instanceof InetAddress) {
            return obj.toString();
        }
        if (obj instanceof UUID) {
            return obj.toString();
        }
        if (obj instanceof Currency) {
            return obj.toString();
        }
        if (obj instanceof Calendar) {
            return io.sentry.util.e.b((Calendar) obj);
        }
        if (obj.getClass().isEnum()) {
            return obj.toString();
        }
        if (((HashSet) this.f748b) == null) {
            this.f748b = new HashSet();
        }
        HashSet hashSet = (HashSet) this.f748b;
        if (hashSet.contains(obj)) {
            iLogger.r(SentryLevel.INFO, "Cyclic reference detected. Calling toString() on object.", new Object[0]);
            return obj.toString();
        }
        hashSet.add(obj);
        try {
            if (hashSet.size() > this.f747a) {
                hashSet.remove(obj);
                iLogger.r(SentryLevel.INFO, "Max depth exceeded. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            try {
                if (obj.getClass().isArray()) {
                    h6 = new ArrayList();
                    for (Object obj2 : (Object[]) obj) {
                        h6.add(d(iLogger, obj2));
                    }
                } else if (obj instanceof Collection) {
                    h6 = new ArrayList();
                    Iterator it = ((Collection) obj).iterator();
                    while (it.hasNext()) {
                        h6.add(d(iLogger, it.next()));
                    }
                } else if (obj instanceof Map) {
                    h6 = c(iLogger, (Map) obj);
                } else {
                    h6 = h(iLogger, obj);
                    if (h6.isEmpty()) {
                        h6 = obj.toString();
                    }
                }
                hashSet.remove(obj);
                return h6;
            } catch (Exception e5) {
                iLogger.E(SentryLevel.INFO, "Not serializing object due to throwing sub-path.", e5);
                hashSet.remove(obj);
                return null;
            }
        } catch (Throwable th) {
            hashSet.remove(obj);
            throw th;
        }
    }

    public void e(V0.a aVar, ILogger iLogger, Object obj) {
        if (obj == null) {
            aVar.W();
            return;
        }
        if (obj instanceof Character) {
            aVar.q(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            aVar.q((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            aVar.I(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Number) {
            aVar.k((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            try {
                aVar.q(R6.d(((Date) obj).getTime()));
                return;
            } catch (Exception e5) {
                iLogger.E(SentryLevel.ERROR, "Error when serializing Date", e5);
                aVar.W();
                return;
            }
        }
        if (obj instanceof TimeZone) {
            try {
                aVar.q(((TimeZone) obj).getID());
                return;
            } catch (Exception e6) {
                iLogger.E(SentryLevel.ERROR, "Error when serializing TimeZone", e6);
                aVar.W();
                return;
            }
        }
        if (obj instanceof T) {
            ((T) obj).serialize(aVar, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            f(aVar, iLogger, (Collection) obj);
            return;
        }
        int i6 = 0;
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            ArrayList arrayList = new ArrayList(zArr.length);
            int length = zArr.length;
            while (i6 < length) {
                arrayList.add(Boolean.valueOf(zArr[i6]));
                i6++;
            }
            f(aVar, iLogger, arrayList);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            ArrayList arrayList2 = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i6 < length2) {
                arrayList2.add(Byte.valueOf(bArr[i6]));
                i6++;
            }
            f(aVar, iLogger, arrayList2);
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            ArrayList arrayList3 = new ArrayList(sArr.length);
            int length3 = sArr.length;
            while (i6 < length3) {
                arrayList3.add(Short.valueOf(sArr[i6]));
                i6++;
            }
            f(aVar, iLogger, arrayList3);
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            ArrayList arrayList4 = new ArrayList(cArr.length);
            int length4 = cArr.length;
            while (i6 < length4) {
                arrayList4.add(Character.valueOf(cArr[i6]));
                i6++;
            }
            f(aVar, iLogger, arrayList4);
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            ArrayList arrayList5 = new ArrayList(iArr.length);
            int length5 = iArr.length;
            while (i6 < length5) {
                arrayList5.add(Integer.valueOf(iArr[i6]));
                i6++;
            }
            f(aVar, iLogger, arrayList5);
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            ArrayList arrayList6 = new ArrayList(jArr.length);
            int length6 = jArr.length;
            while (i6 < length6) {
                arrayList6.add(Long.valueOf(jArr[i6]));
                i6++;
            }
            f(aVar, iLogger, arrayList6);
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            ArrayList arrayList7 = new ArrayList(fArr.length);
            int length7 = fArr.length;
            while (i6 < length7) {
                arrayList7.add(Float.valueOf(fArr[i6]));
                i6++;
            }
            f(aVar, iLogger, arrayList7);
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            ArrayList arrayList8 = new ArrayList(dArr.length);
            int length8 = dArr.length;
            while (i6 < length8) {
                arrayList8.add(Double.valueOf(dArr[i6]));
                i6++;
            }
            f(aVar, iLogger, arrayList8);
            return;
        }
        if (obj.getClass().isArray()) {
            f(aVar, iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            g(aVar, iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            aVar.q(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            f(aVar, iLogger, io.sentry.util.e.a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            aVar.I(((AtomicBoolean) obj).get());
            return;
        }
        if (obj instanceof URI) {
            aVar.q(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            aVar.q(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            aVar.q(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            aVar.q(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            g(aVar, iLogger, io.sentry.util.e.b((Calendar) obj));
            return;
        }
        if (obj.getClass().isEnum()) {
            aVar.q(obj.toString());
            return;
        }
        try {
            if (((b) this.f748b) == null) {
                this.f748b = new b((char) 0, this.f747a);
            }
            e(aVar, iLogger, ((b) this.f748b).d(iLogger, obj));
        } catch (Exception e7) {
            iLogger.E(SentryLevel.ERROR, "Failed serializing unknown object.", e7);
            aVar.q("[OBJECT]");
        }
    }

    public void f(V0.a aVar, ILogger iLogger, Collection collection) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) aVar.f4558L;
        cVar.C();
        cVar.a();
        int i6 = cVar.f10446M;
        int[] iArr = cVar.f10445L;
        if (i6 == iArr.length) {
            cVar.f10445L = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = cVar.f10445L;
        int i7 = cVar.f10446M;
        cVar.f10446M = i7 + 1;
        iArr2[i7] = 1;
        cVar.f10444H.write(91);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            e(aVar, iLogger, it.next());
        }
        cVar.b(1, 2, ']');
    }

    public void g(V0.a aVar, ILogger iLogger, Map map) {
        aVar.d();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                aVar.H((String) obj);
                e(aVar, iLogger, map.get(obj));
            }
        }
        aVar.f();
    }

    public HashMap h(ILogger iLogger, Object obj) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        HashMap hashMap = new HashMap();
        for (Field field : declaredFields) {
            if (!Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                String name = field.getName();
                try {
                    field.setAccessible(true);
                    hashMap.put(name, d(iLogger, field.get(obj)));
                    field.setAccessible(false);
                } catch (Exception unused) {
                    iLogger.r(SentryLevel.INFO, AbstractC0025m0.D("Cannot access field ", name, "."), new Object[0]);
                }
            }
        }
        return hashMap;
    }

    public /* synthetic */ b(int i6, Object obj) {
        this.f748b = obj;
        this.f747a = i6;
    }

    public /* synthetic */ b(int i6, Object[] objArr) {
        this.f747a = i6;
        this.f748b = objArr;
    }

    public b(int i6, int i7) {
        switch (i7) {
            case 9:
                if (i6 > 0) {
                    this.f748b = new Object[i6];
                    return;
                }
                throw new IllegalArgumentException("The max pool size must be > 0");
            default:
                this.f748b = new byte[i6];
                this.f747a = 0;
                return;
        }
    }

    public b(int i6, byte b6) {
        switch (i6) {
            case 10:
                this.f747a = 0;
                return;
            default:
                this.f747a = 1;
                this.f748b = Collections.singletonList(null);
                return;
        }
    }
}
