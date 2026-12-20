package p183l7;

import K7.c;
import N7.b;
import T7.a;
import android.content.Context;
import p261q7.g;
import p261q7.t;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33065c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f33063a = i10;
        this.f33064b = obj;
        this.f33065c = obj2;
    }

    @Override // N7.b
    public final Object get() {
        Object obj = this.f33065c;
        Object obj2 = this.f33064b;
        switch (this.f33063a) {
            case 0:
                Object obj3 = f.f33067k;
                f fVar = (f) obj2;
                return new a((Context) obj, fVar.g(), (c) fVar.f33072d.get(c.class));
            default:
                g gVar = (g) obj2;
                gVar.getClass();
                p261q7.a aVar = (p261q7.a) obj;
                return aVar.f35210f.create(new t(aVar, gVar));
        }
    }
}
