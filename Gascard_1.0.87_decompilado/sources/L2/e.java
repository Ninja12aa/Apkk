package L2;

import O2.AbstractC0243i8;
import com.google.android.gms.common.api.Status;
import u2.AbstractBinderC1808g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends AbstractBinderC1808g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1876f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b3.j f1877g;

    public e(Boolean bool, b3.j jVar) {
        this.f1876f = bool;
        this.f1877g = jVar;
    }

    @Override // u2.InterfaceC1809h
    public final void g(Status status) {
        AbstractC0243i8.a(status, this.f1876f, this.f1877g);
    }
}
