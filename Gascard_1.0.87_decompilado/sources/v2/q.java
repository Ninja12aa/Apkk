package v2;

import O2.P7;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;
import t2.InterfaceC1716l;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q implements InterfaceC1716l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P7 f13810a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b3.j f13811b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1848j f13812c;

    public q(P7 p7, b3.j jVar, InterfaceC1848j interfaceC1848j) {
        this.f13810a = p7;
        this.f13811b = jVar;
        this.f13812c = interfaceC1848j;
    }

    @Override // t2.InterfaceC1716l
    public final void a(Status status) {
        boolean b6 = status.b();
        b3.j jVar = this.f13811b;
        if (b6) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jVar.b(this.f13812c.b(this.f13810a.a()));
            return;
        }
        jVar.a(v.l(status));
    }
}
