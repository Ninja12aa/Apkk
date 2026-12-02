package l4;

import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import j4.o;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements TypeAdapterFactory {

    /* renamed from: b, reason: collision with root package name */
    private final k4.c f13552b;

    public e(k4.c cVar) {
        this.f13552b = cVar;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public o a(j4.c cVar, p4.a aVar) {
        JsonAdapter jsonAdapter = (JsonAdapter) aVar.c().getAnnotation(JsonAdapter.class);
        if (jsonAdapter == null) {
            return null;
        }
        return b(this.f13552b, cVar, aVar, jsonAdapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o b(k4.c cVar, j4.c cVar2, p4.a aVar, JsonAdapter jsonAdapter) {
        JsonSerializer jsonSerializer;
        o kVar;
        Object a7 = cVar.a(p4.a.a(jsonAdapter.value())).a();
        if (a7 instanceof o) {
            kVar = (o) a7;
        } else if (a7 instanceof TypeAdapterFactory) {
            kVar = ((TypeAdapterFactory) a7).a(cVar2, aVar);
        } else {
            boolean z6 = a7 instanceof JsonSerializer;
            if (!z6 && !(a7 instanceof JsonDeserializer)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + a7.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            JsonDeserializer jsonDeserializer = null;
            if (z6) {
                jsonSerializer = (JsonSerializer) a7;
            } else {
                jsonSerializer = null;
            }
            if (a7 instanceof JsonDeserializer) {
                jsonDeserializer = (JsonDeserializer) a7;
            }
            kVar = new k(jsonSerializer, jsonDeserializer, cVar2, aVar, null);
        }
        if (kVar != null && jsonAdapter.nullSafe()) {
            return kVar.a();
        }
        return kVar;
    }
}
