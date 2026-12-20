package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f32456b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, h.f<?, ?>> f32457a;

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f32458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32459b;

        public a(Object obj, int i10) {
            this.f32458a = obj;
            this.f32459b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f32458a == aVar.f32458a && this.f32459b == aVar.f32459b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f32458a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f32459b;
        }
    }

    static {
        new f(true);
    }

    public f() {
        this.f32457a = new HashMap();
    }

    private f(boolean z10) {
        this.f32457a = Collections.emptyMap();
    }

    public final void a(h.f<?, ?> fVar) {
        this.f32457a.put(new a(fVar.f32479a, fVar.f32482d.f32475b), fVar);
    }
}
