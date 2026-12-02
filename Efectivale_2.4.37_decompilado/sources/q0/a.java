package q0;

import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.data.HttpUrlFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.f;
import com.bumptech.glide.load.model.i;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements ModelLoader {

    /* renamed from: b, reason: collision with root package name */
    public static final Option f14341b = Option.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: a, reason: collision with root package name */
    private final f f14342a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: q0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0163a implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final f f14343a = new f(500);

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new a(this.f14343a);
        }
    }

    public a(f fVar) {
        this.f14342a = fVar;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ModelLoader.a b(com.bumptech.glide.load.model.c cVar, int i6, int i7, com.bumptech.glide.load.e eVar) {
        f fVar = this.f14342a;
        if (fVar != null) {
            com.bumptech.glide.load.model.c cVar2 = (com.bumptech.glide.load.model.c) fVar.a(cVar, 0, 0);
            if (cVar2 == null) {
                this.f14342a.b(cVar, 0, 0, cVar);
            } else {
                cVar = cVar2;
            }
        }
        return new ModelLoader.a(cVar, new HttpUrlFetcher(cVar, ((Integer) eVar.c(f14341b)).intValue()));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(com.bumptech.glide.load.model.c cVar) {
        return true;
    }
}
