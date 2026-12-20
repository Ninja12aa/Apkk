package Ce;

import org.jetbrains.annotations.NotNull;
import p395ye.C;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C f1092a = new C("NO_OWNER");

    static {
        new C("ALREADY_LOCKED_BY_OWNER");
    }

    public static d a() {
        return new d(false);
    }
}
