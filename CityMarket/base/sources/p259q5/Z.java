package p259q5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements ComponentCallbacks2C3185c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3191f f35056a;

    public Z(C3191f c3191f) {
        Objects.requireNonNull(c3191f);
        this.f35056a = c3191f;
    }

    @Override // p259q5.ComponentCallbacks2C3185c.a
    public final void a(boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        C3191f c3191f = this.f35056a;
        c3191f.f35113n.sendMessage(c3191f.f35113n.obtainMessage(1, boolValueOf));
    }
}
