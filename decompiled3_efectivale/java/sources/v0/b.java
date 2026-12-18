package v0;

import a1.j;
import android.content.res.Resources;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b implements ResourceTranscoder {

    /* renamed from: a, reason: collision with root package name */
    private final Resources f15293a;

    public b(Resources resources) {
        this.f15293a = (Resources) j.e(resources);
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public Resource a(Resource resource, com.bumptech.glide.load.e eVar) {
        return a0.f(this.f15293a, resource);
    }
}
