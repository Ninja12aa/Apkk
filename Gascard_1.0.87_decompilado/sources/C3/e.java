package C3;

import A3.f;
import A3.g;
import android.util.Base64;
import android.util.JsonWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements A3.e, g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f709a = true;

    /* renamed from: b, reason: collision with root package name */
    public final JsonWriter f710b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f711c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f712d;

    /* renamed from: e, reason: collision with root package name */
    public final A3.d f713e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f714f;

    public e(Writer writer, Map map, Map map2, A3.d dVar, boolean z3) {
        this.f710b = new JsonWriter(writer);
        this.f711c = map;
        this.f712d = map2;
        this.f713e = dVar;
        this.f714f = z3;
    }

    @Override // A3.e
    public final A3.e a(A3.c cVar, Object obj) {
        g(cVar.f40a, obj);
        return this;
    }

    @Override // A3.g
    public final g b(String str) {
        h();
        this.f710b.value(str);
        return this;
    }

    @Override // A3.g
    public final g c(boolean z3) {
        h();
        this.f710b.value(z3);
        return this;
    }

    @Override // A3.e
    public final A3.e d(A3.c cVar, long j) {
        String str = cVar.f40a;
        h();
        JsonWriter jsonWriter = this.f710b;
        jsonWriter.name(str);
        h();
        jsonWriter.value(j);
        return this;
    }

    @Override // A3.e
    public final A3.e e(A3.c cVar, int i6) {
        String str = cVar.f40a;
        h();
        JsonWriter jsonWriter = this.f710b;
        jsonWriter.name(str);
        h();
        jsonWriter.value(i6);
        return this;
    }

    public final e f(Object obj) {
        JsonWriter jsonWriter = this.f710b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (obj.getClass().isArray()) {
            if (obj instanceof byte[]) {
                h();
                jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
                return this;
            }
            jsonWriter.beginArray();
            int i6 = 0;
            if (obj instanceof int[]) {
                int length = ((int[]) obj).length;
                while (i6 < length) {
                    jsonWriter.value(r6[i6]);
                    i6++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i6 < length2) {
                    long j = jArr[i6];
                    h();
                    jsonWriter.value(j);
                    i6++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i6 < length3) {
                    jsonWriter.value(dArr[i6]);
                    i6++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i6 < length4) {
                    jsonWriter.value(zArr[i6]);
                    i6++;
                }
            } else if (obj instanceof Number[]) {
                Number[] numberArr = (Number[]) obj;
                int length5 = numberArr.length;
                while (i6 < length5) {
                    f(numberArr[i6]);
                    i6++;
                }
            } else {
                Object[] objArr = (Object[]) obj;
                int length6 = objArr.length;
                while (i6 < length6) {
                    f(objArr[i6]);
                    i6++;
                }
            }
            jsonWriter.endArray();
            return this;
        }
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
                    g((String) key, entry.getValue());
                } catch (ClassCastException e5) {
                    throw new RuntimeException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e5);
                }
            }
            jsonWriter.endObject();
            return this;
        }
        A3.d dVar = (A3.d) this.f711c.get(obj.getClass());
        if (dVar != null) {
            jsonWriter.beginObject();
            dVar.a(obj, this);
            jsonWriter.endObject();
            return this;
        }
        f fVar = (f) this.f712d.get(obj.getClass());
        if (fVar != null) {
            fVar.a(obj, this);
            return this;
        }
        if (obj instanceof Enum) {
            String name = ((Enum) obj).name();
            h();
            jsonWriter.value(name);
            return this;
        }
        jsonWriter.beginObject();
        this.f713e.a(obj, this);
        jsonWriter.endObject();
        return this;
    }

    public final e g(String str, Object obj) {
        boolean z3 = this.f714f;
        JsonWriter jsonWriter = this.f710b;
        if (z3) {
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
        if (this.f709a) {
        } else {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
