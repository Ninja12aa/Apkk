package okhttp3.internal.cache;

import a6.a0;
import a6.t;
import a6.x;
import a6.y;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.text.l;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.internal.UnreadableResponseBodyKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.e;
import okio.j0;
import okio.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class CacheInterceptor implements Interceptor {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private final a6.b cache;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final t combine(t tVar, t tVar2) {
            t.a aVar = new t.a();
            int size = tVar.size();
            for (int i6 = 0; i6 < size; i6++) {
                String c7 = tVar.c(i6);
                String f6 = tVar.f(i6);
                if ((!l.r("Warning", c7, true) || !l.C(f6, "1", false, 2, null)) && (isContentSpecificHeader(c7) || !isEndToEnd(c7) || tVar2.a(c7) == null)) {
                    aVar.d(c7, f6);
                }
            }
            int size2 = tVar2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                String c8 = tVar2.c(i7);
                if (!isContentSpecificHeader(c8) && isEndToEnd(c8)) {
                    aVar.d(c8, tVar2.f(i7));
                }
            }
            return aVar.e();
        }

        private final boolean isContentSpecificHeader(String str) {
            if (l.r("Content-Length", str, true) || l.r("Content-Encoding", str, true) || l.r("Content-Type", str, true)) {
                return true;
            }
            return false;
        }

        private final boolean isEndToEnd(String str) {
            if (!l.r("Connection", str, true) && !l.r("Keep-Alive", str, true) && !l.r("Proxy-Authenticate", str, true) && !l.r("Proxy-Authorization", str, true) && !l.r("TE", str, true) && !l.r("Trailers", str, true) && !l.r("Transfer-Encoding", str, true) && !l.r("Upgrade", str, true)) {
                return true;
            }
            return false;
        }

        private Companion() {
        }
    }

    public CacheInterceptor(@Nullable a6.b bVar) {
        this.cache = bVar;
    }

    private final a0 cacheWritingResponse(final CacheRequest cacheRequest, a0 a0Var) {
        if (cacheRequest == null) {
            return a0Var;
        }
        Sink body = cacheRequest.body();
        final BufferedSource source = a0Var.c().source();
        final BufferedSink b7 = j0.b(body);
        Source source2 = new Source() { // from class: okhttp3.internal.cache.CacheInterceptor$cacheWritingResponse$cacheWritingSource$1
            private boolean cacheRequestClosed;

            @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                if (!this.cacheRequestClosed && !_UtilJvmKt.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    this.cacheRequestClosed = true;
                    cacheRequest.abort();
                }
                BufferedSource.this.close();
            }

            @Override // okio.Source
            public long read(e eVar, long j6) {
                h.f(eVar, "sink");
                try {
                    long read = BufferedSource.this.read(eVar, j6);
                    if (read == -1) {
                        if (!this.cacheRequestClosed) {
                            this.cacheRequestClosed = true;
                            b7.close();
                        }
                        return -1L;
                    }
                    eVar.y(b7.a(), eVar.size() - read, read);
                    b7.z();
                    return read;
                } catch (IOException e6) {
                    if (!this.cacheRequestClosed) {
                        this.cacheRequestClosed = true;
                        cacheRequest.abort();
                        throw e6;
                    }
                    throw e6;
                }
            }

            @Override // okio.Source
            public w0 timeout() {
                return BufferedSource.this.timeout();
            }
        };
        return a0Var.t0().b(new RealResponseBody(a0.W(a0Var, "Content-Type", null, 2, null), a0Var.c().contentLength(), j0.c(source2))).c();
    }

    @Nullable
    public final a6.b getCache$okhttp() {
        return this.cache;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public a0 intercept(@NotNull Interceptor.Chain chain) {
        a0 a0Var;
        RealCall realCall;
        EventListener eventListener;
        y requestForCache;
        y requestForCache2;
        h.f(chain, "chain");
        Call call = chain.call();
        a6.b bVar = this.cache;
        a0 a0Var2 = null;
        if (bVar != null) {
            requestForCache2 = CacheInterceptorKt.requestForCache(chain.request());
            a0Var = bVar.c(requestForCache2);
        } else {
            a0Var = null;
        }
        CacheStrategy compute = new CacheStrategy.Factory(System.currentTimeMillis(), chain.request(), a0Var).compute();
        y networkRequest = compute.getNetworkRequest();
        a0 cacheResponse = compute.getCacheResponse();
        a6.b bVar2 = this.cache;
        if (bVar2 != null) {
            bVar2.W(compute);
        }
        if (call instanceof RealCall) {
            realCall = (RealCall) call;
        } else {
            realCall = null;
        }
        if (realCall == null || (eventListener = realCall.getEventListener$okhttp()) == null) {
            eventListener = EventListener.f14053b;
        }
        if (a0Var != null && cacheResponse == null) {
            _UtilCommonKt.closeQuietly(a0Var.c());
        }
        if (networkRequest == null && cacheResponse == null) {
            a0 c7 = new a0.a().q(chain.request()).o(x.f388g).f(504).l("Unsatisfiable Request (only-if-cached)").r(-1L).p(System.currentTimeMillis()).c();
            eventListener.E(call, c7);
            return c7;
        }
        if (networkRequest == null) {
            h.c(cacheResponse);
            a0 c8 = cacheResponse.t0().d(UnreadableResponseBodyKt.stripBody(cacheResponse)).c();
            eventListener.b(call, c8);
            return c8;
        }
        if (cacheResponse != null) {
            eventListener.a(call, cacheResponse);
        } else if (this.cache != null) {
            eventListener.c(call);
        }
        try {
            a0 proceed = chain.proceed(networkRequest);
            if (proceed == null && a0Var != null) {
            }
            if (cacheResponse != null) {
                if (proceed != null && proceed.B() == 304) {
                    a0 c9 = cacheResponse.t0().j(Companion.combine(cacheResponse.b0(), proceed.b0())).r(proceed.y0()).p(proceed.w0()).d(UnreadableResponseBodyKt.stripBody(cacheResponse)).m(UnreadableResponseBodyKt.stripBody(proceed)).c();
                    proceed.c().close();
                    a6.b bVar3 = this.cache;
                    h.c(bVar3);
                    bVar3.T();
                    this.cache.b0(cacheResponse, c9);
                    eventListener.b(call, c9);
                    return c9;
                }
                _UtilCommonKt.closeQuietly(cacheResponse.c());
            }
            h.c(proceed);
            a0.a t02 = proceed.t0();
            if (cacheResponse != null) {
                a0Var2 = UnreadableResponseBodyKt.stripBody(cacheResponse);
            }
            a0 c10 = t02.d(a0Var2).m(UnreadableResponseBodyKt.stripBody(proceed)).c();
            if (this.cache != null) {
                requestForCache = CacheInterceptorKt.requestForCache(networkRequest);
                if (HttpHeaders.promisesBody(c10) && CacheStrategy.Companion.isCacheable(c10, requestForCache)) {
                    a0 cacheWritingResponse = cacheWritingResponse(this.cache.y(c10.t0().q(requestForCache).c()), c10);
                    if (cacheResponse != null) {
                        eventListener.c(call);
                    }
                    return cacheWritingResponse;
                }
                if (HttpMethod.invalidatesCache(networkRequest.i())) {
                    try {
                        this.cache.B(networkRequest);
                    } catch (IOException unused) {
                    }
                }
            }
            return c10;
        } finally {
            if (a0Var != null) {
                _UtilCommonKt.closeQuietly(a0Var.c());
            }
        }
    }
}
