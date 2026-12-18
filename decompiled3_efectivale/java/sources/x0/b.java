package x0;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.f;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
