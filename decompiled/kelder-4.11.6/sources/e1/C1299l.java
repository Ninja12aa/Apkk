package e1;

import java.util.ArrayList;

/* renamed from: e1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1299l extends t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8567a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8568b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8569c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1301n f8571e;

    public C1299l(C1301n c1301n, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f8571e = c1301n;
        this.f8567a = obj;
        this.f8568b = arrayList;
        this.f8569c = obj2;
        this.f8570d = arrayList2;
    }

    @Override // e1.t, e1.r
    public final void d(s sVar) {
        C1301n c1301n = this.f8571e;
        Object obj = this.f8567a;
        if (obj != null) {
            c1301n.t(obj, this.f8568b, null);
        }
        Object obj2 = this.f8569c;
        if (obj2 != null) {
            c1301n.t(obj2, this.f8570d, null);
        }
    }

    @Override // e1.r
    public final void e(s sVar) {
        sVar.z(this);
    }
}
