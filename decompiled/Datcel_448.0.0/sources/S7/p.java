package S7;

import Q7.C0234m;
import c0.C0468N;
import c0.C0475V;
import c0.C0478Y;
import org.json.JSONObject;
import x7.C1500i;
import x7.C1502k;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.l implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6348a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6349b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, int i9) {
        super(1);
        this.f6348a = i9;
        this.f6349b = obj;
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        switch (this.f6348a) {
            case 0:
                C1502k c1502k = C1502k.f17666a;
                ((C0234m) this.f6349b).resumeWith(c1502k);
                break;
            case 1:
                ((Z7.h) this.f6349b).b();
                break;
            case 2:
                Throwable th = (Throwable) obj;
                C0468N c0468n = (C0468N) this.f6349b;
                if (th != null) {
                    c0468n.f9551u.A(new C0478Y(th));
                }
                if (c0468n.f9553w.f17663b != C1500i.f17665a) {
                    ((C0475V) c0468n.f9553w.getValue()).close();
                }
                break;
            default:
                String str = (String) obj;
                Object opt = ((JSONObject) this.f6349b).opt(str);
                if (opt != null) {
                    try {
                        break;
                    } catch (Exception unused) {
                        return null;
                    }
                }
        }
        return C1502k.f17666a;
    }
}
