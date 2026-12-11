package D4;

import B4.d;
import B4.e;
import Y2.T4;
import w4.InterfaceC1844a;
import y4.EnumC1896a;

/* loaded from: classes.dex */
public final class a implements InterfaceC1844a {

    /* renamed from: S, reason: collision with root package name */
    public final A4.a f1213S;

    /* renamed from: T, reason: collision with root package name */
    public final b f1214T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f1215U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f1216V;

    /* renamed from: W, reason: collision with root package name */
    public B4.a f1217W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f1218X;

    /* renamed from: Y, reason: collision with root package name */
    public volatile boolean f1219Y;

    /* renamed from: Z, reason: collision with root package name */
    public long f1220Z;

    public a(A4.a aVar, b bVar) {
        this.f1213S = aVar;
        this.f1214T = bVar;
    }

    public final boolean a(Object obj) {
        if (this.f1219Y) {
            return true;
        }
        A4.a aVar = this.f1213S;
        if (obj == e.f392S) {
            aVar.a();
            return true;
        }
        if (obj instanceof d) {
            ((d) obj).getClass();
            aVar.b(null);
            return true;
        }
        if (aVar.get() == EnumC1896a.f12669S) {
            return false;
        }
        try {
            aVar.f41S.b(obj);
            return false;
        } catch (Throwable th) {
            T4.a(th);
            ((InterfaceC1844a) aVar.get()).dispose();
            aVar.b(th);
            return false;
        }
    }

    @Override // w4.InterfaceC1844a
    public final void dispose() {
        if (this.f1219Y) {
            return;
        }
        this.f1219Y = true;
        this.f1214T.b(this);
    }
}
