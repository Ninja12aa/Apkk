package p259q5;

import java.util.Objects;
import p227o5.C3125b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F extends V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3125b f34931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H f34932c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(H h10, U u10, C3125b c3125b) {
        super(u10);
        this.f34931b = c3125b;
        Objects.requireNonNull(h10);
        this.f34932c = h10;
    }

    @Override // p259q5.V
    public final void a() {
        this.f34932c.f34938c.l(this.f34931b);
    }
}
