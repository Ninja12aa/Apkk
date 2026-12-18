package u0;

import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.engine.Resource;
import java.io.File;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements ResourceDecoder {
    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource b(File file, int i6, int i7, e eVar) {
        return new b(file);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(File file, e eVar) {
        return true;
    }
}
