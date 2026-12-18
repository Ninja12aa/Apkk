package androidx.lifecycle.viewmodel;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class CreationExtras {

    /* renamed from: a, reason: collision with root package name */
    private final Map f3848a = new LinkedHashMap();

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    @Metadata
    /* loaded from: classes.dex */
    public interface Key<T> {
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a extends CreationExtras {

        /* renamed from: b, reason: collision with root package name */
        public static final a f3849b = new a();

        private a() {
        }

        @Override // androidx.lifecycle.viewmodel.CreationExtras
        public Object a(Key key) {
            h.f(key, "key");
            return null;
        }
    }

    public abstract Object a(Key key);

    public final Map b() {
        return this.f3848a;
    }
}
