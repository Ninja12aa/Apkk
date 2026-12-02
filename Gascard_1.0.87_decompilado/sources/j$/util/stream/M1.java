package j$.util.stream;

import java.util.concurrent.CountedCompleter;

/* loaded from: classes2.dex */
public class M1 extends CountedCompleter {

    /* renamed from: a, reason: collision with root package name */
    public final W0 f10990a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10991b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10992c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f10993d;

    public M1(W0 w02, Object obj, int i6) {
        this.f10992c = i6;
        this.f10990a = w02;
        this.f10991b = 0;
        this.f10993d = obj;
    }

    public M1(M1 m12, W0 w02, int i6, byte b6) {
        super(m12);
        this.f10990a = w02;
        this.f10991b = i6;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        M1 m12 = this;
        while (m12.f10990a.o() != 0) {
            m12.setPendingCount(m12.f10990a.o() - 1);
            int i6 = 0;
            int i7 = 0;
            while (i6 < m12.f10990a.o() - 1) {
                M1 a6 = m12.a(i6, m12.f10991b + i7);
                i7 = (int) (a6.f10990a.count() + i7);
                a6.fork();
                i6++;
            }
            m12 = m12.a(i6, m12.f10991b + i7);
        }
        switch (m12.f10992c) {
            case 0:
                ((V0) m12.f10990a).i(m12.f10993d, m12.f10991b);
                break;
            default:
                m12.f10990a.b((Object[]) m12.f10993d, m12.f10991b);
                break;
        }
        m12.propagateCompletion();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public M1(M1 m12, W0 w02, int i6) {
        this(m12, w02, i6, (byte) 0);
        this.f10992c = 1;
        this.f10993d = (Object[]) m12.f10993d;
    }

    public final M1 a(int i6, int i7) {
        switch (this.f10992c) {
            case 0:
                return new M1(this, ((V0) this.f10990a).c(i6), i7);
            default:
                return new M1(this, this.f10990a.c(i6), i7);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public M1(M1 m12, V0 v02, int i6) {
        this(m12, v02, i6, (byte) 0);
        this.f10992c = 0;
        this.f10993d = m12.f10993d;
    }
}
