package O0;

import java.util.Locale;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public int f4879a;

    /* renamed from: b, reason: collision with root package name */
    public int f4880b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4881c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4882d;

    public k(Q6.b bVar) {
        J5.B b9 = new J5.B((Object) bVar, "flutter/lifecycle", (Object) Z6.y.f8226b, (Object) null, 16);
        this.f4879a = 0;
        this.f4880b = 0;
        this.f4881c = true;
        this.f4882d = b9;
    }

    public static int b(int i9, int i10) {
        int min;
        int i11 = i9 - i10;
        return (Math.abs(i11) <= 1000 || (min = (Math.min(i9, i10) - Math.max(i9, i10)) + 65535) >= 1000) ? i11 : i9 < i10 ? min : -min;
    }

    public synchronized void a(C0199j c0199j) {
        this.f4879a = c0199j.f4877a.f4873c;
        ((TreeSet) this.f4882d).add(c0199j);
    }

    public synchronized C0198i c(long j9) {
        if (((TreeSet) this.f4882d).isEmpty()) {
            return null;
        }
        C0199j c0199j = (C0199j) ((TreeSet) this.f4882d).first();
        int i9 = c0199j.f4877a.f4873c;
        if (i9 != C0198i.a(this.f4880b) && j9 < c0199j.f4878b) {
            return null;
        }
        ((TreeSet) this.f4882d).pollFirst();
        this.f4880b = i9;
        return c0199j.f4877a;
    }

    public synchronized void d() {
        ((TreeSet) this.f4882d).clear();
        this.f4881c = false;
        this.f4880b = -1;
        this.f4879a = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(int i9, boolean z8) {
        int i10;
        String str;
        int i11 = this.f4879a;
        if (i11 == i9 && z8 == this.f4881c) {
            return;
        }
        if (i9 == 0 && i11 == 0) {
            this.f4881c = z8;
            return;
        }
        int d4 = B.j.d(i9);
        if (d4 != 0) {
            if (d4 == 1) {
                i10 = z8 ? 2 : 3;
            } else if (d4 != 2 && d4 != 3 && d4 != 4) {
                i10 = 0;
            }
            this.f4879a = i9;
            this.f4881c = z8;
            if (i10 != this.f4880b) {
                return;
            }
            StringBuilder sb = new StringBuilder("AppLifecycleState.");
            if (i10 == 1) {
                str = "DETACHED";
            } else if (i10 == 2) {
                str = "RESUMED";
            } else if (i10 == 3) {
                str = "INACTIVE";
            } else if (i10 == 4) {
                str = "HIDDEN";
            } else {
                if (i10 != 5) {
                    throw null;
                }
                str = "PAUSED";
            }
            sb.append(str.toLowerCase(Locale.ROOT));
            ((J5.B) this.f4882d).E(sb.toString(), null);
            this.f4880b = i10;
            return;
        }
        i10 = i9;
        this.f4879a = i9;
        this.f4881c = z8;
        if (i10 != this.f4880b) {
        }
    }

    public k() {
        this.f4882d = new TreeSet(new F0.a(6));
        d();
    }
}
