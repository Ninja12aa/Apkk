package retrofit2.converter.gson;

import a6.b0;
import a6.z;
import j4.c;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import p4.a;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class GsonConverterFactory extends Converter.Factory {
    private final c gson;

    private GsonConverterFactory(c cVar) {
        this.gson = cVar;
    }

    public static GsonConverterFactory create() {
        return create(new c());
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, z> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new GsonRequestBodyConverter(this.gson, this.gson.l(a.b(type)));
    }

    @Override // retrofit2.Converter.Factory
    public Converter<b0, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new GsonResponseBodyConverter(this.gson, this.gson.l(a.b(type)));
    }

    public static GsonConverterFactory create(c cVar) {
        if (cVar != null) {
            return new GsonConverterFactory(cVar);
        }
        throw new NullPointerException("gson == null");
    }
}
