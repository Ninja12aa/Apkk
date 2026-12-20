package p225o3;

import A3.h;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p400z3.b;
import p400z3.d;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33838b;

    public /* synthetic */ a(String str, int i10) {
        this.f33837a = i10;
        this.f33838b = str;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f33838b;
        h it = (h) obj;
        switch (this.f33837a) {
            case 0:
                b.a aVar = b.f33839a;
                Intrinsics.checkNotNullParameter(it, "it");
                ((b) d.a()).g().a(str);
                break;
            default:
                c.a aVar2 = c.f33842b;
                Intrinsics.checkNotNullParameter(it, "it");
                ((b) d.a()).g().a(str);
                break;
        }
        return Unit.f31176a;
    }
}
