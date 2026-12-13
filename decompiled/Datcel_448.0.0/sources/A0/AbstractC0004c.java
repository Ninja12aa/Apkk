package A0;

import android.os.SystemClock;
import java.util.ArrayList;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: A0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0004c implements h {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f18a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f19b = new ArrayList(1);

    /* renamed from: c, reason: collision with root package name */
    public int f20c;

    /* renamed from: d, reason: collision with root package name */
    public k f21d;

    public AbstractC0004c(boolean z8) {
        this.f18a = z8;
    }

    public final void b(int i9) {
        k kVar = this.f21d;
        String str = AbstractC1527v.f17731a;
        for (int i10 = 0; i10 < this.f20c; i10++) {
            B b9 = (B) this.f19b.get(i10);
            boolean z8 = this.f18a;
            W0.g gVar = (W0.g) b9;
            synchronized (gVar) {
                i0 i0Var = W0.g.f7185p;
                if (z8 && (kVar.f47h & 8) != 8) {
                    gVar.f7200i += i9;
                }
            }
        }
    }

    public final void c() {
        k kVar = this.f21d;
        String str = AbstractC1527v.f17731a;
        for (int i9 = 0; i9 < this.f20c; i9++) {
            B b9 = (B) this.f19b.get(i9);
            boolean z8 = this.f18a;
            W0.g gVar = (W0.g) b9;
            synchronized (gVar) {
                try {
                    i0 i0Var = W0.g.f7185p;
                    if (z8 && (kVar.f47h & 8) != 8) {
                        AbstractC1506a.i(gVar.f7198g > 0);
                        gVar.f7195d.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        int i10 = (int) (elapsedRealtime - gVar.f7199h);
                        gVar.f7201j += i10;
                        long j9 = gVar.f7202k;
                        long j10 = gVar.f7200i;
                        gVar.f7202k = j9 + j10;
                        if (i10 > 0) {
                            gVar.f7197f.a((j10 * 8000.0f) / i10, (int) Math.sqrt(j10));
                            if (gVar.f7201j < 2000) {
                                if (gVar.f7202k >= 524288) {
                                }
                                gVar.b(i10, gVar.f7200i, gVar.l);
                                gVar.f7199h = elapsedRealtime;
                                gVar.f7200i = 0L;
                            }
                            gVar.l = (long) gVar.f7197f.b();
                            gVar.b(i10, gVar.f7200i, gVar.l);
                            gVar.f7199h = elapsedRealtime;
                            gVar.f7200i = 0L;
                        }
                        gVar.f7198g--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f21d = null;
    }

    public final void e() {
        for (int i9 = 0; i9 < this.f20c; i9++) {
            ((B) this.f19b.get(i9)).getClass();
        }
    }

    public final void h(k kVar) {
        this.f21d = kVar;
        for (int i9 = 0; i9 < this.f20c; i9++) {
            B b9 = (B) this.f19b.get(i9);
            boolean z8 = this.f18a;
            W0.g gVar = (W0.g) b9;
            synchronized (gVar) {
                try {
                    i0 i0Var = W0.g.f7185p;
                    if (z8 && (kVar.f47h & 8) != 8) {
                        if (gVar.f7198g == 0) {
                            gVar.f7195d.getClass();
                            gVar.f7199h = SystemClock.elapsedRealtime();
                        }
                        gVar.f7198g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // A0.h
    public final void i(B b9) {
        b9.getClass();
        ArrayList arrayList = this.f19b;
        if (arrayList.contains(b9)) {
            return;
        }
        arrayList.add(b9);
        this.f20c++;
    }
}
