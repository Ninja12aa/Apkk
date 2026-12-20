package Ib;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Subscription.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LIb/j;", "Lbc/e;", "LYb/d;", "model", "<init>", "(LYb/d;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class j implements p028bc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Yb.d f3176a;

    public j(@NotNull Yb.d model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.f3176a = model;
    }

    @Override // p028bc.e
    @NotNull
    public final String getId() {
        p041c9.d dVar = p041c9.d.f16542a;
        Yb.d dVar2 = this.f3176a;
        String id2 = dVar2.getId();
        dVar.getClass();
        return p041c9.d.b(id2) ? "" : dVar2.getId();
    }
}
