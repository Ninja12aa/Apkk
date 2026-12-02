package u;

import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class P implements a0.k {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ T f13146H;

    public void a() {
        T t6 = this.f13146H;
        synchronized (t6.f13149a) {
            try {
                if (t6.j == Q.OPENED) {
                    t6.l(t6.f13154f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a0.k
    public Object d(a0.i iVar) {
        boolean z3;
        String str;
        T t6 = this.f13146H;
        synchronized (t6.f13149a) {
            if (t6.f13159l == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC1394c.f("Release completer expected to be null", z3);
            t6.f13159l = iVar;
            str = "Release[session=" + t6 + "]";
        }
        return str;
    }
}
