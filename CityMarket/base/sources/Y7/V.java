package Y7;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: TimeProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LY7/V;", "LY7/U;", "<init>", "()V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final V f9977a = new V();

    private V() {
    }

    @Override // Y7.U
    @NotNull
    public final T a() {
        return new T(System.currentTimeMillis());
    }
}
