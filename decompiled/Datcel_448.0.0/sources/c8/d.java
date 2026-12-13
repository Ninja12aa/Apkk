package c8;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9862a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f9863b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9864c;

    public /* synthetic */ d(f fVar, String str, int i9) {
        this.f9862a = i9;
        this.f9863b = fVar;
        this.f9864c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9862a) {
            case 0:
                f fVar = this.f9863b;
                fVar.f9871b.V(fVar, this.f9864c);
                break;
            default:
                f fVar2 = this.f9863b;
                fVar2.f9871b.V(fVar2, this.f9864c);
                break;
        }
    }
}
