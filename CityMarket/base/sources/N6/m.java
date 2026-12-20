package N6;

import W5.C1246k;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f5066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f5067c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t tVar, C1246k c1246k, j jVar) {
        super(c1246k);
        this.f5067c = tVar;
        this.f5066b = jVar;
    }

    @Override // N6.j
    public final void a() {
        t tVar = this.f5067c;
        f fVar = tVar.f5086m;
        ArrayList<j> arrayList = tVar.f5077d;
        j jVar = this.f5066b;
        i iVar = tVar.f5075b;
        if (fVar != null || tVar.f5080g) {
            if (!tVar.f5080g) {
                jVar.run();
                return;
            } else {
                iVar.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(jVar);
                return;
            }
        }
        iVar.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(jVar);
        s sVar = new s(tVar, null);
        tVar.f5085l = sVar;
        tVar.f5080g = true;
        if (tVar.f5074a.bindService(tVar.f5081h, sVar, 1)) {
            return;
        }
        iVar.a("Failed to bind to the service.", new Object[0]);
        tVar.f5080g = false;
        for (j jVar2 : arrayList) {
            u uVar = new u();
            C1246k c1246k = jVar2.f5062a;
            if (c1246k != null) {
                c1246k.c(uVar);
            }
        }
        arrayList.clear();
    }
}
