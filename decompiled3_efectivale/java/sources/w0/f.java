package w0;

import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final List f15357a = new ArrayList();

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f15358a;

        /* renamed from: b, reason: collision with root package name */
        final ResourceEncoder f15359b;

        a(Class cls, ResourceEncoder resourceEncoder) {
            this.f15358a = cls;
            this.f15359b = resourceEncoder;
        }

        boolean a(Class cls) {
            return this.f15358a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, ResourceEncoder resourceEncoder) {
        this.f15357a.add(new a(cls, resourceEncoder));
    }

    public synchronized ResourceEncoder b(Class cls) {
        int size = this.f15357a.size();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = (a) this.f15357a.get(i6);
            if (aVar.a(cls)) {
                return aVar.f15359b;
            }
        }
        return null;
    }
}
