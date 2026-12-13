package w5;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.BufferedWriter;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import u5.C1290b;
import u5.C1291c;
import u5.InterfaceC1292d;
import u5.f;
import u5.g;

/* loaded from: classes.dex */
public final class e implements u5.e, g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f17321a = true;

    /* renamed from: b, reason: collision with root package name */
    public final JsonWriter f17322b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f17323c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f17324d;

    /* renamed from: e, reason: collision with root package name */
    public final C1420a f17325e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f17326f;

    public e(BufferedWriter bufferedWriter, HashMap hashMap, HashMap hashMap2, C1420a c1420a, boolean z8) {
        this.f17322b = new JsonWriter(bufferedWriter);
        this.f17323c = hashMap;
        this.f17324d = hashMap2;
        this.f17325e = c1420a;
        this.f17326f = z8;
    }

    @Override // u5.e
    public final u5.e a(C1291c c1291c, Object obj) {
        g(obj, c1291c.f16571a);
        return this;
    }

    @Override // u5.e
    public final u5.e b(C1291c c1291c, long j9) {
        String str = c1291c.f16571a;
        h();
        JsonWriter jsonWriter = this.f17322b;
        jsonWriter.name(str);
        h();
        jsonWriter.value(j9);
        return this;
    }

    @Override // u5.g
    public final g c(String str) {
        h();
        this.f17322b.value(str);
        return this;
    }

    @Override // u5.e
    public final u5.e d(C1291c c1291c, int i9) {
        String str = c1291c.f16571a;
        h();
        JsonWriter jsonWriter = this.f17322b;
        jsonWriter.name(str);
        h();
        jsonWriter.value(i9);
        return this;
    }

    @Override // u5.g
    public final g e(boolean z8) {
        h();
        this.f17322b.value(z8);
        return this;
    }

    public final e f(Object obj) {
        JsonWriter jsonWriter = this.f17322b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        g(entry.getValue(), (String) key);
                    } catch (ClassCastException e9) {
                        throw new C1290b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e9);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            InterfaceC1292d interfaceC1292d = (InterfaceC1292d) this.f17323c.get(obj.getClass());
            if (interfaceC1292d != null) {
                jsonWriter.beginObject();
                interfaceC1292d.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            f fVar = (f) this.f17324d.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f17325e.a(obj, this);
                throw null;
            }
            String name = ((Enum) obj).name();
            h();
            jsonWriter.value(name);
            return this;
        }
        if (obj instanceof byte[]) {
            h();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i9 = 0;
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i9 < length) {
                jsonWriter.value(r6[i9]);
                i9++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i9 < length2) {
                long j9 = jArr[i9];
                h();
                jsonWriter.value(j9);
                i9++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i9 < length3) {
                jsonWriter.value(dArr[i9]);
                i9++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i9 < length4) {
                jsonWriter.value(zArr[i9]);
                i9++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i9 < length5) {
                f(numberArr[i9]);
                i9++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i9 < length6) {
                f(objArr[i9]);
                i9++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    public final e g(Object obj, String str) {
        boolean z8 = this.f17326f;
        JsonWriter jsonWriter = this.f17322b;
        if (z8) {
            if (obj == null) {
                return this;
            }
            h();
            jsonWriter.name(str);
            f(obj);
            return this;
        }
        h();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        f(obj);
        return this;
    }

    public final void h() {
        if (!this.f17321a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
