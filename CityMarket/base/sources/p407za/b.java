package p407za;

import H9.f;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.citymarket.nuevaapp.R;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.C2653o;
import com.onesignal.common.threading.O;
import com.onesignal.core.activities.PermissionsActivity;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p215n9.e;

/* JADX INFO: compiled from: LocationPermissionController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u000bB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lza/b;", "LH9/f$a;", "LM9/b;", "Lg9/d;", "Lza/a;", "LH9/f;", "_requestPermission", "Ln9/e;", "_applicationService", "<init>", "(LH9/f;Ln9/e;)V", "a", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements f.a, M9.b, p104g9.d<p407za.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f38300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f38301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final O<Boolean> f38302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C2653o<Boolean> f38303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p104g9.b<p407za.a> f38304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public String f38305f;

    /* JADX INFO: compiled from: LocationPermissionController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lza/b$a;", "", "<init>", "()V", "", "PERMISSION_TYPE", "Ljava/lang/String;", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: za.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocationPermissionController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lza/a;", "it", "", "invoke", "(Lza/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class C0511b extends Lambda implements Function1<p407za.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0511b f38306a = new C0511b();

        public C0511b() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p407za.a aVar) {
            p407za.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.c(true);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: LocationPermissionController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lza/a;", "it", "", "invoke", "(Lza/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<p407za.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f38307a = new c();

        public c() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p407za.a aVar) {
            p407za.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.c(false);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: LocationPermissionController.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"za/b$d", "LH9/e$a;", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class d implements H9.e.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Activity f38309b;

        /* JADX INFO: compiled from: LocationPermissionController.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"za/b$d$a", "Ln9/b;", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class a extends p215n9.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f38310a;

            /* JADX INFO: renamed from: za.b$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LocationPermissionController.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lza/a;", "it", "", "invoke", "(Lza/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
            public static final class C0512a extends Lambda implements Function1<p407za.a, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f38311a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0512a(boolean z10) {
                    super(1);
                    this.f38311a = z10;
                }

                @Override // p174kotlin.jvm.functions.Function1
                public final Unit invoke(p407za.a aVar) {
                    p407za.a it = aVar;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.c(this.f38311a);
                    return Unit.f31176a;
                }
            }

            public a(b bVar) {
                this.f38310a = bVar;
            }

            @Override // p215n9.b, p215n9.d
            public final void L(boolean z10) {
                if (z10) {
                    return;
                }
                b bVar = this.f38310a;
                bVar.f38301b.h(this);
                AndroidUtils androidUtils = AndroidUtils.f25600a;
                String str = bVar.f38305f;
                androidUtils.getClass();
                boolean zF = AndroidUtils.f(str, true, bVar.f38301b);
                bVar.f38302c.b(Boolean.valueOf(zF));
                bVar.f38304e.a(new C0512a(zF));
            }
        }

        /* JADX INFO: renamed from: za.b$d$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocationPermissionController.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lza/a;", "it", "", "invoke", "(Lza/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public static final class C0513b extends Lambda implements Function1<p407za.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0513b f38312a = new C0513b();

            public C0513b() {
                super(1);
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Unit invoke(p407za.a aVar) {
                p407za.a it = aVar;
                Intrinsics.checkNotNullParameter(it, "it");
                it.c(false);
                return Unit.f31176a;
            }
        }

        public d(Activity activity) {
            this.f38309b = activity;
        }

        @Override // H9.e.a
        public final void a() {
            b bVar = b.this;
            bVar.f38301b.d(new a(bVar));
            e.f38318a.getClass();
            Activity context = this.f38309b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            context.startActivity(intent);
        }

        @Override // H9.e.a
        public final void b() {
            b bVar = b.this;
            bVar.f38302c.b(Boolean.FALSE);
            bVar.f38304e.a(C0513b.f38312a);
        }
    }

    static {
        new a(null);
    }

    public b(@NotNull f _requestPermission, @NotNull e _applicationService) {
        Intrinsics.checkNotNullParameter(_requestPermission, "_requestPermission");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        this.f38300a = _requestPermission;
        this.f38301b = _applicationService;
        this.f38302c = new O<>();
        this.f38303d = new C2653o<>();
        this.f38304e = new p104g9.b<>();
        this.f38305f = "";
    }

    public static final void l(b bVar, Activity activity) {
        H9.e eVar = H9.e.f2844a;
        String string = activity.getString(R.string.location_permission_name_for_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = activity.getString(R.string.location_permission_settings_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        d dVar = bVar.new d(activity);
        eVar.getClass();
        H9.e.a(activity, string, string2, dVar);
    }

    @Override // H9.f.a
    public final void a() {
        this.f38302c.b(Boolean.TRUE);
        this.f38304e.a(C0511b.f38306a);
    }

    @Override // H9.f.a
    public final void f(boolean z10) {
        if (!z10) {
            this.f38302c.b(Boolean.FALSE);
            this.f38304e.a(c.f38307a);
            return;
        }
        e eVar = this.f38301b;
        Activity activityI = eVar.getF25776f();
        if (activityI == null || (activityI instanceof PermissionsActivity)) {
            eVar.j(new p407za.d(this));
        } else {
            l(this, activityI);
        }
    }

    @Override // M9.b
    public final void start() {
        this.f38300a.a("LOCATION", this);
    }
}
