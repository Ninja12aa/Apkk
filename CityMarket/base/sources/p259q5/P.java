package p259q5;

import java.util.Objects;
import p275r5.H;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T f34983a;

    public P(T t10) {
        Objects.requireNonNull(t10);
        this.f34983a = t10;
    }

    @Override // p275r5.H
    public final boolean isConnected() {
        return this.f34983a.g();
    }
}
