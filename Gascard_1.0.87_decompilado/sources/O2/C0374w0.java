package O2;

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0374w0 implements B3.a {

    /* renamed from: X, reason: collision with root package name */
    public static final C0354u0 f3110X = new C0354u0(1);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3111H;

    /* renamed from: L, reason: collision with root package name */
    public Object f3112L;

    /* renamed from: M, reason: collision with root package name */
    public Object f3113M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f3114Q;

    public C0374w0(int i6) {
        this.f3111H = i6;
        switch (i6) {
            case 2:
                return;
            default:
                this.f3112L = new HashMap();
                this.f3113M = new HashMap();
                this.f3114Q = f3110X;
                return;
        }
    }

    @Override // B3.a
    public /* bridge */ /* synthetic */ B3.a b(Class cls, A3.d dVar) {
        ((HashMap) this.f3112L).put(cls, dVar);
        ((HashMap) this.f3113M).remove(cls);
        return this;
    }

    public String toString() {
        switch (this.f3111H) {
            case 1:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f3112L);
                sb.append('{');
                io.sentry.internal.debugmeta.b bVar = (io.sentry.internal.debugmeta.b) ((io.sentry.internal.debugmeta.b) this.f3113M).f9934M;
                String str = "";
                while (bVar != null) {
                    Object obj = bVar.f9933L;
                    sb.append(str);
                    if (obj != null && obj.getClass().isArray()) {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r2.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    bVar = (io.sentry.internal.debugmeta.b) bVar.f9934M;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0374w0(String str) {
        this.f3111H = 1;
        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(15, false);
        this.f3113M = bVar;
        this.f3114Q = bVar;
        this.f3112L = str;
    }
}
