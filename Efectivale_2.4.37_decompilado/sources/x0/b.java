package x0;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b extends a {
    public static b e0(Class cls) {
        return (b) new b().d(cls);
    }

    public static b f0(f fVar) {
        return (b) new b().e(fVar);
    }

    public static b g0(Key key) {
        return (b) new b().W(key);
    }

    @Override // x0.a
    public boolean equals(Object obj) {
        if ((obj instanceof b) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // x0.a
    public int hashCode() {
        return super.hashCode();
    }
}
