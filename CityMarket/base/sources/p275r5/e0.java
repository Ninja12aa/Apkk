package p275r5;

import android.os.Bundle;
import java.util.Objects;
import p227o5.C3125b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends P {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC3234c f35566g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AbstractC3234c abstractC3234c, int i10, Bundle bundle) {
        super(abstractC3234c, i10, bundle);
        Objects.requireNonNull(abstractC3234c);
        this.f35566g = abstractC3234c;
    }

    @Override // p275r5.P
    public final boolean b() {
        this.f35566g.f35534o.a(C3125b.f33886f);
        return true;
    }

    @Override // p275r5.P
    public final void c(C3125b c3125b) {
        AbstractC3234c abstractC3234c = this.f35566g;
        abstractC3234c.getClass();
        abstractC3234c.f35534o.a(c3125b);
        abstractC3234c.f35523d = c3125b.f33888b;
        abstractC3234c.f35524e = System.currentTimeMillis();
    }
}
