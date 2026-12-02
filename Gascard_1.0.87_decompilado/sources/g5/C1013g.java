package g5;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: g5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1013g {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f7641a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e3.m f7642b;

    public C1013g(e3.m mVar) {
        this.f7642b = mVar;
    }

    public final void a(String str, String str2) {
        if (!this.f7641a.get()) {
            e3.m mVar = this.f7642b;
            if (((AtomicReference) mVar.f7338Q).get() == this) {
                e3.m mVar2 = (e3.m) mVar.f7336L;
                ((InterfaceC1012f) mVar2.f7337M).f((String) mVar2.f7338Q, ((InterfaceC1019m) mVar2.f7336L).c(str, str2, null));
            }
        }
    }

    public final void b(Object obj) {
        if (!this.f7641a.get()) {
            e3.m mVar = this.f7642b;
            if (((AtomicReference) mVar.f7338Q).get() == this) {
                e3.m mVar2 = (e3.m) mVar.f7336L;
                ((InterfaceC1012f) mVar2.f7337M).f((String) mVar2.f7338Q, ((InterfaceC1019m) mVar2.f7336L).a(obj));
            }
        }
    }
}
