package S;

import B.r;
import androidx.camera.core.U;
import androidx.camera.core.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenFlashWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0005B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LS/h;", "Landroidx/camera/core/U$j;", "screenFlash", "<init>", "(Landroidx/camera/core/U$j;)V", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h implements U.j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f6694e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final U.j f6695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f6696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public U.k f6698d;

    /* JADX INFO: compiled from: ScreenFlashWrapper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LS/h$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private h(U.j jVar) {
        this.f6695a = jVar;
        this.f6696b = new Object();
    }

    public /* synthetic */ h(U.j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar);
    }

    @Override // androidx.camera.core.U.j
    public final void a(long j10, @NotNull U.k screenFlashListener) {
        Intrinsics.checkNotNullParameter(screenFlashListener, "screenFlashListener");
        synchronized (this.f6696b) {
            this.f6697c = true;
            this.f6698d = screenFlashListener;
            Unit unit = Unit.f31176a;
        }
        U.j jVar = this.f6695a;
        if (jVar != null) {
            jVar.a(j10, new r(this, 7));
        } else {
            h0.b("ScreenFlashWrapper", "apply: screenFlash is null!");
            c();
        }
    }

    public final void b() {
        synchronized (this.f6696b) {
            try {
                if (this.f6697c) {
                    U.j jVar = this.f6695a;
                    if (jVar != null) {
                        jVar.clear();
                    } else {
                        h0.b("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    h0.f("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.f6697c = false;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f6696b) {
            try {
                U.k kVar = this.f6698d;
                if (kVar != null) {
                    kVar.a();
                }
                this.f6698d = null;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.U.j
    public final void clear() {
        b();
    }
}
