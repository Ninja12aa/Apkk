package p020b4;

import F6.m;
import X4.n;
import android.os.Bundle;
import p036c4.a;
import p053d5.d;
import p085f5.b;
import p098g3.c;
import p163k4.f;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements f, b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f16246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16248c;

    public /* synthetic */ h(long j10, Object obj, Object obj2) {
        this.f16247b = obj;
        this.f16248c = obj2;
        this.f16246a = j10;
    }

    @Override // p163k4.f
    public void b() {
        i iVar = (i) this.f16247b;
        iVar.f16251c.getClass();
        c cVar = new c(this.f16246a, System.currentTimeMillis());
        Bundle arguments = ((a) this.f16248c).getArguments();
        if (arguments != null) {
            arguments.putSerializable("loading_time", cVar);
        }
        iVar.f16249a.f3391a.a(new m(iVar, 19));
    }

    @Override // f5.b.a
    public Object execute() {
        d dVar = (d) this.f16247b;
        dVar.f26462c.u0(dVar.f26466g.a() + this.f16246a, (n) this.f16248c);
        return null;
    }
}
