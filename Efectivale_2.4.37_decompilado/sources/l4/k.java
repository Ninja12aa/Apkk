package l4;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapterFactory;
import j4.o;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k extends o {

    /* renamed from: a, reason: collision with root package name */
    private final JsonSerializer f13590a;

    /* renamed from: b, reason: collision with root package name */
    private final JsonDeserializer f13591b;

    /* renamed from: c, reason: collision with root package name */
    final j4.c f13592c;

    /* renamed from: d, reason: collision with root package name */
    private final p4.a f13593d;

    /* renamed from: e, reason: collision with root package name */
    private final TypeAdapterFactory f13594e;

    /* renamed from: f, reason: collision with root package name */
    private final b f13595f = new b();

    /* renamed from: g, reason: collision with root package name */
    private o f13596g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private final class b implements JsonSerializationContext, JsonDeserializationContext {
        private b() {
        }
    }

    public k(JsonSerializer jsonSerializer, JsonDeserializer jsonDeserializer, j4.c cVar, p4.a aVar, TypeAdapterFactory typeAdapterFactory) {
        this.f13590a = jsonSerializer;
        this.f13591b = jsonDeserializer;
        this.f13592c = cVar;
        this.f13593d = aVar;
        this.f13594e = typeAdapterFactory;
    }

    private o e() {
        o oVar = this.f13596g;
        if (oVar != null) {
            return oVar;
        }
        o m6 = this.f13592c.m(this.f13594e, this.f13593d);
        this.f13596g = m6;
        return m6;
    }

    @Override // j4.o
    public Object b(q4.a aVar) {
        if (this.f13591b == null) {
            return e().b(aVar);
        }
        j4.f a7 = k4.k.a(aVar);
        if (a7.e()) {
            return null;
        }
        return this.f13591b.a(a7, this.f13593d.d(), this.f13595f);
    }

    @Override // j4.o
    public void d(q4.c cVar, Object obj) {
        JsonSerializer jsonSerializer = this.f13590a;
        if (jsonSerializer == null) {
            e().d(cVar, obj);
        } else if (obj == null) {
            cVar.f0();
        } else {
            k4.k.b(jsonSerializer.a(obj, this.f13593d.d(), this.f13595f), cVar);
        }
    }
}
