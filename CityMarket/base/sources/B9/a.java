package B9;

import com.onesignal.common.threading.F;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.m;
import p316te.L0;
import p316te.P;
import p316te.S0;
import p316te.V0;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LB9/a;", "LA9/b;", "LB9/h;", "_connectionFactory", "LJ9/a;", "_prefs", "Lt9/b;", "_configModelStore", "LN9/a;", "_time", "Lx9/c;", "_installIdService", "Lx9/b;", "_fidEnv", "<init>", "(LB9/h;LJ9/a;Lt9/b;LN9/a;Lx9/c;Lx9/b;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements A9.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f560h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final J9.a f562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p311t9.b f563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final N9.a f564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p374x9.c f565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p374x9.b f566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f567g;

    /* JADX INFO: renamed from: B9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpClient.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LB9/a$a;", "", "<init>", "()V", "", "OS_ACCEPT_HEADER", "Ljava/lang/String;", "OS_API_VERSION", "", "THREAD_ID", "I", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0008a {
        private C0008a() {
        }

        public /* synthetic */ C0008a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0008a(null);
    }

    public a(@NotNull h _connectionFactory, @NotNull J9.a _prefs, @NotNull p311t9.b _configModelStore, @NotNull N9.a _time, @NotNull p374x9.c _installIdService, @NotNull p374x9.b _fidEnv) {
        Intrinsics.checkNotNullParameter(_connectionFactory, "_connectionFactory");
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_installIdService, "_installIdService");
        Intrinsics.checkNotNullParameter(_fidEnv, "_fidEnv");
        this.f561a = _connectionFactory;
        this.f562b = _prefs;
        this.f563c = _configModelStore;
        this.f564d = _time;
        this.f565e = _installIdService;
        this.f566f = _fidEnv;
    }

    public static final void f(a aVar, String str, URL url, JSONObject jSONObject, Map map) {
        String strG;
        aVar.getClass();
        String strN = CollectionsKt.N(map.entrySet(), null, null, null, 0, null, 63);
        if (str == null) {
            str = "GET";
        }
        if (jSONObject != null) {
            p041c9.i.f16544a.getClass();
            strG = p041c9.i.g(jSONObject);
        } else {
            strG = null;
        }
        S9.a.b("HttpClient: Request Sent = " + str + ' ' + url + " - Body: " + strG + " - Headers: " + strN);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object g(a aVar, String str, String str2, JSONObject jSONObject, int i10, i iVar, p077ed.c cVar) {
        d dVar;
        I i11;
        aVar.getClass();
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i12 = dVar.f587d;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                dVar.f587d = i12 - Integer.MIN_VALUE;
            } else {
                dVar = new d(aVar, cVar);
            }
        } else {
            dVar = new d(aVar, cVar);
        }
        Object obj = dVar.f585b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = dVar.f587d;
        if (i13 == 0) {
            q.b(obj);
            I i14 = new I();
            L0 l0B = F.b(new e(aVar, str, i10, jSONObject, str2, iVar, i14, null));
            dVar.f584a = i14;
            dVar.f587d = 1;
            if (l0B.n(dVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i11 = i14;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = dVar.f584a;
            q.b(obj);
        }
        T t10 = i11.f31220a;
        Intrinsics.c(t10);
        return t10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    public static final Integer h(a aVar, HttpURLConnection httpURLConnection) {
        int httpRetryAfterParseFailFallback;
        aVar.getClass();
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        p311t9.b bVar = aVar.f563c;
        Double d10 = null;
        if (headerField == null) {
            if (httpURLConnection.getResponseCode() == 429) {
                return Integer.valueOf(bVar.f().getHttpRetryAfterParseFailFallback());
            }
            return null;
        }
        S9.a.b("HttpClient: Response Retry-After: ".concat(headerField));
        double seconds = TimeUnit.MILLISECONDS.toSeconds(bVar.f().getMaxRetryAfter());
        Double dE = m.e(StringsKt.X(headerField).toString());
        if (dE != null) {
            double dDoubleValue = dE.doubleValue();
            if (!Double.isInfinite(dDoubleValue) && !Double.isNaN(dDoubleValue) && dDoubleValue >= 0.0d) {
                d10 = dE;
            }
            if (d10 != null) {
                httpRetryAfterParseFailFallback = (int) Math.ceil(Math.min(d10.doubleValue(), seconds));
            } else {
                httpRetryAfterParseFailFallback = bVar.f().getHttpRetryAfterParseFailFallback();
            }
        } else {
            httpRetryAfterParseFailFallback = bVar.f().getHttpRetryAfterParseFailFallback();
        }
        return Integer.valueOf(httpRetryAfterParseFailFallback);
    }

    @Override // A9.b
    @Nullable
    public final Object a(@NotNull String str, @NotNull JSONObject jSONObject, @Nullable i iVar, @NotNull p077ed.c cVar) {
        return i(str, "PATCH", jSONObject, this.f563c.f().getHttpTimeout(), iVar, cVar);
    }

    @Override // A9.b
    @Nullable
    public final Object b(@NotNull String str, @Nullable i iVar, @NotNull p077ed.c cVar) {
        return i(str, "DELETE", null, this.f563c.f().getHttpTimeout(), iVar, cVar);
    }

    @Override // A9.b
    @Nullable
    public final Object c(@NotNull String str, @NotNull JSONObject jSONObject, @Nullable i iVar, @NotNull p077ed.c cVar) {
        return i(str, "PUT", jSONObject, this.f563c.f().getHttpTimeout(), iVar, cVar);
    }

    @Override // A9.b
    @Nullable
    public final Object d(@NotNull String str, @NotNull JSONObject jSONObject, @Nullable i iVar, @NotNull p077ed.c cVar) {
        return i(str, "POST", jSONObject, this.f563c.f().getHttpTimeout(), iVar, cVar);
    }

    @Override // A9.b
    @Nullable
    public final Object e(@NotNull String str, @Nullable i iVar, @NotNull p077ed.c cVar) {
        return i(str, null, null, this.f563c.f().getHttpGetTimeout(), iVar, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x011b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object i(String str, String str2, JSONObject jSONObject, int i10, i iVar, p077ed.c cVar) {
        b bVar;
        int i11;
        String str3;
        a aVar;
        String str4;
        JSONObject jSONObject2;
        i iVar2;
        JSONObject jSONObject3;
        i iVar3;
        a aVar2;
        S0 s10;
        String str5;
        String str6 = str2;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i12 = bVar.f576i;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                bVar.f576i = i12 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objB = bVar.f574g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = bVar.f576i;
        try {
            try {
                if (i13 == 0) {
                    q.b(objB);
                    if (str6 != null) {
                        Boolean consentRequired = this.f563c.f().getConsentRequired();
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.a(consentRequired, bool) && !Intrinsics.a(this.f563c.f().getConsentGiven(), bool)) {
                            S9.a.i(str6 + " `" + str + "` was called before the user provided privacy consent. Your application is set to require the user's privacy consent before the OneSignal SDK can be initialized. Please ensure the user has provided consent before calling this method. You can check the latest OneSignal consent status by calling OneSignal.privacyConsent", null);
                            return new A9.a(0, null, null, null, null, 24, null);
                        }
                    }
                    long jA = this.f567g - this.f564d.a();
                    if (jA > 0) {
                        bVar.f568a = this;
                        bVar.f569b = str;
                        bVar.f570c = str6;
                        jSONObject3 = jSONObject;
                        bVar.f571d = jSONObject3;
                        iVar3 = iVar;
                        bVar.f572e = iVar3;
                        i11 = i10;
                        bVar.f573f = i11;
                        bVar.f576i = 1;
                        if (P.a(jA, bVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        str3 = str;
                        aVar2 = this;
                    } else {
                        i11 = i10;
                        str3 = str;
                        aVar = this;
                        str4 = str6;
                        jSONObject2 = jSONObject;
                        iVar2 = iVar;
                    }
                    aVar.getClass();
                    c cVar2 = new c(aVar, str3, str4, jSONObject2, i11, iVar2, null);
                    bVar.f568a = str3;
                    bVar.f569b = null;
                    bVar.f570c = null;
                    bVar.f571d = null;
                    bVar.f572e = null;
                    bVar.f576i = 2;
                    objB = V0.b(i11 + 5000, cVar2, bVar);
                    if (objB == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return objB;
                }
                if (i13 != 1) {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = (String) bVar.f568a;
                    try {
                        q.b(objB);
                        return objB;
                    } catch (S0 e10) {
                        s10 = e10;
                        S9.a.d("HttpClient: Request timed out: " + str5, s10);
                        return new A9.a(0, null, s10, null, null, 24, null);
                    }
                }
                int i14 = bVar.f573f;
                i iVar4 = bVar.f572e;
                JSONObject jSONObject4 = bVar.f571d;
                String str7 = bVar.f570c;
                str3 = bVar.f569b;
                aVar2 = (a) bVar.f568a;
                q.b(objB);
                i11 = i14;
                jSONObject3 = jSONObject4;
                iVar3 = iVar4;
                str6 = str7;
                aVar.getClass();
                c cVar3 = new c(aVar, str3, str4, jSONObject2, i11, iVar2, null);
                bVar.f568a = str3;
                bVar.f569b = null;
                bVar.f570c = null;
                bVar.f571d = null;
                bVar.f572e = null;
                bVar.f576i = 2;
                objB = V0.b(i11 + 5000, cVar3, bVar);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objB;
            } catch (S0 e11) {
                s10 = e11;
                str5 = str3;
                S9.a.d("HttpClient: Request timed out: " + str5, s10);
                return new A9.a(0, null, s10, null, null, 24, null);
            }
            str4 = str6;
            jSONObject2 = jSONObject3;
            iVar2 = iVar3;
            aVar = aVar2;
        } catch (Throwable th) {
            return new A9.a(0, null, th, null, null, 24, null);
        }
    }
}
