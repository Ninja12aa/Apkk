package c5;

/* renamed from: c5.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0770y extends AbstractC0747a {

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ int f6652V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0770y(I4.k kVar, boolean z2, int i5) {
        super(kVar, z2);
        this.f6652V = i5;
    }

    @Override // c5.c0
    public boolean C(Throwable th) {
        switch (this.f6652V) {
            case 1:
                AbstractC0767v.i(this.f6588U, th);
                return true;
            default:
                return super.C(th);
        }
    }
}
