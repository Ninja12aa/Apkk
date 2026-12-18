package w0;

import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final List f15343a = new ArrayList();

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: w0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0173a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f15344a;

        /* renamed from: b, reason: collision with root package name */
        final Encoder f15345b;

        C0173a(Class cls, Encoder encoder) {
            this.f15344a = cls;
            this.f15345b = encoder;
        }

        boolean a(Class cls) {
            return this.f15344a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, Encoder encoder) {
        this.f15343a.add(new C0173a(cls, encoder));
    }

    public synchronized Encoder b(Class cls) {
        for (C0173a c0173a : this.f15343a) {
            if (c0173a.a(cls)) {
                return c0173a.f15345b;
            }
        }
        return null;
    }
}
