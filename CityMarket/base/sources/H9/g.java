package H9;

import androidx.lifecycle.Q;
import com.onesignal.core.activities.PermissionsActivity;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Lambda;
import p363we.H;
import p363we.V;
import p363we.W;

/* JADX INFO: compiled from: PermissionsViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LH9/g;", "Landroidx/lifecycle/Q;", "<init>", "()V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g extends Q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f2845h = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f2846b = m.b(b.f2852a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f2847c = m.b(new c());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final V f2848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final H f2849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final V f2850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f2851g;

    /* JADX INFO: compiled from: PermissionsViewModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"LH9/g$a;", "", "<init>", "()V", "", "DELAY_TIME_CALLBACK_CALL", "I", "", "INTENT_EXTRA_ANDROID_PERMISSION_STRING", "Ljava/lang/String;", "INTENT_EXTRA_CALLBACK_CLASS", "INTENT_EXTRA_PERMISSION_TYPE", "ONESIGNAL_PERMISSION_REQUEST_CODE", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PermissionsViewModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LI9/g;", "invoke", "()LI9/g;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function0<I9.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f2852a = new b();

        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final I9.g invoke() {
            p025b9.f.f16367a.getClass();
            return (I9.g) p025b9.f.d().g(I9.g.class);
        }
    }

    /* JADX INFO: compiled from: PermissionsViewModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LI9/f;", "invoke", "()LI9/f;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function0<I9.f> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final I9.f invoke() {
            int i10 = g.f2845h;
            return (I9.f) ((I9.g) g.this.f2846b.getValue()).f3126g.getValue();
        }
    }

    static {
        new a(null);
    }

    public g() {
        Boolean bool = Boolean.FALSE;
        V vA = W.a(bool);
        this.f2848d = vA;
        this.f2849e = new H(vA, null);
        V vA2 = W.a(bool);
        this.f2850f = vA2;
        new H(vA2, null);
    }

    @Override // androidx.lifecycle.Q
    public final void c() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object d(@NotNull PermissionsActivity permissionsActivity, @Nullable String str, @Nullable String str2, @NotNull p077ed.c cVar) {
        h hVar;
        g gVar;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f2859f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f2859f = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object objF = hVar.f2857d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f2859f;
        if (i11 == 0) {
            q.b(objF);
            hVar.f2854a = this;
            hVar.f2855b = str;
            hVar.f2856c = str2;
            hVar.f2859f = 1;
            objF = p025b9.f.f(permissionsActivity, hVar);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            gVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = hVar.f2856c;
            str = hVar.f2855b;
            gVar = hVar.f2854a;
            q.b(objF);
        }
        if (!((Boolean) objF).booleanValue()) {
            gVar.f2848d.k(null, Boolean.TRUE);
            return Boolean.FALSE;
        }
        if (str == null || str2 == null) {
            gVar.f2848d.k(null, Boolean.TRUE);
            return Boolean.FALSE;
        }
        gVar.f2851g = str;
        return Boolean.TRUE;
    }
}
