package T;

import B.L0;
import H.C0085l;
import H.D0;
import H.E0;
import H.G0;
import H.W0;
import O2.M0;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements D0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f4162a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4163b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4164c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W0 f4165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0085l f4166e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0085l f4167f;

    public /* synthetic */ d(e eVar, String str, String str2, W0 w02, C0085l c0085l, C0085l c0085l2) {
        this.f4162a = eVar;
        this.f4163b = str;
        this.f4164c = str2;
        this.f4165d = w02;
        this.f4166e = c0085l;
        this.f4167f = c0085l2;
    }

    @Override // H.D0
    public final void a(G0 g02, E0 e02) {
        e eVar = this.f4162a;
        if (eVar.c() != null) {
            eVar.D();
            eVar.C(eVar.E(this.f4163b, this.f4164c, this.f4165d, this.f4166e, this.f4167f));
            eVar.p();
            h hVar = eVar.f4171q;
            hVar.getClass();
            M0.a();
            Iterator it = hVar.f4186H.iterator();
            while (it.hasNext()) {
                hVar.o((L0) it.next());
            }
        }
    }
}
