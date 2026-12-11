package F2;

import android.os.Bundle;
import java.util.Objects;

/* loaded from: classes.dex */
public final class J extends x {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC0129e f1503g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(AbstractC0129e abstractC0129e, int i5, Bundle bundle) {
        super(abstractC0129e, i5, bundle);
        Objects.requireNonNull(abstractC0129e);
        this.f1503g = abstractC0129e;
    }

    @Override // F2.x
    public final boolean a() {
        this.f1503g.j.a(C2.b.f805X);
        return true;
    }

    @Override // F2.x
    public final void b(C2.b bVar) {
        AbstractC0129e abstractC0129e = this.f1503g;
        abstractC0129e.getClass();
        abstractC0129e.j.a(bVar);
        System.currentTimeMillis();
    }
}
