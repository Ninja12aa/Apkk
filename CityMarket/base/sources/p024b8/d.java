package p024b8;

import O7.e;
import Y7.C1280b;
import Y7.C1298u;
import Y7.U;
import android.os.Build;
import android.util.Log;
import java.util.Map;
import kotlin.q;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Regex;
import p174kotlin.time.Duration;
import p174kotlin.time.DurationUnit;

/* JADX INFO: compiled from: RemoteSettings.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000eB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lb8/d;", "Lb8/s;", "LY7/U;", "timeProvider", "LO7/e;", "firebaseInstallationsApi", "LY7/b;", "appInfo", "Lb8/a;", "configsFetcher", "Lb8/n;", "settingsCache", "<init>", "(LY7/U;LO7/e;LY7/b;Lb8/a;Lb8/n;)V", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d implements s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f16301g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f16302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Regex f16303i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final U f16304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f16305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C1280b f16306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p024b8.a f16307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final n f16308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Ce.d f16309f;

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb8/d$a;", "", "<init>", "()V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "com.google.firebase.sessions.settings.RemoteSettings", f = "RemoteSettings.kt", l = {165, 78, 95}, m = "updateSettings", v = 1)
    public static final class b extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ce.a f16310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16311b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f16313d;

        public b(p045cd.b<? super b> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16311b = obj;
            this.f16313d |= Integer.MIN_VALUE;
            return d.this.d(this);
        }
    }

    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {WebSocketProtocol.PAYLOAD_SHORT}, m = "invokeSuspend", v = 1)
    public static final class c extends i implements Function2<JSONObject, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16315b;

        public c(p045cd.b<? super c> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            c cVar = d.this.new c(bVar);
            cVar.f16315b = obj;
            return cVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(JSONObject jSONObject, p045cd.b<? super Unit> bVar) {
            return ((c) create(jSONObject, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws JSONException {
            Boolean bool;
            Double d10;
            Integer num;
            int iIntValue;
            Integer num2;
            Double d11;
            Boolean bool2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16314a;
            if (i10 == 0) {
                q.b(obj);
                JSONObject jSONObject = (JSONObject) this.f16315b;
                Log.d("FirebaseSessions", "Fetched settings: " + jSONObject);
                Integer num3 = null;
                if (jSONObject.has("app_quality")) {
                    Object obj2 = jSONObject.get("app_quality");
                    Intrinsics.d(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject2 = (JSONObject) obj2;
                    try {
                        bool2 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            d11 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                            try {
                                num2 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                                try {
                                    if (jSONObject2.has("cache_duration")) {
                                        num3 = (Integer) jSONObject2.get("cache_duration");
                                    }
                                } catch (JSONException e10) {
                                    e = e10;
                                    Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e);
                                }
                            } catch (JSONException e11) {
                                e = e11;
                                num2 = null;
                            }
                        } catch (JSONException e12) {
                            e = e12;
                            num2 = null;
                            d11 = null;
                        }
                    } catch (JSONException e13) {
                        e = e13;
                        num2 = null;
                        d11 = null;
                        bool2 = null;
                    }
                    num = num2;
                    d10 = d11;
                    bool = bool2;
                } else {
                    bool = null;
                    d10 = null;
                    num = null;
                }
                d dVar = d.this;
                n nVar = dVar.f16308e;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    d.f16301g.getClass();
                    iIntValue = d.f16302h;
                }
                i iVar = new i(bool, d10, num, new Integer(iIntValue), new Long(dVar.f16304a.a().f9975c));
                this.f16314a = 1;
                if (nVar.c(iVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: b8.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RemoteSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "msg", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", f = "RemoteSettings.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class C0209d extends i implements Function2<String, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f16317a;

        public C0209d(p045cd.b<? super C0209d> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            C0209d c0209d = new C0209d(bVar);
            c0209d.f16317a = obj;
            return c0209d;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(String str, p045cd.b<? super Unit> bVar) {
            return ((C0209d) create(str, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.f16317a));
            return Unit.f31176a;
        }
    }

    static {
        Duration.a aVar = Duration.f32970b;
        f16302h = (int) Duration.m(p174kotlin.time.b.e(24, DurationUnit.HOURS), DurationUnit.SECONDS);
        f16303i = new Regex("com/google/firebase/sessions//");
    }

    public d(@NotNull U timeProvider, @NotNull e firebaseInstallationsApi, @NotNull C1280b appInfo, @NotNull p024b8.a configsFetcher, @NotNull n settingsCache) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(configsFetcher, "configsFetcher");
        Intrinsics.checkNotNullParameter(settingsCache, "settingsCache");
        this.f16304a = timeProvider;
        this.f16305b = firebaseInstallationsApi;
        this.f16306c = appInfo;
        this.f16307d = configsFetcher;
        this.f16308e = settingsCache;
        this.f16309f = Ce.e.a();
    }

    @Override // p024b8.s
    @Nullable
    public final Boolean a() {
        return this.f16308e.e();
    }

    @Override // p024b8.s
    @Nullable
    public final Duration b() {
        Integer numB = this.f16308e.b();
        if (numB == null) {
            return null;
        }
        Duration.a aVar = Duration.f32970b;
        return Duration.d(p174kotlin.time.b.e(numB.intValue(), DurationUnit.SECONDS));
    }

    @Override // p024b8.s
    @Nullable
    public final Double c() {
        return this.f16308e.a();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a5 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:21:0x0044, B:46:0x009b, B:48:0x00a5, B:51:0x00b0), top: B:63:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0 A[Catch: all -> 0x0048, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:21:0x0044, B:46:0x009b, B:48:0x00a5, B:51:0x00b0), top: B:63:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x012a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00b0, please report this as an issue */
    @Override // p024b8.s
    @Nullable
    public final Object d(@NotNull p045cd.b<? super Unit> bVar) throws Throwable {
        b bVar2;
        Ce.a aVar;
        Ce.a aVar2;
        Throwable th;
        Ce.a aVar3;
        String str;
        Map mapH;
        p024b8.a aVar4;
        c cVar;
        C0209d c0209d;
        if (bVar instanceof b) {
            bVar2 = (b) bVar;
            int i10 = bVar2.f16313d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar2.f16313d = i10 - Integer.MIN_VALUE;
            } else {
                bVar2 = new b(bVar);
            }
        } else {
            bVar2 = new b(bVar);
        }
        Object obj = bVar2.f16311b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar2.f16313d;
        n nVar = this.f16308e;
        try {
            if (i11 == 0) {
                q.b(obj);
                Ce.d dVar = this.f16309f;
                if (!dVar.e() && !nVar.d()) {
                    return Unit.f31176a;
                }
                bVar2.f16310a = dVar;
                bVar2.f16313d = 1;
                Object objA = dVar.a(bVar2, null);
                aVar = dVar;
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar2 = bVar2.f16310a;
                        try {
                            q.b(obj);
                            aVar2 = aVar2;
                            Unit unit = Unit.f31176a;
                            aVar2.b(null);
                            return Unit.f31176a;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar2.b(null);
                            throw th;
                        }
                    }
                    Ce.a aVar5 = bVar2.f16310a;
                    try {
                        q.b(obj);
                        aVar3 = aVar5;
                        str = ((C1298u) obj).f10080a;
                        if (Intrinsics.a(str, "")) {
                            Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                            Unit unit2 = Unit.f31176a;
                            aVar3.b(null);
                            return unit2;
                        }
                        Pair pair = new Pair("X-Crashlytics-Installation-ID", str);
                        String str2 = Build.MANUFACTURER + Build.MODEL;
                        Regex regex = f16303i;
                        Pair pair2 = new Pair("X-Crashlytics-Device-Model", regex.replace(str2, ""));
                        String INCREMENTAL = Build.VERSION.INCREMENTAL;
                        Intrinsics.checkNotNullExpressionValue(INCREMENTAL, "INCREMENTAL");
                        Pair pair3 = new Pair("X-Crashlytics-OS-Build-Version", regex.replace(INCREMENTAL, ""));
                        String RELEASE = Build.VERSION.RELEASE;
                        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                        mapH = I.h(pair, pair2, pair3, new Pair("X-Crashlytics-OS-Display-Version", regex.replace(RELEASE, "")), new Pair("X-Crashlytics-API-Client-Version", this.f16306c.f9987c));
                        Log.d("FirebaseSessions", "Fetching settings from server.");
                        aVar4 = this.f16307d;
                        cVar = new c(null);
                        c0209d = new C0209d(null);
                        bVar2.f16310a = aVar3;
                        bVar2.f16313d = 3;
                        if (aVar4.a(mapH, cVar, c0209d, bVar2) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        aVar2 = aVar3;
                        Unit unit3 = Unit.f31176a;
                        aVar2.b(null);
                        return Unit.f31176a;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar5;
                        aVar2.b(null);
                        throw th;
                    }
                }
                Ce.a aVar6 = bVar2.f16310a;
                q.b(obj);
                aVar = aVar6;
            }
            if (!nVar.d()) {
                Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                Unit unit4 = Unit.f31176a;
                aVar.b(null);
                return unit4;
            }
            C1298u.a aVar7 = C1298u.f10079c;
            e eVar = this.f16305b;
            bVar2.f16310a = aVar;
            bVar2.f16313d = 2;
            Object objA2 = aVar7.a(eVar, bVar2);
            if (objA2 == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar3 = aVar;
            obj = objA2;
            str = ((C1298u) obj).f10080a;
            if (Intrinsics.a(str, "")) {
                Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                Unit unit5 = Unit.f31176a;
                aVar3.b(null);
                return unit5;
            }
            Pair pair4 = new Pair("X-Crashlytics-Installation-ID", str);
            String str3 = Build.MANUFACTURER + Build.MODEL;
            Regex regex2 = f16303i;
            Pair pair5 = new Pair("X-Crashlytics-Device-Model", regex2.replace(str3, ""));
            String INCREMENTAL2 = Build.VERSION.INCREMENTAL;
            Intrinsics.checkNotNullExpressionValue(INCREMENTAL2, "INCREMENTAL");
            Pair pair6 = new Pair("X-Crashlytics-OS-Build-Version", regex2.replace(INCREMENTAL2, ""));
            String RELEASE2 = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE2, "RELEASE");
            mapH = I.h(pair4, pair5, pair6, new Pair("X-Crashlytics-OS-Display-Version", regex2.replace(RELEASE2, "")), new Pair("X-Crashlytics-API-Client-Version", this.f16306c.f9987c));
            Log.d("FirebaseSessions", "Fetching settings from server.");
            aVar4 = this.f16307d;
            cVar = new c(null);
            c0209d = new C0209d(null);
            bVar2.f16310a = aVar3;
            bVar2.f16313d = 3;
            if (aVar4.a(mapH, cVar, c0209d, bVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar2 = aVar3;
            Unit unit6 = Unit.f31176a;
            aVar2.b(null);
            return Unit.f31176a;
        } catch (Throwable th4) {
            aVar2 = aVar;
            th = th4;
            aVar2.b(null);
            throw th;
        }
    }
}
