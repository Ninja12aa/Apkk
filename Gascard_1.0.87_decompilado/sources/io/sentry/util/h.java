package io.sentry.util;

import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryLevel;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements ObjectReader {

    /* renamed from: H, reason: collision with root package name */
    public final ArrayDeque f10402H;

    public h(Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f10402H = arrayDeque;
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, map));
    }

    @Override // io.sentry.ObjectReader
    public final HashMap D(ILogger iLogger, I i6) {
        if (peek() == io.sentry.vendor.gson.stream.b.NULL) {
            if (a() == null) {
                return null;
            }
            throw new IOException("Expected null but was " + peek());
        }
        try {
            d();
            HashMap hashMap = new HashMap();
            if (peek() == io.sentry.vendor.gson.stream.b.NAME) {
                while (true) {
                    String M6 = M();
                    int size = this.f10402H.size();
                    try {
                        hashMap.put(M6, i6.deserialize(this, iLogger));
                    } catch (Exception e5) {
                        iLogger.E(SentryLevel.WARNING, "Failed to deserialize object in map.", e5);
                        b(size);
                    }
                    if (peek() != io.sentry.vendor.gson.stream.b.BEGIN_OBJECT && peek() != io.sentry.vendor.gson.stream.b.NAME) {
                        break;
                    }
                }
            }
            f();
            return hashMap;
        } catch (Exception e6) {
            throw new IOException(e6);
        }
    }

    @Override // io.sentry.ObjectReader
    public final void F() {
        ArrayDeque arrayDeque = this.f10402H;
        if (arrayDeque.size() > 1) {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.ObjectReader
    public final ArrayList I(ILogger iLogger, I i6) {
        if (peek() == io.sentry.vendor.gson.stream.b.NULL) {
            if (a() == null) {
                return null;
            }
            throw new IOException("Expected null but was " + peek());
        }
        try {
            J();
            ArrayList arrayList = new ArrayList();
            while (peek() != io.sentry.vendor.gson.stream.b.END_ARRAY) {
                int size = this.f10402H.size();
                try {
                    arrayList.add(i6.deserialize(this, iLogger));
                } catch (Exception e5) {
                    iLogger.E(SentryLevel.WARNING, "Failed to deserialize object in list.", e5);
                    b(size);
                }
            }
            F();
            return arrayList;
        } catch (Exception e6) {
            throw new IOException(e6);
        }
    }

    @Override // io.sentry.ObjectReader
    public final void J() {
        ArrayDeque arrayDeque = this.f10402H;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry != null) {
            Object value = entry.getValue();
            if (value instanceof List) {
                arrayDeque.removeLast();
                arrayDeque.addLast(new AbstractMap.SimpleEntry(null, io.sentry.vendor.gson.stream.b.END_ARRAY));
                List list = (List) value;
                for (int size = list.size() - 1; size >= 0; size--) {
                    arrayDeque.addLast(new AbstractMap.SimpleEntry(null, list.get(size)));
                }
                return;
            }
            throw new IOException("Current token is not an object");
        }
        throw new IOException("No more entries");
    }

    @Override // io.sentry.ObjectReader
    public final Double K() {
        Object a6 = a();
        if (a6 instanceof Number) {
            return Double.valueOf(((Number) a6).doubleValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final String M() {
        Map.Entry entry = (Map.Entry) this.f10402H.peekLast();
        if (entry != null && entry.getKey() != null) {
            return (String) entry.getKey();
        }
        throw new IOException("Expected a name but was " + peek());
    }

    @Override // io.sentry.ObjectReader
    public final Date O(ILogger iLogger) {
        return ObjectReader.G((String) a(), iLogger);
    }

    public final Object a() {
        try {
            ArrayDeque arrayDeque = this.f10402H;
            Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
            if (entry == null) {
                return null;
            }
            Object value = entry.getValue();
            arrayDeque.removeLast();
            return value;
        } catch (Exception e5) {
            throw new IOException(e5);
        }
    }

    public final void b(int i6) {
        while (true) {
            ArrayDeque arrayDeque = this.f10402H;
            if (!arrayDeque.isEmpty() && arrayDeque.size() >= i6) {
                arrayDeque.removeLast();
            } else {
                return;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10402H.clear();
    }

    @Override // io.sentry.ObjectReader
    public final void d() {
        ArrayDeque arrayDeque = this.f10402H;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry != null) {
            Object value = entry.getValue();
            if (value instanceof Map) {
                arrayDeque.removeLast();
                arrayDeque.addLast(new AbstractMap.SimpleEntry(null, io.sentry.vendor.gson.stream.b.END_OBJECT));
                Iterator it = ((Map) value).entrySet().iterator();
                while (it.hasNext()) {
                    arrayDeque.addLast((Map.Entry) it.next());
                }
                return;
            }
            throw new IOException("Current token is not an object");
        }
        throw new IOException("No more entries");
    }

    @Override // io.sentry.ObjectReader
    public final void f() {
        ArrayDeque arrayDeque = this.f10402H;
        if (arrayDeque.size() > 1) {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.ObjectReader
    public final Boolean h() {
        return (Boolean) a();
    }

    @Override // io.sentry.ObjectReader
    public final boolean hasNext() {
        return !this.f10402H.isEmpty();
    }

    @Override // io.sentry.ObjectReader
    public final String j() {
        String str = (String) a();
        if (str != null) {
            return str;
        }
        throw new IOException("Expected string");
    }

    @Override // io.sentry.ObjectReader
    public final void m() {
        ArrayDeque arrayDeque = this.f10402H;
        if (!arrayDeque.isEmpty()) {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.ObjectReader
    public final Integer n() {
        Object a6 = a();
        if (a6 instanceof Number) {
            return Integer.valueOf(((Number) a6).intValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final double nextDouble() {
        Object a6 = a();
        if (a6 instanceof Number) {
            return ((Number) a6).doubleValue();
        }
        throw new IOException("Expected double");
    }

    @Override // io.sentry.ObjectReader
    public final float nextFloat() {
        Object a6 = a();
        if (a6 instanceof Number) {
            return ((Number) a6).floatValue();
        }
        throw new IOException("Expected float");
    }

    @Override // io.sentry.ObjectReader
    public final int nextInt() {
        Object a6 = a();
        if (a6 instanceof Number) {
            return ((Number) a6).intValue();
        }
        throw new IOException("Expected int");
    }

    @Override // io.sentry.ObjectReader
    public final long nextLong() {
        Object a6 = a();
        if (a6 instanceof Number) {
            return ((Number) a6).longValue();
        }
        throw new IOException("Expected long");
    }

    @Override // io.sentry.ObjectReader
    public final io.sentry.vendor.gson.stream.b peek() {
        ArrayDeque arrayDeque = this.f10402H;
        if (arrayDeque.isEmpty()) {
            return io.sentry.vendor.gson.stream.b.END_DOCUMENT;
        }
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            return io.sentry.vendor.gson.stream.b.END_DOCUMENT;
        }
        if (entry.getKey() != null) {
            return io.sentry.vendor.gson.stream.b.NAME;
        }
        Object value = entry.getValue();
        if (value instanceof Map) {
            return io.sentry.vendor.gson.stream.b.BEGIN_OBJECT;
        }
        if (value instanceof List) {
            return io.sentry.vendor.gson.stream.b.BEGIN_ARRAY;
        }
        if (value instanceof String) {
            return io.sentry.vendor.gson.stream.b.STRING;
        }
        if (value instanceof Number) {
            return io.sentry.vendor.gson.stream.b.NUMBER;
        }
        if (value instanceof Boolean) {
            return io.sentry.vendor.gson.stream.b.BOOLEAN;
        }
        if (value instanceof io.sentry.vendor.gson.stream.b) {
            return (io.sentry.vendor.gson.stream.b) value;
        }
        return io.sentry.vendor.gson.stream.b.END_DOCUMENT;
    }

    @Override // io.sentry.ObjectReader
    public final Float r() {
        Object a6 = a();
        if (a6 instanceof Number) {
            return Float.valueOf(((Number) a6).floatValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final void s(ILogger iLogger, AbstractMap abstractMap, String str) {
        int size = this.f10402H.size();
        try {
            abstractMap.put(str, a());
        } catch (Exception e5) {
            iLogger.C(SentryLevel.ERROR, e5, "Error deserializing unknown key: %s", str);
            b(size);
        }
    }

    @Override // io.sentry.ObjectReader
    public final Long u() {
        Object a6 = a();
        if (a6 instanceof Number) {
            return Long.valueOf(((Number) a6).longValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final Object v(ILogger iLogger, I i6) {
        ArrayDeque arrayDeque = this.f10402H;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            return null;
        }
        Object value = entry.getValue();
        if (iLogger != null) {
            return i6.deserialize(this, iLogger);
        }
        arrayDeque.removeLast();
        return value;
    }

    @Override // io.sentry.ObjectReader
    public final TimeZone x(ILogger iLogger) {
        String str = (String) a();
        if (str != null) {
            return DesugarTimeZone.getTimeZone(str);
        }
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final Object y() {
        return a();
    }

    @Override // io.sentry.ObjectReader
    public final String z() {
        return (String) a();
    }

    @Override // io.sentry.ObjectReader
    public final void e(boolean z3) {
    }
}
