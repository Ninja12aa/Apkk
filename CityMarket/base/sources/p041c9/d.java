package p041c9;

import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: IDManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lc9/d;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f16542a = new d();

    private d() {
    }

    @NotNull
    public static String a() {
        return "local-" + UUID.randomUUID();
    }

    public static boolean b(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return n.q(id2, "local-", false);
    }
}
