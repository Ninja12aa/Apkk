package okhttp3.internal.cache;

import a6.a0;
import a6.c;
import a6.t;
import a6.y;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.text.l;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.http.DateFormattingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class CacheStrategy {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private final a0 cacheResponse;

    @Nullable
    private final y networkRequest;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final boolean isCacheable(@NotNull a0 a0Var, @NotNull y yVar) {
            h.f(a0Var, "response");
            h.f(yVar, "request");
            int B = a0Var.B();
            if (B != 200 && B != 410 && B != 414 && B != 501 && B != 203 && B != 204) {
                if (B != 307) {
                    if (B != 308 && B != 404 && B != 405) {
                        switch (B) {
                            case 300:
                            case 301:
                                break;
                            case 302:
                                break;
                            default:
                                return false;
                        }
                    }
                }
                if (a0.W(a0Var, "Expires", null, 2, null) == null && a0Var.j().e() == -1 && !a0Var.j().d() && !a0Var.j().c()) {
                    return false;
                }
            }
            if (a0Var.j().j() || yVar.b().j()) {
                return false;
            }
            return true;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Factory {
        private int ageSeconds;

        @Nullable
        private final a0 cacheResponse;

        @Nullable
        private String etag;

        @Nullable
        private Date expires;

        @Nullable
        private Date lastModified;

        @Nullable
        private String lastModifiedString;
        private final long nowMillis;
        private long receivedResponseMillis;

        @NotNull
        private final y request;
        private long sentRequestMillis;

        @Nullable
        private Date servedDate;

        @Nullable
        private String servedDateString;

        public Factory(long j6, @NotNull y yVar, @Nullable a0 a0Var) {
            h.f(yVar, "request");
            this.nowMillis = j6;
            this.request = yVar;
            this.cacheResponse = a0Var;
            this.ageSeconds = -1;
            if (a0Var != null) {
                this.sentRequestMillis = a0Var.y0();
                this.receivedResponseMillis = a0Var.w0();
                t b02 = a0Var.b0();
                int size = b02.size();
                for (int i6 = 0; i6 < size; i6++) {
                    String c7 = b02.c(i6);
                    String f6 = b02.f(i6);
                    if (l.r(c7, "Date", true)) {
                        this.servedDate = DateFormattingKt.toHttpDateOrNull(f6);
                        this.servedDateString = f6;
                    } else if (l.r(c7, "Expires", true)) {
                        this.expires = DateFormattingKt.toHttpDateOrNull(f6);
                    } else if (l.r(c7, "Last-Modified", true)) {
                        this.lastModified = DateFormattingKt.toHttpDateOrNull(f6);
                        this.lastModifiedString = f6;
                    } else if (l.r(c7, "ETag", true)) {
                        this.etag = f6;
                    } else if (l.r(c7, "Age", true)) {
                        this.ageSeconds = _UtilCommonKt.toNonNegativeInt(f6, -1);
                    }
                }
            }
        }

        private final long cacheResponseAge() {
            long j6;
            Date date = this.servedDate;
            if (date != null) {
                j6 = Math.max(0L, this.receivedResponseMillis - date.getTime());
            } else {
                j6 = 0;
            }
            int i6 = this.ageSeconds;
            if (i6 != -1) {
                j6 = Math.max(j6, TimeUnit.SECONDS.toMillis(i6));
            }
            return j6 + Math.max(0L, this.receivedResponseMillis - this.sentRequestMillis) + Math.max(0L, this.nowMillis - this.receivedResponseMillis);
        }

        private final CacheStrategy computeCandidate() {
            long j6;
            String str;
            if (this.cacheResponse == null) {
                return new CacheStrategy(this.request, null);
            }
            if (this.request.h() && this.cacheResponse.S() == null) {
                return new CacheStrategy(this.request, null);
            }
            if (!CacheStrategy.Companion.isCacheable(this.cacheResponse, this.request)) {
                return new CacheStrategy(this.request, null);
            }
            c b7 = this.request.b();
            if (!b7.i() && !hasConditions(this.request)) {
                c j7 = this.cacheResponse.j();
                long cacheResponseAge = cacheResponseAge();
                long computeFreshnessLifetime = computeFreshnessLifetime();
                if (b7.e() != -1) {
                    computeFreshnessLifetime = Math.min(computeFreshnessLifetime, TimeUnit.SECONDS.toMillis(b7.e()));
                }
                long j8 = 0;
                if (b7.g() != -1) {
                    j6 = TimeUnit.SECONDS.toMillis(b7.g());
                } else {
                    j6 = 0;
                }
                if (!j7.h() && b7.f() != -1) {
                    j8 = TimeUnit.SECONDS.toMillis(b7.f());
                }
                if (!j7.i()) {
                    long j9 = j6 + cacheResponseAge;
                    if (j9 < j8 + computeFreshnessLifetime) {
                        a0.a t02 = this.cacheResponse.t0();
                        if (j9 >= computeFreshnessLifetime) {
                            t02.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (cacheResponseAge > 86400000 && isFreshnessLifetimeHeuristic()) {
                            t02.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new CacheStrategy(null, t02.c());
                    }
                }
                String str2 = this.etag;
                if (str2 != null) {
                    str = "If-None-Match";
                } else {
                    if (this.lastModified != null) {
                        str2 = this.lastModifiedString;
                    } else if (this.servedDate != null) {
                        str2 = this.servedDateString;
                    } else {
                        return new CacheStrategy(this.request, null);
                    }
                    str = "If-Modified-Since";
                }
                t.a d6 = this.request.f().d();
                h.c(str2);
                d6.d(str, str2);
                return new CacheStrategy(this.request.j().l(d6.e()).a(), this.cacheResponse);
            }
            return new CacheStrategy(this.request, null);
        }

        private final long computeFreshnessLifetime() {
            long j6;
            long j7;
            a0 a0Var = this.cacheResponse;
            h.c(a0Var);
            if (a0Var.j().e() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.e());
            }
            Date date = this.expires;
            if (date != null) {
                Date date2 = this.servedDate;
                if (date2 != null) {
                    j7 = date2.getTime();
                } else {
                    j7 = this.receivedResponseMillis;
                }
                long time = date.getTime() - j7;
                if (time <= 0) {
                    return 0L;
                }
                return time;
            }
            if (this.lastModified != null && this.cacheResponse.x0().m().n() == null) {
                Date date3 = this.servedDate;
                if (date3 != null) {
                    j6 = date3.getTime();
                } else {
                    j6 = this.sentRequestMillis;
                }
                Date date4 = this.lastModified;
                h.c(date4);
                long time2 = j6 - date4.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        private final boolean hasConditions(y yVar) {
            if (yVar.e("If-Modified-Since") == null && yVar.e("If-None-Match") == null) {
                return false;
            }
            return true;
        }

        private final boolean isFreshnessLifetimeHeuristic() {
            a0 a0Var = this.cacheResponse;
            h.c(a0Var);
            if (a0Var.j().e() == -1 && this.expires == null) {
                return true;
            }
            return false;
        }

        @NotNull
        public final CacheStrategy compute() {
            CacheStrategy computeCandidate = computeCandidate();
            if (computeCandidate.getNetworkRequest() != null && this.request.b().l()) {
                return new CacheStrategy(null, null);
            }
            return computeCandidate;
        }

        @NotNull
        public final y getRequest$okhttp() {
            return this.request;
        }
    }

    public CacheStrategy(@Nullable y yVar, @Nullable a0 a0Var) {
        this.networkRequest = yVar;
        this.cacheResponse = a0Var;
    }

    @Nullable
    public final a0 getCacheResponse() {
        return this.cacheResponse;
    }

    @Nullable
    public final y getNetworkRequest() {
        return this.networkRequest;
    }
}
