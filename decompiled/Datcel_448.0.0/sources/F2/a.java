package F2;

import java.util.List;
import r2.AbstractC1198l;
import r2.C1191e;
import y2.C1537b;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2235b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1191e f2236c;

    public /* synthetic */ a(String str, C1191e c1191e, int i9) {
        this.f2234a = i9;
        this.f2235b = str;
        this.f2236c = c1191e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = f.f2245a;
        C1191e c1191e = this.f2236c;
        String str = this.f2235b;
        switch (this.f2234a) {
            case 0:
                if (!O2.a.b(c.class)) {
                    try {
                        List m = AbstractC1198l.m(c1191e);
                        if (!O2.a.b(f.class)) {
                            try {
                                fVar.b(2, str, m);
                                break;
                            } catch (Throwable th) {
                                O2.a.a(th, f.class);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        O2.a.a(th2, c.class);
                        return;
                    }
                }
                break;
            default:
                if (!O2.a.b(C1537b.class)) {
                    try {
                        C1537b.f17826a.c(str, c1191e);
                        break;
                    } catch (Throwable th3) {
                        O2.a.a(th3, C1537b.class);
                    }
                }
                break;
        }
    }
}
