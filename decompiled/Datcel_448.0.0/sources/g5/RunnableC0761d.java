package g5;

import e5.InterfaceC0682a;

/* renamed from: g5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0761d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12175a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0682a f12176b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12177c;

    public /* synthetic */ RunnableC0761d(InterfaceC0682a interfaceC0682a, String str, int i9) {
        this.f12175a = i9;
        this.f12176b = interfaceC0682a;
        this.f12177c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12175a) {
            case 0:
                this.f12176b.f(this.f12177c);
                break;
            default:
                this.f12176b.j(this.f12177c);
                break;
        }
    }
}
