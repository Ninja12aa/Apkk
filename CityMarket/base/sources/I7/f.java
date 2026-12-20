package I7;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonValueObjectEncoderContext.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements G7.e, G7.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2938a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonWriter f2939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, G7.d<?>> f2940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<Class<?>, G7.f<?>> f2941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G7.d<Object> f2942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2943f;

    private f(f fVar) {
        this.f2939b = fVar.f2939b;
        this.f2940c = fVar.f2940c;
        this.f2941d = fVar.f2941d;
        this.f2942e = fVar.f2942e;
        this.f2943f = fVar.f2943f;
    }

    public f(@NonNull Writer writer, @NonNull Map<Class<?>, G7.d<?>> map, @NonNull Map<Class<?>, G7.f<?>> map2, G7.d<Object> dVar, boolean z10) {
        this.f2939b = new JsonWriter(writer);
        this.f2940c = map;
        this.f2941d = map2;
        this.f2942e = dVar;
        this.f2943f = z10;
    }

    @NonNull
    public final f a(Object obj) {
        JsonWriter jsonWriter = this.f2939b;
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
                    a(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        b(entry.getValue(), (String) key);
                    } catch (ClassCastException e10) {
                        throw new G7.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            G7.d<?> dVar = this.f2940c.get(obj.getClass());
            if (dVar != null) {
                jsonWriter.beginObject();
                dVar.encode(obj, this);
                jsonWriter.endObject();
                return this;
            }
            G7.f<?> fVar = this.f2941d.get(obj.getClass());
            if (fVar != null) {
                fVar.encode(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f2942e.encode(obj, this);
                jsonWriter.endObject();
                return this;
            }
            if (obj instanceof g) {
                int number = ((g) obj).getNumber();
                c();
                jsonWriter.value(number);
            } else {
                String strName = ((Enum) obj).name();
                c();
                jsonWriter.value(strName);
            }
            return this;
        }
        if (obj instanceof byte[]) {
            c();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i10 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i10 < length) {
                jsonWriter.value(iArr[i10]);
                i10++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i10 < length2) {
                long j10 = jArr[i10];
                c();
                jsonWriter.value(j10);
                i10++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i10 < length3) {
                jsonWriter.value(dArr[i10]);
                i10++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i10 < length4) {
                jsonWriter.value(zArr[i10]);
                i10++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i10 < length5) {
                a(numberArr[i10]);
                i10++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i10 < length6) {
                a(objArr[i10]);
                i10++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    @Override // G7.e
    @NonNull
    public final G7.e add(@NonNull G7.c cVar, double d10) throws IOException {
        String str = cVar.f2421a;
        c();
        JsonWriter jsonWriter = this.f2939b;
        jsonWriter.name(str);
        c();
        jsonWriter.value(d10);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final G7.e add(@NonNull G7.c cVar, int i10) throws IOException {
        String str = cVar.f2421a;
        c();
        JsonWriter jsonWriter = this.f2939b;
        jsonWriter.name(str);
        c();
        jsonWriter.value(i10);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final G7.e add(@NonNull G7.c cVar, long j10) throws IOException {
        String str = cVar.f2421a;
        c();
        JsonWriter jsonWriter = this.f2939b;
        jsonWriter.name(str);
        c();
        jsonWriter.value(j10);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final G7.e add(@NonNull G7.c cVar, Object obj) throws IOException {
        b(obj, cVar.f2421a);
        return this;
    }

    @Override // G7.e
    @NonNull
    public final G7.e add(@NonNull G7.c cVar, boolean z10) throws IOException {
        String str = cVar.f2421a;
        c();
        JsonWriter jsonWriter = this.f2939b;
        jsonWriter.name(str);
        c();
        jsonWriter.value(z10);
        return this;
    }

    @Override // G7.g
    @NonNull
    public final G7.g add(String str) throws IOException {
        c();
        this.f2939b.value(str);
        return this;
    }

    @Override // G7.g
    @NonNull
    public final G7.g add(boolean z10) throws IOException {
        c();
        this.f2939b.value(z10);
        return this;
    }

    @NonNull
    public final f b(Object obj, @NonNull String str) throws IOException {
        boolean z10 = this.f2943f;
        JsonWriter jsonWriter = this.f2939b;
        if (z10) {
            if (obj != null) {
                c();
                jsonWriter.name(str);
                a(obj);
            }
            return this;
        }
        c();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
        } else {
            a(obj);
        }
        return this;
    }

    public final void c() {
        if (!this.f2938a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
