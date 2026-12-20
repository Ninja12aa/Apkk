package p406z9;

import U9.g;
import U9.i;
import U9.j;
import U9.k;
import U9.r;
import android.content.Context;
import com.onesignal.features.FeatureFlag;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p136i9.e;
import p136i9.h;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FeatureManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u000bB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lz9/a;", "Lz9/b;", "LM9/b;", "Li9/e;", "Lt9/a;", "Lt9/b;", "configModelStore", "Ln9/e;", "applicationService", "<init>", "(Lt9/b;Ln9/e;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p406z9.b, M9.b, e<p311t9.a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final C0510a f38286e = new C0510a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final EmptyList f38287f = EmptyList.f31207a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p311t9.b f38288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p215n9.e f38289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final g f38290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f38291d;

    /* JADX INFO: renamed from: z9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FeatureManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lz9/a$a;", "", "<init>", "()V", "", "", "localFeatureOverrides", "Ljava/util/List;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0510a {
        private C0510a() {
        }

        public /* synthetic */ C0510a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FeatureManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<List<? extends String>> {
        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            return a.this.f38288a.f().getSdkRemoteFeatureFlags();
        }
    }

    /* JADX INFO: compiled from: FeatureManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Context> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Context invoke() {
            C0510a c0510a = a.f38286e;
            a aVar = a.this;
            aVar.getClass();
            try {
                return aVar.f38289b.f();
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public a(@NotNull p311t9.b configModelStore, @NotNull p215n9.e applicationService) {
        Intrinsics.checkNotNullParameter(configModelStore, "configModelStore");
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        this.f38288a = configModelStore;
        this.f38289b = applicationService;
        g gVar = new g();
        this.f38290c = gVar;
        S9.a.b("OneSignal: FeatureManager initializing from cached config features");
        EmptyList localOverrides = f38287f;
        localOverrides.getClass();
        d dVar = d.f38297a;
        c cVar = new c();
        dVar.getClass();
        r startup = d.a(cVar);
        S9.a.b("OneSignal: startup flags source=" + startup.f8380a + " enabled=" + startup.f8381b);
        try {
            List<String> remoteKeys = configModelStore.f().getSdkRemoteFeatureFlags();
            Intrinsics.checkNotNullParameter(remoteKeys, "remoteKeys");
            Intrinsics.checkNotNullParameter(startup, "startup");
            Intrinsics.checkNotNullParameter(localOverrides, "localOverrides");
            d((List) gVar.f8356a.a(new k(gVar, startup, remoteKeys, localOverrides)));
        } catch (Throwable th) {
            S9.a.c("OneSignal: Failed to initialize feature states from cached config", th);
            g gVar2 = this.f38290c;
            EmptyList remoteKeys2 = EmptyList.f31207a;
            gVar2.getClass();
            Intrinsics.checkNotNullParameter(remoteKeys2, "remoteKeys");
            Intrinsics.checkNotNullParameter(startup, "startup");
            Intrinsics.checkNotNullParameter(localOverrides, "localOverrides");
        }
        this.f38288a.q(this);
    }

    public static void d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            U9.a aVar = (U9.a) it.next();
            S9.a.d("OneSignal: Feature " + aVar.f8343a + " changed remotely to " + aVar.f8344b + " but is NEXT_RUN, keeping current run value=" + aVar.f8345c, null);
        }
    }

    @Override // p136i9.e
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(args.f28817c, "sdkRemoteFeatureFlags") || Intrinsics.a(args.f28817c, "sdkRemoteFeatureFlagMetadata")) {
            S9.a.b("OneSignal: FeatureManager.onModelUpdated(property=" + args.f28817c + ", tag=" + tag + ')');
            if (this.f38291d && Intrinsics.a(args.f28817c, "sdkRemoteFeatureFlags")) {
                e();
            }
            try {
                f(this.f38288a.f());
            } catch (Throwable th) {
                S9.a.c("OneSignal: Failed to refresh features on model update", th);
            }
        }
    }

    @Override // p406z9.b
    public final boolean b(@NotNull FeatureFlag feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        g gVar = this.f38290c;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(feature, "feature");
        return ((Boolean) gVar.f8356a.a(new i(gVar, feature))).booleanValue();
    }

    @Override // p406z9.b
    @NotNull
    public final List<String> c() {
        g gVar = this.f38290c;
        gVar.getClass();
        return (List) gVar.f8356a.a(new U9.h(gVar));
    }

    public final void e() {
        try {
            d dVar = d.f38297a;
            Context contextF = this.f38289b.f();
            b bVar = new b();
            dVar.getClass();
            d.b(contextF, bVar);
        } catch (Throwable th) {
            S9.a.c("OneSignal: failed to mirror startup flags: " + th.getMessage(), th);
        }
    }

    public final void f(p311t9.a aVar) {
        List<String> remoteKeys = aVar.getSdkRemoteFeatureFlags();
        g gVar = this.f38290c;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(remoteKeys, "remoteKeys");
        EmptyList localOverrides = f38287f;
        Intrinsics.checkNotNullParameter(localOverrides, "localOverrides");
        d((List) gVar.f8356a.a(new j(gVar, remoteKeys, false, localOverrides)));
    }

    @Override // p136i9.e
    public final void j(p136i9.g gVar, String tag) {
        p311t9.a model = (p311t9.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        S9.a.b("OneSignal: FeatureManager.onModelReplaced(tag=" + tag + ')');
        if (this.f38291d) {
            e();
        }
        if (Intrinsics.a(tag, "HYDRATE") || Intrinsics.a(tag, "NORMAL")) {
            try {
                f(model);
            } catch (Throwable th) {
                S9.a.c("OneSignal: Failed to refresh features on model replace", th);
            }
        }
    }

    @Override // M9.b
    public final void start() {
        this.f38291d = true;
        e();
    }
}
