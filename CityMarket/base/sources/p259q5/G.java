package p259q5;

import java.util.Objects;
import p227o5.C3125b;
import p275r5.AbstractC3234c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G extends V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC3234c.InterfaceC0450c f34933b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(H h10, U u10, AbstractC3234c.InterfaceC0450c interfaceC0450c) {
        super(u10);
        this.f34933b = interfaceC0450c;
        Objects.requireNonNull(h10);
    }

    @Override // p259q5.V
    public final void a() {
        this.f34933b.a(new C3125b(16, null));
    }
}
