package w0;

import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final List f15371a = new ArrayList();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f15372a;

        /* renamed from: b, reason: collision with root package name */
        final ResourceEncoder f15373b;

        a(Class cls, ResourceEncoder resourceEncoder) {
            this.f15372a = cls;
            this.f15373b = resourceEncoder;
        }

        boolean a(Class cls) {
            return this.f15372a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, ResourceEncoder resourceEncoder) {
        this.f15371a.add(new a(cls, resourceEncoder));
    }

    public synchronized ResourceEncoder b(Class cls) {
        int size = this.f15371a.size();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = (a) this.f15371a.get(i6);
            if (aVar.a(cls)) {
                return aVar.f15373b;
            }
        }
        return null;
    }
}
