package V;

import B.AbstractC0020i;
import B.B0;
import B.C0026n;
import B.E0;
import B.RunnableC0008c;
import C0.C0058o;
import D.C0102q0;
import D.InterfaceC0107t0;
import D.RunnableC0092l0;
import D.W0;
import U2.C0184d;
import X2.AbstractC0310q3;
import X2.AbstractC0329u;
import X2.K3;
import a0.AbstractC0599a;
import android.media.MediaMuxer;
import android.net.Uri;
import android.util.Size;
import android.view.Surface;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import c0.C0708A;
import c0.C0736y;
import c0.InterfaceC0720i;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class E implements S {

    /* renamed from: e0, reason: collision with root package name */
    public static final Set f3213e0 = Collections.unmodifiableSet(EnumSet.of(D.f3204T, D.f3205U));

    /* renamed from: f0, reason: collision with root package name */
    public static final Set f3214f0 = Collections.unmodifiableSet(EnumSet.of(D.f3203S, D.f3206V, D.f3210Z, D.f3209Y, D.f3211a0));

    /* renamed from: g0, reason: collision with root package name */
    public static final C0196l f3215g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final C0189e f3216h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final H1.u f3217i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final G.k f3218j0;

    /* renamed from: k0, reason: collision with root package name */
    public static final int f3219k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final long f3220l0;

    /* renamed from: A, reason: collision with root package name */
    public MediaMuxer f3221A;

    /* renamed from: B, reason: collision with root package name */
    public final C0102q0 f3222B;

    /* renamed from: C, reason: collision with root package name */
    public Y.c f3223C;

    /* renamed from: D, reason: collision with root package name */
    public C0736y f3224D;

    /* renamed from: E, reason: collision with root package name */
    public B.J f3225E;

    /* renamed from: F, reason: collision with root package name */
    public C0736y f3226F;

    /* renamed from: G, reason: collision with root package name */
    public B.J f3227G;

    /* renamed from: H, reason: collision with root package name */
    public Uri f3228H;

    /* renamed from: I, reason: collision with root package name */
    public long f3229I;

    /* renamed from: J, reason: collision with root package name */
    public long f3230J;

    /* renamed from: K, reason: collision with root package name */
    public long f3231K;

    /* renamed from: L, reason: collision with root package name */
    public long f3232L;

    /* renamed from: M, reason: collision with root package name */
    public long f3233M;

    /* renamed from: N, reason: collision with root package name */
    public long f3234N;

    /* renamed from: O, reason: collision with root package name */
    public long f3235O;

    /* renamed from: P, reason: collision with root package name */
    public long f3236P;

    /* renamed from: Q, reason: collision with root package name */
    public int f3237Q;

    /* renamed from: R, reason: collision with root package name */
    public InterfaceC0720i f3238R;

    /* renamed from: S, reason: collision with root package name */
    public final B2.q f3239S;

    /* renamed from: T, reason: collision with root package name */
    public Throwable f3240T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f3241U;

    /* renamed from: V, reason: collision with root package name */
    public ScheduledFuture f3242V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f3243W;

    /* renamed from: X, reason: collision with root package name */
    public M.h f3244X;

    /* renamed from: Y, reason: collision with root package name */
    public M.h f3245Y;

    /* renamed from: Z, reason: collision with root package name */
    public double f3246Z;

    /* renamed from: a, reason: collision with root package name */
    public final C0102q0 f3247a;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f3248a0;

    /* renamed from: b, reason: collision with root package name */
    public final C0102q0 f3249b;

    /* renamed from: b0, reason: collision with root package name */
    public C f3250b0;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f3251c;

    /* renamed from: c0, reason: collision with root package name */
    public int f3252c0;

    /* renamed from: d, reason: collision with root package name */
    public final G.k f3253d;

    /* renamed from: d0, reason: collision with root package name */
    public int f3254d0;

    /* renamed from: e, reason: collision with root package name */
    public final H1.u f3255e;

    /* renamed from: f, reason: collision with root package name */
    public final H1.u f3256f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f3257g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3258h;

    /* renamed from: i, reason: collision with root package name */
    public D f3259i;
    public D j;

    /* renamed from: k, reason: collision with root package name */
    public int f3260k;

    /* renamed from: l, reason: collision with root package name */
    public C0193i f3261l;

    /* renamed from: m, reason: collision with root package name */
    public C0193i f3262m;

    /* renamed from: n, reason: collision with root package name */
    public long f3263n;

    /* renamed from: o, reason: collision with root package name */
    public C0193i f3264o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f3265p;

    /* renamed from: q, reason: collision with root package name */
    public C0026n f3266q;

    /* renamed from: r, reason: collision with root package name */
    public C0026n f3267r;

    /* renamed from: s, reason: collision with root package name */
    public X.a f3268s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f3269t;

    /* renamed from: u, reason: collision with root package name */
    public Integer f3270u;

    /* renamed from: v, reason: collision with root package name */
    public Integer f3271v;

    /* renamed from: w, reason: collision with root package name */
    public E0 f3272w;

    /* renamed from: x, reason: collision with root package name */
    public W0 f3273x;

    /* renamed from: y, reason: collision with root package name */
    public Surface f3274y;

    /* renamed from: z, reason: collision with root package name */
    public Surface f3275z;

    static {
        C0192h c0192h = C0192h.f3346f;
        U.g g2 = U.g.g(Arrays.asList(c0192h, C0192h.f3345e, C0192h.f3344d), new C0187c(c0192h, 1));
        C0058o a3 = C0196l.a();
        a3.f700S = g2;
        a3.f703V = -1;
        C0196l n4 = a3.n();
        f3215g0 = n4;
        C0185a d4 = C0185a.a().d();
        C0196l.a().n();
        f3216h0 = new C0189e(n4, d4, -1);
        new RuntimeException("The video frame producer became inactive before any data was received.");
        f3217i0 = new H1.u(10);
        f3218j0 = new G.k(AbstractC0329u.c());
        f3219k0 = 3;
        f3220l0 = 1000L;
    }

    public E(C0189e c0189e, H1.u uVar, H1.u uVar2) {
        this.f3258h = AbstractC0599a.f5117a.c(EncoderNotUsePersistentInputSurfaceQuirk.class) != null;
        this.f3259i = D.f3203S;
        this.j = null;
        this.f3260k = 0;
        this.f3261l = null;
        this.f3262m = null;
        this.f3263n = 0L;
        this.f3264o = null;
        this.f3265p = false;
        this.f3266q = null;
        this.f3267r = null;
        this.f3268s = null;
        this.f3269t = new ArrayList();
        this.f3270u = null;
        this.f3271v = null;
        this.f3274y = null;
        this.f3275z = null;
        this.f3221A = null;
        this.f3223C = null;
        this.f3224D = null;
        this.f3225E = null;
        this.f3226F = null;
        this.f3227G = null;
        this.f3252c0 = 1;
        this.f3228H = Uri.EMPTY;
        this.f3229I = 0L;
        this.f3230J = 0L;
        this.f3231K = Long.MAX_VALUE;
        this.f3232L = Long.MAX_VALUE;
        this.f3233M = Long.MAX_VALUE;
        this.f3234N = Long.MAX_VALUE;
        this.f3235O = 0L;
        this.f3236P = 0L;
        this.f3237Q = 1;
        this.f3238R = null;
        this.f3239S = new B2.q(60, (com.google.firebase.c) null);
        this.f3240T = null;
        this.f3241U = false;
        this.f3254d0 = 3;
        this.f3242V = null;
        this.f3243W = false;
        this.f3245Y = null;
        this.f3246Z = 0.0d;
        this.f3248a0 = false;
        this.f3250b0 = null;
        G.h c6 = AbstractC0329u.c();
        this.f3251c = c6;
        G.k kVar = new G.k(c6);
        this.f3253d = kVar;
        C0196l c0196l = c0189e.f3338a;
        C0185a c0185a = c0189e.f3339b;
        int i5 = c0189e.f3340c;
        if (c0189e.f3338a.f3382d == -1) {
            if (c0196l == null) {
                throw new IllegalStateException("Property \"videoSpec\" has not been set");
            }
            C0058o c0058o = new C0058o();
            c0058o.f700S = c0196l.f3379a;
            c0058o.f701T = c0196l.f3380b;
            c0058o.f702U = c0196l.f3381c;
            c0058o.f703V = Integer.valueOf(c0196l.f3382d);
            c0058o.f703V = Integer.valueOf(f3215g0.f3382d);
            c0196l = c0058o.n();
        }
        String str = c0196l == null ? " videoSpec" : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        str = c0185a == null ? str.concat(" audioSpec") : str;
        if (!str.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(str));
        }
        this.f3222B = new C0102q0(new C0189e(c0196l, c0185a, i5));
        this.f3247a = new C0102q0(new C0195k(this.f3260k, m(this.f3259i), null));
        this.f3249b = new C0102q0(Boolean.FALSE);
        this.f3255e = uVar;
        this.f3256f = uVar2;
        this.f3244X = new M.h(uVar, kVar, c6);
    }

    public static Object l(C0102q0 c0102q0) {
        try {
            return c0102q0.c().get();
        } catch (InterruptedException | ExecutionException e6) {
            throw new IllegalStateException(e6);
        }
    }

    public static int m(D d4) {
        DeactivateEncoderSurfaceBeforeStopEncoderQuirk deactivateEncoderSurfaceBeforeStopEncoderQuirk = (DeactivateEncoderSurfaceBeforeStopEncoderQuirk) AbstractC0599a.f5117a.c(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class);
        if (d4 != D.f3207W) {
            return (d4 == D.f3209Y && deactivateEncoderSurfaceBeforeStopEncoderQuirk == null) ? 1 : 2;
        }
        return 1;
    }

    public static boolean o(G g2, C0193i c0193i) {
        return c0193i != null && g2.f3281U == c0193i.f3366d0;
    }

    public static void q(C0736y c0736y) {
        if (c0736y != null) {
            c0736y.f6502h.execute(new RunnableC0201q(c0736y, 2));
        }
    }

    public final void A(C0026n c0026n) {
        B5.a.b("Recorder", "Update stream transformation info: " + c0026n);
        this.f3266q = c0026n;
        synchronized (this.f3257g) {
            this.f3247a.e(new C0195k(this.f3260k, m(this.f3259i), c0026n));
        }
    }

    public final void B(Surface surface) {
        int hashCode;
        if (this.f3274y == surface) {
            return;
        }
        this.f3274y = surface;
        synchronized (this.f3257g) {
            if (surface != null) {
                try {
                    hashCode = surface.hashCode();
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                hashCode = 0;
            }
            D(hashCode);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(V.D r4) {
        /*
            r3 = this;
            V.D r0 = r3.f3259i
            if (r0 == r4) goto L79
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Transitioning Recorder internal state: "
            r0.<init>(r1)
            V.D r1 = r3.f3259i
            r0.append(r1)
            java.lang.String r1 = " --> "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Recorder"
            B5.a.b(r1, r0)
            java.util.Set r0 = V.E.f3213e0
            boolean r1 = r0.contains(r4)
            if (r1 == 0) goto L5a
            V.D r1 = r3.f3259i
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L61
            java.util.Set r0 = V.E.f3214f0
            V.D r1 = r3.f3259i
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L44
            V.D r0 = r3.f3259i
            r3.j = r0
            int r0 = m(r0)
            goto L62
        L44:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid state transition. Should not be transitioning to a PENDING state from state "
            r0.<init>(r1)
            V.D r1 = r3.f3259i
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L5a:
            V.D r0 = r3.j
            if (r0 == 0) goto L61
            r0 = 0
            r3.j = r0
        L61:
            r0 = 0
        L62:
            r3.f3259i = r4
            if (r0 != 0) goto L6a
            int r0 = m(r4)
        L6a:
            int r4 = r3.f3260k
            B.n r1 = r3.f3266q
            V.k r2 = new V.k
            r2.<init>(r4, r0, r1)
            D.q0 r4 = r3.f3247a
            r4.e(r2)
            return
        L79:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempted to transition to state "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = ", but Recorder is already in state "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: V.E.C(V.D):void");
    }

    public final void D(int i5) {
        if (this.f3260k == i5) {
            return;
        }
        B5.a.b("Recorder", "Transitioning streamId: " + this.f3260k + " --> " + i5);
        this.f3260k = i5;
        this.f3247a.e(new C0195k(i5, m(this.f3259i), this.f3266q));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:20:0x003f, B:25:0x0043, B:26:0x004b, B:28:0x0051, B:30:0x0060, B:34:0x006d, B:38:0x008d, B:40:0x009c, B:44:0x00a9, B:51:0x00c6, B:52:0x00d0, B:54:0x00d4, B:55:0x00dc, B:57:0x00f6, B:58:0x0106, B:59:0x0112, B:61:0x0118, B:67:0x00b6, B:78:0x0127), top: B:13:0x0020, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f6 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:20:0x003f, B:25:0x0043, B:26:0x004b, B:28:0x0051, B:30:0x0060, B:34:0x006d, B:38:0x008d, B:40:0x009c, B:44:0x00a9, B:51:0x00c6, B:52:0x00d0, B:54:0x00d4, B:55:0x00dc, B:57:0x00f6, B:58:0x0106, B:59:0x0112, B:61:0x0118, B:67:0x00b6, B:78:0x0127), top: B:13:0x0020, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0118 A[Catch: all -> 0x005d, LOOP:2: B:59:0x0112->B:61:0x0118, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:20:0x003f, B:25:0x0043, B:26:0x004b, B:28:0x0051, B:30:0x0060, B:34:0x006d, B:38:0x008d, B:40:0x009c, B:44:0x00a9, B:51:0x00c6, B:52:0x00d0, B:54:0x00d4, B:55:0x00dc, B:57:0x00f6, B:58:0x0106, B:59:0x0112, B:61:0x0118, B:67:0x00b6, B:78:0x0127), top: B:13:0x0020, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E(V.C0193i r11) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V.E.E(V.i):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(V.C0193i r13) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V.E.F(V.i):void");
    }

    public final void G(C0193i c0193i, boolean z2) {
        if (this.f3264o != null) {
            throw new AssertionError("Attempted to start a new recording while another was in progress.");
        }
        C0198n c0198n = c0193i.f3362Z;
        long j = c0198n.f3387a.f3335a;
        if (j > 0) {
            this.f3235O = Math.round(j * 0.95d);
            B5.a.b("Recorder", "File size limit in bytes: " + this.f3235O);
        } else {
            this.f3235O = 0L;
        }
        long j6 = c0198n.f3387a.f3336b;
        if (j6 > 0) {
            this.f3236P = TimeUnit.MILLISECONDS.toNanos(j6);
            B5.a.b("Recorder", "Duration limit in nanoseconds: " + this.f3236P);
        } else {
            this.f3236P = 0L;
        }
        this.f3264o = c0193i;
        int j7 = AbstractC1781v.j(this.f3252c0);
        boolean z6 = c0193i.f3365c0;
        if (j7 != 0) {
            if (j7 == 1) {
                z(z6 ? 4 : 3);
            } else if (j7 == 2 || j7 == 3 || j7 == 4 || j7 == 5) {
                throw new AssertionError("Incorrectly invoke startInternal in audio state ".concat(AbstractC0020i.u(this.f3252c0)));
            }
        } else if (z6) {
            if (((C0189e) l(this.f3222B)).f3339b.f3328e == 0) {
                throw new AssertionError("The Recorder doesn't support recording with audio");
            }
            try {
                this.f3264o.getClass();
                F(c0193i);
                z(4);
            } catch (Y.d | C0708A e6) {
                B5.a.d("Recorder", "Unable to create audio resource with error: ", e6);
                z(e6 instanceof C0708A ? 5 : 6);
                this.f3240T = e6;
            }
        }
        I(c0193i, false);
        if (n()) {
            Y.c cVar = this.f3223C;
            cVar.f4055a.execute(new Y.a(cVar, c0193i.f3360X.get(), 0));
            this.f3226F.k();
        }
        this.f3224D.k();
        C0193i c0193i2 = this.f3264o;
        c0193i2.i(new W(c0193i2.f3362Z, k()));
        if (z2) {
            s(c0193i);
        }
    }

    public final void H(C0193i c0193i, final long j, int i5, Exception exc) {
        if (this.f3264o != c0193i || this.f3265p) {
            return;
        }
        this.f3265p = true;
        this.f3237Q = i5;
        if (n()) {
            while (true) {
                B2.q qVar = this.f3239S;
                if (qVar.c()) {
                    break;
                } else {
                    qVar.a();
                }
            }
            final C0736y c0736y = this.f3226F;
            c0736y.f6510q.getClass();
            final long g2 = I3.a.g();
            c0736y.f6502h.execute(new Runnable() { // from class: c0.p
                /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r10 = this;
                        c0.y r0 = c0.C0736y.this
                        int r1 = r0.f6494D
                        int r1 = u.AbstractC1781v.j(r1)
                        r2 = 1
                        switch(r1) {
                            case 0: goto La8;
                            case 1: goto L2a;
                            case 2: goto L2a;
                            case 3: goto La8;
                            case 4: goto L26;
                            case 5: goto L26;
                            case 6: goto L1e;
                            case 7: goto La8;
                            case 8: goto L1e;
                            default: goto Lc;
                        }
                    Lc:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        int r0 = r0.f6494D
                        java.lang.String r0 = android.support.v4.media.session.a.B(r0)
                        java.lang.String r2 = "Unknown state: "
                        java.lang.String r0 = r2.concat(r0)
                        r1.<init>(r0)
                        throw r1
                    L1e:
                        java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                        java.lang.String r1 = "Encoder is released"
                        r0.<init>(r1)
                        throw r0
                    L26:
                        r0.i(r2)
                        return
                    L2a:
                        int r1 = r0.f6494D
                        r3 = 4
                        r0.i(r3)
                        android.util.Range r3 = r0.f6513t
                        java.lang.Comparable r3 = r3.getLower()
                        java.lang.Long r3 = (java.lang.Long) r3
                        long r4 = r3.longValue()
                        r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                        int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                        if (r6 == 0) goto La0
                        long r6 = r2
                        r8 = -1
                        int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                        java.lang.String r9 = r0.f6495a
                        if (r8 != 0) goto L50
                        goto L59
                    L50:
                        int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                        if (r8 >= 0) goto L5b
                        java.lang.String r6 = "The expected stop time is less than the start time. Use current time as stop time."
                        B5.a.h(r9, r6)
                    L59:
                        long r6 = r4
                    L5b:
                        int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                        if (r4 < 0) goto L98
                        java.lang.Long r4 = java.lang.Long.valueOf(r6)
                        android.util.Range r3 = android.util.Range.create(r3, r4)
                        r0.f6513t = r3
                        java.lang.String r3 = X2.AbstractC0310q3.a(r6)
                        java.lang.String r4 = "Stop on "
                        java.lang.String r3 = r4.concat(r3)
                        B5.a.b(r9, r3)
                        r3 = 3
                        if (r1 != r3) goto L81
                        java.lang.Long r1 = r0.f6516w
                        if (r1 == 0) goto L81
                        r0.j()
                        return
                    L81:
                        r0.f6515v = r2
                        G.e r1 = X2.AbstractC0329u.d()
                        V.q r2 = new V.q
                        r3 = 4
                        r2.<init>(r0, r3)
                        java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
                        r4 = 1000(0x3e8, double:4.94E-321)
                        java.util.concurrent.ScheduledFuture r1 = r1.schedule(r2, r4, r3)
                        r0.f6517x = r1
                        return
                    L98:
                        java.lang.AssertionError r0 = new java.lang.AssertionError
                        java.lang.String r1 = "The start time should be before the stop time."
                        r0.<init>(r1)
                        throw r0
                    La0:
                        java.lang.AssertionError r0 = new java.lang.AssertionError
                        java.lang.String r1 = "There should be a \"start\" before \"stop\""
                        r0.<init>(r1)
                        throw r0
                    La8:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c0.RunnableC0727p.run():void");
                }
            });
        }
        InterfaceC0720i interfaceC0720i = this.f3238R;
        if (interfaceC0720i != null) {
            interfaceC0720i.close();
            this.f3238R = null;
        }
        if (this.f3254d0 != 2) {
            RunnableC0201q runnableC0201q = new RunnableC0201q(this.f3224D, 0);
            this.f3242V = AbstractC0329u.d().schedule(new RunnableC0008c(27, this.f3253d, runnableC0201q), 1000L, TimeUnit.MILLISECONDS);
        } else {
            q(this.f3224D);
        }
        final C0736y c0736y2 = this.f3224D;
        c0736y2.f6510q.getClass();
        final long g6 = I3.a.g();
        c0736y2.f6502h.execute(new Runnable() { // from class: c0.p
            @Override // java.lang.Runnable
            public final void run() {
                /*
                    this = this;
                    c0.y r0 = c0.C0736y.this
                    int r1 = r0.f6494D
                    int r1 = u.AbstractC1781v.j(r1)
                    r2 = 1
                    switch(r1) {
                        case 0: goto La8;
                        case 1: goto L2a;
                        case 2: goto L2a;
                        case 3: goto La8;
                        case 4: goto L26;
                        case 5: goto L26;
                        case 6: goto L1e;
                        case 7: goto La8;
                        case 8: goto L1e;
                        default: goto Lc;
                    }
                Lc:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    int r0 = r0.f6494D
                    java.lang.String r0 = android.support.v4.media.session.a.B(r0)
                    java.lang.String r2 = "Unknown state: "
                    java.lang.String r0 = r2.concat(r0)
                    r1.<init>(r0)
                    throw r1
                L1e:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "Encoder is released"
                    r0.<init>(r1)
                    throw r0
                L26:
                    r0.i(r2)
                    return
                L2a:
                    int r1 = r0.f6494D
                    r3 = 4
                    r0.i(r3)
                    android.util.Range r3 = r0.f6513t
                    java.lang.Comparable r3 = r3.getLower()
                    java.lang.Long r3 = (java.lang.Long) r3
                    long r4 = r3.longValue()
                    r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                    int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                    if (r6 == 0) goto La0
                    long r6 = r2
                    r8 = -1
                    int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    java.lang.String r9 = r0.f6495a
                    if (r8 != 0) goto L50
                    goto L59
                L50:
                    int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                    if (r8 >= 0) goto L5b
                    java.lang.String r6 = "The expected stop time is less than the start time. Use current time as stop time."
                    B5.a.h(r9, r6)
                L59:
                    long r6 = r4
                L5b:
                    int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                    if (r4 < 0) goto L98
                    java.lang.Long r4 = java.lang.Long.valueOf(r6)
                    android.util.Range r3 = android.util.Range.create(r3, r4)
                    r0.f6513t = r3
                    java.lang.String r3 = X2.AbstractC0310q3.a(r6)
                    java.lang.String r4 = "Stop on "
                    java.lang.String r3 = r4.concat(r3)
                    B5.a.b(r9, r3)
                    r3 = 3
                    if (r1 != r3) goto L81
                    java.lang.Long r1 = r0.f6516w
                    if (r1 == 0) goto L81
                    r0.j()
                    return
                L81:
                    r0.f6515v = r2
                    G.e r1 = X2.AbstractC0329u.d()
                    V.q r2 = new V.q
                    r3 = 4
                    r2.<init>(r0, r3)
                    java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
                    r4 = 1000(0x3e8, double:4.94E-321)
                    java.util.concurrent.ScheduledFuture r1 = r1.schedule(r2, r4, r3)
                    r0.f6517x = r1
                    return
                L98:
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    java.lang.String r1 = "The start time should be before the stop time."
                    r0.<init>(r1)
                    throw r0
                La0:
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    java.lang.String r1 = "There should be a \"start\" before \"stop\""
                    r0.<init>(r1)
                    throw r0
                La8:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: c0.RunnableC0727p.run():void");
            }
        });
    }

    public final void I(final C0193i c0193i, boolean z2) {
        ArrayList arrayList = this.f3269t;
        if (!arrayList.isEmpty()) {
            H.p b2 = H.l.b(arrayList);
            if (!b2.isDone()) {
                b2.cancel(true);
            }
            arrayList.clear();
        }
        final int i5 = 0;
        arrayList.add(K3.a(new androidx.concurrent.futures.l(this) { // from class: V.w

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ E f3411T;

            {
                this.f3411T = this;
            }

            @Override // androidx.concurrent.futures.l
            public final Object s(androidx.concurrent.futures.k kVar) {
                switch (i5) {
                    case 0:
                        E e6 = this.f3411T;
                        C0736y c0736y = e6.f3224D;
                        B0 b02 = new B0(e6, kVar, c0193i);
                        G.k kVar2 = e6.f3253d;
                        synchronized (c0736y.f6496b) {
                            c0736y.f6511r = b02;
                            c0736y.f6512s = kVar2;
                        }
                        return "videoEncodingFuture";
                    default:
                        E e7 = this.f3411T;
                        e7.getClass();
                        I.d dVar = new I.d(3, e7, kVar);
                        Y.c cVar = e7.f3223C;
                        G.k kVar3 = e7.f3253d;
                        cVar.f4055a.execute(new RunnableC0092l0(cVar, kVar3, new U.g(7, e7, dVar, false), 12));
                        C0736y c0736y2 = e7.f3226F;
                        C0193i c0193i2 = c0193i;
                        C0058o c0058o = new C0058o();
                        c0058o.f703V = e7;
                        c0058o.f700S = kVar;
                        c0058o.f701T = dVar;
                        c0058o.f702U = c0193i2;
                        synchronized (c0736y2.f6496b) {
                            c0736y2.f6511r = c0058o;
                            c0736y2.f6512s = kVar3;
                        }
                        return "audioEncodingFuture";
                }
            }
        }));
        if (n() && !z2) {
            final int i6 = 1;
            arrayList.add(K3.a(new androidx.concurrent.futures.l(this) { // from class: V.w

                /* renamed from: T, reason: collision with root package name */
                public final /* synthetic */ E f3411T;

                {
                    this.f3411T = this;
                }

                @Override // androidx.concurrent.futures.l
                public final Object s(androidx.concurrent.futures.k kVar) {
                    switch (i6) {
                        case 0:
                            E e6 = this.f3411T;
                            C0736y c0736y = e6.f3224D;
                            B0 b02 = new B0(e6, kVar, c0193i);
                            G.k kVar2 = e6.f3253d;
                            synchronized (c0736y.f6496b) {
                                c0736y.f6511r = b02;
                                c0736y.f6512s = kVar2;
                            }
                            return "videoEncodingFuture";
                        default:
                            E e7 = this.f3411T;
                            e7.getClass();
                            I.d dVar = new I.d(3, e7, kVar);
                            Y.c cVar = e7.f3223C;
                            G.k kVar3 = e7.f3253d;
                            cVar.f4055a.execute(new RunnableC0092l0(cVar, kVar3, new U.g(7, e7, dVar, false), 12));
                            C0736y c0736y2 = e7.f3226F;
                            C0193i c0193i2 = c0193i;
                            C0058o c0058o = new C0058o();
                            c0058o.f703V = e7;
                            c0058o.f700S = kVar;
                            c0058o.f701T = dVar;
                            c0058o.f702U = c0193i2;
                            synchronized (c0736y2.f6496b) {
                                c0736y2.f6511r = c0058o;
                                c0736y2.f6512s = kVar3;
                            }
                            return "audioEncodingFuture";
                    }
                }
            }));
        }
        H.l.a(H.l.b(arrayList), new C0184d(4, this), AbstractC0329u.a());
    }

    public final void J() {
        C0193i c0193i = this.f3264o;
        if (c0193i != null) {
            c0193i.i(new X(c0193i.f3362Z, k()));
        }
    }

    public final void K(D d4) {
        if (!f3213e0.contains(this.f3259i)) {
            throw new AssertionError("Can only updated non-pending state from a pending state, but state is " + this.f3259i);
        }
        if (!f3214f0.contains(d4)) {
            throw new AssertionError("Invalid state transition. State is not a valid non-pending state while in a pending state: " + d4);
        }
        if (this.j != d4) {
            this.j = d4;
            this.f3247a.e(new C0195k(this.f3260k, m(d4), this.f3266q));
        }
    }

    public final void L(InterfaceC0720i interfaceC0720i, C0193i c0193i) {
        long size = interfaceC0720i.size() + this.f3229I;
        long j = this.f3235O;
        if (j != 0 && size > j) {
            B5.a.b("Recorder", String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f3235O)));
            r(c0193i, 2, null);
            return;
        }
        long j6 = interfaceC0720i.j();
        long j7 = this.f3232L;
        if (j7 == Long.MAX_VALUE) {
            this.f3232L = j6;
            B5.a.b("Recorder", String.format("First audio time: %d (%s)", Long.valueOf(j6), AbstractC0310q3.a(this.f3232L)));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long nanos = timeUnit.toNanos(j6 - Math.min(this.f3231K, j7));
            v0.e.g(this.f3234N != Long.MAX_VALUE, "There should be a previous data for adjusting the duration.");
            long nanos2 = timeUnit.toNanos(j6 - this.f3234N) + nanos;
            long j8 = this.f3236P;
            if (j8 != 0 && nanos2 > j8) {
                B5.a.b("Recorder", String.format("Audio data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.f3236P)));
                r(c0193i, 9, null);
                return;
            }
        }
        this.f3221A.writeSampleData(this.f3270u.intValue(), interfaceC0720i.h(), interfaceC0720i.o());
        this.f3229I = size;
        this.f3234N = j6;
    }

    public final void M(InterfaceC0720i interfaceC0720i, C0193i c0193i) {
        if (this.f3271v == null) {
            throw new AssertionError("Video data comes before the track is added to MediaMuxer.");
        }
        long size = interfaceC0720i.size() + this.f3229I;
        long j = this.f3235O;
        long j6 = 0;
        if (j != 0 && size > j) {
            B5.a.b("Recorder", String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f3235O)));
            r(c0193i, 2, null);
            return;
        }
        long j7 = interfaceC0720i.j();
        long j8 = this.f3231K;
        if (j8 == Long.MAX_VALUE) {
            this.f3231K = j7;
            B5.a.b("Recorder", String.format("First video time: %d (%s)", Long.valueOf(j7), AbstractC0310q3.a(this.f3231K)));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            j6 = timeUnit.toNanos(j7 - Math.min(j8, this.f3232L));
            v0.e.g(this.f3233M != Long.MAX_VALUE, "There should be a previous data for adjusting the duration.");
            long nanos = timeUnit.toNanos(j7 - this.f3233M) + j6;
            long j9 = this.f3236P;
            if (j9 != 0 && nanos > j9) {
                B5.a.b("Recorder", String.format("Video data reaches duration limit %d > %d", Long.valueOf(nanos), Long.valueOf(this.f3236P)));
                r(c0193i, 9, null);
                return;
            }
        }
        this.f3221A.writeSampleData(this.f3271v.intValue(), interfaceC0720i.h(), interfaceC0720i.o());
        this.f3229I = size;
        this.f3230J = j6;
        this.f3233M = j7;
        J();
    }

    @Override // V.S
    public final InterfaceC0107t0 a() {
        return this.f3247a;
    }

    @Override // V.S
    public final void b(E0 e02) {
        d(e02, W0.f1008S);
    }

    @Override // V.S
    public final InterfaceC0107t0 c() {
        return this.f3249b;
    }

    @Override // V.S
    public final void d(E0 e02, W0 w02) {
        synchronized (this.f3257g) {
            try {
                B5.a.b("Recorder", "Surface is requested in state: " + this.f3259i + ", Current surface: " + this.f3260k);
                if (this.f3259i == D.f3211a0) {
                    C(D.f3203S);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3253d.execute(new RunnableC0092l0(this, e02, w02, 7));
    }

    @Override // V.S
    public final I e(D.D d4) {
        return new F(d4);
    }

    @Override // V.S
    public final InterfaceC0107t0 f() {
        return this.f3222B;
    }

    @Override // V.S
    public final void g(int i5) {
        this.f3253d.execute(new r(this, i5, 0));
    }

    public final void h(E0 e02, W0 w02, boolean z2) {
        Object value;
        C0192h c0192h;
        if (e02.a()) {
            B5.a.h("Recorder", "Ignore the SurfaceRequest since it is already served.");
            return;
        }
        C0202s c0202s = new C0202s(this);
        G.k kVar = this.f3253d;
        e02.c(kVar, c0202s);
        F f6 = new F(e02.f84e.k());
        B.E e6 = e02.f82c;
        C0197m d4 = f6.d(e6);
        Size size = e02.f81b;
        if (d4 == null) {
            c0192h = C0192h.j;
        } else {
            TreeMap treeMap = d4.f3384b;
            Size size2 = L.b.f2322a;
            Map.Entry ceilingEntry = treeMap.ceilingEntry(size);
            if (ceilingEntry != null) {
                value = ceilingEntry.getValue();
            } else {
                Map.Entry floorEntry = treeMap.floorEntry(size);
                value = floorEntry != null ? floorEntry.getValue() : null;
            }
            c0192h = (C0192h) value;
            if (c0192h == null) {
                c0192h = C0192h.j;
            }
        }
        B5.a.b("Recorder", "Using supported quality of " + c0192h + " for surface size " + size);
        if (c0192h != C0192h.j) {
            C0197m d6 = f6.d(e6);
            X.a a3 = d6 == null ? null : d6.a(c0192h);
            this.f3268s = a3;
            if (a3 == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles  for advertised quality.");
            }
        }
        C c6 = this.f3250b0;
        if (c6 != null && !c6.f3199d) {
            c6.f3199d = true;
            ScheduledFuture scheduledFuture = c6.f3201f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                c6.f3201f = null;
            }
        }
        C c7 = new C(this, e02, w02, z2 ? f3219k0 : 0);
        this.f3250b0 = c7;
        y().addListener(new RunnableC0092l0(c7, e02, w02, 8), kVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0160 A[Catch: all -> 0x012c, TryCatch #2 {all -> 0x012c, blocks: (B:26:0x00da, B:28:0x00de, B:29:0x00e2, B:37:0x0108, B:38:0x0110, B:43:0x019a, B:63:0x011b, B:65:0x011f, B:67:0x0125, B:70:0x0130, B:73:0x013b, B:74:0x0145, B:75:0x0158, B:77:0x015c, B:79:0x0160, B:80:0x016d, B:82:0x0171, B:84:0x0177, B:87:0x017f, B:89:0x0187, B:91:0x018b, B:98:0x01c4, B:99:0x01c5, B:100:0x01cc, B:31:0x00e3, B:32:0x00f4, B:34:0x00fa, B:36:0x0107), top: B:25:0x00da, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016d A[Catch: all -> 0x012c, TryCatch #2 {all -> 0x012c, blocks: (B:26:0x00da, B:28:0x00de, B:29:0x00e2, B:37:0x0108, B:38:0x0110, B:43:0x019a, B:63:0x011b, B:65:0x011f, B:67:0x0125, B:70:0x0130, B:73:0x013b, B:74:0x0145, B:75:0x0158, B:77:0x015c, B:79:0x0160, B:80:0x016d, B:82:0x0171, B:84:0x0177, B:87:0x017f, B:89:0x0187, B:91:0x018b, B:98:0x01c4, B:99:0x01c5, B:100:0x01cc, B:31:0x00e3, B:32:0x00f4, B:34:0x00fa, B:36:0x0107), top: B:25:0x00da, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(int r11) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V.E.i(int):void");
    }

    public final void j(C0193i c0193i, int i5) {
        Uri uri = Uri.EMPTY;
        c0193i.a(uri);
        C0194j a3 = C0194j.a(0L, 0L, new C0186b(1, 0.0d, this.f3240T));
        v0.e.f(uri, "OutputUri cannot be null.");
        C0190f c0190f = new C0190f(uri);
        v0.e.b(i5 != 0, "An error type is required.");
        c0193i.i(new T(c0193i.f3362Z, a3, c0190f, i5));
    }

    public final C0194j k() {
        int i5;
        long j = this.f3230J;
        long j6 = this.f3229I;
        int i6 = this.f3252c0;
        int j7 = AbstractC1781v.j(i6);
        if (j7 != 0) {
            i5 = 2;
            if (j7 != 2) {
                if (j7 != 3) {
                    i5 = 4;
                    if (j7 == 4) {
                        i5 = 3;
                    } else if (j7 != 5) {
                        throw new AssertionError("Invalid internal audio state: ".concat(AbstractC0020i.u(i6)));
                    }
                } else {
                    C0193i c0193i = this.f3264o;
                    if (c0193i != null && c0193i.f3360X.get()) {
                        i5 = 5;
                    } else if (!this.f3241U) {
                        i5 = 0;
                    }
                }
                return C0194j.a(j, j6, new C0186b(i5, this.f3246Z, this.f3240T));
            }
        }
        i5 = 1;
        return C0194j.a(j, j6, new C0186b(i5, this.f3246Z, this.f3240T));
    }

    public final boolean n() {
        return this.f3252c0 == 4;
    }

    public final C0193i p(D d4) {
        boolean z2;
        if (d4 == D.f3205U) {
            z2 = true;
        } else {
            if (d4 != D.f3204T) {
                throw new AssertionError("makePendingRecordingActiveLocked() can only be called from a pending state.");
            }
            z2 = false;
        }
        if (this.f3261l != null) {
            throw new AssertionError("Cannot make pending recording active because another recording is already active.");
        }
        C0193i c0193i = this.f3262m;
        if (c0193i == null) {
            throw new AssertionError("Pending recording should exist when in a PENDING state.");
        }
        this.f3261l = c0193i;
        c0193i.f3361Y.a(AbstractC0329u.a(), new D.B0(1, this));
        this.f3262m = null;
        if (z2) {
            C(D.f3208X);
            return c0193i;
        }
        C(D.f3207W);
        return c0193i;
    }

    public final void r(C0193i c0193i, int i5, IOException iOException) {
        Throwable th;
        if (c0193i != this.f3264o) {
            throw new AssertionError("Internal error occurred on recording that is not the current in-progress recording.");
        }
        synchronized (this.f3257g) {
            try {
                try {
                    boolean z2 = false;
                    switch (this.f3259i.ordinal()) {
                        case 0:
                        case 3:
                        case 8:
                            throw new AssertionError("In-progress recording error occurred while in unexpected state: " + this.f3259i);
                        case 4:
                        case 5:
                            try {
                                C(D.f3209Y);
                                z2 = true;
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        case 1:
                        case 2:
                        case 6:
                        case 7:
                            if (c0193i != this.f3261l) {
                                throw new AssertionError("Internal error occurred for recording but it is not the active recording.");
                            }
                        default:
                            if (z2) {
                                H(c0193i, -1L, i5, iOException);
                                return;
                            }
                            return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public final void s(C0193i c0193i) {
        if (this.f3264o != c0193i || this.f3265p) {
            return;
        }
        if (n()) {
            this.f3226F.e();
        }
        this.f3224D.e();
        C0193i c0193i2 = this.f3264o;
        c0193i2.i(new U(c0193i2.f3362Z, k()));
    }

    public final void t() {
        Y.c cVar = this.f3223C;
        if (cVar == null) {
            throw new AssertionError("Cannot release null audio source.");
        }
        this.f3223C = null;
        B5.a.b("Recorder", String.format("Releasing audio source: 0x%x", Integer.valueOf(cVar.hashCode())));
        H.l.a(K3.a(new B.J(18, cVar)), new C0207x(cVar), AbstractC0329u.a());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void u(boolean z2) {
        boolean z6;
        boolean z7;
        synchronized (this.f3257g) {
            try {
                z6 = true;
                z7 = false;
                switch (this.f3259i.ordinal()) {
                    case 0:
                    case 3:
                    case 8:
                        break;
                    case 1:
                    case 2:
                        K(D.f3210Z);
                        break;
                    case 4:
                    case 5:
                        v0.e.g(this.f3264o != null, "In-progress recording shouldn't be null when in state " + this.f3259i);
                        if (this.f3261l != this.f3264o) {
                            throw new AssertionError("In-progress recording does not match the active recording. Unable to reset encoder.");
                        }
                        C(D.f3210Z);
                        z7 = true;
                        z6 = false;
                        break;
                    case 6:
                        C(D.f3210Z);
                        z6 = false;
                        break;
                    case 7:
                    default:
                        z6 = false;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z6) {
            if (z7) {
                H(this.f3264o, -1L, 4, null);
            }
        } else if (z2) {
            w();
        } else {
            v();
        }
    }

    public final void v() {
        if (this.f3226F != null) {
            B5.a.b("Recorder", "Releasing audio encoder.");
            C0736y c0736y = this.f3226F;
            c0736y.getClass();
            c0736y.f6502h.execute(new RunnableC0201q(c0736y, 6));
            this.f3226F = null;
            this.f3227G = null;
        }
        if (this.f3223C != null) {
            t();
        }
        z(1);
        w();
    }

    public final void w() {
        if (this.f3224D != null) {
            B5.a.b("Recorder", "Releasing video encoder.");
            M.h hVar = this.f3245Y;
            if (hVar != null) {
                v0.e.g(((C0736y) hVar.f2406g) == this.f3224D, null);
                B5.a.b("Recorder", "Releasing video encoder: " + this.f3224D);
                this.f3245Y.l();
                this.f3245Y = null;
                this.f3224D = null;
                this.f3225E = null;
                B(null);
            } else {
                y();
            }
        }
        synchronized (this.f3257g) {
            try {
                switch (this.f3259i.ordinal()) {
                    case 1:
                    case 2:
                        K(D.f3203S);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        C(D.f3203S);
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3243W = false;
        E0 e02 = this.f3272w;
        if (e02 == null || e02.a()) {
            return;
        }
        h(this.f3272w, this.f3273x, false);
    }

    public final void x() {
        if (f3213e0.contains(this.f3259i)) {
            C(this.j);
        } else {
            throw new AssertionError("Cannot restore non-pending state when in state " + this.f3259i);
        }
    }

    public final ListenableFuture y() {
        B5.a.b("Recorder", "Try to safely release video encoder: " + this.f3224D);
        M.h hVar = this.f3244X;
        hVar.a();
        return H.l.f((ListenableFuture) hVar.f2409k);
    }

    public final void z(int i5) {
        B5.a.b("Recorder", "Transitioning audio state: " + AbstractC0020i.u(this.f3252c0) + " --> " + AbstractC0020i.u(i5));
        this.f3252c0 = i5;
    }
}
