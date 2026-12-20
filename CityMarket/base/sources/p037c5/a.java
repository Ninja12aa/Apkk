package p037c5;

import X4.i;
import X4.n;
import java.util.ArrayList;
import p053d5.d;
import p085f5.b;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16473a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f16474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16476d;

    public /* synthetic */ a(b bVar, n nVar, i iVar) {
        this.f16475c = bVar;
        this.f16474b = nVar;
        this.f16476d = iVar;
    }

    public /* synthetic */ a(d dVar, ArrayList arrayList, n nVar) {
        this.f16475c = dVar;
        this.f16476d = arrayList;
        this.f16474b = nVar;
    }

    @Override // f5.b.a
    public final Object execute() {
        switch (this.f16473a) {
            case 0:
                b bVar = (b) this.f16475c;
                p069e5.d dVar = bVar.f16481d;
                i iVar = (i) this.f16476d;
                n nVar = this.f16474b;
                dVar.V(nVar, iVar);
                bVar.f16478a.b(nVar, 1);
                break;
            default:
                d dVar2 = (d) this.f16475c;
                p069e5.d dVar3 = dVar2.f26462c;
                dVar3.m0((ArrayList) this.f16476d);
                dVar3.u0(dVar2.f26466g.a(), this.f16474b);
                break;
        }
        return null;
    }
}
