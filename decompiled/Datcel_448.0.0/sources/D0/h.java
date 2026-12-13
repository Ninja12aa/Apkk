package D0;

import C0.r;
import S0.J;
import android.media.metrics.PlaybackMetrics;
import java.util.HashMap;
import java.util.Random;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: h, reason: collision with root package name */
    public static final r f1272h = new r(1);

    /* renamed from: i, reason: collision with root package name */
    public static final Random f1273i = new Random();

    /* renamed from: d, reason: collision with root package name */
    public l f1277d;

    /* renamed from: f, reason: collision with root package name */
    public String f1279f;

    /* renamed from: a, reason: collision with root package name */
    public final C1351N f1274a = new C1351N();

    /* renamed from: b, reason: collision with root package name */
    public final C1350M f1275b = new C1350M();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f1276c = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public AbstractC1352O f1278e = AbstractC1352O.f16803a;

    /* renamed from: g, reason: collision with root package name */
    public long f1280g = -1;

    public final void a(g gVar) {
        long j9 = gVar.f1267c;
        if (j9 != -1) {
            this.f1280g = j9;
        }
        this.f1279f = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (r13 != (-1)) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g b(int i9, J j9) {
        long j10;
        long j11;
        long j12;
        HashMap hashMap = this.f1276c;
        g gVar = null;
        long j13 = Long.MAX_VALUE;
        for (g gVar2 : hashMap.values()) {
            if (gVar2.f1267c == -1 && i9 == gVar2.f1266b && j9 != null) {
                h hVar = gVar2.f1271g;
                g gVar3 = (g) hVar.f1276c.get(hVar.f1279f);
                if (gVar3 != null) {
                    j12 = gVar3.f1267c;
                }
                j12 = 1 + hVar.f1280g;
                long j14 = j9.f5901d;
                if (j14 >= j12) {
                    gVar2.f1267c = j14;
                }
            }
            J j15 = gVar2.f1268d;
            if (j9 != null) {
                long j16 = j9.f5901d;
                if (j15 != null) {
                    j10 = -1;
                    if (j16 == j15.f5901d && j9.f5899b == j15.f5899b && j9.f5900c == j15.f5900c) {
                        j11 = gVar2.f1267c;
                        if (j11 == j10) {
                        }
                        gVar = gVar2;
                        j13 = j11;
                    }
                } else if (!j9.b()) {
                    j10 = -1;
                    if (j16 == gVar2.f1267c) {
                        j11 = gVar2.f1267c;
                        if (j11 == j10) {
                        }
                        gVar = gVar2;
                        j13 = j11;
                    }
                }
            } else if (i9 == gVar2.f1266b) {
                j10 = -1;
                j11 = gVar2.f1267c;
                if (j11 == j10 || j11 < j13) {
                    gVar = gVar2;
                    j13 = j11;
                } else if (j11 == j13) {
                    String str = AbstractC1527v.f17731a;
                    if (gVar.f1268d != null && j15 != null) {
                        gVar = gVar2;
                    }
                }
            }
        }
        if (gVar != null) {
            return gVar;
        }
        String str2 = (String) f1272h.get();
        g gVar4 = new g(this, str2, i9, j9);
        hashMap.put(str2, gVar4);
        return gVar4;
    }

    public final synchronized String c(AbstractC1352O abstractC1352O, J j9) {
        return b(abstractC1352O.g(j9.f5898a, this.f1275b).f16782c, j9).f1265a;
    }

    public final void d(a aVar) {
        J j9;
        boolean p9 = aVar.f1239b.p();
        HashMap hashMap = this.f1276c;
        if (p9) {
            String str = this.f1279f;
            if (str != null) {
                g gVar = (g) hashMap.get(str);
                gVar.getClass();
                a(gVar);
                return;
            }
            return;
        }
        g gVar2 = (g) hashMap.get(this.f1279f);
        int i9 = aVar.f1240c;
        J j10 = aVar.f1241d;
        this.f1279f = b(i9, j10).f1265a;
        e(aVar);
        if (j10 == null || !j10.b()) {
            return;
        }
        long j11 = j10.f5901d;
        if (gVar2 != null && gVar2.f1267c == j11 && (j9 = gVar2.f1268d) != null && j9.f5899b == j10.f5899b && j9.f5900c == j10.f5900c) {
            return;
        }
        b(i9, new J(j10.f5898a, j11));
        this.f1277d.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0010, B:10:0x0014, B:12:0x0024, B:19:0x0036, B:21:0x0042, B:23:0x0048, B:27:0x002b, B:29:0x0053, B:31:0x005f, B:32:0x0063, B:34:0x0068, B:36:0x006e, B:38:0x0085, B:39:0x00b2, B:41:0x00b6, B:42:0x00bd, B:44:0x00c7, B:46:0x00cb, B:48:0x00d8, B:51:0x00df), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void e(a aVar) {
        PlaybackMetrics.Builder playerName;
        PlaybackMetrics.Builder playerVersion;
        long j9;
        this.f1277d.getClass();
        if (aVar.f1239b.p()) {
            return;
        }
        J j10 = aVar.f1241d;
        if (j10 != null) {
            long j11 = j10.f5901d;
            g gVar = (g) this.f1276c.get(this.f1279f);
            if (gVar != null) {
                j9 = gVar.f1267c;
                if (j9 != -1) {
                    if (j11 >= j9) {
                        return;
                    }
                    g gVar2 = (g) this.f1276c.get(this.f1279f);
                    if (gVar2 != null && gVar2.f1267c == -1 && gVar2.f1266b != aVar.f1240c) {
                        return;
                    }
                }
            }
            j9 = this.f1280g + 1;
            if (j11 >= j9) {
            }
        }
        g b9 = b(aVar.f1240c, aVar.f1241d);
        if (this.f1279f == null) {
            this.f1279f = b9.f1265a;
        }
        J j12 = aVar.f1241d;
        if (j12 != null && j12.b()) {
            J j13 = aVar.f1241d;
            g b10 = b(aVar.f1240c, new J(j13.f5898a, j13.f5901d, j13.f5899b));
            if (!b10.f1269e) {
                b10.f1269e = true;
                aVar.f1239b.g(aVar.f1241d.f5898a, this.f1275b);
                this.f1275b.d(aVar.f1241d.f5899b);
                Math.max(0L, AbstractC1527v.Y(0L) + AbstractC1527v.Y(this.f1275b.f16784e));
                this.f1277d.getClass();
            }
        }
        if (!b9.f1269e) {
            b9.f1269e = true;
            this.f1277d.getClass();
        }
        if (b9.f1265a.equals(this.f1279f) && !b9.f1270f) {
            b9.f1270f = true;
            l lVar = this.f1277d;
            String str = b9.f1265a;
            lVar.getClass();
            J j14 = aVar.f1241d;
            if (j14 == null || !j14.b()) {
                lVar.b();
                lVar.f1298j = str;
                playerName = i.f().setPlayerName("AndroidXMedia3");
                playerVersion = playerName.setPlayerVersion("1.8.0");
                lVar.f1299k = playerVersion;
                lVar.c(aVar.f1239b, aVar.f1241d);
            }
        }
    }
}
