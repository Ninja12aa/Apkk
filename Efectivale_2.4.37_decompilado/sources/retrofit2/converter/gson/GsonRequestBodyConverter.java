package retrofit2.converter.gson;

import a6.v;
import a6.z;
import j4.c;
import j4.o;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okio.e;
import retrofit2.Converter;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, z> {
    private static final v MEDIA_TYPE = v.e("application/json; charset=UTF-8");
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final o adapter;
    private final c gson;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GsonRequestBodyConverter(c cVar, o oVar) {
        this.gson = cVar;
        this.adapter = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // retrofit2.Converter
    public /* bridge */ /* synthetic */ z convert(Object obj) {
        return convert((GsonRequestBodyConverter<T>) obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // retrofit2.Converter
    public z convert(T t6) {
        e eVar = new e();
        q4.c p6 = this.gson.p(new OutputStreamWriter(eVar.b0(), UTF_8));
        this.adapter.d(p6, t6);
        p6.close();
        return z.create(MEDIA_TYPE, eVar.Q());
    }
}
