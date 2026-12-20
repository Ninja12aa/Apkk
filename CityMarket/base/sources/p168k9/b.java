package p168k9;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lk9/b;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f31075a = new ArrayList();

    @NotNull
    public final e a(@NotNull Function1 create) {
        Intrinsics.checkNotNullParameter(create, "create");
        e eVar = new e(create);
        this.f31075a.add(eVar);
        return eVar;
    }

    @NotNull
    public final f b(@NotNull Class c10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        f fVar = new f(c10);
        this.f31075a.add(fVar);
        return fVar;
    }
}
