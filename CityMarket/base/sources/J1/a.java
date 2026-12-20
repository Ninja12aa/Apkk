package J1;

import H1.k;
import H1.m;
import android.content.Context;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionWindowBackend.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LJ1/a;", "LI1/a;", "backend", "<init>", "(LI1/a;)V", "a", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements I1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C0045a f3374b = new C0045a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final I1.a f3375a;

    /* JADX INFO: renamed from: J1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExtensionWindowBackend.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LJ1/a$a;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0045a {
        private C0045a() {
        }

        public /* synthetic */ C0045a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a(@NotNull I1.a backend) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.f3375a = backend;
    }

    @Override // I1.a
    public final void a(@NotNull Context context, @NotNull androidx.profileinstaller.e executor, @NotNull k callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f3375a.a(context, executor, callback);
    }

    @Override // I1.a
    public final void b(@NotNull D0.a<m> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f3375a.b(callback);
    }
}
