package retrofit2.converter.gson;

import a6.b0;
import j4.c;
import j4.g;
import j4.o;
import q4.a;
import q4.b;
import retrofit2.Converter;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class GsonResponseBodyConverter<T> implements Converter<b0, T> {
    private final o adapter;
    private final c gson;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GsonResponseBodyConverter(c cVar, o oVar) {
        this.gson = cVar;
        this.adapter = oVar;
    }

    @Override // retrofit2.Converter
    public T convert(b0 b0Var) {
        a o6 = this.gson.o(b0Var.charStream());
        try {
            T t6 = (T) this.adapter.b(o6);
            if (o6.B0() == b.END_DOCUMENT) {
                return t6;
            }
            throw new g("JSON document was not fully consumed.");
        } finally {
            b0Var.close();
        }
    }
}
