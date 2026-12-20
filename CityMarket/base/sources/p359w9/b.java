package p359w9;

import Db.B;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p343v9.c;

/* JADX INFO: compiled from: DatabaseProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lw9/b;", "Lv9/c;", "Ln9/e;", "_application", "<init>", "(Ln9/e;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f36873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f36874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public c f36875c;

    public b(@NotNull e _application) {
        Intrinsics.checkNotNullParameter(_application, "_application");
        this.f36873a = _application;
        this.f36874b = new Object();
    }

    @Override // p343v9.c
    @NotNull
    public final c a() {
        if (this.f36875c == null) {
            synchronized (this.f36874b) {
                try {
                    if (this.f36875c == null) {
                        this.f36875c = new c(new B(), this.f36873a.f(), 0, 4, null);
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c cVar = this.f36875c;
        Intrinsics.c(cVar);
        return cVar;
    }
}
