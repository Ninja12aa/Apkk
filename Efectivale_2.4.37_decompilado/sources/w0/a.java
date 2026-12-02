package w0;

import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final List f15357a = new ArrayList();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: w0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0173a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f15358a;

        /* renamed from: b, reason: collision with root package name */
        final Encoder f15359b;

        C0173a(Class cls, Encoder encoder) {
            this.f15358a = cls;
            this.f15359b = encoder;
        }

        boolean a(Class cls) {
            return this.f15358a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, Encoder encoder) {
        this.f15357a.add(new C0173a(cls, encoder));
    }

    public synchronized Encoder b(Class cls) {
        for (C0173a c0173a : this.f15357a) {
            if (c0173a.a(cls)) {
                return c0173a.f15359b;
            }
        }
        return null;
    }
}
