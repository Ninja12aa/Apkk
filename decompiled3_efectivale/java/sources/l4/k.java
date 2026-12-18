package l4;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapterFactory;
import j4.o;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class k extends o {

    /* renamed from: a, reason: collision with root package name */
    private final JsonSerializer f13587a;

    /* renamed from: b, reason: collision with root package name */
    private final JsonDeserializer f13588b;

    /* renamed from: c, reason: collision with root package name */
    final j4.c f13589c;

    /* renamed from: d, reason: collision with root package name */
    private final p4.a f13590d;

    /* renamed from: e, reason: collision with root package name */
    private final TypeAdapterFactory f13591e;

    /* renamed from: f, reason: collision with root package name */
    private final b f13592f = new b();

    /* renamed from: g, reason: collision with root package name */
    private o f13593g;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private final class b implements JsonSerializationContext, JsonDeserializationContext {
        private b() {
        }
    }

    public k(JsonSerializer jsonSerializer, JsonDeserializer jsonDeserializer, j4.c cVar, p4.a aVar, TypeAdapterFactory typeAdapterFactory) {
        this.f13587a = jsonSerializer;
        this.f13588b = jsonDeserializer;
        this.f13589c = cVar;
        this.f13590d = aVar;
        this.f13591e = typeAdapterFactory;
    }

    private o e() {
        o oVar = this.f13593g;
        if (oVar != null) {
            return oVar;
        }
        o m6 = this.f13589c.m(this.f13591e, this.f13590d);
        this.f13593g = m6;
        return m6;
    }

    @Override // j4.o
    public Object b(q4.a aVar) {
        if (this.f13588b == null) {
            return e().b(aVar);
        }
        j4.f a7 = k4.k.a(aVar);
        if (a7.e()) {
            return null;
        }
        return this.f13588b.a(a7, this.f13590d.d(), this.f13592f);
    }

    @Override // j4.o
    public void d(q4.c cVar, Object obj) {
        JsonSerializer jsonSerializer = this.f13587a;
        if (jsonSerializer == null) {
            e().d(cVar, obj);
        } else if (obj == null) {
            cVar.f0();
        } else {
            k4.k.b(jsonSerializer.a(obj, this.f13590d.d(), this.f13592f), cVar);
        }
    }
}
