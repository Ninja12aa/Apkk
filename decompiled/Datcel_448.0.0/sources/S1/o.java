package S1;

import java.util.ArrayList;
import x.C1427e;

/* loaded from: classes.dex */
public final class o extends n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1427e f6257a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f6258b;

    public o(p pVar, C1427e c1427e) {
        this.f6258b = pVar;
        this.f6257a = c1427e;
    }

    @Override // S1.l
    public final void c(m mVar) {
        ((ArrayList) this.f6257a.get(this.f6258b.f6260b)).remove(mVar);
        mVar.v(this);
    }
}
