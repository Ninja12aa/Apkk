package I9;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import com.citymarket.nuevaapp.R;
import com.onesignal.core.activities.PermissionsActivity;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RequestPermissionService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LI9/g;", "LH9/f;", "Ln9/e;", "_application", "LJ9/a;", "_preferences", "<init>", "(Ln9/e;LJ9/a;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g implements H9.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f3120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final J9.a f3121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final HashMap<String, H9.f.a> f3124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, a> f3125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f3126g;

    /* JADX INFO: compiled from: RequestPermissionService.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LI9/g$a;", "Ln9/c;", "", "permissionRequestType", "permission", "Ljava/lang/Class;", "callbackClass", "", "fallbackToSettings", "<init>", "(LI9/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;Z)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class a implements p215n9.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f3127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f3128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Class<?> f3129c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f3130d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final AtomicBoolean f3131e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public I9.b f3132f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ g f3133g;

        /* JADX INFO: renamed from: I9.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestPermissionService.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C0042a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ I9.b f3134a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Activity f3135b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0042a(I9.b bVar, Activity activity) {
                super(0);
                this.f3134a = bVar;
                this.f3135b = activity;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Unit invoke() {
                p079f.j jVar;
                p110h.h hVar;
                p110h.h hVar2;
                I9.b bVar = this.f3134a;
                bVar.getClass();
                Activity activity = this.f3135b;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (!bVar.f3105c.invoke().booleanValue() && activity != (jVar = bVar.f3107e) && bVar.f3110h && (activity instanceof p079f.j)) {
                    boolean z10 = false;
                    if (jVar != null && jVar.isChangingConfigurations()) {
                        z10 = true;
                    }
                    StringBuilder sb2 = new StringBuilder("Host activity changed while prompting for ");
                    String str = bVar.f3103a;
                    sb2.append(str);
                    sb2.append(". Rebinding.");
                    S9.a.b(sb2.toString());
                    p079f.j jVar2 = (p079f.j) activity;
                    if (jVar2.getActivityResultRegistry() != bVar.f3108f && (hVar2 = bVar.f3109g) != null) {
                        hVar2.b();
                    }
                    bVar.a(jVar2);
                    if (!z10 && (hVar = bVar.f3109g) != null) {
                        hVar.a(str);
                    }
                }
                return Unit.f31176a;
            }
        }

        public a(@Nullable g gVar, @Nullable String str, @NotNull String str2, Class<?> callbackClass, boolean z10) {
            Intrinsics.checkNotNullParameter(callbackClass, "callbackClass");
            this.f3133g = gVar;
            this.f3127a = str;
            this.f3128b = str2;
            this.f3129c = callbackClass;
            this.f3130d = z10;
            this.f3131e = new AtomicBoolean(false);
        }

        @Override // p215n9.c
        public final void a(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (this.f3131e.get()) {
                return;
            }
            I9.b bVar = this.f3132f;
            if (bVar != null) {
                d.a(new C0042a(bVar, activity));
                return;
            }
            if (activity instanceof PermissionsActivity) {
                this.f3133g.f3120a.e(this);
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) PermissionsActivity.class);
            intent.setFlags(131072);
            intent.putExtra("INTENT_EXTRA_PERMISSION_TYPE", this.f3127a).putExtra("INTENT_EXTRA_ANDROID_PERMISSION_STRING", this.f3128b).putExtra("INTENT_EXTRA_CALLBACK_CLASS", this.f3129c.getName());
            try {
                activity.startActivity(intent);
                activity.overridePendingTransition(R.anim.onesignal_fade_in, R.anim.onesignal_fade_out);
            } catch (ActivityNotFoundException e10) {
                d(activity, e10);
            } catch (SecurityException e11) {
                d(activity, e11);
            }
        }

        public final boolean b() {
            if (!this.f3131e.compareAndSet(false, true)) {
                return false;
            }
            g gVar = this.f3133g;
            gVar.f3120a.e(this);
            String str = this.f3128b;
            if (str != null) {
                gVar.f3125f.remove(str, this);
            }
            return true;
        }

        public final void c() {
            if (b()) {
                f fVar = (f) this.f3133g.f3126g.getValue();
                I9.b bVar = this.f3132f;
                fVar.a(new e(this.f3127a, this.f3128b, this.f3130d, bVar != null ? bVar.f3111i : false), false, null, false);
            }
        }

        public final void d(Activity activity, RuntimeException runtimeException) {
            S9.a.i("PermissionsActivity is missing from the merged manifest. <application tools:node=\"replace\"> drops library activities. Use tools:replace on the specific attribute instead.", runtimeException);
            String str = p041c9.k.f16548a;
            String str2 = this.f3128b;
            if (str2 == null || !(activity instanceof p079f.j)) {
                S9.a.c("No host activity can prompt for " + str2 + ". Completing the prompt as denied.", null);
                c();
                return;
            }
            g gVar = this.f3133g;
            if (gVar.f3125f.putIfAbsent(str2, this) != null) {
                S9.a.i("A host prompt for " + str2 + " is already in flight.", null);
                b();
                return;
            }
            I9.b bVar = new I9.b(this.f3128b, null, new i(gVar), new j(this), new k(this));
            this.f3132f = bVar;
            d.a(new h(this, bVar, activity));
        }

        @Override // p215n9.c
        public final void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }
    }

    /* JADX INFO: compiled from: RequestPermissionService.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LI9/f;", "invoke", "()LI9/f;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function0<f> {
        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final f invoke() {
            g gVar = g.this;
            return new f(gVar, gVar.f3121b);
        }
    }

    public g(@NotNull p215n9.e _application, @NotNull J9.a _preferences) {
        Intrinsics.checkNotNullParameter(_application, "_application");
        Intrinsics.checkNotNullParameter(_preferences, "_preferences");
        this.f3120a = _application;
        this.f3121b = _preferences;
        this.f3124e = new HashMap<>();
        this.f3125f = new ConcurrentHashMap<>();
        this.f3126g = m.b(new b());
    }

    @Override // H9.f
    public final void a(@NotNull String permissionType, @NotNull H9.f.a callback) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f3124e.put(permissionType, callback);
    }

    @Override // H9.f
    public final void b(boolean z10, @Nullable String str, @Nullable String str2, @NotNull Class<?> callbackClass) {
        Intrinsics.checkNotNullParameter(callbackClass, "callbackClass");
        this.f3122c = z10;
        this.f3120a.j(new a(this, str, str2, callbackClass, z10));
    }
}
