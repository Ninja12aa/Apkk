package Y0;

import O6.G;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1523r;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final l f7765a;

    /* renamed from: b, reason: collision with root package name */
    public final y f7766b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7767c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7768d;

    /* renamed from: g, reason: collision with root package name */
    public long f7771g;

    /* renamed from: j, reason: collision with root package name */
    public boolean f7774j;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f7776n;

    /* renamed from: e, reason: collision with root package name */
    public int f7769e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f7770f = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    public long f7772h = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    public long f7773i = -9223372036854775807L;

    /* renamed from: k, reason: collision with root package name */
    public float f7775k = 1.0f;
    public C1523r l = C1523r.f17723a;

    public u(Context context, l lVar, long j9) {
        this.f7765a = lVar;
        this.f7767c = j9;
        this.f7766b = new y(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x014c, code lost:
    
        if (r4 > org.apache.tika.pipes.PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0158, code lost:
    
        if (r29 >= r33) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x007a, code lost:
    
        if ((r11 == 0 ? false : r9.f7669g[(int) ((r11 - 1) % 15)]) != false) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(long j9, long j10, long j11, long j12, boolean z8, boolean z9, G g2) {
        long j13;
        long j14;
        long j15;
        boolean z10;
        int i9;
        long j16;
        int i10;
        int i11;
        long j17;
        long j18;
        g2.f5050a = -9223372036854775807L;
        g2.f5051b = -9223372036854775807L;
        if (this.f7768d && this.f7770f == -9223372036854775807L) {
            this.f7770f = j10;
        }
        int i12 = 0;
        if (this.f7772h != j9) {
            y yVar = this.f7766b;
            j13 = -9223372036854775807L;
            long j19 = yVar.f7800n;
            if (j19 != -1) {
                yVar.f7802p = j19;
                yVar.f7803q = yVar.f7801o;
            }
            yVar.m++;
            long j20 = j9 * 1000;
            C0322e c0322e = yVar.f7789a;
            j14 = -1;
            c0322e.f7671a.b(j20);
            if (c0322e.f7671a.a()) {
                c0322e.f7673c = false;
            } else if (c0322e.f7674d != -9223372036854775807L) {
                if (c0322e.f7673c) {
                    C0321d c0321d = c0322e.f7672b;
                    j15 = 0;
                    long j21 = c0321d.f7666d;
                } else {
                    j15 = 0;
                }
                c0322e.f7672b.c();
                c0322e.f7672b.b(c0322e.f7674d);
                c0322e.f7673c = true;
                c0322e.f7672b.b(j20);
                if (c0322e.f7673c && c0322e.f7672b.a()) {
                    C0321d c0321d2 = c0322e.f7671a;
                    c0322e.f7671a = c0322e.f7672b;
                    c0322e.f7672b = c0321d2;
                    c0322e.f7673c = false;
                }
                c0322e.f7674d = j20;
                c0322e.f7675e = !c0322e.f7671a.a() ? 0 : c0322e.f7675e + 1;
                yVar.c();
                this.f7772h = j9;
            }
            j15 = 0;
            if (c0322e.f7673c) {
                C0321d c0321d22 = c0322e.f7671a;
                c0322e.f7671a = c0322e.f7672b;
                c0322e.f7672b = c0321d22;
                c0322e.f7673c = false;
            }
            c0322e.f7674d = j20;
            c0322e.f7675e = !c0322e.f7671a.a() ? 0 : c0322e.f7675e + 1;
            yVar.c();
            this.f7772h = j9;
        } else {
            j13 = -9223372036854775807L;
            j14 = -1;
            j15 = 0;
        }
        long j22 = (long) ((j9 - j10) / this.f7775k);
        if (this.f7768d) {
            this.l.getClass();
            j22 -= AbstractC1527v.M(SystemClock.elapsedRealtime()) - j11;
        }
        long j23 = j22;
        g2.f5050a = j23;
        if (!z8 || z9) {
            if (this.m) {
                if (this.f7773i == j13 || this.f7774j) {
                    int i13 = this.f7769e;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 != 3) {
                                    throw new IllegalStateException();
                                }
                                this.l.getClass();
                                long M8 = AbstractC1527v.M(SystemClock.elapsedRealtime()) - this.f7771g;
                                if (this.f7768d) {
                                    long j24 = this.f7770f;
                                    if (j24 != j13) {
                                        if (j24 != j10) {
                                            if (j23 < -30000) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z10 = true;
                    } else {
                        z10 = this.f7768d;
                    }
                    if (!z10) {
                        return 0;
                    }
                    if (!this.f7768d || j10 == this.f7770f) {
                        return 5;
                    }
                    this.l.getClass();
                    long nanoTime = System.nanoTime();
                    y yVar2 = this.f7766b;
                    long j25 = (g2.f5050a * 1000) + nanoTime;
                    if (yVar2.f7802p == j14 || !yVar2.f7789a.f7671a.a()) {
                        i9 = 3;
                        j16 = -30000;
                        i10 = 2;
                        i11 = 1;
                    } else {
                        C0322e c0322e2 = yVar2.f7789a;
                        if (c0322e2.f7671a.a()) {
                            C0321d c0321d3 = c0322e2.f7671a;
                            i9 = 3;
                            j16 = -30000;
                            long j26 = c0321d3.f7667e;
                            j18 = j26 == j15 ? j15 : c0321d3.f7668f / j26;
                        } else {
                            i9 = 3;
                            j16 = -30000;
                            j18 = j13;
                        }
                        i10 = 2;
                        i11 = 1;
                        long j27 = yVar2.f7803q + ((long) (((yVar2.m - yVar2.f7802p) * j18) / yVar2.f7797i));
                        if (Math.abs(j25 - j27) <= 20000000) {
                            j25 = j27;
                        } else {
                            yVar2.m = j15;
                            long j28 = j14;
                            yVar2.f7802p = j28;
                            yVar2.f7800n = j28;
                        }
                    }
                    yVar2.f7800n = yVar2.m;
                    yVar2.f7801o = j25;
                    x xVar = yVar2.f7791c;
                    if (xVar != null && yVar2.f7799k != j13) {
                        long j29 = xVar.f7785a;
                        if (j29 != j13) {
                            long j30 = yVar2.f7799k;
                            long j31 = (((j25 - j29) / j30) * j30) + j29;
                            if (j25 <= j31) {
                                j17 = j31 - j30;
                            } else {
                                j17 = j31;
                                j31 = j30 + j31;
                            }
                            if (j31 - j25 >= j25 - j17) {
                                j31 = j17;
                            }
                            j25 = j31 - yVar2.l;
                        }
                    }
                    g2.f5051b = j25;
                    long j32 = (j25 - nanoTime) / 1000;
                    g2.f5050a = j32;
                    boolean z11 = (this.f7773i == j13 || this.f7774j) ? 0 : i11;
                    if (this.f7765a.Y0(j32, j10, z9, z11)) {
                        return 4;
                    }
                    long j33 = g2.f5050a;
                    if (j33 < j16 && !z9) {
                        i12 = i11;
                    }
                    if (i12 != 0) {
                        return z11 != 0 ? i9 : i10;
                    }
                    if (j33 > 50000) {
                        return 5;
                    }
                    return i11;
                }
                z10 = false;
                if (!z10) {
                }
            } else {
                this.f7776n = true;
                if (this.f7765a.Y0(j23, j10, z9, true)) {
                    return 4;
                }
                if (!this.f7768d || g2.f5050a >= 30000) {
                    return 5;
                }
            }
        }
        return 3;
    }

    public final boolean b(boolean z8) {
        if (z8 && (this.f7769e == 3 || (!this.m && this.f7776n))) {
            this.f7773i = -9223372036854775807L;
            return true;
        }
        if (this.f7773i == -9223372036854775807L) {
            return false;
        }
        this.l.getClass();
        if (SystemClock.elapsedRealtime() < this.f7773i) {
            return true;
        }
        this.f7773i = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z8) {
        long j9;
        this.f7774j = z8;
        long j10 = this.f7767c;
        if (j10 > 0) {
            this.l.getClass();
            j9 = SystemClock.elapsedRealtime() + j10;
        } else {
            j9 = -9223372036854775807L;
        }
        this.f7773i = j9;
    }

    public final void d() {
        this.f7768d = true;
        this.l.getClass();
        this.f7771g = AbstractC1527v.M(SystemClock.elapsedRealtime());
        y yVar = this.f7766b;
        yVar.f7792d = true;
        yVar.m = 0L;
        yVar.f7802p = -1L;
        yVar.f7800n = -1L;
        w wVar = yVar.f7790b;
        if (wVar != null) {
            x xVar = yVar.f7791c;
            xVar.getClass();
            xVar.f7786b.sendEmptyMessage(2);
            Handler n2 = AbstractC1527v.n(null);
            DisplayManager displayManager = wVar.f7782b;
            displayManager.registerDisplayListener(wVar, n2);
            y.a((y) wVar.f7783c, displayManager.getDisplay(0));
        }
        yVar.d(false);
    }

    public final void e() {
        this.f7768d = false;
        this.f7773i = -9223372036854775807L;
        y yVar = this.f7766b;
        yVar.f7792d = false;
        w wVar = yVar.f7790b;
        if (wVar != null) {
            wVar.f7782b.unregisterDisplayListener(wVar);
            x xVar = yVar.f7791c;
            xVar.getClass();
            xVar.f7786b.sendEmptyMessage(3);
        }
        yVar.b();
    }

    public final void f(int i9) {
        if (i9 == 0) {
            this.f7769e = 1;
        } else if (i9 == 1) {
            this.f7769e = 0;
        } else {
            if (i9 != 2) {
                throw new IllegalStateException();
            }
            this.f7769e = Math.min(this.f7769e, 2);
        }
    }

    public final void g(float f9) {
        y yVar = this.f7766b;
        yVar.f7794f = f9;
        C0322e c0322e = yVar.f7789a;
        c0322e.f7671a.c();
        c0322e.f7672b.c();
        c0322e.f7673c = false;
        c0322e.f7674d = -9223372036854775807L;
        c0322e.f7675e = 0;
        yVar.c();
    }

    public final void h(Surface surface) {
        this.m = surface != null;
        this.f7776n = false;
        y yVar = this.f7766b;
        if (yVar.f7793e != surface) {
            yVar.b();
            yVar.f7793e = surface;
            yVar.d(true);
        }
        this.f7769e = Math.min(this.f7769e, 1);
    }

    public final void i(float f9) {
        AbstractC1506a.c(f9 > 0.0f);
        if (f9 == this.f7775k) {
            return;
        }
        this.f7775k = f9;
        y yVar = this.f7766b;
        yVar.f7797i = f9;
        yVar.m = 0L;
        yVar.f7802p = -1L;
        yVar.f7800n = -1L;
        yVar.d(false);
    }
}
