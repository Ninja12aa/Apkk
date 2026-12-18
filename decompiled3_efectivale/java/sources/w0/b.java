package w0;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final List f15346a = new ArrayList();

    public synchronized void a(ImageHeaderParser imageHeaderParser) {
        this.f15346a.add(imageHeaderParser);
    }

    public synchronized List b() {
        return this.f15346a;
    }
}
