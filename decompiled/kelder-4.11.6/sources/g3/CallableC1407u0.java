package g3;

import java.util.Objects;
import java.util.concurrent.Callable;

/* renamed from: g3.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC1407u0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9778a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9779b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9780c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9781d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BinderC1413w0 f9782e;

    public CallableC1407u0(BinderC1413w0 binderC1413w0, String str, String str2, String str3, int i5) {
        this.f9778a = i5;
        switch (i5) {
            case 1:
                this.f9779b = str;
                this.f9780c = str2;
                this.f9781d = str3;
                Objects.requireNonNull(binderC1413w0);
                this.f9782e = binderC1413w0;
                break;
            case 2:
                this.f9779b = str;
                this.f9780c = str2;
                this.f9781d = str3;
                Objects.requireNonNull(binderC1413w0);
                this.f9782e = binderC1413w0;
                break;
            case 3:
                this.f9779b = str;
                this.f9780c = str2;
                this.f9781d = str3;
                Objects.requireNonNull(binderC1413w0);
                this.f9782e = binderC1413w0;
                break;
            default:
                this.f9779b = str;
                this.f9780c = str2;
                this.f9781d = str3;
                Objects.requireNonNull(binderC1413w0);
                this.f9782e = binderC1413w0;
                break;
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f9778a) {
            case 0:
                BinderC1413w0 binderC1413w0 = this.f9782e;
                binderC1413w0.f9794c.V();
                C1383m c1383m = binderC1413w0.f9794c.f9220U;
                N1.T(c1383m);
                return c1383m.A0(this.f9779b, this.f9780c, this.f9781d);
            case 1:
                BinderC1413w0 binderC1413w02 = this.f9782e;
                binderC1413w02.f9794c.V();
                C1383m c1383m2 = binderC1413w02.f9794c.f9220U;
                N1.T(c1383m2);
                return c1383m2.A0(this.f9779b, this.f9780c, this.f9781d);
            case 2:
                BinderC1413w0 binderC1413w03 = this.f9782e;
                binderC1413w03.f9794c.V();
                C1383m c1383m3 = binderC1413w03.f9794c.f9220U;
                N1.T(c1383m3);
                return c1383m3.E0(this.f9779b, this.f9780c, this.f9781d);
            default:
                BinderC1413w0 binderC1413w04 = this.f9782e;
                binderC1413w04.f9794c.V();
                C1383m c1383m4 = binderC1413w04.f9794c.f9220U;
                N1.T(c1383m4);
                return c1383m4.E0(this.f9779b, this.f9780c, this.f9781d);
        }
    }
}
