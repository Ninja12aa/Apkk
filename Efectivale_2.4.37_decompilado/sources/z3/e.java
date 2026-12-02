package z3;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements ObjectEncoderContext, ValueEncoderContext {

    /* renamed from: a, reason: collision with root package name */
    private e f15574a = null;

    /* renamed from: b, reason: collision with root package name */
    private boolean f15575b = true;

    /* renamed from: c, reason: collision with root package name */
    private final JsonWriter f15576c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f15577d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f15578e;

    /* renamed from: f, reason: collision with root package name */
    private final ObjectEncoder f15579f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f15580g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Writer writer, Map map, Map map2, ObjectEncoder objectEncoder, boolean z6) {
        this.f15576c = new JsonWriter(writer);
        this.f15577d = map;
        this.f15578e = map2;
        this.f15579f = objectEncoder;
        this.f15580g = z6;
    }

    private boolean q(Object obj) {
        if (obj != null && !obj.getClass().isArray() && !(obj instanceof Collection) && !(obj instanceof Date) && !(obj instanceof Enum) && !(obj instanceof Number)) {
            return false;
        }
        return true;
    }

    private e t(String str, Object obj) {
        v();
        this.f15576c.name(str);
        if (obj == null) {
            this.f15576c.nullValue();
            return this;
        }
        return i(obj, false);
    }

    private e u(String str, Object obj) {
        if (obj == null) {
            return this;
        }
        v();
        this.f15576c.name(str);
        return i(obj, false);
    }

    private void v() {
        if (this.f15575b) {
            e eVar = this.f15574a;
            if (eVar != null) {
                eVar.v();
                this.f15574a.f15575b = false;
                this.f15574a = null;
                this.f15576c.endObject();
                return;
            }
            return;
        }
        throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext a(com.google.firebase.encoders.b bVar, boolean z6) {
        return n(bVar.b(), z6);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext b(com.google.firebase.encoders.b bVar, long j6) {
        return l(bVar.b(), j6);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext c(com.google.firebase.encoders.b bVar, int i6) {
        return k(bVar.b(), i6);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext f(com.google.firebase.encoders.b bVar, Object obj) {
        return m(bVar.b(), obj);
    }

    public e g(int i6) {
        v();
        this.f15576c.value(i6);
        return this;
    }

    public e h(long j6) {
        v();
        this.f15576c.value(j6);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e i(Object obj, boolean z6) {
        Class<?> cls;
        int i6 = 0;
        if (z6 && q(obj)) {
            if (obj == null) {
                cls = null;
            } else {
                cls = obj.getClass();
            }
            throw new com.google.firebase.encoders.a(String.format("%s cannot be encoded inline", cls));
        }
        if (obj == null) {
            this.f15576c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f15576c.value((Number) obj);
            return this;
        }
        if (obj.getClass().isArray()) {
            if (obj instanceof byte[]) {
                return p((byte[]) obj);
            }
            this.f15576c.beginArray();
            if (obj instanceof int[]) {
                int length = ((int[]) obj).length;
                while (i6 < length) {
                    this.f15576c.value(r6[i6]);
                    i6++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i6 < length2) {
                    h(jArr[i6]);
                    i6++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i6 < length3) {
                    this.f15576c.value(dArr[i6]);
                    i6++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i6 < length4) {
                    this.f15576c.value(zArr[i6]);
                    i6++;
                }
            } else if (obj instanceof Number[]) {
                for (Number number : (Number[]) obj) {
                    i(number, false);
                }
            } else {
                for (Object obj2 : (Object[]) obj) {
                    i(obj2, false);
                }
            }
            this.f15576c.endArray();
            return this;
        }
        if (obj instanceof Collection) {
            this.f15576c.beginArray();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                i(it.next(), false);
            }
            this.f15576c.endArray();
            return this;
        }
        if (obj instanceof Map) {
            this.f15576c.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                try {
                    m((String) key, entry.getValue());
                } catch (ClassCastException e6) {
                    throw new com.google.firebase.encoders.a(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e6);
                }
            }
            this.f15576c.endObject();
            return this;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.f15577d.get(obj.getClass());
        if (objectEncoder != null) {
            return s(objectEncoder, obj, z6);
        }
        ValueEncoder valueEncoder = (ValueEncoder) this.f15578e.get(obj.getClass());
        if (valueEncoder != null) {
            valueEncoder.a(obj, this);
            return this;
        }
        if (obj instanceof Enum) {
            d(((Enum) obj).name());
            return this;
        }
        return s(this.f15579f, obj, z6);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public e d(String str) {
        v();
        this.f15576c.value(str);
        return this;
    }

    public e k(String str, int i6) {
        v();
        this.f15576c.name(str);
        return g(i6);
    }

    public e l(String str, long j6) {
        v();
        this.f15576c.name(str);
        return h(j6);
    }

    public e m(String str, Object obj) {
        if (this.f15580g) {
            return u(str, obj);
        }
        return t(str, obj);
    }

    public e n(String str, boolean z6) {
        v();
        this.f15576c.name(str);
        return e(z6);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public e e(boolean z6) {
        v();
        this.f15576c.value(z6);
        return this;
    }

    public e p(byte[] bArr) {
        v();
        if (bArr == null) {
            this.f15576c.nullValue();
            return this;
        }
        this.f15576c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        v();
        this.f15576c.flush();
    }

    e s(ObjectEncoder objectEncoder, Object obj, boolean z6) {
        if (!z6) {
            this.f15576c.beginObject();
        }
        objectEncoder.a(obj, this);
        if (!z6) {
            this.f15576c.endObject();
        }
        return this;
    }
}
