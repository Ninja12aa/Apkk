package I9;

import android.app.Activity;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p238p0.C3144a;

/* JADX INFO: compiled from: HostPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LI9/b;", "", "", "permission", "Lc9/e;", "wrapper", "Lkotlin/Function0;", "Landroid/app/Activity;", "currentActivity", "", "isComplete", "Lkotlin/Function2;", "", "onResult", "<init>", "(Ljava/lang/String;Lc9/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f3102j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f3103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function0<Activity> f3104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function0<Boolean> f3105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function2<Boolean, Boolean, Unit> f3106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public p079f.j f3107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public p110h.e f3108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public p110h.h f3109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3111i;

    /* JADX INFO: compiled from: HostPrompt.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LI9/b$a;", "", "<init>", "()V", "", "REGISTRY_KEY_PREFIX", "Ljava/lang/String;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull String permission, @Nullable p041c9.e eVar, @NotNull Function0<? extends Activity> currentActivity, @NotNull Function0<Boolean> isComplete, @NotNull Function2<? super Boolean, ? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        Intrinsics.checkNotNullParameter(isComplete, "isComplete");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.f3103a = permission;
        this.f3104b = currentActivity;
        this.f3105c = isComplete;
        this.f3106d = onResult;
    }

    public final void a(p079f.j jVar) {
        this.f3107e = jVar;
        this.f3108f = jVar.getActivityResultRegistry();
        p110h.h hVarD = jVar.getActivityResultRegistry().d("com.onesignal.core.permissions.HOST_PROMPT#" + this.f3103a, new p126i.c(), new I9.a(this, 0));
        Intrinsics.checkNotNullExpressionValue(hVarD, "register(...)");
        if (!this.f3105c.invoke().booleanValue()) {
            this.f3109g = hVarD;
        } else {
            hVarD.b();
            this.f3109g = null;
        }
    }

    public final Boolean b(Activity activity) {
        Object objA;
        if (activity == null) {
            return null;
        }
        try {
            Result.a aVar = Result.f10350b;
            objA = Boolean.valueOf(C3144a.f(activity, this.f3103a));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        return (Boolean) (objA instanceof Result.b ? null : objA);
    }

    public final boolean c(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Boolean boolB = b(activity);
        this.f3111i = boolB != null ? boolB.booleanValue() : false;
        if (!(activity instanceof p079f.j)) {
            return false;
        }
        this.f3110h = true;
        a((p079f.j) activity);
        p110h.h hVar = this.f3109g;
        String str = this.f3103a;
        if (hVar != null) {
            hVar.a(str);
        }
        S9.a.b("Prompting for " + str + " on the host activity result registry.");
        return true;
    }
}
