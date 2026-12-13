package O6;

import b2.C0432k;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements T.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5138a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5139b;

    public /* synthetic */ r(Object obj, int i9) {
        this.f5138a = i9;
        this.f5139b = obj;
    }

    @Override // T.a
    public final void accept(Object obj) {
        switch (this.f5138a) {
            case 0:
                ((v) this.f5139b).setWindowInfoListenerDisplayFeatures((C0432k) obj);
                break;
            default:
                ((S7.q) ((S7.r) this.f5139b)).d((C0432k) obj);
                break;
        }
    }
}
