package okhttp3.internal.cache;

import a6.u;
import a6.y;
import kotlin.Metadata;
import okhttp3.internal.http.HttpMethod;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class CacheInterceptorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final y requestForCache(y yVar) {
        u c7 = yVar.c();
        if (c7 != null) {
            if (HttpMethod.INSTANCE.isCacheable(yVar.i()) || h.a(yVar.i(), "POST")) {
                return yVar.j().d().q(c7).b(null).a();
            }
            return yVar;
        }
        return yVar;
    }
}
