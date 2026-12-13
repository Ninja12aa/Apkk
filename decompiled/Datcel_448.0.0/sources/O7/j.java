package O7;

import u7.C1304L;
import x7.C1498g;
import x7.C1502k;
import y7.AbstractC1547c;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5203a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5204b;

    public /* synthetic */ j(Object obj, int i9) {
        this.f5203a = i9;
        this.f5204b = obj;
    }

    @Override // I7.l
    public final Object invoke(Object it) {
        switch (this.f5203a) {
            case 0:
                kotlin.jvm.internal.k.f(it, "it");
                return ((L6.a) this.f5204b).invoke();
            case 1:
                ((I7.l) this.f5204b).invoke(new C1304L(((C1498g) it).f17661a));
                return C1502k.f17666a;
            default:
                return it == ((AbstractC1547c) this.f5204b) ? "(this Collection)" : String.valueOf(it);
        }
    }
}
