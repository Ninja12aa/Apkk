package q0;

import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.data.HttpUrlFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.f;
import com.bumptech.glide.load.model.i;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements ModelLoader {

    /* renamed from: b, reason: collision with root package name */
    public static final Option f14338b = Option.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: a, reason: collision with root package name */
    private final f f14339a;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: q0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0163a implements ModelLoaderFactory {

        /* renamed from: a, reason: collision with root package name */
        private final f f14340a = new f(500);

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader d(i iVar) {
            return new a(this.f14340a);
        }
    }

    public a(f fVar) {
        this.f14339a = fVar;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ModelLoader.a b(com.bumptech.glide.load.model.c cVar, int i6, int i7, com.bumptech.glide.load.e eVar) {
        f fVar = this.f14339a;
        if (fVar != null) {
            com.bumptech.glide.load.model.c cVar2 = (com.bumptech.glide.load.model.c) fVar.a(cVar, 0, 0);
            if (cVar2 == null) {
                this.f14339a.b(cVar, 0, 0, cVar);
            } else {
                cVar = cVar2;
            }
        }
        return new ModelLoader.a(cVar, new HttpUrlFetcher(cVar, ((Integer) eVar.c(f14338b)).intValue()));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(com.bumptech.glide.load.model.c cVar) {
        return true;
    }
}
