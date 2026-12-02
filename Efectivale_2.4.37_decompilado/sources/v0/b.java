package v0;

import a1.j;
import android.content.res.Resources;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements ResourceTranscoder {

    /* renamed from: a, reason: collision with root package name */
    private final Resources f15305a;

    public b(Resources resources) {
        this.f15305a = (Resources) j.e(resources);
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public Resource a(Resource resource, com.bumptech.glide.load.e eVar) {
        return a0.f(this.f15305a, resource);
    }
}
