package q;

/* loaded from: classes.dex */
public final class G extends AbstractViewOnTouchListenerC1142v0 {

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ L f15153w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ O f15154x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(O o8, O o9, L l) {
        super(o9);
        this.f15154x = o8;
        this.f15153w = l;
    }

    @Override // q.AbstractViewOnTouchListenerC1142v0
    public final p.B b() {
        return this.f15153w;
    }

    @Override // q.AbstractViewOnTouchListenerC1142v0
    public final boolean c() {
        O o8 = this.f15154x;
        if (o8.getInternalPopup().b()) {
            return true;
        }
        o8.f15187f.l(o8.getTextDirection(), o8.getTextAlignment());
        return true;
    }
}
