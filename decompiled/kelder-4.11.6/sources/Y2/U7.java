package Y2;

import java.util.concurrent.atomic.AtomicLong;
import k3.InterfaceC1492e;

/* loaded from: classes.dex */
public final /* synthetic */ class U7 implements InterfaceC1492e {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4604S;

    /* renamed from: T, reason: collision with root package name */
    public long f4605T;

    /* renamed from: U, reason: collision with root package name */
    public Object f4606U;

    public /* synthetic */ U7(Object obj, long j, int i5) {
        this.f4604S = i5;
        this.f4606U = obj;
        this.f4605T = j;
    }

    public int a(int i5) {
        U7 u7 = (U7) this.f4606U;
        if (u7 == null) {
            return i5 >= 64 ? Long.bitCount(this.f4605T) : Long.bitCount(this.f4605T & ((1 << i5) - 1));
        }
        if (i5 < 64) {
            return Long.bitCount(this.f4605T & ((1 << i5) - 1));
        }
        return Long.bitCount(this.f4605T) + u7.a(i5 - 64);
    }

    public boolean b(int i5) {
        if (i5 < 64) {
            return (this.f4605T & (1 << i5)) != 0;
        }
        if (((U7) this.f4606U) == null) {
            this.f4606U = new U7();
        }
        return ((U7) this.f4606U).b(i5 - 64);
    }

    public void c() {
        this.f4605T = 0L;
        U7 u7 = (U7) this.f4606U;
        if (u7 != null) {
            u7.c();
        }
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        switch (this.f4604S) {
            case 0:
                ((AtomicLong) ((U.g) this.f4606U).f3122U).set(this.f4605T);
                break;
            default:
                ((AtomicLong) ((B.B0) this.f4606U).f65V).set(this.f4605T);
                break;
        }
    }

    public String toString() {
        switch (this.f4604S) {
            case 1:
                if (((U7) this.f4606U) == null) {
                    return Long.toBinaryString(this.f4605T);
                }
                return ((U7) this.f4606U).toString() + "xx" + Long.toBinaryString(this.f4605T);
            default:
                return super.toString();
        }
    }

    public U7(L2.c cVar) {
        this.f4604S = 3;
        F2.C.h(cVar);
        this.f4606U = cVar;
    }

    public U7() {
        this.f4604S = 1;
        this.f4605T = 0L;
    }
}
