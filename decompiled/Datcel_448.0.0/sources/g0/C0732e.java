package g0;

import J5.B;
import android.os.Build;
import java.util.ArrayList;
import o4.AbstractC1032b;

/* renamed from: g0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0732e extends AbstractC1032b {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0733f f12048g;

    public C0732e(C0733f c0733f) {
        this.f12048g = c0733f;
    }

    @Override // o4.AbstractC1032b
    public final void I(Throwable th) {
        this.f12048g.f12049a.d(th);
    }

    @Override // o4.AbstractC1032b
    public final void J(B b9) {
        C0733f c0733f = this.f12048g;
        c0733f.f12051c = b9;
        B b10 = c0733f.f12051c;
        C0736i c0736i = c0733f.f12049a;
        c0733f.f12050b = new s3.k(b10, c0736i.f12060g, c0736i.f12062i, Build.VERSION.SDK_INT >= 34 ? AbstractC0740m.a() : p8.a.j());
        C0736i c0736i2 = c0733f.f12049a;
        c0736i2.getClass();
        ArrayList arrayList = new ArrayList();
        c0736i2.f12054a.writeLock().lock();
        try {
            c0736i2.f12056c = 1;
            arrayList.addAll(c0736i2.f12055b);
            c0736i2.f12055b.clear();
            c0736i2.f12054a.writeLock().unlock();
            c0736i2.f12057d.post(new R.a(arrayList, c0736i2.f12056c, (Throwable) null));
        } catch (Throwable th) {
            c0736i2.f12054a.writeLock().unlock();
            throw th;
        }
    }
}
