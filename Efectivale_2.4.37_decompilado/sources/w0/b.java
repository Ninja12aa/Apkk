package w0;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final List f15360a = new ArrayList();

    public synchronized void a(ImageHeaderParser imageHeaderParser) {
        this.f15360a.add(imageHeaderParser);
    }

    public synchronized List b() {
        return this.f15360a;
    }
}
