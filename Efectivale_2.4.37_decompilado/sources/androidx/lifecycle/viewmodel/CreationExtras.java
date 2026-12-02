package androidx.lifecycle.viewmodel;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class CreationExtras {

    /* renamed from: a, reason: collision with root package name */
    private final Map f3848a = new LinkedHashMap();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface Key<T> {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
